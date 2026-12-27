// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ahe extends bhe {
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
    public ahe(ahe aheVar, pu puVar) {
        yge ygeVar;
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
        this.c = aheVar.c;
        this.d = aheVar.d;
        this.e = aheVar.e;
        this.f = aheVar.f;
        this.g = aheVar.g;
        this.h = aheVar.h;
        this.i = aheVar.i;
        String str = aheVar.k;
        this.k = str;
        if (str != null) {
            puVar.put(str, this);
        }
        matrix.set(aheVar.j);
        ArrayList arrayList = aheVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ahe) {
                this.b.add(new ahe((ahe) obj, puVar));
            } else {
                if (obj instanceof zge) {
                    zge zgeVar = (zge) obj;
                    zge zgeVar2 = new zge(zgeVar);
                    zgeVar2.e = 0.0f;
                    zgeVar2.g = 1.0f;
                    zgeVar2.h = 1.0f;
                    zgeVar2.i = 0.0f;
                    zgeVar2.j = 1.0f;
                    zgeVar2.k = 0.0f;
                    zgeVar2.l = Paint.Cap.BUTT;
                    zgeVar2.m = Paint.Join.MITER;
                    zgeVar2.n = 4.0f;
                    zgeVar2.d = zgeVar.d;
                    zgeVar2.e = zgeVar.e;
                    zgeVar2.g = zgeVar.g;
                    zgeVar2.f = zgeVar.f;
                    zgeVar2.c = zgeVar.c;
                    zgeVar2.h = zgeVar.h;
                    zgeVar2.i = zgeVar.i;
                    zgeVar2.j = zgeVar.j;
                    zgeVar2.k = zgeVar.k;
                    zgeVar2.l = zgeVar.l;
                    zgeVar2.m = zgeVar.m;
                    zgeVar2.n = zgeVar.n;
                    ygeVar = zgeVar2;
                } else {
                    if (!(obj instanceof yge)) {
                        ujd.b("Unknown object in the tree!");
                        throw null;
                    }
                    ygeVar = new yge((yge) obj);
                }
                this.b.add(ygeVar);
                Object obj2 = ygeVar.b;
                if (obj2 != null) {
                    puVar.put(obj2, ygeVar);
                }
            }
        }
    }

    @Override // bhe
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((bhe) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // bhe
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((bhe) arrayList.get(i)).b(iArr);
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

    public ahe() {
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
