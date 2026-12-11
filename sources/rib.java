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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    public /* synthetic */ rib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.l0(-1, false, true);
                break;
            case 1:
                bkbVar.l0(-1, false, true);
                break;
            case 2:
                if (!bkbVar.T1) {
                    bkbVar.L();
                    break;
                }
                break;
            case 3:
                kgb kgbVar = bkbVar.L1;
                if (kgbVar != null && !bkbVar.T1) {
                    kgbVar.Y = !kgbVar.Y;
                    ArrayList arrayList = kgbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((kgb) obj).Y = bkbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(bkbVar.L1.y);
                    kgb kgbVar2 = bkbVar.L1;
                    boolean z2 = kgbVar2.o0 != null;
                    if (bkbVar.h0 == -1) {
                        xl5 xl5Var = bkbVar.l1;
                        if (kgbVar2.Y) {
                            M0 = jh6.M0((!isEmpty || z2) ? 2131744165 : 2131744033, null);
                        } else {
                            M0 = jh6.M0((!isEmpty || z2) ? 2131744164 : 2131744032, null);
                        }
                        boolean z3 = bkbVar.l1.W;
                        if (xl5Var.getMeasuredWidth() < 0) {
                            xl5Var.H = M0;
                        } else {
                            ho hoVar = xl5Var.I;
                            if (!jh6.a0 && z3) {
                                z = true;
                            }
                            hoVar.t(M0, z, true);
                        }
                        bkbVar.l1.w();
                    }
                    bkbVar.f0(bkbVar.L1.Y, true);
                    bkbVar.Y0.b();
                    break;
                }
                break;
            case 4:
                boolean j = bkbVar.Y0.j();
                bkbVar.Y0.x(-9982, j);
                ((dn8) bkbVar.k1.c).a(!j, true);
                break;
            case 5:
                if (bkbVar.C0 != null && !bkbVar.T1) {
                    String B = bkbVar.B();
                    String E = bkbVar.E();
                    if (B != null && !B.equals(E)) {
                        gjb gjbVar = bkbVar.C0;
                        if (gjbVar != null && gjbVar.getCameraSession() != null) {
                            if (!bkbVar.C0.isFrontface() || bkbVar.C0.getCameraSession().hasFlashModes()) {
                                bkbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = bkbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    bkbVar.u2 = indexOf;
                                    li7.e1().edit().putInt("frontflash", bkbVar.u2).apply();
                                }
                            }
                        }
                        bkbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                gjb gjbVar2 = bkbVar.C0;
                if (gjbVar2 != null && bkbVar.g0 == 0) {
                    gjbVar2.toggleDual();
                    bkbVar.G0.setValue(bkbVar.C0.isDual());
                    bkbVar.G0.setContentDescription(jh6.M0(bkbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    bkbVar.m1.f(true);
                    li7.e1().edit().putInt("storydualhint", 2).apply();
                    if (bkbVar.n1.W) {
                        li7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    bkbVar.n1.f(true);
                    break;
                }
                break;
            case 7:
                if (bkbVar.g0 == 0 && !bkbVar.b2) {
                    gjb gjbVar3 = bkbVar.C0;
                    if (gjbVar3 != null && gjbVar3.isDual()) {
                        bkbVar.C0.toggleDual();
                    }
                    if (!bkbVar.J0.e && !bkbVar.B0.i()) {
                        bkbVar.B0.o(bkbVar.A0);
                        bkbVar.J0.setSelected(bkbVar.A0);
                        bkbVar.H0.a(new bn2(bkbVar.A0, false), true);
                        bkbVar.H0.setSelected(true);
                        gjb gjbVar4 = bkbVar.C0;
                        if (gjbVar4 != null) {
                            gjbVar4.recordHevc = !bkbVar.B0.i();
                        }
                        rx4 rx4Var = bkbVar.N0;
                        if (rx4Var != null) {
                            rx4Var.setMultipleOnClick(bkbVar.B0.i());
                            bkbVar.N0.setMaxCount(Math.min(10, an2.b() - bkbVar.B0.getFilledCount()));
                        }
                    }
                    bkbVar.J0.a(!r0.e, true);
                    bkbVar.m0(true);
                    break;
                }
                break;
            case 8:
                bkbVar.B0.o(null);
                bkbVar.B0.b();
                bkbVar.J0.setSelected((an2) null);
                gjb gjbVar5 = bkbVar.C0;
                if (gjbVar5 != null) {
                    gjbVar5.recordHevc = !bkbVar.B0.i();
                }
                bkbVar.J0.a(false, true);
                bkbVar.m0(true);
                rx4 rx4Var2 = bkbVar.N0;
                if (rx4Var2 != null) {
                    rx4Var2.setMultipleOnClick(bkbVar.B0.i());
                    bkbVar.N0.setMaxCount(Math.min(10, an2.b() - bkbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                bkbVar.k0();
                break;
            case 10:
                gjb gjbVar6 = bkbVar.C0;
                if (gjbVar6 != null && !bkbVar.T1 && !bkbVar.Q1 && gjbVar6.isInited() && bkbVar.g0 == 0) {
                    bkbVar.C0.switchCamera();
                    bkbVar.P0.d(180.0f);
                    li7.e1().edit().putBoolean("stories_camera", bkbVar.C0.isFrontface()).apply();
                    boolean q0 = bkbVar.q0();
                    yn4 yn4Var = bkbVar.s;
                    if (!q0) {
                        yn4Var.d();
                        break;
                    } else {
                        yn4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                bkbVar.k0();
                break;
            case 12:
                kgb kgbVar3 = bkbVar.L1;
                if (kgbVar3 != null) {
                    kgbVar3.f0 = true;
                    kgbVar3.e0 = bkbVar.N1;
                    bkbVar.X();
                    kgb kgbVar4 = bkbVar.L1;
                    if (kgbVar4 != null && !kgbVar4.b0) {
                        am.g3(new jib(bkbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (bkbVar.t2) {
                    bkbVar.a0(true);
                    break;
                }
                break;
            default:
                bkb bkbVar2 = this.b;
                if (bkbVar2.L1 != null && bkbVar2.E2 == null && bkbVar2.j1 != null) {
                    ValueAnimator valueAnimator = bkbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = bkbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(bkbVar2.n.getWidth(), bkbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bkbVar2.j1.setAlpha(0.0f);
                        qjb qjbVar = bkbVar2.Y0;
                        if (qjbVar != null) {
                            qjbVar.h0 = true;
                        }
                        fjb fjbVar = bkbVar2.w1;
                        if (fjbVar != null) {
                            fjbVar.i0 = true;
                        }
                        bkbVar2.n.draw(canvas);
                        qjb qjbVar2 = bkbVar2.Y0;
                        if (qjbVar2 != null) {
                            qjbVar2.h0 = false;
                        }
                        fjb fjbVar2 = bkbVar2.w1;
                        if (fjbVar2 != null) {
                            fjbVar2.i0 = false;
                        }
                        bkbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bkbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ljb ljbVar = new ljb(bkbVar2, bkbVar2.b, z4, canvas, (bkbVar2.j1.getMeasuredWidth() / 2.0f) + f, (bkbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        bkbVar2.E2 = ljbVar;
                        ljbVar.setOnTouchListener(new y52((byte) 23));
                        bkbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bkbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(bkbVar2, b2));
                        bkbVar2.G2.addListener(new djb(bkbVar2, (byte) 2));
                        bkbVar2.G2.setStartDelay(80L);
                        bkbVar2.G2.setDuration(z4 ? 320L : 450L);
                        bkbVar2.G2.setInterpolator(z4 ? r63.i : r63.h);
                        bkbVar2.G2.start();
                        bkbVar2.n.addView(bkbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new jib(bkbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
