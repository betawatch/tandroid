// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ny7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz7 b;
    public final /* synthetic */ m54 c;

    public /* synthetic */ ny7(mz7 mz7Var, m54 m54Var, byte b) {
        this.a = b;
        this.b = mz7Var;
        this.c = m54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final m54 m54Var = this.c;
        final mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.B0(m54Var);
                break;
            default:
                hz7 hz7Var = mz7Var.H0;
                wy7 wy7Var = mz7Var.E1;
                om5 om5Var = mz7Var.w1;
                LinearLayout linearLayout = new LinearLayout(mz7Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = m54Var instanceof c67;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(mz7Var.getContext());
                    asb.X(textView, brb.E8, om5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(hm.o());
                    textView.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(nd6.M0(2131747367, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: ry7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m54 m54Var2;
                            byte b4 = b2;
                            m54 m54Var3 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b4) {
                                case 0:
                                    if (m54Var3 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var3);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    mz7Var2.C0(m54Var3, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var3);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (m54Var3 instanceof s6b) {
                                        ((s6b) m54Var3).r(true);
                                    } else if (m54Var3 instanceof i69) {
                                        ((i69) m54Var3).r(true);
                                    } else if (m54Var3 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var3;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var3).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    m54Var3.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var3 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var3);
                                        if (m54Var3 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            m54Var2 = s6bVar;
                                        } else if (m54Var3 instanceof tob) {
                                            tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                            tobVar.setDelegate(mz7Var2);
                                            tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            m54Var2 = tobVar;
                                        }
                                        mz7Var2.A0(m54Var2);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(m54Var2);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, dve.o(-2, 44));
                }
                final byte b4 = 3;
                if (m54Var instanceof tob) {
                    TextView textView2 = new TextView(mz7Var.getContext());
                    asb.X(textView2, brb.E8, om5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(hm.o());
                    textView2.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!wy7Var.c() || wy7Var.d) && mz7Var.n2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(nd6.M0(2131747365, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: ry7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                m54 m54Var2;
                                byte b42 = b5;
                                m54 m54Var3 = m54Var;
                                mz7 mz7Var2 = mz7Var;
                                switch (b42) {
                                    case 0:
                                        if (m54Var3 instanceof hs9) {
                                            ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                            if (iebVar != null) {
                                                iebVar.B();
                                            }
                                        } else {
                                            mz7Var2.B0(m54Var3);
                                        }
                                        m8 m8Var = mz7Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        m8 m8Var2 = mz7Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        mz7Var2.C0(m54Var3, true);
                                        mz7Var2.o0();
                                        m8 m8Var3 = mz7Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                        m8 m8Var4 = mz7Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.J0((q86) m54Var3);
                                        m8 m8Var5 = mz7Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (m54Var3 instanceof s6b) {
                                            ((s6b) m54Var3).r(true);
                                        } else if (m54Var3 instanceof i69) {
                                            ((i69) m54Var3).r(true);
                                        } else if (m54Var3 instanceof hs9) {
                                            hs9 hs9Var = (hs9) m54Var3;
                                            hs9Var.t0 = !hs9Var.t0;
                                            hs9Var.invalidate();
                                        } else {
                                            ((ec8) m54Var3).r(true);
                                        }
                                        m8 m8Var6 = mz7Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        m54Var3.bringToFront();
                                        m8 m8Var7 = mz7Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        hz7 hz7Var2 = mz7Var2.H0;
                                        if (m54Var3 != null) {
                                            PointF P0 = mz7Var2.P0(m54Var3);
                                            if (m54Var3 instanceof s6b) {
                                                m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                                s6bVar.setDelegate(mz7Var2);
                                                hz7Var2.addView(s6bVar);
                                                mz7Var2.c0();
                                                m54Var2 = s6bVar;
                                            } else if (m54Var3 instanceof tob) {
                                                tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                                tobVar.setDelegate(mz7Var2);
                                                tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                                hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                                mz7Var2.c0();
                                                m54Var2 = tobVar;
                                            }
                                            mz7Var2.A0(m54Var2);
                                            mz7Var2.C0(null, true);
                                            mz7Var2.a0(m54Var2);
                                        }
                                        m8 m8Var8 = mz7Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(nd6.M0(2131747130, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: ry7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                m54 m54Var2;
                                byte b42 = b3;
                                m54 m54Var3 = m54Var;
                                mz7 mz7Var2 = mz7Var;
                                switch (b42) {
                                    case 0:
                                        if (m54Var3 instanceof hs9) {
                                            ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                            if (iebVar != null) {
                                                iebVar.B();
                                            }
                                        } else {
                                            mz7Var2.B0(m54Var3);
                                        }
                                        m8 m8Var = mz7Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        m8 m8Var2 = mz7Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        mz7Var2.C0(m54Var3, true);
                                        mz7Var2.o0();
                                        m8 m8Var3 = mz7Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                        m8 m8Var4 = mz7Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.J0((q86) m54Var3);
                                        m8 m8Var5 = mz7Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (m54Var3 instanceof s6b) {
                                            ((s6b) m54Var3).r(true);
                                        } else if (m54Var3 instanceof i69) {
                                            ((i69) m54Var3).r(true);
                                        } else if (m54Var3 instanceof hs9) {
                                            hs9 hs9Var = (hs9) m54Var3;
                                            hs9Var.t0 = !hs9Var.t0;
                                            hs9Var.invalidate();
                                        } else {
                                            ((ec8) m54Var3).r(true);
                                        }
                                        m8 m8Var6 = mz7Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        m54Var3.bringToFront();
                                        m8 m8Var7 = mz7Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        hz7 hz7Var2 = mz7Var2.H0;
                                        if (m54Var3 != null) {
                                            PointF P0 = mz7Var2.P0(m54Var3);
                                            if (m54Var3 instanceof s6b) {
                                                m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                                s6bVar.setDelegate(mz7Var2);
                                                hz7Var2.addView(s6bVar);
                                                mz7Var2.c0();
                                                m54Var2 = s6bVar;
                                            } else if (m54Var3 instanceof tob) {
                                                tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                                tobVar.setDelegate(mz7Var2);
                                                tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                                hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                                mz7Var2.c0();
                                                m54Var2 = tobVar;
                                            }
                                            mz7Var2.A0(m54Var2);
                                            mz7Var2.C0(null, true);
                                            mz7Var2.a0(m54Var2);
                                        }
                                        m8 m8Var8 = mz7Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, dve.o(-2, 44));
                } else if (m54Var instanceof sf6) {
                    TextView d0 = mz7Var.d0(1, nd6.M0(2131747365, null));
                    d0.setOnClickListener(new View.OnClickListener() { // from class: ry7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m54 m54Var2;
                            byte b42 = b4;
                            m54 m54Var3 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b42) {
                                case 0:
                                    if (m54Var3 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var3);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    mz7Var2.C0(m54Var3, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var3);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (m54Var3 instanceof s6b) {
                                        ((s6b) m54Var3).r(true);
                                    } else if (m54Var3 instanceof i69) {
                                        ((i69) m54Var3).r(true);
                                    } else if (m54Var3 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var3;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var3).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    m54Var3.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var3 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var3);
                                        if (m54Var3 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            m54Var2 = s6bVar;
                                        } else if (m54Var3 instanceof tob) {
                                            tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                            tobVar.setDelegate(mz7Var2);
                                            tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            m54Var2 = tobVar;
                                        }
                                        mz7Var2.A0(m54Var2);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(m54Var2);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d0, dve.o(-2, 44));
                } else if (m54Var instanceof q86) {
                    TextView d02 = mz7Var.d0(1, nd6.M0(2131747365, null));
                    final byte b6 = 4;
                    d02.setOnClickListener(new View.OnClickListener() { // from class: ry7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m54 m54Var2;
                            byte b42 = b6;
                            m54 m54Var3 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b42) {
                                case 0:
                                    if (m54Var3 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var3);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    mz7Var2.C0(m54Var3, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var3);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (m54Var3 instanceof s6b) {
                                        ((s6b) m54Var3).r(true);
                                    } else if (m54Var3 instanceof i69) {
                                        ((i69) m54Var3).r(true);
                                    } else if (m54Var3 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var3;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var3).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    m54Var3.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var3 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var3);
                                        if (m54Var3 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            m54Var2 = s6bVar;
                                        } else if (m54Var3 instanceof tob) {
                                            tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                            tobVar.setDelegate(mz7Var2);
                                            tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            m54Var2 = tobVar;
                                        }
                                        mz7Var2.A0(m54Var2);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(m54Var2);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d02, dve.o(-2, 44));
                }
                if ((m54Var instanceof s6b) || (m54Var instanceof hs9) || (m54Var instanceof ec8) || (m54Var instanceof i69)) {
                    TextView d03 = mz7Var.d0(4, nd6.M0(2131750618, null));
                    final byte b7 = 5;
                    d03.setOnClickListener(new View.OnClickListener() { // from class: ry7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m54 m54Var2;
                            byte b42 = b7;
                            m54 m54Var3 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b42) {
                                case 0:
                                    if (m54Var3 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var3);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    mz7Var2.C0(m54Var3, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var3);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (m54Var3 instanceof s6b) {
                                        ((s6b) m54Var3).r(true);
                                    } else if (m54Var3 instanceof i69) {
                                        ((i69) m54Var3).r(true);
                                    } else if (m54Var3 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var3;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var3).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    m54Var3.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var3 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var3);
                                        if (m54Var3 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            m54Var2 = s6bVar;
                                        } else if (m54Var3 instanceof tob) {
                                            tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                            tobVar.setDelegate(mz7Var2);
                                            tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            m54Var2 = tobVar;
                                        }
                                        mz7Var2.A0(m54Var2);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(m54Var2);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d03, dve.o(-2, 44));
                }
                boolean z2 = m54Var instanceof ec8;
                if (hz7Var.indexOfChild(m54Var) != hz7Var.getChildCount() - 1 && !(m54Var instanceof i69)) {
                    TextView textView3 = new TextView(mz7Var.getContext());
                    asb.X(textView3, brb.E8, om5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(hm.o());
                    textView3.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(nd6.M0(2131747370, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: ry7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m54 m54Var2;
                            byte b42 = b8;
                            m54 m54Var3 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b42) {
                                case 0:
                                    if (m54Var3 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var3);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    mz7Var2.C0(m54Var3, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var3);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (m54Var3 instanceof s6b) {
                                        ((s6b) m54Var3).r(true);
                                    } else if (m54Var3 instanceof i69) {
                                        ((i69) m54Var3).r(true);
                                    } else if (m54Var3 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var3;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var3).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    m54Var3.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var3 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var3);
                                        if (m54Var3 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            m54Var2 = s6bVar;
                                        } else if (m54Var3 instanceof tob) {
                                            tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                            tobVar.setDelegate(mz7Var2);
                                            tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            m54Var2 = tobVar;
                                        }
                                        mz7Var2.A0(m54Var2);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(m54Var2);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, dve.o(-2, 44));
                } else if (!(m54Var instanceof md1) && !z2 && !z && !(m54Var instanceof hs9) && !(m54Var instanceof sf6) && !(m54Var instanceof d0d) && !(m54Var instanceof q86) && !(m54Var instanceof i69)) {
                    TextView textView4 = new TextView(mz7Var.getContext());
                    asb.X(textView4, brb.E8, om5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(hm.o());
                    textView4.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(nd6.M0(2131747366, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: ry7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m54 m54Var2;
                            byte b42 = b9;
                            m54 m54Var3 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b42) {
                                case 0:
                                    if (m54Var3 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var3);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tob) m54Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    mz7Var2.C0(m54Var3, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var3, new yb7(mz7Var2, m54Var3, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var3);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (m54Var3 instanceof s6b) {
                                        ((s6b) m54Var3).r(true);
                                    } else if (m54Var3 instanceof i69) {
                                        ((i69) m54Var3).r(true);
                                    } else if (m54Var3 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var3;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var3).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    m54Var3.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var3 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var3);
                                        if (m54Var3 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var3, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            m54Var2 = s6bVar;
                                        } else if (m54Var3 instanceof tob) {
                                            tob tobVar = new tob(mz7Var2.getContext(), (tob) m54Var3, P0);
                                            tobVar.setDelegate(mz7Var2);
                                            tobVar.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            m54Var2 = tobVar;
                                        }
                                        mz7Var2.A0(m54Var2);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(m54Var2);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, dve.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = brb.i6;
                    int v0 = brb.v0(i2, om5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    asb.R(childAt, brb.a0(v0, i4, i5, i6, i3), null, asb.M(i2), om5Var);
                    i++;
                }
                mz7Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
