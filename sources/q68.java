// default package

import android.graphics.Color;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q68 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public q68(int i, int i2) {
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
        int i2 = ro2.i(4.5f, -1, i);
        int i3 = ro2.i(3.0f, -1, i);
        if (i2 != -1 && i3 != -1) {
            this.h = ro2.p(-1, i2);
            this.g = ro2.p(-1, i3);
            this.f = true;
            return;
        }
        int i4 = ro2.i(4.5f, -16777216, i);
        int i5 = ro2.i(3.0f, -16777216, i);
        if (i4 == -1 || i5 == -1) {
            this.h = i2 != -1 ? ro2.p(-1, i2) : ro2.p(-16777216, i4);
            this.g = i3 != -1 ? ro2.p(-1, i3) : ro2.p(-16777216, i5);
            this.f = true;
        } else {
            this.h = ro2.p(-16777216, i4);
            this.g = ro2.p(-16777216, i5);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        ro2.c(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q68.class == obj.getClass()) {
            q68 q68Var = (q68) obj;
            if (this.e == q68Var.e && this.d == q68Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(q68.class.getSimpleName());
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
