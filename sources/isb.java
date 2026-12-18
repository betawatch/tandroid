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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class isb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;

    public /* synthetic */ isb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.l0(-1, false, true);
                break;
            case 1:
                qtbVar.l0(-1, false, true);
                break;
            case 2:
                if (!qtbVar.W1) {
                    qtbVar.L();
                    break;
                }
                break;
            case 3:
                aqb aqbVar = qtbVar.O1;
                if (aqbVar != null && !qtbVar.W1) {
                    aqbVar.Y = !aqbVar.Y;
                    ArrayList arrayList = aqbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((aqb) obj).Y = qtbVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(qtbVar.O1.y);
                    aqb aqbVar2 = qtbVar.O1;
                    boolean z2 = aqbVar2.o0 != null;
                    if (qtbVar.k0 == -1) {
                        pr5 pr5Var = qtbVar.o1;
                        if (aqbVar2.Y) {
                            M0 = on6.M0((!isEmpty || z2) ? 2131744113 : 2131743981, null);
                        } else {
                            M0 = on6.M0((!isEmpty || z2) ? 2131744112 : 2131743980, null);
                        }
                        boolean z3 = qtbVar.o1.c0;
                        if (pr5Var.getMeasuredWidth() < 0) {
                            pr5Var.K = M0;
                        } else {
                            jo joVar = pr5Var.L;
                            if (!on6.a0 && z3) {
                                z = true;
                            }
                            joVar.t(M0, z, true);
                        }
                        qtbVar.o1.x();
                    }
                    qtbVar.f0(qtbVar.O1.Y, true);
                    qtbVar.b1.b();
                    break;
                }
                break;
            case 4:
                boolean j = qtbVar.b1.j();
                qtbVar.b1.x(-9982, j);
                ((zu8) qtbVar.n1.c).a(!j, true);
                break;
            case 5:
                if (qtbVar.F0 != null && !qtbVar.W1) {
                    String B = qtbVar.B();
                    String E = qtbVar.E();
                    if (B != null && !B.equals(E)) {
                        wsb wsbVar = qtbVar.F0;
                        if (wsbVar != null && wsbVar.getCameraSession() != null) {
                            if (!qtbVar.F0.isFrontface() || qtbVar.F0.getCameraSession().hasFlashModes()) {
                                qtbVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = qtbVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    qtbVar.x2 = indexOf;
                                    ep7.e1().edit().putInt("frontflash", qtbVar.x2).apply();
                                }
                            }
                        }
                        qtbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                wsb wsbVar2 = qtbVar.F0;
                if (wsbVar2 != null && qtbVar.j0 == 0) {
                    wsbVar2.toggleDual();
                    qtbVar.J0.setValue(qtbVar.F0.isDual());
                    qtbVar.J0.setContentDescription(on6.M0(qtbVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    qtbVar.p1.f(true);
                    ep7.e1().edit().putInt("storydualhint", 2).apply();
                    if (qtbVar.q1.c0) {
                        ep7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    qtbVar.q1.f(true);
                    break;
                }
                break;
            case 7:
                if (qtbVar.j0 == 0 && !qtbVar.e2) {
                    wsb wsbVar3 = qtbVar.F0;
                    if (wsbVar3 != null && wsbVar3.isDual()) {
                        qtbVar.F0.toggleDual();
                    }
                    if (!qtbVar.M0.e && !qtbVar.E0.i()) {
                        qtbVar.E0.o(qtbVar.D0);
                        qtbVar.M0.setSelected(qtbVar.D0);
                        qtbVar.K0.a(new qo2(qtbVar.D0, false), true);
                        qtbVar.K0.setSelected(true);
                        wsb wsbVar4 = qtbVar.F0;
                        if (wsbVar4 != null) {
                            wsbVar4.recordHevc = !qtbVar.E0.i();
                        }
                        l25 l25Var = qtbVar.Q0;
                        if (l25Var != null) {
                            l25Var.setMultipleOnClick(qtbVar.E0.i());
                            qtbVar.Q0.setMaxCount(Math.min(10, po2.b() - qtbVar.E0.getFilledCount()));
                        }
                    }
                    qtbVar.M0.a(!r0.e, true);
                    qtbVar.m0(true);
                    break;
                }
                break;
            case 8:
                qtbVar.E0.o(null);
                qtbVar.E0.b();
                qtbVar.M0.setSelected((po2) null);
                wsb wsbVar5 = qtbVar.F0;
                if (wsbVar5 != null) {
                    wsbVar5.recordHevc = !qtbVar.E0.i();
                }
                qtbVar.M0.a(false, true);
                qtbVar.m0(true);
                l25 l25Var2 = qtbVar.Q0;
                if (l25Var2 != null) {
                    l25Var2.setMultipleOnClick(qtbVar.E0.i());
                    qtbVar.Q0.setMaxCount(Math.min(10, po2.b() - qtbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                qtbVar.k0();
                break;
            case 10:
                wsb wsbVar6 = qtbVar.F0;
                if (wsbVar6 != null && !qtbVar.W1 && !qtbVar.T1 && wsbVar6.isInited() && qtbVar.j0 == 0) {
                    qtbVar.F0.switchCamera();
                    qtbVar.S0.d(180.0f);
                    ep7.e1().edit().putBoolean("stories_camera", qtbVar.F0.isFrontface()).apply();
                    boolean q0 = qtbVar.q0();
                    hs4 hs4Var = qtbVar.s;
                    if (!q0) {
                        hs4Var.d();
                        break;
                    } else {
                        hs4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                qtbVar.k0();
                break;
            case 12:
                aqb aqbVar3 = qtbVar.O1;
                if (aqbVar3 != null) {
                    aqbVar3.f0 = true;
                    aqbVar3.e0 = qtbVar.Q1;
                    qtbVar.X();
                    aqb aqbVar4 = qtbVar.O1;
                    if (aqbVar4 != null && !aqbVar4.b0) {
                        cm.g3(new zrb(qtbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (qtbVar.w2) {
                    qtbVar.a0(true);
                    break;
                }
                break;
            default:
                qtb qtbVar2 = this.b;
                if (qtbVar2.O1 != null && qtbVar2.H2 == null && qtbVar2.m1 != null) {
                    ValueAnimator valueAnimator = qtbVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = qtbVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(qtbVar2.n.getWidth(), qtbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qtbVar2.m1.setAlpha(0.0f);
                        gtb gtbVar = qtbVar2.b1;
                        if (gtbVar != null) {
                            gtbVar.k0 = true;
                        }
                        vsb vsbVar = qtbVar2.z1;
                        if (vsbVar != null) {
                            vsbVar.m0 = true;
                        }
                        qtbVar2.n.draw(canvas);
                        gtb gtbVar2 = qtbVar2.b1;
                        if (gtbVar2 != null) {
                            gtbVar2.k0 = false;
                        }
                        vsb vsbVar2 = qtbVar2.z1;
                        if (vsbVar2 != null) {
                            vsbVar2.m0 = false;
                        }
                        qtbVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qtbVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        btb btbVar = new btb(qtbVar2, qtbVar2.b, z4, canvas, (qtbVar2.m1.getMeasuredWidth() / 2.0f) + f, (qtbVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        qtbVar2.H2 = btbVar;
                        btbVar.setOnTouchListener(new a72((byte) 23));
                        qtbVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qtbVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qtbVar2, b2));
                        qtbVar2.J2.addListener(new tsb(qtbVar2, (byte) 2));
                        qtbVar2.J2.setStartDelay(80L);
                        qtbVar2.J2.setDuration(z4 ? 320L : 450L);
                        qtbVar2.J2.setInterpolator(z4 ? i83.i : i83.h);
                        qtbVar2.J2.start();
                        qtbVar2.n.addView(qtbVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new zrb(qtbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
