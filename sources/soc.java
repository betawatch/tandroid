// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class soc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(gk5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
