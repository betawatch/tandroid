// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class roc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(ek5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
