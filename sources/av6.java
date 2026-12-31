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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class av6 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ av6(j2g j2gVar, yjf yjfVar, c cVar, l85 l85Var) {
        this.a = (byte) 23;
        this.b = j2gVar;
        this.c = yjfVar;
        this.d = l85Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        TLRPC.Document document;
        int i;
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        f8b f8bVar;
        rzc rzcVar;
        ArrayList<TLRPC.Document> arrayList;
        rzc rzcVar2;
        byte b = 2;
        byte b2 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                vu6 vu6Var = (vu6) this.d;
                ArrayList arrayList2 = (ArrayList) obj;
                if (!zArr[0]) {
                    arrayListArr[0] = arrayList2;
                    vu6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 1:
                String str2 = (String) this.b;
                wf0 wf0Var = (wf0) this.c;
                String str3 = (String) this.d;
                dpd dpdVar = (dpd) obj;
                if (dpdVar != null) {
                    ArrayList j = wx3.j(str2, null);
                    for (int i3 = 0; i3 < j.size(); i3++) {
                        ((ux3) j.get(i3)).c = wx3.c(((ux3) j.get(i3)).c.toString());
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 < dpdVar.documents.size()) {
                            document = dpdVar.documents.get(i4);
                            int size = j.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj2 = j.get(i5);
                                i5++;
                                ux3 ux3Var = (ux3) obj2;
                                for (0; i < dpdVar.packs.size(); i + 1) {
                                    i = (dpdVar.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(wx3.c(dpdVar.packs.get(i).emoticon), ux3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i4++;
                    }
                    if (document != null) {
                        wf0Var.q(tq5.c(document), str3, lr3.f(document, ave.g6, 0.2f, null), document);
                        wf0Var.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                boolean[] zArr2 = (boolean[]) this.b;
                qlb[] qlbVarArr = (qlb[]) this.c;
                cc7 cc7Var = (cc7) this.d;
                t8d t8dVar = (t8d) obj;
                if (!zArr2[0]) {
                    if (t8dVar != null) {
                        qlbVarArr[0] = t8dVar.bot_info;
                    }
                    pm.h3(cc7Var);
                    break;
                }
                break;
            case 3:
                sca scaVar = (sca) this.b;
                s8d s8dVar = (s8d) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (((e) scaVar.b).getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (s8dVar != null) {
                        intent2.putExtra("name", uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str4.startsWith("+")) {
                        s8d f = zhf.h(((e) scaVar.b).getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                oy2 oy2Var = new oy2();
                                oy2Var.a = split[2];
                                String str5 = split[0];
                                oy2Var.c = str5;
                                oy2Var.d = split[1];
                                List list = (List) hashMap.get(str5);
                                if (list == null) {
                                    String str6 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str6, list);
                                }
                                list.add(oy2Var);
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
                                            String str7 = ((oy2) list2.get(0)).c;
                                            if (str7.endsWith("0") && str4.startsWith("0")) {
                                                str4 = str4.substring(1);
                                            }
                                            str4 = zo6.o("+", str7, str4);
                                            i2 = 1;
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str4.startsWith("0")) {
                                        str4 = str4.substring(1);
                                    }
                                    str4 = zo6.o("+", upperCase, str4);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str4);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    ((e) scaVar.b).getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 4:
                mz7.x((nxc) this.b, rf6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.c).booleanValue() ? 2131749481 : 2131749482, (String) this.d), null);
                break;
            case 5:
                ib8 ib8Var = (ib8) this.b;
                efb efbVar = (efb) this.c;
                j63 j63Var = (j63) this.d;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((q6c) obj);
                l04 l04Var = new l04(efbVar.f, ib8Var.getContext(), j63Var, arrayList4);
                tb8 tb8Var = ib8Var.C0.u1;
                if (tb8Var != null) {
                    ((web) tb8Var).h(l04Var);
                    break;
                }
                break;
            case 6:
                sb8 sb8Var = (sb8) this.b;
                e0d e0dVar = (e0d) this.c;
                e0d e0dVar2 = (e0d) this.d;
                yjf yjfVar = (yjf) obj;
                xb8 xb8Var = sb8Var.x;
                if (!(e0dVar instanceof e8b) || (f8bVar = ((e8b) e0dVar).a) == null) {
                    lme lmeVar = new lme();
                    lmeVar.peer = gg7.w1(xb8Var.g2).n1(e0dVar.dialogId);
                    lmeVar.id.add(Integer.valueOf(e0dVar.id));
                    ConnectionsManager.getInstance(xb8Var.g2).sendRequest(lmeVar, new z78(sb8Var, e0dVar, yjfVar, b2));
                    break;
                } else {
                    ky7 ky7Var = new ky7((Object) f8bVar, (Object) e0dVar2, (Object) yjfVar, (byte) 13);
                    if (f8bVar.F != 0) {
                        ConnectionsManager.getInstance(f8bVar.c).cancelRequest(f8bVar.F, true);
                        f8bVar.F = 0;
                    }
                    f8bVar.C = false;
                    f8bVar.D = false;
                    f8bVar.H(ky7Var);
                    break;
                }
                break;
            case 7:
                sb8 sb8Var2 = (sb8) this.b;
                e0d e0dVar3 = (e0d) this.c;
                j63 j63Var2 = (j63) this.d;
                m8b m8bVar = (m8b) obj;
                xb8 xb8Var2 = sb8Var2.x;
                xb8Var2.w1.b(m8bVar.a, xb8Var2.f1, e0dVar3);
                c50.w(rf6.a0(null, null, 2131744149, m8bVar.b), new j41(xb8Var2.G0, j63Var2), R.raw.contact_check, 36);
                break;
            case 8:
                lx8 lx8Var = (lx8) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                dpd dpdVar2 = (dpd) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i6 = q5a.i(dpdVar2, num + "️⃣");
                    if (i6 == null) {
                        i6 = q5a.i(dpdVar2, num + "⃣");
                    }
                    if (i6 == null) {
                        String[] strArr = ox8.s;
                        qe4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i6);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    nx8 nx8Var = new nx8(null);
                    lx8Var.e.add(nx8Var);
                    TLRPC.Document document2 = (TLRPC.Document) entry.getValue();
                    nx8Var.k1 = new mx8(new Runnable[]{new as8(lx8Var, nx8Var, (byte) 24)});
                    nx8Var.b0(tq5.c(document2), "80_80", null, null, dpdVar2, 0);
                    nx8Var.H();
                    hashMap3.put(num2, nx8Var);
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    Integer num3 = (Integer) arrayList5.get(i7);
                    num3.getClass();
                    lx8Var.d.add((nx8) hashMap3.get(num3));
                }
                lx8Var.g[0] = true;
                lx8Var.a();
                break;
            case 9:
                cy9 cy9Var = (cy9) this.b;
                gg7 gg7Var = (gg7) this.c;
                String str8 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    cy9Var.a(null);
                    break;
                } else {
                    TLObject f2 = gg7Var.f2(l.longValue());
                    if (f2 instanceof s8d) {
                        cy9Var.a(new dy9(str8, (s8d) f2, (byte) 0));
                        break;
                    } else if (f2 instanceof iqb) {
                        cy9Var.a(new dy9(str8, (iqb) f2, (byte) 1));
                        break;
                    }
                }
                break;
            case 10:
                q5a q5aVar = (q5a) this.b;
                String str9 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i8 = q5aVar.c0;
                ArrayList u0 = cw6.e0(i8).u0(5);
                HashSet hashSet2 = new HashSet();
                String N3 = pm.N3(str9);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i9 = 0; i9 < u0.size(); i9++) {
                        dpd dpdVar3 = (dpd) u0.get(i9);
                        if (dpdVar3 != null && (rzcVar2 = dpdVar3.set) != null && rzcVar2.title != null && dpdVar3.documents != null && !hashSet2.contains(Long.valueOf(rzcVar2.id))) {
                            String N32 = pm.N3(dpdVar3.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList6.add(new n5a(N32));
                                arrayList6.addAll(dpdVar3.documents);
                                hashSet2.add(Long.valueOf(dpdVar3.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = cw6.e0(i8).w0[1];
                if (arrayList7 != null) {
                    while (i2 < arrayList7.size()) {
                        szc szcVar = (szc) arrayList7.get(i2);
                        if (szcVar != null && (rzcVar = szcVar.set) != null && rzcVar.title != null && !hashSet2.contains(Long.valueOf(rzcVar.id))) {
                            String N33 = pm.N3(szcVar.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (szcVar instanceof xzc) {
                                    dpd n0 = cw6.e0(i8).n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = szcVar instanceof uzc ? ((uzc) szcVar).documents : szcVar.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new n5a(szcVar.set.title));
                                    arrayList6.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(szcVar.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                break;
            case 11:
                q5a q5aVar2 = (q5a) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                en.g(q5aVar2.c0).f(arrayList8);
                int size2 = arrayList8.size();
                while (i2 < size2) {
                    Object obj3 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                break;
            case 12:
                zxa zxaVar = (zxa) this.b;
                fwc fwcVar = (fwc) this.c;
                li9 li9Var = (li9) this.d;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    zxaVar.W2.add(fwcVar.slug);
                }
                li9Var.a(bool2);
                break;
            case 13:
                boolean[] zArr3 = (boolean[]) this.b;
                qv0 qv0Var = (qv0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool3 = (Boolean) obj;
                if (!zArr3[0]) {
                    if (bool3.booleanValue()) {
                        int i10 = iArr[0] - 1;
                        iArr[0] = i10;
                        if (i10 == 0) {
                            qv0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr3[0] = true;
                        qv0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 14:
                zxa zxaVar2 = (zxa) this.b;
                Long l2 = (Long) this.c;
                i15[] i15VarArr = (i15[]) this.d;
                t11 t11Var = (t11) obj;
                t11Var.d();
                zxaVar2.j1(l2.longValue(), new av6((Object) zxaVar2, (Object) t11Var, (Object) i15VarArr, (byte) 16));
                break;
            case 15:
                zxa zxaVar3 = (zxa) this.b;
                nxc nxcVar = (nxc) this.c;
                av6 av6Var = (av6) this.d;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    zxaVar3.V2.add(nxcVar.slug);
                }
                av6Var.a(bool4);
                break;
            case 16:
                zxa zxaVar4 = (zxa) this.b;
                t11 t11Var2 = (t11) this.c;
                i15[] i15VarArr2 = (i15[]) this.d;
                jxb jxbVar = (jxb) obj;
                t11Var2.b();
                i15VarArr2[0].dismiss();
                if (jxbVar != null) {
                    pm.h3(new jua((Object) zxaVar4, (Object) jxbVar, (byte) 7));
                    break;
                } else {
                    zxaVar4.dismiss();
                    break;
                }
            case 17:
                zxa zxaVar5 = (zxa) this.b;
                t11 t11Var3 = (t11) this.c;
                i15 i15Var = (i15) this.d;
                String str10 = (String) obj;
                t11Var3.b();
                if (!c.P(str10)) {
                    if (str10 != null) {
                        (i15Var != null ? new j41(i15Var.c, zxaVar5.K0) : zxaVar5.j()).g0(str10, false);
                        break;
                    } else {
                        if (i15Var != null) {
                            i15Var.dismiss();
                        }
                        zxaVar5.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof wzf) {
                            ((wzf) T).h1();
                            break;
                        }
                    }
                }
                break;
            case 18:
                bf bfVar = (bf) this.b;
                bf bfVar2 = (bf) this.c;
                yc ycVar = (yc) this.d;
                bfVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    bfVar2.dismiss();
                    break;
                } else {
                    ycVar.setErrorText(".");
                    pm.F3(-6.0f, ycVar, null);
                    dy0.H.a();
                    pm.J3(ycVar);
                    break;
                }
            case 19:
                bf bfVar3 = (bf) this.b;
                yjf yjfVar2 = (yjf) this.c;
                h4c h4cVar = (h4c) this.d;
                bfVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    yjfVar2.a(h4cVar);
                    break;
                }
                break;
            case 20:
                dof dofVar = (dof) this.b;
                String[] strArr2 = (String[]) this.c;
                qab qabVar = (qab) this.d;
                Boolean bool5 = (Boolean) obj;
                ag8 ag8Var = dofVar.a;
                if (dofVar.i == strArr2) {
                    dofVar.c();
                    if (!bool5.booleanValue()) {
                        PhotoViewer photoViewer = ag8Var.a;
                        loa.v(null, 2131748393, new j41(photoViewer.i0, photoViewer.z2), null);
                    } else if (dofVar.b == qabVar && dofVar.d) {
                        dofVar.a(false);
                        g82.h();
                    }
                    ag8Var.a();
                    break;
                }
                break;
            case 21:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                nj5 nj5Var = (nj5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    nj5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 22:
                k61 k61Var = (k61) this.b;
                ep7[] ep7VarArr = (ep7[]) this.c;
                wue wueVar = (wue) this.d;
                String str11 = (String) obj;
                k61Var.setLoading(false);
                if (!c.P(str11)) {
                    if (TextUtils.isEmpty(str11)) {
                        ep7VarArr[0].dismiss();
                        break;
                    } else {
                        new j41(ep7VarArr[0].H, wueVar).g0(str11, false);
                        break;
                    }
                }
                break;
            case 23:
                ((j2g) this.b).m0((yjf) this.c, (l85) this.d, (v75) obj);
                break;
            case 24:
                ((f09) ((View) obj)).v((s8d) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            case 25:
                m3g m3gVar = (m3g) this.b;
                c cVar = (c) this.c;
                s8d s8dVar2 = (s8d) this.d;
                String str12 = (String) obj;
                if (!m3gVar.r) {
                    if (TextUtils.isEmpty(str12) || !c.b(m3gVar.f, cVar.A())) {
                        m3gVar.h = false;
                        m3gVar.d0.setLoading(false);
                        j41.b0(m3gVar).g0(TextUtils.isEmpty(str12) ? rf6.M0(2131742424, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        n75 n75Var = new n75(cVar, str12, m3gVar.e, null, new tv0(m3gVar, cVar, s8dVar2, str12));
                        cVar.H0(n75Var);
                        m3gVar.n = new u65(n75Var, b);
                        break;
                    }
                }
                break;
            default:
                k61 k61Var2 = (k61) this.b;
                ep7 ep7Var = (ep7) this.c;
                wue wueVar2 = (wue) this.d;
                String str13 = (String) obj;
                k61Var2.setLoading(false);
                if (str13 == null) {
                    ep7Var.dismiss();
                    break;
                } else {
                    j41.e0(str13, ep7Var.H, wueVar2);
                    break;
                }
        }
    }

    public /* synthetic */ av6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
