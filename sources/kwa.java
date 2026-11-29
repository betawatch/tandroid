// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kwa {
    public final lwa a;
    public gwa d;
    public int f;
    public byte g;
    public float j;
    public float k;
    public final ArrayList b = new ArrayList();
    public int c = 0;
    public boolean e = false;
    public final float[] h = new float[16];
    public float[] i = new float[16];
    public boolean l = false;

    public kwa(lwa lwaVar) {
        this.a = lwaVar;
    }

    public final void a(int i) {
        this.b.add(new jwa(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        gwa gwaVar;
        boolean z = this.e;
        lwa lwaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                jwa jwaVar = (jwa) arrayList.get(this.c);
                this.c++;
                int i2 = jwaVar.a;
                int i3 = jwaVar.e;
                float f = jwaVar.b;
                byte b = jwaVar.d;
                int F = um8.F(i2);
                if (F == 0) {
                    p59 p59Var = jwaVar.h;
                    if (p59Var != null) {
                        p59Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    lwaVar.d = (jwaVar.c * 0.01f) + lwaVar.d;
                    lwaVar.e = (f * 0.01f) + lwaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                if (F == 2) {
                    this.f = b;
                    this.g = b;
                    return;
                }
                if (F == 3) {
                    System.arraycopy(lwaVar.c, 0, this.h, 0, 16);
                    float f2 = jwaVar.f;
                    float[] fArr = new float[16];
                    Matrix.setIdentityM(fArr, 0);
                    if (f2 != 0.0f) {
                        Matrix.rotateM(fArr, 0, -f2, 0.0f, 0.0f, 1.0f);
                    }
                    if (i3 == 0) {
                        Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 1.0f, 0.0f);
                    } else if (i3 == 1) {
                        Matrix.rotateM(fArr, 0, -90.0f, 0.0f, 1.0f, 0.0f);
                    } else if (i3 == 2) {
                        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
                    } else if (i3 == 3) {
                        Matrix.rotateM(fArr, 0, -90.0f, 1.0f, 0.0f, 0.0f);
                    } else if (i3 == 4) {
                        Matrix.rotateM(fArr, 0, 180.0f, 0.0f, 1.0f, 0.0f);
                    }
                    this.i = fArr;
                    this.g = b;
                    this.f = b;
                    this.j = lwaVar.d;
                    this.k = lwaVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        lwaVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                pwa pwaVar = jwaVar.g;
                int i4 = lwa.K;
                ValueAnimator valueAnimator = lwaVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    lwaVar.H = null;
                }
                RectF rectF = new RectF();
                rectF.left = pwaVar.getX() - lwaVar.getX();
                rectF.top = pwaVar.getY() - lwaVar.getY();
                rectF.right = rectF.left + pwaVar.getWidth();
                rectF.bottom = rectF.top + pwaVar.getHeight();
                hm.B2(pwaVar);
                int childCount = lwaVar.getChildCount();
                lwaVar.addView(pwaVar, dve.e(64, 64, 17));
                lwaVar.w.add(Integer.valueOf(i3));
                lwaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                lwaVar.y.put(Integer.valueOf(childCount), rectF);
                lwaVar.G = childCount;
                lwaVar.F = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                lwaVar.H = ofFloat;
                ofFloat.addUpdateListener(new pia(lwaVar, (byte) 6));
                lwaVar.H.addListener(new z89(lwaVar, (byte) 20));
                lwaVar.H.setDuration(b << 4);
                lwaVar.H.setInterpolator(r53.h);
                lwaVar.H.start();
                return;
            }
        }
        lwaVar.I = null;
        if (this.e || (gwaVar = this.d) == null) {
            return;
        }
        gwaVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new jwa(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new jwa(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(pwa pwaVar, int i, float f) {
        this.b.add(new jwa(5, 0.0f, 0.0f, 32, i, f, pwaVar, null));
    }
}
