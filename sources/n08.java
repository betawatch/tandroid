// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l18 b;
    public final /* synthetic */ p54 c;

    public /* synthetic */ n08(l18 l18Var, p54 p54Var, byte b) {
        this.a = b;
        this.b = l18Var;
        this.c = p54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final p54 p54Var = this.c;
        final l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.B0(p54Var);
                break;
            default:
                g18 g18Var = l18Var.H0;
                w08 w08Var = l18Var.E1;
                vn5 vn5Var = l18Var.w1;
                LinearLayout linearLayout = new LinearLayout(l18Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = p54Var instanceof k77;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(l18Var.getContext());
                    aub.X(textView, ctb.E8, vn5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(gl.o());
                    textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ve6.M0(2131747391, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: r08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b4 = b2;
                            p54 p54Var3 = p54Var;
                            l18 l18Var2 = l18Var;
                            switch (b4) {
                                case 0:
                                    if (p54Var3 instanceof iu9) {
                                        kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                        if (kgbVar != null) {
                                            kgbVar.B();
                                        }
                                    } else {
                                        l18Var2.B0(p54Var3);
                                    }
                                    m8 m8Var = l18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                    }
                                    m8 m8Var2 = l18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l18Var2.C0(p54Var3, true);
                                    l18Var2.o0();
                                    m8 m8Var3 = l18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l18Var2.C0(null, true);
                                    l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                    m8 m8Var4 = l18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l18Var2.C0(null, true);
                                    l18Var2.J0((w96) p54Var3);
                                    m8 m8Var5 = l18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof w8b) {
                                        ((w8b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof j89) {
                                        ((j89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof iu9) {
                                        iu9 iu9Var = (iu9) p54Var3;
                                        iu9Var.t0 = !iu9Var.t0;
                                        iu9Var.invalidate();
                                    } else {
                                        ((fe8) p54Var3).r(true);
                                    }
                                    m8 m8Var6 = l18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    m8 m8Var7 = l18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g18 g18Var2 = l18Var2.H0;
                                    if (p54Var3 != null) {
                                        PointF P0 = l18Var2.P0(p54Var3);
                                        if (p54Var3 instanceof w8b) {
                                            p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                            w8bVar.setDelegate(l18Var2);
                                            g18Var2.addView(w8bVar);
                                            l18Var2.c0();
                                            p54Var2 = w8bVar;
                                        } else if (p54Var3 instanceof vqb) {
                                            vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                            vqbVar.setDelegate(l18Var2);
                                            vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                            g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                            l18Var2.c0();
                                            p54Var2 = vqbVar;
                                        }
                                        l18Var2.A0(p54Var2);
                                        l18Var2.C0(null, true);
                                        l18Var2.a0(p54Var2);
                                    }
                                    m8 m8Var8 = l18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, uxe.o(-2, 44));
                }
                final byte b4 = 3;
                if (p54Var instanceof vqb) {
                    TextView textView2 = new TextView(l18Var.getContext());
                    aub.X(textView2, ctb.E8, vn5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(gl.o());
                    textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!w08Var.c() || w08Var.d) && l18Var.n2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(ve6.M0(2131747389, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: r08
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                p54 p54Var2;
                                byte b42 = b5;
                                p54 p54Var3 = p54Var;
                                l18 l18Var2 = l18Var;
                                switch (b42) {
                                    case 0:
                                        if (p54Var3 instanceof iu9) {
                                            kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                            if (kgbVar != null) {
                                                kgbVar.B();
                                            }
                                        } else {
                                            l18Var2.B0(p54Var3);
                                        }
                                        m8 m8Var = l18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ae4.g(e, true);
                                        }
                                        m8 m8Var2 = l18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        l18Var2.C0(p54Var3, true);
                                        l18Var2.o0();
                                        m8 m8Var3 = l18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        l18Var2.C0(null, true);
                                        l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                        m8 m8Var4 = l18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        l18Var2.C0(null, true);
                                        l18Var2.J0((w96) p54Var3);
                                        m8 m8Var5 = l18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (p54Var3 instanceof w8b) {
                                            ((w8b) p54Var3).r(true);
                                        } else if (p54Var3 instanceof j89) {
                                            ((j89) p54Var3).r(true);
                                        } else if (p54Var3 instanceof iu9) {
                                            iu9 iu9Var = (iu9) p54Var3;
                                            iu9Var.t0 = !iu9Var.t0;
                                            iu9Var.invalidate();
                                        } else {
                                            ((fe8) p54Var3).r(true);
                                        }
                                        m8 m8Var6 = l18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        p54Var3.bringToFront();
                                        m8 m8Var7 = l18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        g18 g18Var2 = l18Var2.H0;
                                        if (p54Var3 != null) {
                                            PointF P0 = l18Var2.P0(p54Var3);
                                            if (p54Var3 instanceof w8b) {
                                                p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                                w8bVar.setDelegate(l18Var2);
                                                g18Var2.addView(w8bVar);
                                                l18Var2.c0();
                                                p54Var2 = w8bVar;
                                            } else if (p54Var3 instanceof vqb) {
                                                vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                                vqbVar.setDelegate(l18Var2);
                                                vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                                g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                                l18Var2.c0();
                                                p54Var2 = vqbVar;
                                            }
                                            l18Var2.A0(p54Var2);
                                            l18Var2.C0(null, true);
                                            l18Var2.a0(p54Var2);
                                        }
                                        m8 m8Var8 = l18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(ve6.M0(2131747154, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: r08
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                p54 p54Var2;
                                byte b42 = b3;
                                p54 p54Var3 = p54Var;
                                l18 l18Var2 = l18Var;
                                switch (b42) {
                                    case 0:
                                        if (p54Var3 instanceof iu9) {
                                            kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                            if (kgbVar != null) {
                                                kgbVar.B();
                                            }
                                        } else {
                                            l18Var2.B0(p54Var3);
                                        }
                                        m8 m8Var = l18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ae4.g(e, true);
                                        }
                                        m8 m8Var2 = l18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        l18Var2.C0(p54Var3, true);
                                        l18Var2.o0();
                                        m8 m8Var3 = l18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        l18Var2.C0(null, true);
                                        l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                        m8 m8Var4 = l18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        l18Var2.C0(null, true);
                                        l18Var2.J0((w96) p54Var3);
                                        m8 m8Var5 = l18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (p54Var3 instanceof w8b) {
                                            ((w8b) p54Var3).r(true);
                                        } else if (p54Var3 instanceof j89) {
                                            ((j89) p54Var3).r(true);
                                        } else if (p54Var3 instanceof iu9) {
                                            iu9 iu9Var = (iu9) p54Var3;
                                            iu9Var.t0 = !iu9Var.t0;
                                            iu9Var.invalidate();
                                        } else {
                                            ((fe8) p54Var3).r(true);
                                        }
                                        m8 m8Var6 = l18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        p54Var3.bringToFront();
                                        m8 m8Var7 = l18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        g18 g18Var2 = l18Var2.H0;
                                        if (p54Var3 != null) {
                                            PointF P0 = l18Var2.P0(p54Var3);
                                            if (p54Var3 instanceof w8b) {
                                                p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                                w8bVar.setDelegate(l18Var2);
                                                g18Var2.addView(w8bVar);
                                                l18Var2.c0();
                                                p54Var2 = w8bVar;
                                            } else if (p54Var3 instanceof vqb) {
                                                vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                                vqbVar.setDelegate(l18Var2);
                                                vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                                g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                                l18Var2.c0();
                                                p54Var2 = vqbVar;
                                            }
                                            l18Var2.A0(p54Var2);
                                            l18Var2.C0(null, true);
                                            l18Var2.a0(p54Var2);
                                        }
                                        m8 m8Var8 = l18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            l18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, uxe.o(-2, 44));
                } else if (p54Var instanceof ah6) {
                    TextView d0 = l18Var.d0(1, ve6.M0(2131747389, null));
                    d0.setOnClickListener(new View.OnClickListener() { // from class: r08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b4;
                            p54 p54Var3 = p54Var;
                            l18 l18Var2 = l18Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof iu9) {
                                        kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                        if (kgbVar != null) {
                                            kgbVar.B();
                                        }
                                    } else {
                                        l18Var2.B0(p54Var3);
                                    }
                                    m8 m8Var = l18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                    }
                                    m8 m8Var2 = l18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l18Var2.C0(p54Var3, true);
                                    l18Var2.o0();
                                    m8 m8Var3 = l18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l18Var2.C0(null, true);
                                    l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                    m8 m8Var4 = l18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l18Var2.C0(null, true);
                                    l18Var2.J0((w96) p54Var3);
                                    m8 m8Var5 = l18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof w8b) {
                                        ((w8b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof j89) {
                                        ((j89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof iu9) {
                                        iu9 iu9Var = (iu9) p54Var3;
                                        iu9Var.t0 = !iu9Var.t0;
                                        iu9Var.invalidate();
                                    } else {
                                        ((fe8) p54Var3).r(true);
                                    }
                                    m8 m8Var6 = l18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    m8 m8Var7 = l18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g18 g18Var2 = l18Var2.H0;
                                    if (p54Var3 != null) {
                                        PointF P0 = l18Var2.P0(p54Var3);
                                        if (p54Var3 instanceof w8b) {
                                            p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                            w8bVar.setDelegate(l18Var2);
                                            g18Var2.addView(w8bVar);
                                            l18Var2.c0();
                                            p54Var2 = w8bVar;
                                        } else if (p54Var3 instanceof vqb) {
                                            vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                            vqbVar.setDelegate(l18Var2);
                                            vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                            g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                            l18Var2.c0();
                                            p54Var2 = vqbVar;
                                        }
                                        l18Var2.A0(p54Var2);
                                        l18Var2.C0(null, true);
                                        l18Var2.a0(p54Var2);
                                    }
                                    m8 m8Var8 = l18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d0, uxe.o(-2, 44));
                } else if (p54Var instanceof w96) {
                    TextView d02 = l18Var.d0(1, ve6.M0(2131747389, null));
                    final byte b6 = 4;
                    d02.setOnClickListener(new View.OnClickListener() { // from class: r08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b6;
                            p54 p54Var3 = p54Var;
                            l18 l18Var2 = l18Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof iu9) {
                                        kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                        if (kgbVar != null) {
                                            kgbVar.B();
                                        }
                                    } else {
                                        l18Var2.B0(p54Var3);
                                    }
                                    m8 m8Var = l18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                    }
                                    m8 m8Var2 = l18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l18Var2.C0(p54Var3, true);
                                    l18Var2.o0();
                                    m8 m8Var3 = l18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l18Var2.C0(null, true);
                                    l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                    m8 m8Var4 = l18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l18Var2.C0(null, true);
                                    l18Var2.J0((w96) p54Var3);
                                    m8 m8Var5 = l18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof w8b) {
                                        ((w8b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof j89) {
                                        ((j89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof iu9) {
                                        iu9 iu9Var = (iu9) p54Var3;
                                        iu9Var.t0 = !iu9Var.t0;
                                        iu9Var.invalidate();
                                    } else {
                                        ((fe8) p54Var3).r(true);
                                    }
                                    m8 m8Var6 = l18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    m8 m8Var7 = l18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g18 g18Var2 = l18Var2.H0;
                                    if (p54Var3 != null) {
                                        PointF P0 = l18Var2.P0(p54Var3);
                                        if (p54Var3 instanceof w8b) {
                                            p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                            w8bVar.setDelegate(l18Var2);
                                            g18Var2.addView(w8bVar);
                                            l18Var2.c0();
                                            p54Var2 = w8bVar;
                                        } else if (p54Var3 instanceof vqb) {
                                            vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                            vqbVar.setDelegate(l18Var2);
                                            vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                            g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                            l18Var2.c0();
                                            p54Var2 = vqbVar;
                                        }
                                        l18Var2.A0(p54Var2);
                                        l18Var2.C0(null, true);
                                        l18Var2.a0(p54Var2);
                                    }
                                    m8 m8Var8 = l18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d02, uxe.o(-2, 44));
                }
                if ((p54Var instanceof w8b) || (p54Var instanceof iu9) || (p54Var instanceof fe8) || (p54Var instanceof j89)) {
                    TextView d03 = l18Var.d0(4, ve6.M0(2131750642, null));
                    final byte b7 = 5;
                    d03.setOnClickListener(new View.OnClickListener() { // from class: r08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b7;
                            p54 p54Var3 = p54Var;
                            l18 l18Var2 = l18Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof iu9) {
                                        kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                        if (kgbVar != null) {
                                            kgbVar.B();
                                        }
                                    } else {
                                        l18Var2.B0(p54Var3);
                                    }
                                    m8 m8Var = l18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                    }
                                    m8 m8Var2 = l18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l18Var2.C0(p54Var3, true);
                                    l18Var2.o0();
                                    m8 m8Var3 = l18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l18Var2.C0(null, true);
                                    l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                    m8 m8Var4 = l18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l18Var2.C0(null, true);
                                    l18Var2.J0((w96) p54Var3);
                                    m8 m8Var5 = l18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof w8b) {
                                        ((w8b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof j89) {
                                        ((j89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof iu9) {
                                        iu9 iu9Var = (iu9) p54Var3;
                                        iu9Var.t0 = !iu9Var.t0;
                                        iu9Var.invalidate();
                                    } else {
                                        ((fe8) p54Var3).r(true);
                                    }
                                    m8 m8Var6 = l18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    m8 m8Var7 = l18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g18 g18Var2 = l18Var2.H0;
                                    if (p54Var3 != null) {
                                        PointF P0 = l18Var2.P0(p54Var3);
                                        if (p54Var3 instanceof w8b) {
                                            p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                            w8bVar.setDelegate(l18Var2);
                                            g18Var2.addView(w8bVar);
                                            l18Var2.c0();
                                            p54Var2 = w8bVar;
                                        } else if (p54Var3 instanceof vqb) {
                                            vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                            vqbVar.setDelegate(l18Var2);
                                            vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                            g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                            l18Var2.c0();
                                            p54Var2 = vqbVar;
                                        }
                                        l18Var2.A0(p54Var2);
                                        l18Var2.C0(null, true);
                                        l18Var2.a0(p54Var2);
                                    }
                                    m8 m8Var8 = l18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d03, uxe.o(-2, 44));
                }
                boolean z2 = p54Var instanceof fe8;
                if (g18Var.indexOfChild(p54Var) != g18Var.getChildCount() - 1 && !(p54Var instanceof j89)) {
                    TextView textView3 = new TextView(l18Var.getContext());
                    aub.X(textView3, ctb.E8, vn5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(gl.o());
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ve6.M0(2131747394, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: r08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b8;
                            p54 p54Var3 = p54Var;
                            l18 l18Var2 = l18Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof iu9) {
                                        kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                        if (kgbVar != null) {
                                            kgbVar.B();
                                        }
                                    } else {
                                        l18Var2.B0(p54Var3);
                                    }
                                    m8 m8Var = l18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                    }
                                    m8 m8Var2 = l18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l18Var2.C0(p54Var3, true);
                                    l18Var2.o0();
                                    m8 m8Var3 = l18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l18Var2.C0(null, true);
                                    l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                    m8 m8Var4 = l18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l18Var2.C0(null, true);
                                    l18Var2.J0((w96) p54Var3);
                                    m8 m8Var5 = l18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof w8b) {
                                        ((w8b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof j89) {
                                        ((j89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof iu9) {
                                        iu9 iu9Var = (iu9) p54Var3;
                                        iu9Var.t0 = !iu9Var.t0;
                                        iu9Var.invalidate();
                                    } else {
                                        ((fe8) p54Var3).r(true);
                                    }
                                    m8 m8Var6 = l18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    m8 m8Var7 = l18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g18 g18Var2 = l18Var2.H0;
                                    if (p54Var3 != null) {
                                        PointF P0 = l18Var2.P0(p54Var3);
                                        if (p54Var3 instanceof w8b) {
                                            p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                            w8bVar.setDelegate(l18Var2);
                                            g18Var2.addView(w8bVar);
                                            l18Var2.c0();
                                            p54Var2 = w8bVar;
                                        } else if (p54Var3 instanceof vqb) {
                                            vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                            vqbVar.setDelegate(l18Var2);
                                            vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                            g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                            l18Var2.c0();
                                            p54Var2 = vqbVar;
                                        }
                                        l18Var2.A0(p54Var2);
                                        l18Var2.C0(null, true);
                                        l18Var2.a0(p54Var2);
                                    }
                                    m8 m8Var8 = l18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, uxe.o(-2, 44));
                } else if (!(p54Var instanceof yc1) && !z2 && !z && !(p54Var instanceof iu9) && !(p54Var instanceof ah6) && !(p54Var instanceof m2d) && !(p54Var instanceof w96) && !(p54Var instanceof j89)) {
                    TextView textView4 = new TextView(l18Var.getContext());
                    aub.X(textView4, ctb.E8, vn5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(gl.o());
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ve6.M0(2131747390, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: r08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            p54 p54Var2;
                            byte b42 = b9;
                            p54 p54Var3 = p54Var;
                            l18 l18Var2 = l18Var;
                            switch (b42) {
                                case 0:
                                    if (p54Var3 instanceof iu9) {
                                        kgb kgbVar = ((yfb) l18Var2).u2.d1;
                                        if (kgbVar != null) {
                                            kgbVar.B();
                                        }
                                    } else {
                                        l18Var2.B0(p54Var3);
                                    }
                                    m8 m8Var = l18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((vqb) p54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                    }
                                    m8 m8Var2 = l18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l18Var2.C0(p54Var3, true);
                                    l18Var2.o0();
                                    m8 m8Var3 = l18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l18Var2.C0(null, true);
                                    l18Var2.K0((ah6) p54Var3, new td7(l18Var2, p54Var3, (byte) 5));
                                    m8 m8Var4 = l18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l18Var2.C0(null, true);
                                    l18Var2.J0((w96) p54Var3);
                                    m8 m8Var5 = l18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (p54Var3 instanceof w8b) {
                                        ((w8b) p54Var3).r(true);
                                    } else if (p54Var3 instanceof j89) {
                                        ((j89) p54Var3).r(true);
                                    } else if (p54Var3 instanceof iu9) {
                                        iu9 iu9Var = (iu9) p54Var3;
                                        iu9Var.t0 = !iu9Var.t0;
                                        iu9Var.invalidate();
                                    } else {
                                        ((fe8) p54Var3).r(true);
                                    }
                                    m8 m8Var6 = l18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    p54Var3.bringToFront();
                                    m8 m8Var7 = l18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    g18 g18Var2 = l18Var2.H0;
                                    if (p54Var3 != null) {
                                        PointF P0 = l18Var2.P0(p54Var3);
                                        if (p54Var3 instanceof w8b) {
                                            p54 w8bVar = new w8b(l18Var2.getContext(), (w8b) p54Var3, P0);
                                            w8bVar.setDelegate(l18Var2);
                                            g18Var2.addView(w8bVar);
                                            l18Var2.c0();
                                            p54Var2 = w8bVar;
                                        } else if (p54Var3 instanceof vqb) {
                                            vqb vqbVar = new vqb(l18Var2.getContext(), (vqb) p54Var3, P0);
                                            vqbVar.setDelegate(l18Var2);
                                            vqbVar.setMaxWidth(l18Var2.H1 - gl.M(32.0f));
                                            g18Var2.addView(vqbVar, uxe.c(-2.0f, -2));
                                            l18Var2.c0();
                                            p54Var2 = vqbVar;
                                        }
                                        l18Var2.A0(p54Var2);
                                        l18Var2.C0(null, true);
                                        l18Var2.a0(p54Var2);
                                    }
                                    m8 m8Var8 = l18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        l18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, uxe.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = ctb.i6;
                    int v0 = ctb.v0(i2, vn5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    aub.R(childAt, ctb.a0(v0, i4, i5, i6, i3), null, aub.M(i2), vn5Var);
                    i++;
                }
                l18Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
