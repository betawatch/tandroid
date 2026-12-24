// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kwc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(in5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
