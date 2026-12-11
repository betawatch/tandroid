// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m48 b;
    public final /* synthetic */ p64 c;

    public /* synthetic */ n38(m48 m48Var, p64 p64Var, byte b) {
        this.a = b;
        this.b = m48Var;
        this.c = p64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final p64 p64Var = this.c;
        final m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.v0(p64Var);
                break;
            default:
                g48 g48Var = m48Var.r0;
                w38 w38Var = m48Var.o1;
                gq5 gq5Var = m48Var.g1;
                LinearLayout linearLayout = new LinearLayout(m48Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = p64Var instanceof m97;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(m48Var.getContext());
                    hxb.X(textView, jwb.E8, gq5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(am.o());
                    textView.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(jh6.M0(2131747330, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: r38
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p64 p64Var2;
                            byte b4 = b2;
                            p64 p64Var3 = p64Var;
                            m48 m48Var2 = m48Var;
                            switch (b4) {
                                case 0:
                                    if (p64Var3 instanceof ex9) {
                                        rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                        if (rjbVar != null) {
                                            rjbVar.C();
                                        }
                                    } else {
                                        m48Var2.v0(p64Var3);
                                    }
                                    o8 o8Var = m48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    o8 o8Var2 = m48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m48Var2.x0(p64Var3, true);
                                    m48Var2.i0();
                                    o8 o8Var3 = m48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m48Var2.x0(null, true);
                                    m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                    o8 o8Var4 = m48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m48Var2.x0(null, true);
                                    m48Var2.E0((kc6) p64Var3);
                                    o8 o8Var5 = m48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p64Var3 instanceof dcb) {
                                        ((dcb) p64Var3).r(true);
                                    } else if (p64Var3 instanceof qb9) {
                                        ((qb9) p64Var3).r(true);
                                    } else if (p64Var3 instanceof ex9) {
                                        ex9 ex9Var = (ex9) p64Var3;
                                        ex9Var.t0 = !ex9Var.t0;
                                        ex9Var.invalidate();
                                    } else {
                                        ((hh8) p64Var3).r(true);
                                    }
                                    o8 o8Var6 = m48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p64Var3.bringToFront();
                                    o8 o8Var7 = m48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g48 g48Var2 = m48Var2.r0;
                                    if (p64Var3 != null) {
                                        PointF K0 = m48Var2.K0(p64Var3);
                                        if (p64Var3 instanceof dcb) {
                                            p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                            dcbVar.setDelegate(m48Var2);
                                            g48Var2.addView(dcbVar);
                                            m48Var2.W();
                                            p64Var2 = dcbVar;
                                        } else if (p64Var3 instanceof bub) {
                                            bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                            bubVar.setDelegate(m48Var2);
                                            bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                            g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                            m48Var2.W();
                                            p64Var2 = bubVar;
                                        }
                                        m48Var2.u0(p64Var2);
                                        m48Var2.x0(null, true);
                                        m48Var2.U(p64Var2);
                                    }
                                    o8 o8Var8 = m48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, b1f.o(-2, 44));
                }
                final byte b4 = 3;
                if (p64Var instanceof bub) {
                    TextView textView2 = new TextView(m48Var.getContext());
                    hxb.X(textView2, jwb.E8, gq5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(am.o());
                    textView2.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!w38Var.c() || w38Var.d) && m48Var.X1 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(jh6.M0(2131747328, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: r38
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                p64 p64Var2;
                                byte b42 = b5;
                                p64 p64Var3 = p64Var;
                                m48 m48Var2 = m48Var;
                                switch (b42) {
                                    case 0:
                                        if (p64Var3 instanceof ex9) {
                                            rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                            if (rjbVar != null) {
                                                rjbVar.C();
                                            }
                                        } else {
                                            m48Var2.v0(p64Var3);
                                        }
                                        o8 o8Var = m48Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                        o8 o8Var2 = m48Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        m48Var2.x0(p64Var3, true);
                                        m48Var2.i0();
                                        o8 o8Var3 = m48Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        m48Var2.x0(null, true);
                                        m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                        o8 o8Var4 = m48Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        m48Var2.x0(null, true);
                                        m48Var2.E0((kc6) p64Var3);
                                        o8 o8Var5 = m48Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (p64Var3 instanceof dcb) {
                                            ((dcb) p64Var3).r(true);
                                        } else if (p64Var3 instanceof qb9) {
                                            ((qb9) p64Var3).r(true);
                                        } else if (p64Var3 instanceof ex9) {
                                            ex9 ex9Var = (ex9) p64Var3;
                                            ex9Var.t0 = !ex9Var.t0;
                                            ex9Var.invalidate();
                                        } else {
                                            ((hh8) p64Var3).r(true);
                                        }
                                        o8 o8Var6 = m48Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        p64Var3.bringToFront();
                                        o8 o8Var7 = m48Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        g48 g48Var2 = m48Var2.r0;
                                        if (p64Var3 != null) {
                                            PointF K0 = m48Var2.K0(p64Var3);
                                            if (p64Var3 instanceof dcb) {
                                                p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                                dcbVar.setDelegate(m48Var2);
                                                g48Var2.addView(dcbVar);
                                                m48Var2.W();
                                                p64Var2 = dcbVar;
                                            } else if (p64Var3 instanceof bub) {
                                                bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                                bubVar.setDelegate(m48Var2);
                                                bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                                g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                                m48Var2.W();
                                                p64Var2 = bubVar;
                                            }
                                            m48Var2.u0(p64Var2);
                                            m48Var2.x0(null, true);
                                            m48Var2.U(p64Var2);
                                        }
                                        o8 o8Var8 = m48Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(jh6.M0(2131747093, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: r38
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                p64 p64Var2;
                                byte b42 = b3;
                                p64 p64Var3 = p64Var;
                                m48 m48Var2 = m48Var;
                                switch (b42) {
                                    case 0:
                                        if (p64Var3 instanceof ex9) {
                                            rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                            if (rjbVar != null) {
                                                rjbVar.C();
                                            }
                                        } else {
                                            m48Var2.v0(p64Var3);
                                        }
                                        o8 o8Var = m48Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                        o8 o8Var2 = m48Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        m48Var2.x0(p64Var3, true);
                                        m48Var2.i0();
                                        o8 o8Var3 = m48Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        m48Var2.x0(null, true);
                                        m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                        o8 o8Var4 = m48Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        m48Var2.x0(null, true);
                                        m48Var2.E0((kc6) p64Var3);
                                        o8 o8Var5 = m48Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (p64Var3 instanceof dcb) {
                                            ((dcb) p64Var3).r(true);
                                        } else if (p64Var3 instanceof qb9) {
                                            ((qb9) p64Var3).r(true);
                                        } else if (p64Var3 instanceof ex9) {
                                            ex9 ex9Var = (ex9) p64Var3;
                                            ex9Var.t0 = !ex9Var.t0;
                                            ex9Var.invalidate();
                                        } else {
                                            ((hh8) p64Var3).r(true);
                                        }
                                        o8 o8Var6 = m48Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        p64Var3.bringToFront();
                                        o8 o8Var7 = m48Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        g48 g48Var2 = m48Var2.r0;
                                        if (p64Var3 != null) {
                                            PointF K0 = m48Var2.K0(p64Var3);
                                            if (p64Var3 instanceof dcb) {
                                                p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                                dcbVar.setDelegate(m48Var2);
                                                g48Var2.addView(dcbVar);
                                                m48Var2.W();
                                                p64Var2 = dcbVar;
                                            } else if (p64Var3 instanceof bub) {
                                                bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                                bubVar.setDelegate(m48Var2);
                                                bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                                g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                                m48Var2.W();
                                                p64Var2 = bubVar;
                                            }
                                            m48Var2.u0(p64Var2);
                                            m48Var2.x0(null, true);
                                            m48Var2.U(p64Var2);
                                        }
                                        o8 o8Var8 = m48Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            m48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, b1f.o(-2, 44));
                } else if (p64Var instanceof oj6) {
                    TextView X = m48Var.X(1, jh6.M0(2131747328, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: r38
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p64 p64Var2;
                            byte b42 = b4;
                            p64 p64Var3 = p64Var;
                            m48 m48Var2 = m48Var;
                            switch (b42) {
                                case 0:
                                    if (p64Var3 instanceof ex9) {
                                        rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                        if (rjbVar != null) {
                                            rjbVar.C();
                                        }
                                    } else {
                                        m48Var2.v0(p64Var3);
                                    }
                                    o8 o8Var = m48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    o8 o8Var2 = m48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m48Var2.x0(p64Var3, true);
                                    m48Var2.i0();
                                    o8 o8Var3 = m48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m48Var2.x0(null, true);
                                    m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                    o8 o8Var4 = m48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m48Var2.x0(null, true);
                                    m48Var2.E0((kc6) p64Var3);
                                    o8 o8Var5 = m48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p64Var3 instanceof dcb) {
                                        ((dcb) p64Var3).r(true);
                                    } else if (p64Var3 instanceof qb9) {
                                        ((qb9) p64Var3).r(true);
                                    } else if (p64Var3 instanceof ex9) {
                                        ex9 ex9Var = (ex9) p64Var3;
                                        ex9Var.t0 = !ex9Var.t0;
                                        ex9Var.invalidate();
                                    } else {
                                        ((hh8) p64Var3).r(true);
                                    }
                                    o8 o8Var6 = m48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p64Var3.bringToFront();
                                    o8 o8Var7 = m48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g48 g48Var2 = m48Var2.r0;
                                    if (p64Var3 != null) {
                                        PointF K0 = m48Var2.K0(p64Var3);
                                        if (p64Var3 instanceof dcb) {
                                            p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                            dcbVar.setDelegate(m48Var2);
                                            g48Var2.addView(dcbVar);
                                            m48Var2.W();
                                            p64Var2 = dcbVar;
                                        } else if (p64Var3 instanceof bub) {
                                            bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                            bubVar.setDelegate(m48Var2);
                                            bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                            g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                            m48Var2.W();
                                            p64Var2 = bubVar;
                                        }
                                        m48Var2.u0(p64Var2);
                                        m48Var2.x0(null, true);
                                        m48Var2.U(p64Var2);
                                    }
                                    o8 o8Var8 = m48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, b1f.o(-2, 44));
                } else if (p64Var instanceof kc6) {
                    TextView X2 = m48Var.X(1, jh6.M0(2131747328, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: r38
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p64 p64Var2;
                            byte b42 = b6;
                            p64 p64Var3 = p64Var;
                            m48 m48Var2 = m48Var;
                            switch (b42) {
                                case 0:
                                    if (p64Var3 instanceof ex9) {
                                        rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                        if (rjbVar != null) {
                                            rjbVar.C();
                                        }
                                    } else {
                                        m48Var2.v0(p64Var3);
                                    }
                                    o8 o8Var = m48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    o8 o8Var2 = m48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m48Var2.x0(p64Var3, true);
                                    m48Var2.i0();
                                    o8 o8Var3 = m48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m48Var2.x0(null, true);
                                    m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                    o8 o8Var4 = m48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m48Var2.x0(null, true);
                                    m48Var2.E0((kc6) p64Var3);
                                    o8 o8Var5 = m48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p64Var3 instanceof dcb) {
                                        ((dcb) p64Var3).r(true);
                                    } else if (p64Var3 instanceof qb9) {
                                        ((qb9) p64Var3).r(true);
                                    } else if (p64Var3 instanceof ex9) {
                                        ex9 ex9Var = (ex9) p64Var3;
                                        ex9Var.t0 = !ex9Var.t0;
                                        ex9Var.invalidate();
                                    } else {
                                        ((hh8) p64Var3).r(true);
                                    }
                                    o8 o8Var6 = m48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p64Var3.bringToFront();
                                    o8 o8Var7 = m48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g48 g48Var2 = m48Var2.r0;
                                    if (p64Var3 != null) {
                                        PointF K0 = m48Var2.K0(p64Var3);
                                        if (p64Var3 instanceof dcb) {
                                            p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                            dcbVar.setDelegate(m48Var2);
                                            g48Var2.addView(dcbVar);
                                            m48Var2.W();
                                            p64Var2 = dcbVar;
                                        } else if (p64Var3 instanceof bub) {
                                            bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                            bubVar.setDelegate(m48Var2);
                                            bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                            g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                            m48Var2.W();
                                            p64Var2 = bubVar;
                                        }
                                        m48Var2.u0(p64Var2);
                                        m48Var2.x0(null, true);
                                        m48Var2.U(p64Var2);
                                    }
                                    o8 o8Var8 = m48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, b1f.o(-2, 44));
                }
                if ((p64Var instanceof dcb) || (p64Var instanceof ex9) || (p64Var instanceof hh8) || (p64Var instanceof qb9)) {
                    TextView X3 = m48Var.X(4, jh6.M0(2131750644, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: r38
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p64 p64Var2;
                            byte b42 = b7;
                            p64 p64Var3 = p64Var;
                            m48 m48Var2 = m48Var;
                            switch (b42) {
                                case 0:
                                    if (p64Var3 instanceof ex9) {
                                        rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                        if (rjbVar != null) {
                                            rjbVar.C();
                                        }
                                    } else {
                                        m48Var2.v0(p64Var3);
                                    }
                                    o8 o8Var = m48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    o8 o8Var2 = m48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m48Var2.x0(p64Var3, true);
                                    m48Var2.i0();
                                    o8 o8Var3 = m48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m48Var2.x0(null, true);
                                    m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                    o8 o8Var4 = m48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m48Var2.x0(null, true);
                                    m48Var2.E0((kc6) p64Var3);
                                    o8 o8Var5 = m48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p64Var3 instanceof dcb) {
                                        ((dcb) p64Var3).r(true);
                                    } else if (p64Var3 instanceof qb9) {
                                        ((qb9) p64Var3).r(true);
                                    } else if (p64Var3 instanceof ex9) {
                                        ex9 ex9Var = (ex9) p64Var3;
                                        ex9Var.t0 = !ex9Var.t0;
                                        ex9Var.invalidate();
                                    } else {
                                        ((hh8) p64Var3).r(true);
                                    }
                                    o8 o8Var6 = m48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p64Var3.bringToFront();
                                    o8 o8Var7 = m48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g48 g48Var2 = m48Var2.r0;
                                    if (p64Var3 != null) {
                                        PointF K0 = m48Var2.K0(p64Var3);
                                        if (p64Var3 instanceof dcb) {
                                            p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                            dcbVar.setDelegate(m48Var2);
                                            g48Var2.addView(dcbVar);
                                            m48Var2.W();
                                            p64Var2 = dcbVar;
                                        } else if (p64Var3 instanceof bub) {
                                            bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                            bubVar.setDelegate(m48Var2);
                                            bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                            g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                            m48Var2.W();
                                            p64Var2 = bubVar;
                                        }
                                        m48Var2.u0(p64Var2);
                                        m48Var2.x0(null, true);
                                        m48Var2.U(p64Var2);
                                    }
                                    o8 o8Var8 = m48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, b1f.o(-2, 44));
                }
                boolean z2 = p64Var instanceof hh8;
                if (g48Var.indexOfChild(p64Var) != g48Var.getChildCount() - 1 && !(p64Var instanceof qb9)) {
                    TextView textView3 = new TextView(m48Var.getContext());
                    hxb.X(textView3, jwb.E8, gq5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(am.o());
                    textView3.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(jh6.M0(2131747333, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: r38
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p64 p64Var2;
                            byte b42 = b8;
                            p64 p64Var3 = p64Var;
                            m48 m48Var2 = m48Var;
                            switch (b42) {
                                case 0:
                                    if (p64Var3 instanceof ex9) {
                                        rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                        if (rjbVar != null) {
                                            rjbVar.C();
                                        }
                                    } else {
                                        m48Var2.v0(p64Var3);
                                    }
                                    o8 o8Var = m48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    o8 o8Var2 = m48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m48Var2.x0(p64Var3, true);
                                    m48Var2.i0();
                                    o8 o8Var3 = m48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m48Var2.x0(null, true);
                                    m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                    o8 o8Var4 = m48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m48Var2.x0(null, true);
                                    m48Var2.E0((kc6) p64Var3);
                                    o8 o8Var5 = m48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p64Var3 instanceof dcb) {
                                        ((dcb) p64Var3).r(true);
                                    } else if (p64Var3 instanceof qb9) {
                                        ((qb9) p64Var3).r(true);
                                    } else if (p64Var3 instanceof ex9) {
                                        ex9 ex9Var = (ex9) p64Var3;
                                        ex9Var.t0 = !ex9Var.t0;
                                        ex9Var.invalidate();
                                    } else {
                                        ((hh8) p64Var3).r(true);
                                    }
                                    o8 o8Var6 = m48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p64Var3.bringToFront();
                                    o8 o8Var7 = m48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g48 g48Var2 = m48Var2.r0;
                                    if (p64Var3 != null) {
                                        PointF K0 = m48Var2.K0(p64Var3);
                                        if (p64Var3 instanceof dcb) {
                                            p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                            dcbVar.setDelegate(m48Var2);
                                            g48Var2.addView(dcbVar);
                                            m48Var2.W();
                                            p64Var2 = dcbVar;
                                        } else if (p64Var3 instanceof bub) {
                                            bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                            bubVar.setDelegate(m48Var2);
                                            bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                            g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                            m48Var2.W();
                                            p64Var2 = bubVar;
                                        }
                                        m48Var2.u0(p64Var2);
                                        m48Var2.x0(null, true);
                                        m48Var2.U(p64Var2);
                                    }
                                    o8 o8Var8 = m48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, b1f.o(-2, 44));
                } else if (!(p64Var instanceof vd1) && !z2 && !z && !(p64Var instanceof ex9) && !(p64Var instanceof oj6) && !(p64Var instanceof t5d) && !(p64Var instanceof kc6) && !(p64Var instanceof qb9)) {
                    TextView textView4 = new TextView(m48Var.getContext());
                    hxb.X(textView4, jwb.E8, gq5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(am.o());
                    textView4.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(jh6.M0(2131747329, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: r38
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p64 p64Var2;
                            byte b42 = b9;
                            p64 p64Var3 = p64Var;
                            m48 m48Var2 = m48Var;
                            switch (b42) {
                                case 0:
                                    if (p64Var3 instanceof ex9) {
                                        rjb rjbVar = ((fjb) m48Var2).e2.d1;
                                        if (rjbVar != null) {
                                            rjbVar.C();
                                        }
                                    } else {
                                        m48Var2.v0(p64Var3);
                                    }
                                    o8 o8Var = m48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((bub) p64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    o8 o8Var2 = m48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m48Var2.x0(p64Var3, true);
                                    m48Var2.i0();
                                    o8 o8Var3 = m48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m48Var2.x0(null, true);
                                    m48Var2.F0((oj6) p64Var3, new yf7(m48Var2, p64Var3, (byte) 5));
                                    o8 o8Var4 = m48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m48Var2.x0(null, true);
                                    m48Var2.E0((kc6) p64Var3);
                                    o8 o8Var5 = m48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p64Var3 instanceof dcb) {
                                        ((dcb) p64Var3).r(true);
                                    } else if (p64Var3 instanceof qb9) {
                                        ((qb9) p64Var3).r(true);
                                    } else if (p64Var3 instanceof ex9) {
                                        ex9 ex9Var = (ex9) p64Var3;
                                        ex9Var.t0 = !ex9Var.t0;
                                        ex9Var.invalidate();
                                    } else {
                                        ((hh8) p64Var3).r(true);
                                    }
                                    o8 o8Var6 = m48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p64Var3.bringToFront();
                                    o8 o8Var7 = m48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g48 g48Var2 = m48Var2.r0;
                                    if (p64Var3 != null) {
                                        PointF K0 = m48Var2.K0(p64Var3);
                                        if (p64Var3 instanceof dcb) {
                                            p64 dcbVar = new dcb(m48Var2.getContext(), (dcb) p64Var3, K0);
                                            dcbVar.setDelegate(m48Var2);
                                            g48Var2.addView(dcbVar);
                                            m48Var2.W();
                                            p64Var2 = dcbVar;
                                        } else if (p64Var3 instanceof bub) {
                                            bub bubVar = new bub(m48Var2.getContext(), (bub) p64Var3, K0);
                                            bubVar.setDelegate(m48Var2);
                                            bubVar.setMaxWidth(m48Var2.r1 - am.M(32.0f));
                                            g48Var2.addView(bubVar, b1f.c(-2.0f, -2));
                                            m48Var2.W();
                                            p64Var2 = bubVar;
                                        }
                                        m48Var2.u0(p64Var2);
                                        m48Var2.x0(null, true);
                                        m48Var2.U(p64Var2);
                                    }
                                    o8 o8Var8 = m48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        m48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, b1f.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = jwb.i6;
                    int w0 = jwb.w0(i2, gq5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    hxb.R(childAt, jwb.a0(w0, i4, i5, i6, i3), null, hxb.M(i2), gq5Var);
                    i++;
                }
                m48Var.i1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
