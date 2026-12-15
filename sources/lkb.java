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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lkb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ lkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.l0(-1, false, true);
                break;
            case 1:
                ulbVar.l0(-1, false, true);
                break;
            case 2:
                if (!ulbVar.T1) {
                    ulbVar.L();
                    break;
                }
                break;
            case 3:
                dib dibVar = ulbVar.L1;
                if (dibVar != null && !ulbVar.T1) {
                    dibVar.Y = !dibVar.Y;
                    ArrayList arrayList = dibVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((dib) obj).Y = ulbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(ulbVar.L1.y);
                    dib dibVar2 = ulbVar.L1;
                    boolean z2 = dibVar2.o0 != null;
                    if (ulbVar.h0 == -1) {
                        um5 um5Var = ulbVar.l1;
                        if (dibVar2.Y) {
                            M0 = hi6.M0((!isEmpty || z2) ? 2131744149 : 2131744017, null);
                        } else {
                            M0 = hi6.M0((!isEmpty || z2) ? 2131744148 : 2131744016, null);
                        }
                        boolean z3 = ulbVar.l1.W;
                        if (um5Var.getMeasuredWidth() < 0) {
                            um5Var.H = M0;
                        } else {
                            io ioVar = um5Var.I;
                            if (!hi6.a0 && z3) {
                                z = true;
                            }
                            ioVar.t(M0, z, true);
                        }
                        ulbVar.l1.w();
                    }
                    ulbVar.f0(ulbVar.L1.Y, true);
                    ulbVar.Y0.b();
                    break;
                }
                break;
            case 4:
                boolean j = ulbVar.Y0.j();
                ulbVar.Y0.x(-9982, j);
                ((go8) ulbVar.k1.c).a(!j, true);
                break;
            case 5:
                if (ulbVar.C0 != null && !ulbVar.T1) {
                    String B = ulbVar.B();
                    String E = ulbVar.E();
                    if (B != null && !B.equals(E)) {
                        zkb zkbVar = ulbVar.C0;
                        if (zkbVar != null && zkbVar.getCameraSession() != null) {
                            if (!ulbVar.C0.isFrontface() || ulbVar.C0.getCameraSession().hasFlashModes()) {
                                ulbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = ulbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    ulbVar.u2 = indexOf;
                                    lj7.e1().edit().putInt("frontflash", ulbVar.u2).apply();
                                }
                            }
                        }
                        ulbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                zkb zkbVar2 = ulbVar.C0;
                if (zkbVar2 != null && ulbVar.g0 == 0) {
                    zkbVar2.toggleDual();
                    ulbVar.G0.setValue(ulbVar.C0.isDual());
                    ulbVar.G0.setContentDescription(hi6.M0(ulbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    ulbVar.m1.f(true);
                    lj7.e1().edit().putInt("storydualhint", 2).apply();
                    if (ulbVar.n1.W) {
                        lj7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    ulbVar.n1.f(true);
                    break;
                }
                break;
            case 7:
                if (ulbVar.g0 == 0 && !ulbVar.b2) {
                    zkb zkbVar3 = ulbVar.C0;
                    if (zkbVar3 != null && zkbVar3.isDual()) {
                        ulbVar.C0.toggleDual();
                    }
                    if (!ulbVar.J0.e && !ulbVar.B0.i()) {
                        ulbVar.B0.o(ulbVar.A0);
                        ulbVar.J0.setSelected(ulbVar.A0);
                        ulbVar.H0.a(new nn2(ulbVar.A0, false), true);
                        ulbVar.H0.setSelected(true);
                        zkb zkbVar4 = ulbVar.C0;
                        if (zkbVar4 != null) {
                            zkbVar4.recordHevc = !ulbVar.B0.i();
                        }
                        hy4 hy4Var = ulbVar.N0;
                        if (hy4Var != null) {
                            hy4Var.setMultipleOnClick(ulbVar.B0.i());
                            ulbVar.N0.setMaxCount(Math.min(10, mn2.b() - ulbVar.B0.getFilledCount()));
                        }
                    }
                    ulbVar.J0.a(!r0.e, true);
                    ulbVar.m0(true);
                    break;
                }
                break;
            case 8:
                ulbVar.B0.o(null);
                ulbVar.B0.b();
                ulbVar.J0.setSelected((mn2) null);
                zkb zkbVar5 = ulbVar.C0;
                if (zkbVar5 != null) {
                    zkbVar5.recordHevc = !ulbVar.B0.i();
                }
                ulbVar.J0.a(false, true);
                ulbVar.m0(true);
                hy4 hy4Var2 = ulbVar.N0;
                if (hy4Var2 != null) {
                    hy4Var2.setMultipleOnClick(ulbVar.B0.i());
                    ulbVar.N0.setMaxCount(Math.min(10, mn2.b() - ulbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                ulbVar.k0();
                break;
            case 10:
                zkb zkbVar6 = ulbVar.C0;
                if (zkbVar6 != null && !ulbVar.T1 && !ulbVar.Q1 && zkbVar6.isInited() && ulbVar.g0 == 0) {
                    ulbVar.C0.switchCamera();
                    ulbVar.P0.d(180.0f);
                    lj7.e1().edit().putBoolean("stories_camera", ulbVar.C0.isFrontface()).apply();
                    boolean q0 = ulbVar.q0();
                    oo4 oo4Var = ulbVar.s;
                    if (!q0) {
                        oo4Var.d();
                        break;
                    } else {
                        oo4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                ulbVar.k0();
                break;
            case 12:
                dib dibVar3 = ulbVar.L1;
                if (dibVar3 != null) {
                    dibVar3.f0 = true;
                    dibVar3.e0 = ulbVar.N1;
                    ulbVar.X();
                    dib dibVar4 = ulbVar.L1;
                    if (dibVar4 != null && !dibVar4.b0) {
                        bm.g3(new dkb(ulbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (ulbVar.t2) {
                    ulbVar.a0(true);
                    break;
                }
                break;
            default:
                ulb ulbVar2 = this.b;
                if (ulbVar2.L1 != null && ulbVar2.E2 == null && ulbVar2.j1 != null) {
                    ValueAnimator valueAnimator = ulbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = ulbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(ulbVar2.n.getWidth(), ulbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ulbVar2.j1.setAlpha(0.0f);
                        jlb jlbVar = ulbVar2.Y0;
                        if (jlbVar != null) {
                            jlbVar.h0 = true;
                        }
                        ykb ykbVar = ulbVar2.w1;
                        if (ykbVar != null) {
                            ykbVar.j0 = true;
                        }
                        ulbVar2.n.draw(canvas);
                        jlb jlbVar2 = ulbVar2.Y0;
                        if (jlbVar2 != null) {
                            jlbVar2.h0 = false;
                        }
                        ykb ykbVar2 = ulbVar2.w1;
                        if (ykbVar2 != null) {
                            ykbVar2.j0 = false;
                        }
                        ulbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ulbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        elb elbVar = new elb(ulbVar2, ulbVar2.b, z4, canvas, (ulbVar2.j1.getMeasuredWidth() / 2.0f) + f, (ulbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        ulbVar2.E2 = elbVar;
                        elbVar.setOnTouchListener(new y52((byte) 23));
                        ulbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ulbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ulbVar2, b2));
                        ulbVar2.G2.addListener(new wkb(ulbVar2, (byte) 2));
                        ulbVar2.G2.setStartDelay(80L);
                        ulbVar2.G2.setDuration(z4 ? 320L : 450L);
                        ulbVar2.G2.setInterpolator(z4 ? f73.i : f73.h);
                        ulbVar2.G2.start();
                        ulbVar2.n.addView(ulbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new dkb(ulbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
