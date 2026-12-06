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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds7 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ds7(j1d j1dVar, mkc mkcVar, c cVar, s75 s75Var) {
        this.a = (byte) 16;
        this.c = j1dVar;
        this.d = mkcVar;
        this.b = s75Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        idb idbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                hs7 hs7Var = (hs7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (hs7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", nx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = uic.h(hs7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                i03 i03Var = new i03();
                                i03Var.a = split[2];
                                String str3 = split[0];
                                i03Var.c = str3;
                                i03Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(i03Var);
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
                                            String str5 = ((i03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = xg4.y("+", str5, str2);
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
                                    str2 = xg4.y("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    hs7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                wz7.w((TL_stars.TL_starGiftUnique) this.c, fg6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749574 : ((Boolean) this.d).booleanValue() ? 2131749571 : 2131749572, (String) this.b));
                break;
            case 2:
                oc8 oc8Var = (oc8) this.c;
                dkb dkbVar = (dkb) this.d;
                b83 b83Var = (b83) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                t04 t04Var = new t04(dkbVar.f, oc8Var.getContext(), b83Var, arrayList3);
                zc8 zc8Var = oc8Var.z0.q1;
                if (zc8Var != null) {
                    ((ujb) zc8Var).h(t04Var);
                    break;
                }
                break;
            case 3:
                yc8 yc8Var = (yc8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                mkc mkcVar = (mkc) obj;
                dd8 dd8Var = yc8Var.x;
                if (!(storyItem instanceof hdb) || (idbVar = ((hdb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = qh7.s1(dd8Var.c2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(dd8Var.c2).sendRequest(tL_stories_getStoriesByID, new ua5(yc8Var, storyItem, mkcVar, (byte) 28));
                    break;
                } else {
                    ic8 ic8Var = new ic8(idbVar, storyItem2, mkcVar, b);
                    if (idbVar.F != 0) {
                        ConnectionsManager.getInstance(idbVar.c).cancelRequest(idbVar.F, true);
                        idbVar.F = 0;
                    }
                    idbVar.C = false;
                    idbVar.D = false;
                    idbVar.H(ic8Var);
                    break;
                }
            case 4:
                yc8 yc8Var2 = (yc8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                b83 b83Var2 = (b83) this.b;
                pdb pdbVar = (pdb) obj;
                dd8 dd8Var2 = yc8Var2.x;
                dd8Var2.s1.b(pdbVar.a, dd8Var2.b1, storyItem3);
                f10.v(fg6.a0(null, null, 2131744330, pdbVar.b), new h41(dd8Var2.C0, b83Var2), R.raw.contact_check, 36);
                break;
            case 5:
                mz8 mz8Var = (mz8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = r8a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = r8a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = pz8.s;
                        if4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    oz8 oz8Var = new oz8(null);
                    mz8Var.e.add(oz8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    oz8Var.h1 = new nz8(new Runnable[]{new zy8(mz8Var, oz8Var, b)});
                    oz8Var.d0(sr5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    oz8Var.I();
                    hashMap3.put(num2, oz8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    mz8Var.d.add((oz8) hashMap3.get(num3));
                }
                mz8Var.g[0] = true;
                mz8Var.a();
                break;
            case 6:
                b1a b1aVar = (b1a) this.c;
                qh7 qh7Var = (qh7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    b1aVar.a(null);
                    break;
                } else {
                    TLObject b2 = qh7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        b1aVar.a(new c1a(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        b1aVar.a(new d1a(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                r8a r8aVar = (r8a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = r8aVar.W;
                ArrayList t0 = yw6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String K3 = ul.K3(str7);
                String concat = " ".concat(K3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String K32 = ul.K3(tL_messages_stickerSet2.set.title);
                            if (K32.startsWith(K3) || K32.contains(concat)) {
                                arrayList5.add(new o8a(K32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = yw6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String K33 = ul.K3(stickerSetCovered.set.title);
                            if (K33.startsWith(K3) || K33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = yw6.d0(i3).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new o8a(stickerSetCovered.set.title));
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
                r8a r8aVar2 = (r8a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                jm.g(r8aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                m2b m2bVar = (m2b) this.c;
                Long l2 = (Long) this.d;
                z05[] z05VarArr = (z05[]) this.b;
                p11 p11Var = (p11) obj;
                p11Var.d();
                m2bVar.f1(l2.longValue(), new ds7((Object) m2bVar, (Object) p11Var, (Object) z05VarArr, (byte) 11));
                break;
            case 10:
                m2b m2bVar2 = (m2b) this.c;
                p11 p11Var2 = (p11) this.d;
                z05 z05Var = (z05) this.b;
                String str8 = (String) obj;
                p11Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (z05Var != null ? new h41(z05Var.c, m2bVar2.H0) : m2bVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (z05Var != null) {
                            z05Var.dismiss();
                        }
                        m2bVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof wyc) {
                            ((wyc) S).W0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                m2b m2bVar3 = (m2b) this.c;
                p11 p11Var3 = (p11) this.d;
                z05[] z05VarArr2 = (z05[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                p11Var3.b();
                z05VarArr2[0].dismiss();
                if (tL_error != null) {
                    ul.e3(new yza(m2bVar3, tL_error, b));
                    break;
                } else {
                    m2bVar3.dismiss();
                    break;
                }
            case 12:
                wd wdVar = (wd) this.c;
                wd wdVar2 = (wd) this.d;
                lcb lcbVar = (lcb) this.b;
                wdVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    wdVar2.dismiss();
                    break;
                } else {
                    lcbVar.setErrorText(".");
                    ul.C3(-6.0f, lcbVar, null);
                    by0.E.a();
                    ul.G3(lcbVar);
                    break;
                }
            case 13:
                wd wdVar3 = (wd) this.c;
                mkc mkcVar2 = (mkc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                wdVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    mkcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                lk5 lk5Var = (lk5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    lk5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                g61 g61Var = (g61) this.c;
                dq7[] dq7VarArr = (dq7[]) this.d;
                nvb nvbVar = (nvb) this.b;
                String str9 = (String) obj;
                g61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        dq7VarArr[0].dismiss();
                        break;
                    } else {
                        new h41(dq7VarArr[0].E, nvbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((j1d) this.c).f0((mkc) this.d, (s75) this.b, (b75) obj);
                break;
            case 17:
                m2d m2dVar = (m2d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!m2dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(m2dVar.f, cVar.y())) {
                        m2dVar.h = false;
                        m2dVar.a0.setLoading(false);
                        h41.b0(m2dVar).f0(TextUtils.isEmpty(str10) ? fg6.M0(2131742612, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        t65 t65Var = new t65(cVar, str10, m2dVar.e, null, new rv0(m2dVar, cVar, user2, str10));
                        cVar.D0(t65Var);
                        m2dVar.n = new sk4(t65Var, (byte) 26);
                        break;
                    }
                }
                break;
            case 18:
                ((c29) ((View) obj)).z((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                g61 g61Var2 = (g61) this.c;
                dq7 dq7Var = (dq7) this.d;
                nvb nvbVar2 = (nvb) this.b;
                String str11 = (String) obj;
                g61Var2.setLoading(false);
                if (str11 == null) {
                    dq7Var.dismiss();
                    break;
                } else {
                    h41.d0(str11, dq7Var.E, nvbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ ds7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ ds7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ds7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
