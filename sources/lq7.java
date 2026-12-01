// default package

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq7 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lq7(ryc rycVar, shc shcVar, c cVar, j65 j65Var) {
        this.a = (byte) 16;
        this.c = rycVar;
        this.d = shcVar;
        this.b = j65Var;
    }

    @Override // shc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        qab qabVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        int i = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (pq7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", pw2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = bgc.h(pq7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                kz2 kz2Var = new kz2();
                                kz2Var.a = split[2];
                                String str3 = split[0];
                                kz2Var.c = str3;
                                kz2Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(kz2Var);
                            } else {
                                bufferedReader.close();
                                if (f == null || (str = f.phone) == null) {
                                    str = "";
                                }
                                int min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str.substring(0, min));
                                        if (list2 == null || list2.size() <= 0) {
                                            min--;
                                        } else {
                                            String str5 = ((kz2) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = sw6.o("+", str5, str2);
                                            i = 1;
                                        }
                                    }
                                }
                                if (i == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = sw6.o("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    pq7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                px7.v((TL_stars.TL_starGiftUnique) this.c, ve6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749573 : ((Boolean) this.d).booleanValue() ? 2131749570 : 2131749571, (String) this.b));
                break;
            case 2:
                ga8 ga8Var = (ga8) this.c;
                nhb nhbVar = (nhb) this.d;
                d73 d73Var = (d73) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                uz3 uz3Var = new uz3(nhbVar.f, ga8Var.getContext(), d73Var, arrayList3);
                sa8 sa8Var = ga8Var.z0.G1;
                if (sa8Var != null) {
                    ((ehb) sa8Var).h(uz3Var);
                    break;
                }
                break;
            case 3:
                ra8 ra8Var = (ra8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                shc shcVar = (shc) obj;
                xa8 xa8Var = ra8Var.x;
                if (!(storyItem instanceof pab) || (qabVar = ((pab) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = fg7.s1(xa8Var.s2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(xa8Var.s2).sendRequest(tL_stories_getStoriesByID, new l95(ra8Var, storyItem, shcVar, (byte) 28));
                    break;
                } else {
                    zg7 zg7Var = new zg7(qabVar, storyItem2, shcVar, (byte) 29);
                    if (qabVar.F != 0) {
                        ConnectionsManager.getInstance(qabVar.c).cancelRequest(qabVar.F, true);
                        qabVar.F = 0;
                    }
                    qabVar.C = false;
                    qabVar.D = false;
                    qabVar.H(zg7Var);
                    break;
                }
                break;
            case 4:
                ra8 ra8Var2 = (ra8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                d73 d73Var2 = (d73) this.b;
                xab xabVar = (xab) obj;
                xa8 xa8Var2 = ra8Var2.x;
                xa8Var2.I1.b(xabVar.a, xa8Var2.r1, storyItem3);
                m00.v(ve6.a0(null, null, 2131744380, xabVar.b), new p31(xa8Var2.S0, d73Var2), R.raw.contact_check, 36);
                break;
            case 5:
                cx8 cx8Var = (cx8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = h6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = h6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = fx8.s;
                        ae4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ex8 ex8Var = new ex8(null);
                    cx8Var.e.add(ex8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    ex8Var.h1 = new dx8(new Runnable[]{new is8(cx8Var, ex8Var, (byte) 20)});
                    ex8Var.d0(jq5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    ex8Var.I();
                    hashMap3.put(num2, ex8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    cx8Var.d.add((ex8) hashMap3.get(num3));
                }
                cx8Var.g[0] = true;
                cx8Var.a();
                break;
            case 6:
                sy9 sy9Var = (sy9) this.c;
                fg7 fg7Var = (fg7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    sy9Var.a(null);
                    break;
                } else {
                    TLObject b2 = fg7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        sy9Var.a(new ty9(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        sy9Var.a(new uy9(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                h6a h6aVar = (h6a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = h6aVar.W;
                ArrayList t0 = ov6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String J3 = gl.J3(str7);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = gl.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new e6a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = ov6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = gl.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = ov6.d0(i3).m0(ov6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new e6a(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i++;
                    }
                }
                runnable.run();
                break;
            case 8:
                h6a h6aVar2 = (h6a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                vl.g(h6aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                wza wzaVar = (wza) this.c;
                Long l2 = (Long) this.d;
                qz4[] qz4VarArr = (qz4[]) this.b;
                x01 x01Var = (x01) obj;
                x01Var.d();
                wzaVar.f1(l2.longValue(), new lq7((Object) wzaVar, (Object) x01Var, (Object) qz4VarArr, (byte) 11));
                break;
            case 10:
                wza wzaVar2 = (wza) this.c;
                x01 x01Var2 = (x01) this.d;
                qz4 qz4Var = (qz4) this.b;
                String str8 = (String) obj;
                x01Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (qz4Var != null ? new p31(qz4Var.c, wzaVar2.H0) : wzaVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (qz4Var != null) {
                            qz4Var.dismiss();
                        }
                        wzaVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof cwc) {
                            ((cwc) S).V0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                wza wzaVar3 = (wza) this.c;
                x01 x01Var3 = (x01) this.d;
                qz4[] qz4VarArr2 = (qz4[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                x01Var3.b();
                qz4VarArr2[0].dismiss();
                if (tL_error != null) {
                    gl.d3(new bca((Object) wzaVar3, (Object) tL_error, (byte) 19));
                    break;
                } else {
                    wzaVar3.dismiss();
                    break;
                }
            case 12:
                hd hdVar = (hd) this.c;
                hd hdVar2 = (hd) this.d;
                w9b w9bVar = (w9b) this.b;
                hdVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    hdVar2.dismiss();
                    break;
                } else {
                    w9bVar.setErrorText(".");
                    gl.B3(-6.0f, w9bVar, null);
                    jx0.E.a();
                    gl.F3(w9bVar);
                    break;
                }
            case 13:
                hd hdVar3 = (hd) this.c;
                shc shcVar2 = (shc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                hdVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    shcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                cj5 cj5Var = (cj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    cj5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                o51 o51Var = (o51) this.c;
                wo7[] wo7VarArr = (wo7[]) this.d;
                ysb ysbVar = (ysb) this.b;
                String str9 = (String) obj;
                o51Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        wo7VarArr[0].dismiss();
                        break;
                    } else {
                        new p31(wo7VarArr[0].E, ysbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((ryc) this.c).e0((shc) this.d, (j65) this.b, (s55) obj);
                break;
            case 17:
                vzc vzcVar = (vzc) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!vzcVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(vzcVar.f, cVar.y())) {
                        vzcVar.h = false;
                        vzcVar.a0.setLoading(false);
                        p31.b0(vzcVar).f0(TextUtils.isEmpty(str10) ? ve6.M0(2131742662, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        k55 k55Var = new k55(cVar, str10, vzcVar.e, null, new zu0(vzcVar, cVar, user2, str10));
                        cVar.D0(k55Var);
                        vzcVar.n = new ql4(k55Var, (byte) 24);
                        break;
                    }
                }
                break;
            case 18:
                ((tz8) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                o51 o51Var2 = (o51) this.c;
                wo7 wo7Var = (wo7) this.d;
                ysb ysbVar2 = (ysb) this.b;
                String str11 = (String) obj;
                o51Var2.setLoading(false);
                if (str11 == null) {
                    wo7Var.dismiss();
                    break;
                } else {
                    p31.d0(str11, wo7Var.E, ysbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ lq7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ lq7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ lq7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
