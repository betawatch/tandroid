// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
