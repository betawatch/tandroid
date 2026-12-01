// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sic extends tic {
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
    public sic(sic sicVar, os osVar) {
        qic qicVar;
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
        this.c = sicVar.c;
        this.d = sicVar.d;
        this.e = sicVar.e;
        this.f = sicVar.f;
        this.g = sicVar.g;
        this.h = sicVar.h;
        this.i = sicVar.i;
        String str = sicVar.k;
        this.k = str;
        if (str != null) {
            osVar.put(str, this);
        }
        matrix.set(sicVar.j);
        ArrayList arrayList = sicVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof sic) {
                this.b.add(new sic((sic) obj, osVar));
            } else {
                if (obj instanceof ric) {
                    ric ricVar = (ric) obj;
                    ric ricVar2 = new ric(ricVar);
                    ricVar2.e = 0.0f;
                    ricVar2.g = 1.0f;
                    ricVar2.h = 1.0f;
                    ricVar2.i = 0.0f;
                    ricVar2.j = 1.0f;
                    ricVar2.k = 0.0f;
                    ricVar2.l = Paint.Cap.BUTT;
                    ricVar2.m = Paint.Join.MITER;
                    ricVar2.n = 4.0f;
                    ricVar2.d = ricVar.d;
                    ricVar2.e = ricVar.e;
                    ricVar2.g = ricVar.g;
                    ricVar2.f = ricVar.f;
                    ricVar2.c = ricVar.c;
                    ricVar2.h = ricVar.h;
                    ricVar2.i = ricVar.i;
                    ricVar2.j = ricVar.j;
                    ricVar2.k = ricVar.k;
                    ricVar2.l = ricVar.l;
                    ricVar2.m = ricVar.m;
                    ricVar2.n = ricVar.n;
                    qicVar = ricVar2;
                } else {
                    if (!(obj instanceof qic)) {
                        rmb.g("Unknown object in the tree!");
                        throw null;
                    }
                    qicVar = new qic((qic) obj);
                }
                this.b.add(qicVar);
                Object obj2 = qicVar.b;
                if (obj2 != null) {
                    osVar.put(obj2, qicVar);
                }
            }
        }
    }

    @Override // tic
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((tic) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // tic
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((tic) arrayList.get(i)).b(iArr);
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

    public sic() {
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
