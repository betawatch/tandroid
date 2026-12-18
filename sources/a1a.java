// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a1a extends MetricAffectingSpan {
    public final d1a a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public a1a(d1a d1aVar, int i, boolean z) {
        this.a = d1aVar;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        Typeface q1;
        int M;
        int u0;
        int i = this.b;
        int i2 = i & 15;
        if (i2 == 8) {
            q1 = Typeface.MONOSPACE;
        } else if (i2 == 11) {
            q1 = cm.o();
        } else if (i2 >= 1 && i2 <= 6) {
            q1 = TLObject.hasFlag(i, 32) ? cm.q1("fonts/rmediumitalic.ttf") : cm.o();
        } else if (TLObject.hasFlag(i, 256)) {
            q1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            q1 = hasFlag ? z ? cm.q1("fonts/rmediumitalic.ttf") : cm.o() : z ? cm.q1("fonts/ritalic.ttf") : null;
        }
        if (q1 != null) {
            textPaint.setTypeface(q1);
        }
        int i3 = hwa.S0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = cm.M(i3 + 4);
                    break;
                case 2:
                    M = cm.M(i3 + 2);
                    break;
                case 3:
                    M = cm.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = cm.M(i3);
                    break;
                case 7:
                case 13:
                    M = cm.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = cm.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = cm.M(i3 - 2);
                    break;
                case 10:
                    M = cm.M(i3 - 2);
                    break;
                case 14:
                    M = cm.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = cm.M(i3 - 2);
                    break;
                default:
                    M = cm.M(i3);
                    break;
            }
        } else {
            M = cm.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= cm.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                d1a d1aVar = this.a;
                if (i2 == 11) {
                    u0 = j6c.u0(d1aVar.D() ? j6c.Nb : j6c.Hd, d1aVar.D);
                } else if (i2 == 10) {
                    u0 = j6c.p1(0.5f, j6c.u0(d1aVar.D() ? j6c.Qc : j6c.Pc, d1aVar.D));
                } else {
                    u0 = j6c.u0(d1aVar.D() ? j6c.Qc : j6c.Pc, d1aVar.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= cm.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = cm.M(2.0f) + textPaint.baselineShift;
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
