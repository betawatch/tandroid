// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m18 b;
    public final /* synthetic */ o54 c;

    public /* synthetic */ o08(m18 m18Var, o54 o54Var, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = o54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final o54 o54Var = this.c;
        final m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.B0(o54Var);
                break;
            default:
                h18 h18Var = m18Var.H0;
                x08 x08Var = m18Var.E1;
                un5 un5Var = m18Var.w1;
                LinearLayout linearLayout = new LinearLayout(m18Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = o54Var instanceof j77;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(m18Var.getContext());
                    cub.X(textView, etb.E8, un5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(gl.o());
                    textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ue6.M0(2131747386, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: s08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o54 o54Var2;
                            byte b4 = b2;
                            o54 o54Var3 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b4) {
                                case 0:
                                    if (o54Var3 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var3);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m18Var2.C0(o54Var3, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var3);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o54Var3 instanceof x8b) {
                                        ((x8b) o54Var3).r(true);
                                    } else if (o54Var3 instanceof k89) {
                                        ((k89) o54Var3).r(true);
                                    } else if (o54Var3 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var3;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var3).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o54Var3.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var3 != null) {
                                        PointF P0 = m18Var2.P0(o54Var3);
                                        if (o54Var3 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            o54Var2 = x8bVar;
                                        } else if (o54Var3 instanceof xqb) {
                                            xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                            xqbVar.setDelegate(m18Var2);
                                            xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            o54Var2 = xqbVar;
                                        }
                                        m18Var2.A0(o54Var2);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(o54Var2);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, vxe.o(-2, 44));
                }
                final byte b4 = 3;
                if (o54Var instanceof xqb) {
                    TextView textView2 = new TextView(m18Var.getContext());
                    cub.X(textView2, etb.E8, un5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(gl.o());
                    textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!x08Var.c() || x08Var.d) && m18Var.n2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(ue6.M0(2131747384, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: s08
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                o54 o54Var2;
                                byte b42 = b5;
                                o54 o54Var3 = o54Var;
                                m18 m18Var2 = m18Var;
                                switch (b42) {
                                    case 0:
                                        if (o54Var3 instanceof ju9) {
                                            lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                            if (lgbVar != null) {
                                                lgbVar.B();
                                            }
                                        } else {
                                            m18Var2.B0(o54Var3);
                                        }
                                        m8 m8Var = m18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        m8 m8Var2 = m18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        m18Var2.C0(o54Var3, true);
                                        m18Var2.o0();
                                        m8 m8Var3 = m18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        m18Var2.C0(null, true);
                                        m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                        m8 m8Var4 = m18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        m18Var2.C0(null, true);
                                        m18Var2.J0((w96) o54Var3);
                                        m8 m8Var5 = m18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (o54Var3 instanceof x8b) {
                                            ((x8b) o54Var3).r(true);
                                        } else if (o54Var3 instanceof k89) {
                                            ((k89) o54Var3).r(true);
                                        } else if (o54Var3 instanceof ju9) {
                                            ju9 ju9Var = (ju9) o54Var3;
                                            ju9Var.t0 = !ju9Var.t0;
                                            ju9Var.invalidate();
                                        } else {
                                            ((ge8) o54Var3).r(true);
                                        }
                                        m8 m8Var6 = m18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        o54Var3.bringToFront();
                                        m8 m8Var7 = m18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        h18 h18Var2 = m18Var2.H0;
                                        if (o54Var3 != null) {
                                            PointF P0 = m18Var2.P0(o54Var3);
                                            if (o54Var3 instanceof x8b) {
                                                o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                                x8bVar.setDelegate(m18Var2);
                                                h18Var2.addView(x8bVar);
                                                m18Var2.c0();
                                                o54Var2 = x8bVar;
                                            } else if (o54Var3 instanceof xqb) {
                                                xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                                xqbVar.setDelegate(m18Var2);
                                                xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                                h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                                m18Var2.c0();
                                                o54Var2 = xqbVar;
                                            }
                                            m18Var2.A0(o54Var2);
                                            m18Var2.C0(null, true);
                                            m18Var2.a0(o54Var2);
                                        }
                                        m8 m8Var8 = m18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(ue6.M0(2131747149, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: s08
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                o54 o54Var2;
                                byte b42 = b3;
                                o54 o54Var3 = o54Var;
                                m18 m18Var2 = m18Var;
                                switch (b42) {
                                    case 0:
                                        if (o54Var3 instanceof ju9) {
                                            lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                            if (lgbVar != null) {
                                                lgbVar.B();
                                            }
                                        } else {
                                            m18Var2.B0(o54Var3);
                                        }
                                        m8 m8Var = m18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        m8 m8Var2 = m18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        m18Var2.C0(o54Var3, true);
                                        m18Var2.o0();
                                        m8 m8Var3 = m18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        m18Var2.C0(null, true);
                                        m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                        m8 m8Var4 = m18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        m18Var2.C0(null, true);
                                        m18Var2.J0((w96) o54Var3);
                                        m8 m8Var5 = m18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (o54Var3 instanceof x8b) {
                                            ((x8b) o54Var3).r(true);
                                        } else if (o54Var3 instanceof k89) {
                                            ((k89) o54Var3).r(true);
                                        } else if (o54Var3 instanceof ju9) {
                                            ju9 ju9Var = (ju9) o54Var3;
                                            ju9Var.t0 = !ju9Var.t0;
                                            ju9Var.invalidate();
                                        } else {
                                            ((ge8) o54Var3).r(true);
                                        }
                                        m8 m8Var6 = m18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        o54Var3.bringToFront();
                                        m8 m8Var7 = m18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        h18 h18Var2 = m18Var2.H0;
                                        if (o54Var3 != null) {
                                            PointF P0 = m18Var2.P0(o54Var3);
                                            if (o54Var3 instanceof x8b) {
                                                o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                                x8bVar.setDelegate(m18Var2);
                                                h18Var2.addView(x8bVar);
                                                m18Var2.c0();
                                                o54Var2 = x8bVar;
                                            } else if (o54Var3 instanceof xqb) {
                                                xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                                xqbVar.setDelegate(m18Var2);
                                                xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                                h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                                m18Var2.c0();
                                                o54Var2 = xqbVar;
                                            }
                                            m18Var2.A0(o54Var2);
                                            m18Var2.C0(null, true);
                                            m18Var2.a0(o54Var2);
                                        }
                                        m8 m8Var8 = m18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            m18Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, vxe.o(-2, 44));
                } else if (o54Var instanceof zg6) {
                    TextView d0 = m18Var.d0(1, ue6.M0(2131747384, null));
                    d0.setOnClickListener(new View.OnClickListener() { // from class: s08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o54 o54Var2;
                            byte b42 = b4;
                            o54 o54Var3 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b42) {
                                case 0:
                                    if (o54Var3 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var3);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m18Var2.C0(o54Var3, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var3);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o54Var3 instanceof x8b) {
                                        ((x8b) o54Var3).r(true);
                                    } else if (o54Var3 instanceof k89) {
                                        ((k89) o54Var3).r(true);
                                    } else if (o54Var3 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var3;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var3).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o54Var3.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var3 != null) {
                                        PointF P0 = m18Var2.P0(o54Var3);
                                        if (o54Var3 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            o54Var2 = x8bVar;
                                        } else if (o54Var3 instanceof xqb) {
                                            xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                            xqbVar.setDelegate(m18Var2);
                                            xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            o54Var2 = xqbVar;
                                        }
                                        m18Var2.A0(o54Var2);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(o54Var2);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d0, vxe.o(-2, 44));
                } else if (o54Var instanceof w96) {
                    TextView d02 = m18Var.d0(1, ue6.M0(2131747384, null));
                    final byte b6 = 4;
                    d02.setOnClickListener(new View.OnClickListener() { // from class: s08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o54 o54Var2;
                            byte b42 = b6;
                            o54 o54Var3 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b42) {
                                case 0:
                                    if (o54Var3 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var3);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m18Var2.C0(o54Var3, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var3);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o54Var3 instanceof x8b) {
                                        ((x8b) o54Var3).r(true);
                                    } else if (o54Var3 instanceof k89) {
                                        ((k89) o54Var3).r(true);
                                    } else if (o54Var3 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var3;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var3).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o54Var3.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var3 != null) {
                                        PointF P0 = m18Var2.P0(o54Var3);
                                        if (o54Var3 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            o54Var2 = x8bVar;
                                        } else if (o54Var3 instanceof xqb) {
                                            xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                            xqbVar.setDelegate(m18Var2);
                                            xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            o54Var2 = xqbVar;
                                        }
                                        m18Var2.A0(o54Var2);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(o54Var2);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d02, vxe.o(-2, 44));
                }
                if ((o54Var instanceof x8b) || (o54Var instanceof ju9) || (o54Var instanceof ge8) || (o54Var instanceof k89)) {
                    TextView d03 = m18Var.d0(4, ue6.M0(2131750642, null));
                    final byte b7 = 5;
                    d03.setOnClickListener(new View.OnClickListener() { // from class: s08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o54 o54Var2;
                            byte b42 = b7;
                            o54 o54Var3 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b42) {
                                case 0:
                                    if (o54Var3 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var3);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m18Var2.C0(o54Var3, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var3);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o54Var3 instanceof x8b) {
                                        ((x8b) o54Var3).r(true);
                                    } else if (o54Var3 instanceof k89) {
                                        ((k89) o54Var3).r(true);
                                    } else if (o54Var3 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var3;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var3).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o54Var3.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var3 != null) {
                                        PointF P0 = m18Var2.P0(o54Var3);
                                        if (o54Var3 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            o54Var2 = x8bVar;
                                        } else if (o54Var3 instanceof xqb) {
                                            xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                            xqbVar.setDelegate(m18Var2);
                                            xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            o54Var2 = xqbVar;
                                        }
                                        m18Var2.A0(o54Var2);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(o54Var2);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d03, vxe.o(-2, 44));
                }
                boolean z2 = o54Var instanceof ge8;
                if (h18Var.indexOfChild(o54Var) != h18Var.getChildCount() - 1 && !(o54Var instanceof k89)) {
                    TextView textView3 = new TextView(m18Var.getContext());
                    cub.X(textView3, etb.E8, un5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(gl.o());
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ue6.M0(2131747389, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: s08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o54 o54Var2;
                            byte b42 = b8;
                            o54 o54Var3 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b42) {
                                case 0:
                                    if (o54Var3 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var3);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m18Var2.C0(o54Var3, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var3);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o54Var3 instanceof x8b) {
                                        ((x8b) o54Var3).r(true);
                                    } else if (o54Var3 instanceof k89) {
                                        ((k89) o54Var3).r(true);
                                    } else if (o54Var3 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var3;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var3).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o54Var3.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var3 != null) {
                                        PointF P0 = m18Var2.P0(o54Var3);
                                        if (o54Var3 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            o54Var2 = x8bVar;
                                        } else if (o54Var3 instanceof xqb) {
                                            xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                            xqbVar.setDelegate(m18Var2);
                                            xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            o54Var2 = xqbVar;
                                        }
                                        m18Var2.A0(o54Var2);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(o54Var2);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, vxe.o(-2, 44));
                } else if (!(o54Var instanceof yc1) && !z2 && !z && !(o54Var instanceof ju9) && !(o54Var instanceof zg6) && !(o54Var instanceof n2d) && !(o54Var instanceof w96) && !(o54Var instanceof k89)) {
                    TextView textView4 = new TextView(m18Var.getContext());
                    cub.X(textView4, etb.E8, un5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(gl.o());
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ue6.M0(2131747385, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: s08
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o54 o54Var2;
                            byte b42 = b9;
                            o54 o54Var3 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b42) {
                                case 0:
                                    if (o54Var3 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var3);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((xqb) o54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    m18Var2.C0(o54Var3, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var3, new td7(m18Var2, o54Var3, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var3);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o54Var3 instanceof x8b) {
                                        ((x8b) o54Var3).r(true);
                                    } else if (o54Var3 instanceof k89) {
                                        ((k89) o54Var3).r(true);
                                    } else if (o54Var3 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var3;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var3).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o54Var3.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var3 != null) {
                                        PointF P0 = m18Var2.P0(o54Var3);
                                        if (o54Var3 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var3, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            o54Var2 = x8bVar;
                                        } else if (o54Var3 instanceof xqb) {
                                            xqb xqbVar = new xqb(m18Var2.getContext(), (xqb) o54Var3, P0);
                                            xqbVar.setDelegate(m18Var2);
                                            xqbVar.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            o54Var2 = xqbVar;
                                        }
                                        m18Var2.A0(o54Var2);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(o54Var2);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, vxe.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = etb.i6;
                    int v0 = etb.v0(i2, un5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    cub.R(childAt, etb.a0(v0, i4, i5, i6, i3), null, cub.M(i2), un5Var);
                    i++;
                }
                m18Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
