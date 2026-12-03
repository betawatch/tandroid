// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ljc extends mjc {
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
    public ljc(ljc ljcVar, bt btVar) {
        jjc jjcVar;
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
        this.c = ljcVar.c;
        this.d = ljcVar.d;
        this.e = ljcVar.e;
        this.f = ljcVar.f;
        this.g = ljcVar.g;
        this.h = ljcVar.h;
        this.i = ljcVar.i;
        String str = ljcVar.k;
        this.k = str;
        if (str != null) {
            btVar.put(str, this);
        }
        matrix.set(ljcVar.j);
        ArrayList arrayList = ljcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ljc) {
                this.b.add(new ljc((ljc) obj, btVar));
            } else {
                if (obj instanceof kjc) {
                    kjc kjcVar = (kjc) obj;
                    kjc kjcVar2 = new kjc(kjcVar);
                    kjcVar2.e = 0.0f;
                    kjcVar2.g = 1.0f;
                    kjcVar2.h = 1.0f;
                    kjcVar2.i = 0.0f;
                    kjcVar2.j = 1.0f;
                    kjcVar2.k = 0.0f;
                    kjcVar2.l = Paint.Cap.BUTT;
                    kjcVar2.m = Paint.Join.MITER;
                    kjcVar2.n = 4.0f;
                    kjcVar2.d = kjcVar.d;
                    kjcVar2.e = kjcVar.e;
                    kjcVar2.g = kjcVar.g;
                    kjcVar2.f = kjcVar.f;
                    kjcVar2.c = kjcVar.c;
                    kjcVar2.h = kjcVar.h;
                    kjcVar2.i = kjcVar.i;
                    kjcVar2.j = kjcVar.j;
                    kjcVar2.k = kjcVar.k;
                    kjcVar2.l = kjcVar.l;
                    kjcVar2.m = kjcVar.m;
                    kjcVar2.n = kjcVar.n;
                    jjcVar = kjcVar2;
                } else {
                    if (!(obj instanceof jjc)) {
                        jnb.g("Unknown object in the tree!");
                        throw null;
                    }
                    jjcVar = new jjc((jjc) obj);
                }
                this.b.add(jjcVar);
                Object obj2 = jjcVar.b;
                if (obj2 != null) {
                    btVar.put(obj2, jjcVar);
                }
            }
        }
    }

    @Override // mjc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((mjc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // mjc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((mjc) arrayList.get(i)).b(iArr);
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

    public ljc() {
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
