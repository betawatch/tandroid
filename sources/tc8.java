// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd8 b;
    public final /* synthetic */ db4 c;

    public /* synthetic */ tc8(sd8 sd8Var, db4 db4Var, byte b) {
        this.a = b;
        this.b = sd8Var;
        this.c = db4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final db4 db4Var = this.c;
        final sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.v0(db4Var);
                break;
            default:
                od8 od8Var = sd8Var.v0;
                ed8 ed8Var = sd8Var.u1;
                ww5 ww5Var = sd8Var.m1;
                LinearLayout linearLayout = new LinearLayout(sd8Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = db4Var instanceof fh7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(sd8Var.getContext());
                    qsd.X(textView, ord.y8, ww5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(an.o());
                    textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(qo6.M0(2131747237, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: yc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            db4 db4Var2;
                            byte b4 = b2;
                            db4 db4Var3 = db4Var;
                            sd8 sd8Var2 = sd8Var;
                            switch (b4) {
                                case 0:
                                    if (db4Var3 instanceof k7a) {
                                        cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                        if (cvbVar != null) {
                                            cvbVar.B();
                                        }
                                    } else {
                                        sd8Var2.v0(db4Var3);
                                    }
                                    o8 o8Var = sd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    o8 o8Var2 = sd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sd8Var2.x0(db4Var3, true);
                                    sd8Var2.i0();
                                    o8 o8Var3 = sd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                    o8 o8Var4 = sd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.E0((sj6) db4Var3);
                                    o8 o8Var5 = sd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (db4Var3 instanceof fnb) {
                                        ((fnb) db4Var3).r(true);
                                    } else if (db4Var3 instanceof hl9) {
                                        ((hl9) db4Var3).r(true);
                                    } else if (db4Var3 instanceof k7a) {
                                        k7a k7aVar = (k7a) db4Var3;
                                        k7aVar.w0 = !k7aVar.w0;
                                        k7aVar.invalidate();
                                    } else {
                                        ((nq8) db4Var3).r(true);
                                    }
                                    o8 o8Var6 = sd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    db4Var3.bringToFront();
                                    o8 o8Var7 = sd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    od8 od8Var2 = sd8Var2.v0;
                                    if (db4Var3 != null) {
                                        PointF K0 = sd8Var2.K0(db4Var3);
                                        if (db4Var3 instanceof fnb) {
                                            db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                            fnbVar.setDelegate(sd8Var2);
                                            od8Var2.addView(fnbVar);
                                            sd8Var2.W();
                                            db4Var2 = fnbVar;
                                        } else if (db4Var3 instanceof hpd) {
                                            hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                            hpdVar.setDelegate(sd8Var2);
                                            hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                            od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                            sd8Var2.W();
                                            db4Var2 = hpdVar;
                                        }
                                        sd8Var2.u0(db4Var2);
                                        sd8Var2.x0(null, true);
                                        sd8Var2.U(db4Var2);
                                    }
                                    o8 o8Var8 = sd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, tzg.o(-2, 44));
                }
                final byte b4 = 3;
                if (db4Var instanceof hpd) {
                    TextView textView2 = new TextView(sd8Var.getContext());
                    qsd.X(textView2, ord.y8, ww5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(an.o());
                    textView2.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!ed8Var.c() || ed8Var.d) && sd8Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(qo6.M0(2131747235, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: yc8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                db4 db4Var2;
                                byte b42 = b5;
                                db4 db4Var3 = db4Var;
                                sd8 sd8Var2 = sd8Var;
                                switch (b42) {
                                    case 0:
                                        if (db4Var3 instanceof k7a) {
                                            cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                            if (cvbVar != null) {
                                                cvbVar.B();
                                            }
                                        } else {
                                            sd8Var2.v0(db4Var3);
                                        }
                                        o8 o8Var = sd8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                        }
                                        o8 o8Var2 = sd8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        sd8Var2.x0(db4Var3, true);
                                        sd8Var2.i0();
                                        o8 o8Var3 = sd8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        sd8Var2.x0(null, true);
                                        sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                        o8 o8Var4 = sd8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        sd8Var2.x0(null, true);
                                        sd8Var2.E0((sj6) db4Var3);
                                        o8 o8Var5 = sd8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (db4Var3 instanceof fnb) {
                                            ((fnb) db4Var3).r(true);
                                        } else if (db4Var3 instanceof hl9) {
                                            ((hl9) db4Var3).r(true);
                                        } else if (db4Var3 instanceof k7a) {
                                            k7a k7aVar = (k7a) db4Var3;
                                            k7aVar.w0 = !k7aVar.w0;
                                            k7aVar.invalidate();
                                        } else {
                                            ((nq8) db4Var3).r(true);
                                        }
                                        o8 o8Var6 = sd8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        db4Var3.bringToFront();
                                        o8 o8Var7 = sd8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        od8 od8Var2 = sd8Var2.v0;
                                        if (db4Var3 != null) {
                                            PointF K0 = sd8Var2.K0(db4Var3);
                                            if (db4Var3 instanceof fnb) {
                                                db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                                fnbVar.setDelegate(sd8Var2);
                                                od8Var2.addView(fnbVar);
                                                sd8Var2.W();
                                                db4Var2 = fnbVar;
                                            } else if (db4Var3 instanceof hpd) {
                                                hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                                hpdVar.setDelegate(sd8Var2);
                                                hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                                od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                                sd8Var2.W();
                                                db4Var2 = hpdVar;
                                            }
                                            sd8Var2.u0(db4Var2);
                                            sd8Var2.x0(null, true);
                                            sd8Var2.U(db4Var2);
                                        }
                                        o8 o8Var8 = sd8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(qo6.M0(2131747000, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: yc8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                db4 db4Var2;
                                byte b42 = b3;
                                db4 db4Var3 = db4Var;
                                sd8 sd8Var2 = sd8Var;
                                switch (b42) {
                                    case 0:
                                        if (db4Var3 instanceof k7a) {
                                            cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                            if (cvbVar != null) {
                                                cvbVar.B();
                                            }
                                        } else {
                                            sd8Var2.v0(db4Var3);
                                        }
                                        o8 o8Var = sd8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                        }
                                        o8 o8Var2 = sd8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        sd8Var2.x0(db4Var3, true);
                                        sd8Var2.i0();
                                        o8 o8Var3 = sd8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        sd8Var2.x0(null, true);
                                        sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                        o8 o8Var4 = sd8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        sd8Var2.x0(null, true);
                                        sd8Var2.E0((sj6) db4Var3);
                                        o8 o8Var5 = sd8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (db4Var3 instanceof fnb) {
                                            ((fnb) db4Var3).r(true);
                                        } else if (db4Var3 instanceof hl9) {
                                            ((hl9) db4Var3).r(true);
                                        } else if (db4Var3 instanceof k7a) {
                                            k7a k7aVar = (k7a) db4Var3;
                                            k7aVar.w0 = !k7aVar.w0;
                                            k7aVar.invalidate();
                                        } else {
                                            ((nq8) db4Var3).r(true);
                                        }
                                        o8 o8Var6 = sd8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        db4Var3.bringToFront();
                                        o8 o8Var7 = sd8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        od8 od8Var2 = sd8Var2.v0;
                                        if (db4Var3 != null) {
                                            PointF K0 = sd8Var2.K0(db4Var3);
                                            if (db4Var3 instanceof fnb) {
                                                db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                                fnbVar.setDelegate(sd8Var2);
                                                od8Var2.addView(fnbVar);
                                                sd8Var2.W();
                                                db4Var2 = fnbVar;
                                            } else if (db4Var3 instanceof hpd) {
                                                hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                                hpdVar.setDelegate(sd8Var2);
                                                hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                                od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                                sd8Var2.W();
                                                db4Var2 = hpdVar;
                                            }
                                            sd8Var2.u0(db4Var2);
                                            sd8Var2.x0(null, true);
                                            sd8Var2.U(db4Var2);
                                        }
                                        o8 o8Var8 = sd8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            sd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, tzg.o(-2, 44));
                } else if (db4Var instanceof wq6) {
                    TextView X = sd8Var.X(1, qo6.M0(2131747235, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: yc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            db4 db4Var2;
                            byte b42 = b4;
                            db4 db4Var3 = db4Var;
                            sd8 sd8Var2 = sd8Var;
                            switch (b42) {
                                case 0:
                                    if (db4Var3 instanceof k7a) {
                                        cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                        if (cvbVar != null) {
                                            cvbVar.B();
                                        }
                                    } else {
                                        sd8Var2.v0(db4Var3);
                                    }
                                    o8 o8Var = sd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    o8 o8Var2 = sd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sd8Var2.x0(db4Var3, true);
                                    sd8Var2.i0();
                                    o8 o8Var3 = sd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                    o8 o8Var4 = sd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.E0((sj6) db4Var3);
                                    o8 o8Var5 = sd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (db4Var3 instanceof fnb) {
                                        ((fnb) db4Var3).r(true);
                                    } else if (db4Var3 instanceof hl9) {
                                        ((hl9) db4Var3).r(true);
                                    } else if (db4Var3 instanceof k7a) {
                                        k7a k7aVar = (k7a) db4Var3;
                                        k7aVar.w0 = !k7aVar.w0;
                                        k7aVar.invalidate();
                                    } else {
                                        ((nq8) db4Var3).r(true);
                                    }
                                    o8 o8Var6 = sd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    db4Var3.bringToFront();
                                    o8 o8Var7 = sd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    od8 od8Var2 = sd8Var2.v0;
                                    if (db4Var3 != null) {
                                        PointF K0 = sd8Var2.K0(db4Var3);
                                        if (db4Var3 instanceof fnb) {
                                            db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                            fnbVar.setDelegate(sd8Var2);
                                            od8Var2.addView(fnbVar);
                                            sd8Var2.W();
                                            db4Var2 = fnbVar;
                                        } else if (db4Var3 instanceof hpd) {
                                            hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                            hpdVar.setDelegate(sd8Var2);
                                            hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                            od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                            sd8Var2.W();
                                            db4Var2 = hpdVar;
                                        }
                                        sd8Var2.u0(db4Var2);
                                        sd8Var2.x0(null, true);
                                        sd8Var2.U(db4Var2);
                                    }
                                    o8 o8Var8 = sd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, tzg.o(-2, 44));
                } else if (db4Var instanceof sj6) {
                    TextView X2 = sd8Var.X(1, qo6.M0(2131747235, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: yc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            db4 db4Var2;
                            byte b42 = b6;
                            db4 db4Var3 = db4Var;
                            sd8 sd8Var2 = sd8Var;
                            switch (b42) {
                                case 0:
                                    if (db4Var3 instanceof k7a) {
                                        cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                        if (cvbVar != null) {
                                            cvbVar.B();
                                        }
                                    } else {
                                        sd8Var2.v0(db4Var3);
                                    }
                                    o8 o8Var = sd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    o8 o8Var2 = sd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sd8Var2.x0(db4Var3, true);
                                    sd8Var2.i0();
                                    o8 o8Var3 = sd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                    o8 o8Var4 = sd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.E0((sj6) db4Var3);
                                    o8 o8Var5 = sd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (db4Var3 instanceof fnb) {
                                        ((fnb) db4Var3).r(true);
                                    } else if (db4Var3 instanceof hl9) {
                                        ((hl9) db4Var3).r(true);
                                    } else if (db4Var3 instanceof k7a) {
                                        k7a k7aVar = (k7a) db4Var3;
                                        k7aVar.w0 = !k7aVar.w0;
                                        k7aVar.invalidate();
                                    } else {
                                        ((nq8) db4Var3).r(true);
                                    }
                                    o8 o8Var6 = sd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    db4Var3.bringToFront();
                                    o8 o8Var7 = sd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    od8 od8Var2 = sd8Var2.v0;
                                    if (db4Var3 != null) {
                                        PointF K0 = sd8Var2.K0(db4Var3);
                                        if (db4Var3 instanceof fnb) {
                                            db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                            fnbVar.setDelegate(sd8Var2);
                                            od8Var2.addView(fnbVar);
                                            sd8Var2.W();
                                            db4Var2 = fnbVar;
                                        } else if (db4Var3 instanceof hpd) {
                                            hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                            hpdVar.setDelegate(sd8Var2);
                                            hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                            od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                            sd8Var2.W();
                                            db4Var2 = hpdVar;
                                        }
                                        sd8Var2.u0(db4Var2);
                                        sd8Var2.x0(null, true);
                                        sd8Var2.U(db4Var2);
                                    }
                                    o8 o8Var8 = sd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, tzg.o(-2, 44));
                }
                if ((db4Var instanceof fnb) || (db4Var instanceof k7a) || (db4Var instanceof nq8) || (db4Var instanceof hl9)) {
                    TextView X3 = sd8Var.X(4, qo6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: yc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            db4 db4Var2;
                            byte b42 = b7;
                            db4 db4Var3 = db4Var;
                            sd8 sd8Var2 = sd8Var;
                            switch (b42) {
                                case 0:
                                    if (db4Var3 instanceof k7a) {
                                        cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                        if (cvbVar != null) {
                                            cvbVar.B();
                                        }
                                    } else {
                                        sd8Var2.v0(db4Var3);
                                    }
                                    o8 o8Var = sd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    o8 o8Var2 = sd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sd8Var2.x0(db4Var3, true);
                                    sd8Var2.i0();
                                    o8 o8Var3 = sd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                    o8 o8Var4 = sd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.E0((sj6) db4Var3);
                                    o8 o8Var5 = sd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (db4Var3 instanceof fnb) {
                                        ((fnb) db4Var3).r(true);
                                    } else if (db4Var3 instanceof hl9) {
                                        ((hl9) db4Var3).r(true);
                                    } else if (db4Var3 instanceof k7a) {
                                        k7a k7aVar = (k7a) db4Var3;
                                        k7aVar.w0 = !k7aVar.w0;
                                        k7aVar.invalidate();
                                    } else {
                                        ((nq8) db4Var3).r(true);
                                    }
                                    o8 o8Var6 = sd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    db4Var3.bringToFront();
                                    o8 o8Var7 = sd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    od8 od8Var2 = sd8Var2.v0;
                                    if (db4Var3 != null) {
                                        PointF K0 = sd8Var2.K0(db4Var3);
                                        if (db4Var3 instanceof fnb) {
                                            db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                            fnbVar.setDelegate(sd8Var2);
                                            od8Var2.addView(fnbVar);
                                            sd8Var2.W();
                                            db4Var2 = fnbVar;
                                        } else if (db4Var3 instanceof hpd) {
                                            hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                            hpdVar.setDelegate(sd8Var2);
                                            hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                            od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                            sd8Var2.W();
                                            db4Var2 = hpdVar;
                                        }
                                        sd8Var2.u0(db4Var2);
                                        sd8Var2.x0(null, true);
                                        sd8Var2.U(db4Var2);
                                    }
                                    o8 o8Var8 = sd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, tzg.o(-2, 44));
                }
                boolean z2 = db4Var instanceof nq8;
                if (od8Var.indexOfChild(db4Var) != od8Var.getChildCount() - 1 && !(db4Var instanceof hl9)) {
                    TextView textView3 = new TextView(sd8Var.getContext());
                    qsd.X(textView3, ord.y8, ww5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(an.o());
                    textView3.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(qo6.M0(2131747240, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: yc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            db4 db4Var2;
                            byte b42 = b8;
                            db4 db4Var3 = db4Var;
                            sd8 sd8Var2 = sd8Var;
                            switch (b42) {
                                case 0:
                                    if (db4Var3 instanceof k7a) {
                                        cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                        if (cvbVar != null) {
                                            cvbVar.B();
                                        }
                                    } else {
                                        sd8Var2.v0(db4Var3);
                                    }
                                    o8 o8Var = sd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    o8 o8Var2 = sd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sd8Var2.x0(db4Var3, true);
                                    sd8Var2.i0();
                                    o8 o8Var3 = sd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                    o8 o8Var4 = sd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.E0((sj6) db4Var3);
                                    o8 o8Var5 = sd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (db4Var3 instanceof fnb) {
                                        ((fnb) db4Var3).r(true);
                                    } else if (db4Var3 instanceof hl9) {
                                        ((hl9) db4Var3).r(true);
                                    } else if (db4Var3 instanceof k7a) {
                                        k7a k7aVar = (k7a) db4Var3;
                                        k7aVar.w0 = !k7aVar.w0;
                                        k7aVar.invalidate();
                                    } else {
                                        ((nq8) db4Var3).r(true);
                                    }
                                    o8 o8Var6 = sd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    db4Var3.bringToFront();
                                    o8 o8Var7 = sd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    od8 od8Var2 = sd8Var2.v0;
                                    if (db4Var3 != null) {
                                        PointF K0 = sd8Var2.K0(db4Var3);
                                        if (db4Var3 instanceof fnb) {
                                            db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                            fnbVar.setDelegate(sd8Var2);
                                            od8Var2.addView(fnbVar);
                                            sd8Var2.W();
                                            db4Var2 = fnbVar;
                                        } else if (db4Var3 instanceof hpd) {
                                            hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                            hpdVar.setDelegate(sd8Var2);
                                            hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                            od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                            sd8Var2.W();
                                            db4Var2 = hpdVar;
                                        }
                                        sd8Var2.u0(db4Var2);
                                        sd8Var2.x0(null, true);
                                        sd8Var2.U(db4Var2);
                                    }
                                    o8 o8Var8 = sd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, tzg.o(-2, 44));
                } else if (!(db4Var instanceof jf1) && !z2 && !z && !(db4Var instanceof k7a) && !(db4Var instanceof wq6) && !(db4Var instanceof d4f) && !(db4Var instanceof sj6) && !(db4Var instanceof hl9)) {
                    TextView textView4 = new TextView(sd8Var.getContext());
                    qsd.X(textView4, ord.y8, ww5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(an.o());
                    textView4.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(qo6.M0(2131747236, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: yc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            db4 db4Var2;
                            byte b42 = b9;
                            db4 db4Var3 = db4Var;
                            sd8 sd8Var2 = sd8Var;
                            switch (b42) {
                                case 0:
                                    if (db4Var3 instanceof k7a) {
                                        cvb cvbVar = ((qub) sd8Var2).k2.g1;
                                        if (cvbVar != null) {
                                            cvbVar.B();
                                        }
                                    } else {
                                        sd8Var2.v0(db4Var3);
                                    }
                                    o8 o8Var = sd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hpd) db4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    o8 o8Var2 = sd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    sd8Var2.x0(db4Var3, true);
                                    sd8Var2.i0();
                                    o8 o8Var3 = sd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.F0((wq6) db4Var3, new en7(sd8Var2, db4Var3, (byte) 7));
                                    o8 o8Var4 = sd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    sd8Var2.x0(null, true);
                                    sd8Var2.E0((sj6) db4Var3);
                                    o8 o8Var5 = sd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (db4Var3 instanceof fnb) {
                                        ((fnb) db4Var3).r(true);
                                    } else if (db4Var3 instanceof hl9) {
                                        ((hl9) db4Var3).r(true);
                                    } else if (db4Var3 instanceof k7a) {
                                        k7a k7aVar = (k7a) db4Var3;
                                        k7aVar.w0 = !k7aVar.w0;
                                        k7aVar.invalidate();
                                    } else {
                                        ((nq8) db4Var3).r(true);
                                    }
                                    o8 o8Var6 = sd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    db4Var3.bringToFront();
                                    o8 o8Var7 = sd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    od8 od8Var2 = sd8Var2.v0;
                                    if (db4Var3 != null) {
                                        PointF K0 = sd8Var2.K0(db4Var3);
                                        if (db4Var3 instanceof fnb) {
                                            db4 fnbVar = new fnb(sd8Var2.getContext(), (fnb) db4Var3, K0);
                                            fnbVar.setDelegate(sd8Var2);
                                            od8Var2.addView(fnbVar);
                                            sd8Var2.W();
                                            db4Var2 = fnbVar;
                                        } else if (db4Var3 instanceof hpd) {
                                            hpd hpdVar = new hpd(sd8Var2.getContext(), (hpd) db4Var3, K0);
                                            hpdVar.setDelegate(sd8Var2);
                                            hpdVar.setMaxWidth(sd8Var2.x1 - an.M(32.0f));
                                            od8Var2.addView(hpdVar, tzg.c(-2.0f, -2));
                                            sd8Var2.W();
                                            db4Var2 = hpdVar;
                                        }
                                        sd8Var2.u0(db4Var2);
                                        sd8Var2.x0(null, true);
                                        sd8Var2.U(db4Var2);
                                    }
                                    o8 o8Var8 = sd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        sd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, tzg.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = ord.c6;
                    int u0 = ord.u0(i2, ww5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    qsd.R(childAt, ord.Y(u0, i4, i5, i6, i3), null, qsd.M(i2), ww5Var);
                    i++;
                }
                sd8Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
