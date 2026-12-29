// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mjf {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(an5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
