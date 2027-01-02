// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e(int i, org.telegram.ui.ActionBar.e eVar, o11 o11Var, bf bfVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = o11Var;
        this.e = bfVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b;
        byte b2 = this.a;
        byte b3 = 1;
        int i = this.d;
        byte b4 = 0;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b2) {
            case 0:
                a1 a1Var = (a1) obj5;
                nka nkaVar = (nka) obj4;
                y7e y7eVar = (y7e) obj3;
                dmd dmdVar = (dmd) obj;
                bvb bvbVar = (bvb) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (bvbVar != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar.text)) {
                        qm8.v(frameLayout, a1Var.K0, bvbVar, false);
                        nkaVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        break;
                    } else {
                        new d41(frameLayout, a1Var.K0).I(R.raw.star_premium_2, md6.M0(2131754986, null), pm.X2(md6.M0(2131754987, null))).j();
                        a1Var.G2 = true;
                        a1Var.p1(true);
                        break;
                    }
                } else if (dmdVar == null) {
                    nkaVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    break;
                } else {
                    nkaVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = y7eVar;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = n57.i0(dmdVar.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = n57.i0(dmdVar.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        h1d h1dVar = dmdVar.diff_text;
                        if (h1dVar != null) {
                            a1Var.a2 = n57.i0(h1dVar, false);
                            a1Var.c2 = n57.i0(dmdVar.result_text, false);
                        } else {
                            CharSequence i0 = n57.i0(dmdVar.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    break;
                }
                break;
            case 1:
                a1 a1Var2 = (a1) obj5;
                nka nkaVar2 = (nka) obj4;
                z7e z7eVar = (z7e) obj3;
                emd emdVar = (emd) obj;
                bvb bvbVar2 = (bvb) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (bvbVar2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar2.text)) {
                        qm8.v(frameLayout2, a1Var2.K0, bvbVar2, false);
                        nkaVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        break;
                    } else {
                        new d41(frameLayout2, a1Var2.K0).I(R.raw.star_premium_2, md6.M0(2131754986, null), pm.X2(md6.M0(2131754987, null))).j();
                        a1Var2.G2 = true;
                        a1Var2.p1(true);
                        break;
                    }
                } else if (emdVar == null) {
                    nkaVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    break;
                } else {
                    nkaVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = z7eVar;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = emdVar.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = emdVar.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = emdVar.result;
                    }
                    a1Var2.P2.O(true);
                    break;
                }
                break;
            case 2:
                ov ovVar = (ov) obj5;
                e3e e3eVar = (e3e) obj4;
                jlb jlbVar = (jlb) obj3;
                wld wldVar = (wld) obj;
                bvb bvbVar3 = (bvb) obj2;
                int i2 = this.d;
                if (bvbVar3 != null) {
                    pm.h3(new er6((Object) ovVar, i2, (Object) bvbVar3, (Object) e3eVar, (byte) 3));
                    break;
                } else {
                    if (wldVar instanceof xld) {
                        k8d k8dVar = ((xld) wldVar).updates;
                        int i3 = 0;
                        while (true) {
                            if (i3 < k8dVar.updates.size()) {
                                e2d e2dVar = k8dVar.updates.get(i3);
                                if ((e2dVar instanceof i5d) && (((i5d) e2dVar).message.action instanceof m9c)) {
                                    b = 1;
                                } else {
                                    i3++;
                                }
                            } else {
                                b = 0;
                            }
                        }
                        rd7.w1(i2).d4(k8dVar, false);
                        b4 = b;
                    } else if (wldVar instanceof yld) {
                        pm.h3(new ce7(i2, wldVar, (Object) jlbVar, (byte) 4));
                        b4 = 1;
                    }
                    if (b4 == 0) {
                        rd7.w1(i2).C0(jlbVar.id, true);
                    }
                    pm.h3(new b1(ovVar, (byte) 22));
                    pm.i3(new ze(i2, (Object) jlbVar, (byte) 3), 1000L);
                    hg7 c0 = hg7.c0(i2);
                    long j = jlbVar.id;
                    c0.Y1(-j, j, new ArrayList(), null);
                    break;
                }
                break;
            case 3:
                gt0 gt0Var = (gt0) obj4;
                fq7[] fq7VarArr = (fq7[]) obj3;
                ((int[]) obj5)[0] = -1;
                fec fecVar = ((ypd) obj).media;
                if (!(fecVar instanceof nec)) {
                    xcd xcdVar = fecVar.webpage;
                    if (!(xcdVar instanceof idd)) {
                        if (fecVar instanceof ifc) {
                            if (xcdVar instanceof mdd) {
                                long j2 = xcdVar.id;
                                int i4 = this.d;
                                kt0 kt0Var = new kt0(j2, fq7VarArr, i4, gt0Var);
                                fq7VarArr[0] = kt0Var;
                                jq7.f(i4).a(kt0Var, 62);
                                break;
                            } else {
                                gt0Var.a(xcdVar instanceof hdd ? xcdVar : null);
                                break;
                            }
                        } else {
                            gt0Var.a(null);
                            break;
                        }
                    }
                }
                gt0Var.a(null);
                break;
            case 4:
                d81 d81Var = (d81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (d81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && d81Var.b(obj6)) {
                        d81Var.a(pair, obj2);
                        hi hiVar = new hi((Object) d81Var, (Object) pair, obj2, false, (byte) 2);
                        d81Var = d81Var;
                        pair = pair;
                        pm.h3(hiVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    d81Var.f(i5, obj6, longValue, new c81(d81Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    d81Var.a(pair, obj2);
                    pm.h3(new hi((Object) d81Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                bf[] bfVarArr = (bf[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                jlb jlbVar2 = (jlb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                bvb bvbVar4 = (bvb) obj2;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.dismiss();
                    bfVarArr[0] = null;
                }
                if (bvbVar4 != null) {
                    d41.b0(eVar).f0(bvbVar4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        sr2.u(null, 2131751828, d41.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        d41.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new jo2(eVar, 0L, arrayList, new j71(eVar, jlbVar2, i, b3)));
                        break;
                    }
                }
                break;
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                o11 o11Var = (o11) obj4;
                bf bfVar2 = (bf) obj3;
                k8d k8dVar2 = (k8d) obj;
                bvb bvbVar5 = (bvb) obj2;
                if (k8dVar2 != null && bvbVar5 == null) {
                    rd7.w1(i).d4(k8dVar2, false);
                }
                pm.h3(new po1(eVar2, bvbVar5, o11Var, bfVar2));
                break;
            case 7:
                ((eo7) obj5).h1(i, (ao7) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                ny0 ny0Var = (ny0) obj3;
                qlc qlcVar = (qlc) obj;
                String str = (String) obj2;
                ((e61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = md6.M0(2131747164, null);
                        bf bfVar3 = alertDialog$Builder.a;
                        bfVar3.V = M0;
                        bfVar3.X = md6.M0(2131747165, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        bfVar3.setOnDismissListener(new n1(ny0Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                        if (T != null) {
                            if (str != null) {
                                new d41(ny0Var.H, ny0Var.K0).g0(str, false);
                                break;
                            } else if (qlcVar != null) {
                                rd7.w1(i).A4(0L, "SETUP_PASSKEY");
                                if (T instanceof PasskeysActivity) {
                                    ny0Var.dismiss();
                                    ((PasskeysActivity) T).e0(qlcVar);
                                    break;
                                } else if (T instanceof PrivacySettingsActivity) {
                                    ny0Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                    ArrayList arrayList2 = privacySettingsActivity.e;
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(qlcVar);
                                    privacySettingsActivity.N0(true);
                                    T.presentFragment(new PasskeysActivity(arrayList2));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new jwd((byte) 8), new mc(b4), new p((Object) ny0Var, (Object) qlcVar, (Object) str, (byte) 26));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context2 = (Context) obj4;
                ave aveVar = (ave) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    xw4.c(i6).j(l2.longValue(), new x26((byte) 1, i6, zArr, context2, aveVar, str2));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
                break;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                qjf qjfVar = (qjf) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                break;
                            }
                        }
                        zArr2[0] = true;
                        qjfVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        qjfVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                ave aveVar2 = (ave) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(szf.x0(i, j3, aveVar2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
