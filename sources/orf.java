// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class orf {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(yh5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
