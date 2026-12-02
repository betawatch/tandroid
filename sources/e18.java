// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;
    public final /* synthetic */ j64 c;

    public /* synthetic */ e18(c28 c28Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = j64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final j64 j64Var = this.c;
        final c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.D0(j64Var);
                break;
            default:
                x18 x18Var = c28Var.L0;
                n18 n18Var = c28Var.I1;
                po5 po5Var = c28Var.A1;
                LinearLayout linearLayout = new LinearLayout(c28Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = j64Var instanceof d87;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(c28Var.getContext());
                    vub.X(textView, xtb.E8, po5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(ol.o());
                    textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(pf6.M0(2131747386, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: i18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b4 = b2;
                            j64 j64Var3 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b4) {
                                case 0:
                                    if (j64Var3 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    c28Var2.E0(j64Var3, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var3);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof q9b) {
                                        ((q9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof c99) {
                                        ((c99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var3;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = c28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            j64Var2 = q9bVar;
                                        } else if (j64Var3 instanceof qrb) {
                                            qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                            qrbVar.setDelegate(c28Var2);
                                            qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            j64Var2 = qrbVar;
                                        }
                                        c28Var2.C0(j64Var2);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, tye.o(-2, 44));
                }
                final byte b4 = 3;
                if (j64Var instanceof qrb) {
                    TextView textView2 = new TextView(c28Var.getContext());
                    vub.X(textView2, xtb.E8, po5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(ol.o());
                    textView2.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!n18Var.c() || n18Var.d) && c28Var.r2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(pf6.M0(2131747384, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: i18
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                j64 j64Var2;
                                byte b42 = b5;
                                j64 j64Var3 = j64Var;
                                c28 c28Var2 = c28Var;
                                switch (b42) {
                                    case 0:
                                        if (j64Var3 instanceof zu9) {
                                            ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                            if (ehbVar != null) {
                                                ehbVar.B();
                                            }
                                        } else {
                                            c28Var2.D0(j64Var3);
                                        }
                                        m8 m8Var = c28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        m8 m8Var2 = c28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        c28Var2.E0(j64Var3, true);
                                        c28Var2.q0();
                                        m8 m8Var3 = c28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        c28Var2.E0(null, true);
                                        c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                        m8 m8Var4 = c28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        c28Var2.E0(null, true);
                                        c28Var2.L0((qa6) j64Var3);
                                        m8 m8Var5 = c28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (j64Var3 instanceof q9b) {
                                            ((q9b) j64Var3).r(true);
                                        } else if (j64Var3 instanceof c99) {
                                            ((c99) j64Var3).r(true);
                                        } else if (j64Var3 instanceof zu9) {
                                            zu9 zu9Var = (zu9) j64Var3;
                                            zu9Var.t0 = !zu9Var.t0;
                                            zu9Var.invalidate();
                                        } else {
                                            ((we8) j64Var3).r(true);
                                        }
                                        m8 m8Var6 = c28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        j64Var3.bringToFront();
                                        m8 m8Var7 = c28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        x18 x18Var2 = c28Var2.L0;
                                        if (j64Var3 != null) {
                                            PointF R0 = c28Var2.R0(j64Var3);
                                            if (j64Var3 instanceof q9b) {
                                                j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                                q9bVar.setDelegate(c28Var2);
                                                x18Var2.addView(q9bVar);
                                                c28Var2.e0();
                                                j64Var2 = q9bVar;
                                            } else if (j64Var3 instanceof qrb) {
                                                qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                                qrbVar.setDelegate(c28Var2);
                                                qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                                x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                                c28Var2.e0();
                                                j64Var2 = qrbVar;
                                            }
                                            c28Var2.C0(j64Var2);
                                            c28Var2.E0(null, true);
                                            c28Var2.c0(j64Var2);
                                        }
                                        m8 m8Var8 = c28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(pf6.M0(2131747149, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: i18
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                j64 j64Var2;
                                byte b42 = b3;
                                j64 j64Var3 = j64Var;
                                c28 c28Var2 = c28Var;
                                switch (b42) {
                                    case 0:
                                        if (j64Var3 instanceof zu9) {
                                            ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                            if (ehbVar != null) {
                                                ehbVar.B();
                                            }
                                        } else {
                                            c28Var2.D0(j64Var3);
                                        }
                                        m8 m8Var = c28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        m8 m8Var2 = c28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        c28Var2.E0(j64Var3, true);
                                        c28Var2.q0();
                                        m8 m8Var3 = c28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        c28Var2.E0(null, true);
                                        c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                        m8 m8Var4 = c28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        c28Var2.E0(null, true);
                                        c28Var2.L0((qa6) j64Var3);
                                        m8 m8Var5 = c28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (j64Var3 instanceof q9b) {
                                            ((q9b) j64Var3).r(true);
                                        } else if (j64Var3 instanceof c99) {
                                            ((c99) j64Var3).r(true);
                                        } else if (j64Var3 instanceof zu9) {
                                            zu9 zu9Var = (zu9) j64Var3;
                                            zu9Var.t0 = !zu9Var.t0;
                                            zu9Var.invalidate();
                                        } else {
                                            ((we8) j64Var3).r(true);
                                        }
                                        m8 m8Var6 = c28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        j64Var3.bringToFront();
                                        m8 m8Var7 = c28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        x18 x18Var2 = c28Var2.L0;
                                        if (j64Var3 != null) {
                                            PointF R0 = c28Var2.R0(j64Var3);
                                            if (j64Var3 instanceof q9b) {
                                                j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                                q9bVar.setDelegate(c28Var2);
                                                x18Var2.addView(q9bVar);
                                                c28Var2.e0();
                                                j64Var2 = q9bVar;
                                            } else if (j64Var3 instanceof qrb) {
                                                qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                                qrbVar.setDelegate(c28Var2);
                                                qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                                x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                                c28Var2.e0();
                                                j64Var2 = qrbVar;
                                            }
                                            c28Var2.C0(j64Var2);
                                            c28Var2.E0(null, true);
                                            c28Var2.c0(j64Var2);
                                        }
                                        m8 m8Var8 = c28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            c28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, tye.o(-2, 44));
                } else if (j64Var instanceof uh6) {
                    TextView f0 = c28Var.f0(1, pf6.M0(2131747384, null));
                    f0.setOnClickListener(new View.OnClickListener() { // from class: i18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b4;
                            j64 j64Var3 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    c28Var2.E0(j64Var3, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var3);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof q9b) {
                                        ((q9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof c99) {
                                        ((c99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var3;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = c28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            j64Var2 = q9bVar;
                                        } else if (j64Var3 instanceof qrb) {
                                            qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                            qrbVar.setDelegate(c28Var2);
                                            qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            j64Var2 = qrbVar;
                                        }
                                        c28Var2.C0(j64Var2);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f0, tye.o(-2, 44));
                } else if (j64Var instanceof qa6) {
                    TextView f02 = c28Var.f0(1, pf6.M0(2131747384, null));
                    final byte b6 = 4;
                    f02.setOnClickListener(new View.OnClickListener() { // from class: i18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b6;
                            j64 j64Var3 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    c28Var2.E0(j64Var3, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var3);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof q9b) {
                                        ((q9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof c99) {
                                        ((c99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var3;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = c28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            j64Var2 = q9bVar;
                                        } else if (j64Var3 instanceof qrb) {
                                            qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                            qrbVar.setDelegate(c28Var2);
                                            qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            j64Var2 = qrbVar;
                                        }
                                        c28Var2.C0(j64Var2);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f02, tye.o(-2, 44));
                }
                if ((j64Var instanceof q9b) || (j64Var instanceof zu9) || (j64Var instanceof we8) || (j64Var instanceof c99)) {
                    TextView f03 = c28Var.f0(4, pf6.M0(2131750642, null));
                    final byte b7 = 5;
                    f03.setOnClickListener(new View.OnClickListener() { // from class: i18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b7;
                            j64 j64Var3 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    c28Var2.E0(j64Var3, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var3);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof q9b) {
                                        ((q9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof c99) {
                                        ((c99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var3;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = c28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            j64Var2 = q9bVar;
                                        } else if (j64Var3 instanceof qrb) {
                                            qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                            qrbVar.setDelegate(c28Var2);
                                            qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            j64Var2 = qrbVar;
                                        }
                                        c28Var2.C0(j64Var2);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f03, tye.o(-2, 44));
                }
                boolean z2 = j64Var instanceof we8;
                if (x18Var.indexOfChild(j64Var) != x18Var.getChildCount() - 1 && !(j64Var instanceof c99)) {
                    TextView textView3 = new TextView(c28Var.getContext());
                    vub.X(textView3, xtb.E8, po5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(ol.o());
                    textView3.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(pf6.M0(2131747389, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: i18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b8;
                            j64 j64Var3 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    c28Var2.E0(j64Var3, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var3);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof q9b) {
                                        ((q9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof c99) {
                                        ((c99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var3;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = c28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            j64Var2 = q9bVar;
                                        } else if (j64Var3 instanceof qrb) {
                                            qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                            qrbVar.setDelegate(c28Var2);
                                            qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            j64Var2 = qrbVar;
                                        }
                                        c28Var2.C0(j64Var2);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, tye.o(-2, 44));
                } else if (!(j64Var instanceof kd1) && !z2 && !z && !(j64Var instanceof zu9) && !(j64Var instanceof uh6) && !(j64Var instanceof m3d) && !(j64Var instanceof qa6) && !(j64Var instanceof c99)) {
                    TextView textView4 = new TextView(c28Var.getContext());
                    vub.X(textView4, xtb.E8, po5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(ol.o());
                    textView4.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(pf6.M0(2131747385, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: i18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b9;
                            j64 j64Var3 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((qrb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    c28Var2.E0(j64Var3, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var3, new me7(c28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var3);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof q9b) {
                                        ((q9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof c99) {
                                        ((c99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var3;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = c28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var3, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            j64Var2 = q9bVar;
                                        } else if (j64Var3 instanceof qrb) {
                                            qrb qrbVar = new qrb(c28Var2.getContext(), (qrb) j64Var3, R0);
                                            qrbVar.setDelegate(c28Var2);
                                            qrbVar.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            j64Var2 = qrbVar;
                                        }
                                        c28Var2.C0(j64Var2);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, tye.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = xtb.i6;
                    int v0 = xtb.v0(i2, po5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    vub.R(childAt, xtb.a0(v0, i4, i5, i6, i3), null, vub.M(i2), po5Var);
                    i++;
                }
                c28Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
