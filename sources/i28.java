// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class i28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g38 b;
    public final /* synthetic */ p54 c;

    public /* synthetic */ i28(g38 g38Var, p54 p54Var, byte b) {
        this.a = b;
        this.b = g38Var;
        this.c = p54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final p54 p54Var = this.c;
        final g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.v0(p54Var);
                break;
            default:
                c38 c38Var = g38Var.v0;
                s28 s28Var = g38Var.u1;
                do5 do5Var = g38Var.m1;
                LinearLayout linearLayout = new LinearLayout(g38Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = p54Var instanceof l77;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(g38Var.getContext());
                    bwe.X(textView, ave.y8, do5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(pm.o());
                    textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(rf6.M0(2131747204, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: m28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b4 = b2;
                            p54 p54Var3 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b4) {
                                case 0:
                                    if (p54Var3 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var3);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    g38Var2.x0(p54Var3, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var3);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof p6b) {
                                        ((p6b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof o89) {
                                        ((o89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var3;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var3).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var3 != null) {
                                        PointF K0 = g38Var2.K0(p54Var3);
                                        if (p54Var3 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            p54Var2 = p6bVar;
                                        } else if (p54Var3 instanceof rse) {
                                            rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                            rseVar.setDelegate(g38Var2);
                                            rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            p54Var2 = rseVar;
                                        }
                                        g38Var2.u0(p54Var2);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(p54Var2);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, g2i.o(-2, 44));
                }
                final byte b4 = 3;
                if (p54Var instanceof rse) {
                    TextView textView2 = new TextView(g38Var.getContext());
                    bwe.X(textView2, ave.y8, do5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(pm.o());
                    textView2.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!s28Var.c() || s28Var.d) && g38Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(rf6.M0(2131747202, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: m28
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                p54 p54Var2;
                                byte b42 = b5;
                                p54 p54Var3 = p54Var;
                                g38 g38Var2 = g38Var;
                                switch (b42) {
                                    case 0:
                                        if (p54Var3 instanceof wt9) {
                                            eeb eebVar = ((sdb) g38Var2).k2.g1;
                                            if (eebVar != null) {
                                                eebVar.B();
                                            }
                                        } else {
                                            g38Var2.v0(p54Var3);
                                        }
                                        o8 o8Var = g38Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        o8 o8Var2 = g38Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        g38Var2.x0(p54Var3, true);
                                        g38Var2.i0();
                                        o8 o8Var3 = g38Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        g38Var2.x0(null, true);
                                        g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                        o8 o8Var4 = g38Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        g38Var2.x0(null, true);
                                        g38Var2.E0((da6) p54Var3);
                                        o8 o8Var5 = g38Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (p54Var3 instanceof p6b) {
                                            ((p6b) p54Var3).r(true);
                                        } else if (p54Var3 instanceof o89) {
                                            ((o89) p54Var3).r(true);
                                        } else if (p54Var3 instanceof wt9) {
                                            wt9 wt9Var = (wt9) p54Var3;
                                            wt9Var.w0 = !wt9Var.w0;
                                            wt9Var.invalidate();
                                        } else {
                                            ((bf8) p54Var3).r(true);
                                        }
                                        o8 o8Var6 = g38Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        p54Var3.bringToFront();
                                        o8 o8Var7 = g38Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        c38 c38Var2 = g38Var2.v0;
                                        if (p54Var3 != null) {
                                            PointF K0 = g38Var2.K0(p54Var3);
                                            if (p54Var3 instanceof p6b) {
                                                p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                                p6bVar.setDelegate(g38Var2);
                                                c38Var2.addView(p6bVar);
                                                g38Var2.W();
                                                p54Var2 = p6bVar;
                                            } else if (p54Var3 instanceof rse) {
                                                rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                                rseVar.setDelegate(g38Var2);
                                                rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                                c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                                g38Var2.W();
                                                p54Var2 = rseVar;
                                            }
                                            g38Var2.u0(p54Var2);
                                            g38Var2.x0(null, true);
                                            g38Var2.U(p54Var2);
                                        }
                                        o8 o8Var8 = g38Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(rf6.M0(2131746967, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: m28
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                p54 p54Var2;
                                byte b42 = b3;
                                p54 p54Var3 = p54Var;
                                g38 g38Var2 = g38Var;
                                switch (b42) {
                                    case 0:
                                        if (p54Var3 instanceof wt9) {
                                            eeb eebVar = ((sdb) g38Var2).k2.g1;
                                            if (eebVar != null) {
                                                eebVar.B();
                                            }
                                        } else {
                                            g38Var2.v0(p54Var3);
                                        }
                                        o8 o8Var = g38Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        o8 o8Var2 = g38Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        g38Var2.x0(p54Var3, true);
                                        g38Var2.i0();
                                        o8 o8Var3 = g38Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        g38Var2.x0(null, true);
                                        g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                        o8 o8Var4 = g38Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        g38Var2.x0(null, true);
                                        g38Var2.E0((da6) p54Var3);
                                        o8 o8Var5 = g38Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (p54Var3 instanceof p6b) {
                                            ((p6b) p54Var3).r(true);
                                        } else if (p54Var3 instanceof o89) {
                                            ((o89) p54Var3).r(true);
                                        } else if (p54Var3 instanceof wt9) {
                                            wt9 wt9Var = (wt9) p54Var3;
                                            wt9Var.w0 = !wt9Var.w0;
                                            wt9Var.invalidate();
                                        } else {
                                            ((bf8) p54Var3).r(true);
                                        }
                                        o8 o8Var6 = g38Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        p54Var3.bringToFront();
                                        o8 o8Var7 = g38Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        c38 c38Var2 = g38Var2.v0;
                                        if (p54Var3 != null) {
                                            PointF K0 = g38Var2.K0(p54Var3);
                                            if (p54Var3 instanceof p6b) {
                                                p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                                p6bVar.setDelegate(g38Var2);
                                                c38Var2.addView(p6bVar);
                                                g38Var2.W();
                                                p54Var2 = p6bVar;
                                            } else if (p54Var3 instanceof rse) {
                                                rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                                rseVar.setDelegate(g38Var2);
                                                rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                                c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                                g38Var2.W();
                                                p54Var2 = rseVar;
                                            }
                                            g38Var2.u0(p54Var2);
                                            g38Var2.x0(null, true);
                                            g38Var2.U(p54Var2);
                                        }
                                        o8 o8Var8 = g38Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            g38Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, g2i.o(-2, 44));
                } else if (p54Var instanceof th6) {
                    TextView X = g38Var.X(1, rf6.M0(2131747202, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: m28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b4;
                            p54 p54Var3 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var3);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    g38Var2.x0(p54Var3, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var3);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof p6b) {
                                        ((p6b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof o89) {
                                        ((o89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var3;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var3).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var3 != null) {
                                        PointF K0 = g38Var2.K0(p54Var3);
                                        if (p54Var3 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            p54Var2 = p6bVar;
                                        } else if (p54Var3 instanceof rse) {
                                            rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                            rseVar.setDelegate(g38Var2);
                                            rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            p54Var2 = rseVar;
                                        }
                                        g38Var2.u0(p54Var2);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(p54Var2);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, g2i.o(-2, 44));
                } else if (p54Var instanceof da6) {
                    TextView X2 = g38Var.X(1, rf6.M0(2131747202, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: m28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b6;
                            p54 p54Var3 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var3);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    g38Var2.x0(p54Var3, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var3);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof p6b) {
                                        ((p6b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof o89) {
                                        ((o89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var3;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var3).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var3 != null) {
                                        PointF K0 = g38Var2.K0(p54Var3);
                                        if (p54Var3 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            p54Var2 = p6bVar;
                                        } else if (p54Var3 instanceof rse) {
                                            rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                            rseVar.setDelegate(g38Var2);
                                            rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            p54Var2 = rseVar;
                                        }
                                        g38Var2.u0(p54Var2);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(p54Var2);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, g2i.o(-2, 44));
                }
                if ((p54Var instanceof p6b) || (p54Var instanceof wt9) || (p54Var instanceof bf8) || (p54Var instanceof o89)) {
                    TextView X3 = g38Var.X(4, rf6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: m28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b7;
                            p54 p54Var3 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var3);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    g38Var2.x0(p54Var3, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var3);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof p6b) {
                                        ((p6b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof o89) {
                                        ((o89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var3;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var3).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var3 != null) {
                                        PointF K0 = g38Var2.K0(p54Var3);
                                        if (p54Var3 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            p54Var2 = p6bVar;
                                        } else if (p54Var3 instanceof rse) {
                                            rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                            rseVar.setDelegate(g38Var2);
                                            rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            p54Var2 = rseVar;
                                        }
                                        g38Var2.u0(p54Var2);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(p54Var2);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, g2i.o(-2, 44));
                }
                boolean z2 = p54Var instanceof bf8;
                if (c38Var.indexOfChild(p54Var) != c38Var.getChildCount() - 1 && !(p54Var instanceof o89)) {
                    TextView textView3 = new TextView(g38Var.getContext());
                    bwe.X(textView3, ave.y8, do5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(pm.o());
                    textView3.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(rf6.M0(2131747207, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: m28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b8;
                            p54 p54Var3 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var3);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    g38Var2.x0(p54Var3, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var3);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof p6b) {
                                        ((p6b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof o89) {
                                        ((o89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var3;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var3).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var3 != null) {
                                        PointF K0 = g38Var2.K0(p54Var3);
                                        if (p54Var3 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            p54Var2 = p6bVar;
                                        } else if (p54Var3 instanceof rse) {
                                            rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                            rseVar.setDelegate(g38Var2);
                                            rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            p54Var2 = rseVar;
                                        }
                                        g38Var2.u0(p54Var2);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(p54Var2);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, g2i.o(-2, 44));
                } else if (!(p54Var instanceof md1) && !z2 && !z && !(p54Var instanceof wt9) && !(p54Var instanceof th6) && !(p54Var instanceof c6g) && !(p54Var instanceof da6) && !(p54Var instanceof o89)) {
                    TextView textView4 = new TextView(g38Var.getContext());
                    bwe.X(textView4, ave.y8, do5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(pm.o());
                    textView4.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(rf6.M0(2131747203, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: m28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b9;
                            p54 p54Var3 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var3);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((rse) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    g38Var2.x0(p54Var3, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var3, new cd7(g38Var2, p54Var3, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var3);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof p6b) {
                                        ((p6b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof o89) {
                                        ((o89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var3;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var3).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var3 != null) {
                                        PointF K0 = g38Var2.K0(p54Var3);
                                        if (p54Var3 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var3, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            p54Var2 = p6bVar;
                                        } else if (p54Var3 instanceof rse) {
                                            rse rseVar = new rse(g38Var2.getContext(), (rse) p54Var3, K0);
                                            rseVar.setDelegate(g38Var2);
                                            rseVar.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            p54Var2 = rseVar;
                                        }
                                        g38Var2.u0(p54Var2);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(p54Var2);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, g2i.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = ave.c6;
                    int u0 = ave.u0(i2, do5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    bwe.R(childAt, ave.Y(u0, i4, i5, i6, i3), null, bwe.M(i2), do5Var);
                    i++;
                }
                g38Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
