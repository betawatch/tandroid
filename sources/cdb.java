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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cdb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ cdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                seb sebVar2 = this.b;
                if (sebVar2.L1 != null && sebVar2.E2 == null && sebVar2.j1 != null) {
                    ValueAnimator valueAnimator = sebVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = sebVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(sebVar2.n.getWidth(), sebVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sebVar2.j1.setAlpha(0.0f);
                        heb hebVar = sebVar2.Y0;
                        if (hebVar != null) {
                            hebVar.h0 = true;
                        }
                        wdb wdbVar = sebVar2.w1;
                        if (wdbVar != null) {
                            wdbVar.y0 = true;
                        }
                        sebVar2.n.draw(canvas);
                        heb hebVar2 = sebVar2.Y0;
                        if (hebVar2 != null) {
                            hebVar2.h0 = false;
                        }
                        wdb wdbVar2 = sebVar2.w1;
                        if (wdbVar2 != null) {
                            wdbVar2.y0 = false;
                        }
                        sebVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sebVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ceb cebVar = new ceb(sebVar2, sebVar2.b, z2, canvas, (sebVar2.j1.getMeasuredWidth() / 2.0f) + f, (sebVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        sebVar2.E2 = cebVar;
                        cebVar.setOnTouchListener(new a12((byte) 27));
                        sebVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sebVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(sebVar2, b2));
                        sebVar2.G2.addListener(new udb(sebVar2, (byte) 2));
                        sebVar2.G2.setStartDelay(80L);
                        sebVar2.G2.setDuration(z2 ? 320L : 450L);
                        sebVar2.G2.setInterpolator(z2 ? r53.i : r53.h);
                        sebVar2.G2.start();
                        sebVar2.n.addView(sebVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new bdb(sebVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                sebVar.l0(-1, false, true);
                break;
            case 2:
                sebVar.l0(-1, false, true);
                break;
            case 3:
                if (!sebVar.T1) {
                    sebVar.L();
                    break;
                }
                break;
            case 4:
                zab zabVar = sebVar.L1;
                if (zabVar != null && !sebVar.T1) {
                    zabVar.Y = !zabVar.Y;
                    ArrayList arrayList = zabVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((zab) obj).Y = sebVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(sebVar.L1.y);
                    zab zabVar2 = sebVar.L1;
                    boolean z3 = zabVar2.o0 != null;
                    if (sebVar.h0 == -1) {
                        ei5 ei5Var = sebVar.l1;
                        if (zabVar2.Y) {
                            M0 = nd6.M0((!isEmpty || z3) ? 2131744214 : 2131744082, null);
                        } else {
                            M0 = nd6.M0((!isEmpty || z3) ? 2131744213 : 2131744081, null);
                        }
                        boolean z4 = sebVar.l1.W;
                        if (ei5Var.getMeasuredWidth() < 0) {
                            ei5Var.H = M0;
                        } else {
                            io ioVar = ei5Var.I;
                            if (!nd6.a0 && z4) {
                                z = true;
                            }
                            ioVar.t(M0, z, true);
                        }
                        sebVar.l1.w();
                    }
                    sebVar.f0(sebVar.L1.Y, true);
                    sebVar.Y0.b();
                    break;
                }
                break;
            case 5:
                boolean j = sebVar.Y0.j();
                sebVar.Y0.x(-9982, j);
                ((xh8) sebVar.k1.c).a(!j, true);
                break;
            case 6:
                if (sebVar.C0 != null && !sebVar.T1) {
                    String B = sebVar.B();
                    String E = sebVar.E();
                    if (B != null && !B.equals(E)) {
                        xdb xdbVar = sebVar.C0;
                        if (xdbVar != null && xdbVar.getCameraSession() != null) {
                            if (!sebVar.C0.isFrontface() || sebVar.C0.getCameraSession().hasFlashModes()) {
                                sebVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = sebVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    sebVar.u2 = indexOf;
                                    ye7.f1().edit().putInt("frontflash", sebVar.u2).apply();
                                }
                            }
                        }
                        sebVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                xdb xdbVar2 = sebVar.C0;
                if (xdbVar2 != null && sebVar.g0 == 0) {
                    xdbVar2.toggleDual();
                    sebVar.G0.setValue(sebVar.C0.isDual());
                    sebVar.G0.setContentDescription(nd6.M0(sebVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    sebVar.m1.f(true);
                    ye7.f1().edit().putInt("storydualhint", 2).apply();
                    if (sebVar.n1.W) {
                        ye7.f1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    sebVar.n1.f(true);
                    break;
                }
                break;
            case 8:
                if (sebVar.g0 == 0 && !sebVar.b2) {
                    xdb xdbVar3 = sebVar.C0;
                    if (xdbVar3 != null && xdbVar3.isDual()) {
                        sebVar.C0.toggleDual();
                    }
                    if (!sebVar.J0.e && !sebVar.B0.i()) {
                        sebVar.B0.o(sebVar.A0);
                        sebVar.J0.setSelected(sebVar.A0);
                        sebVar.H0.a(new im2(sebVar.A0, false), true);
                        sebVar.H0.setSelected(true);
                        xdb xdbVar4 = sebVar.C0;
                        if (xdbVar4 != null) {
                            xdbVar4.recordHevc = !sebVar.B0.i();
                        }
                        jv4 jv4Var = sebVar.N0;
                        if (jv4Var != null) {
                            jv4Var.setMultipleOnClick(sebVar.B0.i());
                            sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                        }
                    }
                    sebVar.J0.a(!r0.e, true);
                    sebVar.m0(true);
                    break;
                }
                break;
            case 9:
                sebVar.B0.o(null);
                sebVar.B0.b();
                sebVar.J0.setSelected((hm2) null);
                xdb xdbVar5 = sebVar.C0;
                if (xdbVar5 != null) {
                    xdbVar5.recordHevc = !sebVar.B0.i();
                }
                sebVar.J0.a(false, true);
                sebVar.m0(true);
                jv4 jv4Var2 = sebVar.N0;
                if (jv4Var2 != null) {
                    jv4Var2.setMultipleOnClick(sebVar.B0.i());
                    sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                sebVar.k0();
                break;
            case 11:
                xdb xdbVar6 = sebVar.C0;
                if (xdbVar6 != null && !sebVar.T1 && !sebVar.Q1 && xdbVar6.isInited() && sebVar.g0 == 0) {
                    sebVar.C0.switchCamera();
                    sebVar.P0.d(180.0f);
                    ye7.f1().edit().putBoolean("stories_camera", sebVar.C0.isFrontface()).apply();
                    boolean q0 = sebVar.q0();
                    vl4 vl4Var = sebVar.s;
                    if (!q0) {
                        vl4Var.d();
                        break;
                    } else {
                        vl4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                sebVar.k0();
                break;
            case 13:
                zab zabVar3 = sebVar.L1;
                if (zabVar3 != null) {
                    zabVar3.f0 = true;
                    zabVar3.e0 = sebVar.N1;
                    sebVar.X();
                    zab zabVar4 = sebVar.L1;
                    if (zabVar4 != null && !zabVar4.b0) {
                        hm.d3(new bdb(sebVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (sebVar.t2) {
                    sebVar.a0(true);
                    break;
                }
                break;
        }
    }
}
