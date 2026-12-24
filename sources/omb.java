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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class omb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ omb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.l0(-1, false, true);
                break;
            case 1:
                xnbVar.l0(-1, false, true);
                break;
            case 2:
                if (!xnbVar.T1) {
                    xnbVar.L();
                    break;
                }
                break;
            case 3:
                hkb hkbVar = xnbVar.L1;
                if (hkbVar != null && !xnbVar.T1) {
                    hkbVar.Y = !hkbVar.Y;
                    ArrayList arrayList = hkbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((hkb) obj).Y = xnbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(xnbVar.L1.y);
                    hkb hkbVar2 = xnbVar.L1;
                    boolean z = hkbVar2.o0 != null;
                    if (xnbVar.h0 == -1) {
                        in5 in5Var = xnbVar.l1;
                        if (hkbVar2.Y) {
                            M0 = wi6.M0((!isEmpty || z) ? 2131744070 : 2131743938, null);
                        } else {
                            M0 = wi6.M0((!isEmpty || z) ? 2131744069 : 2131743937, null);
                        }
                        in5Var.v(M0, xnbVar.l1.W);
                        xnbVar.l1.x();
                    }
                    xnbVar.f0(xnbVar.L1.Y, true);
                    xnbVar.Y0.b();
                    break;
                }
                break;
            case 4:
                boolean j = xnbVar.Y0.j();
                xnbVar.Y0.x(-9982, j);
                ((zp8) xnbVar.k1.c).a(!j, true);
                break;
            case 5:
                if (xnbVar.C0 != null && !xnbVar.T1) {
                    String B = xnbVar.B();
                    String E = xnbVar.E();
                    if (B != null && !B.equals(E)) {
                        cnb cnbVar = xnbVar.C0;
                        if (cnbVar != null && cnbVar.getCameraSession() != null) {
                            if (!xnbVar.C0.isFrontface() || xnbVar.C0.getCameraSession().hasFlashModes()) {
                                xnbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = xnbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    xnbVar.u2 = indexOf;
                                    pk7.e1().edit().putInt("frontflash", xnbVar.u2).apply();
                                }
                            }
                        }
                        xnbVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                cnb cnbVar2 = xnbVar.C0;
                if (cnbVar2 != null && xnbVar.g0 == 0) {
                    cnbVar2.toggleDual();
                    xnbVar.G0.setValue(xnbVar.C0.isDual());
                    xnbVar.G0.setContentDescription(wi6.M0(xnbVar.C0.isDual() ? 2131754882 : 2131754883, null));
                    xnbVar.m1.f(true);
                    pk7.e1().edit().putInt("storydualhint", 2).apply();
                    if (xnbVar.n1.W) {
                        pk7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    xnbVar.n1.f(true);
                    break;
                }
                break;
            case 7:
                if (xnbVar.g0 == 0 && !xnbVar.b2) {
                    cnb cnbVar3 = xnbVar.C0;
                    if (cnbVar3 != null && cnbVar3.isDual()) {
                        xnbVar.C0.toggleDual();
                    }
                    if (!xnbVar.J0.e && !xnbVar.B0.i()) {
                        xnbVar.B0.o(xnbVar.A0);
                        xnbVar.J0.setSelected(xnbVar.A0);
                        xnbVar.H0.a(new ln2(xnbVar.A0, false), true);
                        xnbVar.H0.setSelected(true);
                        cnb cnbVar4 = xnbVar.C0;
                        if (cnbVar4 != null) {
                            cnbVar4.recordHevc = !xnbVar.B0.i();
                        }
                        oy4 oy4Var = xnbVar.N0;
                        if (oy4Var != null) {
                            oy4Var.setMultipleOnClick(xnbVar.B0.i());
                            xnbVar.N0.setMaxCount(Math.min(10, kn2.b() - xnbVar.B0.getFilledCount()));
                        }
                    }
                    xnbVar.J0.a(!r0.e, true);
                    xnbVar.m0(true);
                    break;
                }
                break;
            case 8:
                xnbVar.B0.o(null);
                xnbVar.B0.b();
                xnbVar.J0.setSelected((kn2) null);
                cnb cnbVar5 = xnbVar.C0;
                if (cnbVar5 != null) {
                    cnbVar5.recordHevc = !xnbVar.B0.i();
                }
                xnbVar.J0.a(false, true);
                xnbVar.m0(true);
                oy4 oy4Var2 = xnbVar.N0;
                if (oy4Var2 != null) {
                    oy4Var2.setMultipleOnClick(xnbVar.B0.i());
                    xnbVar.N0.setMaxCount(Math.min(10, kn2.b() - xnbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                xnbVar.k0();
                break;
            case 10:
                cnb cnbVar6 = xnbVar.C0;
                if (cnbVar6 != null && !xnbVar.T1 && !xnbVar.Q1 && cnbVar6.isInited() && xnbVar.g0 == 0) {
                    xnbVar.C0.switchCamera();
                    xnbVar.P0.d(180.0f);
                    pk7.e1().edit().putBoolean("stories_camera", xnbVar.C0.isFrontface()).apply();
                    boolean q0 = xnbVar.q0();
                    no4 no4Var = xnbVar.s;
                    if (!q0) {
                        no4Var.d();
                        break;
                    } else {
                        no4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                xnbVar.k0();
                break;
            case 12:
                hkb hkbVar3 = xnbVar.L1;
                if (hkbVar3 != null) {
                    hkbVar3.f0 = true;
                    hkbVar3.e0 = xnbVar.N1;
                    xnbVar.X();
                    hkb hkbVar4 = xnbVar.L1;
                    if (hkbVar4 != null && !hkbVar4.b0) {
                        bm.h3(new gmb(xnbVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (xnbVar.t2) {
                    xnbVar.a0(true);
                    break;
                }
                break;
            default:
                xnb xnbVar2 = this.b;
                if (xnbVar2.L1 != null && xnbVar2.E2 == null && xnbVar2.j1 != null) {
                    ValueAnimator valueAnimator = xnbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = xnbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(xnbVar2.n.getWidth(), xnbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xnbVar2.j1.setAlpha(0.0f);
                        nnb nnbVar = xnbVar2.Y0;
                        if (nnbVar != null) {
                            nnbVar.h0 = true;
                        }
                        bnb bnbVar = xnbVar2.w1;
                        if (bnbVar != null) {
                            bnbVar.j0 = true;
                        }
                        xnbVar2.n.draw(canvas);
                        nnb nnbVar2 = xnbVar2.Y0;
                        if (nnbVar2 != null) {
                            nnbVar2.h0 = false;
                        }
                        bnb bnbVar2 = xnbVar2.w1;
                        if (bnbVar2 != null) {
                            bnbVar2.j0 = false;
                        }
                        xnbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xnbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hnb hnbVar = new hnb(xnbVar2, xnbVar2.b, z2, canvas, (xnbVar2.j1.getMeasuredWidth() / 2.0f) + f, (xnbVar2.j1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        xnbVar2.E2 = hnbVar;
                        hnbVar.setOnTouchListener(new s52((byte) 23));
                        xnbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xnbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(xnbVar2, b2));
                        xnbVar2.G2.addListener(new zmb(xnbVar2, (byte) 2));
                        xnbVar2.G2.setStartDelay(80L);
                        xnbVar2.G2.setDuration(z2 ? 320L : 450L);
                        xnbVar2.G2.setInterpolator(z2 ? a73.i : a73.h);
                        xnbVar2.G2.start();
                        xnbVar2.n.addView(xnbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new gmb(xnbVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
