// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ilc extends jlc {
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
    public ilc(ilc ilcVar, ht htVar) {
        glc glcVar;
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
        this.c = ilcVar.c;
        this.d = ilcVar.d;
        this.e = ilcVar.e;
        this.f = ilcVar.f;
        this.g = ilcVar.g;
        this.h = ilcVar.h;
        this.i = ilcVar.i;
        String str = ilcVar.k;
        this.k = str;
        if (str != null) {
            htVar.put(str, this);
        }
        matrix.set(ilcVar.j);
        ArrayList arrayList = ilcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ilc) {
                this.b.add(new ilc((ilc) obj, htVar));
            } else {
                if (obj instanceof hlc) {
                    hlc hlcVar = (hlc) obj;
                    hlc hlcVar2 = new hlc(hlcVar);
                    hlcVar2.e = 0.0f;
                    hlcVar2.g = 1.0f;
                    hlcVar2.h = 1.0f;
                    hlcVar2.i = 0.0f;
                    hlcVar2.j = 1.0f;
                    hlcVar2.k = 0.0f;
                    hlcVar2.l = Paint.Cap.BUTT;
                    hlcVar2.m = Paint.Join.MITER;
                    hlcVar2.n = 4.0f;
                    hlcVar2.d = hlcVar.d;
                    hlcVar2.e = hlcVar.e;
                    hlcVar2.g = hlcVar.g;
                    hlcVar2.f = hlcVar.f;
                    hlcVar2.c = hlcVar.c;
                    hlcVar2.h = hlcVar.h;
                    hlcVar2.i = hlcVar.i;
                    hlcVar2.j = hlcVar.j;
                    hlcVar2.k = hlcVar.k;
                    hlcVar2.l = hlcVar.l;
                    hlcVar2.m = hlcVar.m;
                    hlcVar2.n = hlcVar.n;
                    glcVar = hlcVar2;
                } else {
                    if (!(obj instanceof glc)) {
                        fpb.c("Unknown object in the tree!");
                        throw null;
                    }
                    glcVar = new glc((glc) obj);
                }
                this.b.add(glcVar);
                Object obj2 = glcVar.b;
                if (obj2 != null) {
                    htVar.put(obj2, glcVar);
                }
            }
        }
    }

    @Override // jlc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((jlc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // jlc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((jlc) arrayList.get(i)).b(iArr);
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

    public ilc() {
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
