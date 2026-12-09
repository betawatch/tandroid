// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class irc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(yl5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
