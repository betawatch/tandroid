// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class blc extends clc {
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
    public blc(blc blcVar, ct ctVar) {
        zkc zkcVar;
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
        this.c = blcVar.c;
        this.d = blcVar.d;
        this.e = blcVar.e;
        this.f = blcVar.f;
        this.g = blcVar.g;
        this.h = blcVar.h;
        this.i = blcVar.i;
        String str = blcVar.k;
        this.k = str;
        if (str != null) {
            ctVar.put(str, this);
        }
        matrix.set(blcVar.j);
        ArrayList arrayList = blcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof blc) {
                this.b.add(new blc((blc) obj, ctVar));
            } else {
                if (obj instanceof alc) {
                    alc alcVar = (alc) obj;
                    alc alcVar2 = new alc(alcVar);
                    alcVar2.e = 0.0f;
                    alcVar2.g = 1.0f;
                    alcVar2.h = 1.0f;
                    alcVar2.i = 0.0f;
                    alcVar2.j = 1.0f;
                    alcVar2.k = 0.0f;
                    alcVar2.l = Paint.Cap.BUTT;
                    alcVar2.m = Paint.Join.MITER;
                    alcVar2.n = 4.0f;
                    alcVar2.d = alcVar.d;
                    alcVar2.e = alcVar.e;
                    alcVar2.g = alcVar.g;
                    alcVar2.f = alcVar.f;
                    alcVar2.c = alcVar.c;
                    alcVar2.h = alcVar.h;
                    alcVar2.i = alcVar.i;
                    alcVar2.j = alcVar.j;
                    alcVar2.k = alcVar.k;
                    alcVar2.l = alcVar.l;
                    alcVar2.m = alcVar.m;
                    alcVar2.n = alcVar.n;
                    zkcVar = alcVar2;
                } else {
                    if (!(obj instanceof zkc)) {
                        xob.c("Unknown object in the tree!");
                        throw null;
                    }
                    zkcVar = new zkc((zkc) obj);
                }
                this.b.add(zkcVar);
                Object obj2 = zkcVar.b;
                if (obj2 != null) {
                    ctVar.put(obj2, zkcVar);
                }
            }
        }
    }

    @Override // clc
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((clc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // clc
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((clc) arrayList.get(i)).b(iArr);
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

    public blc() {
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
