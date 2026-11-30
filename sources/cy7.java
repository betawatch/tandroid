// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;
    public final /* synthetic */ q44 c;

    public /* synthetic */ cy7(az7 az7Var, q44 q44Var, byte b) {
        this.a = b;
        this.b = az7Var;
        this.c = q44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final q44 q44Var = this.c;
        final az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.B0(q44Var);
                break;
            default:
                vy7 vy7Var = az7Var.B0;
                ly7 ly7Var = az7Var.y1;
                tl5 tl5Var = az7Var.q1;
                LinearLayout linearLayout = new LinearLayout(az7Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = q44Var instanceof i57;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(az7Var.getContext());
                    nrb.X(textView, pqb.E8, tl5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(gl.o());
                    textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(sc6.M0(2131747391, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: gy7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            q44 q44Var2;
                            byte b4 = b2;
                            q44 q44Var3 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b4) {
                                case 0:
                                    if (q44Var3 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var3);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    az7Var2.C0(q44Var3, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var3);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (q44Var3 instanceof l6b) {
                                        ((l6b) q44Var3).r(true);
                                    } else if (q44Var3 instanceof a69) {
                                        ((a69) q44Var3).r(true);
                                    } else if (q44Var3 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var3;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var3).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    q44Var3.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var3 != null) {
                                        PointF P0 = az7Var2.P0(q44Var3);
                                        if (q44Var3 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            q44Var2 = l6bVar;
                                        } else if (q44Var3 instanceof hob) {
                                            hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                            hobVar.setDelegate(az7Var2);
                                            hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            q44Var2 = hobVar;
                                        }
                                        az7Var2.A0(q44Var2);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(q44Var2);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, que.o(-2, 44));
                }
                final byte b4 = 3;
                if (q44Var instanceof hob) {
                    TextView textView2 = new TextView(az7Var.getContext());
                    nrb.X(textView2, pqb.E8, tl5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(gl.o());
                    textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!ly7Var.c() || ly7Var.d) && az7Var.h2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(sc6.M0(2131747389, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: gy7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                q44 q44Var2;
                                byte b42 = b5;
                                q44 q44Var3 = q44Var;
                                az7 az7Var2 = az7Var;
                                switch (b42) {
                                    case 0:
                                        if (q44Var3 instanceof zr9) {
                                            zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                            if (zdbVar != null) {
                                                zdbVar.B();
                                            }
                                        } else {
                                            az7Var2.B0(q44Var3);
                                        }
                                        m8 m8Var = az7Var2.r1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        m8 m8Var2 = az7Var2.r1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        az7Var2.C0(q44Var3, true);
                                        az7Var2.o0();
                                        m8 m8Var3 = az7Var2.r1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        az7Var2.C0(null, true);
                                        az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                        m8 m8Var4 = az7Var2.r1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        az7Var2.C0(null, true);
                                        az7Var2.J0((v76) q44Var3);
                                        m8 m8Var5 = az7Var2.r1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (q44Var3 instanceof l6b) {
                                            ((l6b) q44Var3).r(true);
                                        } else if (q44Var3 instanceof a69) {
                                            ((a69) q44Var3).r(true);
                                        } else if (q44Var3 instanceof zr9) {
                                            zr9 zr9Var = (zr9) q44Var3;
                                            zr9Var.t0 = !zr9Var.t0;
                                            zr9Var.invalidate();
                                        } else {
                                            ((vb8) q44Var3).r(true);
                                        }
                                        m8 m8Var6 = az7Var2.r1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        q44Var3.bringToFront();
                                        m8 m8Var7 = az7Var2.r1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        vy7 vy7Var2 = az7Var2.B0;
                                        if (q44Var3 != null) {
                                            PointF P0 = az7Var2.P0(q44Var3);
                                            if (q44Var3 instanceof l6b) {
                                                q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                                l6bVar.setDelegate(az7Var2);
                                                vy7Var2.addView(l6bVar);
                                                az7Var2.c0();
                                                q44Var2 = l6bVar;
                                            } else if (q44Var3 instanceof hob) {
                                                hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                                hobVar.setDelegate(az7Var2);
                                                hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                                vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                                az7Var2.c0();
                                                q44Var2 = hobVar;
                                            }
                                            az7Var2.A0(q44Var2);
                                            az7Var2.C0(null, true);
                                            az7Var2.a0(q44Var2);
                                        }
                                        m8 m8Var8 = az7Var2.r1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(sc6.M0(2131747154, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: gy7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                q44 q44Var2;
                                byte b42 = b3;
                                q44 q44Var3 = q44Var;
                                az7 az7Var2 = az7Var;
                                switch (b42) {
                                    case 0:
                                        if (q44Var3 instanceof zr9) {
                                            zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                            if (zdbVar != null) {
                                                zdbVar.B();
                                            }
                                        } else {
                                            az7Var2.B0(q44Var3);
                                        }
                                        m8 m8Var = az7Var2.r1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        m8 m8Var2 = az7Var2.r1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        az7Var2.C0(q44Var3, true);
                                        az7Var2.o0();
                                        m8 m8Var3 = az7Var2.r1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        az7Var2.C0(null, true);
                                        az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                        m8 m8Var4 = az7Var2.r1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        az7Var2.C0(null, true);
                                        az7Var2.J0((v76) q44Var3);
                                        m8 m8Var5 = az7Var2.r1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (q44Var3 instanceof l6b) {
                                            ((l6b) q44Var3).r(true);
                                        } else if (q44Var3 instanceof a69) {
                                            ((a69) q44Var3).r(true);
                                        } else if (q44Var3 instanceof zr9) {
                                            zr9 zr9Var = (zr9) q44Var3;
                                            zr9Var.t0 = !zr9Var.t0;
                                            zr9Var.invalidate();
                                        } else {
                                            ((vb8) q44Var3).r(true);
                                        }
                                        m8 m8Var6 = az7Var2.r1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        q44Var3.bringToFront();
                                        m8 m8Var7 = az7Var2.r1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        vy7 vy7Var2 = az7Var2.B0;
                                        if (q44Var3 != null) {
                                            PointF P0 = az7Var2.P0(q44Var3);
                                            if (q44Var3 instanceof l6b) {
                                                q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                                l6bVar.setDelegate(az7Var2);
                                                vy7Var2.addView(l6bVar);
                                                az7Var2.c0();
                                                q44Var2 = l6bVar;
                                            } else if (q44Var3 instanceof hob) {
                                                hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                                hobVar.setDelegate(az7Var2);
                                                hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                                vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                                az7Var2.c0();
                                                q44Var2 = hobVar;
                                            }
                                            az7Var2.A0(q44Var2);
                                            az7Var2.C0(null, true);
                                            az7Var2.a0(q44Var2);
                                        }
                                        m8 m8Var8 = az7Var2.r1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            az7Var2.r1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, que.o(-2, 44));
                } else if (q44Var instanceof xe6) {
                    TextView d0 = az7Var.d0(1, sc6.M0(2131747389, null));
                    d0.setOnClickListener(new View.OnClickListener() { // from class: gy7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            q44 q44Var2;
                            byte b42 = b4;
                            q44 q44Var3 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b42) {
                                case 0:
                                    if (q44Var3 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var3);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    az7Var2.C0(q44Var3, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var3);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (q44Var3 instanceof l6b) {
                                        ((l6b) q44Var3).r(true);
                                    } else if (q44Var3 instanceof a69) {
                                        ((a69) q44Var3).r(true);
                                    } else if (q44Var3 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var3;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var3).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    q44Var3.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var3 != null) {
                                        PointF P0 = az7Var2.P0(q44Var3);
                                        if (q44Var3 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            q44Var2 = l6bVar;
                                        } else if (q44Var3 instanceof hob) {
                                            hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                            hobVar.setDelegate(az7Var2);
                                            hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            q44Var2 = hobVar;
                                        }
                                        az7Var2.A0(q44Var2);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(q44Var2);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d0, que.o(-2, 44));
                } else if (q44Var instanceof v76) {
                    TextView d02 = az7Var.d0(1, sc6.M0(2131747389, null));
                    final byte b6 = 4;
                    d02.setOnClickListener(new View.OnClickListener() { // from class: gy7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            q44 q44Var2;
                            byte b42 = b6;
                            q44 q44Var3 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b42) {
                                case 0:
                                    if (q44Var3 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var3);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    az7Var2.C0(q44Var3, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var3);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (q44Var3 instanceof l6b) {
                                        ((l6b) q44Var3).r(true);
                                    } else if (q44Var3 instanceof a69) {
                                        ((a69) q44Var3).r(true);
                                    } else if (q44Var3 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var3;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var3).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    q44Var3.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var3 != null) {
                                        PointF P0 = az7Var2.P0(q44Var3);
                                        if (q44Var3 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            q44Var2 = l6bVar;
                                        } else if (q44Var3 instanceof hob) {
                                            hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                            hobVar.setDelegate(az7Var2);
                                            hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            q44Var2 = hobVar;
                                        }
                                        az7Var2.A0(q44Var2);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(q44Var2);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d02, que.o(-2, 44));
                }
                if ((q44Var instanceof l6b) || (q44Var instanceof zr9) || (q44Var instanceof vb8) || (q44Var instanceof a69)) {
                    TextView d03 = az7Var.d0(4, sc6.M0(2131750642, null));
                    final byte b7 = 5;
                    d03.setOnClickListener(new View.OnClickListener() { // from class: gy7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            q44 q44Var2;
                            byte b42 = b7;
                            q44 q44Var3 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b42) {
                                case 0:
                                    if (q44Var3 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var3);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    az7Var2.C0(q44Var3, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var3);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (q44Var3 instanceof l6b) {
                                        ((l6b) q44Var3).r(true);
                                    } else if (q44Var3 instanceof a69) {
                                        ((a69) q44Var3).r(true);
                                    } else if (q44Var3 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var3;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var3).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    q44Var3.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var3 != null) {
                                        PointF P0 = az7Var2.P0(q44Var3);
                                        if (q44Var3 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            q44Var2 = l6bVar;
                                        } else if (q44Var3 instanceof hob) {
                                            hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                            hobVar.setDelegate(az7Var2);
                                            hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            q44Var2 = hobVar;
                                        }
                                        az7Var2.A0(q44Var2);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(q44Var2);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(d03, que.o(-2, 44));
                }
                boolean z2 = q44Var instanceof vb8;
                if (vy7Var.indexOfChild(q44Var) != vy7Var.getChildCount() - 1 && !(q44Var instanceof a69)) {
                    TextView textView3 = new TextView(az7Var.getContext());
                    nrb.X(textView3, pqb.E8, tl5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(gl.o());
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(sc6.M0(2131747394, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: gy7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            q44 q44Var2;
                            byte b42 = b8;
                            q44 q44Var3 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b42) {
                                case 0:
                                    if (q44Var3 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var3);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    az7Var2.C0(q44Var3, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var3);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (q44Var3 instanceof l6b) {
                                        ((l6b) q44Var3).r(true);
                                    } else if (q44Var3 instanceof a69) {
                                        ((a69) q44Var3).r(true);
                                    } else if (q44Var3 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var3;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var3).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    q44Var3.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var3 != null) {
                                        PointF P0 = az7Var2.P0(q44Var3);
                                        if (q44Var3 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            q44Var2 = l6bVar;
                                        } else if (q44Var3 instanceof hob) {
                                            hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                            hobVar.setDelegate(az7Var2);
                                            hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            q44Var2 = hobVar;
                                        }
                                        az7Var2.A0(q44Var2);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(q44Var2);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, que.o(-2, 44));
                } else if (!(q44Var instanceof mc1) && !z2 && !z && !(q44Var instanceof zr9) && !(q44Var instanceof xe6) && !(q44Var instanceof tzc) && !(q44Var instanceof v76) && !(q44Var instanceof a69)) {
                    TextView textView4 = new TextView(az7Var.getContext());
                    nrb.X(textView4, pqb.E8, tl5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(gl.o());
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(sc6.M0(2131747390, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: gy7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            q44 q44Var2;
                            byte b42 = b9;
                            q44 q44Var3 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b42) {
                                case 0:
                                    if (q44Var3 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var3);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((hob) q44Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    az7Var2.C0(q44Var3, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var3, new qb7(az7Var2, q44Var3, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var3);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (q44Var3 instanceof l6b) {
                                        ((l6b) q44Var3).r(true);
                                    } else if (q44Var3 instanceof a69) {
                                        ((a69) q44Var3).r(true);
                                    } else if (q44Var3 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var3;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var3).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    q44Var3.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var3 != null) {
                                        PointF P0 = az7Var2.P0(q44Var3);
                                        if (q44Var3 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var3, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            q44Var2 = l6bVar;
                                        } else if (q44Var3 instanceof hob) {
                                            hob hobVar = new hob(az7Var2.getContext(), (hob) q44Var3, P0);
                                            hobVar.setDelegate(az7Var2);
                                            hobVar.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            q44Var2 = hobVar;
                                        }
                                        az7Var2.A0(q44Var2);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(q44Var2);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, que.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = pqb.i6;
                    int v0 = pqb.v0(i2, tl5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    nrb.R(childAt, pqb.a0(v0, i4, i5, i6, i3), null, nrb.M(i2), tl5Var);
                    i++;
                }
                az7Var.s1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
