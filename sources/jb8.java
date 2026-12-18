// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;
    public final /* synthetic */ ca4 c;

    public /* synthetic */ jb8(ic8 ic8Var, ca4 ca4Var, byte b) {
        this.a = b;
        this.b = ic8Var;
        this.c = ca4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final ca4 ca4Var = this.c;
        final ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.v0(ca4Var);
                break;
            default:
                dc8 dc8Var = ic8Var.v0;
                tb8 tb8Var = ic8Var.s1;
                yv5 yv5Var = ic8Var.k1;
                LinearLayout linearLayout = new LinearLayout(ic8Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = ca4Var instanceof dg7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(ic8Var.getContext());
                    m7c.X(textView, j6c.y8, yv5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(cm.o());
                    textView.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(on6.M0(2131747278, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: ob8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ca4 ca4Var2;
                            byte b4 = b2;
                            ca4 ca4Var3 = ca4Var;
                            ic8 ic8Var2 = ic8Var;
                            switch (b4) {
                                case 0:
                                    if (ca4Var3 instanceof d6a) {
                                        htb htbVar = ((vsb) ic8Var2).i2.g1;
                                        if (htbVar != null) {
                                            htbVar.B();
                                        }
                                    } else {
                                        ic8Var2.v0(ca4Var3);
                                    }
                                    o8 o8Var = ic8Var2.l1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    o8 o8Var2 = ic8Var2.l1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    ic8Var2.x0(ca4Var3, true);
                                    ic8Var2.i0();
                                    o8 o8Var3 = ic8Var2.l1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                    o8 o8Var4 = ic8Var2.l1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.E0((pi6) ca4Var3);
                                    o8 o8Var5 = ic8Var2.l1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (ca4Var3 instanceof olb) {
                                        ((olb) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof tj9) {
                                        ((tj9) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof d6a) {
                                        d6a d6aVar = (d6a) ca4Var3;
                                        d6aVar.w0 = !d6aVar.w0;
                                        d6aVar.invalidate();
                                    } else {
                                        ((ep8) ca4Var3).r(true);
                                    }
                                    o8 o8Var6 = ic8Var2.l1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    ca4Var3.bringToFront();
                                    o8 o8Var7 = ic8Var2.l1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    dc8 dc8Var2 = ic8Var2.v0;
                                    if (ca4Var3 != null) {
                                        PointF K0 = ic8Var2.K0(ca4Var3);
                                        if (ca4Var3 instanceof olb) {
                                            ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                            olbVar.setDelegate(ic8Var2);
                                            dc8Var2.addView(olbVar);
                                            ic8Var2.W();
                                            ca4Var2 = olbVar;
                                        } else if (ca4Var3 instanceof b4c) {
                                            b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                            b4cVar.setDelegate(ic8Var2);
                                            b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                            dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                            ic8Var2.W();
                                            ca4Var2 = b4cVar;
                                        }
                                        ic8Var2.u0(ca4Var2);
                                        ic8Var2.x0(null, true);
                                        ic8Var2.U(ca4Var2);
                                    }
                                    o8 o8Var8 = ic8Var2.l1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, zdf.o(-2, 44));
                }
                final byte b4 = 3;
                if (ca4Var instanceof b4c) {
                    TextView textView2 = new TextView(ic8Var.getContext());
                    m7c.X(textView2, j6c.y8, yv5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(cm.o());
                    textView2.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!tb8Var.c() || tb8Var.d) && ic8Var.b2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(on6.M0(2131747276, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: ob8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ca4 ca4Var2;
                                byte b42 = b5;
                                ca4 ca4Var3 = ca4Var;
                                ic8 ic8Var2 = ic8Var;
                                switch (b42) {
                                    case 0:
                                        if (ca4Var3 instanceof d6a) {
                                            htb htbVar = ((vsb) ic8Var2).i2.g1;
                                            if (htbVar != null) {
                                                htbVar.B();
                                            }
                                        } else {
                                            ic8Var2.v0(ca4Var3);
                                        }
                                        o8 o8Var = ic8Var2.l1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        o8 o8Var2 = ic8Var2.l1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        ic8Var2.x0(ca4Var3, true);
                                        ic8Var2.i0();
                                        o8 o8Var3 = ic8Var2.l1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ic8Var2.x0(null, true);
                                        ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                        o8 o8Var4 = ic8Var2.l1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        ic8Var2.x0(null, true);
                                        ic8Var2.E0((pi6) ca4Var3);
                                        o8 o8Var5 = ic8Var2.l1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (ca4Var3 instanceof olb) {
                                            ((olb) ca4Var3).r(true);
                                        } else if (ca4Var3 instanceof tj9) {
                                            ((tj9) ca4Var3).r(true);
                                        } else if (ca4Var3 instanceof d6a) {
                                            d6a d6aVar = (d6a) ca4Var3;
                                            d6aVar.w0 = !d6aVar.w0;
                                            d6aVar.invalidate();
                                        } else {
                                            ((ep8) ca4Var3).r(true);
                                        }
                                        o8 o8Var6 = ic8Var2.l1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        ca4Var3.bringToFront();
                                        o8 o8Var7 = ic8Var2.l1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        dc8 dc8Var2 = ic8Var2.v0;
                                        if (ca4Var3 != null) {
                                            PointF K0 = ic8Var2.K0(ca4Var3);
                                            if (ca4Var3 instanceof olb) {
                                                ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                                olbVar.setDelegate(ic8Var2);
                                                dc8Var2.addView(olbVar);
                                                ic8Var2.W();
                                                ca4Var2 = olbVar;
                                            } else if (ca4Var3 instanceof b4c) {
                                                b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                                b4cVar.setDelegate(ic8Var2);
                                                b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                                dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                                ic8Var2.W();
                                                ca4Var2 = b4cVar;
                                            }
                                            ic8Var2.u0(ca4Var2);
                                            ic8Var2.x0(null, true);
                                            ic8Var2.U(ca4Var2);
                                        }
                                        o8 o8Var8 = ic8Var2.l1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(on6.M0(2131747041, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: ob8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ca4 ca4Var2;
                                byte b42 = b3;
                                ca4 ca4Var3 = ca4Var;
                                ic8 ic8Var2 = ic8Var;
                                switch (b42) {
                                    case 0:
                                        if (ca4Var3 instanceof d6a) {
                                            htb htbVar = ((vsb) ic8Var2).i2.g1;
                                            if (htbVar != null) {
                                                htbVar.B();
                                            }
                                        } else {
                                            ic8Var2.v0(ca4Var3);
                                        }
                                        o8 o8Var = ic8Var2.l1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        o8 o8Var2 = ic8Var2.l1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        ic8Var2.x0(ca4Var3, true);
                                        ic8Var2.i0();
                                        o8 o8Var3 = ic8Var2.l1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ic8Var2.x0(null, true);
                                        ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                        o8 o8Var4 = ic8Var2.l1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        ic8Var2.x0(null, true);
                                        ic8Var2.E0((pi6) ca4Var3);
                                        o8 o8Var5 = ic8Var2.l1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (ca4Var3 instanceof olb) {
                                            ((olb) ca4Var3).r(true);
                                        } else if (ca4Var3 instanceof tj9) {
                                            ((tj9) ca4Var3).r(true);
                                        } else if (ca4Var3 instanceof d6a) {
                                            d6a d6aVar = (d6a) ca4Var3;
                                            d6aVar.w0 = !d6aVar.w0;
                                            d6aVar.invalidate();
                                        } else {
                                            ((ep8) ca4Var3).r(true);
                                        }
                                        o8 o8Var6 = ic8Var2.l1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        ca4Var3.bringToFront();
                                        o8 o8Var7 = ic8Var2.l1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        dc8 dc8Var2 = ic8Var2.v0;
                                        if (ca4Var3 != null) {
                                            PointF K0 = ic8Var2.K0(ca4Var3);
                                            if (ca4Var3 instanceof olb) {
                                                ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                                olbVar.setDelegate(ic8Var2);
                                                dc8Var2.addView(olbVar);
                                                ic8Var2.W();
                                                ca4Var2 = olbVar;
                                            } else if (ca4Var3 instanceof b4c) {
                                                b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                                b4cVar.setDelegate(ic8Var2);
                                                b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                                dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                                ic8Var2.W();
                                                ca4Var2 = b4cVar;
                                            }
                                            ic8Var2.u0(ca4Var2);
                                            ic8Var2.x0(null, true);
                                            ic8Var2.U(ca4Var2);
                                        }
                                        o8 o8Var8 = ic8Var2.l1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            ic8Var2.l1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, zdf.o(-2, 44));
                } else if (ca4Var instanceof up6) {
                    TextView X = ic8Var.X(1, on6.M0(2131747276, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: ob8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ca4 ca4Var2;
                            byte b42 = b4;
                            ca4 ca4Var3 = ca4Var;
                            ic8 ic8Var2 = ic8Var;
                            switch (b42) {
                                case 0:
                                    if (ca4Var3 instanceof d6a) {
                                        htb htbVar = ((vsb) ic8Var2).i2.g1;
                                        if (htbVar != null) {
                                            htbVar.B();
                                        }
                                    } else {
                                        ic8Var2.v0(ca4Var3);
                                    }
                                    o8 o8Var = ic8Var2.l1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    o8 o8Var2 = ic8Var2.l1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    ic8Var2.x0(ca4Var3, true);
                                    ic8Var2.i0();
                                    o8 o8Var3 = ic8Var2.l1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                    o8 o8Var4 = ic8Var2.l1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.E0((pi6) ca4Var3);
                                    o8 o8Var5 = ic8Var2.l1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (ca4Var3 instanceof olb) {
                                        ((olb) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof tj9) {
                                        ((tj9) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof d6a) {
                                        d6a d6aVar = (d6a) ca4Var3;
                                        d6aVar.w0 = !d6aVar.w0;
                                        d6aVar.invalidate();
                                    } else {
                                        ((ep8) ca4Var3).r(true);
                                    }
                                    o8 o8Var6 = ic8Var2.l1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    ca4Var3.bringToFront();
                                    o8 o8Var7 = ic8Var2.l1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    dc8 dc8Var2 = ic8Var2.v0;
                                    if (ca4Var3 != null) {
                                        PointF K0 = ic8Var2.K0(ca4Var3);
                                        if (ca4Var3 instanceof olb) {
                                            ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                            olbVar.setDelegate(ic8Var2);
                                            dc8Var2.addView(olbVar);
                                            ic8Var2.W();
                                            ca4Var2 = olbVar;
                                        } else if (ca4Var3 instanceof b4c) {
                                            b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                            b4cVar.setDelegate(ic8Var2);
                                            b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                            dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                            ic8Var2.W();
                                            ca4Var2 = b4cVar;
                                        }
                                        ic8Var2.u0(ca4Var2);
                                        ic8Var2.x0(null, true);
                                        ic8Var2.U(ca4Var2);
                                    }
                                    o8 o8Var8 = ic8Var2.l1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, zdf.o(-2, 44));
                } else if (ca4Var instanceof pi6) {
                    TextView X2 = ic8Var.X(1, on6.M0(2131747276, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: ob8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ca4 ca4Var2;
                            byte b42 = b6;
                            ca4 ca4Var3 = ca4Var;
                            ic8 ic8Var2 = ic8Var;
                            switch (b42) {
                                case 0:
                                    if (ca4Var3 instanceof d6a) {
                                        htb htbVar = ((vsb) ic8Var2).i2.g1;
                                        if (htbVar != null) {
                                            htbVar.B();
                                        }
                                    } else {
                                        ic8Var2.v0(ca4Var3);
                                    }
                                    o8 o8Var = ic8Var2.l1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    o8 o8Var2 = ic8Var2.l1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    ic8Var2.x0(ca4Var3, true);
                                    ic8Var2.i0();
                                    o8 o8Var3 = ic8Var2.l1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                    o8 o8Var4 = ic8Var2.l1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.E0((pi6) ca4Var3);
                                    o8 o8Var5 = ic8Var2.l1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (ca4Var3 instanceof olb) {
                                        ((olb) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof tj9) {
                                        ((tj9) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof d6a) {
                                        d6a d6aVar = (d6a) ca4Var3;
                                        d6aVar.w0 = !d6aVar.w0;
                                        d6aVar.invalidate();
                                    } else {
                                        ((ep8) ca4Var3).r(true);
                                    }
                                    o8 o8Var6 = ic8Var2.l1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    ca4Var3.bringToFront();
                                    o8 o8Var7 = ic8Var2.l1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    dc8 dc8Var2 = ic8Var2.v0;
                                    if (ca4Var3 != null) {
                                        PointF K0 = ic8Var2.K0(ca4Var3);
                                        if (ca4Var3 instanceof olb) {
                                            ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                            olbVar.setDelegate(ic8Var2);
                                            dc8Var2.addView(olbVar);
                                            ic8Var2.W();
                                            ca4Var2 = olbVar;
                                        } else if (ca4Var3 instanceof b4c) {
                                            b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                            b4cVar.setDelegate(ic8Var2);
                                            b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                            dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                            ic8Var2.W();
                                            ca4Var2 = b4cVar;
                                        }
                                        ic8Var2.u0(ca4Var2);
                                        ic8Var2.x0(null, true);
                                        ic8Var2.U(ca4Var2);
                                    }
                                    o8 o8Var8 = ic8Var2.l1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, zdf.o(-2, 44));
                }
                if ((ca4Var instanceof olb) || (ca4Var instanceof d6a) || (ca4Var instanceof ep8) || (ca4Var instanceof tj9)) {
                    TextView X3 = ic8Var.X(4, on6.M0(2131750644, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: ob8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ca4 ca4Var2;
                            byte b42 = b7;
                            ca4 ca4Var3 = ca4Var;
                            ic8 ic8Var2 = ic8Var;
                            switch (b42) {
                                case 0:
                                    if (ca4Var3 instanceof d6a) {
                                        htb htbVar = ((vsb) ic8Var2).i2.g1;
                                        if (htbVar != null) {
                                            htbVar.B();
                                        }
                                    } else {
                                        ic8Var2.v0(ca4Var3);
                                    }
                                    o8 o8Var = ic8Var2.l1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    o8 o8Var2 = ic8Var2.l1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    ic8Var2.x0(ca4Var3, true);
                                    ic8Var2.i0();
                                    o8 o8Var3 = ic8Var2.l1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                    o8 o8Var4 = ic8Var2.l1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.E0((pi6) ca4Var3);
                                    o8 o8Var5 = ic8Var2.l1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (ca4Var3 instanceof olb) {
                                        ((olb) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof tj9) {
                                        ((tj9) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof d6a) {
                                        d6a d6aVar = (d6a) ca4Var3;
                                        d6aVar.w0 = !d6aVar.w0;
                                        d6aVar.invalidate();
                                    } else {
                                        ((ep8) ca4Var3).r(true);
                                    }
                                    o8 o8Var6 = ic8Var2.l1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    ca4Var3.bringToFront();
                                    o8 o8Var7 = ic8Var2.l1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    dc8 dc8Var2 = ic8Var2.v0;
                                    if (ca4Var3 != null) {
                                        PointF K0 = ic8Var2.K0(ca4Var3);
                                        if (ca4Var3 instanceof olb) {
                                            ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                            olbVar.setDelegate(ic8Var2);
                                            dc8Var2.addView(olbVar);
                                            ic8Var2.W();
                                            ca4Var2 = olbVar;
                                        } else if (ca4Var3 instanceof b4c) {
                                            b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                            b4cVar.setDelegate(ic8Var2);
                                            b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                            dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                            ic8Var2.W();
                                            ca4Var2 = b4cVar;
                                        }
                                        ic8Var2.u0(ca4Var2);
                                        ic8Var2.x0(null, true);
                                        ic8Var2.U(ca4Var2);
                                    }
                                    o8 o8Var8 = ic8Var2.l1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, zdf.o(-2, 44));
                }
                boolean z2 = ca4Var instanceof ep8;
                if (dc8Var.indexOfChild(ca4Var) != dc8Var.getChildCount() - 1 && !(ca4Var instanceof tj9)) {
                    TextView textView3 = new TextView(ic8Var.getContext());
                    m7c.X(textView3, j6c.y8, yv5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(cm.o());
                    textView3.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(on6.M0(2131747281, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: ob8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ca4 ca4Var2;
                            byte b42 = b8;
                            ca4 ca4Var3 = ca4Var;
                            ic8 ic8Var2 = ic8Var;
                            switch (b42) {
                                case 0:
                                    if (ca4Var3 instanceof d6a) {
                                        htb htbVar = ((vsb) ic8Var2).i2.g1;
                                        if (htbVar != null) {
                                            htbVar.B();
                                        }
                                    } else {
                                        ic8Var2.v0(ca4Var3);
                                    }
                                    o8 o8Var = ic8Var2.l1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    o8 o8Var2 = ic8Var2.l1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    ic8Var2.x0(ca4Var3, true);
                                    ic8Var2.i0();
                                    o8 o8Var3 = ic8Var2.l1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                    o8 o8Var4 = ic8Var2.l1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.E0((pi6) ca4Var3);
                                    o8 o8Var5 = ic8Var2.l1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (ca4Var3 instanceof olb) {
                                        ((olb) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof tj9) {
                                        ((tj9) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof d6a) {
                                        d6a d6aVar = (d6a) ca4Var3;
                                        d6aVar.w0 = !d6aVar.w0;
                                        d6aVar.invalidate();
                                    } else {
                                        ((ep8) ca4Var3).r(true);
                                    }
                                    o8 o8Var6 = ic8Var2.l1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    ca4Var3.bringToFront();
                                    o8 o8Var7 = ic8Var2.l1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    dc8 dc8Var2 = ic8Var2.v0;
                                    if (ca4Var3 != null) {
                                        PointF K0 = ic8Var2.K0(ca4Var3);
                                        if (ca4Var3 instanceof olb) {
                                            ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                            olbVar.setDelegate(ic8Var2);
                                            dc8Var2.addView(olbVar);
                                            ic8Var2.W();
                                            ca4Var2 = olbVar;
                                        } else if (ca4Var3 instanceof b4c) {
                                            b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                            b4cVar.setDelegate(ic8Var2);
                                            b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                            dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                            ic8Var2.W();
                                            ca4Var2 = b4cVar;
                                        }
                                        ic8Var2.u0(ca4Var2);
                                        ic8Var2.x0(null, true);
                                        ic8Var2.U(ca4Var2);
                                    }
                                    o8 o8Var8 = ic8Var2.l1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, zdf.o(-2, 44));
                } else if (!(ca4Var instanceof pe1) && !z2 && !z && !(ca4Var instanceof d6a) && !(ca4Var instanceof up6) && !(ca4Var instanceof iid) && !(ca4Var instanceof pi6) && !(ca4Var instanceof tj9)) {
                    TextView textView4 = new TextView(ic8Var.getContext());
                    m7c.X(textView4, j6c.y8, yv5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(cm.o());
                    textView4.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(on6.M0(2131747277, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: ob8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ca4 ca4Var2;
                            byte b42 = b9;
                            ca4 ca4Var3 = ca4Var;
                            ic8 ic8Var2 = ic8Var;
                            switch (b42) {
                                case 0:
                                    if (ca4Var3 instanceof d6a) {
                                        htb htbVar = ((vsb) ic8Var2).i2.g1;
                                        if (htbVar != null) {
                                            htbVar.B();
                                        }
                                    } else {
                                        ic8Var2.v0(ca4Var3);
                                    }
                                    o8 o8Var = ic8Var2.l1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((b4c) ca4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    o8 o8Var2 = ic8Var2.l1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    ic8Var2.x0(ca4Var3, true);
                                    ic8Var2.i0();
                                    o8 o8Var3 = ic8Var2.l1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.F0((up6) ca4Var3, new tm7(ic8Var2, ca4Var3, (byte) 5));
                                    o8 o8Var4 = ic8Var2.l1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    ic8Var2.x0(null, true);
                                    ic8Var2.E0((pi6) ca4Var3);
                                    o8 o8Var5 = ic8Var2.l1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (ca4Var3 instanceof olb) {
                                        ((olb) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof tj9) {
                                        ((tj9) ca4Var3).r(true);
                                    } else if (ca4Var3 instanceof d6a) {
                                        d6a d6aVar = (d6a) ca4Var3;
                                        d6aVar.w0 = !d6aVar.w0;
                                        d6aVar.invalidate();
                                    } else {
                                        ((ep8) ca4Var3).r(true);
                                    }
                                    o8 o8Var6 = ic8Var2.l1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    ca4Var3.bringToFront();
                                    o8 o8Var7 = ic8Var2.l1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    dc8 dc8Var2 = ic8Var2.v0;
                                    if (ca4Var3 != null) {
                                        PointF K0 = ic8Var2.K0(ca4Var3);
                                        if (ca4Var3 instanceof olb) {
                                            ca4 olbVar = new olb(ic8Var2.getContext(), (olb) ca4Var3, K0);
                                            olbVar.setDelegate(ic8Var2);
                                            dc8Var2.addView(olbVar);
                                            ic8Var2.W();
                                            ca4Var2 = olbVar;
                                        } else if (ca4Var3 instanceof b4c) {
                                            b4c b4cVar = new b4c(ic8Var2.getContext(), (b4c) ca4Var3, K0);
                                            b4cVar.setDelegate(ic8Var2);
                                            b4cVar.setMaxWidth(ic8Var2.v1 - cm.M(32.0f));
                                            dc8Var2.addView(b4cVar, zdf.c(-2.0f, -2));
                                            ic8Var2.W();
                                            ca4Var2 = b4cVar;
                                        }
                                        ic8Var2.u0(ca4Var2);
                                        ic8Var2.x0(null, true);
                                        ic8Var2.U(ca4Var2);
                                    }
                                    o8 o8Var8 = ic8Var2.l1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        ic8Var2.l1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, zdf.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = j6c.c6;
                    int u0 = j6c.u0(i2, yv5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    m7c.R(childAt, j6c.X(u0, i4, i5, i6, i3), null, m7c.M(i2), yv5Var);
                    i++;
                }
                ic8Var.m1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
