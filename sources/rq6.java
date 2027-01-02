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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq6 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rq6(d1a d1aVar, String str, ArrayList arrayList) {
        this.a = (byte) 10;
        this.c = d1aVar;
        this.b = str;
        this.d = arrayList;
    }

    @Override // xjf
    public final void a(Object obj) {
        dsb dsbVar;
        int i;
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        a3b a3bVar;
        uzc uzcVar;
        ArrayList<dsb> arrayList;
        uzc uzcVar2;
        byte b = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                String str2 = (String) this.b;
                vf0 vf0Var = (vf0) this.d;
                String str3 = (String) this.c;
                jpd jpdVar = (jpd) obj;
                if (jpdVar != null) {
                    ArrayList j = lw3.j(str2, null);
                    for (int i3 = 0; i3 < j.size(); i3++) {
                        ((jw3) j.get(i3)).c = lw3.c(((jw3) j.get(i3)).c.toString());
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 < jpdVar.documents.size()) {
                            dsbVar = jpdVar.documents.get(i4);
                            int size = j.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj2 = j.get(i5);
                                i5++;
                                jw3 jw3Var = (jw3) obj2;
                                for (0; i < jpdVar.packs.size(); i + 1) {
                                    i = (jpdVar.packs.get(i).documents.contains(Long.valueOf(dsbVar.id)) && TextUtils.equals(lw3.c(jpdVar.packs.get(i).emoticon), jw3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            dsbVar = null;
                        }
                        i4++;
                    }
                    if (dsbVar != null) {
                        vf0Var.q(vo5.b(dsbVar), str3, iuh.e(dsbVar, eve.g6, 0.2f, null), dsbVar);
                        vf0Var.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                boolean[] zArr = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                ns6 ns6Var = (ns6) this.d;
                ArrayList arrayList2 = (ArrayList) obj;
                if (!zArr[0]) {
                    arrayListArr[0] = arrayList2;
                    ns6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 2:
                boolean[] zArr2 = (boolean[]) this.b;
                igb[] igbVarArr = (igb[]) this.c;
                p97 p97Var = (p97) this.d;
                x8d x8dVar = (x8d) obj;
                if (!zArr2[0]) {
                    if (x8dVar != null) {
                        igbVarArr[0] = x8dVar.bot_info;
                    }
                    pm.h3(p97Var);
                    break;
                }
                break;
            case 3:
                m7g m7gVar = (m7g) this.c;
                w8d w8dVar = (w8d) this.d;
                String str4 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (((e) m7gVar.b).getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (w8dVar != null) {
                        intent2.putExtra("name", wu2.m(0, w8dVar.first_name, w8dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str4.startsWith("+")) {
                        w8d f = yhf.h(((e) m7gVar.b).getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ox2 ox2Var = new ox2();
                                ox2Var.a = split[2];
                                String str5 = split[0];
                                ox2Var.c = str5;
                                ox2Var.d = split[1];
                                List list = (List) hashMap.get(str5);
                                if (list == null) {
                                    String str6 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str6, list);
                                }
                                list.add(ox2Var);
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
                                            String str7 = ((ox2) list2.get(0)).c;
                                            if (str7.endsWith("0") && str4.startsWith("0")) {
                                                str4 = str4.substring(1);
                                            }
                                            str4 = tm6.p("+", str7, str4);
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
                                    str4 = tm6.p("+", upperCase, str4);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str4);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    ((e) m7gVar.b).getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 4:
                ww7.x((kxc) this.c, md6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.d).booleanValue() ? 2131749481 : 2131749482, (String) this.b), null);
                break;
            case 5:
                q88 q88Var = (q88) this.b;
                v9b v9bVar = (v9b) this.c;
                e53 e53Var = (e53) this.d;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((a5c) obj);
                wy3 wy3Var = new wy3(v9bVar.f, q88Var.getContext(), e53Var, arrayList4);
                b98 b98Var = q88Var.C0.u1;
                if (b98Var != null) {
                    ((n9b) b98Var).h(wy3Var);
                    break;
                }
                break;
            case 6:
                a98 a98Var = (a98) this.b;
                i0d i0dVar = (i0d) this.c;
                i0d i0dVar2 = (i0d) this.d;
                xjf xjfVar = (xjf) obj;
                f98 f98Var = a98Var.x;
                if (!(i0dVar instanceof z2b) || (a3bVar = ((z2b) i0dVar).a) == null) {
                    tme tmeVar = new tme();
                    tmeVar.peer = rd7.w1(f98Var.g2).n1(i0dVar.dialogId);
                    tmeVar.id.add(Integer.valueOf(i0dVar.id));
                    ConnectionsManager.getInstance(f98Var.g2).sendRequest(tmeVar, new k58(a98Var, i0dVar, xjfVar, b));
                    break;
                } else {
                    uv7 uv7Var = new uv7((Object) a3bVar, (Object) i0dVar2, (Object) xjfVar, (byte) 13);
                    if (a3bVar.F != 0) {
                        ConnectionsManager.getInstance(a3bVar.c).cancelRequest(a3bVar.F, true);
                        a3bVar.F = 0;
                    }
                    a3bVar.C = false;
                    a3bVar.D = false;
                    a3bVar.H(uv7Var);
                    break;
                }
                break;
            case 7:
                a98 a98Var2 = (a98) this.b;
                i0d i0dVar3 = (i0d) this.c;
                e53 e53Var2 = (e53) this.d;
                h3b h3bVar = (h3b) obj;
                f98 f98Var2 = a98Var2.x;
                f98Var2.w1.b(h3bVar.a, f98Var2.f1, i0dVar3);
                b50.w(md6.a0(null, null, 2131744114, h3bVar.b), new d41(f98Var2.G0, e53Var2), R.raw.contact_check, 36);
                break;
            case 8:
                ox6 ox6Var = (ox6) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                jpd jpdVar2 = (jpd) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    dsb i6 = d1a.i(jpdVar2, num + "️⃣");
                    if (i6 == null) {
                        i6 = d1a.i(jpdVar2, num + "⃣");
                    }
                    if (i6 == null) {
                        String[] strArr = gu8.s;
                        xc4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i6);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    fu8 fu8Var = new fu8(null);
                    ((ArrayList) ox6Var.g).add(fu8Var);
                    dsb dsbVar2 = (dsb) entry.getValue();
                    fu8Var.k1 = new i88(new Runnable[]{new xo8(ox6Var, fu8Var, (byte) 24)}, (byte) 9);
                    fu8Var.b0(vo5.b(dsbVar2), "80_80", null, null, jpdVar2, 0);
                    fu8Var.H();
                    hashMap3.put(num2, fu8Var);
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    Integer num3 = (Integer) arrayList5.get(i7);
                    num3.getClass();
                    ((ArrayList) ox6Var.d).add((fu8) hashMap3.get(num3));
                }
                ((boolean[]) ox6Var.i)[0] = true;
                ox6Var.b();
                break;
            case 9:
                ut9 ut9Var = (ut9) this.c;
                rd7 rd7Var = (rd7) this.d;
                String str8 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    ut9Var.a(null);
                    break;
                } else {
                    TLObject f2 = rd7Var.f2(l.longValue());
                    if (f2 instanceof w8d) {
                        ut9Var.a(new vt9(str8, (w8d) f2, (byte) 0));
                        break;
                    } else if (f2 instanceof jlb) {
                        ut9Var.a(new vt9(str8, (jlb) f2, (byte) 1));
                        break;
                    }
                }
                break;
            case 10:
                d1a d1aVar = (d1a) this.c;
                String str9 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i8 = d1aVar.c0;
                ArrayList u0 = ut6.e0(i8).u0(5);
                HashSet hashSet2 = new HashSet();
                String N3 = pm.N3(str9);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i9 = 0; i9 < u0.size(); i9++) {
                        jpd jpdVar3 = (jpd) u0.get(i9);
                        if (jpdVar3 != null && (uzcVar2 = jpdVar3.set) != null && uzcVar2.title != null && jpdVar3.documents != null && !hashSet2.contains(Long.valueOf(uzcVar2.id))) {
                            String N32 = pm.N3(jpdVar3.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList6.add(new a1a(N32));
                                arrayList6.addAll(jpdVar3.documents);
                                hashSet2.add(Long.valueOf(jpdVar3.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = ut6.e0(i8).w0[1];
                if (arrayList7 != null) {
                    while (i2 < arrayList7.size()) {
                        vzc vzcVar = (vzc) arrayList7.get(i2);
                        if (vzcVar != null && (uzcVar = vzcVar.set) != null && uzcVar.title != null && !hashSet2.contains(Long.valueOf(uzcVar.id))) {
                            String N33 = pm.N3(vzcVar.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (vzcVar instanceof a0d) {
                                    jpd n0 = ut6.e0(i8).n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = vzcVar instanceof xzc ? ((xzc) vzcVar).documents : vzcVar.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new a1a(vzcVar.set.title));
                                    arrayList6.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(vzcVar.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                break;
            case 11:
                d1a d1aVar2 = (d1a) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                en.g(d1aVar2.c0).f(arrayList8);
                int size2 = arrayList8.size();
                while (i2 < size2) {
                    Object obj3 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((dsb) obj3).id));
                }
                runnable2.run();
                break;
            case 12:
                bta btaVar = (bta) this.b;
                cwc cwcVar = (cwc) this.c;
                qe9 qe9Var = (qe9) this.d;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    btaVar.W2.add(cwcVar.slug);
                }
                qe9Var.a(bool2);
                break;
            case 13:
                boolean[] zArr3 = (boolean[]) this.b;
                mv0 mv0Var = (mv0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool3 = (Boolean) obj;
                if (!zArr3[0]) {
                    if (bool3.booleanValue()) {
                        int i10 = iArr[0] - 1;
                        iArr[0] = i10;
                        if (i10 == 0) {
                            mv0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr3[0] = true;
                        mv0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 14:
                bta btaVar2 = (bta) this.b;
                Long l2 = (Long) this.c;
                mz4[] mz4VarArr = (mz4[]) this.d;
                o11 o11Var = (o11) obj;
                o11Var.d();
                btaVar2.j1(l2.longValue(), new rq6((Object) btaVar2, (Object) o11Var, (Object) mz4VarArr, (byte) 16));
                break;
            case 15:
                bta btaVar3 = (bta) this.b;
                kxc kxcVar = (kxc) this.c;
                rq6 rq6Var = (rq6) this.d;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    btaVar3.V2.add(kxcVar.slug);
                }
                rq6Var.a(bool4);
                break;
            case 16:
                bta btaVar4 = (bta) this.b;
                o11 o11Var2 = (o11) this.c;
                mz4[] mz4VarArr2 = (mz4[]) this.d;
                bvb bvbVar = (bvb) obj;
                o11Var2.b();
                mz4VarArr2[0].dismiss();
                if (bvbVar != null) {
                    pm.h3(new npa((Object) btaVar4, (Object) bvbVar, (byte) 7));
                    break;
                } else {
                    btaVar4.dismiss();
                    break;
                }
            case 17:
                bta btaVar5 = (bta) this.b;
                o11 o11Var3 = (o11) this.c;
                mz4 mz4Var = (mz4) this.d;
                String str10 = (String) obj;
                o11Var3.b();
                if (!c.P(str10)) {
                    if (str10 != null) {
                        (mz4Var != null ? new d41(mz4Var.c, btaVar5.K0) : btaVar5.j()).g0(str10, false);
                        break;
                    } else {
                        if (mz4Var != null) {
                            mz4Var.dismiss();
                        }
                        btaVar5.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof szf) {
                            ((szf) T).h1();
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
                    yx0.H.a();
                    pm.J3(ycVar);
                    break;
                }
            case 19:
                bf bfVar3 = (bf) this.b;
                xjf xjfVar2 = (xjf) this.c;
                r2c r2cVar = (r2c) this.d;
                bfVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xjfVar2.a(r2cVar);
                    break;
                }
                break;
            case 20:
                cof cofVar = (cof) this.b;
                String[] strArr2 = (String[]) this.c;
                j5b j5bVar = (j5b) this.d;
                Boolean bool5 = (Boolean) obj;
                hd8 hd8Var = cofVar.a;
                if (cofVar.i == strArr2) {
                    cofVar.c();
                    if (!bool5.booleanValue()) {
                        PhotoViewer photoViewer = hd8Var.a;
                        dja.u(null, 2131748393, new d41(photoViewer.i0, photoViewer.z2), null);
                    } else if (cofVar.b == j5bVar && cofVar.d) {
                        cofVar.a(false);
                        p72.h();
                    }
                    hd8Var.a();
                    break;
                }
                break;
            case 21:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                rh5 rh5Var = (rh5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    rh5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 22:
                e61 e61Var = (e61) this.b;
                qm7[] qm7VarArr = (qm7[]) this.c;
                ave aveVar = (ave) this.d;
                String str11 = (String) obj;
                e61Var.setLoading(false);
                if (!c.P(str11)) {
                    if (TextUtils.isEmpty(str11)) {
                        qm7VarArr[0].dismiss();
                        break;
                    } else {
                        new d41(qm7VarArr[0].H, aveVar).g0(str11, false);
                        break;
                    }
                }
                break;
            case 23:
                ((f2g) this.b).l0((xjf) this.c, (p65) this.d, (z55) obj);
                break;
            case 24:
                ((ww8) ((View) obj)).v((w8d) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            case 25:
                j3g j3gVar = (j3g) this.b;
                c cVar = (c) this.c;
                w8d w8dVar2 = (w8d) this.d;
                String str12 = (String) obj;
                if (!j3gVar.r) {
                    if (TextUtils.isEmpty(str12) || !c.b(j3gVar.f, cVar.A())) {
                        j3gVar.h = false;
                        j3gVar.d0.setLoading(false);
                        d41.b0(j3gVar).g0(TextUtils.isEmpty(str12) ? md6.M0(2131742362, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        r55 r55Var = new r55(cVar, str12, j3gVar.e, null, new pv0(j3gVar, cVar, w8dVar2, str12));
                        cVar.H0(r55Var);
                        j3gVar.n = new c55(r55Var, b);
                        break;
                    }
                }
                break;
            default:
                e61 e61Var2 = (e61) this.b;
                qm7 qm7Var = (qm7) this.c;
                ave aveVar2 = (ave) this.d;
                String str13 = (String) obj;
                e61Var2.setLoading(false);
                if (str13 == null) {
                    qm7Var.dismiss();
                    break;
                } else {
                    d41.e0(str13, qm7Var.H, aveVar2);
                    break;
                }
        }
    }

    public /* synthetic */ rq6(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
    }

    public /* synthetic */ rq6(f2g f2gVar, xjf xjfVar, c cVar, p65 p65Var) {
        this.a = (byte) 23;
        this.b = f2gVar;
        this.c = xjfVar;
        this.d = p65Var;
    }

    public /* synthetic */ rq6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ rq6(String str, vf0 vf0Var, String str2) {
        this.a = (byte) 0;
        this.b = str;
        this.d = vf0Var;
        this.c = str2;
    }
}
