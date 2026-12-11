// default package

import android.graphics.Color;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f58 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public f58(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int i2 = vo2.i(4.5f, -1, i);
        int i3 = vo2.i(3.0f, -1, i);
        if (i2 != -1 && i3 != -1) {
            this.h = vo2.o(-1, i2);
            this.g = vo2.o(-1, i3);
            this.f = true;
            return;
        }
        int i4 = vo2.i(4.5f, -16777216, i);
        int i5 = vo2.i(3.0f, -16777216, i);
        if (i4 == -1 || i5 == -1) {
            this.h = i2 != -1 ? vo2.o(-1, i2) : vo2.o(-16777216, i4);
            this.g = i3 != -1 ? vo2.o(-1, i3) : vo2.o(-16777216, i5);
            this.f = true;
        } else {
            this.h = vo2.o(-16777216, i4);
            this.g = vo2.o(-16777216, i5);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        vo2.c(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f58.class == obj.getClass()) {
            f58 f58Var = (f58) obj;
            if (this.e == f58Var.e && this.d == f58Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(f58.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
