// default package

import android.graphics.Path;
import android.graphics.Rect;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ug7 {
    Path a = new Path();
    public final Rect b = new Rect();
    public boolean c;
    public boolean d;

    public final boolean a(Rect rect, boolean z, boolean z2) {
        Rect rect2 = this.b;
        boolean z3 = (!rect2.isEmpty() && rect2.top == rect.top && rect2.bottom == rect.bottom && rect2.right == rect.right && rect2.left == rect.left && this.c == z2 && this.d == z && z2 && z) ? false : true;
        this.c = z2;
        this.d = z;
        rect2.set(rect);
        return z3;
    }
}
