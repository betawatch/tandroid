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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv7 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dv7(h7d h7dVar, cqc cqcVar, c cVar, y95 y95Var) {
        this.a = (byte) 20;
        this.c = h7dVar;
        this.d = cqcVar;
        this.b = y95Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        lhb lhbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        byte b2 = 10;
        int i = R.raw.contact_check;
        byte b3 = 1;
        int i2 = 0;
        switch (b) {
            case 0:
                hv7 hv7Var = (hv7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (hv7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", yx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = znc.h(hv7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                u03 u03Var = new u03();
                                u03Var.a = split[2];
                                String str3 = split[0];
                                u03Var.c = str3;
                                u03Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(u03Var);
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
                                            String str5 = ((u03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ho4.x("+", str5, str2);
                                            i2 = 1;
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = ho4.x("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    hv7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                l38.x((TL_stars.TL_starGiftUnique) this.c, wi6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749514 : ((Boolean) this.d).booleanValue() ? 2131749511 : 2131749512, (String) this.b), null);
                break;
            case 2:
                gg8 gg8Var = (gg8) this.c;
                qob qobVar = (qob) this.d;
                n83 n83Var = (n83) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                l14 l14Var = new l14(qobVar.f, gg8Var.getContext(), n83Var, arrayList3);
                rg8 rg8Var = gg8Var.z0.r1;
                if (rg8Var != null) {
                    ((hob) rg8Var).h(l14Var);
                    break;
                }
                break;
            case 3:
                qg8 qg8Var = (qg8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                cqc cqcVar = (cqc) obj;
                vg8 vg8Var = qg8Var.x;
                if (!(storyItem instanceof khb) || (lhbVar = ((khb) storyItem).a) == null) {
                    TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
                    tLMethod_stories_getStoriesByID.peer = pk7.u1(vg8Var.d2).l1(storyItem.dialogId);
                    tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(vg8Var.d2).sendRequest(tLMethod_stories_getStoriesByID, new lc8(qg8Var, storyItem, cqcVar, b3));
                    break;
                } else {
                    w38 w38Var = new w38(lhbVar, storyItem2, cqcVar, b2);
                    if (lhbVar.F != 0) {
                        ConnectionsManager.getInstance(lhbVar.c).cancelRequest(lhbVar.F, true);
                        lhbVar.F = 0;
                    }
                    lhbVar.C = false;
                    lhbVar.D = false;
                    lhbVar.H(w38Var);
                    break;
                }
            case 4:
                qg8 qg8Var2 = (qg8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                n83 n83Var2 = (n83) this.b;
                shb shbVar = (shb) obj;
                vg8 vg8Var2 = qg8Var2.x;
                vg8Var2.t1.b(shbVar.a, vg8Var2.c1, storyItem3);
                o40.w(wi6.a0(null, null, 2131744212, shbVar.b), new j41(vg8Var2.D0, n83Var2), R.raw.contact_check, 36);
                break;
            case 5:
                d39 d39Var = (d39) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i3 = jca.i(tL_messages_stickerSet, num + "️⃣");
                    if (i3 == null) {
                        i3 = jca.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i3 == null) {
                        String[] strArr = g39.s;
                        zf4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i3);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    f39 f39Var = new f39(null);
                    d39Var.e.add(f39Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    f39Var.h1 = new e39(new Runnable[]{new d09(d39Var, f39Var, b2)});
                    f39Var.b0(gu5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    f39Var.H();
                    hashMap3.put(num2, f39Var);
                }
                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Integer num3 = (Integer) arrayList4.get(i4);
                    num3.getClass();
                    d39Var.d.add((f39) hashMap3.get(num3));
                }
                d39Var.g[0] = true;
                d39Var.a();
                break;
            case 6:
                t4a t4aVar = (t4a) this.c;
                pk7 pk7Var = (pk7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    t4aVar.a(null);
                    break;
                } else {
                    TLObject d2 = pk7Var.d2(l.longValue());
                    if (d2 instanceof TLRPC.User) {
                        t4aVar.a(new u4a(str6, (TLRPC.User) d2));
                        break;
                    } else if (d2 instanceof TLRPC.Chat) {
                        t4aVar.a(new v4a(str6, (TLRPC.Chat) d2));
                        break;
                    }
                }
                break;
            case 7:
                jca jcaVar = (jca) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = jcaVar.W;
                ArrayList u0 = uz6.e0(i5).u0(5);
                HashSet hashSet2 = new HashSet();
                String M3 = bm.M3(str7);
                String concat = " ".concat(M3);
                if (u0 != null) {
                    for (int i6 = 0; i6 < u0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String M32 = bm.M3(tL_messages_stickerSet2.set.title);
                            if (M32.startsWith(M3) || M32.contains(concat)) {
                                arrayList5.add(new gca(M32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = uz6.e0(i5).t0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String M33 = bm.M3(stickerSetCovered.set.title);
                            if (M33.startsWith(M3) || M33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = uz6.e0(i5).n0(uz6.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new gca(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                break;
            case 8:
                jca jcaVar2 = (jca) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                qm.g(jcaVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj2 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                o6b o6bVar = (o6b) this.c;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                co9 co9Var = (co9) this.b;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    o6bVar.T2.add(starGift.slug);
                }
                co9Var.a(bool2);
                break;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                pv0 pv0Var = (pv0) this.d;
                int[] iArr = (int[]) this.b;
                Boolean bool3 = (Boolean) obj;
                if (!zArr[0]) {
                    if (bool3.booleanValue()) {
                        int i7 = iArr[0] - 1;
                        iArr[0] = i7;
                        if (i7 == 0) {
                            pv0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr[0] = true;
                        pv0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 11:
                o6b o6bVar2 = (o6b) this.c;
                Long l2 = (Long) this.d;
                e35[] e35VarArr = (e35[]) this.b;
                r11 r11Var = (r11) obj;
                r11Var.d();
                o6bVar2.j1(l2.longValue(), new dv7((Object) o6bVar2, (Object) r11Var, (Object) e35VarArr, (byte) 14));
                break;
            case 12:
                o6b o6bVar3 = (o6b) this.c;
                r11 r11Var2 = (r11) this.d;
                e35 e35Var = (e35) this.b;
                String str8 = (String) obj;
                r11Var2.b();
                if (!c.P(str8)) {
                    if (str8 != null) {
                        (e35Var != null ? new j41(e35Var.c, o6bVar3.H0) : o6bVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (e35Var != null) {
                            e35Var.dismiss();
                        }
                        o6bVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof s4d) {
                            ((s4d) T).X0();
                            break;
                        }
                    }
                }
                break;
            case 13:
                o6b o6bVar4 = (o6b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                dv7 dv7Var = (dv7) this.b;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    o6bVar4.S2.add(tL_starGiftUnique.slug);
                }
                dv7Var.a(bool4);
                break;
            case 14:
                o6b o6bVar5 = (o6b) this.c;
                r11 r11Var3 = (r11) this.d;
                e35[] e35VarArr2 = (e35[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                r11Var3.b();
                e35VarArr2[0].dismiss();
                if (tL_error != null) {
                    bm.g3(new qma((Object) o6bVar5, (Object) tL_error, (byte) 23));
                    break;
                } else {
                    o6bVar5.dismiss();
                    break;
                }
            case 15:
                de deVar = (de) this.c;
                de deVar2 = (de) this.d;
                qgb qgbVar = (qgb) this.b;
                deVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    deVar2.dismiss();
                    break;
                } else {
                    qgbVar.setErrorText(".");
                    bm.E3(-6.0f, qgbVar, null);
                    cy0.E.a();
                    bm.I3(qgbVar);
                    break;
                }
            case 16:
                de deVar3 = (de) this.c;
                cqc cqcVar2 = (cqc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                deVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    cqcVar2.a(inputPeer);
                    break;
                }
                break;
            case 17:
                cpc cpcVar = (cpc) this.c;
                h95 h95Var = (h95) this.d;
                String str9 = (String) this.b;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    cv4 cv4Var = cpcVar.c;
                    if (!cv4Var.I) {
                        int i8 = cpcVar.b;
                        String str10 = cpcVar.d;
                        d0 d0Var = new d0(cv4Var, i8, b3);
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = str10;
                        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        ConnectionsManager.getInstance(i8).sendRequest(tLMethod_fragment_getCollectibleInfo, new v75(d0Var, b3));
                    }
                }
                if (bool5.booleanValue() || !h95Var.m) {
                    j41 k = epc.k();
                    if (!bool5.booleanValue()) {
                        i = R.raw.error;
                    }
                    o40.w(wi6.a0(null, null, bool5.booleanValue() ? 2131750442 : 2131750441, str9), k, i, 36);
                    break;
                } else {
                    epc.j(epc.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                zm5 zm5Var = (zm5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    zm5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 19:
                l61 l61Var = (l61) this.c;
                ct7[] ct7VarArr = (ct7[]) this.d;
                k0c k0cVar = (k0c) this.b;
                String str11 = (String) obj;
                l61Var.setLoading(false);
                if (!c.P(str11)) {
                    if (TextUtils.isEmpty(str11)) {
                        ct7VarArr[0].dismiss();
                        break;
                    } else {
                        new j41(ct7VarArr[0].E, k0cVar).f0(str11, false);
                        break;
                    }
                }
                break;
            case 20:
                ((h7d) this.c).f0((cqc) this.d, (y95) this.b, (j95) obj);
                break;
            case 21:
                m8d m8dVar = (m8d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str12 = (String) obj;
                if (!m8dVar.r) {
                    if (TextUtils.isEmpty(str12) || !c.b(m8dVar.f, cVar.A())) {
                        m8dVar.h = false;
                        m8dVar.a0.setLoading(false);
                        j41.b0(m8dVar).f0(TextUtils.isEmpty(str12) ? wi6.M0(2131742489, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        b95 b95Var = new b95(cVar, str12, m8dVar.e, null, new sv0(m8dVar, cVar, user2, str12));
                        cVar.H0(b95Var);
                        m8dVar.n = new mn4(b95Var, (byte) 27);
                        break;
                    }
                }
                break;
            case 22:
                ((d69) ((View) obj)).x((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                l61 l61Var2 = (l61) this.c;
                ct7 ct7Var = (ct7) this.d;
                k0c k0cVar2 = (k0c) this.b;
                String str13 = (String) obj;
                l61Var2.setLoading(false);
                if (str13 == null) {
                    ct7Var.dismiss();
                    break;
                } else {
                    j41.d0(str13, ct7Var.E, k0cVar2);
                    break;
                }
        }
    }

    public /* synthetic */ dv7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ dv7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ dv7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 22;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
