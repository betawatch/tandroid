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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ekb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ ekb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.l0(-1, false, true);
                break;
            case 1:
                nlbVar.l0(-1, false, true);
                break;
            case 2:
                if (!nlbVar.T1) {
                    nlbVar.L();
                    break;
                }
                break;
            case 3:
                whb whbVar = nlbVar.L1;
                if (whbVar != null && !nlbVar.T1) {
                    whbVar.Y = !whbVar.Y;
                    ArrayList arrayList = whbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((whb) obj).Y = nlbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(nlbVar.L1.y);
                    whb whbVar2 = nlbVar.L1;
                    boolean z2 = whbVar2.o0 != null;
                    if (nlbVar.h0 == -1) {
                        sm5 sm5Var = nlbVar.l1;
                        if (whbVar2.Y) {
                            M0 = fi6.M0((!isEmpty || z2) ? 2131744149 : 2131744017, null);
                        } else {
                            M0 = fi6.M0((!isEmpty || z2) ? 2131744148 : 2131744016, null);
                        }
                        boolean z3 = nlbVar.l1.W;
                        if (sm5Var.getMeasuredWidth() < 0) {
                            sm5Var.H = M0;
                        } else {
                            io ioVar = sm5Var.I;
                            if (!fi6.a0 && z3) {
                                z = true;
                            }
                            ioVar.t(M0, z, true);
                        }
                        nlbVar.l1.w();
                    }
                    nlbVar.f0(nlbVar.L1.Y, true);
                    nlbVar.Y0.b();
                    break;
                }
                break;
            case 4:
                boolean j = nlbVar.Y0.j();
                nlbVar.Y0.x(-9982, j);
                ((do8) nlbVar.k1.c).a(!j, true);
                break;
            case 5:
                if (nlbVar.C0 != null && !nlbVar.T1) {
                    String B = nlbVar.B();
                    String E = nlbVar.E();
                    if (B != null && !B.equals(E)) {
                        skb skbVar = nlbVar.C0;
                        if (skbVar != null && skbVar.getCameraSession() != null) {
                            if (!nlbVar.C0.isFrontface() || nlbVar.C0.getCameraSession().hasFlashModes()) {
                                nlbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = nlbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    nlbVar.u2 = indexOf;
                                    ij7.e1().edit().putInt("frontflash", nlbVar.u2).apply();
                                }
                            }
                        }
                        nlbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                skb skbVar2 = nlbVar.C0;
                if (skbVar2 != null && nlbVar.g0 == 0) {
                    skbVar2.toggleDual();
                    nlbVar.G0.setValue(nlbVar.C0.isDual());
                    nlbVar.G0.setContentDescription(fi6.M0(nlbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    nlbVar.m1.f(true);
                    ij7.e1().edit().putInt("storydualhint", 2).apply();
                    if (nlbVar.n1.W) {
                        ij7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    nlbVar.n1.f(true);
                    break;
                }
                break;
            case 7:
                if (nlbVar.g0 == 0 && !nlbVar.b2) {
                    skb skbVar3 = nlbVar.C0;
                    if (skbVar3 != null && skbVar3.isDual()) {
                        nlbVar.C0.toggleDual();
                    }
                    if (!nlbVar.J0.e && !nlbVar.B0.i()) {
                        nlbVar.B0.o(nlbVar.A0);
                        nlbVar.J0.setSelected(nlbVar.A0);
                        nlbVar.H0.a(new nn2(nlbVar.A0, false), true);
                        nlbVar.H0.setSelected(true);
                        skb skbVar4 = nlbVar.C0;
                        if (skbVar4 != null) {
                            skbVar4.recordHevc = !nlbVar.B0.i();
                        }
                        fy4 fy4Var = nlbVar.N0;
                        if (fy4Var != null) {
                            fy4Var.setMultipleOnClick(nlbVar.B0.i());
                            nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
                        }
                    }
                    nlbVar.J0.a(!r0.e, true);
                    nlbVar.m0(true);
                    break;
                }
                break;
            case 8:
                nlbVar.B0.o(null);
                nlbVar.B0.b();
                nlbVar.J0.setSelected((mn2) null);
                skb skbVar5 = nlbVar.C0;
                if (skbVar5 != null) {
                    skbVar5.recordHevc = !nlbVar.B0.i();
                }
                nlbVar.J0.a(false, true);
                nlbVar.m0(true);
                fy4 fy4Var2 = nlbVar.N0;
                if (fy4Var2 != null) {
                    fy4Var2.setMultipleOnClick(nlbVar.B0.i());
                    nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                nlbVar.k0();
                break;
            case 10:
                skb skbVar6 = nlbVar.C0;
                if (skbVar6 != null && !nlbVar.T1 && !nlbVar.Q1 && skbVar6.isInited() && nlbVar.g0 == 0) {
                    nlbVar.C0.switchCamera();
                    nlbVar.P0.d(180.0f);
                    ij7.e1().edit().putBoolean("stories_camera", nlbVar.C0.isFrontface()).apply();
                    boolean q0 = nlbVar.q0();
                    mo4 mo4Var = nlbVar.s;
                    if (!q0) {
                        mo4Var.d();
                        break;
                    } else {
                        mo4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                nlbVar.k0();
                break;
            case 12:
                whb whbVar3 = nlbVar.L1;
                if (whbVar3 != null) {
                    whbVar3.f0 = true;
                    whbVar3.e0 = nlbVar.N1;
                    nlbVar.X();
                    whb whbVar4 = nlbVar.L1;
                    if (whbVar4 != null && !whbVar4.b0) {
                        bm.g3(new wjb(nlbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (nlbVar.t2) {
                    nlbVar.a0(true);
                    break;
                }
                break;
            default:
                nlb nlbVar2 = this.b;
                if (nlbVar2.L1 != null && nlbVar2.E2 == null && nlbVar2.j1 != null) {
                    ValueAnimator valueAnimator = nlbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = nlbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(nlbVar2.n.getWidth(), nlbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        nlbVar2.j1.setAlpha(0.0f);
                        clb clbVar = nlbVar2.Y0;
                        if (clbVar != null) {
                            clbVar.h0 = true;
                        }
                        rkb rkbVar = nlbVar2.w1;
                        if (rkbVar != null) {
                            rkbVar.j0 = true;
                        }
                        nlbVar2.n.draw(canvas);
                        clb clbVar2 = nlbVar2.Y0;
                        if (clbVar2 != null) {
                            clbVar2.h0 = false;
                        }
                        rkb rkbVar2 = nlbVar2.w1;
                        if (rkbVar2 != null) {
                            rkbVar2.j0 = false;
                        }
                        nlbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        nlbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        xkb xkbVar = new xkb(nlbVar2, nlbVar2.b, z4, canvas, (nlbVar2.j1.getMeasuredWidth() / 2.0f) + f, (nlbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        nlbVar2.E2 = xkbVar;
                        xkbVar.setOnTouchListener(new y52((byte) 23));
                        nlbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        nlbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(nlbVar2, b2));
                        nlbVar2.G2.addListener(new pkb(nlbVar2, (byte) 2));
                        nlbVar2.G2.setStartDelay(80L);
                        nlbVar2.G2.setDuration(z4 ? 320L : 450L);
                        nlbVar2.G2.setInterpolator(z4 ? f73.i : f73.h);
                        nlbVar2.G2.start();
                        nlbVar2.n.addView(nlbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new wjb(nlbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
