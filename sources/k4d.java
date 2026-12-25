// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k4d {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(ss5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
