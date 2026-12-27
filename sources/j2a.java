// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j2a extends MetricAffectingSpan {
    public final m2a a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public j2a(m2a m2aVar, int i, boolean z) {
        this.a = m2aVar;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        Typeface r1;
        int M;
        int u0;
        int i = this.b;
        int i2 = i & 15;
        if (i2 == 8) {
            r1 = Typeface.MONOSPACE;
        } else if (i2 == 11) {
            r1 = an.o();
        } else if (i2 >= 1 && i2 <= 6) {
            r1 = TLObject.hasFlag(i, 32) ? an.r1("fonts/rmediumitalic.ttf") : an.o();
        } else if (TLObject.hasFlag(i, 256)) {
            r1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            r1 = hasFlag ? z ? an.r1("fonts/rmediumitalic.ttf") : an.o() : z ? an.r1("fonts/ritalic.ttf") : null;
        }
        if (r1 != null) {
            textPaint.setTypeface(r1);
        }
        int i3 = pxa.S0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = an.M(i3 + 4);
                    break;
                case 2:
                    M = an.M(i3 + 2);
                    break;
                case 3:
                    M = an.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = an.M(i3);
                    break;
                case 7:
                case 13:
                    M = an.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = an.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = an.M(i3 - 2);
                    break;
                case 10:
                    M = an.M(i3 - 2);
                    break;
                case 14:
                    M = an.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = an.M(i3 - 2);
                    break;
                default:
                    M = an.M(i3);
                    break;
            }
        } else {
            M = an.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= an.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                m2a m2aVar = this.a;
                if (i2 == 11) {
                    u0 = ord.u0(m2aVar.D() ? ord.Nb : ord.Hd, m2aVar.D);
                } else if (i2 == 10) {
                    u0 = ord.q1(0.5f, ord.u0(m2aVar.D() ? ord.Qc : ord.Pc, m2aVar.D));
                } else {
                    u0 = ord.u0(m2aVar.D() ? ord.Qc : ord.Pc, m2aVar.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= an.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = an.M(2.0f) + textPaint.baselineShift;
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
