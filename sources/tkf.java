// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tkf extends ukf {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    /* JADX WARN: Multi-variable type inference failed */
    public tkf(tkf tkfVar, cu cuVar) {
        rkf rkfVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = tkfVar.c;
        this.d = tkfVar.d;
        this.e = tkfVar.e;
        this.f = tkfVar.f;
        this.g = tkfVar.g;
        this.h = tkfVar.h;
        this.i = tkfVar.i;
        String str = tkfVar.k;
        this.k = str;
        if (str != null) {
            cuVar.put(str, this);
        }
        matrix.set(tkfVar.j);
        ArrayList arrayList = tkfVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof tkf) {
                this.b.add(new tkf((tkf) obj, cuVar));
            } else {
                if (obj instanceof skf) {
                    skf skfVar = (skf) obj;
                    skf skfVar2 = new skf(skfVar);
                    skfVar2.e = 0.0f;
                    skfVar2.g = 1.0f;
                    skfVar2.h = 1.0f;
                    skfVar2.i = 0.0f;
                    skfVar2.j = 1.0f;
                    skfVar2.k = 0.0f;
                    skfVar2.l = Paint.Cap.BUTT;
                    skfVar2.m = Paint.Join.MITER;
                    skfVar2.n = 4.0f;
                    skfVar2.d = skfVar.d;
                    skfVar2.e = skfVar.e;
                    skfVar2.g = skfVar.g;
                    skfVar2.f = skfVar.f;
                    skfVar2.c = skfVar.c;
                    skfVar2.h = skfVar.h;
                    skfVar2.i = skfVar.i;
                    skfVar2.j = skfVar.j;
                    skfVar2.k = skfVar.k;
                    skfVar2.l = skfVar.l;
                    skfVar2.m = skfVar.m;
                    skfVar2.n = skfVar.n;
                    rkfVar = skfVar2;
                } else {
                    if (!(obj instanceof rkf)) {
                        une.b("Unknown object in the tree!");
                        throw null;
                    }
                    rkfVar = new rkf((rkf) obj);
                }
                this.b.add(rkfVar);
                Object obj2 = rkfVar.b;
                if (obj2 != null) {
                    cuVar.put(obj2, rkfVar);
                }
            }
        }
    }

    @Override // ukf
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ukf) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // ukf
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((ukf) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public tkf() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
