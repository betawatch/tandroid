// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tnc extends unc {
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
    public tnc(tnc tncVar, pt ptVar) {
        rnc rncVar;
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
        this.c = tncVar.c;
        this.d = tncVar.d;
        this.e = tncVar.e;
        this.f = tncVar.f;
        this.g = tncVar.g;
        this.h = tncVar.h;
        this.i = tncVar.i;
        String str = tncVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(tncVar.j);
        ArrayList arrayList = tncVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof tnc) {
                this.b.add(new tnc((tnc) obj, ptVar));
            } else {
                if (obj instanceof snc) {
                    snc sncVar = (snc) obj;
                    snc sncVar2 = new snc(sncVar);
                    sncVar2.e = 0.0f;
                    sncVar2.g = 1.0f;
                    sncVar2.h = 1.0f;
                    sncVar2.i = 0.0f;
                    sncVar2.j = 1.0f;
                    sncVar2.k = 0.0f;
                    sncVar2.l = Paint.Cap.BUTT;
                    sncVar2.m = Paint.Join.MITER;
                    sncVar2.n = 4.0f;
                    sncVar2.d = sncVar.d;
                    sncVar2.e = sncVar.e;
                    sncVar2.g = sncVar.g;
                    sncVar2.f = sncVar.f;
                    sncVar2.c = sncVar.c;
                    sncVar2.h = sncVar.h;
                    sncVar2.i = sncVar.i;
                    sncVar2.j = sncVar.j;
                    sncVar2.k = sncVar.k;
                    sncVar2.l = sncVar.l;
                    sncVar2.m = sncVar.m;
                    sncVar2.n = sncVar.n;
                    rncVar = sncVar2;
                } else {
                    if (!(obj instanceof rnc)) {
                        prb.b("Unknown object in the tree!");
                        throw null;
                    }
                    rncVar = new rnc((rnc) obj);
                }
                this.b.add(rncVar);
                Object obj2 = rncVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, rncVar);
                }
            }
        }
    }

    @Override // unc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((unc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // unc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((unc) arrayList.get(i)).b(iArr);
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

    public tnc() {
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
