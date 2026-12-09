// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cmc extends dmc {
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
    public cmc(cmc cmcVar, ot otVar) {
        amc amcVar;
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
        this.c = cmcVar.c;
        this.d = cmcVar.d;
        this.e = cmcVar.e;
        this.f = cmcVar.f;
        this.g = cmcVar.g;
        this.h = cmcVar.h;
        this.i = cmcVar.i;
        String str = cmcVar.k;
        this.k = str;
        if (str != null) {
            otVar.put(str, this);
        }
        matrix.set(cmcVar.j);
        ArrayList arrayList = cmcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof cmc) {
                this.b.add(new cmc((cmc) obj, otVar));
            } else {
                if (obj instanceof bmc) {
                    bmc bmcVar = (bmc) obj;
                    bmc bmcVar2 = new bmc(bmcVar);
                    bmcVar2.e = 0.0f;
                    bmcVar2.g = 1.0f;
                    bmcVar2.h = 1.0f;
                    bmcVar2.i = 0.0f;
                    bmcVar2.j = 1.0f;
                    bmcVar2.k = 0.0f;
                    bmcVar2.l = Paint.Cap.BUTT;
                    bmcVar2.m = Paint.Join.MITER;
                    bmcVar2.n = 4.0f;
                    bmcVar2.d = bmcVar.d;
                    bmcVar2.e = bmcVar.e;
                    bmcVar2.g = bmcVar.g;
                    bmcVar2.f = bmcVar.f;
                    bmcVar2.c = bmcVar.c;
                    bmcVar2.h = bmcVar.h;
                    bmcVar2.i = bmcVar.i;
                    bmcVar2.j = bmcVar.j;
                    bmcVar2.k = bmcVar.k;
                    bmcVar2.l = bmcVar.l;
                    bmcVar2.m = bmcVar.m;
                    bmcVar2.n = bmcVar.n;
                    amcVar = bmcVar2;
                } else {
                    if (!(obj instanceof amc)) {
                        bqb.d("Unknown object in the tree!");
                        throw null;
                    }
                    amcVar = new amc((amc) obj);
                }
                this.b.add(amcVar);
                Object obj2 = amcVar.b;
                if (obj2 != null) {
                    otVar.put(obj2, amcVar);
                }
            }
        }
    }

    @Override // dmc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((dmc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // dmc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((dmc) arrayList.get(i)).b(iArr);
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

    public cmc() {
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
