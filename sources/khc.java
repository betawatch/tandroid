// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class khc extends lhc {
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
    public khc(khc khcVar, ps psVar) {
        ihc ihcVar;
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
        this.c = khcVar.c;
        this.d = khcVar.d;
        this.e = khcVar.e;
        this.f = khcVar.f;
        this.g = khcVar.g;
        this.h = khcVar.h;
        this.i = khcVar.i;
        String str = khcVar.k;
        this.k = str;
        if (str != null) {
            psVar.put(str, this);
        }
        matrix.set(khcVar.j);
        ArrayList arrayList = khcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof khc) {
                this.b.add(new khc((khc) obj, psVar));
            } else {
                if (obj instanceof jhc) {
                    jhc jhcVar = (jhc) obj;
                    jhc jhcVar2 = new jhc(jhcVar);
                    jhcVar2.e = 0.0f;
                    jhcVar2.g = 1.0f;
                    jhcVar2.h = 1.0f;
                    jhcVar2.i = 0.0f;
                    jhcVar2.j = 1.0f;
                    jhcVar2.k = 0.0f;
                    jhcVar2.l = Paint.Cap.BUTT;
                    jhcVar2.m = Paint.Join.MITER;
                    jhcVar2.n = 4.0f;
                    jhcVar2.d = jhcVar.d;
                    jhcVar2.e = jhcVar.e;
                    jhcVar2.g = jhcVar.g;
                    jhcVar2.f = jhcVar.f;
                    jhcVar2.c = jhcVar.c;
                    jhcVar2.h = jhcVar.h;
                    jhcVar2.i = jhcVar.i;
                    jhcVar2.j = jhcVar.j;
                    jhcVar2.k = jhcVar.k;
                    jhcVar2.l = jhcVar.l;
                    jhcVar2.m = jhcVar.m;
                    jhcVar2.n = jhcVar.n;
                    ihcVar = jhcVar2;
                } else {
                    if (!(obj instanceof ihc)) {
                        llb.g("Unknown object in the tree!");
                        throw null;
                    }
                    ihcVar = new ihc((ihc) obj);
                }
                this.b.add(ihcVar);
                Object obj2 = ihcVar.b;
                if (obj2 != null) {
                    psVar.put(obj2, ihcVar);
                }
            }
        }
    }

    @Override // lhc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((lhc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // lhc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((lhc) arrayList.get(i)).b(iArr);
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

    public khc() {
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
