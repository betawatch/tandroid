// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class s68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;
    public final /* synthetic */ o74 c;

    public /* synthetic */ s68(q78 q78Var, o74 o74Var, byte b) {
        this.a = b;
        this.b = q78Var;
        this.c = o74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final o74 o74Var = this.c;
        final q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.v0(o74Var);
                break;
            default:
                m78 m78Var = q78Var.v0;
                c78 c78Var = q78Var.u1;
                jr5 jr5Var = q78Var.m1;
                LinearLayout linearLayout = new LinearLayout(q78Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = o74Var instanceof nb7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(q78Var.getContext());
                    ane.X(textView, yle.y8, jr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(nm.o());
                    textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(fj6.M0(2131747204, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: w68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o74 o74Var2;
                            byte b4 = b2;
                            o74 o74Var3 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b4) {
                                case 0:
                                    if (o74Var3 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var3);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q78Var2.x0(o74Var3, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var3);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o74Var3 instanceof qdb) {
                                        ((qdb) o74Var3).r(true);
                                    } else if (o74Var3 instanceof zd9) {
                                        ((zd9) o74Var3).r(true);
                                    } else if (o74Var3 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var3;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var3).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o74Var3.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var3 != null) {
                                        PointF K0 = q78Var2.K0(o74Var3);
                                        if (o74Var3 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            o74Var2 = qdbVar;
                                        } else if (o74Var3 instanceof pje) {
                                            pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                            pjeVar.setDelegate(q78Var2);
                                            pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            o74Var2 = pjeVar;
                                        }
                                        q78Var2.u0(o74Var2);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(o74Var2);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, euh.o(-2, 44));
                }
                final byte b4 = 3;
                if (o74Var instanceof pje) {
                    TextView textView2 = new TextView(q78Var.getContext());
                    ane.X(textView2, yle.y8, jr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(nm.o());
                    textView2.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!c78Var.c() || c78Var.d) && q78Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(fj6.M0(2131747202, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: w68
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                o74 o74Var2;
                                byte b42 = b5;
                                o74 o74Var3 = o74Var;
                                q78 q78Var2 = q78Var;
                                switch (b42) {
                                    case 0:
                                        if (o74Var3 instanceof uz9) {
                                            ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                            if (ilbVar != null) {
                                                ilbVar.B();
                                            }
                                        } else {
                                            q78Var2.v0(o74Var3);
                                        }
                                        m8 m8Var = q78Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        m8 m8Var2 = q78Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        q78Var2.x0(o74Var3, true);
                                        q78Var2.i0();
                                        m8 m8Var3 = q78Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        q78Var2.x0(null, true);
                                        q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                        m8 m8Var4 = q78Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        q78Var2.x0(null, true);
                                        q78Var2.E0((rd6) o74Var3);
                                        m8 m8Var5 = q78Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (o74Var3 instanceof qdb) {
                                            ((qdb) o74Var3).r(true);
                                        } else if (o74Var3 instanceof zd9) {
                                            ((zd9) o74Var3).r(true);
                                        } else if (o74Var3 instanceof uz9) {
                                            uz9 uz9Var = (uz9) o74Var3;
                                            uz9Var.w0 = !uz9Var.w0;
                                            uz9Var.invalidate();
                                        } else {
                                            ((wj8) o74Var3).r(true);
                                        }
                                        m8 m8Var6 = q78Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        o74Var3.bringToFront();
                                        m8 m8Var7 = q78Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        m78 m78Var2 = q78Var2.v0;
                                        if (o74Var3 != null) {
                                            PointF K0 = q78Var2.K0(o74Var3);
                                            if (o74Var3 instanceof qdb) {
                                                o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                                qdbVar.setDelegate(q78Var2);
                                                m78Var2.addView(qdbVar);
                                                q78Var2.W();
                                                o74Var2 = qdbVar;
                                            } else if (o74Var3 instanceof pje) {
                                                pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                                pjeVar.setDelegate(q78Var2);
                                                pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                                m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                                q78Var2.W();
                                                o74Var2 = pjeVar;
                                            }
                                            q78Var2.u0(o74Var2);
                                            q78Var2.x0(null, true);
                                            q78Var2.U(o74Var2);
                                        }
                                        m8 m8Var8 = q78Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(fj6.M0(2131746967, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: w68
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                o74 o74Var2;
                                byte b42 = b3;
                                o74 o74Var3 = o74Var;
                                q78 q78Var2 = q78Var;
                                switch (b42) {
                                    case 0:
                                        if (o74Var3 instanceof uz9) {
                                            ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                            if (ilbVar != null) {
                                                ilbVar.B();
                                            }
                                        } else {
                                            q78Var2.v0(o74Var3);
                                        }
                                        m8 m8Var = q78Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        m8 m8Var2 = q78Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        q78Var2.x0(o74Var3, true);
                                        q78Var2.i0();
                                        m8 m8Var3 = q78Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        q78Var2.x0(null, true);
                                        q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                        m8 m8Var4 = q78Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        q78Var2.x0(null, true);
                                        q78Var2.E0((rd6) o74Var3);
                                        m8 m8Var5 = q78Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (o74Var3 instanceof qdb) {
                                            ((qdb) o74Var3).r(true);
                                        } else if (o74Var3 instanceof zd9) {
                                            ((zd9) o74Var3).r(true);
                                        } else if (o74Var3 instanceof uz9) {
                                            uz9 uz9Var = (uz9) o74Var3;
                                            uz9Var.w0 = !uz9Var.w0;
                                            uz9Var.invalidate();
                                        } else {
                                            ((wj8) o74Var3).r(true);
                                        }
                                        m8 m8Var6 = q78Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        o74Var3.bringToFront();
                                        m8 m8Var7 = q78Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        m78 m78Var2 = q78Var2.v0;
                                        if (o74Var3 != null) {
                                            PointF K0 = q78Var2.K0(o74Var3);
                                            if (o74Var3 instanceof qdb) {
                                                o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                                qdbVar.setDelegate(q78Var2);
                                                m78Var2.addView(qdbVar);
                                                q78Var2.W();
                                                o74Var2 = qdbVar;
                                            } else if (o74Var3 instanceof pje) {
                                                pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                                pjeVar.setDelegate(q78Var2);
                                                pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                                m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                                q78Var2.W();
                                                o74Var2 = pjeVar;
                                            }
                                            q78Var2.u0(o74Var2);
                                            q78Var2.x0(null, true);
                                            q78Var2.U(o74Var2);
                                        }
                                        m8 m8Var8 = q78Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            q78Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, euh.o(-2, 44));
                } else if (o74Var instanceof kl6) {
                    TextView X = q78Var.X(1, fj6.M0(2131747202, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: w68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o74 o74Var2;
                            byte b42 = b4;
                            o74 o74Var3 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b42) {
                                case 0:
                                    if (o74Var3 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var3);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q78Var2.x0(o74Var3, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var3);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o74Var3 instanceof qdb) {
                                        ((qdb) o74Var3).r(true);
                                    } else if (o74Var3 instanceof zd9) {
                                        ((zd9) o74Var3).r(true);
                                    } else if (o74Var3 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var3;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var3).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o74Var3.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var3 != null) {
                                        PointF K0 = q78Var2.K0(o74Var3);
                                        if (o74Var3 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            o74Var2 = qdbVar;
                                        } else if (o74Var3 instanceof pje) {
                                            pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                            pjeVar.setDelegate(q78Var2);
                                            pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            o74Var2 = pjeVar;
                                        }
                                        q78Var2.u0(o74Var2);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(o74Var2);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, euh.o(-2, 44));
                } else if (o74Var instanceof rd6) {
                    TextView X2 = q78Var.X(1, fj6.M0(2131747202, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: w68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o74 o74Var2;
                            byte b42 = b6;
                            o74 o74Var3 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b42) {
                                case 0:
                                    if (o74Var3 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var3);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q78Var2.x0(o74Var3, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var3);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o74Var3 instanceof qdb) {
                                        ((qdb) o74Var3).r(true);
                                    } else if (o74Var3 instanceof zd9) {
                                        ((zd9) o74Var3).r(true);
                                    } else if (o74Var3 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var3;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var3).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o74Var3.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var3 != null) {
                                        PointF K0 = q78Var2.K0(o74Var3);
                                        if (o74Var3 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            o74Var2 = qdbVar;
                                        } else if (o74Var3 instanceof pje) {
                                            pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                            pjeVar.setDelegate(q78Var2);
                                            pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            o74Var2 = pjeVar;
                                        }
                                        q78Var2.u0(o74Var2);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(o74Var2);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, euh.o(-2, 44));
                }
                if ((o74Var instanceof qdb) || (o74Var instanceof uz9) || (o74Var instanceof wj8) || (o74Var instanceof zd9)) {
                    TextView X3 = q78Var.X(4, fj6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: w68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o74 o74Var2;
                            byte b42 = b7;
                            o74 o74Var3 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b42) {
                                case 0:
                                    if (o74Var3 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var3);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q78Var2.x0(o74Var3, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var3);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o74Var3 instanceof qdb) {
                                        ((qdb) o74Var3).r(true);
                                    } else if (o74Var3 instanceof zd9) {
                                        ((zd9) o74Var3).r(true);
                                    } else if (o74Var3 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var3;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var3).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o74Var3.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var3 != null) {
                                        PointF K0 = q78Var2.K0(o74Var3);
                                        if (o74Var3 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            o74Var2 = qdbVar;
                                        } else if (o74Var3 instanceof pje) {
                                            pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                            pjeVar.setDelegate(q78Var2);
                                            pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            o74Var2 = pjeVar;
                                        }
                                        q78Var2.u0(o74Var2);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(o74Var2);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, euh.o(-2, 44));
                }
                boolean z2 = o74Var instanceof wj8;
                if (m78Var.indexOfChild(o74Var) != m78Var.getChildCount() - 1 && !(o74Var instanceof zd9)) {
                    TextView textView3 = new TextView(q78Var.getContext());
                    ane.X(textView3, yle.y8, jr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(nm.o());
                    textView3.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fj6.M0(2131747207, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: w68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o74 o74Var2;
                            byte b42 = b8;
                            o74 o74Var3 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b42) {
                                case 0:
                                    if (o74Var3 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var3);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q78Var2.x0(o74Var3, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var3);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o74Var3 instanceof qdb) {
                                        ((qdb) o74Var3).r(true);
                                    } else if (o74Var3 instanceof zd9) {
                                        ((zd9) o74Var3).r(true);
                                    } else if (o74Var3 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var3;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var3).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o74Var3.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var3 != null) {
                                        PointF K0 = q78Var2.K0(o74Var3);
                                        if (o74Var3 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            o74Var2 = qdbVar;
                                        } else if (o74Var3 instanceof pje) {
                                            pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                            pjeVar.setDelegate(q78Var2);
                                            pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            o74Var2 = pjeVar;
                                        }
                                        q78Var2.u0(o74Var2);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(o74Var2);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, euh.o(-2, 44));
                } else if (!(o74Var instanceof be1) && !z2 && !z && !(o74Var instanceof uz9) && !(o74Var instanceof kl6) && !(o74Var instanceof kyf) && !(o74Var instanceof rd6) && !(o74Var instanceof zd9)) {
                    TextView textView4 = new TextView(q78Var.getContext());
                    ane.X(textView4, yle.y8, jr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(nm.o());
                    textView4.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fj6.M0(2131747203, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: w68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            o74 o74Var2;
                            byte b42 = b9;
                            o74 o74Var3 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b42) {
                                case 0:
                                    if (o74Var3 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var3);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((pje) o74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    q78Var2.x0(o74Var3, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var3, new fh7(q78Var2, o74Var3, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var3);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (o74Var3 instanceof qdb) {
                                        ((qdb) o74Var3).r(true);
                                    } else if (o74Var3 instanceof zd9) {
                                        ((zd9) o74Var3).r(true);
                                    } else if (o74Var3 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var3;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var3).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    o74Var3.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var3 != null) {
                                        PointF K0 = q78Var2.K0(o74Var3);
                                        if (o74Var3 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var3, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            o74Var2 = qdbVar;
                                        } else if (o74Var3 instanceof pje) {
                                            pje pjeVar = new pje(q78Var2.getContext(), (pje) o74Var3, K0);
                                            pjeVar.setDelegate(q78Var2);
                                            pjeVar.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            o74Var2 = pjeVar;
                                        }
                                        q78Var2.u0(o74Var2);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(o74Var2);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, euh.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = yle.c6;
                    int u0 = yle.u0(i2, jr5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    ane.R(childAt, yle.Y(u0, i4, i5, i6, i3), null, ane.M(i2), jr5Var);
                    i++;
                }
                q78Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
