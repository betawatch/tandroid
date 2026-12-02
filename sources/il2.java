// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class il2 extends CharacterStyle {
    public final int a;

    public il2(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        HashMap hashMap = pr8.b;
        int i2 = this.a & or7.d4;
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
                i = etb.zl;
                break;
            case 2:
                i = etb.Al;
                break;
            case 3:
                i = etb.Bl;
                break;
            case 4:
                i = etb.Cl;
                break;
            case 5:
                i = etb.Dl;
                break;
            case 6:
                i = etb.El;
                break;
            case 7:
                i = etb.Fl;
                break;
            default:
                i = -1;
                break;
        }
        if (i >= 0) {
            textPaint.setColor(etb.w0(null, i, false));
        }
    }
}
