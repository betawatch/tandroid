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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fgb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ fgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.l0(-1, false, true);
                break;
            case 1:
                ohbVar.l0(-1, false, true);
                break;
            case 2:
                if (!ohbVar.T1) {
                    ohbVar.L();
                    break;
                }
                break;
            case 3:
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null && !ohbVar.T1) {
                    wdbVar.Y = !wdbVar.Y;
                    ArrayList arrayList = wdbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((wdb) obj).Y = ohbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(ohbVar.L1.y);
                    wdb wdbVar2 = ohbVar.L1;
                    boolean z2 = wdbVar2.o0 != null;
                    if (ohbVar.h0 == -1) {
                        gk5 gk5Var = ohbVar.l1;
                        if (wdbVar2.Y) {
                            M0 = qf6.M0((!isEmpty || z2) ? 2131744229 : 2131744097, null);
                        } else {
                            M0 = qf6.M0((!isEmpty || z2) ? 2131744228 : 2131744096, null);
                        }
                        boolean z3 = ohbVar.l1.W;
                        if (gk5Var.getMeasuredWidth() < 0) {
                            gk5Var.H = M0;
                        } else {
                            un unVar = gk5Var.I;
                            if (!qf6.a0 && z3) {
                                z = true;
                            }
                            unVar.t(M0, z, true);
                        }
                        ohbVar.l1.w();
                    }
                    ohbVar.f0(ohbVar.L1.Y, true);
                    ohbVar.Y0.b();
                    break;
                }
                break;
            case 4:
                boolean j = ohbVar.Y0.j();
                ohbVar.Y0.x(-9982, j);
                ((sk8) ohbVar.k1.c).a(!j, true);
                break;
            case 5:
                if (ohbVar.C0 != null && !ohbVar.T1) {
                    String B = ohbVar.B();
                    String E = ohbVar.E();
                    if (B != null && !B.equals(E)) {
                        tgb tgbVar = ohbVar.C0;
                        if (tgbVar != null && tgbVar.getCameraSession() != null) {
                            if (!ohbVar.C0.isFrontface() || ohbVar.C0.getCameraSession().hasFlashModes()) {
                                ohbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = ohbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    ohbVar.u2 = indexOf;
                                    ah7.e1().edit().putInt("frontflash", ohbVar.u2).apply();
                                }
                            }
                        }
                        ohbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                tgb tgbVar2 = ohbVar.C0;
                if (tgbVar2 != null && ohbVar.g0 == 0) {
                    tgbVar2.toggleDual();
                    ohbVar.G0.setValue(ohbVar.C0.isDual());
                    ohbVar.G0.setContentDescription(qf6.M0(ohbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    ohbVar.m1.f(true);
                    ah7.e1().edit().putInt("storydualhint", 2).apply();
                    if (ohbVar.n1.W) {
                        ah7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    ohbVar.n1.f(true);
                    break;
                }
                break;
            case 7:
                if (ohbVar.g0 == 0 && !ohbVar.b2) {
                    tgb tgbVar3 = ohbVar.C0;
                    if (tgbVar3 != null && tgbVar3.isDual()) {
                        ohbVar.C0.toggleDual();
                    }
                    if (!ohbVar.J0.e && !ohbVar.B0.i()) {
                        ohbVar.B0.o(ohbVar.A0);
                        ohbVar.J0.setSelected(ohbVar.A0);
                        ohbVar.H0.a(new tm2(ohbVar.A0, false), true);
                        ohbVar.H0.setSelected(true);
                        tgb tgbVar4 = ohbVar.C0;
                        if (tgbVar4 != null) {
                            tgbVar4.recordHevc = !ohbVar.B0.i();
                        }
                        bx4 bx4Var = ohbVar.N0;
                        if (bx4Var != null) {
                            bx4Var.setMultipleOnClick(ohbVar.B0.i());
                            ohbVar.N0.setMaxCount(Math.min(10, sm2.b() - ohbVar.B0.getFilledCount()));
                        }
                    }
                    ohbVar.J0.a(!r0.e, true);
                    ohbVar.m0(true);
                    break;
                }
                break;
            case 8:
                ohbVar.B0.o(null);
                ohbVar.B0.b();
                ohbVar.J0.setSelected((sm2) null);
                tgb tgbVar5 = ohbVar.C0;
                if (tgbVar5 != null) {
                    tgbVar5.recordHevc = !ohbVar.B0.i();
                }
                ohbVar.J0.a(false, true);
                ohbVar.m0(true);
                bx4 bx4Var2 = ohbVar.N0;
                if (bx4Var2 != null) {
                    bx4Var2.setMultipleOnClick(ohbVar.B0.i());
                    ohbVar.N0.setMaxCount(Math.min(10, sm2.b() - ohbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                ohbVar.k0();
                break;
            case 10:
                tgb tgbVar6 = ohbVar.C0;
                if (tgbVar6 != null && !ohbVar.T1 && !ohbVar.Q1 && tgbVar6.isInited() && ohbVar.g0 == 0) {
                    ohbVar.C0.switchCamera();
                    ohbVar.P0.d(180.0f);
                    ah7.e1().edit().putBoolean("stories_camera", ohbVar.C0.isFrontface()).apply();
                    boolean q0 = ohbVar.q0();
                    kn4 kn4Var = ohbVar.s;
                    if (!q0) {
                        kn4Var.d();
                        break;
                    } else {
                        kn4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                ohbVar.k0();
                break;
            case 12:
                wdb wdbVar3 = ohbVar.L1;
                if (wdbVar3 != null) {
                    wdbVar3.f0 = true;
                    wdbVar3.e0 = ohbVar.N1;
                    ohbVar.X();
                    wdb wdbVar4 = ohbVar.L1;
                    if (wdbVar4 != null && !wdbVar4.b0) {
                        pl.f3(new xfb(ohbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (ohbVar.t2) {
                    ohbVar.a0(true);
                    break;
                }
                break;
            default:
                ohb ohbVar2 = this.b;
                if (ohbVar2.L1 != null && ohbVar2.E2 == null && ohbVar2.j1 != null) {
                    ValueAnimator valueAnimator = ohbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = ohbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(ohbVar2.n.getWidth(), ohbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ohbVar2.j1.setAlpha(0.0f);
                        dhb dhbVar = ohbVar2.Y0;
                        if (dhbVar != null) {
                            dhbVar.h0 = true;
                        }
                        sgb sgbVar = ohbVar2.w1;
                        if (sgbVar != null) {
                            sgbVar.C0 = true;
                        }
                        ohbVar2.n.draw(canvas);
                        dhb dhbVar2 = ohbVar2.Y0;
                        if (dhbVar2 != null) {
                            dhbVar2.h0 = false;
                        }
                        sgb sgbVar2 = ohbVar2.w1;
                        if (sgbVar2 != null) {
                            sgbVar2.C0 = false;
                        }
                        ohbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ohbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ygb ygbVar = new ygb(ohbVar2, ohbVar2.b, z4, canvas, (ohbVar2.j1.getMeasuredWidth() / 2.0f) + f, (ohbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        ohbVar2.E2 = ygbVar;
                        ygbVar.setOnTouchListener(new e12((byte) 27));
                        ohbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ohbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ji1(ohbVar2, b2));
                        ohbVar2.G2.addListener(new qgb(ohbVar2, (byte) 2));
                        ohbVar2.G2.setStartDelay(80L);
                        ohbVar2.G2.setDuration(z4 ? 320L : 450L);
                        ohbVar2.G2.setInterpolator(z4 ? k63.i : k63.h);
                        ohbVar2.G2.start();
                        ohbVar2.n.addView(ohbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new xfb(ohbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
