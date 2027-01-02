// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q08 b;
    public final /* synthetic */ y34 c;

    public /* synthetic */ sz7(q08 q08Var, y34 y34Var, byte b) {
        this.a = b;
        this.b = q08Var;
        this.c = y34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final y34 y34Var = this.c;
        final q08 q08Var = this.b;
        switch (b) {
            case 0:
                q08Var.v0(y34Var);
                break;
            default:
                m08 m08Var = q08Var.v0;
                c08 c08Var = q08Var.u1;
                fm5 fm5Var = q08Var.m1;
                LinearLayout linearLayout = new LinearLayout(q08Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = y34Var instanceof z47;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(q08Var.getContext());
                    fwe.X(textView, eve.y8, fm5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(pm.o());
                    textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(md6.M0(2131747204, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: wz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            y34 y34Var2;
                            byte b4 = b2;
                            y34 y34Var3 = y34Var;
                            q08 q08Var2 = q08Var;
                            switch (b4) {
                                case 0:
                                    if (y34Var3 instanceof np9) {
                                        v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                        if (v8bVar != null) {
                                            v8bVar.B();
                                        }
                                    } else {
                                        q08Var2.v0(y34Var3);
                                    }
                                    o8 o8Var = q08Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                    o8 o8Var2 = q08Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q08Var2.x0(y34Var3, true);
                                    q08Var2.i0();
                                    o8 o8Var3 = q08Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q08Var2.x0(null, true);
                                    q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                    o8 o8Var4 = q08Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q08Var2.x0(null, true);
                                    q08Var2.E0((a86) y34Var3);
                                    o8 o8Var5 = q08Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (y34Var3 instanceof p1b) {
                                        ((p1b) y34Var3).r(true);
                                    } else if (y34Var3 instanceof a59) {
                                        ((a59) y34Var3).r(true);
                                    } else if (y34Var3 instanceof np9) {
                                        np9 np9Var = (np9) y34Var3;
                                        np9Var.w0 = !np9Var.w0;
                                        np9Var.invalidate();
                                    } else {
                                        ((ic8) y34Var3).r(true);
                                    }
                                    o8 o8Var6 = q08Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    y34Var3.bringToFront();
                                    o8 o8Var7 = q08Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m08 m08Var2 = q08Var2.v0;
                                    if (y34Var3 != null) {
                                        PointF K0 = q08Var2.K0(y34Var3);
                                        if (y34Var3 instanceof p1b) {
                                            y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                            p1bVar.setDelegate(q08Var2);
                                            m08Var2.addView(p1bVar);
                                            q08Var2.W();
                                            y34Var2 = p1bVar;
                                        } else if (y34Var3 instanceof wse) {
                                            wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                            wseVar.setDelegate(q08Var2);
                                            wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                            m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                            q08Var2.W();
                                            y34Var2 = wseVar;
                                        }
                                        q08Var2.u0(y34Var2);
                                        q08Var2.x0(null, true);
                                        q08Var2.U(y34Var2);
                                    }
                                    o8 o8Var8 = q08Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, f2i.o(-2, 44));
                }
                final byte b4 = 3;
                if (y34Var instanceof wse) {
                    TextView textView2 = new TextView(q08Var.getContext());
                    fwe.X(textView2, eve.y8, fm5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(pm.o());
                    textView2.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!c08Var.c() || c08Var.d) && q08Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(md6.M0(2131747202, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: wz7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                y34 y34Var2;
                                byte b42 = b5;
                                y34 y34Var3 = y34Var;
                                q08 q08Var2 = q08Var;
                                switch (b42) {
                                    case 0:
                                        if (y34Var3 instanceof np9) {
                                            v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                            if (v8bVar != null) {
                                                v8bVar.B();
                                            }
                                        } else {
                                            q08Var2.v0(y34Var3);
                                        }
                                        o8 o8Var = q08Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                        }
                                        o8 o8Var2 = q08Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        q08Var2.x0(y34Var3, true);
                                        q08Var2.i0();
                                        o8 o8Var3 = q08Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        q08Var2.x0(null, true);
                                        q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                        o8 o8Var4 = q08Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        q08Var2.x0(null, true);
                                        q08Var2.E0((a86) y34Var3);
                                        o8 o8Var5 = q08Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (y34Var3 instanceof p1b) {
                                            ((p1b) y34Var3).r(true);
                                        } else if (y34Var3 instanceof a59) {
                                            ((a59) y34Var3).r(true);
                                        } else if (y34Var3 instanceof np9) {
                                            np9 np9Var = (np9) y34Var3;
                                            np9Var.w0 = !np9Var.w0;
                                            np9Var.invalidate();
                                        } else {
                                            ((ic8) y34Var3).r(true);
                                        }
                                        o8 o8Var6 = q08Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        y34Var3.bringToFront();
                                        o8 o8Var7 = q08Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        m08 m08Var2 = q08Var2.v0;
                                        if (y34Var3 != null) {
                                            PointF K0 = q08Var2.K0(y34Var3);
                                            if (y34Var3 instanceof p1b) {
                                                y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                                p1bVar.setDelegate(q08Var2);
                                                m08Var2.addView(p1bVar);
                                                q08Var2.W();
                                                y34Var2 = p1bVar;
                                            } else if (y34Var3 instanceof wse) {
                                                wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                                wseVar.setDelegate(q08Var2);
                                                wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                                m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                                q08Var2.W();
                                                y34Var2 = wseVar;
                                            }
                                            q08Var2.u0(y34Var2);
                                            q08Var2.x0(null, true);
                                            q08Var2.U(y34Var2);
                                        }
                                        o8 o8Var8 = q08Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(md6.M0(2131746967, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: wz7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                y34 y34Var2;
                                byte b42 = b3;
                                y34 y34Var3 = y34Var;
                                q08 q08Var2 = q08Var;
                                switch (b42) {
                                    case 0:
                                        if (y34Var3 instanceof np9) {
                                            v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                            if (v8bVar != null) {
                                                v8bVar.B();
                                            }
                                        } else {
                                            q08Var2.v0(y34Var3);
                                        }
                                        o8 o8Var = q08Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                        }
                                        o8 o8Var2 = q08Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        q08Var2.x0(y34Var3, true);
                                        q08Var2.i0();
                                        o8 o8Var3 = q08Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        q08Var2.x0(null, true);
                                        q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                        o8 o8Var4 = q08Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        q08Var2.x0(null, true);
                                        q08Var2.E0((a86) y34Var3);
                                        o8 o8Var5 = q08Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (y34Var3 instanceof p1b) {
                                            ((p1b) y34Var3).r(true);
                                        } else if (y34Var3 instanceof a59) {
                                            ((a59) y34Var3).r(true);
                                        } else if (y34Var3 instanceof np9) {
                                            np9 np9Var = (np9) y34Var3;
                                            np9Var.w0 = !np9Var.w0;
                                            np9Var.invalidate();
                                        } else {
                                            ((ic8) y34Var3).r(true);
                                        }
                                        o8 o8Var6 = q08Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        y34Var3.bringToFront();
                                        o8 o8Var7 = q08Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        m08 m08Var2 = q08Var2.v0;
                                        if (y34Var3 != null) {
                                            PointF K0 = q08Var2.K0(y34Var3);
                                            if (y34Var3 instanceof p1b) {
                                                y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                                p1bVar.setDelegate(q08Var2);
                                                m08Var2.addView(p1bVar);
                                                q08Var2.W();
                                                y34Var2 = p1bVar;
                                            } else if (y34Var3 instanceof wse) {
                                                wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                                wseVar.setDelegate(q08Var2);
                                                wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                                m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                                q08Var2.W();
                                                y34Var2 = wseVar;
                                            }
                                            q08Var2.u0(y34Var2);
                                            q08Var2.x0(null, true);
                                            q08Var2.U(y34Var2);
                                        }
                                        o8 o8Var8 = q08Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            q08Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, f2i.o(-2, 44));
                } else if (y34Var instanceof of6) {
                    TextView X = q08Var.X(1, md6.M0(2131747202, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: wz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            y34 y34Var2;
                            byte b42 = b4;
                            y34 y34Var3 = y34Var;
                            q08 q08Var2 = q08Var;
                            switch (b42) {
                                case 0:
                                    if (y34Var3 instanceof np9) {
                                        v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                        if (v8bVar != null) {
                                            v8bVar.B();
                                        }
                                    } else {
                                        q08Var2.v0(y34Var3);
                                    }
                                    o8 o8Var = q08Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                    o8 o8Var2 = q08Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q08Var2.x0(y34Var3, true);
                                    q08Var2.i0();
                                    o8 o8Var3 = q08Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q08Var2.x0(null, true);
                                    q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                    o8 o8Var4 = q08Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q08Var2.x0(null, true);
                                    q08Var2.E0((a86) y34Var3);
                                    o8 o8Var5 = q08Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (y34Var3 instanceof p1b) {
                                        ((p1b) y34Var3).r(true);
                                    } else if (y34Var3 instanceof a59) {
                                        ((a59) y34Var3).r(true);
                                    } else if (y34Var3 instanceof np9) {
                                        np9 np9Var = (np9) y34Var3;
                                        np9Var.w0 = !np9Var.w0;
                                        np9Var.invalidate();
                                    } else {
                                        ((ic8) y34Var3).r(true);
                                    }
                                    o8 o8Var6 = q08Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    y34Var3.bringToFront();
                                    o8 o8Var7 = q08Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m08 m08Var2 = q08Var2.v0;
                                    if (y34Var3 != null) {
                                        PointF K0 = q08Var2.K0(y34Var3);
                                        if (y34Var3 instanceof p1b) {
                                            y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                            p1bVar.setDelegate(q08Var2);
                                            m08Var2.addView(p1bVar);
                                            q08Var2.W();
                                            y34Var2 = p1bVar;
                                        } else if (y34Var3 instanceof wse) {
                                            wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                            wseVar.setDelegate(q08Var2);
                                            wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                            m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                            q08Var2.W();
                                            y34Var2 = wseVar;
                                        }
                                        q08Var2.u0(y34Var2);
                                        q08Var2.x0(null, true);
                                        q08Var2.U(y34Var2);
                                    }
                                    o8 o8Var8 = q08Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, f2i.o(-2, 44));
                } else if (y34Var instanceof a86) {
                    TextView X2 = q08Var.X(1, md6.M0(2131747202, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: wz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            y34 y34Var2;
                            byte b42 = b6;
                            y34 y34Var3 = y34Var;
                            q08 q08Var2 = q08Var;
                            switch (b42) {
                                case 0:
                                    if (y34Var3 instanceof np9) {
                                        v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                        if (v8bVar != null) {
                                            v8bVar.B();
                                        }
                                    } else {
                                        q08Var2.v0(y34Var3);
                                    }
                                    o8 o8Var = q08Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                    o8 o8Var2 = q08Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q08Var2.x0(y34Var3, true);
                                    q08Var2.i0();
                                    o8 o8Var3 = q08Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q08Var2.x0(null, true);
                                    q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                    o8 o8Var4 = q08Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q08Var2.x0(null, true);
                                    q08Var2.E0((a86) y34Var3);
                                    o8 o8Var5 = q08Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (y34Var3 instanceof p1b) {
                                        ((p1b) y34Var3).r(true);
                                    } else if (y34Var3 instanceof a59) {
                                        ((a59) y34Var3).r(true);
                                    } else if (y34Var3 instanceof np9) {
                                        np9 np9Var = (np9) y34Var3;
                                        np9Var.w0 = !np9Var.w0;
                                        np9Var.invalidate();
                                    } else {
                                        ((ic8) y34Var3).r(true);
                                    }
                                    o8 o8Var6 = q08Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    y34Var3.bringToFront();
                                    o8 o8Var7 = q08Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m08 m08Var2 = q08Var2.v0;
                                    if (y34Var3 != null) {
                                        PointF K0 = q08Var2.K0(y34Var3);
                                        if (y34Var3 instanceof p1b) {
                                            y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                            p1bVar.setDelegate(q08Var2);
                                            m08Var2.addView(p1bVar);
                                            q08Var2.W();
                                            y34Var2 = p1bVar;
                                        } else if (y34Var3 instanceof wse) {
                                            wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                            wseVar.setDelegate(q08Var2);
                                            wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                            m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                            q08Var2.W();
                                            y34Var2 = wseVar;
                                        }
                                        q08Var2.u0(y34Var2);
                                        q08Var2.x0(null, true);
                                        q08Var2.U(y34Var2);
                                    }
                                    o8 o8Var8 = q08Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, f2i.o(-2, 44));
                }
                if ((y34Var instanceof p1b) || (y34Var instanceof np9) || (y34Var instanceof ic8) || (y34Var instanceof a59)) {
                    TextView X3 = q08Var.X(4, md6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: wz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            y34 y34Var2;
                            byte b42 = b7;
                            y34 y34Var3 = y34Var;
                            q08 q08Var2 = q08Var;
                            switch (b42) {
                                case 0:
                                    if (y34Var3 instanceof np9) {
                                        v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                        if (v8bVar != null) {
                                            v8bVar.B();
                                        }
                                    } else {
                                        q08Var2.v0(y34Var3);
                                    }
                                    o8 o8Var = q08Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                    o8 o8Var2 = q08Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q08Var2.x0(y34Var3, true);
                                    q08Var2.i0();
                                    o8 o8Var3 = q08Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q08Var2.x0(null, true);
                                    q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                    o8 o8Var4 = q08Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q08Var2.x0(null, true);
                                    q08Var2.E0((a86) y34Var3);
                                    o8 o8Var5 = q08Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (y34Var3 instanceof p1b) {
                                        ((p1b) y34Var3).r(true);
                                    } else if (y34Var3 instanceof a59) {
                                        ((a59) y34Var3).r(true);
                                    } else if (y34Var3 instanceof np9) {
                                        np9 np9Var = (np9) y34Var3;
                                        np9Var.w0 = !np9Var.w0;
                                        np9Var.invalidate();
                                    } else {
                                        ((ic8) y34Var3).r(true);
                                    }
                                    o8 o8Var6 = q08Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    y34Var3.bringToFront();
                                    o8 o8Var7 = q08Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m08 m08Var2 = q08Var2.v0;
                                    if (y34Var3 != null) {
                                        PointF K0 = q08Var2.K0(y34Var3);
                                        if (y34Var3 instanceof p1b) {
                                            y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                            p1bVar.setDelegate(q08Var2);
                                            m08Var2.addView(p1bVar);
                                            q08Var2.W();
                                            y34Var2 = p1bVar;
                                        } else if (y34Var3 instanceof wse) {
                                            wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                            wseVar.setDelegate(q08Var2);
                                            wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                            m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                            q08Var2.W();
                                            y34Var2 = wseVar;
                                        }
                                        q08Var2.u0(y34Var2);
                                        q08Var2.x0(null, true);
                                        q08Var2.U(y34Var2);
                                    }
                                    o8 o8Var8 = q08Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, f2i.o(-2, 44));
                }
                boolean z2 = y34Var instanceof ic8;
                if (m08Var.indexOfChild(y34Var) != m08Var.getChildCount() - 1 && !(y34Var instanceof a59)) {
                    TextView textView3 = new TextView(q08Var.getContext());
                    fwe.X(textView3, eve.y8, fm5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(pm.o());
                    textView3.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(md6.M0(2131747207, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: wz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            y34 y34Var2;
                            byte b42 = b8;
                            y34 y34Var3 = y34Var;
                            q08 q08Var2 = q08Var;
                            switch (b42) {
                                case 0:
                                    if (y34Var3 instanceof np9) {
                                        v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                        if (v8bVar != null) {
                                            v8bVar.B();
                                        }
                                    } else {
                                        q08Var2.v0(y34Var3);
                                    }
                                    o8 o8Var = q08Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                    o8 o8Var2 = q08Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q08Var2.x0(y34Var3, true);
                                    q08Var2.i0();
                                    o8 o8Var3 = q08Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q08Var2.x0(null, true);
                                    q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                    o8 o8Var4 = q08Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q08Var2.x0(null, true);
                                    q08Var2.E0((a86) y34Var3);
                                    o8 o8Var5 = q08Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (y34Var3 instanceof p1b) {
                                        ((p1b) y34Var3).r(true);
                                    } else if (y34Var3 instanceof a59) {
                                        ((a59) y34Var3).r(true);
                                    } else if (y34Var3 instanceof np9) {
                                        np9 np9Var = (np9) y34Var3;
                                        np9Var.w0 = !np9Var.w0;
                                        np9Var.invalidate();
                                    } else {
                                        ((ic8) y34Var3).r(true);
                                    }
                                    o8 o8Var6 = q08Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    y34Var3.bringToFront();
                                    o8 o8Var7 = q08Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m08 m08Var2 = q08Var2.v0;
                                    if (y34Var3 != null) {
                                        PointF K0 = q08Var2.K0(y34Var3);
                                        if (y34Var3 instanceof p1b) {
                                            y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                            p1bVar.setDelegate(q08Var2);
                                            m08Var2.addView(p1bVar);
                                            q08Var2.W();
                                            y34Var2 = p1bVar;
                                        } else if (y34Var3 instanceof wse) {
                                            wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                            wseVar.setDelegate(q08Var2);
                                            wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                            m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                            q08Var2.W();
                                            y34Var2 = wseVar;
                                        }
                                        q08Var2.u0(y34Var2);
                                        q08Var2.x0(null, true);
                                        q08Var2.U(y34Var2);
                                    }
                                    o8 o8Var8 = q08Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, f2i.o(-2, 44));
                } else if (!(y34Var instanceof gd1) && !z2 && !z && !(y34Var instanceof np9) && !(y34Var instanceof of6) && !(y34Var instanceof y5g) && !(y34Var instanceof a86) && !(y34Var instanceof a59)) {
                    TextView textView4 = new TextView(q08Var.getContext());
                    fwe.X(textView4, eve.y8, fm5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(pm.o());
                    textView4.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(md6.M0(2131747203, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: wz7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            y34 y34Var2;
                            byte b42 = b9;
                            y34 y34Var3 = y34Var;
                            q08 q08Var2 = q08Var;
                            switch (b42) {
                                case 0:
                                    if (y34Var3 instanceof np9) {
                                        v8b v8bVar = ((j8b) q08Var2).k2.g1;
                                        if (v8bVar != null) {
                                            v8bVar.B();
                                        }
                                    } else {
                                        q08Var2.v0(y34Var3);
                                    }
                                    o8 o8Var = q08Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((wse) y34Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                    }
                                    o8 o8Var2 = q08Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q08Var2.x0(y34Var3, true);
                                    q08Var2.i0();
                                    o8 o8Var3 = q08Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q08Var2.x0(null, true);
                                    q08Var2.F0((of6) y34Var3, new pa7(q08Var2, y34Var3, (byte) 7));
                                    o8 o8Var4 = q08Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q08Var2.x0(null, true);
                                    q08Var2.E0((a86) y34Var3);
                                    o8 o8Var5 = q08Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (y34Var3 instanceof p1b) {
                                        ((p1b) y34Var3).r(true);
                                    } else if (y34Var3 instanceof a59) {
                                        ((a59) y34Var3).r(true);
                                    } else if (y34Var3 instanceof np9) {
                                        np9 np9Var = (np9) y34Var3;
                                        np9Var.w0 = !np9Var.w0;
                                        np9Var.invalidate();
                                    } else {
                                        ((ic8) y34Var3).r(true);
                                    }
                                    o8 o8Var6 = q08Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    y34Var3.bringToFront();
                                    o8 o8Var7 = q08Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m08 m08Var2 = q08Var2.v0;
                                    if (y34Var3 != null) {
                                        PointF K0 = q08Var2.K0(y34Var3);
                                        if (y34Var3 instanceof p1b) {
                                            y34 p1bVar = new p1b(q08Var2.getContext(), (p1b) y34Var3, K0);
                                            p1bVar.setDelegate(q08Var2);
                                            m08Var2.addView(p1bVar);
                                            q08Var2.W();
                                            y34Var2 = p1bVar;
                                        } else if (y34Var3 instanceof wse) {
                                            wse wseVar = new wse(q08Var2.getContext(), (wse) y34Var3, K0);
                                            wseVar.setDelegate(q08Var2);
                                            wseVar.setMaxWidth(q08Var2.x1 - pm.M(32.0f));
                                            m08Var2.addView(wseVar, f2i.c(-2.0f, -2));
                                            q08Var2.W();
                                            y34Var2 = wseVar;
                                        }
                                        q08Var2.u0(y34Var2);
                                        q08Var2.x0(null, true);
                                        q08Var2.U(y34Var2);
                                    }
                                    o8 o8Var8 = q08Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q08Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, f2i.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = eve.c6;
                    int u0 = eve.u0(i2, fm5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    fwe.R(childAt, eve.Y(u0, i4, i5, i6, i3), null, fwe.M(i2), fm5Var);
                    i++;
                }
                q08Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
