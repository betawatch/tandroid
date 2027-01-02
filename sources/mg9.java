// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mg9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;

    public /* synthetic */ mg9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nl9 W2;
        ql9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        dlc dlcVar = null;
        r7 = null;
        xjc xjcVar = null;
        dlcVar = null;
        final ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                ch9Var.w0();
                break;
            case 1:
                ch9Var.D0();
                break;
            case 2:
                if (!ch9Var.T.K2()) {
                    ch9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                gh9 gh9Var = ch9Var.T.U3;
                if (gh9Var != null) {
                    gh9Var.k();
                    break;
                }
                break;
            case 4:
                gh9 gh9Var2 = ch9Var.T.U3;
                if (gh9Var2 != null) {
                    gh9Var2.i();
                    break;
                }
                break;
            case 5:
                ch9Var.t0();
                break;
            case 6:
                ch9 ch9Var2 = this.b;
                if (!ch9Var2.F0) {
                    if (ch9Var2.E0 == null) {
                        d24 d24Var = new d24(ch9Var2, true, false, false, ch9Var2.getParentActivity(), true, null, ch9Var2.S, true, ch9Var2.getResourceProvider(), false, false);
                        ch9Var2.E0 = d24Var;
                        d24Var.setVisibility(8);
                        d24 d24Var2 = ch9Var2.E0;
                        d24Var2.z2 = false;
                        d24Var2.setDelegate(new mq6(ch9Var2, (byte) 19));
                        int indexOfChild = ch9Var2.S.indexOfChild(ch9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = ch9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = f2i.e(-1, ch9Var2.m0(), 87);
                        e.bottomMargin = ch9Var2.X0;
                        ch9Var2.S.addView(ch9Var2.E0, indexOfChild, e);
                    }
                    int m0 = ch9Var2.m0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = f2i.e(-1, m0, 87);
                    } else {
                        layoutParams.height = m0;
                    }
                    layoutParams.bottomMargin = ch9Var2.X0;
                    ch9Var2.E0.setLayoutParams(layoutParams);
                    ch9Var2.E0.setVisibility(0);
                    ch9Var2.F0 = true;
                    ch9Var2.H0 = m0 + ch9Var2.X0;
                    kg9 U2 = ch9Var2.T.U2();
                    if (U2 != null) {
                        pm.x1(U2);
                    }
                    ch9Var2.k0();
                    ch9Var2.f0.j(uy1.d, true);
                    break;
                } else {
                    ch9Var2.n0(true);
                    kg9 U22 = ch9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        pm.J3(U22);
                        break;
                    }
                }
                break;
            case 7:
                uv5 uv5Var = ch9Var.B0;
                if (uv5Var != null) {
                    uv5Var.v();
                    ch9Var.B0 = null;
                }
                final uv5 K = uv5.K(ch9Var, view);
                K.h0 = true;
                em0 V2 = ch9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, md6.M0(2131753952, null), new lg9(ch9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, md6.M0(2131753958, null), new lg9(ch9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, md6.M0(2131753955, null), new lg9(ch9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, md6.M0(2131753957, null), new lg9(ch9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof ejc);
                String M0 = md6.M0(2131753940, null);
                ni9 ni9Var = ch9Var.T;
                Objects.requireNonNull(ni9Var);
                K.i(z, R.drawable.iv_details, null, M0, new f72(ni9Var, (byte) 1));
                boolean q2 = ch9Var.T.q2();
                boolean t2 = ch9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, md6.M0(2131753966, null), new Runnable() { // from class: ug9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                uv5 uv5Var2 = K;
                                ch9 ch9Var3 = ch9Var;
                                switch (b4) {
                                    case 0:
                                        ch9Var3.T.w3(false);
                                        uv5Var2.v();
                                        break;
                                    default:
                                        ch9Var3.T.w3(true);
                                        uv5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, md6.M0(2131753951, null), new Runnable() { // from class: ug9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                uv5 uv5Var2 = K;
                                ch9 ch9Var3 = ch9Var;
                                switch (b4) {
                                    case 0:
                                        ch9Var3.T.w3(false);
                                        uv5Var2.v();
                                        break;
                                    default:
                                        ch9Var3.T.w3(true);
                                        uv5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                ch9Var.B0 = K;
                break;
            case 8:
                uv5 uv5Var2 = ch9Var.B0;
                if (uv5Var2 != null) {
                    uv5Var2.v();
                    ch9Var.B0 = null;
                }
                ni9 ni9Var2 = ch9Var.T;
                nl9 nl9Var = ni9Var2.t4;
                if (nl9Var == null && (W2 = ni9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = ch9Var.T.findFocus();
                    if ((findFocus instanceof kg9) && (q = W2.q((kg9) findFocus)) != null) {
                        dlcVar = q.b;
                    }
                    if (dlcVar != null) {
                        ch9Var.T.k2(W2);
                        if (W2.L.add(dlcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        nl9Var = W2;
                    }
                }
                if (nl9Var != null && nl9Var.getModel() != null && !nl9Var.L.isEmpty()) {
                    ch9Var.T.Q4(nl9Var);
                    break;
                } else {
                    ch9Var.T.W1(wl9.t(2, 2));
                    break;
                }
                break;
            case 9:
                uv5 uv5Var3 = ch9Var.B0;
                if (uv5Var3 != null) {
                    uv5Var3.v();
                    ch9Var.B0 = null;
                }
                em0 V22 = ch9Var.T.V2();
                if (V22 != null) {
                    oic oicVar = V22.b;
                    if (oicVar instanceof xjc) {
                        xjcVar = (xjc) oicVar;
                    }
                }
                k72.p0(ch9Var.getParentActivity(), (xjcVar == null || TextUtils.isEmpty(xjcVar.source)) ? "" : xjcVar.source, new qe9(ch9Var, xjcVar, (byte) 2), ch9Var.getResourceProvider());
                break;
            case 10:
                ch9Var.D0();
                h77 h77Var = ch9Var.S0;
                if (h77Var != null) {
                    h77Var.f(true);
                    ch9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                ch9Var.T.m4 = null;
                ch9Var.y0(90, 0);
                break;
            case 12:
                ch9Var.T.c5();
                ch9Var.L0();
                break;
            case 13:
                ch9Var.T.i4(view);
                break;
            case 14:
                ch9Var.T.j4();
                break;
            case 15:
                ch9Var.T.g4();
                break;
            default:
                ch9Var.T.k4();
                break;
        }
    }
}
