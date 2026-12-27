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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cub implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;

    public /* synthetic */ cub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.l0(-1, false, true);
                break;
            case 1:
                lvbVar.l0(-1, false, true);
                break;
            case 2:
                if (!lvbVar.W1) {
                    lvbVar.L();
                    break;
                }
                break;
            case 3:
                urb urbVar = lvbVar.O1;
                if (urbVar != null && !lvbVar.W1) {
                    urbVar.Y = !urbVar.Y;
                    ArrayList arrayList = urbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((urb) obj).Y = lvbVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(lvbVar.O1.y);
                    urb urbVar2 = lvbVar.O1;
                    boolean z = urbVar2.o0 != null;
                    if (lvbVar.k0 == -1) {
                        ns5 ns5Var = lvbVar.o1;
                        if (urbVar2.Y) {
                            M0 = qo6.M0((!isEmpty || z) ? 2131744042 : 2131743910, null);
                        } else {
                            M0 = qo6.M0((!isEmpty || z) ? 2131744041 : 2131743909, null);
                        }
                        ns5Var.w(M0, lvbVar.o1.c0);
                        lvbVar.o1.y();
                    }
                    lvbVar.f0(lvbVar.O1.Y, true);
                    lvbVar.b1.b();
                    break;
                }
                break;
            case 4:
                boolean j = lvbVar.b1.j();
                lvbVar.b1.x(-9982, j);
                ((hw8) lvbVar.n1.c).a(!j, true);
                break;
            case 5:
                if (lvbVar.F0 != null && !lvbVar.W1) {
                    String B = lvbVar.B();
                    String E = lvbVar.E();
                    if (B != null && !B.equals(E)) {
                        rub rubVar = lvbVar.F0;
                        if (rubVar != null && rubVar.getCameraSession() != null) {
                            if (!lvbVar.F0.isFrontface() || lvbVar.F0.getCameraSession().hasFlashModes()) {
                                lvbVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = lvbVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    lvbVar.x2 = indexOf;
                                    kq7.g1().edit().putInt("frontflash", lvbVar.x2).apply();
                                }
                            }
                        }
                        lvbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                rub rubVar2 = lvbVar.F0;
                if (rubVar2 != null && lvbVar.j0 == 0) {
                    rubVar2.toggleDual();
                    lvbVar.J0.setValue(lvbVar.F0.isDual());
                    lvbVar.J0.setContentDescription(qo6.M0(lvbVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    lvbVar.p1.f(true);
                    kq7.g1().edit().putInt("storydualhint", 2).apply();
                    if (lvbVar.q1.c0) {
                        kq7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    lvbVar.q1.f(true);
                    break;
                }
                break;
            case 7:
                if (lvbVar.j0 == 0 && !lvbVar.e2) {
                    rub rubVar3 = lvbVar.F0;
                    if (rubVar3 != null && rubVar3.isDual()) {
                        lvbVar.F0.toggleDual();
                    }
                    if (!lvbVar.M0.e && !lvbVar.E0.i()) {
                        lvbVar.E0.o(lvbVar.D0);
                        lvbVar.M0.setSelected(lvbVar.D0);
                        lvbVar.K0.a(new kp2(lvbVar.D0, false), true);
                        lvbVar.K0.setSelected(true);
                        rub rubVar4 = lvbVar.F0;
                        if (rubVar4 != null) {
                            rubVar4.recordHevc = !lvbVar.E0.i();
                        }
                        k35 k35Var = lvbVar.Q0;
                        if (k35Var != null) {
                            k35Var.setMultipleOnClick(lvbVar.E0.i());
                            lvbVar.Q0.setMaxCount(Math.min(10, jp2.b() - lvbVar.E0.getFilledCount()));
                        }
                    }
                    lvbVar.M0.a(!r0.e, true);
                    lvbVar.m0(true);
                    break;
                }
                break;
            case 8:
                lvbVar.E0.o(null);
                lvbVar.E0.b();
                lvbVar.M0.setSelected((jp2) null);
                rub rubVar5 = lvbVar.F0;
                if (rubVar5 != null) {
                    rubVar5.recordHevc = !lvbVar.E0.i();
                }
                lvbVar.M0.a(false, true);
                lvbVar.m0(true);
                k35 k35Var2 = lvbVar.Q0;
                if (k35Var2 != null) {
                    k35Var2.setMultipleOnClick(lvbVar.E0.i());
                    lvbVar.Q0.setMaxCount(Math.min(10, jp2.b() - lvbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                lvbVar.k0();
                break;
            case 10:
                rub rubVar6 = lvbVar.F0;
                if (rubVar6 != null && !lvbVar.W1 && !lvbVar.T1 && rubVar6.isInited() && lvbVar.j0 == 0) {
                    lvbVar.F0.switchCamera();
                    lvbVar.S0.d(180.0f);
                    kq7.g1().edit().putBoolean("stories_camera", lvbVar.F0.isFrontface()).apply();
                    boolean q0 = lvbVar.q0();
                    gt4 gt4Var = lvbVar.s;
                    if (!q0) {
                        gt4Var.d();
                        break;
                    } else {
                        gt4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                lvbVar.k0();
                break;
            case 12:
                urb urbVar3 = lvbVar.O1;
                if (urbVar3 != null) {
                    urbVar3.f0 = true;
                    urbVar3.e0 = lvbVar.Q1;
                    lvbVar.X();
                    urb urbVar4 = lvbVar.O1;
                    if (urbVar4 != null && !urbVar4.b0) {
                        an.i3(new utb(lvbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (lvbVar.w2) {
                    lvbVar.a0(true);
                    break;
                }
                break;
            default:
                lvb lvbVar2 = this.b;
                if (lvbVar2.O1 != null && lvbVar2.H2 == null && lvbVar2.m1 != null) {
                    ValueAnimator valueAnimator = lvbVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = lvbVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(lvbVar2.n.getWidth(), lvbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        lvbVar2.m1.setAlpha(0.0f);
                        bvb bvbVar = lvbVar2.b1;
                        if (bvbVar != null) {
                            bvbVar.k0 = true;
                        }
                        qub qubVar = lvbVar2.z1;
                        if (qubVar != null) {
                            qubVar.m0 = true;
                        }
                        lvbVar2.n.draw(canvas);
                        bvb bvbVar2 = lvbVar2.b1;
                        if (bvbVar2 != null) {
                            bvbVar2.k0 = false;
                        }
                        qub qubVar2 = lvbVar2.z1;
                        if (qubVar2 != null) {
                            qubVar2.m0 = false;
                        }
                        lvbVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        lvbVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        wub wubVar = new wub(lvbVar2, lvbVar2.b, z2, canvas, (lvbVar2.m1.getMeasuredWidth() / 2.0f) + f, (lvbVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        lvbVar2.H2 = wubVar;
                        wubVar.setOnTouchListener(new q72((byte) 23));
                        lvbVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        lvbVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(lvbVar2, b2));
                        lvbVar2.J2.addListener(new nub(lvbVar2, (byte) 2));
                        lvbVar2.J2.setStartDelay(80L);
                        lvbVar2.J2.setDuration(z2 ? 320L : 450L);
                        lvbVar2.J2.setInterpolator(z2 ? d93.i : d93.h);
                        lvbVar2.J2.start();
                        lvbVar2.n.addView(lvbVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new utb(lvbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
