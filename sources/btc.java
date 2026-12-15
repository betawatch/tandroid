// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class btc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(vm5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
