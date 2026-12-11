// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tlc extends ulc {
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
    public tlc(tlc tlcVar, ot otVar) {
        rlc rlcVar;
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
        this.c = tlcVar.c;
        this.d = tlcVar.d;
        this.e = tlcVar.e;
        this.f = tlcVar.f;
        this.g = tlcVar.g;
        this.h = tlcVar.h;
        this.i = tlcVar.i;
        String str = tlcVar.k;
        this.k = str;
        if (str != null) {
            otVar.put(str, this);
        }
        matrix.set(tlcVar.j);
        ArrayList arrayList = tlcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof tlc) {
                this.b.add(new tlc((tlc) obj, otVar));
            } else {
                if (obj instanceof slc) {
                    slc slcVar = (slc) obj;
                    slc slcVar2 = new slc(slcVar);
                    slcVar2.e = 0.0f;
                    slcVar2.g = 1.0f;
                    slcVar2.h = 1.0f;
                    slcVar2.i = 0.0f;
                    slcVar2.j = 1.0f;
                    slcVar2.k = 0.0f;
                    slcVar2.l = Paint.Cap.BUTT;
                    slcVar2.m = Paint.Join.MITER;
                    slcVar2.n = 4.0f;
                    slcVar2.d = slcVar.d;
                    slcVar2.e = slcVar.e;
                    slcVar2.g = slcVar.g;
                    slcVar2.f = slcVar.f;
                    slcVar2.c = slcVar.c;
                    slcVar2.h = slcVar.h;
                    slcVar2.i = slcVar.i;
                    slcVar2.j = slcVar.j;
                    slcVar2.k = slcVar.k;
                    slcVar2.l = slcVar.l;
                    slcVar2.m = slcVar.m;
                    slcVar2.n = slcVar.n;
                    rlcVar = slcVar2;
                } else {
                    if (!(obj instanceof rlc)) {
                        xpb.d("Unknown object in the tree!");
                        throw null;
                    }
                    rlcVar = new rlc((rlc) obj);
                }
                this.b.add(rlcVar);
                Object obj2 = rlcVar.b;
                if (obj2 != null) {
                    otVar.put(obj2, rlcVar);
                }
            }
        }
    }

    @Override // ulc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ulc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // ulc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((ulc) arrayList.get(i)).b(iArr);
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

    public tlc() {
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
