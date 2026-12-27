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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dtb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ dtb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.l0(-1, false, true);
                break;
            case 1:
                nubVar.l0(-1, false, true);
                break;
            case 2:
                if (!nubVar.W1) {
                    nubVar.L();
                    break;
                }
                break;
            case 3:
                vqb vqbVar = nubVar.O1;
                if (vqbVar != null && !nubVar.W1) {
                    vqbVar.Y = !vqbVar.Y;
                    ArrayList arrayList = vqbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((vqb) obj).Y = nubVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(nubVar.O1.y);
                    vqb vqbVar2 = nubVar.O1;
                    boolean z = vqbVar2.o0 != null;
                    if (nubVar.k0 == -1) {
                        ls5 ls5Var = nubVar.o1;
                        if (vqbVar2.Y) {
                            M0 = oo6.M0((!isEmpty || z) ? 2131744042 : 2131743910, null);
                        } else {
                            M0 = oo6.M0((!isEmpty || z) ? 2131744041 : 2131743909, null);
                        }
                        ls5Var.w(M0, nubVar.o1.c0);
                        nubVar.o1.y();
                    }
                    nubVar.f0(nubVar.O1.Y, true);
                    nubVar.b1.b();
                    break;
                }
                break;
            case 4:
                boolean j = nubVar.b1.j();
                nubVar.b1.x(-9982, j);
                ((hv8) nubVar.n1.c).a(!j, true);
                break;
            case 5:
                if (nubVar.F0 != null && !nubVar.W1) {
                    String B = nubVar.B();
                    String E = nubVar.E();
                    if (B != null && !B.equals(E)) {
                        stb stbVar = nubVar.F0;
                        if (stbVar != null && stbVar.getCameraSession() != null) {
                            if (!nubVar.F0.isFrontface() || nubVar.F0.getCameraSession().hasFlashModes()) {
                                nubVar.F0.getCameraSession().setCurrentFlashMode(E);
                            } else {
                                int indexOf = nubVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    nubVar.x2 = indexOf;
                                    wp7.g1().edit().putInt("frontflash", nubVar.x2).apply();
                                }
                            }
                        }
                        nubVar.e0(E);
                        break;
                    }
                }
                break;
            case 6:
                stb stbVar2 = nubVar.F0;
                if (stbVar2 != null && nubVar.j0 == 0) {
                    stbVar2.toggleDual();
                    nubVar.J0.setValue(nubVar.F0.isDual());
                    nubVar.J0.setContentDescription(oo6.M0(nubVar.F0.isDual() ? 2131754882 : 2131754883, null));
                    nubVar.p1.f(true);
                    wp7.g1().edit().putInt("storydualhint", 2).apply();
                    if (nubVar.q1.c0) {
                        wp7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    nubVar.q1.f(true);
                    break;
                }
                break;
            case 7:
                if (nubVar.j0 == 0 && !nubVar.e2) {
                    stb stbVar3 = nubVar.F0;
                    if (stbVar3 != null && stbVar3.isDual()) {
                        nubVar.F0.toggleDual();
                    }
                    if (!nubVar.M0.e && !nubVar.E0.i()) {
                        nubVar.E0.o(nubVar.D0);
                        nubVar.M0.setSelected(nubVar.D0);
                        nubVar.K0.a(new jp2(nubVar.D0, false), true);
                        nubVar.K0.setSelected(true);
                        stb stbVar4 = nubVar.F0;
                        if (stbVar4 != null) {
                            stbVar4.recordHevc = !nubVar.E0.i();
                        }
                        j35 j35Var = nubVar.Q0;
                        if (j35Var != null) {
                            j35Var.setMultipleOnClick(nubVar.E0.i());
                            nubVar.Q0.setMaxCount(Math.min(10, ip2.b() - nubVar.E0.getFilledCount()));
                        }
                    }
                    nubVar.M0.a(!r0.e, true);
                    nubVar.m0(true);
                    break;
                }
                break;
            case 8:
                nubVar.E0.o(null);
                nubVar.E0.b();
                nubVar.M0.setSelected((ip2) null);
                stb stbVar5 = nubVar.F0;
                if (stbVar5 != null) {
                    stbVar5.recordHevc = !nubVar.E0.i();
                }
                nubVar.M0.a(false, true);
                nubVar.m0(true);
                j35 j35Var2 = nubVar.Q0;
                if (j35Var2 != null) {
                    j35Var2.setMultipleOnClick(nubVar.E0.i());
                    nubVar.Q0.setMaxCount(Math.min(10, ip2.b() - nubVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 9:
                nubVar.k0();
                break;
            case 10:
                stb stbVar6 = nubVar.F0;
                if (stbVar6 != null && !nubVar.W1 && !nubVar.T1 && stbVar6.isInited() && nubVar.j0 == 0) {
                    nubVar.F0.switchCamera();
                    nubVar.S0.d(180.0f);
                    wp7.g1().edit().putBoolean("stories_camera", nubVar.F0.isFrontface()).apply();
                    boolean q0 = nubVar.q0();
                    ft4 ft4Var = nubVar.s;
                    if (!q0) {
                        ft4Var.d();
                        break;
                    } else {
                        ft4Var.c(null);
                        break;
                    }
                }
                break;
            case 11:
                nubVar.k0();
                break;
            case 12:
                vqb vqbVar3 = nubVar.O1;
                if (vqbVar3 != null) {
                    vqbVar3.f0 = true;
                    vqbVar3.e0 = nubVar.Q1;
                    nubVar.X();
                    vqb vqbVar4 = nubVar.O1;
                    if (vqbVar4 != null && !vqbVar4.b0) {
                        an.i3(new vsb(nubVar, (byte) 28), 400L);
                        break;
                    }
                }
                break;
            case 13:
                if (nubVar.w2) {
                    nubVar.a0(true);
                    break;
                }
                break;
            default:
                nub nubVar2 = this.b;
                if (nubVar2.O1 != null && nubVar2.H2 == null && nubVar2.m1 != null) {
                    ValueAnimator valueAnimator = nubVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = nubVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(nubVar2.n.getWidth(), nubVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        nubVar2.m1.setAlpha(0.0f);
                        cub cubVar = nubVar2.b1;
                        if (cubVar != null) {
                            cubVar.k0 = true;
                        }
                        rtb rtbVar = nubVar2.z1;
                        if (rtbVar != null) {
                            rtbVar.m0 = true;
                        }
                        nubVar2.n.draw(canvas);
                        cub cubVar2 = nubVar2.b1;
                        if (cubVar2 != null) {
                            cubVar2.k0 = false;
                        }
                        rtb rtbVar2 = nubVar2.z1;
                        if (rtbVar2 != null) {
                            rtbVar2.m0 = false;
                        }
                        nubVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        nubVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        xtb xtbVar = new xtb(nubVar2, nubVar2.b, z2, canvas, (nubVar2.m1.getMeasuredWidth() / 2.0f) + f, (nubVar2.m1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2);
                        nubVar2.H2 = xtbVar;
                        xtbVar.setOnTouchListener(new p72((byte) 23));
                        nubVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        nubVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new ek1(nubVar2, b2));
                        nubVar2.J2.addListener(new otb(nubVar2, (byte) 2));
                        nubVar2.J2.setStartDelay(80L);
                        nubVar2.J2.setDuration(z2 ? 320L : 450L);
                        nubVar2.J2.setInterpolator(z2 ? c93.i : c93.h);
                        nubVar2.J2.start();
                        nubVar2.n.addView(nubVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new vsb(nubVar2, (byte) 4));
                        break;
                    }
                }
                break;
        }
    }
}
