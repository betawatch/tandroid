// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m1b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ave b;

    public m1b(int i, ave aveVar) {
        this.a = i;
        this.b = aveVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(eve.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
