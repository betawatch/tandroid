// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class qm2 extends CharacterStyle {
    public final int a;

    public qm2(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        HashMap hashMap = xv8.b;
        int i2 = this.a & uv7.d4;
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
                i = gyb.rl;
                break;
            case 2:
                i = gyb.sl;
                break;
            case 3:
                i = gyb.tl;
                break;
            case 4:
                i = gyb.ul;
                break;
            case 5:
                i = gyb.vl;
                break;
            case 6:
                i = gyb.wl;
                break;
            case 7:
                i = gyb.xl;
                break;
            default:
                i = -1;
                break;
        }
        if (i >= 0) {
            textPaint.setColor(gyb.v0(null, i, false));
        }
    }
}
