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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ckb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;

    public /* synthetic */ ckb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlb rlbVar2 = this.b;
                if (rlbVar2.O1 != null && rlbVar2.H2 == null && rlbVar2.m1 != null) {
                    ValueAnimator valueAnimator = rlbVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z = rlbVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(rlbVar2.n.getWidth(), rlbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rlbVar2.m1.setAlpha(0.0f);
                        hlb hlbVar = rlbVar2.b1;
                        if (hlbVar != null) {
                            hlbVar.k0 = true;
                        }
                        wkb wkbVar = rlbVar2.z1;
                        if (wkbVar != null) {
                            wkbVar.m0 = true;
                        }
                        rlbVar2.n.draw(canvas);
                        hlb hlbVar2 = rlbVar2.b1;
                        if (hlbVar2 != null) {
                            hlbVar2.k0 = false;
                        }
                        wkb wkbVar2 = rlbVar2.z1;
                        if (wkbVar2 != null) {
                            wkbVar2.m0 = false;
                        }
                        rlbVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        rlbVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        clb clbVar = new clb(rlbVar2, rlbVar2.b, z, canvas, (rlbVar2.m1.getMeasuredWidth() / 2.0f) + f, (rlbVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        rlbVar2.H2 = clbVar;
                        clbVar.setOnTouchListener(new r52((byte) 23));
                        rlbVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        rlbVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(rlbVar2, b2));
                        rlbVar2.J2.addListener(new ukb(rlbVar2, (byte) 2));
                        rlbVar2.J2.setStartDelay(80L);
                        rlbVar2.J2.setDuration(z ? 320L : 450L);
                        rlbVar2.J2.setInterpolator(z ? i63.i : i63.h);
                        rlbVar2.J2.start();
                        rlbVar2.n.addView(rlbVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new bkb(rlbVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                rlbVar.l0(-1, false, true);
                break;
            case 2:
                rlbVar.l0(-1, false, true);
                break;
            case 3:
                if (!rlbVar.W1) {
                    rlbVar.L();
                    break;
                }
                break;
            case 4:
                fib fibVar = rlbVar.O1;
                if (fibVar != null && !rlbVar.W1) {
                    fibVar.Y = !fibVar.Y;
                    ArrayList arrayList = fibVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((fib) obj).Y = rlbVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(rlbVar.O1.y);
                    fib fibVar2 = rlbVar.O1;
                    boolean z2 = fibVar2.o0 != null;
                    if (rlbVar.k0 == -1) {
                        an5 an5Var = rlbVar.o1;
                        if (fibVar2.Y) {
                            M0 = fj6.M0((!isEmpty || z2) ? 2131744008 : 2131743876, null);
                        } else {
                            M0 = fj6.M0((!isEmpty || z2) ? 2131744007 : 2131743875, null);
                        }
                        an5Var.w(M0, rlbVar.o1.c0);
                        rlbVar.o1.y();
                    }
                    rlbVar.f0(rlbVar.O1.Y, true);
                    rlbVar.b1.b();
                    break;
                }
                break;
            case 5:
                boolean j = rlbVar.b1.j();
                rlbVar.b1.x(-9982, j);
                ((pp8) rlbVar.n1.c).a(!j, true);
                break;
            case 6:
                if (rlbVar.F0 != null && !rlbVar.W1) {
                    String B = rlbVar.B();
                    String E = rlbVar.E();
                    if (B != null && !B.equals(E)) {
                        xkb xkbVar = rlbVar.F0;
                        if (xkbVar != null && xkbVar.getCameraSession() != null) {
                            if (!rlbVar.F0.isFrontface() || rlbVar.F0.getCameraSession().hasFlashModes()) {
                                rlbVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = rlbVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    rlbVar.x2 = indexOf;
                                    mk7.g1().edit().putInt("frontflash", rlbVar.x2).apply();
                                }
                            }
                        }
                        rlbVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                xkb xkbVar2 = rlbVar.F0;
                if (xkbVar2 != null && rlbVar.j0 == 0) {
                    xkbVar2.toggleDual();
                    rlbVar.J0.setValue(rlbVar.F0.isDual());
                    rlbVar.J0.setContentDescription(fj6.M0(rlbVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    rlbVar.p1.f(true);
                    mk7.g1().edit().putInt("storydualhint", 2).apply();
                    if (rlbVar.q1.c0) {
                        mk7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    rlbVar.q1.f(true);
                    break;
                }
                break;
            case 8:
                if (rlbVar.j0 == 0 && !rlbVar.e2) {
                    xkb xkbVar3 = rlbVar.F0;
                    if (xkbVar3 != null && xkbVar3.isDual()) {
                        rlbVar.F0.toggleDual();
                    }
                    if (!rlbVar.M0.e && !rlbVar.E0.i()) {
                        rlbVar.E0.o(rlbVar.D0);
                        rlbVar.M0.setSelected(rlbVar.D0);
                        rlbVar.K0.a(new wm2(rlbVar.D0, false), true);
                        rlbVar.K0.setSelected(true);
                        xkb xkbVar4 = rlbVar.F0;
                        if (xkbVar4 != null) {
                            xkbVar4.recordHevc = !rlbVar.E0.i();
                        }
                        kz4 kz4Var = rlbVar.Q0;
                        if (kz4Var != null) {
                            kz4Var.setMultipleOnClick(rlbVar.E0.i());
                            rlbVar.Q0.setMaxCount(Math.min(10, vm2.b() - rlbVar.E0.getFilledCount()));
                        }
                    }
                    rlbVar.M0.a(!r0.e, true);
                    rlbVar.m0(true);
                    break;
                }
                break;
            case 9:
                rlbVar.E0.o(null);
                rlbVar.E0.b();
                rlbVar.M0.setSelected((vm2) null);
                xkb xkbVar5 = rlbVar.F0;
                if (xkbVar5 != null) {
                    xkbVar5.recordHevc = !rlbVar.E0.i();
                }
                rlbVar.M0.a(false, true);
                rlbVar.m0(true);
                kz4 kz4Var2 = rlbVar.Q0;
                if (kz4Var2 != null) {
                    kz4Var2.setMultipleOnClick(rlbVar.E0.i());
                    rlbVar.Q0.setMaxCount(Math.min(10, vm2.b() - rlbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                rlbVar.k0();
                break;
            case 11:
                xkb xkbVar6 = rlbVar.F0;
                if (xkbVar6 != null && !rlbVar.W1 && !rlbVar.T1 && xkbVar6.isInited() && rlbVar.j0 == 0) {
                    rlbVar.F0.switchCamera();
                    rlbVar.S0.d(180.0f);
                    mk7.g1().edit().putBoolean("stories_camera", rlbVar.F0.isFrontface()).apply();
                    boolean q0 = rlbVar.q0();
                    jp4 jp4Var = rlbVar.s;
                    if (!q0) {
                        jp4Var.d();
                        break;
                    } else {
                        jp4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                rlbVar.k0();
                break;
            case 13:
                fib fibVar3 = rlbVar.O1;
                if (fibVar3 != null) {
                    fibVar3.f0 = true;
                    fibVar3.e0 = rlbVar.Q1;
                    rlbVar.X();
                    fib fibVar4 = rlbVar.O1;
                    if (fibVar4 != null && !fibVar4.b0) {
                        nm.i3(new bkb(rlbVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (rlbVar.w2) {
                    rlbVar.a0(true);
                    break;
                }
                break;
        }
    }
}
