// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class es4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final yxb d;

    public es4(int i, yxb yxbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = yxbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = cyb.p1(this.c, cyb.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public es4(int i) {
        this(i, null);
    }
}
