// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l78 b;
    public final /* synthetic */ e74 c;

    public /* synthetic */ l68(l78 l78Var, e74 e74Var, byte b) {
        this.a = b;
        this.b = l78Var;
        this.c = e74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final e74 e74Var = this.c;
        final l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.v0(e74Var);
                break;
            default:
                h78 h78Var = l78Var.s0;
                w68 w68Var = l78Var.r1;
                rr5 rr5Var = l78Var.j1;
                LinearLayout linearLayout = new LinearLayout(l78Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = e74Var instanceof pb7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(l78Var.getContext());
                    r1c.X(textView, p0c.y8, rr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(wi6.M0(2131747265, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: q68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            e74 e74Var2;
                            byte b4 = b2;
                            e74 e74Var3 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b4) {
                                case 0:
                                    if (e74Var3 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var3);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l78Var2.x0(e74Var3, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var3);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (e74Var3 instanceof rfb) {
                                        ((rfb) e74Var3).r(true);
                                    } else if (e74Var3 instanceof te9) {
                                        ((te9) e74Var3).r(true);
                                    } else if (e74Var3 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var3;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var3).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    e74Var3.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var3 != null) {
                                        PointF K0 = l78Var2.K0(e74Var3);
                                        if (e74Var3 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            e74Var2 = rfbVar;
                                        } else if (e74Var3 instanceof hyb) {
                                            hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                            hybVar.setDelegate(l78Var2);
                                            hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            e74Var2 = hybVar;
                                        }
                                        l78Var2.u0(e74Var2);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(e74Var2);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, n6f.o(-2, 44));
                }
                final byte b4 = 3;
                if (e74Var instanceof hyb) {
                    TextView textView2 = new TextView(l78Var.getContext());
                    r1c.X(textView2, p0c.y8, rr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!w68Var.c() || w68Var.d) && l78Var.a2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(wi6.M0(2131747263, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: q68
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                e74 e74Var2;
                                byte b42 = b5;
                                e74 e74Var3 = e74Var;
                                l78 l78Var2 = l78Var;
                                switch (b42) {
                                    case 0:
                                        if (e74Var3 instanceof k0a) {
                                            onb onbVar = ((bnb) l78Var2).h2.d1;
                                            if (onbVar != null) {
                                                onbVar.B();
                                            }
                                        } else {
                                            l78Var2.v0(e74Var3);
                                        }
                                        o8 o8Var = l78Var2.k1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        o8 o8Var2 = l78Var2.k1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        l78Var2.x0(e74Var3, true);
                                        l78Var2.i0();
                                        o8 o8Var3 = l78Var2.k1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        l78Var2.x0(null, true);
                                        l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                        o8 o8Var4 = l78Var2.k1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        l78Var2.x0(null, true);
                                        l78Var2.E0((xd6) e74Var3);
                                        o8 o8Var5 = l78Var2.k1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (e74Var3 instanceof rfb) {
                                            ((rfb) e74Var3).r(true);
                                        } else if (e74Var3 instanceof te9) {
                                            ((te9) e74Var3).r(true);
                                        } else if (e74Var3 instanceof k0a) {
                                            k0a k0aVar = (k0a) e74Var3;
                                            k0aVar.t0 = !k0aVar.t0;
                                            k0aVar.invalidate();
                                        } else {
                                            ((dk8) e74Var3).r(true);
                                        }
                                        o8 o8Var6 = l78Var2.k1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        e74Var3.bringToFront();
                                        o8 o8Var7 = l78Var2.k1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        h78 h78Var2 = l78Var2.s0;
                                        if (e74Var3 != null) {
                                            PointF K0 = l78Var2.K0(e74Var3);
                                            if (e74Var3 instanceof rfb) {
                                                e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                                rfbVar.setDelegate(l78Var2);
                                                h78Var2.addView(rfbVar);
                                                l78Var2.W();
                                                e74Var2 = rfbVar;
                                            } else if (e74Var3 instanceof hyb) {
                                                hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                                hybVar.setDelegate(l78Var2);
                                                hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                                h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                                l78Var2.W();
                                                e74Var2 = hybVar;
                                            }
                                            l78Var2.u0(e74Var2);
                                            l78Var2.x0(null, true);
                                            l78Var2.U(e74Var2);
                                        }
                                        o8 o8Var8 = l78Var2.k1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(wi6.M0(2131747028, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: q68
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                e74 e74Var2;
                                byte b42 = b3;
                                e74 e74Var3 = e74Var;
                                l78 l78Var2 = l78Var;
                                switch (b42) {
                                    case 0:
                                        if (e74Var3 instanceof k0a) {
                                            onb onbVar = ((bnb) l78Var2).h2.d1;
                                            if (onbVar != null) {
                                                onbVar.B();
                                            }
                                        } else {
                                            l78Var2.v0(e74Var3);
                                        }
                                        o8 o8Var = l78Var2.k1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        o8 o8Var2 = l78Var2.k1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        l78Var2.x0(e74Var3, true);
                                        l78Var2.i0();
                                        o8 o8Var3 = l78Var2.k1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        l78Var2.x0(null, true);
                                        l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                        o8 o8Var4 = l78Var2.k1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        l78Var2.x0(null, true);
                                        l78Var2.E0((xd6) e74Var3);
                                        o8 o8Var5 = l78Var2.k1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (e74Var3 instanceof rfb) {
                                            ((rfb) e74Var3).r(true);
                                        } else if (e74Var3 instanceof te9) {
                                            ((te9) e74Var3).r(true);
                                        } else if (e74Var3 instanceof k0a) {
                                            k0a k0aVar = (k0a) e74Var3;
                                            k0aVar.t0 = !k0aVar.t0;
                                            k0aVar.invalidate();
                                        } else {
                                            ((dk8) e74Var3).r(true);
                                        }
                                        o8 o8Var6 = l78Var2.k1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        e74Var3.bringToFront();
                                        o8 o8Var7 = l78Var2.k1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        h78 h78Var2 = l78Var2.s0;
                                        if (e74Var3 != null) {
                                            PointF K0 = l78Var2.K0(e74Var3);
                                            if (e74Var3 instanceof rfb) {
                                                e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                                rfbVar.setDelegate(l78Var2);
                                                h78Var2.addView(rfbVar);
                                                l78Var2.W();
                                                e74Var2 = rfbVar;
                                            } else if (e74Var3 instanceof hyb) {
                                                hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                                hybVar.setDelegate(l78Var2);
                                                hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                                h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                                l78Var2.W();
                                                e74Var2 = hybVar;
                                            }
                                            l78Var2.u0(e74Var2);
                                            l78Var2.x0(null, true);
                                            l78Var2.U(e74Var2);
                                        }
                                        o8 o8Var8 = l78Var2.k1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            l78Var2.k1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, n6f.o(-2, 44));
                } else if (e74Var instanceof bl6) {
                    TextView X = l78Var.X(1, wi6.M0(2131747263, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: q68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            e74 e74Var2;
                            byte b42 = b4;
                            e74 e74Var3 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b42) {
                                case 0:
                                    if (e74Var3 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var3);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l78Var2.x0(e74Var3, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var3);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (e74Var3 instanceof rfb) {
                                        ((rfb) e74Var3).r(true);
                                    } else if (e74Var3 instanceof te9) {
                                        ((te9) e74Var3).r(true);
                                    } else if (e74Var3 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var3;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var3).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    e74Var3.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var3 != null) {
                                        PointF K0 = l78Var2.K0(e74Var3);
                                        if (e74Var3 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            e74Var2 = rfbVar;
                                        } else if (e74Var3 instanceof hyb) {
                                            hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                            hybVar.setDelegate(l78Var2);
                                            hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            e74Var2 = hybVar;
                                        }
                                        l78Var2.u0(e74Var2);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(e74Var2);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, n6f.o(-2, 44));
                } else if (e74Var instanceof xd6) {
                    TextView X2 = l78Var.X(1, wi6.M0(2131747263, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: q68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            e74 e74Var2;
                            byte b42 = b6;
                            e74 e74Var3 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b42) {
                                case 0:
                                    if (e74Var3 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var3);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l78Var2.x0(e74Var3, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var3);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (e74Var3 instanceof rfb) {
                                        ((rfb) e74Var3).r(true);
                                    } else if (e74Var3 instanceof te9) {
                                        ((te9) e74Var3).r(true);
                                    } else if (e74Var3 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var3;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var3).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    e74Var3.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var3 != null) {
                                        PointF K0 = l78Var2.K0(e74Var3);
                                        if (e74Var3 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            e74Var2 = rfbVar;
                                        } else if (e74Var3 instanceof hyb) {
                                            hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                            hybVar.setDelegate(l78Var2);
                                            hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            e74Var2 = hybVar;
                                        }
                                        l78Var2.u0(e74Var2);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(e74Var2);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, n6f.o(-2, 44));
                }
                if ((e74Var instanceof rfb) || (e74Var instanceof k0a) || (e74Var instanceof dk8) || (e74Var instanceof te9)) {
                    TextView X3 = l78Var.X(4, wi6.M0(2131750641, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: q68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            e74 e74Var2;
                            byte b42 = b7;
                            e74 e74Var3 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b42) {
                                case 0:
                                    if (e74Var3 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var3);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l78Var2.x0(e74Var3, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var3);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (e74Var3 instanceof rfb) {
                                        ((rfb) e74Var3).r(true);
                                    } else if (e74Var3 instanceof te9) {
                                        ((te9) e74Var3).r(true);
                                    } else if (e74Var3 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var3;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var3).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    e74Var3.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var3 != null) {
                                        PointF K0 = l78Var2.K0(e74Var3);
                                        if (e74Var3 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            e74Var2 = rfbVar;
                                        } else if (e74Var3 instanceof hyb) {
                                            hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                            hybVar.setDelegate(l78Var2);
                                            hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            e74Var2 = hybVar;
                                        }
                                        l78Var2.u0(e74Var2);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(e74Var2);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, n6f.o(-2, 44));
                }
                boolean z2 = e74Var instanceof dk8;
                if (h78Var.indexOfChild(e74Var) != h78Var.getChildCount() - 1 && !(e74Var instanceof te9)) {
                    TextView textView3 = new TextView(l78Var.getContext());
                    r1c.X(textView3, p0c.y8, rr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(wi6.M0(2131747268, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: q68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            e74 e74Var2;
                            byte b42 = b8;
                            e74 e74Var3 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b42) {
                                case 0:
                                    if (e74Var3 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var3);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l78Var2.x0(e74Var3, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var3);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (e74Var3 instanceof rfb) {
                                        ((rfb) e74Var3).r(true);
                                    } else if (e74Var3 instanceof te9) {
                                        ((te9) e74Var3).r(true);
                                    } else if (e74Var3 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var3;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var3).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    e74Var3.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var3 != null) {
                                        PointF K0 = l78Var2.K0(e74Var3);
                                        if (e74Var3 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            e74Var2 = rfbVar;
                                        } else if (e74Var3 instanceof hyb) {
                                            hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                            hybVar.setDelegate(l78Var2);
                                            hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            e74Var2 = hybVar;
                                        }
                                        l78Var2.u0(e74Var2);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(e74Var2);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, n6f.o(-2, 44));
                } else if (!(e74Var instanceof vd1) && !z2 && !z && !(e74Var instanceof k0a) && !(e74Var instanceof bl6) && !(e74Var instanceof ibd) && !(e74Var instanceof xd6) && !(e74Var instanceof te9)) {
                    TextView textView4 = new TextView(l78Var.getContext());
                    r1c.X(textView4, p0c.y8, rr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(wi6.M0(2131747264, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: q68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            e74 e74Var2;
                            byte b42 = b9;
                            e74 e74Var3 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b42) {
                                case 0:
                                    if (e74Var3 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var3);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hyb) e74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    l78Var2.x0(e74Var3, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var3, new ji7(l78Var2, e74Var3, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var3);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (e74Var3 instanceof rfb) {
                                        ((rfb) e74Var3).r(true);
                                    } else if (e74Var3 instanceof te9) {
                                        ((te9) e74Var3).r(true);
                                    } else if (e74Var3 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var3;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var3).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    e74Var3.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var3 != null) {
                                        PointF K0 = l78Var2.K0(e74Var3);
                                        if (e74Var3 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var3, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            e74Var2 = rfbVar;
                                        } else if (e74Var3 instanceof hyb) {
                                            hyb hybVar = new hyb(l78Var2.getContext(), (hyb) e74Var3, K0);
                                            hybVar.setDelegate(l78Var2);
                                            hybVar.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            e74Var2 = hybVar;
                                        }
                                        l78Var2.u0(e74Var2);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(e74Var2);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, n6f.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = p0c.c6;
                    int u0 = p0c.u0(i2, rr5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    r1c.R(childAt, p0c.Y(u0, i4, i5, i6, i3), null, r1c.M(i2), rr5Var);
                    i++;
                }
                l78Var.l1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
