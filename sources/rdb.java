// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rdb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ayb b;

    public rdb(int i, ayb aybVar) {
        this.a = i;
        this.b = aybVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(eyb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
