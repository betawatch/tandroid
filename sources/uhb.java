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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class uhb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ uhb(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjb kjbVar2 = this.b;
                if (kjbVar2.L1 != null && kjbVar2.E2 == null && kjbVar2.j1 != null) {
                    ValueAnimator valueAnimator = kjbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = kjbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(kjbVar2.n.getWidth(), kjbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        kjbVar2.j1.setAlpha(0.0f);
                        zib zibVar = kjbVar2.Y0;
                        if (zibVar != null) {
                            zibVar.h0 = true;
                        }
                        oib oibVar = kjbVar2.w1;
                        if (oibVar != null) {
                            oibVar.i0 = true;
                        }
                        kjbVar2.n.draw(canvas);
                        zib zibVar2 = kjbVar2.Y0;
                        if (zibVar2 != null) {
                            zibVar2.h0 = false;
                        }
                        oib oibVar2 = kjbVar2.w1;
                        if (oibVar2 != null) {
                            oibVar2.i0 = false;
                        }
                        kjbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        kjbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uib uibVar = new uib(kjbVar2, kjbVar2.b, z2, canvas, (kjbVar2.j1.getMeasuredWidth() / 2.0f) + f, (kjbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        kjbVar2.E2 = uibVar;
                        uibVar.setOnTouchListener(new i12((byte) 27));
                        kjbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        kjbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(kjbVar2, b2));
                        kjbVar2.G2.addListener(new mib(kjbVar2, (byte) 2));
                        kjbVar2.G2.setStartDelay(80L);
                        kjbVar2.G2.setDuration(z2 ? 320L : 450L);
                        kjbVar2.G2.setInterpolator(z2 ? n63.i : n63.h);
                        kjbVar2.G2.start();
                        kjbVar2.n.addView(kjbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new thb(kjbVar2, (byte) 4));
                        break;
                    }
                }
                break;
            case 1:
                kjbVar.l0(-1, false, true);
                break;
            case 2:
                kjbVar.l0(-1, false, true);
                break;
            case 3:
                if (!kjbVar.T1) {
                    kjbVar.L();
                    break;
                }
                break;
            case 4:
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null && !kjbVar.T1) {
                    ufbVar.Y = !ufbVar.Y;
                    ArrayList arrayList = ufbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((ufb) obj).Y = kjbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(kjbVar.L1.y);
                    ufb ufbVar2 = kjbVar.L1;
                    boolean z3 = ufbVar2.o0 != null;
                    if (kjbVar.h0 == -1) {
                        uk5 uk5Var = kjbVar.l1;
                        if (ufbVar2.Y) {
                            M0 = fg6.M0((!isEmpty || z3) ? 2131744188 : 2131744056, null);
                        } else {
                            M0 = fg6.M0((!isEmpty || z3) ? 2131744187 : 2131744055, null);
                        }
                        boolean z4 = kjbVar.l1.W;
                        if (uk5Var.getMeasuredWidth() < 0) {
                            uk5Var.H = M0;
                        } else {
                            zn znVar = uk5Var.I;
                            if (!fg6.a0 && z4) {
                                z = true;
                            }
                            znVar.t(M0, z, true);
                        }
                        kjbVar.l1.w();
                    }
                    kjbVar.f0(kjbVar.L1.Y, true);
                    kjbVar.Y0.b();
                    break;
                }
                break;
            case 5:
                boolean j = kjbVar.Y0.j();
                kjbVar.Y0.x(-9982, j);
                ((gm8) kjbVar.k1.c).a(!j, true);
                break;
            case 6:
                if (kjbVar.C0 != null && !kjbVar.T1) {
                    String B = kjbVar.B();
                    String E = kjbVar.E();
                    if (B != null && !B.equals(E)) {
                        pib pibVar = kjbVar.C0;
                        if (pibVar != null && pibVar.getCameraSession() != null) {
                            if (!kjbVar.C0.isFrontface() || kjbVar.C0.getCameraSession().hasFlashModes()) {
                                kjbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = kjbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    kjbVar.u2 = indexOf;
                                    qh7.e1().edit().putInt("frontflash", kjbVar.u2).apply();
                                }
                            }
                        }
                        kjbVar.e0(E);
                        break;
                    }
                }
                break;
            case 7:
                pib pibVar2 = kjbVar.C0;
                if (pibVar2 != null && kjbVar.g0 == 0) {
                    pibVar2.toggleDual();
                    kjbVar.G0.setValue(kjbVar.C0.isDual());
                    kjbVar.G0.setContentDescription(fg6.M0(kjbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    kjbVar.m1.f(true);
                    qh7.e1().edit().putInt("storydualhint", 2).apply();
                    if (kjbVar.n1.W) {
                        qh7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    kjbVar.n1.f(true);
                    break;
                }
                break;
            case 8:
                if (kjbVar.g0 == 0 && !kjbVar.b2) {
                    pib pibVar3 = kjbVar.C0;
                    if (pibVar3 != null && pibVar3.isDual()) {
                        kjbVar.C0.toggleDual();
                    }
                    if (!kjbVar.J0.e && !kjbVar.B0.i()) {
                        kjbVar.B0.o(kjbVar.A0);
                        kjbVar.J0.setSelected(kjbVar.A0);
                        kjbVar.H0.a(new wm2(kjbVar.A0, false), true);
                        kjbVar.H0.setSelected(true);
                        pib pibVar4 = kjbVar.C0;
                        if (pibVar4 != null) {
                            pibVar4.recordHevc = !kjbVar.B0.i();
                        }
                        px4 px4Var = kjbVar.N0;
                        if (px4Var != null) {
                            px4Var.setMultipleOnClick(kjbVar.B0.i());
                            kjbVar.N0.setMaxCount(Math.min(10, vm2.b() - kjbVar.B0.getFilledCount()));
                        }
                    }
                    kjbVar.J0.a(!r0.e, true);
                    kjbVar.m0(true);
                    break;
                }
                break;
            case 9:
                kjbVar.B0.o(null);
                kjbVar.B0.b();
                kjbVar.J0.setSelected((vm2) null);
                pib pibVar5 = kjbVar.C0;
                if (pibVar5 != null) {
                    pibVar5.recordHevc = !kjbVar.B0.i();
                }
                kjbVar.J0.a(false, true);
                kjbVar.m0(true);
                px4 px4Var2 = kjbVar.N0;
                if (px4Var2 != null) {
                    px4Var2.setMultipleOnClick(kjbVar.B0.i());
                    kjbVar.N0.setMaxCount(Math.min(10, vm2.b() - kjbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                kjbVar.k0();
                break;
            case 11:
                pib pibVar6 = kjbVar.C0;
                if (pibVar6 != null && !kjbVar.T1 && !kjbVar.Q1 && pibVar6.isInited() && kjbVar.g0 == 0) {
                    kjbVar.C0.switchCamera();
                    kjbVar.P0.d(180.0f);
                    qh7.e1().edit().putBoolean("stories_camera", kjbVar.C0.isFrontface()).apply();
                    boolean q0 = kjbVar.q0();
                    un4 un4Var = kjbVar.s;
                    if (!q0) {
                        un4Var.d();
                        break;
                    } else {
                        un4Var.c(null);
                        break;
                    }
                }
                break;
            case 12:
                kjbVar.k0();
                break;
            case 13:
                ufb ufbVar3 = kjbVar.L1;
                if (ufbVar3 != null) {
                    ufbVar3.f0 = true;
                    ufbVar3.e0 = kjbVar.N1;
                    kjbVar.X();
                    ufb ufbVar4 = kjbVar.L1;
                    if (ufbVar4 != null && !ufbVar4.b0) {
                        ul.f3(new thb(kjbVar, (byte) 29), 400L);
                        break;
                    }
                }
                break;
            default:
                if (kjbVar.t2) {
                    kjbVar.a0(true);
                    break;
                }
                break;
        }
    }
}
