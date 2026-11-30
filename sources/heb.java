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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class heb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    public /* synthetic */ heb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.l0(-1, false, true);
                break;
            case 1:
                qfbVar.l0(-1, false, true);
                break;
            case 2:
                if (!qfbVar.T1) {
                    qfbVar.L();
                    break;
                }
                break;
            case 3:
                zbb zbbVar = qfbVar.L1;
                if (zbbVar != null && !qfbVar.T1) {
                    zbbVar.Y = !zbbVar.Y;
                    ArrayList arrayList = zbbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((zbb) obj).Y = qfbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(qfbVar.L1.y);
                    zbb zbbVar2 = qfbVar.L1;
                    boolean z2 = zbbVar2.o0 != null;
                    if (qfbVar.h0 == -1) {
                        ni5 ni5Var = qfbVar.l1;
                        if (zbbVar2.Y) {
                            M0 = xd6.M0((!isEmpty || z2) ? 2131744238 : 2131744106, null);
                        } else {
                            M0 = xd6.M0((!isEmpty || z2) ? 2131744237 : 2131744105, null);
                        }
                        boolean z3 = qfbVar.l1.W;
                        if (ni5Var.getMeasuredWidth() < 0) {
                            ni5Var.H = M0;
                        } else {
                            hn hnVar = ni5Var.I;
                            if (!xd6.a0 && z3) {
                                z = true;
                            }
                            hnVar.t(M0, z, true);
                        }
                        qfbVar.l1.w();
                    }
                    qfbVar.f0(qfbVar.L1.Y, true);
                    qfbVar.Y0.b();
                    break;
                }
                break;
            case 4:
                boolean j = qfbVar.Y0.j();
                qfbVar.Y0.x(-9982, j);
                ((wi8) qfbVar.k1.c).a(!j, true);
                break;
            case 5:
                if (qfbVar.C0 != null && !qfbVar.T1) {
                    String B = qfbVar.B();
                    String E = qfbVar.E();
                    if (B != null && !B.equals(E)) {
                        veb vebVar = qfbVar.C0;
                        if (vebVar != null && vebVar.getCameraSession() != null) {
                            if (!qfbVar.C0.isFrontface() || qfbVar.C0.getCameraSession().hasFlashModes()) {
                                qfbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = qfbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    qfbVar.u2 = indexOf;
                                    ef7.e1().edit().putInt("frontflash", qfbVar.u2).apply();
                                }
                            }
                        }
                        qfbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                veb vebVar2 = qfbVar.C0;
                if (vebVar2 != null && qfbVar.g0 == 0) {
                    vebVar2.toggleDual();
                    qfbVar.G0.setValue(qfbVar.C0.isDual());
                    qfbVar.G0.setContentDescription(xd6.M0(qfbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    qfbVar.m1.f(true);
                    ef7.e1().edit().putInt("storydualhint", 2).apply();
                    if (qfbVar.n1.W) {
                        ef7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    qfbVar.n1.f(true);
                    break;
                }
                break;
            case 7:
                if (qfbVar.g0 == 0 && !qfbVar.b2) {
                    veb vebVar3 = qfbVar.C0;
                    if (vebVar3 != null && vebVar3.isDual()) {
                        qfbVar.C0.toggleDual();
                    }
                    if (!qfbVar.J0.e && !qfbVar.B0.i()) {
                        qfbVar.B0.o(qfbVar.A0);
                        qfbVar.J0.setSelected(qfbVar.A0);
                        qfbVar.H0.a(new ll2(qfbVar.A0, false), true);
                        qfbVar.H0.setSelected(true);
                        veb vebVar4 = qfbVar.C0;
                        if (vebVar4 != null) {
                            vebVar4.recordHevc = !qfbVar.B0.i();
                        }
                        jv4 jv4Var = qfbVar.N0;
                        if (jv4Var != null) {
                            jv4Var.setMultipleOnClick(qfbVar.B0.i());
                            qfbVar.N0.setMaxCount(Math.min(10, kl2.b() - qfbVar.B0.getFilledCount()));
                        }
                    }
                    qfbVar.J0.a(!r0.e, true);
                    qfbVar.m0(true);
                    break;
                }
                break;
            case 8:
                qfbVar.B0.o(null);
                qfbVar.B0.b();
                qfbVar.J0.setSelected((kl2) null);
                veb vebVar5 = qfbVar.C0;
                if (vebVar5 != null) {
                    vebVar5.recordHevc = !qfbVar.B0.i();
                }
                qfbVar.J0.a(false, true);
                qfbVar.m0(true);
                jv4 jv4Var2 = qfbVar.N0;
                if (jv4Var2 != null) {
                    jv4Var2.setMultipleOnClick(qfbVar.B0.i());
                    qfbVar.N0.setMaxCount(Math.min(10, kl2.b() - qfbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                qfbVar.k0();
                break;
            case 10:
                veb vebVar6 = qfbVar.C0;
                if (vebVar6 != null && !qfbVar.T1 && !qfbVar.Q1 && vebVar6.isInited() && qfbVar.g0 == 0) {
                    qfbVar.C0.switchCamera();
                    qfbVar.P0.d(180.0f);
                    ef7.e1().edit().putBoolean("stories_camera", qfbVar.C0.isFrontface()).apply();
                    boolean q0 = qfbVar.q0();
                    sl4 sl4Var = qfbVar.s;
                    if (!q0) {
                        sl4Var.d();
                        break;
                    } else {
                        sl4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                qfbVar.k0();
                break;
            case 12:
                zbb zbbVar3 = qfbVar.L1;
                if (zbbVar3 != null) {
                    zbbVar3.f0 = true;
                    zbbVar3.e0 = qfbVar.N1;
                    qfbVar.X();
                    zbb zbbVar4 = qfbVar.L1;
                    if (zbbVar4 != null && !zbbVar4.b0) {
                        hl.e3(new zdb(qfbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (qfbVar.t2) {
                    qfbVar.a0(true);
                    break;
                }
                break;
            default:
                qfb qfbVar2 = this.b;
                if (qfbVar2.L1 != null && qfbVar2.E2 == null && qfbVar2.j1 != null) {
                    ValueAnimator valueAnimator = qfbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = qfbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(qfbVar2.n.getWidth(), qfbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qfbVar2.j1.setAlpha(0.0f);
                        ffb ffbVar = qfbVar2.Y0;
                        if (ffbVar != null) {
                            ffbVar.h0 = true;
                        }
                        ueb uebVar = qfbVar2.w1;
                        if (uebVar != null) {
                            uebVar.y0 = true;
                        }
                        qfbVar2.n.draw(canvas);
                        ffb ffbVar2 = qfbVar2.Y0;
                        if (ffbVar2 != null) {
                            ffbVar2.h0 = false;
                        }
                        ueb uebVar2 = qfbVar2.w1;
                        if (uebVar2 != null) {
                            uebVar2.y0 = false;
                        }
                        qfbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qfbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        afb afbVar = new afb(qfbVar2, qfbVar2.b, z4, canvas, (qfbVar2.j1.getMeasuredWidth() / 2.0f) + f, (qfbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        qfbVar2.E2 = afbVar;
                        afbVar.setOnTouchListener(new e02((byte) 27));
                        qfbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qfbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(qfbVar2, b2));
                        qfbVar2.G2.addListener(new seb(qfbVar2, (byte) 2));
                        qfbVar2.G2.setStartDelay(80L);
                        qfbVar2.G2.setDuration(z4 ? 320L : 450L);
                        qfbVar2.G2.setInterpolator(z4 ? v43.i : v43.h);
                        qfbVar2.G2.start();
                        qfbVar2.n.addView(qfbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new zdb(qfbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
