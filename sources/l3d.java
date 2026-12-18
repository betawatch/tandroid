// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l3d {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(pr5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
