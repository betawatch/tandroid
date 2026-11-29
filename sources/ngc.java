// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ngc extends ogc {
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
    public ngc(ngc ngcVar, qt qtVar) {
        lgc lgcVar;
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
        this.c = ngcVar.c;
        this.d = ngcVar.d;
        this.e = ngcVar.e;
        this.f = ngcVar.f;
        this.g = ngcVar.g;
        this.h = ngcVar.h;
        this.i = ngcVar.i;
        String str = ngcVar.k;
        this.k = str;
        if (str != null) {
            qtVar.put(str, this);
        }
        matrix.set(ngcVar.j);
        ArrayList arrayList = ngcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ngc) {
                this.b.add(new ngc((ngc) obj, qtVar));
            } else {
                if (obj instanceof mgc) {
                    mgc mgcVar = (mgc) obj;
                    mgc mgcVar2 = new mgc(mgcVar);
                    mgcVar2.e = 0.0f;
                    mgcVar2.g = 1.0f;
                    mgcVar2.h = 1.0f;
                    mgcVar2.i = 0.0f;
                    mgcVar2.j = 1.0f;
                    mgcVar2.k = 0.0f;
                    mgcVar2.l = Paint.Cap.BUTT;
                    mgcVar2.m = Paint.Join.MITER;
                    mgcVar2.n = 4.0f;
                    mgcVar2.d = mgcVar.d;
                    mgcVar2.e = mgcVar.e;
                    mgcVar2.g = mgcVar.g;
                    mgcVar2.f = mgcVar.f;
                    mgcVar2.c = mgcVar.c;
                    mgcVar2.h = mgcVar.h;
                    mgcVar2.i = mgcVar.i;
                    mgcVar2.j = mgcVar.j;
                    mgcVar2.k = mgcVar.k;
                    mgcVar2.l = mgcVar.l;
                    mgcVar2.m = mgcVar.m;
                    mgcVar2.n = mgcVar.n;
                    lgcVar = mgcVar2;
                } else {
                    if (!(obj instanceof lgc)) {
                        okb.g("Unknown object in the tree!");
                        throw null;
                    }
                    lgcVar = new lgc((lgc) obj);
                }
                this.b.add(lgcVar);
                Object obj2 = lgcVar.b;
                if (obj2 != null) {
                    qtVar.put(obj2, lgcVar);
                }
            }
        }
    }

    @Override // ogc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ogc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // ogc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((ogc) arrayList.get(i)).b(iArr);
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

    public ngc() {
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
