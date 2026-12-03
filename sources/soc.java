// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class soc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(fk5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
