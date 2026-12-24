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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cub implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ cub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svb svbVar2 = this.b;
                if (svbVar2.O1 != null && svbVar2.H2 == null && svbVar2.m1 != null) {
                    ValueAnimator valueAnimator = svbVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z = svbVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(svbVar2.n.getWidth(), svbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        svbVar2.m1.setAlpha(0.0f);
                        ivb ivbVar = svbVar2.b1;
                        if (ivbVar != null) {
                            ivbVar.k0 = true;
                        }
                        xub xubVar = svbVar2.z1;
                        if (xubVar != null) {
                            xubVar.m0 = true;
                        }
                        svbVar2.n.draw(canvas);
                        ivb ivbVar2 = svbVar2.b1;
                        if (ivbVar2 != null) {
                            ivbVar2.k0 = false;
                        }
                        xub xubVar2 = svbVar2.z1;
                        if (xubVar2 != null) {
                            xubVar2.m0 = false;
                        }
                        svbVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        svbVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        dvb dvbVar = new dvb(svbVar2, svbVar2.b, z, canvas, (svbVar2.m1.getMeasuredWidth() / 2.0f) + f, (svbVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        svbVar2.H2 = dvbVar;
                        dvbVar.setOnTouchListener(new x72((byte) 23));
                        svbVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        svbVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(svbVar2, b2));
                        svbVar2.J2.addListener(new uub(svbVar2, (byte) 2));
                        svbVar2.J2.setStartDelay(80L);
                        svbVar2.J2.setDuration(z ? 320L : 450L);
                        svbVar2.J2.setInterpolator(z ? m93.i : m93.h);
                        svbVar2.J2.start();
                        svbVar2.n.addView(svbVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new bub(svbVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                svbVar.l0(-1, false, true);
                break;
            case 2:
                svbVar.l0(-1, false, true);
                break;
            case 3:
                if (!svbVar.W1) {
                    svbVar.L();
                    break;
                }
                break;
            case 4:
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null && !svbVar.W1) {
                    bsbVar.Y = !bsbVar.Y;
                    ArrayList arrayList = bsbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((bsb) obj).Y = svbVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(svbVar.O1.y);
                    bsb bsbVar2 = svbVar.O1;
                    boolean z2 = bsbVar2.o0 != null;
                    if (svbVar.k0 == -1) {
                        ws5 ws5Var = svbVar.o1;
                        if (bsbVar2.Y) {
                            M0 = xo6.M0((!isEmpty || z2) ? 2131744039 : 2131743907, null);
                        } else {
                            M0 = xo6.M0((!isEmpty || z2) ? 2131744038 : 2131743906, null);
                        }
                        ws5Var.w(M0, svbVar.o1.c0);
                        svbVar.o1.y();
                    }
                    svbVar.f0(svbVar.O1.Y, true);
                    svbVar.b1.b();
                    break;
                }
                break;
            case 5:
                boolean j = svbVar.b1.j();
                svbVar.b1.x(-9982, j);
                ((mw8) svbVar.n1.c).a(!j, true);
                break;
            case 6:
                if (svbVar.F0 != null && !svbVar.W1) {
                    String B = svbVar.B();
                    String E = svbVar.E();
                    if (B != null && !B.equals(E)) {
                        yub yubVar = svbVar.F0;
                        if (yubVar != null && yubVar.getCameraSession() != null) {
                            if (!svbVar.F0.isFrontface() || svbVar.F0.getCameraSession().hasFlashModes()) {
                                svbVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = svbVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    svbVar.x2 = indexOf;
                                    pq7.f1().edit().putInt("frontflash", svbVar.x2).apply();
                                }
                            }
                        }
                        svbVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                yub yubVar2 = svbVar.F0;
                if (yubVar2 != null && svbVar.j0 == 0) {
                    yubVar2.toggleDual();
                    svbVar.J0.setValue(svbVar.F0.isDual());
                    svbVar.J0.setContentDescription(xo6.M0(svbVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    svbVar.p1.f(true);
                    pq7.f1().edit().putInt("storydualhint", 2).apply();
                    if (svbVar.q1.c0) {
                        pq7.f1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    svbVar.q1.f(true);
                    break;
                }
                break;
            case 8:
                if (svbVar.j0 == 0 && !svbVar.e2) {
                    yub yubVar3 = svbVar.F0;
                    if (yubVar3 != null && yubVar3.isDual()) {
                        svbVar.F0.toggleDual();
                    }
                    if (!svbVar.M0.e && !svbVar.E0.i()) {
                        svbVar.E0.o(svbVar.D0);
                        svbVar.M0.setSelected(svbVar.D0);
                        svbVar.K0.a(new sp2(svbVar.D0, false), true);
                        svbVar.K0.setSelected(true);
                        yub yubVar4 = svbVar.F0;
                        if (yubVar4 != null) {
                            yubVar4.recordHevc = !svbVar.E0.i();
                        }
                        p35 p35Var = svbVar.Q0;
                        if (p35Var != null) {
                            p35Var.setMultipleOnClick(svbVar.E0.i());
                            svbVar.Q0.setMaxCount(Math.min(10, rp2.b() - svbVar.E0.getFilledCount()));
                        }
                    }
                    svbVar.M0.a(!r0.e, true);
                    svbVar.m0(true);
                    break;
                }
                break;
            case 9:
                svbVar.E0.o(null);
                svbVar.E0.b();
                svbVar.M0.setSelected((rp2) null);
                yub yubVar5 = svbVar.F0;
                if (yubVar5 != null) {
                    yubVar5.recordHevc = !svbVar.E0.i();
                }
                svbVar.M0.a(false, true);
                svbVar.m0(true);
                p35 p35Var2 = svbVar.Q0;
                if (p35Var2 != null) {
                    p35Var2.setMultipleOnClick(svbVar.E0.i());
                    svbVar.Q0.setMaxCount(Math.min(10, rp2.b() - svbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                svbVar.k0();
                break;
            case 11:
                yub yubVar6 = svbVar.F0;
                if (yubVar6 != null && !svbVar.W1 && !svbVar.T1 && yubVar6.isInited() && svbVar.j0 == 0) {
                    svbVar.F0.switchCamera();
                    svbVar.S0.d(180.0f);
                    pq7.f1().edit().putBoolean("stories_camera", svbVar.F0.isFrontface()).apply();
                    boolean q0 = svbVar.q0();
                    nt4 nt4Var = svbVar.s;
                    if (!q0) {
                        nt4Var.d();
                        break;
                    } else {
                        nt4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                svbVar.k0();
                break;
            case 13:
                bsb bsbVar3 = svbVar.O1;
                if (bsbVar3 != null) {
                    bsbVar3.f0 = true;
                    bsbVar3.e0 = svbVar.Q1;
                    svbVar.X();
                    bsb bsbVar4 = svbVar.O1;
                    if (bsbVar4 != null && !bsbVar4.b0) {
                        cn.h3(new bub(svbVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (svbVar.w2) {
                    svbVar.a0(true);
                    break;
                }
                break;
        }
    }
}
