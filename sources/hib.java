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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ hib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjb xjbVar2 = this.b;
                if (xjbVar2.O1 != null && xjbVar2.H2 == null && xjbVar2.m1 != null) {
                    ValueAnimator valueAnimator = xjbVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z = xjbVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(xjbVar2.n.getWidth(), xjbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xjbVar2.m1.setAlpha(0.0f);
                        mjb mjbVar = xjbVar2.b1;
                        if (mjbVar != null) {
                            mjbVar.k0 = true;
                        }
                        bjb bjbVar = xjbVar2.z1;
                        if (bjbVar != null) {
                            bjbVar.m0 = true;
                        }
                        xjbVar2.n.draw(canvas);
                        mjb mjbVar2 = xjbVar2.b1;
                        if (mjbVar2 != null) {
                            mjbVar2.k0 = false;
                        }
                        bjb bjbVar2 = xjbVar2.z1;
                        if (bjbVar2 != null) {
                            bjbVar2.m0 = false;
                        }
                        xjbVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xjbVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hjb hjbVar = new hjb(xjbVar2, xjbVar2.b, z, canvas, (xjbVar2.m1.getMeasuredWidth() / 2.0f) + f, (xjbVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        xjbVar2.H2 = hjbVar;
                        hjbVar.setOnTouchListener(new q52((byte) 23));
                        xjbVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xjbVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(xjbVar2, b2));
                        xjbVar2.J2.addListener(new zib(xjbVar2, (byte) 2));
                        xjbVar2.J2.setStartDelay(80L);
                        xjbVar2.J2.setDuration(z ? 320L : 450L);
                        xjbVar2.J2.setInterpolator(z ? h63.i : h63.h);
                        xjbVar2.J2.start();
                        xjbVar2.n.addView(xjbVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new gib(xjbVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                xjbVar.l0(-1, false, true);
                break;
            case 2:
                xjbVar.l0(-1, false, true);
                break;
            case 3:
                if (!xjbVar.W1) {
                    xjbVar.L();
                    break;
                }
                break;
            case 4:
                kgb kgbVar = xjbVar.O1;
                if (kgbVar != null && !xjbVar.W1) {
                    kgbVar.Y = !kgbVar.Y;
                    ArrayList arrayList = kgbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((kgb) obj).Y = xjbVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(xjbVar.O1.y);
                    kgb kgbVar2 = xjbVar.O1;
                    boolean z2 = kgbVar2.o0 != null;
                    if (xjbVar.k0 == -1) {
                        ym5 ym5Var = xjbVar.o1;
                        if (kgbVar2.Y) {
                            M0 = ki6.M0((!isEmpty || z2) ? 2131744042 : 2131743910, null);
                        } else {
                            M0 = ki6.M0((!isEmpty || z2) ? 2131744041 : 2131743909, null);
                        }
                        ym5Var.w(M0, xjbVar.o1.c0);
                        xjbVar.o1.y();
                    }
                    xjbVar.f0(xjbVar.O1.Y, true);
                    xjbVar.b1.b();
                    break;
                }
                break;
            case 5:
                boolean j = xjbVar.b1.j();
                xjbVar.b1.x(-9982, j);
                ((xn8) xjbVar.n1.c).a(!j, true);
                break;
            case 6:
                if (xjbVar.F0 != null && !xjbVar.W1) {
                    String B = xjbVar.B();
                    String E = xjbVar.E();
                    if (B != null && !B.equals(E)) {
                        cjb cjbVar = xjbVar.F0;
                        if (cjbVar != null && cjbVar.getCameraSession() != null) {
                            if (!xjbVar.F0.isFrontface() || xjbVar.F0.getCameraSession().hasFlashModes()) {
                                xjbVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = xjbVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    xjbVar.x2 = indexOf;
                                    gj7.g1().edit().putInt("frontflash", xjbVar.x2).apply();
                                }
                            }
                        }
                        xjbVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                cjb cjbVar2 = xjbVar.F0;
                if (cjbVar2 != null && xjbVar.j0 == 0) {
                    cjbVar2.toggleDual();
                    xjbVar.J0.setValue(xjbVar.F0.isDual());
                    xjbVar.J0.setContentDescription(ki6.M0(xjbVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    xjbVar.p1.f(true);
                    gj7.g1().edit().putInt("storydualhint", 2).apply();
                    if (xjbVar.q1.c0) {
                        gj7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    xjbVar.q1.f(true);
                    break;
                }
                break;
            case 8:
                if (xjbVar.j0 == 0 && !xjbVar.e2) {
                    cjb cjbVar3 = xjbVar.F0;
                    if (cjbVar3 != null && cjbVar3.isDual()) {
                        xjbVar.F0.toggleDual();
                    }
                    if (!xjbVar.M0.e && !xjbVar.E0.i()) {
                        xjbVar.E0.o(xjbVar.D0);
                        xjbVar.M0.setSelected(xjbVar.D0);
                        xjbVar.K0.a(new vm2(xjbVar.D0, false), true);
                        xjbVar.K0.setSelected(true);
                        cjb cjbVar4 = xjbVar.F0;
                        if (cjbVar4 != null) {
                            cjbVar4.recordHevc = !xjbVar.E0.i();
                        }
                        jz4 jz4Var = xjbVar.Q0;
                        if (jz4Var != null) {
                            jz4Var.setMultipleOnClick(xjbVar.E0.i());
                            xjbVar.Q0.setMaxCount(Math.min(10, um2.b() - xjbVar.E0.getFilledCount()));
                        }
                    }
                    xjbVar.M0.a(!r0.e, true);
                    xjbVar.m0(true);
                    break;
                }
                break;
            case 9:
                xjbVar.E0.o(null);
                xjbVar.E0.b();
                xjbVar.M0.setSelected((um2) null);
                cjb cjbVar5 = xjbVar.F0;
                if (cjbVar5 != null) {
                    cjbVar5.recordHevc = !xjbVar.E0.i();
                }
                xjbVar.M0.a(false, true);
                xjbVar.m0(true);
                jz4 jz4Var2 = xjbVar.Q0;
                if (jz4Var2 != null) {
                    jz4Var2.setMultipleOnClick(xjbVar.E0.i());
                    xjbVar.Q0.setMaxCount(Math.min(10, um2.b() - xjbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                xjbVar.k0();
                break;
            case 11:
                cjb cjbVar6 = xjbVar.F0;
                if (cjbVar6 != null && !xjbVar.W1 && !xjbVar.T1 && cjbVar6.isInited() && xjbVar.j0 == 0) {
                    xjbVar.F0.switchCamera();
                    xjbVar.S0.d(180.0f);
                    gj7.g1().edit().putBoolean("stories_camera", xjbVar.F0.isFrontface()).apply();
                    boolean q0 = xjbVar.q0();
                    ip4 ip4Var = xjbVar.s;
                    if (!q0) {
                        ip4Var.d();
                        break;
                    } else {
                        ip4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                xjbVar.k0();
                break;
            case 13:
                kgb kgbVar3 = xjbVar.O1;
                if (kgbVar3 != null) {
                    kgbVar3.f0 = true;
                    kgbVar3.e0 = xjbVar.Q1;
                    xjbVar.X();
                    kgb kgbVar4 = xjbVar.O1;
                    if (kgbVar4 != null && !kgbVar4.b0) {
                        nm.i3(new gib(xjbVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (xjbVar.w2) {
                    xjbVar.a0(true);
                    break;
                }
                break;
        }
    }
}
