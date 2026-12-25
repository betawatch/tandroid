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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class etb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ etb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uub uubVar2 = this.b;
                if (uubVar2.O1 != null && uubVar2.H2 == null && uubVar2.m1 != null) {
                    ValueAnimator valueAnimator = uubVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z = uubVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(uubVar2.n.getWidth(), uubVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uubVar2.m1.setAlpha(0.0f);
                        jub jubVar = uubVar2.b1;
                        if (jubVar != null) {
                            jubVar.k0 = true;
                        }
                        ytb ytbVar = uubVar2.z1;
                        if (ytbVar != null) {
                            ytbVar.m0 = true;
                        }
                        uubVar2.n.draw(canvas);
                        jub jubVar2 = uubVar2.b1;
                        if (jubVar2 != null) {
                            jubVar2.k0 = false;
                        }
                        ytb ytbVar2 = uubVar2.z1;
                        if (ytbVar2 != null) {
                            ytbVar2.m0 = false;
                        }
                        uubVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uubVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        eub eubVar = new eub(uubVar2, uubVar2.b, z, canvas, (uubVar2.m1.getMeasuredWidth() / 2.0f) + f, (uubVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        uubVar2.H2 = eubVar;
                        eubVar.setOnTouchListener(new v72((byte) 23));
                        uubVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uubVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(uubVar2, b2));
                        uubVar2.J2.addListener(new wtb(uubVar2, (byte) 2));
                        uubVar2.J2.setStartDelay(80L);
                        uubVar2.J2.setDuration(z ? 320L : 450L);
                        uubVar2.J2.setInterpolator(z ? k93.i : k93.h);
                        uubVar2.J2.start();
                        uubVar2.n.addView(uubVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new dtb(uubVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                uubVar.l0(-1, false, true);
                break;
            case 2:
                uubVar.l0(-1, false, true);
                break;
            case 3:
                if (!uubVar.W1) {
                    uubVar.L();
                    break;
                }
                break;
            case 4:
                crb crbVar = uubVar.O1;
                if (crbVar != null && !uubVar.W1) {
                    crbVar.Y = !crbVar.Y;
                    ArrayList arrayList = crbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((crb) obj).Y = uubVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(uubVar.O1.y);
                    crb crbVar2 = uubVar.O1;
                    boolean z2 = crbVar2.o0 != null;
                    if (uubVar.k0 == -1) {
                        ss5 ss5Var = uubVar.o1;
                        if (crbVar2.Y) {
                            M0 = uo6.M0((!isEmpty || z2) ? 2131744042 : 2131743910, null);
                        } else {
                            M0 = uo6.M0((!isEmpty || z2) ? 2131744041 : 2131743909, null);
                        }
                        ss5Var.w(M0, uubVar.o1.c0);
                        uubVar.o1.y();
                    }
                    uubVar.f0(uubVar.O1.Y, true);
                    uubVar.b1.b();
                    break;
                }
                break;
            case 5:
                boolean j = uubVar.b1.j();
                uubVar.b1.x(-9982, j);
                ((mv8) uubVar.n1.c).a(!j, true);
                break;
            case 6:
                if (uubVar.F0 != null && !uubVar.W1) {
                    String B = uubVar.B();
                    String E = uubVar.E();
                    if (B != null && !B.equals(E)) {
                        ztb ztbVar = uubVar.F0;
                        if (ztbVar != null && ztbVar.getCameraSession() != null) {
                            if (!uubVar.F0.isFrontface() || uubVar.F0.getCameraSession().hasFlashModes()) {
                                uubVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = uubVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    uubVar.x2 = indexOf;
                                    cq7.g1().edit().putInt("frontflash", uubVar.x2).apply();
                                }
                            }
                        }
                        uubVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                ztb ztbVar2 = uubVar.F0;
                if (ztbVar2 != null && uubVar.j0 == 0) {
                    ztbVar2.toggleDual();
                    uubVar.J0.setValue(uubVar.F0.isDual());
                    uubVar.J0.setContentDescription(uo6.M0(uubVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    uubVar.p1.f(true);
                    cq7.g1().edit().putInt("storydualhint", 2).apply();
                    if (uubVar.q1.c0) {
                        cq7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    uubVar.q1.f(true);
                    break;
                }
                break;
            case 8:
                if (uubVar.j0 == 0 && !uubVar.e2) {
                    ztb ztbVar3 = uubVar.F0;
                    if (ztbVar3 != null && ztbVar3.isDual()) {
                        uubVar.F0.toggleDual();
                    }
                    if (!uubVar.M0.e && !uubVar.E0.i()) {
                        uubVar.E0.o(uubVar.D0);
                        uubVar.M0.setSelected(uubVar.D0);
                        uubVar.K0.a(new qp2(uubVar.D0, false), true);
                        uubVar.K0.setSelected(true);
                        ztb ztbVar4 = uubVar.F0;
                        if (ztbVar4 != null) {
                            ztbVar4.recordHevc = !uubVar.E0.i();
                        }
                        n35 n35Var = uubVar.Q0;
                        if (n35Var != null) {
                            n35Var.setMultipleOnClick(uubVar.E0.i());
                            uubVar.Q0.setMaxCount(Math.min(10, pp2.b() - uubVar.E0.getFilledCount()));
                        }
                    }
                    uubVar.M0.a(!r0.e, true);
                    uubVar.m0(true);
                    break;
                }
                break;
            case 9:
                uubVar.E0.o(null);
                uubVar.E0.b();
                uubVar.M0.setSelected((pp2) null);
                ztb ztbVar5 = uubVar.F0;
                if (ztbVar5 != null) {
                    ztbVar5.recordHevc = !uubVar.E0.i();
                }
                uubVar.M0.a(false, true);
                uubVar.m0(true);
                n35 n35Var2 = uubVar.Q0;
                if (n35Var2 != null) {
                    n35Var2.setMultipleOnClick(uubVar.E0.i());
                    uubVar.Q0.setMaxCount(Math.min(10, pp2.b() - uubVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                uubVar.k0();
                break;
            case 11:
                ztb ztbVar6 = uubVar.F0;
                if (ztbVar6 != null && !uubVar.W1 && !uubVar.T1 && ztbVar6.isInited() && uubVar.j0 == 0) {
                    uubVar.F0.switchCamera();
                    uubVar.S0.d(180.0f);
                    cq7.g1().edit().putBoolean("stories_camera", uubVar.F0.isFrontface()).apply();
                    boolean q0 = uubVar.q0();
                    lt4 lt4Var = uubVar.s;
                    if (!q0) {
                        lt4Var.d();
                        break;
                    } else {
                        lt4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                uubVar.k0();
                break;
            case 13:
                crb crbVar3 = uubVar.O1;
                if (crbVar3 != null) {
                    crbVar3.f0 = true;
                    crbVar3.e0 = uubVar.Q1;
                    uubVar.X();
                    crb crbVar4 = uubVar.O1;
                    if (crbVar4 != null && !crbVar4.b0) {
                        cn.h3(new dtb(uubVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (uubVar.w2) {
                    uubVar.a0(true);
                    break;
                }
                break;
        }
    }
}
