// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uwc extends vwc {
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
    public uwc(uwc uwcVar, rt rtVar) {
        swc swcVar;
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
        this.c = uwcVar.c;
        this.d = uwcVar.d;
        this.e = uwcVar.e;
        this.f = uwcVar.f;
        this.g = uwcVar.g;
        this.h = uwcVar.h;
        this.i = uwcVar.i;
        String str = uwcVar.k;
        this.k = str;
        if (str != null) {
            rtVar.put(str, this);
        }
        matrix.set(uwcVar.j);
        ArrayList arrayList = uwcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof uwc) {
                this.b.add(new uwc((uwc) obj, rtVar));
            } else {
                if (obj instanceof twc) {
                    twc twcVar = (twc) obj;
                    twc twcVar2 = new twc(twcVar);
                    twcVar2.e = 0.0f;
                    twcVar2.g = 1.0f;
                    twcVar2.h = 1.0f;
                    twcVar2.i = 0.0f;
                    twcVar2.j = 1.0f;
                    twcVar2.k = 0.0f;
                    twcVar2.l = Paint.Cap.BUTT;
                    twcVar2.m = Paint.Join.MITER;
                    twcVar2.n = 4.0f;
                    twcVar2.d = twcVar.d;
                    twcVar2.e = twcVar.e;
                    twcVar2.g = twcVar.g;
                    twcVar2.f = twcVar.f;
                    twcVar2.c = twcVar.c;
                    twcVar2.h = twcVar.h;
                    twcVar2.i = twcVar.i;
                    twcVar2.j = twcVar.j;
                    twcVar2.k = twcVar.k;
                    twcVar2.l = twcVar.l;
                    twcVar2.m = twcVar.m;
                    twcVar2.n = twcVar.n;
                    swcVar = twcVar2;
                } else {
                    if (!(obj instanceof swc)) {
                        wzb.b("Unknown object in the tree!");
                        throw null;
                    }
                    swcVar = new swc((swc) obj);
                }
                this.b.add(swcVar);
                Object obj2 = swcVar.b;
                if (obj2 != null) {
                    rtVar.put(obj2, swcVar);
                }
            }
        }
    }

    @Override // vwc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((vwc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // vwc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((vwc) arrayList.get(i)).b(iArr);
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

    public uwc() {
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
