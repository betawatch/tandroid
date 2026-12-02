// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mjc extends njc {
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
    public mjc(mjc mjcVar, bt btVar) {
        kjc kjcVar;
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
        this.c = mjcVar.c;
        this.d = mjcVar.d;
        this.e = mjcVar.e;
        this.f = mjcVar.f;
        this.g = mjcVar.g;
        this.h = mjcVar.h;
        this.i = mjcVar.i;
        String str = mjcVar.k;
        this.k = str;
        if (str != null) {
            btVar.put(str, this);
        }
        matrix.set(mjcVar.j);
        ArrayList arrayList = mjcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof mjc) {
                this.b.add(new mjc((mjc) obj, btVar));
            } else {
                if (obj instanceof ljc) {
                    ljc ljcVar = (ljc) obj;
                    ljc ljcVar2 = new ljc(ljcVar);
                    ljcVar2.e = 0.0f;
                    ljcVar2.g = 1.0f;
                    ljcVar2.h = 1.0f;
                    ljcVar2.i = 0.0f;
                    ljcVar2.j = 1.0f;
                    ljcVar2.k = 0.0f;
                    ljcVar2.l = Paint.Cap.BUTT;
                    ljcVar2.m = Paint.Join.MITER;
                    ljcVar2.n = 4.0f;
                    ljcVar2.d = ljcVar.d;
                    ljcVar2.e = ljcVar.e;
                    ljcVar2.g = ljcVar.g;
                    ljcVar2.f = ljcVar.f;
                    ljcVar2.c = ljcVar.c;
                    ljcVar2.h = ljcVar.h;
                    ljcVar2.i = ljcVar.i;
                    ljcVar2.j = ljcVar.j;
                    ljcVar2.k = ljcVar.k;
                    ljcVar2.l = ljcVar.l;
                    ljcVar2.m = ljcVar.m;
                    ljcVar2.n = ljcVar.n;
                    kjcVar = ljcVar2;
                } else {
                    if (!(obj instanceof kjc)) {
                        knb.g("Unknown object in the tree!");
                        throw null;
                    }
                    kjcVar = new kjc((kjc) obj);
                }
                this.b.add(kjcVar);
                Object obj2 = kjcVar.b;
                if (obj2 != null) {
                    btVar.put(obj2, kjcVar);
                }
            }
        }
    }

    @Override // njc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((njc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // njc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((njc) arrayList.get(i)).b(iArr);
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

    public mjc() {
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
