// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bpe {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(ns5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
