// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rsc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(sm5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
