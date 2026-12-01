// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oya {
    public final pya a;
    public gxa d;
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

    public oya(pya pyaVar) {
        this.a = pyaVar;
    }

    public final void a(int i) {
        this.b.add(new nya(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        gxa gxaVar;
        boolean z = this.e;
        pya pyaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                nya nyaVar = (nya) arrayList.get(this.c);
                this.c++;
                int i2 = nyaVar.a;
                int i3 = nyaVar.e;
                float f = nyaVar.b;
                byte b = nyaVar.d;
                int F = yo8.F(i2);
                if (F == 0) {
                    q79 q79Var = nyaVar.h;
                    if (q79Var != null) {
                        q79Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    pyaVar.d = (nyaVar.c * 0.01f) + pyaVar.d;
                    pyaVar.e = (f * 0.01f) + pyaVar.e;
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
                    System.arraycopy(pyaVar.c, 0, this.h, 0, 16);
                    float f2 = nyaVar.f;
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
                    this.j = pyaVar.d;
                    this.k = pyaVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        pyaVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                tya tyaVar = nyaVar.g;
                int i4 = pya.K;
                ValueAnimator valueAnimator = pyaVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    pyaVar.H = null;
                }
                RectF rectF = new RectF();
                rectF.left = tyaVar.getX() - pyaVar.getX();
                rectF.top = tyaVar.getY() - pyaVar.getY();
                rectF.right = rectF.left + tyaVar.getWidth();
                rectF.bottom = rectF.top + tyaVar.getHeight();
                gl.C2(tyaVar);
                int childCount = pyaVar.getChildCount();
                pyaVar.addView(tyaVar, uxe.e(64, 64, 17));
                pyaVar.w.add(Integer.valueOf(i3));
                pyaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                pyaVar.y.put(Integer.valueOf(childCount), rectF);
                pyaVar.G = childCount;
                pyaVar.F = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                pyaVar.H = ofFloat;
                ofFloat.addUpdateListener(new mia(pyaVar, (byte) 8));
                pyaVar.H.addListener(new ya9(pyaVar, (byte) 20));
                pyaVar.H.setDuration(b << 4);
                pyaVar.H.setInterpolator(q53.h);
                pyaVar.H.start();
                return;
            }
        }
        pyaVar.I = null;
        if (this.e || (gxaVar = this.d) == null) {
            return;
        }
        gxaVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new nya(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new nya(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(tya tyaVar, int i, float f) {
        this.b.add(new nya(5, 0.0f, 0.0f, 32, i, f, tyaVar, null));
    }
}
