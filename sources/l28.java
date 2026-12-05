// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;
    public final /* synthetic */ j64 c;

    public /* synthetic */ l28(j38 j38Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = j38Var;
        this.c = j64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final j64 j64Var = this.c;
        final j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.D0(j64Var);
                break;
            default:
                e38 e38Var = j38Var.L0;
                u28 u28Var = j38Var.I1;
                xo5 xo5Var = j38Var.A1;
                LinearLayout linearLayout = new LinearLayout(j38Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = j64Var instanceof o87;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(j38Var.getContext());
                    jwb.X(textView, lvb.E8, xo5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(pl.o());
                    textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ag6.M0(2131747346, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: p28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b4 = b2;
                            j64 j64Var3 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b4) {
                                case 0:
                                    if (j64Var3 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var3);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    j38Var2.E0(j64Var3, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var3);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof dbb) {
                                        ((dbb) j64Var3).r(true);
                                    } else if (j64Var3 instanceof ka9) {
                                        ((ka9) j64Var3).r(true);
                                    } else if (j64Var3 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var3;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var3).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = j38Var2.R0(j64Var3);
                                        if (j64Var3 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            j64Var2 = dbbVar;
                                        } else if (j64Var3 instanceof dtb) {
                                            dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                            dtbVar.setDelegate(j38Var2);
                                            dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            j64Var2 = dtbVar;
                                        }
                                        j38Var2.C0(j64Var2);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(j64Var2);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, j0f.o(-2, 44));
                }
                final byte b4 = 3;
                if (j64Var instanceof dtb) {
                    TextView textView2 = new TextView(j38Var.getContext());
                    jwb.X(textView2, lvb.E8, xo5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(pl.o());
                    textView2.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!u28Var.c() || u28Var.d) && j38Var.r2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(ag6.M0(2131747344, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: p28
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                j64 j64Var2;
                                byte b42 = b5;
                                j64 j64Var3 = j64Var;
                                j38 j38Var2 = j38Var;
                                switch (b42) {
                                    case 0:
                                        if (j64Var3 instanceof gw9) {
                                            rib ribVar = ((fib) j38Var2).y2.d1;
                                            if (ribVar != null) {
                                                ribVar.B();
                                            }
                                        } else {
                                            j38Var2.D0(j64Var3);
                                        }
                                        n8 n8Var = j38Var2.B1;
                                        if (n8Var != null && n8Var.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                        }
                                        n8 n8Var2 = j38Var2.B1;
                                        if (n8Var2 != null && n8Var2.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        j38Var2.E0(j64Var3, true);
                                        j38Var2.q0();
                                        n8 n8Var3 = j38Var2.B1;
                                        if (n8Var3 != null && n8Var3.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        j38Var2.E0(null, true);
                                        j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                        n8 n8Var4 = j38Var2.B1;
                                        if (n8Var4 != null && n8Var4.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        j38Var2.E0(null, true);
                                        j38Var2.L0((bb6) j64Var3);
                                        n8 n8Var5 = j38Var2.B1;
                                        if (n8Var5 != null && n8Var5.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (j64Var3 instanceof dbb) {
                                            ((dbb) j64Var3).r(true);
                                        } else if (j64Var3 instanceof ka9) {
                                            ((ka9) j64Var3).r(true);
                                        } else if (j64Var3 instanceof gw9) {
                                            gw9 gw9Var = (gw9) j64Var3;
                                            gw9Var.t0 = !gw9Var.t0;
                                            gw9Var.invalidate();
                                        } else {
                                            ((eg8) j64Var3).r(true);
                                        }
                                        n8 n8Var6 = j38Var2.B1;
                                        if (n8Var6 != null && n8Var6.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        j64Var3.bringToFront();
                                        n8 n8Var7 = j38Var2.B1;
                                        if (n8Var7 != null && n8Var7.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        e38 e38Var2 = j38Var2.L0;
                                        if (j64Var3 != null) {
                                            PointF R0 = j38Var2.R0(j64Var3);
                                            if (j64Var3 instanceof dbb) {
                                                j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                                dbbVar.setDelegate(j38Var2);
                                                e38Var2.addView(dbbVar);
                                                j38Var2.e0();
                                                j64Var2 = dbbVar;
                                            } else if (j64Var3 instanceof dtb) {
                                                dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                                dtbVar.setDelegate(j38Var2);
                                                dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                                e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                                j38Var2.e0();
                                                j64Var2 = dtbVar;
                                            }
                                            j38Var2.C0(j64Var2);
                                            j38Var2.E0(null, true);
                                            j38Var2.c0(j64Var2);
                                        }
                                        n8 n8Var8 = j38Var2.B1;
                                        if (n8Var8 != null && n8Var8.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(ag6.M0(2131747109, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: p28
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                j64 j64Var2;
                                byte b42 = b3;
                                j64 j64Var3 = j64Var;
                                j38 j38Var2 = j38Var;
                                switch (b42) {
                                    case 0:
                                        if (j64Var3 instanceof gw9) {
                                            rib ribVar = ((fib) j38Var2).y2.d1;
                                            if (ribVar != null) {
                                                ribVar.B();
                                            }
                                        } else {
                                            j38Var2.D0(j64Var3);
                                        }
                                        n8 n8Var = j38Var2.B1;
                                        if (n8Var != null && n8Var.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                        }
                                        n8 n8Var2 = j38Var2.B1;
                                        if (n8Var2 != null && n8Var2.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        j38Var2.E0(j64Var3, true);
                                        j38Var2.q0();
                                        n8 n8Var3 = j38Var2.B1;
                                        if (n8Var3 != null && n8Var3.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        j38Var2.E0(null, true);
                                        j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                        n8 n8Var4 = j38Var2.B1;
                                        if (n8Var4 != null && n8Var4.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        j38Var2.E0(null, true);
                                        j38Var2.L0((bb6) j64Var3);
                                        n8 n8Var5 = j38Var2.B1;
                                        if (n8Var5 != null && n8Var5.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (j64Var3 instanceof dbb) {
                                            ((dbb) j64Var3).r(true);
                                        } else if (j64Var3 instanceof ka9) {
                                            ((ka9) j64Var3).r(true);
                                        } else if (j64Var3 instanceof gw9) {
                                            gw9 gw9Var = (gw9) j64Var3;
                                            gw9Var.t0 = !gw9Var.t0;
                                            gw9Var.invalidate();
                                        } else {
                                            ((eg8) j64Var3).r(true);
                                        }
                                        n8 n8Var6 = j38Var2.B1;
                                        if (n8Var6 != null && n8Var6.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        j64Var3.bringToFront();
                                        n8 n8Var7 = j38Var2.B1;
                                        if (n8Var7 != null && n8Var7.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        e38 e38Var2 = j38Var2.L0;
                                        if (j64Var3 != null) {
                                            PointF R0 = j38Var2.R0(j64Var3);
                                            if (j64Var3 instanceof dbb) {
                                                j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                                dbbVar.setDelegate(j38Var2);
                                                e38Var2.addView(dbbVar);
                                                j38Var2.e0();
                                                j64Var2 = dbbVar;
                                            } else if (j64Var3 instanceof dtb) {
                                                dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                                dtbVar.setDelegate(j38Var2);
                                                dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                                e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                                j38Var2.e0();
                                                j64Var2 = dtbVar;
                                            }
                                            j38Var2.C0(j64Var2);
                                            j38Var2.E0(null, true);
                                            j38Var2.c0(j64Var2);
                                        }
                                        n8 n8Var8 = j38Var2.B1;
                                        if (n8Var8 != null && n8Var8.isShowing()) {
                                            j38Var2.B1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, j0f.o(-2, 44));
                } else if (j64Var instanceof fi6) {
                    TextView f0 = j38Var.f0(1, ag6.M0(2131747344, null));
                    f0.setOnClickListener(new View.OnClickListener() { // from class: p28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b4;
                            j64 j64Var3 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var3);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    j38Var2.E0(j64Var3, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var3);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof dbb) {
                                        ((dbb) j64Var3).r(true);
                                    } else if (j64Var3 instanceof ka9) {
                                        ((ka9) j64Var3).r(true);
                                    } else if (j64Var3 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var3;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var3).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = j38Var2.R0(j64Var3);
                                        if (j64Var3 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            j64Var2 = dbbVar;
                                        } else if (j64Var3 instanceof dtb) {
                                            dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                            dtbVar.setDelegate(j38Var2);
                                            dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            j64Var2 = dtbVar;
                                        }
                                        j38Var2.C0(j64Var2);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(j64Var2);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f0, j0f.o(-2, 44));
                } else if (j64Var instanceof bb6) {
                    TextView f02 = j38Var.f0(1, ag6.M0(2131747344, null));
                    final byte b6 = 4;
                    f02.setOnClickListener(new View.OnClickListener() { // from class: p28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b6;
                            j64 j64Var3 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var3);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    j38Var2.E0(j64Var3, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var3);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof dbb) {
                                        ((dbb) j64Var3).r(true);
                                    } else if (j64Var3 instanceof ka9) {
                                        ((ka9) j64Var3).r(true);
                                    } else if (j64Var3 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var3;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var3).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = j38Var2.R0(j64Var3);
                                        if (j64Var3 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            j64Var2 = dbbVar;
                                        } else if (j64Var3 instanceof dtb) {
                                            dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                            dtbVar.setDelegate(j38Var2);
                                            dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            j64Var2 = dtbVar;
                                        }
                                        j38Var2.C0(j64Var2);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(j64Var2);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f02, j0f.o(-2, 44));
                }
                if ((j64Var instanceof dbb) || (j64Var instanceof gw9) || (j64Var instanceof eg8) || (j64Var instanceof ka9)) {
                    TextView f03 = j38Var.f0(4, ag6.M0(2131750642, null));
                    final byte b7 = 5;
                    f03.setOnClickListener(new View.OnClickListener() { // from class: p28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b7;
                            j64 j64Var3 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var3);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    j38Var2.E0(j64Var3, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var3);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof dbb) {
                                        ((dbb) j64Var3).r(true);
                                    } else if (j64Var3 instanceof ka9) {
                                        ((ka9) j64Var3).r(true);
                                    } else if (j64Var3 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var3;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var3).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = j38Var2.R0(j64Var3);
                                        if (j64Var3 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            j64Var2 = dbbVar;
                                        } else if (j64Var3 instanceof dtb) {
                                            dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                            dtbVar.setDelegate(j38Var2);
                                            dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            j64Var2 = dtbVar;
                                        }
                                        j38Var2.C0(j64Var2);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(j64Var2);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(f03, j0f.o(-2, 44));
                }
                boolean z2 = j64Var instanceof eg8;
                if (e38Var.indexOfChild(j64Var) != e38Var.getChildCount() - 1 && !(j64Var instanceof ka9)) {
                    TextView textView3 = new TextView(j38Var.getContext());
                    jwb.X(textView3, lvb.E8, xo5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(pl.o());
                    textView3.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ag6.M0(2131747349, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: p28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b8;
                            j64 j64Var3 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var3);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    j38Var2.E0(j64Var3, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var3);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof dbb) {
                                        ((dbb) j64Var3).r(true);
                                    } else if (j64Var3 instanceof ka9) {
                                        ((ka9) j64Var3).r(true);
                                    } else if (j64Var3 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var3;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var3).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = j38Var2.R0(j64Var3);
                                        if (j64Var3 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            j64Var2 = dbbVar;
                                        } else if (j64Var3 instanceof dtb) {
                                            dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                            dtbVar.setDelegate(j38Var2);
                                            dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            j64Var2 = dtbVar;
                                        }
                                        j38Var2.C0(j64Var2);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(j64Var2);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, j0f.o(-2, 44));
                } else if (!(j64Var instanceof ld1) && !z2 && !z && !(j64Var instanceof gw9) && !(j64Var instanceof fi6) && !(j64Var instanceof b5d) && !(j64Var instanceof bb6) && !(j64Var instanceof ka9)) {
                    TextView textView4 = new TextView(j38Var.getContext());
                    jwb.X(textView4, lvb.E8, xo5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(pl.o());
                    textView4.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ag6.M0(2131747345, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: p28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            j64 j64Var2;
                            byte b42 = b9;
                            j64 j64Var3 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b42) {
                                case 0:
                                    if (j64Var3 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var3);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((dtb) j64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    j38Var2.E0(j64Var3, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var3, new xe7(j38Var2, j64Var3, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var3);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (j64Var3 instanceof dbb) {
                                        ((dbb) j64Var3).r(true);
                                    } else if (j64Var3 instanceof ka9) {
                                        ((ka9) j64Var3).r(true);
                                    } else if (j64Var3 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var3;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var3).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    j64Var3.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var3 != null) {
                                        PointF R0 = j38Var2.R0(j64Var3);
                                        if (j64Var3 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var3, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            j64Var2 = dbbVar;
                                        } else if (j64Var3 instanceof dtb) {
                                            dtb dtbVar = new dtb(j38Var2.getContext(), (dtb) j64Var3, R0);
                                            dtbVar.setDelegate(j38Var2);
                                            dtbVar.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            j64Var2 = dtbVar;
                                        }
                                        j38Var2.C0(j64Var2);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(j64Var2);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, j0f.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = lvb.i6;
                    int v0 = lvb.v0(i2, xo5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    jwb.R(childAt, lvb.a0(v0, i4, i5, i6, i3), null, jwb.M(i2), xo5Var);
                    i++;
                }
                j38Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
