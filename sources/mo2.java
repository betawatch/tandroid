// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mo2 extends CharacterStyle {
    public final int a;

    public mo2(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        HashMap hashMap = y29.b;
        int i2 = this.a & q28.d4;
        switch (i2) {
            case 8:
            case 18:
                i2 = 1;
                break;
            case 9:
            case 10:
            case 14:
            case 15:
                i2 = 3;
                break;
            case 11:
            case 13:
                i2 = 7;
                break;
            case 12:
            case 16:
            case 17:
            case 19:
                i2 = 4;
                break;
            case 20:
                i2 = 6;
                break;
            case 21:
                i2 = 2;
                break;
        }
        switch (i2) {
            case 1:
                i = fqd.rl;
                break;
            case 2:
                i = fqd.sl;
                break;
            case 3:
                i = fqd.tl;
                break;
            case 4:
                i = fqd.ul;
                break;
            case 5:
                i = fqd.vl;
                break;
            case 6:
                i = fqd.wl;
                break;
            case 7:
                i = fqd.xl;
                break;
            default:
                i = -1;
                break;
        }
        if (i >= 0) {
            textPaint.setColor(fqd.v0(null, i, false));
        }
    }
}
