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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut7 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ut7(n3d n3dVar, qmc qmcVar, c cVar, n95 n95Var) {
        this.a = (byte) 16;
        this.c = n3dVar;
        this.d = qmcVar;
        this.b = n95Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x068b A[SYNTHETIC] */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Intent intent;
        int i;
        String str;
        int min;
        BufferedReader bufferedReader;
        lfb lfbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 4;
        int i2 = 0;
        switch (this.a) {
            case 0:
                yt7 yt7Var = (yt7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (yt7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", by2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    int i3 = 2;
                    if (str2.startsWith("+")) {
                        i = 2;
                    } else {
                        TLRPC.User f = wkc.h(yt7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            e = e;
                            i = i3;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                x03 x03Var = new x03();
                                x03Var.a = split[i3];
                                String str3 = split[0];
                                x03Var.c = str3;
                                i = i3;
                                try {
                                    x03Var.d = split[1];
                                    List list = (List) hashMap.get(str3);
                                    if (list == null) {
                                        String str4 = split[0];
                                        ArrayList arrayList3 = new ArrayList();
                                        hashMap.put(str4, arrayList3);
                                        list = arrayList3;
                                    }
                                    list.add(x03Var);
                                    i3 = i;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } else {
                                i = i3;
                                bufferedReader.close();
                                if (f != null || (str = f.phone) == null) {
                                    str = "";
                                }
                                min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str.substring(0, min));
                                        if (list2 == null || list2.size() <= 0) {
                                            min--;
                                        } else {
                                            String str5 = ((x03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = go4.x("+", str5, str2);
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
                                    str2 = go4.x("+", upperCase, str2);
                                }
                            }
                            e = e2;
                            zf4.g(e, true);
                            if (f != null) {
                            }
                            str = "";
                            min = Math.min(4, str.length());
                            while (true) {
                                if (min >= 1) {
                                }
                                min--;
                            }
                            if (i2 == 0) {
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", Integer.valueOf(i));
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    yt7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                s18.x((TL_stars.TL_starGiftUnique) this.c, fi6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749551 : ((Boolean) this.d).booleanValue() ? 2131749548 : 2131749549, (String) this.b), null);
                break;
            case 2:
                le8 le8Var = (le8) this.c;
                gmb gmbVar = (gmb) this.d;
                s83 s83Var = (s83) this.b;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((TLRPC.InputStickerSet) obj);
                j14 j14Var = new j14(gmbVar.f, le8Var.getContext(), s83Var, arrayList4);
                xe8 xe8Var = le8Var.z0.r1;
                if (xe8Var != null) {
                    ((xlb) xe8Var).h(j14Var);
                    break;
                }
                break;
            case 3:
                we8 we8Var = (we8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                qmc qmcVar = (qmc) obj;
                bf8 bf8Var = we8Var.x;
                if (!(storyItem instanceof kfb) || (lfbVar = ((kfb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = ij7.s1(bf8Var.d2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(bf8Var.d2).sendRequest(tL_stories_getStoriesByID, new uc5(we8Var, storyItem, qmcVar, (byte) 28));
                    break;
                } else {
                    ra8 ra8Var = new ra8(lfbVar, storyItem2, qmcVar, b);
                    if (lfbVar.F != 0) {
                        ConnectionsManager.getInstance(lfbVar.c).cancelRequest(lfbVar.F, true);
                        lfbVar.F = 0;
                    }
                    lfbVar.C = false;
                    lfbVar.D = false;
                    lfbVar.H(ra8Var);
                    break;
                }
                break;
            case 4:
                we8 we8Var2 = (we8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                s83 s83Var2 = (s83) this.b;
                sfb sfbVar = (sfb) obj;
                bf8 bf8Var2 = we8Var2.x;
                bf8Var2.t1.b(sfbVar.a, bf8Var2.c1, storyItem3);
                o40.w(fi6.a0(null, null, 2131744291, sfbVar.b), new m41(bf8Var2.D0, s83Var2), R.raw.contact_check, 36);
                break;
            case 5:
                m19 m19Var = (m19) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList5 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = jaa.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = jaa.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = p19.s;
                        zf4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    o19 o19Var = new o19(null);
                    m19Var.e.add(o19Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    o19Var.h1 = new n19(new Runnable[]{new j09(m19Var, o19Var, b)});
                    o19Var.d0(qt5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    o19Var.I();
                    hashMap3.put(num2, o19Var);
                }
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    Integer num3 = (Integer) arrayList5.get(i4);
                    num3.getClass();
                    m19Var.d.add((o19) hashMap3.get(num3));
                }
                m19Var.g[0] = true;
                m19Var.a();
                break;
            case 6:
                t2a t2aVar = (t2a) this.c;
                ij7 ij7Var = (ij7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    t2aVar.a(null);
                    break;
                } else {
                    TLObject b2 = ij7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        t2aVar.a(new u2a(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        t2aVar.a(new v2a(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                jaa jaaVar = (jaa) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = jaaVar.W;
                ArrayList t0 = my6.d0(i5).t0(5);
                HashSet hashSet2 = new HashSet();
                String L3 = bm.L3(str7);
                String concat = " ".concat(L3);
                if (t0 != null) {
                    for (int i6 = 0; i6 < t0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String L32 = bm.L3(tL_messages_stickerSet2.set.title);
                            if (L32.startsWith(L3) || L32.contains(concat)) {
                                arrayList6.add(new gaa(L32));
                                arrayList6.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = my6.d0(i5).t0[1];
                if (arrayList7 != null) {
                    while (i2 < arrayList7.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList7.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String L33 = bm.L3(stickerSetCovered.set.title);
                            if (L33.startsWith(L3) || L33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = my6.d0(i5).m0(my6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new gaa(stickerSetCovered.set.title));
                                    arrayList6.addAll(arrayList);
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
                jaa jaaVar2 = (jaa) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                qm.g(jaaVar2.W).f(arrayList8);
                int size = arrayList8.size();
                while (i2 < size) {
                    Object obj2 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                p4b p4bVar = (p4b) this.c;
                Long l2 = (Long) this.d;
                r25[] r25VarArr = (r25[]) this.b;
                u11 u11Var = (u11) obj;
                u11Var.d();
                p4bVar.g1(l2.longValue(), new ut7((Object) p4bVar, (Object) u11Var, (Object) r25VarArr, (byte) 10));
                break;
            case 10:
                p4b p4bVar2 = (p4b) this.c;
                u11 u11Var2 = (u11) this.d;
                r25[] r25VarArr2 = (r25[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                u11Var2.b();
                r25VarArr2[0].dismiss();
                if (tL_error != null) {
                    bm.f3(new hra((Object) p4bVar2, (Object) tL_error, (byte) 14));
                    break;
                } else {
                    p4bVar2.dismiss();
                    break;
                }
            case 11:
                p4b p4bVar3 = (p4b) this.c;
                u11 u11Var3 = (u11) this.d;
                r25 r25Var = (r25) this.b;
                String str8 = (String) obj;
                u11Var3.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (r25Var != null ? new m41(r25Var.c, p4bVar3.H0) : p4bVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (r25Var != null) {
                            r25Var.dismiss();
                        }
                        p4bVar3.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof z0d) {
                            ((z0d) S).X0();
                            break;
                        }
                    }
                }
                break;
            case 12:
                de deVar = (de) this.c;
                de deVar2 = (de) this.d;
                peb pebVar = (peb) this.b;
                deVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    deVar2.dismiss();
                    break;
                } else {
                    pebVar.setErrorText(".");
                    bm.D3(-6.0f, pebVar, null);
                    gy0.E.a();
                    bm.H3(pebVar);
                    break;
                }
            case 13:
                de deVar3 = (de) this.c;
                qmc qmcVar2 = (qmc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                deVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qmcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                jm5 jm5Var = (jm5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    jm5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                o61 o61Var = (o61) this.c;
                ur7[] ur7VarArr = (ur7[]) this.d;
                rxb rxbVar = (rxb) this.b;
                String str9 = (String) obj;
                o61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        ur7VarArr[0].dismiss();
                        break;
                    } else {
                        new m41(ur7VarArr[0].E, rxbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((n3d) this.c).g0((qmc) this.d, (n95) this.b, (w85) obj);
                break;
            case 17:
                r4d r4dVar = (r4d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!r4dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(r4dVar.f, cVar.y())) {
                        r4dVar.h = false;
                        r4dVar.a0.setLoading(false);
                        m41.b0(r4dVar).f0(TextUtils.isEmpty(str10) ? fi6.M0(2131742572, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        o85 o85Var = new o85(cVar, str10, r4dVar.e, null, new wv0(r4dVar, cVar, user2, str10));
                        cVar.E0(o85Var);
                        r4dVar.n = new il4(o85Var, (byte) 27);
                        break;
                    }
                }
                break;
            case 18:
                ((d49) ((View) obj)).z((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                o61 o61Var2 = (o61) this.c;
                ur7 ur7Var = (ur7) this.d;
                rxb rxbVar2 = (rxb) this.b;
                String str11 = (String) obj;
                o61Var2.setLoading(false);
                if (str11 == null) {
                    ur7Var.dismiss();
                    break;
                } else {
                    m41.d0(str11, ur7Var.E, rxbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ ut7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ ut7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ut7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
