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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class fdb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ fdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.l0(-1, false, true);
                break;
            case 1:
                nebVar.l0(-1, false, true);
                break;
            case 2:
                if (!nebVar.W1) {
                    nebVar.L();
                    break;
                }
                break;
            case 3:
                bbb bbbVar = nebVar.O1;
                if (bbbVar != null && !nebVar.W1) {
                    bbbVar.Y = !bbbVar.Y;
                    ArrayList arrayList = bbbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((bbb) obj).Y = nebVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(nebVar.O1.y);
                    bbb bbbVar2 = nebVar.O1;
                    boolean z = bbbVar2.o0 != null;
                    if (nebVar.k0 == -1) {
                        wj5 wj5Var = nebVar.o1;
                        if (bbbVar2.Y) {
                            M0 = rf6.M0((!isEmpty || z) ? 2131744006 : 2131743874, null);
                        } else {
                            M0 = rf6.M0((!isEmpty || z) ? 2131744005 : 2131743873, null);
                        }
                        wj5Var.w(M0, nebVar.o1.c0);
                        nebVar.o1.y();
                    }
                    nebVar.f0(nebVar.O1.Y, true);
                    nebVar.b1.b();
                    break;
                }
                break;
            case 4:
                boolean j = nebVar.b1.j();
                nebVar.b1.x(-9982, j);
                ((vk8) nebVar.n1.c).a(!j, true);
                break;
            case 5:
                if (nebVar.F0 != null && !nebVar.W1) {
                    String B = nebVar.B();
                    String E = nebVar.E();
                    if (B != null && !B.equals(E)) {
                        tdb tdbVar = nebVar.F0;
                        if (tdbVar != null && tdbVar.getCameraSession() != null) {
                            if (!nebVar.F0.isFrontface() || nebVar.F0.getCameraSession().hasFlashModes()) {
                                nebVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = nebVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    nebVar.x2 = indexOf;
                                    gg7.g1().edit().putInt("frontflash", nebVar.x2).apply();
                                }
                            }
                        }
                        nebVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                tdb tdbVar2 = nebVar.F0;
                if (tdbVar2 != null && nebVar.j0 == 0) {
                    tdbVar2.toggleDual();
                    nebVar.J0.setValue(nebVar.F0.isDual());
                    nebVar.J0.setContentDescription(rf6.M0(nebVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    nebVar.p1.f(true);
                    gg7.g1().edit().putInt("storydualhint", 2).apply();
                    if (nebVar.q1.c0) {
                        gg7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    nebVar.q1.f(true);
                    break;
                }
                break;
            case 7:
                if (nebVar.j0 == 0 && !nebVar.e2) {
                    tdb tdbVar3 = nebVar.F0;
                    if (tdbVar3 != null && tdbVar3.isDual()) {
                        nebVar.F0.toggleDual();
                    }
                    if (!nebVar.M0.e && !nebVar.E0.i()) {
                        nebVar.E0.o(nebVar.D0);
                        nebVar.M0.setSelected(nebVar.D0);
                        nebVar.K0.a(new jl2(nebVar.D0, false), true);
                        nebVar.K0.setSelected(true);
                        tdb tdbVar4 = nebVar.F0;
                        if (tdbVar4 != null) {
                            tdbVar4.recordHevc = !nebVar.E0.i();
                        }
                        uw4 uw4Var = nebVar.Q0;
                        if (uw4Var != null) {
                            uw4Var.setMultipleOnClick(nebVar.E0.i());
                            nebVar.Q0.setMaxCount(Math.min(10, il2.b() - nebVar.E0.getFilledCount()));
                        }
                    }
                    nebVar.M0.a(!r0.e, true);
                    nebVar.m0(true);
                    break;
                }
                break;
            case 8:
                nebVar.E0.o(null);
                nebVar.E0.b();
                nebVar.M0.setSelected((il2) null);
                tdb tdbVar5 = nebVar.F0;
                if (tdbVar5 != null) {
                    tdbVar5.recordHevc = !nebVar.E0.i();
                }
                nebVar.M0.a(false, true);
                nebVar.m0(true);
                uw4 uw4Var2 = nebVar.Q0;
                if (uw4Var2 != null) {
                    uw4Var2.setMultipleOnClick(nebVar.E0.i());
                    nebVar.Q0.setMaxCount(Math.min(10, il2.b() - nebVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                nebVar.k0();
                break;
            case 10:
                tdb tdbVar6 = nebVar.F0;
                if (tdbVar6 != null && !nebVar.W1 && !nebVar.T1 && tdbVar6.isInited() && nebVar.j0 == 0) {
                    nebVar.F0.switchCamera();
                    nebVar.S0.d(180.0f);
                    gg7.g1().edit().putBoolean("stories_camera", nebVar.F0.isFrontface()).apply();
                    boolean q0 = nebVar.q0();
                    xm4 xm4Var = nebVar.s;
                    if (!q0) {
                        xm4Var.d();
                        break;
                    } else {
                        xm4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                nebVar.k0();
                break;
            case 12:
                bbb bbbVar3 = nebVar.O1;
                if (bbbVar3 != null) {
                    bbbVar3.f0 = true;
                    bbbVar3.e0 = nebVar.Q1;
                    nebVar.X();
                    bbb bbbVar4 = nebVar.O1;
                    if (bbbVar4 != null && !bbbVar4.b0) {
                        pm.i3(new xcb(nebVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (nebVar.w2) {
                    nebVar.a0(true);
                    break;
                }
                break;
            default:
                neb nebVar2 = this.b;
                if (nebVar2.O1 != null && nebVar2.H2 == null && nebVar2.m1 != null) {
                    ValueAnimator valueAnimator = nebVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = nebVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(nebVar2.n.getWidth(), nebVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        nebVar2.m1.setAlpha(0.0f);
                        deb debVar = nebVar2.b1;
                        if (debVar != null) {
                            debVar.k0 = true;
                        }
                        sdb sdbVar = nebVar2.z1;
                        if (sdbVar != null) {
                            sdbVar.m0 = true;
                        }
                        nebVar2.n.draw(canvas);
                        deb debVar2 = nebVar2.b1;
                        if (debVar2 != null) {
                            debVar2.k0 = false;
                        }
                        sdb sdbVar2 = nebVar2.z1;
                        if (sdbVar2 != null) {
                            sdbVar2.m0 = false;
                        }
                        nebVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        nebVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ydb ydbVar = new ydb(nebVar2, nebVar2.b, z2, canvas, (nebVar2.m1.getMeasuredWidth() / 2.0f) + f, (nebVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        nebVar2.H2 = ydbVar;
                        ydbVar.setOnTouchListener(new n42((byte) 23));
                        nebVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        nebVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new fi1(nebVar2, b2));
                        nebVar2.J2.addListener(new qdb(nebVar2, (byte) 2));
                        nebVar2.J2.setStartDelay(80L);
                        nebVar2.J2.setDuration(z2 ? 320L : 450L);
                        nebVar2.J2.setInterpolator(z2 ? t43.i : t43.h);
                        nebVar2.J2.start();
                        nebVar2.n.addView(nebVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new xcb(nebVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
