// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    public /* synthetic */ mua(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x0367, code lost:
    
        if (r2 != null) goto L184;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        nxc B1;
        int[] iArr;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        nxc nxcVar;
        fac facVar;
        int i;
        fac facVar2;
        fac facVar3;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                a79 x = this.b.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 1:
                this.b.U1(false);
                break;
            case 2:
                this.b.e2();
                break;
            case 3:
                this.b.e2();
                break;
            case 4:
                this.b.onBackPressed();
                break;
            case 5:
                zxa zxaVar = this.b;
                zxaVar.Z2 = true;
                zxaVar.F2(false);
                break;
            case 6:
                zxa zxaVar2 = this.b;
                zxaVar2.Z2 = true;
                zxaVar2.F2(false);
                break;
            case 7:
                this.b.k1();
                break;
            case 8:
                this.b.onBackPressed();
                break;
            case 9:
                zxa zxaVar3 = this.b;
                zxaVar3.N1(zxaVar3.A1());
                break;
            case 10:
                this.b.onBackPressed();
                break;
            case 11:
                this.b.e2();
                break;
            case 12:
                this.b.onBackPressed();
                break;
            case 13:
                this.b.U1(true);
                break;
            case 14:
                this.b.dismiss();
                break;
            case 15:
                this.b.e2();
                break;
            case 16:
                zxa zxaVar4 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    k61 k61Var = zxaVar4.e2;
                    k61Var.i(rf6.M0(2131749653, null), true, true);
                    k61Var.g(null, true);
                    k61Var.setOnClickListener(new mua(zxaVar4, (byte) 1));
                    zxaVar4.Z1.i(3, rf6.M0(2131749645, null), rf6.M0(2131749646, null), null);
                    zxaVar4.E2(3, true, null);
                    break;
                }
                break;
            case 17:
                zxa zxaVar5 = this.b;
                if (!zxaVar5.e2.U && zxaVar5.g1()) {
                    i15 i15Var = zxaVar5.h2;
                    if (i15Var == null || !i15Var.isShowing()) {
                        if (mz7.p(zxaVar5.B1()) && !gg7.w1(zxaVar5.a).r4.D0.f) {
                            zxaVar5.N1(zxaVar5.A1());
                            break;
                        } else {
                            p39 p39Var = new p39();
                            p39Var.d = rf6.M0(2131749613, null);
                            p39Var.e = new zva(zxaVar5, r1, objArr == true ? 1 : 0);
                            Context context = zxaVar5.getContext();
                            int i3 = zxaVar5.a;
                            i15 i15Var2 = new i15(context, i3, false, gl0.a(i3).b(), null, p39Var, zxaVar5.K0);
                            i15[] i15VarArr = {i15Var2};
                            zxaVar5.h2 = i15Var2;
                            i15Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 18:
                zxa zxaVar6 = this.b;
                if (!zxaVar6.e2.U) {
                    zxaVar6.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 19:
                final zxa zxaVar7 = this.b;
                final nxc B12 = zxaVar7.B1();
                if (B12 != null && !TextUtils.isEmpty(B12.slug)) {
                    final boolean z5 = B12.host_id == null;
                    if (zxaVar7.A3 == null) {
                        zxaVar7.A3 = Boolean.valueOf(!z5);
                    }
                    zxaVar7.s2(B12, z5);
                    final int i4 = zxaVar7.z3 + 1;
                    zxaVar7.z3 = i4;
                    fhe fheVar = new fhe();
                    fheVar.peer = z5 ? gg7.w1(zxaVar7.a).n1(zhf.h(zxaVar7.a).e()) : null;
                    fheVar.slug = B12.slug;
                    ConnectionsManager.getInstance(zxaVar7.a).sendRequestTyped(fheVar, new mc(objArr2 == true ? 1 : 0), new rjf() { // from class: vua
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            jxb jxbVar = (jxb) obj2;
                            boolean d = loa.d(flb.b, (TLEnumObject) obj);
                            zxa zxaVar8 = zxa.this;
                            if (d) {
                                zxaVar8.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i4 != zxaVar8.z3) {
                                return;
                            }
                            zxaVar8.s2(B12, zxaVar8.A3.booleanValue());
                            zxaVar8.j().g0(jxbVar != null ? jxbVar.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 20:
                zxa zxaVar8 = this.b;
                String v1 = zxaVar8.v1();
                nxc B13 = zxaVar8.B1();
                int[] iArr2 = new int[2];
                nwa nwaVar = zxaVar8.S1;
                nwaVar.getLocationInWindow(iArr2);
                wx5 I = wx5.I(nwaVar, zxaVar8.K0, view);
                boolean z6 = (zxaVar8.B1() == null || !zxa.H1(zxaVar8.a, nth.n(zxaVar8.B1().owner_id)) || !(zxaVar8.D2 instanceof c0b) || zxaVar8.C2 == null || zxaVar8.u1() == null) ? false : true;
                etc etcVar = zxaVar8.C2;
                I.l((etcVar == null || !etcVar.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, rf6.M0((etcVar == null || !etcVar.pinned_to_top) ? 2131749955 : 2131749750, null), new rua(zxaVar8, (byte) 15), z6);
                I.l(R.drawable.outline_craft, rf6.M0(2131749667, null), new rua(zxaVar8, (byte) 22), zxaVar8.c1());
                I.l(R.drawable.menu_edit_price, rf6.M0(2131750142, null), new rua(zxaVar8, (byte) 23), (zxaVar8.B1() == null || !zxa.H1(zxaVar8.a, nth.n(zxaVar8.B1().owner_id)) || zxaVar8.B1().resell_amount == null || mz7.B(zxaVar8.B1())) ? false : true);
                I.l(R.drawable.msg_link, rf6.M0(2131751685, null), new tua(zxaVar8, v1, (byte) 8), v1 != null);
                I.l(R.drawable.msg_share, rf6.M0(2131744982, null), new rua(zxaVar8, (byte) 24), v1 != null);
                I.l(R.drawable.input_suggest_paid_24, rf6.M0(2131749535, null), new rua(zxaVar8, (byte) 25), zxaVar8.e1());
                if (zxaVar8.j3 == null) {
                    HashMap hashMap = uy7.a;
                    if (B13 != null && TextUtils.isEmpty(B13.owner_address) && B13.offer_min_stars > 0 && B13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, rf6.M0(2131749535, null), new rua(zxaVar8, (byte) 26), z);
                        B1 = zxaVar8.B1();
                        if (B1 == null && B1.theme_available) {
                            j = 0;
                            long n = nth.n(B1.owner_id);
                            iArr = iArr2;
                            long n2 = nth.n(B1.host_id);
                            if ((n > 0 && zxa.H1(zxaVar8.a, n)) || (n2 > 0 && zxa.H1(zxaVar8.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, rf6.M0(2131749267, null), new rua(zxaVar8, (byte) 27), z2);
                                boolean z7 = zxaVar8.g3 != null && zxaVar8.B2 && zxaVar8.C2 != null && zxa.G1(zxaVar8.a, zxaVar8.R1);
                                etc etcVar2 = zxaVar8.C2;
                                I.l((etcVar2 != null || etcVar2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, rf6.M0((etcVar2 != null || etcVar2.unsaved) ? 2131749846 : 2131750066, null), new rua(zxaVar8, (byte) 11), z7);
                                byte b2 = 16;
                                if (zxaVar8.g3 == null) {
                                    if (zxaVar8.u1() != null) {
                                        z77 z77Var = zxaVar8.E2;
                                        if (z77Var != null && (facVar = z77Var.k) != null) {
                                            gac gacVar = facVar.action;
                                            if (gacVar instanceof ldc) {
                                                ldc ldcVar = (ldc) gacVar;
                                                if ((ldcVar.flags & 16) != 0) {
                                                    fwc fwcVar = ldcVar.gift;
                                                    if (fwcVar instanceof nxc) {
                                                        nxcVar = (nxc) fwcVar;
                                                        z4 = zxa.H1(zxaVar8.a, nth.n(nxcVar.owner_id));
                                                        if (z4 && !mz7.p(B13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, (byte) 28), z3);
                                                            I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, b2), zxaVar8.g3 == null || (zxaVar8.j3 == null && (zxaVar8.C2(B13) || zxaVar8.I1(B13))));
                                                            I.l(R.drawable.menu_feature_paid, rf6.M0(2131749386, null), new rua(zxaVar8, (byte) 17), (zxaVar8.f1() || mz7.p(B13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, rf6.M0(2131750142, null), new rua(zxaVar8, (byte) 18), !zxaVar8.f1() && mz7.p(B13));
                                                            I.l(R.drawable.msg_delete, rf6.M0(2131750312, null), new rua(zxaVar8, (byte) 19), !zxaVar8.f1() && mz7.p(B13));
                                                            I.l(R.drawable.msg_view_file, rf6.M0(2131749712, null), new rua(zxaVar8, (byte) 20), (zxaVar8.C2 == null || zxaVar8.q1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new rua(zxaVar8, (byte) 21), rf6.M0(2131750096, null), zxaVar8.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(iArr[0] + zxaVar8.v0, -pm.M(2.0f));
                                                            zxaVar8.w0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        etc etcVar3 = zxaVar8.C2;
                                        if (etcVar3 != null) {
                                            fwc fwcVar2 = etcVar3.gift;
                                            if (fwcVar2 instanceof nxc) {
                                                nxcVar = (nxc) fwcVar2;
                                                z4 = zxa.H1(zxaVar8.a, nth.n(nxcVar.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, (byte) 28), z3);
                                                    I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, b2), zxaVar8.g3 == null || (zxaVar8.j3 == null && (zxaVar8.C2(B13) || zxaVar8.I1(B13))));
                                                    I.l(R.drawable.menu_feature_paid, rf6.M0(2131749386, null), new rua(zxaVar8, (byte) 17), (zxaVar8.f1() || mz7.p(B13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, rf6.M0(2131750142, null), new rua(zxaVar8, (byte) 18), !zxaVar8.f1() && mz7.p(B13));
                                                    I.l(R.drawable.msg_delete, rf6.M0(2131750312, null), new rua(zxaVar8, (byte) 19), !zxaVar8.f1() && mz7.p(B13));
                                                    I.l(R.drawable.msg_view_file, rf6.M0(2131749712, null), new rua(zxaVar8, (byte) 20), (zxaVar8.C2 == null || zxaVar8.q1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new rua(zxaVar8, (byte) 21), rf6.M0(2131750096, null), zxaVar8.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(iArr[0] + zxaVar8.v0, -pm.M(2.0f));
                                                    zxaVar8.w0(view, I, false);
                                                }
                                            }
                                        }
                                        nxcVar = zxaVar8.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, (byte) 28), z3);
                                I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, b2), zxaVar8.g3 == null || (zxaVar8.j3 == null && (zxaVar8.C2(B13) || zxaVar8.I1(B13))));
                                I.l(R.drawable.menu_feature_paid, rf6.M0(2131749386, null), new rua(zxaVar8, (byte) 17), (zxaVar8.f1() || mz7.p(B13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, rf6.M0(2131750142, null), new rua(zxaVar8, (byte) 18), !zxaVar8.f1() && mz7.p(B13));
                                I.l(R.drawable.msg_delete, rf6.M0(2131750312, null), new rua(zxaVar8, (byte) 19), !zxaVar8.f1() && mz7.p(B13));
                                I.l(R.drawable.msg_view_file, rf6.M0(2131749712, null), new rua(zxaVar8, (byte) 20), (zxaVar8.C2 == null || zxaVar8.q1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new rua(zxaVar8, (byte) 21), rf6.M0(2131750096, null), zxaVar8.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(iArr[0] + zxaVar8.v0, -pm.M(2.0f));
                                zxaVar8.w0(view, I, false);
                            }
                        } else {
                            iArr = iArr2;
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, rf6.M0(2131749267, null), new rua(zxaVar8, (byte) 27), z2);
                        if (zxaVar8.g3 != null) {
                        }
                        etc etcVar22 = zxaVar8.C2;
                        I.l((etcVar22 != null || etcVar22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, rf6.M0((etcVar22 != null || etcVar22.unsaved) ? 2131749846 : 2131750066, null), new rua(zxaVar8, (byte) 11), z7);
                        byte b22 = 16;
                        if (zxaVar8.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, (byte) 28), z3);
                        I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, b22), zxaVar8.g3 == null || (zxaVar8.j3 == null && (zxaVar8.C2(B13) || zxaVar8.I1(B13))));
                        I.l(R.drawable.menu_feature_paid, rf6.M0(2131749386, null), new rua(zxaVar8, (byte) 17), (zxaVar8.f1() || mz7.p(B13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, rf6.M0(2131750142, null), new rua(zxaVar8, (byte) 18), !zxaVar8.f1() && mz7.p(B13));
                        I.l(R.drawable.msg_delete, rf6.M0(2131750312, null), new rua(zxaVar8, (byte) 19), !zxaVar8.f1() && mz7.p(B13));
                        I.l(R.drawable.msg_view_file, rf6.M0(2131749712, null), new rua(zxaVar8, (byte) 20), (zxaVar8.C2 == null || zxaVar8.q1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new rua(zxaVar8, (byte) 21), rf6.M0(2131750096, null), zxaVar8.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(iArr[0] + zxaVar8.v0, -pm.M(2.0f));
                        zxaVar8.w0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, rf6.M0(2131749535, null), new rua(zxaVar8, (byte) 26), z);
                B1 = zxaVar8.B1();
                if (B1 == null) {
                }
                iArr = iArr2;
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, rf6.M0(2131749267, null), new rua(zxaVar8, (byte) 27), z2);
                if (zxaVar8.g3 != null) {
                }
                etc etcVar222 = zxaVar8.C2;
                I.l((etcVar222 != null || etcVar222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, rf6.M0((etcVar222 != null || etcVar222.unsaved) ? 2131749846 : 2131750066, null), new rua(zxaVar8, (byte) 11), z7);
                byte b222 = 16;
                if (zxaVar8.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, (byte) 28), z3);
                I.l(R.drawable.menu_transfer, rf6.M0(2131749784, null), new rua(zxaVar8, b222), zxaVar8.g3 == null || (zxaVar8.j3 == null && (zxaVar8.C2(B13) || zxaVar8.I1(B13))));
                I.l(R.drawable.menu_feature_paid, rf6.M0(2131749386, null), new rua(zxaVar8, (byte) 17), (zxaVar8.f1() || mz7.p(B13)) ? false : true);
                I.l(R.drawable.menu_edit_price, rf6.M0(2131750142, null), new rua(zxaVar8, (byte) 18), !zxaVar8.f1() && mz7.p(B13));
                I.l(R.drawable.msg_delete, rf6.M0(2131750312, null), new rua(zxaVar8, (byte) 19), !zxaVar8.f1() && mz7.p(B13));
                I.l(R.drawable.msg_view_file, rf6.M0(2131749712, null), new rua(zxaVar8, (byte) 20), (zxaVar8.C2 == null || zxaVar8.q1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new rua(zxaVar8, (byte) 21), rf6.M0(2131750096, null), zxaVar8.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(iArr[0] + zxaVar8.v0, -pm.M(2.0f));
                zxaVar8.w0(view, I, false);
                break;
            case 21:
                this.b.U1(true);
                break;
            case 22:
                zxa zxaVar9 = this.b;
                if (!zxaVar9.B2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (zxaVar9.g3 != null || !zxaVar9.C2(zxaVar9.B1())) {
                            zxaVar9.b2();
                            break;
                        } else {
                            zxaVar9.g2();
                            break;
                        }
                    } else {
                        zxaVar9.h1();
                        break;
                    }
                }
                break;
            case 23:
                this.b.T1();
                break;
            case 24:
                this.b.O1();
                break;
            case 25:
                zxa zxaVar10 = this.b;
                nxc B14 = zxaVar10.B1();
                if (mz7.B(B14)) {
                    if (!zxaVar10.f1()) {
                        mz7.w(zxaVar10.getContext(), zxaVar10.a, zxaVar10.K0, zxaVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B14.fixed_sale));
                        break;
                    } else if (!mz7.p(B14)) {
                        zxaVar10.X1();
                        break;
                    } else {
                        zxaVar10.Y1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    zxaVar10.h1();
                    break;
                } else {
                    nxc B15 = zxaVar10.B1();
                    if (B15 != null) {
                        if (B15.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar10.K0, zxaVar10.getContext());
                            alertDialog$Builder.a.V = rf6.a0(null, null, 2131749752, zxaVar10.s1());
                            alertDialog$Builder.a.X = rf6.M0(2131749753, null);
                            alertDialog$Builder.j(rf6.M0(2131750312, null), new pua(zxaVar10, B15, b));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 7));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            z77 z77Var2 = zxaVar10.E2;
                            if (z77Var2 != null && (facVar3 = z77Var2.k) != null) {
                                gac gacVar2 = facVar3.action;
                                if (gacVar2 instanceof ldc) {
                                    i = ((ldc) gacVar2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(zxaVar10.a).getCurrentTime()) {
                                        n2b.r1(zxaVar10.getContext(), zxaVar10.a, null, new qua(zxaVar10, B15, b), zxaVar10.K0);
                                        break;
                                    } else {
                                        Context context2 = zxaVar10.getContext();
                                        z77 z77Var3 = zxaVar10.E2;
                                        if (z77Var3 != null && (facVar2 = z77Var3.k) != null) {
                                            gac gacVar3 = facVar2.action;
                                            if (gacVar3 instanceof ldc) {
                                                i2 = ((ldc) gacVar3).can_resell_at;
                                                zxaVar10.A2(i2 - ConnectionsManager.getInstance(zxaVar10.a).getCurrentTime(), context2, true);
                                                break;
                                            }
                                        }
                                        etc etcVar4 = zxaVar10.C2;
                                        if (etcVar4 != null) {
                                            i2 = etcVar4.can_resell_at;
                                        }
                                        zxaVar10.A2(i2 - ConnectionsManager.getInstance(zxaVar10.a).getCurrentTime(), context2, true);
                                    }
                                }
                            }
                            etc etcVar5 = zxaVar10.C2;
                            i = etcVar5 != null ? etcVar5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(zxaVar10.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 26:
                this.b.R1();
                break;
            case 27:
                this.b.g2();
                break;
            case 28:
                this.b.onBackPressed();
                break;
            default:
                this.b.Y1();
                break;
        }
    }
}
