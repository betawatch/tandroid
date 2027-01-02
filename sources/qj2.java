// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qj2 extends CharacterStyle {
    public final int a;

    public qj2(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        HashMap hashMap = dp8.b;
        int i2 = this.a & jq7.d4;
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
                i = eve.rl;
                break;
            case 2:
                i = eve.sl;
                break;
            case 3:
                i = eve.tl;
                break;
            case 4:
                i = eve.ul;
                break;
            case 5:
                i = eve.vl;
                break;
            case 6:
                i = eve.wl;
                break;
            case 7:
                i = eve.xl;
                break;
            default:
                i = -1;
                break;
        }
        if (i >= 0) {
            textPaint.setColor(eve.v0(null, i, false));
        }
    }
}
