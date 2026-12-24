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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n18(wgd wgdVar, kyc kycVar, c cVar, pf5 pf5Var) {
        this.a = (byte) 20;
        this.c = wgdVar;
        this.d = kycVar;
        this.b = pf5Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        gpb gpbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        int i = R.raw.contact_check;
        byte b2 = 1;
        int i2 = 0;
        switch (b) {
            case 0:
                r18 r18Var = (r18) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (r18Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", j03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = hwc.h(r18Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                e33 e33Var = new e33();
                                e33Var.a = split[2];
                                String str3 = split[0];
                                e33Var.c = str3;
                                e33Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(e33Var);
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
                                            String str5 = ((e33) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = yz6.m("+", str5, str2);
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
                                    str2 = yz6.m("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    r18Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                z98.x((TL_stars.TL_starGiftUnique) this.c, xo6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749481 : ((Boolean) this.d).booleanValue() ? 2131749478 : 2131749479, (String) this.b), null);
                break;
            case 2:
                um8 um8Var = (um8) this.c;
                lwb lwbVar = (lwb) this.d;
                cb3 cb3Var = (cb3) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                o54 o54Var = new o54(lwbVar.f, um8Var.getContext(), cb3Var, arrayList3);
                fn8 fn8Var = um8Var.C0.u1;
                if (fn8Var != null) {
                    ((cwb) fn8Var).h(o54Var);
                    break;
                }
                break;
            case 3:
                en8 en8Var = (en8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                kyc kycVar = (kyc) obj;
                jn8 jn8Var = en8Var.x;
                if (!(storyItem instanceof epb) || (gpbVar = ((epb) storyItem).a) == null) {
                    TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
                    tLMethod_stories_getStoriesByID.peer = pq7.v1(jn8Var.g2).m1(storyItem.dialogId);
                    tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(jn8Var.g2).sendRequest(tLMethod_stories_getStoriesByID, new zi8(en8Var, storyItem, kycVar, b2));
                    break;
                } else {
                    r98 r98Var = new r98((Object) gpbVar, (Object) storyItem2, (Object) kycVar, (byte) 11);
                    if (gpbVar.F != 0) {
                        ConnectionsManager.getInstance(gpbVar.c).cancelRequest(gpbVar.F, true);
                        gpbVar.F = 0;
                    }
                    gpbVar.C = false;
                    gpbVar.D = false;
                    gpbVar.H(r98Var);
                    break;
                }
                break;
            case 4:
                en8 en8Var2 = (en8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                cb3 cb3Var2 = (cb3) this.b;
                npb npbVar = (npb) obj;
                jn8 jn8Var2 = en8Var2.x;
                jn8Var2.w1.b(npbVar.a, jn8Var2.f1, storyItem3);
                y50.w(xo6.a0(null, null, 2131744181, npbVar.b), new d61(jn8Var2.G0, cb3Var2), R.raw.contact_check, 36);
                break;
            case 5:
                v99 v99Var = (v99) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i3 = xja.i(tL_messages_stickerSet, num + "️⃣");
                    if (i3 == null) {
                        i3 = xja.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i3 == null) {
                        String[] strArr = y99.s;
                        tk4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i3);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    x99 x99Var = new x99(null);
                    v99Var.e.add(x99Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    x99Var.k1 = new w99(new Runnable[]{new l49(v99Var, x99Var, (byte) 22)});
                    x99Var.c0(xz5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    x99Var.H();
                    hashMap3.put(num2, x99Var);
                }
                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Integer num3 = (Integer) arrayList4.get(i4);
                    num3.getClass();
                    v99Var.d.add((x99) hashMap3.get(num3));
                }
                v99Var.g[0] = true;
                v99Var.a();
                break;
            case 6:
                dca dcaVar = (dca) this.c;
                pq7 pq7Var = (pq7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    dcaVar.a(null);
                    break;
                } else {
                    TLObject e2 = pq7Var.e2(l.longValue());
                    if (e2 instanceof TLRPC.User) {
                        dcaVar.a(new eca(str6, (TLRPC.User) e2));
                        break;
                    } else if (e2 instanceof TLRPC.Chat) {
                        dcaVar.a(new fca(str6, (TLRPC.Chat) e2));
                        break;
                    }
                }
                break;
            case 7:
                xja xjaVar = (xja) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = xjaVar.c0;
                ArrayList u0 = x57.e0(i5).u0(5);
                HashSet hashSet2 = new HashSet();
                String M3 = cn.M3(str7);
                String concat = " ".concat(M3);
                if (u0 != null) {
                    for (int i6 = 0; i6 < u0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String M32 = cn.M3(tL_messages_stickerSet2.set.title);
                            if (M32.startsWith(M3) || M32.contains(concat)) {
                                arrayList5.add(new uja(M32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = x57.e0(i5).w0[1];
                if (arrayList6 != null) {
                    while (i2 < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String M33 = cn.M3(stickerSetCovered.set.title);
                            if (M33.startsWith(M3) || M33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = x57.e0(i5).n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new uja(stickerSetCovered.set.title));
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
                xja xjaVar2 = (xja) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                rn.g(xjaVar2.c0).f(arrayList7);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj2 = arrayList7.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                meb mebVar = (meb) this.c;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                vh9 vh9Var = (vh9) this.b;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    mebVar.W2.add(starGift.slug);
                }
                vh9Var.a(bool2);
                break;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                gx0 gx0Var = (gx0) this.d;
                int[] iArr = (int[]) this.b;
                Boolean bool3 = (Boolean) obj;
                if (!zArr[0]) {
                    if (bool3.booleanValue()) {
                        int i7 = iArr[0] - 1;
                        iArr[0] = i7;
                        if (i7 == 0) {
                            gx0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr[0] = true;
                        gx0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 11:
                meb mebVar2 = (meb) this.c;
                Long l2 = (Long) this.d;
                g85[] g85VarArr = (g85[]) this.b;
                l31 l31Var = (l31) obj;
                l31Var.d();
                mebVar2.j1(l2.longValue(), new n18((Object) mebVar2, (Object) l31Var, (Object) g85VarArr, (byte) 14));
                break;
            case 12:
                meb mebVar3 = (meb) this.c;
                l31 l31Var2 = (l31) this.d;
                g85 g85Var = (g85) this.b;
                String str8 = (String) obj;
                l31Var2.b();
                if (!c.P(str8)) {
                    if (str8 != null) {
                        (g85Var != null ? new d61(g85Var.c, mebVar3.K0) : mebVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (g85Var != null) {
                            g85Var.dismiss();
                        }
                        mebVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof ied) {
                            ((ied) T).e1();
                            break;
                        }
                    }
                }
                break;
            case 13:
                meb mebVar4 = (meb) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                n18 n18Var = (n18) this.b;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    mebVar4.V2.add(tL_starGiftUnique.slug);
                }
                n18Var.a(bool4);
                break;
            case 14:
                meb mebVar5 = (meb) this.c;
                l31 l31Var3 = (l31) this.d;
                g85[] g85VarArr2 = (g85[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                l31Var3.b();
                g85VarArr2[0].dismiss();
                if (tL_error != null) {
                    cn.g3(new abb((Object) mebVar5, (Object) tL_error, (byte) 7));
                    break;
                } else {
                    mebVar5.dismiss();
                    break;
                }
            case 15:
                ef efVar = (ef) this.c;
                ef efVar2 = (ef) this.d;
                lob lobVar = (lob) this.b;
                efVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    efVar2.dismiss();
                    break;
                } else {
                    lobVar.setErrorText(".");
                    cn.E3(-6.0f, lobVar, null);
                    tz0.H.a();
                    cn.I3(lobVar);
                    break;
                }
            case 16:
                ef efVar3 = (ef) this.c;
                kyc kycVar2 = (kyc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                efVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    kycVar2.a(inputPeer);
                    break;
                }
                break;
            case 17:
                lxc lxcVar = (lxc) this.c;
                we5 we5Var = (we5) this.d;
                String str9 = (String) this.b;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    c05 c05Var = lxcVar.c;
                    if (!c05Var.L) {
                        int i8 = lxcVar.b;
                        String str10 = lxcVar.d;
                        c0 c0Var = new c0(c05Var, i8, b2);
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = str10;
                        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        ConnectionsManager.getInstance(i8).sendRequest(tLMethod_fragment_getCollectibleInfo, new kd5(c0Var, b2));
                    }
                }
                if (bool5.booleanValue() || !we5Var.m) {
                    d61 k = nxc.k();
                    if (!bool5.booleanValue()) {
                        i = R.raw.error;
                    }
                    y50.w(xo6.a0(null, null, bool5.booleanValue() ? 2131750409 : 2131750408, str9), k, i, 36);
                    break;
                } else {
                    nxc.j(nxc.k(), "WALLET_SEND_UNCERTAIN");
                    break;
                }
                break;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ns5 ns5Var = (ns5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    ns5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 19:
                f81 f81Var = (f81) this.c;
                oz7[] oz7VarArr = (oz7[]) this.d;
                h8c h8cVar = (h8c) this.b;
                String str11 = (String) obj;
                f81Var.setLoading(false);
                if (!c.P(str11)) {
                    if (TextUtils.isEmpty(str11)) {
                        oz7VarArr[0].dismiss();
                        break;
                    } else {
                        new d61(oz7VarArr[0].H, h8cVar).f0(str11, false);
                        break;
                    }
                }
                break;
            case 20:
                ((wgd) this.c).m0((kyc) this.d, (pf5) this.b, (ye5) obj);
                break;
            case 21:
                cid cidVar = (cid) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str12 = (String) obj;
                if (!cidVar.r) {
                    if (TextUtils.isEmpty(str12) || !c.b(cidVar.f, cVar.A())) {
                        cidVar.h = false;
                        cidVar.d0.setLoading(false);
                        d61.b0(cidVar).f0(TextUtils.isEmpty(str12) ? xo6.M0(2131742458, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        qe5 qe5Var = new qe5(cVar, str12, cidVar.e, null, new jx0(cidVar, cVar, user2, str12));
                        cVar.H0(qe5Var);
                        cidVar.n = new rb5(qe5Var, (byte) 3);
                        break;
                    }
                }
                break;
            case 22:
                ((tc9) ((View) obj)).v((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                f81 f81Var2 = (f81) this.c;
                oz7 oz7Var = (oz7) this.d;
                h8c h8cVar2 = (h8c) this.b;
                String str13 = (String) obj;
                f81Var2.setLoading(false);
                if (str13 == null) {
                    oz7Var.dismiss();
                    break;
                } else {
                    d61.d0(str13, oz7Var.H, h8cVar2);
                    break;
                }
        }
    }

    public /* synthetic */ n18(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ n18(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ n18(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 22;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
