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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr7 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cr7(nzc nzcVar, qic qicVar, c cVar, d75 d75Var) {
        this.a = (byte) 16;
        this.c = nzcVar;
        this.d = qicVar;
        this.b = d75Var;
    }

    @Override // qic
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        kbb kbbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                gr7 gr7Var = (gr7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (gr7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", ix2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = ygc.h(gr7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                d03 d03Var = new d03();
                                d03Var.a = split[2];
                                String str3 = split[0];
                                d03Var.c = str3;
                                d03Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(d03Var);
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
                                            String str5 = ((d03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = jg4.y("+", str5, str2);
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
                                    str2 = jg4.y("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    gr7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                gy7.v((TL_stars.TL_starGiftUnique) this.c, pf6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749573 : ((Boolean) this.d).booleanValue() ? 2131749570 : 2131749571, (String) this.b));
                break;
            case 2:
                xa8 xa8Var = (xa8) this.c;
                hib hibVar = (hib) this.d;
                w73 w73Var = (w73) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                o04 o04Var = new o04(hibVar.f, xa8Var.getContext(), w73Var, arrayList3);
                jb8 jb8Var = xa8Var.z0.K1;
                if (jb8Var != null) {
                    ((yhb) jb8Var).h(o04Var);
                    break;
                }
                break;
            case 3:
                ib8 ib8Var = (ib8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                qic qicVar = (qic) obj;
                ob8 ob8Var = ib8Var.x;
                if (!(storyItem instanceof jbb) || (kbbVar = ((jbb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = zg7.s1(ob8Var.w2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(ob8Var.w2).sendRequest(tL_stories_getStoriesByID, new fa5(ib8Var, storyItem, qicVar, (byte) 28));
                    break;
                } else {
                    bb8 bb8Var = new bb8(kbbVar, storyItem2, qicVar, b);
                    if (kbbVar.F != 0) {
                        ConnectionsManager.getInstance(kbbVar.c).cancelRequest(kbbVar.F, true);
                        kbbVar.F = 0;
                    }
                    kbbVar.C = false;
                    kbbVar.D = false;
                    kbbVar.H(bb8Var);
                    break;
                }
                break;
            case 4:
                ib8 ib8Var2 = (ib8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                w73 w73Var2 = (w73) this.b;
                rbb rbbVar = (rbb) obj;
                ob8 ob8Var2 = ib8Var2.x;
                ob8Var2.M1.b(rbbVar.a, ob8Var2.v1, storyItem3);
                z00.v(pf6.a0(null, null, 2131744374, rbbVar.b), new b41(ob8Var2.W0, w73Var2), R.raw.contact_check, 36);
                break;
            case 5:
                ux8 ux8Var = (ux8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = y6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = y6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = xx8.s;
                        ve4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    wx8 wx8Var = new wx8(null);
                    ux8Var.e.add(wx8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    wx8Var.h1 = new vx8(new Runnable[]{new ns8(ux8Var, wx8Var, (byte) 21)});
                    wx8Var.d0(dr5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    wx8Var.I();
                    hashMap3.put(num2, wx8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    ux8Var.d.add((wx8) hashMap3.get(num3));
                }
                ux8Var.g[0] = true;
                ux8Var.a();
                break;
            case 6:
                jz9 jz9Var = (jz9) this.c;
                zg7 zg7Var = (zg7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    jz9Var.a(null);
                    break;
                } else {
                    TLObject b2 = zg7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        jz9Var.a(new kz9(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        jz9Var.a(new lz9(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                y6a y6aVar = (y6a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = y6aVar.W;
                ArrayList t0 = hw6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String J3 = ol.J3(str7);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = ol.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new v6a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = hw6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i5);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = ol.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = hw6.d0(i3).m0(hw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new v6a(stickerSetCovered.set.title));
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
                y6a y6aVar2 = (y6a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                dm.g(y6aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                q0b q0bVar = (q0b) this.c;
                Long l2 = (Long) this.d;
                k05[] k05VarArr = (k05[]) this.b;
                j11 j11Var = (j11) obj;
                j11Var.d();
                q0bVar.f1(l2.longValue(), new cr7((Object) q0bVar, (Object) j11Var, (Object) k05VarArr, (byte) 11));
                break;
            case 10:
                q0b q0bVar2 = (q0b) this.c;
                j11 j11Var2 = (j11) this.d;
                k05 k05Var = (k05) this.b;
                String str8 = (String) obj;
                j11Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (k05Var != null ? new b41(k05Var.c, q0bVar2.H0) : q0bVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (k05Var != null) {
                            k05Var.dismiss();
                        }
                        q0bVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof ywc) {
                            ((ywc) S).W0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                q0b q0bVar3 = (q0b) this.c;
                j11 j11Var3 = (j11) this.d;
                k05[] k05VarArr2 = (k05[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                j11Var3.b();
                k05VarArr2[0].dismiss();
                if (tL_error != null) {
                    ol.d3(new kca((Object) q0bVar3, (Object) tL_error, (byte) 20));
                    break;
                } else {
                    q0bVar3.dismiss();
                    break;
                }
            case 12:
                pd pdVar = (pd) this.c;
                pd pdVar2 = (pd) this.d;
                qab qabVar = (qab) this.b;
                pdVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    pdVar2.dismiss();
                    break;
                } else {
                    qabVar.setErrorText(".");
                    ol.B3(-6.0f, qabVar, null);
                    vx0.E.a();
                    ol.F3(qabVar);
                    break;
                }
            case 13:
                pd pdVar3 = (pd) this.c;
                qic qicVar2 = (qic) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                pdVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qicVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                wj5 wj5Var = (wj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    wj5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                a61 a61Var = (a61) this.c;
                mp7[] mp7VarArr = (mp7[]) this.d;
                stb stbVar = (stb) this.b;
                String str9 = (String) obj;
                a61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        mp7VarArr[0].dismiss();
                        break;
                    } else {
                        new b41(mp7VarArr[0].E, stbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((nzc) this.c).f0((qic) this.d, (d75) this.b, (m65) obj);
                break;
            case 17:
                s0d s0dVar = (s0d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!s0dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(s0dVar.f, cVar.y())) {
                        s0dVar.h = false;
                        s0dVar.a0.setLoading(false);
                        b41.b0(s0dVar).f0(TextUtils.isEmpty(str10) ? pf6.M0(2131742656, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        e65 e65Var = new e65(cVar, str10, s0dVar.e, null, new lv0(s0dVar, cVar, user2, str10));
                        cVar.D0(e65Var);
                        s0dVar.n = new vl4(e65Var, (byte) 25);
                        break;
                    }
                }
                break;
            case 18:
                ((l09) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                a61 a61Var2 = (a61) this.c;
                mp7 mp7Var = (mp7) this.d;
                stb stbVar2 = (stb) this.b;
                String str11 = (String) obj;
                a61Var2.setLoading(false);
                if (str11 == null) {
                    mp7Var.dismiss();
                    break;
                } else {
                    b41.d0(str11, mp7Var.E, stbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ cr7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ cr7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ cr7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
