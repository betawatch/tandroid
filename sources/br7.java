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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class br7 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ br7(mzc mzcVar, pic picVar, c cVar, c75 c75Var) {
        this.a = (byte) 16;
        this.c = mzcVar;
        this.d = picVar;
        this.b = c75Var;
    }

    @Override // pic
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        jbb jbbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                fr7 fr7Var = (fr7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (fr7Var.a.getParentActivity() != null) {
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
                        TLRPC.User f = xgc.h(fr7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ue4.g(e, true);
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
                                            str2 = ig4.y("+", str5, str2);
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
                                    str2 = ig4.y("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    fr7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                fy7.v((TL_stars.TL_starGiftUnique) this.c, of6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749573 : ((Boolean) this.d).booleanValue() ? 2131749570 : 2131749571, (String) this.b));
                break;
            case 2:
                wa8 wa8Var = (wa8) this.c;
                gib gibVar = (gib) this.d;
                w73 w73Var = (w73) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                o04 o04Var = new o04(gibVar.f, wa8Var.getContext(), w73Var, arrayList3);
                ib8 ib8Var = wa8Var.z0.K1;
                if (ib8Var != null) {
                    ((xhb) ib8Var).h(o04Var);
                    break;
                }
                break;
            case 3:
                hb8 hb8Var = (hb8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                pic picVar = (pic) obj;
                nb8 nb8Var = hb8Var.x;
                if (!(storyItem instanceof ibb) || (jbbVar = ((ibb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = yg7.s1(nb8Var.w2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(nb8Var.w2).sendRequest(tL_stories_getStoriesByID, new ea5(hb8Var, storyItem, picVar, (byte) 28));
                    break;
                } else {
                    ab8 ab8Var = new ab8(jbbVar, storyItem2, picVar, b);
                    if (jbbVar.F != 0) {
                        ConnectionsManager.getInstance(jbbVar.c).cancelRequest(jbbVar.F, true);
                        jbbVar.F = 0;
                    }
                    jbbVar.C = false;
                    jbbVar.D = false;
                    jbbVar.H(ab8Var);
                    break;
                }
                break;
            case 4:
                hb8 hb8Var2 = (hb8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                w73 w73Var2 = (w73) this.b;
                qbb qbbVar = (qbb) obj;
                nb8 nb8Var2 = hb8Var2.x;
                nb8Var2.M1.b(qbbVar.a, nb8Var2.v1, storyItem3);
                z00.v(of6.a0(null, null, 2131744374, qbbVar.b), new b41(nb8Var2.W0, w73Var2), R.raw.contact_check, 36);
                break;
            case 5:
                tx8 tx8Var = (tx8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = x6a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = x6a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = wx8.s;
                        ue4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    vx8 vx8Var = new vx8(null);
                    tx8Var.e.add(vx8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    vx8Var.h1 = new ux8(new Runnable[]{new ms8(tx8Var, vx8Var, (byte) 21)});
                    vx8Var.d0(cr5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    vx8Var.I();
                    hashMap3.put(num2, vx8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    tx8Var.d.add((vx8) hashMap3.get(num3));
                }
                tx8Var.g[0] = true;
                tx8Var.a();
                break;
            case 6:
                iz9 iz9Var = (iz9) this.c;
                yg7 yg7Var = (yg7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    iz9Var.a(null);
                    break;
                } else {
                    TLObject b2 = yg7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        iz9Var.a(new jz9(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        iz9Var.a(new kz9(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                x6a x6aVar = (x6a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = x6aVar.W;
                ArrayList t0 = gw6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String J3 = ol.J3(str7);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = ol.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new u6a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = gw6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i5);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = ol.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = gw6.d0(i3).m0(gw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new u6a(stickerSetCovered.set.title));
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
                x6a x6aVar2 = (x6a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                dm.g(x6aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                p0b p0bVar = (p0b) this.c;
                Long l2 = (Long) this.d;
                j05[] j05VarArr = (j05[]) this.b;
                j11 j11Var = (j11) obj;
                j11Var.d();
                p0bVar.f1(l2.longValue(), new br7((Object) p0bVar, (Object) j11Var, (Object) j05VarArr, (byte) 11));
                break;
            case 10:
                p0b p0bVar2 = (p0b) this.c;
                j11 j11Var2 = (j11) this.d;
                j05 j05Var = (j05) this.b;
                String str8 = (String) obj;
                j11Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (j05Var != null ? new b41(j05Var.c, p0bVar2.H0) : p0bVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (j05Var != null) {
                            j05Var.dismiss();
                        }
                        p0bVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof xwc) {
                            ((xwc) S).W0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                p0b p0bVar3 = (p0b) this.c;
                j11 j11Var3 = (j11) this.d;
                j05[] j05VarArr2 = (j05[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                j11Var3.b();
                j05VarArr2[0].dismiss();
                if (tL_error != null) {
                    ol.d3(new jca((Object) p0bVar3, (Object) tL_error, (byte) 20));
                    break;
                } else {
                    p0bVar3.dismiss();
                    break;
                }
            case 12:
                pd pdVar = (pd) this.c;
                pd pdVar2 = (pd) this.d;
                pab pabVar = (pab) this.b;
                pdVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    pdVar2.dismiss();
                    break;
                } else {
                    pabVar.setErrorText(".");
                    ol.B3(-6.0f, pabVar, null);
                    vx0.E.a();
                    ol.F3(pabVar);
                    break;
                }
            case 13:
                pd pdVar3 = (pd) this.c;
                pic picVar2 = (pic) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                pdVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    picVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                vj5 vj5Var = (vj5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    vj5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                a61 a61Var = (a61) this.c;
                lp7[] lp7VarArr = (lp7[]) this.d;
                rtb rtbVar = (rtb) this.b;
                String str9 = (String) obj;
                a61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        lp7VarArr[0].dismiss();
                        break;
                    } else {
                        new b41(lp7VarArr[0].E, rtbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((mzc) this.c).f0((pic) this.d, (c75) this.b, (l65) obj);
                break;
            case 17:
                r0d r0dVar = (r0d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!r0dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(r0dVar.f, cVar.y())) {
                        r0dVar.h = false;
                        r0dVar.a0.setLoading(false);
                        b41.b0(r0dVar).f0(TextUtils.isEmpty(str10) ? of6.M0(2131742656, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        d65 d65Var = new d65(cVar, str10, r0dVar.e, null, new lv0(r0dVar, cVar, user2, str10));
                        cVar.D0(d65Var);
                        r0dVar.n = new ul4(d65Var, (byte) 25);
                        break;
                    }
                }
                break;
            case 18:
                ((k09) ((View) obj)).y((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                a61 a61Var2 = (a61) this.c;
                lp7 lp7Var = (lp7) this.d;
                rtb rtbVar2 = (rtb) this.b;
                String str11 = (String) obj;
                a61Var2.setLoading(false);
                if (str11 == null) {
                    lp7Var.dismiss();
                    break;
                } else {
                    b41.d0(str11, lp7Var.E, rtbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ br7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ br7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ br7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
