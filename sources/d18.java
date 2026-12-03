// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;
    public final /* synthetic */ j64 c;

    public /* synthetic */ d18(b28 b28Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = b28Var;
        this.c = j64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final j64 j64Var = this.c;
        final b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.D0(j64Var);
                break;
            default:
                w18 w18Var = b28Var.L0;
                m18 m18Var = b28Var.I1;
                oo5 oo5Var = b28Var.A1;
                LinearLayout linearLayout = new LinearLayout(b28Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = j64Var instanceof c87;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(b28Var.getContext());
                    uub.X(textView, wtb.E8, oo5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(ol.o());
                    textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(of6.M0(2131747386, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: h18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b4 = b2;
                            j64 j64Var3 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b4) {
                                case 0:
                                    if (j64Var3 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    b28Var2.E0(j64Var3, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var3);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof p9b) {
                                        ((p9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof b99) {
                                        ((b99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var3;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = b28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            j64Var2 = p9bVar;
                                        } else if (j64Var3 instanceof prb) {
                                            prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                            prbVar.setDelegate(b28Var2);
                                            prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            j64Var2 = prbVar;
                                        }
                                        b28Var2.C0(j64Var2);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, sye.o(-2, 44));
                }
                final byte b4 = 3;
                if (j64Var instanceof prb) {
                    TextView textView2 = new TextView(b28Var.getContext());
                    uub.X(textView2, wtb.E8, oo5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(ol.o());
                    textView2.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!m18Var.c() || m18Var.d) && b28Var.r2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(of6.M0(2131747384, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: h18
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                j64 j64Var2;
                                byte b42 = b5;
                                j64 j64Var3 = j64Var;
                                b28 b28Var2 = b28Var;
                                switch (b42) {
                                    case 0:
                                        if (j64Var3 instanceof yu9) {
                                            dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                            if (dhbVar != null) {
                                                dhbVar.B();
                                            }
                                        } else {
                                            b28Var2.D0(j64Var3);
                                        }
                                        m8 m8Var = b28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
                                        }
                                        m8 m8Var2 = b28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        b28Var2.E0(j64Var3, true);
                                        b28Var2.q0();
                                        m8 m8Var3 = b28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        b28Var2.E0(null, true);
                                        b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                        m8 m8Var4 = b28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        b28Var2.E0(null, true);
                                        b28Var2.L0((pa6) j64Var3);
                                        m8 m8Var5 = b28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (j64Var3 instanceof p9b) {
                                            ((p9b) j64Var3).r(true);
                                        } else if (j64Var3 instanceof b99) {
                                            ((b99) j64Var3).r(true);
                                        } else if (j64Var3 instanceof yu9) {
                                            yu9 yu9Var = (yu9) j64Var3;
                                            yu9Var.t0 = !yu9Var.t0;
                                            yu9Var.invalidate();
                                        } else {
                                            ((ve8) j64Var3).r(true);
                                        }
                                        m8 m8Var6 = b28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        j64Var3.bringToFront();
                                        m8 m8Var7 = b28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        w18 w18Var2 = b28Var2.L0;
                                        if (j64Var3 != null) {
                                            PointF R0 = b28Var2.R0(j64Var3);
                                            if (j64Var3 instanceof p9b) {
                                                j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                                p9bVar.setDelegate(b28Var2);
                                                w18Var2.addView(p9bVar);
                                                b28Var2.e0();
                                                j64Var2 = p9bVar;
                                            } else if (j64Var3 instanceof prb) {
                                                prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                                prbVar.setDelegate(b28Var2);
                                                prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                                w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                                b28Var2.e0();
                                                j64Var2 = prbVar;
                                            }
                                            b28Var2.C0(j64Var2);
                                            b28Var2.E0(null, true);
                                            b28Var2.c0(j64Var2);
                                        }
                                        m8 m8Var8 = b28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(of6.M0(2131747149, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: h18
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                j64 j64Var2;
                                byte b42 = b3;
                                j64 j64Var3 = j64Var;
                                b28 b28Var2 = b28Var;
                                switch (b42) {
                                    case 0:
                                        if (j64Var3 instanceof yu9) {
                                            dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                            if (dhbVar != null) {
                                                dhbVar.B();
                                            }
                                        } else {
                                            b28Var2.D0(j64Var3);
                                        }
                                        m8 m8Var = b28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
                                        }
                                        m8 m8Var2 = b28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        b28Var2.E0(j64Var3, true);
                                        b28Var2.q0();
                                        m8 m8Var3 = b28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        b28Var2.E0(null, true);
                                        b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                        m8 m8Var4 = b28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        b28Var2.E0(null, true);
                                        b28Var2.L0((pa6) j64Var3);
                                        m8 m8Var5 = b28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (j64Var3 instanceof p9b) {
                                            ((p9b) j64Var3).r(true);
                                        } else if (j64Var3 instanceof b99) {
                                            ((b99) j64Var3).r(true);
                                        } else if (j64Var3 instanceof yu9) {
                                            yu9 yu9Var = (yu9) j64Var3;
                                            yu9Var.t0 = !yu9Var.t0;
                                            yu9Var.invalidate();
                                        } else {
                                            ((ve8) j64Var3).r(true);
                                        }
                                        m8 m8Var6 = b28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        j64Var3.bringToFront();
                                        m8 m8Var7 = b28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        w18 w18Var2 = b28Var2.L0;
                                        if (j64Var3 != null) {
                                            PointF R0 = b28Var2.R0(j64Var3);
                                            if (j64Var3 instanceof p9b) {
                                                j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                                p9bVar.setDelegate(b28Var2);
                                                w18Var2.addView(p9bVar);
                                                b28Var2.e0();
                                                j64Var2 = p9bVar;
                                            } else if (j64Var3 instanceof prb) {
                                                prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                                prbVar.setDelegate(b28Var2);
                                                prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                                w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                                b28Var2.e0();
                                                j64Var2 = prbVar;
                                            }
                                            b28Var2.C0(j64Var2);
                                            b28Var2.E0(null, true);
                                            b28Var2.c0(j64Var2);
                                        }
                                        m8 m8Var8 = b28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            b28Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, sye.o(-2, 44));
                } else if (j64Var instanceof th6) {
                    TextView f0 = b28Var.f0(1, of6.M0(2131747384, null));
                    f0.setOnClickListener(new View.OnClickListener() { // from class: h18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b4;
                            j64 j64Var3 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    b28Var2.E0(j64Var3, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var3);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof p9b) {
                                        ((p9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof b99) {
                                        ((b99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var3;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = b28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            j64Var2 = p9bVar;
                                        } else if (j64Var3 instanceof prb) {
                                            prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                            prbVar.setDelegate(b28Var2);
                                            prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            j64Var2 = prbVar;
                                        }
                                        b28Var2.C0(j64Var2);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f0, sye.o(-2, 44));
                } else if (j64Var instanceof pa6) {
                    TextView f02 = b28Var.f0(1, of6.M0(2131747384, null));
                    final byte b6 = 4;
                    f02.setOnClickListener(new View.OnClickListener() { // from class: h18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b6;
                            j64 j64Var3 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    b28Var2.E0(j64Var3, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var3);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof p9b) {
                                        ((p9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof b99) {
                                        ((b99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var3;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = b28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            j64Var2 = p9bVar;
                                        } else if (j64Var3 instanceof prb) {
                                            prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                            prbVar.setDelegate(b28Var2);
                                            prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            j64Var2 = prbVar;
                                        }
                                        b28Var2.C0(j64Var2);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f02, sye.o(-2, 44));
                }
                if ((j64Var instanceof p9b) || (j64Var instanceof yu9) || (j64Var instanceof ve8) || (j64Var instanceof b99)) {
                    TextView f03 = b28Var.f0(4, of6.M0(2131750642, null));
                    final byte b7 = 5;
                    f03.setOnClickListener(new View.OnClickListener() { // from class: h18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b7;
                            j64 j64Var3 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    b28Var2.E0(j64Var3, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var3);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof p9b) {
                                        ((p9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof b99) {
                                        ((b99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var3;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = b28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            j64Var2 = p9bVar;
                                        } else if (j64Var3 instanceof prb) {
                                            prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                            prbVar.setDelegate(b28Var2);
                                            prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            j64Var2 = prbVar;
                                        }
                                        b28Var2.C0(j64Var2);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f03, sye.o(-2, 44));
                }
                boolean z2 = j64Var instanceof ve8;
                if (w18Var.indexOfChild(j64Var) != w18Var.getChildCount() - 1 && !(j64Var instanceof b99)) {
                    TextView textView3 = new TextView(b28Var.getContext());
                    uub.X(textView3, wtb.E8, oo5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(ol.o());
                    textView3.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(of6.M0(2131747389, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: h18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b8;
                            j64 j64Var3 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    b28Var2.E0(j64Var3, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var3);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof p9b) {
                                        ((p9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof b99) {
                                        ((b99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var3;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = b28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            j64Var2 = p9bVar;
                                        } else if (j64Var3 instanceof prb) {
                                            prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                            prbVar.setDelegate(b28Var2);
                                            prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            j64Var2 = prbVar;
                                        }
                                        b28Var2.C0(j64Var2);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, sye.o(-2, 44));
                } else if (!(j64Var instanceof kd1) && !z2 && !z && !(j64Var instanceof yu9) && !(j64Var instanceof th6) && !(j64Var instanceof l3d) && !(j64Var instanceof pa6) && !(j64Var instanceof b99)) {
                    TextView textView4 = new TextView(b28Var.getContext());
                    uub.X(textView4, wtb.E8, oo5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(ol.o());
                    textView4.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(of6.M0(2131747385, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: h18
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b9;
                            j64 j64Var3 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var3);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((prb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    b28Var2.E0(j64Var3, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var3, new le7(b28Var2, j64Var3, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var3);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof p9b) {
                                        ((p9b) j64Var3).r(true);
                                    } else if (j64Var3 instanceof b99) {
                                        ((b99) j64Var3).r(true);
                                    } else if (j64Var3 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var3;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var3).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = b28Var2.R0(j64Var3);
                                        if (j64Var3 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var3, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            j64Var2 = p9bVar;
                                        } else if (j64Var3 instanceof prb) {
                                            prb prbVar = new prb(b28Var2.getContext(), (prb) j64Var3, R0);
                                            prbVar.setDelegate(b28Var2);
                                            prbVar.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            j64Var2 = prbVar;
                                        }
                                        b28Var2.C0(j64Var2);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(j64Var2);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, sye.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = wtb.i6;
                    int v0 = wtb.v0(i2, oo5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    uub.R(childAt, wtb.a0(v0, i4, i5, i6, i3), null, uub.M(i2), oo5Var);
                    i++;
                }
                b28Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
