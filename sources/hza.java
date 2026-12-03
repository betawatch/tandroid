// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hza {
    public final iza a;
    public zxa d;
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

    public hza(iza izaVar) {
        this.a = izaVar;
    }

    public final void a(int i) {
        this.b.add(new gza(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        zxa zxaVar;
        boolean z = this.e;
        iza izaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                gza gzaVar = (gza) arrayList.get(this.c);
                this.c++;
                int i2 = gzaVar.a;
                int i3 = gzaVar.e;
                float f = gzaVar.b;
                byte b = gzaVar.d;
                int F = np8.F(i2);
                if (F == 0) {
                    p49 p49Var = gzaVar.h;
                    if (p49Var != null) {
                        p49Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    izaVar.d = (gzaVar.c * 0.01f) + izaVar.d;
                    izaVar.e = (f * 0.01f) + izaVar.e;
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
                    System.arraycopy(izaVar.c, 0, this.h, 0, 16);
                    float f2 = gzaVar.f;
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
                    this.j = izaVar.d;
                    this.k = izaVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        izaVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                mza mzaVar = gzaVar.g;
                int i4 = iza.K;
                ValueAnimator valueAnimator = izaVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    izaVar.H = null;
                }
                RectF rectF = new RectF();
                rectF.left = mzaVar.getX() - izaVar.getX();
                rectF.top = mzaVar.getY() - izaVar.getY();
                rectF.right = rectF.left + mzaVar.getWidth();
                rectF.bottom = rectF.top + mzaVar.getHeight();
                ol.C2(mzaVar);
                int childCount = izaVar.getChildCount();
                izaVar.addView(mzaVar, sye.e(64, 64, 17));
                izaVar.w.add(Integer.valueOf(i3));
                izaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                izaVar.y.put(Integer.valueOf(childCount), rectF);
                izaVar.G = childCount;
                izaVar.F = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                izaVar.H = ofFloat;
                ofFloat.addUpdateListener(new cja(izaVar, (byte) 8));
                izaVar.H.addListener(new qb9(izaVar, (byte) 20));
                izaVar.H.setDuration(b << 4);
                izaVar.H.setInterpolator(j63.h);
                izaVar.H.start();
                return;
            }
        }
        izaVar.I = null;
        if (this.e || (zxaVar = this.d) == null) {
            return;
        }
        zxaVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new gza(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new gza(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(mza mzaVar, int i, float f) {
        this.b.add(new gza(5, 0.0f, 0.0f, 32, i, f, mzaVar, null));
    }
}
