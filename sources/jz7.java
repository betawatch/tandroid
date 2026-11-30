// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h08 b;
    public final /* synthetic */ t44 c;

    public /* synthetic */ jz7(h08 h08Var, t44 t44Var, byte b) {
        this.a = b;
        this.b = h08Var;
        this.c = t44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final t44 t44Var = this.c;
        final h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.B0(t44Var);
                break;
            default:
                c08 c08Var = h08Var.H0;
                sz7 sz7Var = h08Var.E1;
                xm5 xm5Var = h08Var.w1;
                LinearLayout linearLayout = new LinearLayout(h08Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = t44Var instanceof k67;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(h08Var.getContext());
                    vsb.X(textView, xrb.E8, xm5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(hl.o());
                    textView.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(xd6.M0(2131747391, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: nz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            t44 t44Var2;
                            byte b4 = b2;
                            t44 t44Var3 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b4) {
                                case 0:
                                    if (t44Var3 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var3);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    h08Var2.C0(t44Var3, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var3);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (t44Var3 instanceof r7b) {
                                        ((r7b) t44Var3).r(true);
                                    } else if (t44Var3 instanceof g79) {
                                        ((g79) t44Var3).r(true);
                                    } else if (t44Var3 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var3;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var3).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    t44Var3.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var3 != null) {
                                        PointF P0 = h08Var2.P0(t44Var3);
                                        if (t44Var3 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            t44Var2 = r7bVar;
                                        } else if (t44Var3 instanceof ppb) {
                                            ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                            ppbVar.setDelegate(h08Var2);
                                            ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            t44Var2 = ppbVar;
                                        }
                                        h08Var2.A0(t44Var2);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(t44Var2);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, rwe.o(-2, 44));
                }
                final byte b4 = 3;
                if (t44Var instanceof ppb) {
                    TextView textView2 = new TextView(h08Var.getContext());
                    vsb.X(textView2, xrb.E8, xm5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(hl.o());
                    textView2.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!sz7Var.c() || sz7Var.d) && h08Var.n2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(xd6.M0(2131747389, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: nz7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                t44 t44Var2;
                                byte b42 = b5;
                                t44 t44Var3 = t44Var;
                                h08 h08Var2 = h08Var;
                                switch (b42) {
                                    case 0:
                                        if (t44Var3 instanceof gt9) {
                                            gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                            if (gfbVar != null) {
                                                gfbVar.B();
                                            }
                                        } else {
                                            h08Var2.B0(t44Var3);
                                        }
                                        m8 m8Var = h08Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        m8 m8Var2 = h08Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        h08Var2.C0(t44Var3, true);
                                        h08Var2.o0();
                                        m8 m8Var3 = h08Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        h08Var2.C0(null, true);
                                        h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                        m8 m8Var4 = h08Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        h08Var2.C0(null, true);
                                        h08Var2.J0((y86) t44Var3);
                                        m8 m8Var5 = h08Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (t44Var3 instanceof r7b) {
                                            ((r7b) t44Var3).r(true);
                                        } else if (t44Var3 instanceof g79) {
                                            ((g79) t44Var3).r(true);
                                        } else if (t44Var3 instanceof gt9) {
                                            gt9 gt9Var = (gt9) t44Var3;
                                            gt9Var.t0 = !gt9Var.t0;
                                            gt9Var.invalidate();
                                        } else {
                                            ((cd8) t44Var3).r(true);
                                        }
                                        m8 m8Var6 = h08Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        t44Var3.bringToFront();
                                        m8 m8Var7 = h08Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        c08 c08Var2 = h08Var2.H0;
                                        if (t44Var3 != null) {
                                            PointF P0 = h08Var2.P0(t44Var3);
                                            if (t44Var3 instanceof r7b) {
                                                t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                                r7bVar.setDelegate(h08Var2);
                                                c08Var2.addView(r7bVar);
                                                h08Var2.c0();
                                                t44Var2 = r7bVar;
                                            } else if (t44Var3 instanceof ppb) {
                                                ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                                ppbVar.setDelegate(h08Var2);
                                                ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                                c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                                h08Var2.c0();
                                                t44Var2 = ppbVar;
                                            }
                                            h08Var2.A0(t44Var2);
                                            h08Var2.C0(null, true);
                                            h08Var2.a0(t44Var2);
                                        }
                                        m8 m8Var8 = h08Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(xd6.M0(2131747154, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: nz7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                t44 t44Var2;
                                byte b42 = b3;
                                t44 t44Var3 = t44Var;
                                h08 h08Var2 = h08Var;
                                switch (b42) {
                                    case 0:
                                        if (t44Var3 instanceof gt9) {
                                            gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                            if (gfbVar != null) {
                                                gfbVar.B();
                                            }
                                        } else {
                                            h08Var2.B0(t44Var3);
                                        }
                                        m8 m8Var = h08Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        m8 m8Var2 = h08Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        h08Var2.C0(t44Var3, true);
                                        h08Var2.o0();
                                        m8 m8Var3 = h08Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        h08Var2.C0(null, true);
                                        h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                        m8 m8Var4 = h08Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        h08Var2.C0(null, true);
                                        h08Var2.J0((y86) t44Var3);
                                        m8 m8Var5 = h08Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (t44Var3 instanceof r7b) {
                                            ((r7b) t44Var3).r(true);
                                        } else if (t44Var3 instanceof g79) {
                                            ((g79) t44Var3).r(true);
                                        } else if (t44Var3 instanceof gt9) {
                                            gt9 gt9Var = (gt9) t44Var3;
                                            gt9Var.t0 = !gt9Var.t0;
                                            gt9Var.invalidate();
                                        } else {
                                            ((cd8) t44Var3).r(true);
                                        }
                                        m8 m8Var6 = h08Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        t44Var3.bringToFront();
                                        m8 m8Var7 = h08Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        c08 c08Var2 = h08Var2.H0;
                                        if (t44Var3 != null) {
                                            PointF P0 = h08Var2.P0(t44Var3);
                                            if (t44Var3 instanceof r7b) {
                                                t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                                r7bVar.setDelegate(h08Var2);
                                                c08Var2.addView(r7bVar);
                                                h08Var2.c0();
                                                t44Var2 = r7bVar;
                                            } else if (t44Var3 instanceof ppb) {
                                                ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                                ppbVar.setDelegate(h08Var2);
                                                ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                                c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                                h08Var2.c0();
                                                t44Var2 = ppbVar;
                                            }
                                            h08Var2.A0(t44Var2);
                                            h08Var2.C0(null, true);
                                            h08Var2.a0(t44Var2);
                                        }
                                        m8 m8Var8 = h08Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            h08Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, rwe.o(-2, 44));
                } else if (t44Var instanceof cg6) {
                    TextView d0 = h08Var.d0(1, xd6.M0(2131747389, null));
                    d0.setOnClickListener(new View.OnClickListener() { // from class: nz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            t44 t44Var2;
                            byte b42 = b4;
                            t44 t44Var3 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b42) {
                                case 0:
                                    if (t44Var3 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var3);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    h08Var2.C0(t44Var3, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var3);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (t44Var3 instanceof r7b) {
                                        ((r7b) t44Var3).r(true);
                                    } else if (t44Var3 instanceof g79) {
                                        ((g79) t44Var3).r(true);
                                    } else if (t44Var3 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var3;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var3).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    t44Var3.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var3 != null) {
                                        PointF P0 = h08Var2.P0(t44Var3);
                                        if (t44Var3 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            t44Var2 = r7bVar;
                                        } else if (t44Var3 instanceof ppb) {
                                            ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                            ppbVar.setDelegate(h08Var2);
                                            ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            t44Var2 = ppbVar;
                                        }
                                        h08Var2.A0(t44Var2);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(t44Var2);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d0, rwe.o(-2, 44));
                } else if (t44Var instanceof y86) {
                    TextView d02 = h08Var.d0(1, xd6.M0(2131747389, null));
                    final byte b6 = 4;
                    d02.setOnClickListener(new View.OnClickListener() { // from class: nz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            t44 t44Var2;
                            byte b42 = b6;
                            t44 t44Var3 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b42) {
                                case 0:
                                    if (t44Var3 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var3);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    h08Var2.C0(t44Var3, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var3);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (t44Var3 instanceof r7b) {
                                        ((r7b) t44Var3).r(true);
                                    } else if (t44Var3 instanceof g79) {
                                        ((g79) t44Var3).r(true);
                                    } else if (t44Var3 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var3;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var3).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    t44Var3.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var3 != null) {
                                        PointF P0 = h08Var2.P0(t44Var3);
                                        if (t44Var3 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            t44Var2 = r7bVar;
                                        } else if (t44Var3 instanceof ppb) {
                                            ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                            ppbVar.setDelegate(h08Var2);
                                            ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            t44Var2 = ppbVar;
                                        }
                                        h08Var2.A0(t44Var2);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(t44Var2);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d02, rwe.o(-2, 44));
                }
                if ((t44Var instanceof r7b) || (t44Var instanceof gt9) || (t44Var instanceof cd8) || (t44Var instanceof g79)) {
                    TextView d03 = h08Var.d0(4, xd6.M0(2131750642, null));
                    final byte b7 = 5;
                    d03.setOnClickListener(new View.OnClickListener() { // from class: nz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            t44 t44Var2;
                            byte b42 = b7;
                            t44 t44Var3 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b42) {
                                case 0:
                                    if (t44Var3 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var3);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    h08Var2.C0(t44Var3, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var3);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (t44Var3 instanceof r7b) {
                                        ((r7b) t44Var3).r(true);
                                    } else if (t44Var3 instanceof g79) {
                                        ((g79) t44Var3).r(true);
                                    } else if (t44Var3 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var3;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var3).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    t44Var3.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var3 != null) {
                                        PointF P0 = h08Var2.P0(t44Var3);
                                        if (t44Var3 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            t44Var2 = r7bVar;
                                        } else if (t44Var3 instanceof ppb) {
                                            ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                            ppbVar.setDelegate(h08Var2);
                                            ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            t44Var2 = ppbVar;
                                        }
                                        h08Var2.A0(t44Var2);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(t44Var2);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d03, rwe.o(-2, 44));
                }
                boolean z2 = t44Var instanceof cd8;
                if (c08Var.indexOfChild(t44Var) != c08Var.getChildCount() - 1 && !(t44Var instanceof g79)) {
                    TextView textView3 = new TextView(h08Var.getContext());
                    vsb.X(textView3, xrb.E8, xm5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(hl.o());
                    textView3.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(xd6.M0(2131747394, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: nz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            t44 t44Var2;
                            byte b42 = b8;
                            t44 t44Var3 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b42) {
                                case 0:
                                    if (t44Var3 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var3);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    h08Var2.C0(t44Var3, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var3);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (t44Var3 instanceof r7b) {
                                        ((r7b) t44Var3).r(true);
                                    } else if (t44Var3 instanceof g79) {
                                        ((g79) t44Var3).r(true);
                                    } else if (t44Var3 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var3;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var3).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    t44Var3.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var3 != null) {
                                        PointF P0 = h08Var2.P0(t44Var3);
                                        if (t44Var3 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            t44Var2 = r7bVar;
                                        } else if (t44Var3 instanceof ppb) {
                                            ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                            ppbVar.setDelegate(h08Var2);
                                            ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            t44Var2 = ppbVar;
                                        }
                                        h08Var2.A0(t44Var2);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(t44Var2);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, rwe.o(-2, 44));
                } else if (!(t44Var instanceof nc1) && !z2 && !z && !(t44Var instanceof gt9) && !(t44Var instanceof cg6) && !(t44Var instanceof j1d) && !(t44Var instanceof y86) && !(t44Var instanceof g79)) {
                    TextView textView4 = new TextView(h08Var.getContext());
                    vsb.X(textView4, xrb.E8, xm5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(hl.o());
                    textView4.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(xd6.M0(2131747390, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: nz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            t44 t44Var2;
                            byte b42 = b9;
                            t44 t44Var3 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b42) {
                                case 0:
                                    if (t44Var3 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var3);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((ppb) t44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    h08Var2.C0(t44Var3, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var3, new sc7(h08Var2, t44Var3, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var3);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (t44Var3 instanceof r7b) {
                                        ((r7b) t44Var3).r(true);
                                    } else if (t44Var3 instanceof g79) {
                                        ((g79) t44Var3).r(true);
                                    } else if (t44Var3 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var3;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var3).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    t44Var3.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var3 != null) {
                                        PointF P0 = h08Var2.P0(t44Var3);
                                        if (t44Var3 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var3, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            t44Var2 = r7bVar;
                                        } else if (t44Var3 instanceof ppb) {
                                            ppb ppbVar = new ppb(h08Var2.getContext(), (ppb) t44Var3, P0);
                                            ppbVar.setDelegate(h08Var2);
                                            ppbVar.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            t44Var2 = ppbVar;
                                        }
                                        h08Var2.A0(t44Var2);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(t44Var2);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, rwe.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = xrb.i6;
                    int v0 = xrb.v0(i2, xm5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    vsb.R(childAt, xrb.a0(v0, i4, i5, i6, i3), null, vsb.M(i2), xm5Var);
                    i++;
                }
                h08Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
