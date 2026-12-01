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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq7 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mq7(syc sycVar, vhc vhcVar, c cVar, i65 i65Var) {
        this.a = (byte) 16;
        this.c = sycVar;
        this.d = vhcVar;
        this.b = i65Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        rab rabVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                qq7 qq7Var = (qq7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (qq7Var.a.getParentActivity() != null) {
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
                        TLRPC.User f = dgc.h(qq7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            zd4.g(e, true);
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
                                            str2 = rw6.o("+", str5, str2);
                                            b = 1;
                                        }
                                    }
                                }
                                if (b == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = rw6.o("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    qq7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                qx7.v((TL_stars.TL_starGiftUnique) this.c, ue6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749573 : ((Boolean) this.d).booleanValue() ? 2131749570 : 2131749571, (String) this.b));
                break;
            case 2:
                ha8 ha8Var = (ha8) this.c;
                ohb ohbVar = (ohb) this.d;
                d73 d73Var = (d73) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                tz3 tz3Var = new tz3(ohbVar.f, ha8Var.getContext(), d73Var, arrayList3);
                ta8 ta8Var = ha8Var.z0.G1;
                if (ta8Var != null) {
                    ((fhb) ta8Var).h(tz3Var);
                    break;
                }
                break;
            case 3:
                sa8 sa8Var = (sa8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                vhc vhcVar = (vhc) obj;
                ya8 ya8Var = sa8Var.x;
                if (!(storyItem instanceof qab) || (rabVar = ((qab) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = fg7.s1(ya8Var.s2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(ya8Var.s2).sendRequest(tL_stories_getStoriesByID, new k95(sa8Var, storyItem, vhcVar, (byte) 28));
                    break;
                } else {
                    la8 la8Var = new la8(rabVar, storyItem2, vhcVar, b);
                    if (rabVar.F != 0) {
                        ConnectionsManager.getInstance(rabVar.c).cancelRequest(rabVar.F, true);
                        rabVar.F = 0;
                    }
                    rabVar.C = false;
                    rabVar.D = false;
                    rabVar.H(la8Var);
                    break;
                }
                break;
            case 4:
                sa8 sa8Var2 = (sa8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                d73 d73Var2 = (d73) this.b;
                yab yabVar = (yab) obj;
                ya8 ya8Var2 = sa8Var2.x;
                ya8Var2.I1.b(yabVar.a, ya8Var2.r1, storyItem3);
                m00.v(ue6.a0(null, null, 2131744378, yabVar.b), new p31(ya8Var2.S0, d73Var2), R.raw.contact_check, 36);
                break;
            case 5:
                dx8 dx8Var = (dx8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = i6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = i6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = gx8.s;
                        zd4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    fx8 fx8Var = new fx8(null);
                    dx8Var.e.add(fx8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    fx8Var.h1 = new ex8(new Runnable[]{new yr8(dx8Var, fx8Var, (byte) 21)});
                    fx8Var.d0(iq5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    fx8Var.I();
                    hashMap3.put(num2, fx8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    dx8Var.d.add((fx8) hashMap3.get(num3));
                }
                dx8Var.g[0] = true;
                dx8Var.a();
                break;
            case 6:
                ty9 ty9Var = (ty9) this.c;
                fg7 fg7Var = (fg7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    ty9Var.a(null);
                    break;
                } else {
                    TLObject b2 = fg7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        ty9Var.a(new uy9(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        ty9Var.a(new vy9(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                i6a i6aVar = (i6a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = i6aVar.W;
                ArrayList t0 = nv6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String J3 = gl.J3(str7);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = gl.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new f6a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = nv6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i5);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = gl.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = nv6.d0(i3).m0(nv6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new f6a(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                    }
                }
                runnable.run();
                break;
            case 8:
                i6a i6aVar2 = (i6a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                vl.g(i6aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                xza xzaVar = (xza) this.c;
                Long l2 = (Long) this.d;
                pz4[] pz4VarArr = (pz4[]) this.b;
                x01 x01Var = (x01) obj;
                x01Var.d();
                xzaVar.f1(l2.longValue(), new mq7((Object) xzaVar, (Object) x01Var, (Object) pz4VarArr, (byte) 11));
                break;
            case 10:
                xza xzaVar2 = (xza) this.c;
                x01 x01Var2 = (x01) this.d;
                pz4 pz4Var = (pz4) this.b;
                String str8 = (String) obj;
                x01Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (pz4Var != null ? new p31(pz4Var.c, xzaVar2.H0) : xzaVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (pz4Var != null) {
                            pz4Var.dismiss();
                        }
                        xzaVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof dwc) {
                            ((dwc) S).W0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                xza xzaVar3 = (xza) this.c;
                x01 x01Var3 = (x01) this.d;
                pz4[] pz4VarArr2 = (pz4[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                x01Var3.b();
                pz4VarArr2[0].dismiss();
                if (tL_error != null) {
                    gl.d3(new vba((Object) xzaVar3, (Object) tL_error, (byte) 20));
                    break;
                } else {
                    xzaVar3.dismiss();
                    break;
                }
            case 12:
                hd hdVar = (hd) this.c;
                hd hdVar2 = (hd) this.d;
                x9b x9bVar = (x9b) this.b;
                hdVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    hdVar2.dismiss();
                    break;
                } else {
                    x9bVar.setErrorText(".");
                    gl.B3(-6.0f, x9bVar, null);
                    jx0.E.a();
                    gl.F3(x9bVar);
                    break;
                }
            case 13:
                hd hdVar3 = (hd) this.c;
                vhc vhcVar2 = (vhc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                hdVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    vhcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                bj5 bj5Var = (bj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    bj5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                o51 o51Var = (o51) this.c;
                wo7[] wo7VarArr = (wo7[]) this.d;
                atb atbVar = (atb) this.b;
                String str9 = (String) obj;
                o51Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        wo7VarArr[0].dismiss();
                        break;
                    } else {
                        new p31(wo7VarArr[0].E, atbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((syc) this.c).f0((vhc) this.d, (i65) this.b, (r55) obj);
                break;
            case 17:
                xzc xzcVar = (xzc) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!xzcVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(xzcVar.f, cVar.y())) {
                        xzcVar.h = false;
                        xzcVar.a0.setLoading(false);
                        p31.b0(xzcVar).f0(TextUtils.isEmpty(str10) ? ue6.M0(2131742660, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        j55 j55Var = new j55(cVar, str10, xzcVar.e, null, new zu0(xzcVar, cVar, user2, str10));
                        cVar.D0(j55Var);
                        xzcVar.n = new lj4(j55Var, (byte) 26);
                        break;
                    }
                }
                break;
            case 18:
                ((uz8) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                o51 o51Var2 = (o51) this.c;
                wo7 wo7Var = (wo7) this.d;
                atb atbVar2 = (atb) this.b;
                String str11 = (String) obj;
                o51Var2.setLoading(false);
                if (str11 == null) {
                    wo7Var.dismiss();
                    break;
                } else {
                    p31.d0(str11, wo7Var.E, atbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ mq7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ mq7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ mq7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
