// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class skf extends tkf {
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
    public skf(skf skfVar, cu cuVar) {
        qkf qkfVar;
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
        this.c = skfVar.c;
        this.d = skfVar.d;
        this.e = skfVar.e;
        this.f = skfVar.f;
        this.g = skfVar.g;
        this.h = skfVar.h;
        this.i = skfVar.i;
        String str = skfVar.k;
        this.k = str;
        if (str != null) {
            cuVar.put(str, this);
        }
        matrix.set(skfVar.j);
        ArrayList arrayList = skfVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof skf) {
                this.b.add(new skf((skf) obj, cuVar));
            } else {
                if (obj instanceof rkf) {
                    rkf rkfVar = (rkf) obj;
                    rkf rkfVar2 = new rkf(rkfVar);
                    rkfVar2.e = 0.0f;
                    rkfVar2.g = 1.0f;
                    rkfVar2.h = 1.0f;
                    rkfVar2.i = 0.0f;
                    rkfVar2.j = 1.0f;
                    rkfVar2.k = 0.0f;
                    rkfVar2.l = Paint.Cap.BUTT;
                    rkfVar2.m = Paint.Join.MITER;
                    rkfVar2.n = 4.0f;
                    rkfVar2.d = rkfVar.d;
                    rkfVar2.e = rkfVar.e;
                    rkfVar2.g = rkfVar.g;
                    rkfVar2.f = rkfVar.f;
                    rkfVar2.c = rkfVar.c;
                    rkfVar2.h = rkfVar.h;
                    rkfVar2.i = rkfVar.i;
                    rkfVar2.j = rkfVar.j;
                    rkfVar2.k = rkfVar.k;
                    rkfVar2.l = rkfVar.l;
                    rkfVar2.m = rkfVar.m;
                    rkfVar2.n = rkfVar.n;
                    qkfVar = rkfVar2;
                } else {
                    if (!(obj instanceof qkf)) {
                        fce.b("Unknown object in the tree!");
                        throw null;
                    }
                    qkfVar = new qkf((qkf) obj);
                }
                this.b.add(qkfVar);
                Object obj2 = qkfVar.b;
                if (obj2 != null) {
                    cuVar.put(obj2, qkfVar);
                }
            }
        }
    }

    @Override // tkf
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((tkf) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // tkf
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((tkf) arrayList.get(i)).b(iArr);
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

    public skf() {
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
