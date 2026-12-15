// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class g3b {
    public final h3b a;
    public x1b d;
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

    public g3b(h3b h3bVar) {
        this.a = h3bVar;
    }

    public final void a(int i) {
        this.b.add(new f3b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        x1b x1bVar;
        boolean z = this.e;
        h3b h3bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                f3b f3bVar = (f3b) arrayList.get(this.c);
                this.c++;
                int i2 = f3bVar.a;
                int i3 = f3bVar.e;
                float f = f3bVar.b;
                byte b = f3bVar.d;
                int F = zs8.F(i2);
                if (F == 0) {
                    i09 i09Var = f3bVar.h;
                    if (i09Var != null) {
                        i09Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    h3bVar.d = (f3bVar.c * 0.01f) + h3bVar.d;
                    h3bVar.e = (f * 0.01f) + h3bVar.e;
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
                    System.arraycopy(h3bVar.c, 0, this.h, 0, 16);
                    float f2 = f3bVar.f;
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
                    this.j = h3bVar.d;
                    this.k = h3bVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        h3bVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                l3b l3bVar = f3bVar.g;
                int i4 = h3b.K;
                ValueAnimator valueAnimator = h3bVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    h3bVar.H = null;
                }
                RectF rectF = new RectF();
                rectF.left = l3bVar.getX() - h3bVar.getX();
                rectF.top = l3bVar.getY() - h3bVar.getY();
                rectF.right = rectF.left + l3bVar.getWidth();
                rectF.bottom = rectF.top + l3bVar.getHeight();
                bm.E2(l3bVar);
                int childCount = h3bVar.getChildCount();
                h3bVar.addView(l3bVar, x2f.e(64, 64, 17));
                h3bVar.w.add(Integer.valueOf(i3));
                h3bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                h3bVar.y.put(Integer.valueOf(childCount), rectF);
                h3bVar.G = childCount;
                h3bVar.F = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                h3bVar.H = ofFloat;
                ofFloat.addUpdateListener(new aaa(h3bVar, (byte) 15));
                h3bVar.H.addListener(new w09(h3bVar, (byte) 27));
                h3bVar.H.setDuration(b << 4);
                h3bVar.H.setInterpolator(f73.h);
                h3bVar.H.start();
                return;
            }
        }
        h3bVar.I = null;
        if (this.e || (x1bVar = this.d) == null) {
            return;
        }
        x1bVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new f3b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new f3b(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(l3b l3bVar, int i, float f) {
        this.b.add(new f3b(5, 0.0f, 0.0f, 32, i, f, l3bVar, null));
    }
}
