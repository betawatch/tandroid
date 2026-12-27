// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;
    public final /* synthetic */ cb4 c;

    public /* synthetic */ tb8(sc8 sc8Var, cb4 cb4Var, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = cb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final cb4 cb4Var = this.c;
        final sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.v0(cb4Var);
                break;
            default:
                oc8 oc8Var = sc8Var.v0;
                ec8 ec8Var = sc8Var.u1;
                uw5 uw5Var = sc8Var.m1;
                LinearLayout linearLayout = new LinearLayout(sc8Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = cb4Var instanceof rg7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(sc8Var.getContext());
                    hrd.X(textView, fqd.y8, uw5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(an.o());
                    textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(oo6.M0(2131747237, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: xb8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            cb4 cb4Var2;
                            byte b4 = b2;
                            cb4 cb4Var3 = cb4Var;
                            sc8 sc8Var2 = sc8Var;
                            switch (b4) {
                                case 0:
                                    if (cb4Var3 instanceof l6a) {
                                        dub dubVar = ((rtb) sc8Var2).k2.g1;
                                        if (dubVar != null) {
                                            dubVar.B();
                                        }
                                    } else {
                                        sc8Var2.v0(cb4Var3);
                                    }
                                    o8 o8Var = sc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    o8 o8Var2 = sc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sc8Var2.x0(cb4Var3, true);
                                    sc8Var2.i0();
                                    o8 o8Var3 = sc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                    o8 o8Var4 = sc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.E0((qj6) cb4Var3);
                                    o8 o8Var5 = sc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (cb4Var3 instanceof gmb) {
                                        ((gmb) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof ik9) {
                                        ((ik9) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof l6a) {
                                        l6a l6aVar = (l6a) cb4Var3;
                                        l6aVar.w0 = !l6aVar.w0;
                                        l6aVar.invalidate();
                                    } else {
                                        ((np8) cb4Var3).r(true);
                                    }
                                    o8 o8Var6 = sc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    cb4Var3.bringToFront();
                                    o8 o8Var7 = sc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    oc8 oc8Var2 = sc8Var2.v0;
                                    if (cb4Var3 != null) {
                                        PointF K0 = sc8Var2.K0(cb4Var3);
                                        if (cb4Var3 instanceof gmb) {
                                            cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                            gmbVar.setDelegate(sc8Var2);
                                            oc8Var2.addView(gmbVar);
                                            sc8Var2.W();
                                            cb4Var2 = gmbVar;
                                        } else if (cb4Var3 instanceof ynd) {
                                            ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                            yndVar.setDelegate(sc8Var2);
                                            yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                            oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                            sc8Var2.W();
                                            cb4Var2 = yndVar;
                                        }
                                        sc8Var2.u0(cb4Var2);
                                        sc8Var2.x0(null, true);
                                        sc8Var2.U(cb4Var2);
                                    }
                                    o8 o8Var8 = sc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, hyg.o(-2, 44));
                }
                final byte b4 = 3;
                if (cb4Var instanceof ynd) {
                    TextView textView2 = new TextView(sc8Var.getContext());
                    hrd.X(textView2, fqd.y8, uw5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(an.o());
                    textView2.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!ec8Var.c() || ec8Var.d) && sc8Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(oo6.M0(2131747235, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: xb8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                cb4 cb4Var2;
                                byte b42 = b5;
                                cb4 cb4Var3 = cb4Var;
                                sc8 sc8Var2 = sc8Var;
                                switch (b42) {
                                    case 0:
                                        if (cb4Var3 instanceof l6a) {
                                            dub dubVar = ((rtb) sc8Var2).k2.g1;
                                            if (dubVar != null) {
                                                dubVar.B();
                                            }
                                        } else {
                                            sc8Var2.v0(cb4Var3);
                                        }
                                        o8 o8Var = sc8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                        o8 o8Var2 = sc8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        sc8Var2.x0(cb4Var3, true);
                                        sc8Var2.i0();
                                        o8 o8Var3 = sc8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        sc8Var2.x0(null, true);
                                        sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                        o8 o8Var4 = sc8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        sc8Var2.x0(null, true);
                                        sc8Var2.E0((qj6) cb4Var3);
                                        o8 o8Var5 = sc8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (cb4Var3 instanceof gmb) {
                                            ((gmb) cb4Var3).r(true);
                                        } else if (cb4Var3 instanceof ik9) {
                                            ((ik9) cb4Var3).r(true);
                                        } else if (cb4Var3 instanceof l6a) {
                                            l6a l6aVar = (l6a) cb4Var3;
                                            l6aVar.w0 = !l6aVar.w0;
                                            l6aVar.invalidate();
                                        } else {
                                            ((np8) cb4Var3).r(true);
                                        }
                                        o8 o8Var6 = sc8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        cb4Var3.bringToFront();
                                        o8 o8Var7 = sc8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        oc8 oc8Var2 = sc8Var2.v0;
                                        if (cb4Var3 != null) {
                                            PointF K0 = sc8Var2.K0(cb4Var3);
                                            if (cb4Var3 instanceof gmb) {
                                                cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                                gmbVar.setDelegate(sc8Var2);
                                                oc8Var2.addView(gmbVar);
                                                sc8Var2.W();
                                                cb4Var2 = gmbVar;
                                            } else if (cb4Var3 instanceof ynd) {
                                                ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                                yndVar.setDelegate(sc8Var2);
                                                yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                                oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                                sc8Var2.W();
                                                cb4Var2 = yndVar;
                                            }
                                            sc8Var2.u0(cb4Var2);
                                            sc8Var2.x0(null, true);
                                            sc8Var2.U(cb4Var2);
                                        }
                                        o8 o8Var8 = sc8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(oo6.M0(2131747000, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: xb8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                cb4 cb4Var2;
                                byte b42 = b3;
                                cb4 cb4Var3 = cb4Var;
                                sc8 sc8Var2 = sc8Var;
                                switch (b42) {
                                    case 0:
                                        if (cb4Var3 instanceof l6a) {
                                            dub dubVar = ((rtb) sc8Var2).k2.g1;
                                            if (dubVar != null) {
                                                dubVar.B();
                                            }
                                        } else {
                                            sc8Var2.v0(cb4Var3);
                                        }
                                        o8 o8Var = sc8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                        o8 o8Var2 = sc8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        sc8Var2.x0(cb4Var3, true);
                                        sc8Var2.i0();
                                        o8 o8Var3 = sc8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        sc8Var2.x0(null, true);
                                        sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                        o8 o8Var4 = sc8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        sc8Var2.x0(null, true);
                                        sc8Var2.E0((qj6) cb4Var3);
                                        o8 o8Var5 = sc8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (cb4Var3 instanceof gmb) {
                                            ((gmb) cb4Var3).r(true);
                                        } else if (cb4Var3 instanceof ik9) {
                                            ((ik9) cb4Var3).r(true);
                                        } else if (cb4Var3 instanceof l6a) {
                                            l6a l6aVar = (l6a) cb4Var3;
                                            l6aVar.w0 = !l6aVar.w0;
                                            l6aVar.invalidate();
                                        } else {
                                            ((np8) cb4Var3).r(true);
                                        }
                                        o8 o8Var6 = sc8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        cb4Var3.bringToFront();
                                        o8 o8Var7 = sc8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        oc8 oc8Var2 = sc8Var2.v0;
                                        if (cb4Var3 != null) {
                                            PointF K0 = sc8Var2.K0(cb4Var3);
                                            if (cb4Var3 instanceof gmb) {
                                                cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                                gmbVar.setDelegate(sc8Var2);
                                                oc8Var2.addView(gmbVar);
                                                sc8Var2.W();
                                                cb4Var2 = gmbVar;
                                            } else if (cb4Var3 instanceof ynd) {
                                                ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                                yndVar.setDelegate(sc8Var2);
                                                yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                                oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                                sc8Var2.W();
                                                cb4Var2 = yndVar;
                                            }
                                            sc8Var2.u0(cb4Var2);
                                            sc8Var2.x0(null, true);
                                            sc8Var2.U(cb4Var2);
                                        }
                                        o8 o8Var8 = sc8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            sc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, hyg.o(-2, 44));
                } else if (cb4Var instanceof uq6) {
                    TextView X = sc8Var.X(1, oo6.M0(2131747235, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: xb8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            cb4 cb4Var2;
                            byte b42 = b4;
                            cb4 cb4Var3 = cb4Var;
                            sc8 sc8Var2 = sc8Var;
                            switch (b42) {
                                case 0:
                                    if (cb4Var3 instanceof l6a) {
                                        dub dubVar = ((rtb) sc8Var2).k2.g1;
                                        if (dubVar != null) {
                                            dubVar.B();
                                        }
                                    } else {
                                        sc8Var2.v0(cb4Var3);
                                    }
                                    o8 o8Var = sc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    o8 o8Var2 = sc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sc8Var2.x0(cb4Var3, true);
                                    sc8Var2.i0();
                                    o8 o8Var3 = sc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                    o8 o8Var4 = sc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.E0((qj6) cb4Var3);
                                    o8 o8Var5 = sc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (cb4Var3 instanceof gmb) {
                                        ((gmb) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof ik9) {
                                        ((ik9) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof l6a) {
                                        l6a l6aVar = (l6a) cb4Var3;
                                        l6aVar.w0 = !l6aVar.w0;
                                        l6aVar.invalidate();
                                    } else {
                                        ((np8) cb4Var3).r(true);
                                    }
                                    o8 o8Var6 = sc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    cb4Var3.bringToFront();
                                    o8 o8Var7 = sc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    oc8 oc8Var2 = sc8Var2.v0;
                                    if (cb4Var3 != null) {
                                        PointF K0 = sc8Var2.K0(cb4Var3);
                                        if (cb4Var3 instanceof gmb) {
                                            cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                            gmbVar.setDelegate(sc8Var2);
                                            oc8Var2.addView(gmbVar);
                                            sc8Var2.W();
                                            cb4Var2 = gmbVar;
                                        } else if (cb4Var3 instanceof ynd) {
                                            ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                            yndVar.setDelegate(sc8Var2);
                                            yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                            oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                            sc8Var2.W();
                                            cb4Var2 = yndVar;
                                        }
                                        sc8Var2.u0(cb4Var2);
                                        sc8Var2.x0(null, true);
                                        sc8Var2.U(cb4Var2);
                                    }
                                    o8 o8Var8 = sc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, hyg.o(-2, 44));
                } else if (cb4Var instanceof qj6) {
                    TextView X2 = sc8Var.X(1, oo6.M0(2131747235, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: xb8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            cb4 cb4Var2;
                            byte b42 = b6;
                            cb4 cb4Var3 = cb4Var;
                            sc8 sc8Var2 = sc8Var;
                            switch (b42) {
                                case 0:
                                    if (cb4Var3 instanceof l6a) {
                                        dub dubVar = ((rtb) sc8Var2).k2.g1;
                                        if (dubVar != null) {
                                            dubVar.B();
                                        }
                                    } else {
                                        sc8Var2.v0(cb4Var3);
                                    }
                                    o8 o8Var = sc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    o8 o8Var2 = sc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sc8Var2.x0(cb4Var3, true);
                                    sc8Var2.i0();
                                    o8 o8Var3 = sc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                    o8 o8Var4 = sc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.E0((qj6) cb4Var3);
                                    o8 o8Var5 = sc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (cb4Var3 instanceof gmb) {
                                        ((gmb) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof ik9) {
                                        ((ik9) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof l6a) {
                                        l6a l6aVar = (l6a) cb4Var3;
                                        l6aVar.w0 = !l6aVar.w0;
                                        l6aVar.invalidate();
                                    } else {
                                        ((np8) cb4Var3).r(true);
                                    }
                                    o8 o8Var6 = sc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    cb4Var3.bringToFront();
                                    o8 o8Var7 = sc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    oc8 oc8Var2 = sc8Var2.v0;
                                    if (cb4Var3 != null) {
                                        PointF K0 = sc8Var2.K0(cb4Var3);
                                        if (cb4Var3 instanceof gmb) {
                                            cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                            gmbVar.setDelegate(sc8Var2);
                                            oc8Var2.addView(gmbVar);
                                            sc8Var2.W();
                                            cb4Var2 = gmbVar;
                                        } else if (cb4Var3 instanceof ynd) {
                                            ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                            yndVar.setDelegate(sc8Var2);
                                            yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                            oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                            sc8Var2.W();
                                            cb4Var2 = yndVar;
                                        }
                                        sc8Var2.u0(cb4Var2);
                                        sc8Var2.x0(null, true);
                                        sc8Var2.U(cb4Var2);
                                    }
                                    o8 o8Var8 = sc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, hyg.o(-2, 44));
                }
                if ((cb4Var instanceof gmb) || (cb4Var instanceof l6a) || (cb4Var instanceof np8) || (cb4Var instanceof ik9)) {
                    TextView X3 = sc8Var.X(4, oo6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: xb8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            cb4 cb4Var2;
                            byte b42 = b7;
                            cb4 cb4Var3 = cb4Var;
                            sc8 sc8Var2 = sc8Var;
                            switch (b42) {
                                case 0:
                                    if (cb4Var3 instanceof l6a) {
                                        dub dubVar = ((rtb) sc8Var2).k2.g1;
                                        if (dubVar != null) {
                                            dubVar.B();
                                        }
                                    } else {
                                        sc8Var2.v0(cb4Var3);
                                    }
                                    o8 o8Var = sc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    o8 o8Var2 = sc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sc8Var2.x0(cb4Var3, true);
                                    sc8Var2.i0();
                                    o8 o8Var3 = sc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                    o8 o8Var4 = sc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.E0((qj6) cb4Var3);
                                    o8 o8Var5 = sc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (cb4Var3 instanceof gmb) {
                                        ((gmb) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof ik9) {
                                        ((ik9) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof l6a) {
                                        l6a l6aVar = (l6a) cb4Var3;
                                        l6aVar.w0 = !l6aVar.w0;
                                        l6aVar.invalidate();
                                    } else {
                                        ((np8) cb4Var3).r(true);
                                    }
                                    o8 o8Var6 = sc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    cb4Var3.bringToFront();
                                    o8 o8Var7 = sc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    oc8 oc8Var2 = sc8Var2.v0;
                                    if (cb4Var3 != null) {
                                        PointF K0 = sc8Var2.K0(cb4Var3);
                                        if (cb4Var3 instanceof gmb) {
                                            cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                            gmbVar.setDelegate(sc8Var2);
                                            oc8Var2.addView(gmbVar);
                                            sc8Var2.W();
                                            cb4Var2 = gmbVar;
                                        } else if (cb4Var3 instanceof ynd) {
                                            ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                            yndVar.setDelegate(sc8Var2);
                                            yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                            oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                            sc8Var2.W();
                                            cb4Var2 = yndVar;
                                        }
                                        sc8Var2.u0(cb4Var2);
                                        sc8Var2.x0(null, true);
                                        sc8Var2.U(cb4Var2);
                                    }
                                    o8 o8Var8 = sc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, hyg.o(-2, 44));
                }
                boolean z2 = cb4Var instanceof np8;
                if (oc8Var.indexOfChild(cb4Var) != oc8Var.getChildCount() - 1 && !(cb4Var instanceof ik9)) {
                    TextView textView3 = new TextView(sc8Var.getContext());
                    hrd.X(textView3, fqd.y8, uw5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(an.o());
                    textView3.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(oo6.M0(2131747240, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: xb8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            cb4 cb4Var2;
                            byte b42 = b8;
                            cb4 cb4Var3 = cb4Var;
                            sc8 sc8Var2 = sc8Var;
                            switch (b42) {
                                case 0:
                                    if (cb4Var3 instanceof l6a) {
                                        dub dubVar = ((rtb) sc8Var2).k2.g1;
                                        if (dubVar != null) {
                                            dubVar.B();
                                        }
                                    } else {
                                        sc8Var2.v0(cb4Var3);
                                    }
                                    o8 o8Var = sc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    o8 o8Var2 = sc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sc8Var2.x0(cb4Var3, true);
                                    sc8Var2.i0();
                                    o8 o8Var3 = sc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                    o8 o8Var4 = sc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.E0((qj6) cb4Var3);
                                    o8 o8Var5 = sc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (cb4Var3 instanceof gmb) {
                                        ((gmb) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof ik9) {
                                        ((ik9) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof l6a) {
                                        l6a l6aVar = (l6a) cb4Var3;
                                        l6aVar.w0 = !l6aVar.w0;
                                        l6aVar.invalidate();
                                    } else {
                                        ((np8) cb4Var3).r(true);
                                    }
                                    o8 o8Var6 = sc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    cb4Var3.bringToFront();
                                    o8 o8Var7 = sc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    oc8 oc8Var2 = sc8Var2.v0;
                                    if (cb4Var3 != null) {
                                        PointF K0 = sc8Var2.K0(cb4Var3);
                                        if (cb4Var3 instanceof gmb) {
                                            cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                            gmbVar.setDelegate(sc8Var2);
                                            oc8Var2.addView(gmbVar);
                                            sc8Var2.W();
                                            cb4Var2 = gmbVar;
                                        } else if (cb4Var3 instanceof ynd) {
                                            ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                            yndVar.setDelegate(sc8Var2);
                                            yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                            oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                            sc8Var2.W();
                                            cb4Var2 = yndVar;
                                        }
                                        sc8Var2.u0(cb4Var2);
                                        sc8Var2.x0(null, true);
                                        sc8Var2.U(cb4Var2);
                                    }
                                    o8 o8Var8 = sc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, hyg.o(-2, 44));
                } else if (!(cb4Var instanceof if1) && !z2 && !z && !(cb4Var instanceof l6a) && !(cb4Var instanceof uq6) && !(cb4Var instanceof o2f) && !(cb4Var instanceof qj6) && !(cb4Var instanceof ik9)) {
                    TextView textView4 = new TextView(sc8Var.getContext());
                    hrd.X(textView4, fqd.y8, uw5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(an.o());
                    textView4.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(oo6.M0(2131747236, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: xb8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            cb4 cb4Var2;
                            byte b42 = b9;
                            cb4 cb4Var3 = cb4Var;
                            sc8 sc8Var2 = sc8Var;
                            switch (b42) {
                                case 0:
                                    if (cb4Var3 instanceof l6a) {
                                        dub dubVar = ((rtb) sc8Var2).k2.g1;
                                        if (dubVar != null) {
                                            dubVar.B();
                                        }
                                    } else {
                                        sc8Var2.v0(cb4Var3);
                                    }
                                    o8 o8Var = sc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ynd) cb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    o8 o8Var2 = sc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sc8Var2.x0(cb4Var3, true);
                                    sc8Var2.i0();
                                    o8 o8Var3 = sc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.F0((uq6) cb4Var3, new pm7(sc8Var2, cb4Var3, (byte) 7));
                                    o8 o8Var4 = sc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sc8Var2.x0(null, true);
                                    sc8Var2.E0((qj6) cb4Var3);
                                    o8 o8Var5 = sc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (cb4Var3 instanceof gmb) {
                                        ((gmb) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof ik9) {
                                        ((ik9) cb4Var3).r(true);
                                    } else if (cb4Var3 instanceof l6a) {
                                        l6a l6aVar = (l6a) cb4Var3;
                                        l6aVar.w0 = !l6aVar.w0;
                                        l6aVar.invalidate();
                                    } else {
                                        ((np8) cb4Var3).r(true);
                                    }
                                    o8 o8Var6 = sc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    cb4Var3.bringToFront();
                                    o8 o8Var7 = sc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    oc8 oc8Var2 = sc8Var2.v0;
                                    if (cb4Var3 != null) {
                                        PointF K0 = sc8Var2.K0(cb4Var3);
                                        if (cb4Var3 instanceof gmb) {
                                            cb4 gmbVar = new gmb(sc8Var2.getContext(), (gmb) cb4Var3, K0);
                                            gmbVar.setDelegate(sc8Var2);
                                            oc8Var2.addView(gmbVar);
                                            sc8Var2.W();
                                            cb4Var2 = gmbVar;
                                        } else if (cb4Var3 instanceof ynd) {
                                            ynd yndVar = new ynd(sc8Var2.getContext(), (ynd) cb4Var3, K0);
                                            yndVar.setDelegate(sc8Var2);
                                            yndVar.setMaxWidth(sc8Var2.x1 - an.M(32.0f));
                                            oc8Var2.addView(yndVar, hyg.c(-2.0f, -2));
                                            sc8Var2.W();
                                            cb4Var2 = yndVar;
                                        }
                                        sc8Var2.u0(cb4Var2);
                                        sc8Var2.x0(null, true);
                                        sc8Var2.U(cb4Var2);
                                    }
                                    o8 o8Var8 = sc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, hyg.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = fqd.c6;
                    int u0 = fqd.u0(i2, uw5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    hrd.R(childAt, fqd.Y(u0, i4, i5, i6, i3), null, hrd.M(i2), uw5Var);
                    i++;
                }
                sc8Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
