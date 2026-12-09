// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ qib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkb gkbVar2 = this.b;
                if (gkbVar2.L1 != null && gkbVar2.E2 == null && gkbVar2.j1 != null) {
                    ValueAnimator valueAnimator = gkbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = gkbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(gkbVar2.n.getWidth(), gkbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        gkbVar2.j1.setAlpha(0.0f);
                        vjb vjbVar = gkbVar2.Y0;
                        if (vjbVar != null) {
                            vjbVar.h0 = true;
                        }
                        kjb kjbVar = gkbVar2.w1;
                        if (kjbVar != null) {
                            kjbVar.i0 = true;
                        }
                        gkbVar2.n.draw(canvas);
                        vjb vjbVar2 = gkbVar2.Y0;
                        if (vjbVar2 != null) {
                            vjbVar2.h0 = false;
                        }
                        kjb kjbVar2 = gkbVar2.w1;
                        if (kjbVar2 != null) {
                            kjbVar2.i0 = false;
                        }
                        gkbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        gkbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        qjb qjbVar = new qjb(gkbVar2, gkbVar2.b, z2, canvas, (gkbVar2.j1.getMeasuredWidth() / 2.0f) + f, (gkbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        gkbVar2.E2 = qjbVar;
                        qjbVar.setOnTouchListener(new m12((byte) 27));
                        gkbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        gkbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new si1(gkbVar2, b2));
                        gkbVar2.G2.addListener(new ijb(gkbVar2, (byte) 2));
                        gkbVar2.G2.setStartDelay(80L);
                        gkbVar2.G2.setDuration(z2 ? 320L : 450L);
                        gkbVar2.G2.setInterpolator(z2 ? t63.i : t63.h);
                        gkbVar2.G2.start();
                        gkbVar2.n.addView(gkbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new pib(gkbVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                gkbVar.l0(-1, false, true);
                break;
            case 2:
                gkbVar.l0(-1, false, true);
                break;
            case 3:
                if (!gkbVar.T1) {
                    gkbVar.L();
                    break;
                }
                break;
            case 4:
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null && !gkbVar.T1) {
                    pgbVar.Y = !pgbVar.Y;
                    ArrayList arrayList = pgbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((pgb) obj).Y = gkbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(gkbVar.L1.y);
                    pgb pgbVar2 = gkbVar.L1;
                    boolean z3 = pgbVar2.o0 != null;
                    if (gkbVar.h0 == -1) {
                        yl5 yl5Var = gkbVar.l1;
                        if (pgbVar2.Y) {
                            M0 = kh6.M0((!isEmpty || z3) ? 2131744179 : 2131744047, null);
                        } else {
                            M0 = kh6.M0((!isEmpty || z3) ? 2131744178 : 2131744046, null);
                        }
                        boolean z4 = gkbVar.l1.W;
                        if (yl5Var.getMeasuredWidth() < 0) {
                            yl5Var.H = M0;
                        } else {
                            ho hoVar = yl5Var.I;
                            if (!kh6.a0 && z4) {
                                z = true;
                            }
                            hoVar.t(M0, z, true);
                        }
                        gkbVar.l1.w();
                    }
                    gkbVar.f0(gkbVar.L1.Y, true);
                    gkbVar.Y0.b();
                    break;
                }
                break;
            case 5:
                boolean j = gkbVar.Y0.j();
                gkbVar.Y0.x(-9982, j);
                ((nn8) gkbVar.k1.c).a(!j, true);
                break;
            case 6:
                if (gkbVar.C0 != null && !gkbVar.T1) {
                    String B = gkbVar.B();
                    String E = gkbVar.E();
                    if (B != null && !B.equals(E)) {
                        ljb ljbVar = gkbVar.C0;
                        if (ljbVar != null && ljbVar.getCameraSession() != null) {
                            if (!gkbVar.C0.isFrontface() || gkbVar.C0.getCameraSession().hasFlashModes()) {
                                gkbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = gkbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    gkbVar.u2 = indexOf;
                                    xi7.e1().edit().putInt("frontflash", gkbVar.u2).apply();
                                }
                            }
                        }
                        gkbVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                ljb ljbVar2 = gkbVar.C0;
                if (ljbVar2 != null && gkbVar.g0 == 0) {
                    ljbVar2.toggleDual();
                    gkbVar.G0.setValue(gkbVar.C0.isDual());
                    gkbVar.G0.setContentDescription(kh6.M0(gkbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    gkbVar.m1.f(true);
                    xi7.e1().edit().putInt("storydualhint", 2).apply();
                    if (gkbVar.n1.W) {
                        xi7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    gkbVar.n1.f(true);
                    break;
                }
                break;
            case 8:
                if (gkbVar.g0 == 0 && !gkbVar.b2) {
                    ljb ljbVar3 = gkbVar.C0;
                    if (ljbVar3 != null && ljbVar3.isDual()) {
                        gkbVar.C0.toggleDual();
                    }
                    if (!gkbVar.J0.e && !gkbVar.B0.i()) {
                        gkbVar.B0.o(gkbVar.A0);
                        gkbVar.J0.setSelected(gkbVar.A0);
                        gkbVar.H0.a(new bn2(gkbVar.A0, false), true);
                        gkbVar.H0.setSelected(true);
                        ljb ljbVar4 = gkbVar.C0;
                        if (ljbVar4 != null) {
                            ljbVar4.recordHevc = !gkbVar.B0.i();
                        }
                        tx4 tx4Var = gkbVar.N0;
                        if (tx4Var != null) {
                            tx4Var.setMultipleOnClick(gkbVar.B0.i());
                            gkbVar.N0.setMaxCount(Math.min(10, an2.b() - gkbVar.B0.getFilledCount()));
                        }
                    }
                    gkbVar.J0.a(!r0.e, true);
                    gkbVar.m0(true);
                    break;
                }
                break;
            case 9:
                gkbVar.B0.o(null);
                gkbVar.B0.b();
                gkbVar.J0.setSelected((an2) null);
                ljb ljbVar5 = gkbVar.C0;
                if (ljbVar5 != null) {
                    ljbVar5.recordHevc = !gkbVar.B0.i();
                }
                gkbVar.J0.a(false, true);
                gkbVar.m0(true);
                tx4 tx4Var2 = gkbVar.N0;
                if (tx4Var2 != null) {
                    tx4Var2.setMultipleOnClick(gkbVar.B0.i());
                    gkbVar.N0.setMaxCount(Math.min(10, an2.b() - gkbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                gkbVar.k0();
                break;
            case 11:
                ljb ljbVar6 = gkbVar.C0;
                if (ljbVar6 != null && !gkbVar.T1 && !gkbVar.Q1 && ljbVar6.isInited() && gkbVar.g0 == 0) {
                    gkbVar.C0.switchCamera();
                    gkbVar.P0.d(180.0f);
                    xi7.e1().edit().putBoolean("stories_camera", gkbVar.C0.isFrontface()).apply();
                    boolean q0 = gkbVar.q0();
                    zn4 zn4Var = gkbVar.s;
                    if (!q0) {
                        zn4Var.d();
                        break;
                    } else {
                        zn4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                gkbVar.k0();
                break;
            case 13:
                pgb pgbVar3 = gkbVar.L1;
                if (pgbVar3 != null) {
                    pgbVar3.f0 = true;
                    pgbVar3.e0 = gkbVar.N1;
                    gkbVar.X();
                    pgb pgbVar4 = gkbVar.L1;
                    if (pgbVar4 != null && !pgbVar4.b0) {
                        bm.g3(new pib(gkbVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (gkbVar.t2) {
                    gkbVar.a0(true);
                    break;
                }
                break;
        }
    }
}
