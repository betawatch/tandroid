// default package

import android.graphics.Color;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class e28 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public e28(int i, int i2) {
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
        int i2 = yn2.i(4.5f, -1, i);
        int i3 = yn2.i(3.0f, -1, i);
        if (i2 != -1 && i3 != -1) {
            this.h = yn2.o(-1, i2);
            this.g = yn2.o(-1, i3);
            this.f = true;
            return;
        }
        int i4 = yn2.i(4.5f, -16777216, i);
        int i5 = yn2.i(3.0f, -16777216, i);
        if (i4 == -1 || i5 == -1) {
            this.h = i2 != -1 ? yn2.o(-1, i2) : yn2.o(-16777216, i4);
            this.g = i3 != -1 ? yn2.o(-1, i3) : yn2.o(-16777216, i5);
            this.f = true;
        } else {
            this.h = yn2.o(-16777216, i4);
            this.g = yn2.o(-16777216, i5);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        yn2.c(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e28.class == obj.getClass()) {
            e28 e28Var = (e28) obj;
            if (this.e == e28Var.e && this.d == e28Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(e28.class.getSimpleName());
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
