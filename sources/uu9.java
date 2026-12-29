// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uu9 extends MetricAffectingSpan {
    public final xu9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public uu9(xu9 xu9Var, int i, boolean z) {
        this.a = xu9Var;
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
            r1 = nm.o();
        } else if (i2 >= 1 && i2 <= 6) {
            r1 = TLObject.hasFlag(i, 32) ? nm.r1("fonts/rmediumitalic.ttf") : nm.o();
        } else if (TLObject.hasFlag(i, 256)) {
            r1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            r1 = hasFlag ? z ? nm.r1("fonts/rmediumitalic.ttf") : nm.o() : z ? nm.r1("fonts/ritalic.ttf") : null;
        }
        if (r1 != null) {
            textPaint.setTypeface(r1);
        }
        int i3 = apa.S0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = nm.M(i3 + 4);
                    break;
                case 2:
                    M = nm.M(i3 + 2);
                    break;
                case 3:
                    M = nm.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = nm.M(i3);
                    break;
                case 7:
                case 13:
                    M = nm.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = nm.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = nm.M(i3 - 2);
                    break;
                case 10:
                    M = nm.M(i3 - 2);
                    break;
                case 14:
                    M = nm.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = nm.M(i3 - 2);
                    break;
                default:
                    M = nm.M(i3);
                    break;
            }
        } else {
            M = nm.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= nm.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                xu9 xu9Var = this.a;
                if (i2 == 11) {
                    u0 = yle.u0(xu9Var.D() ? yle.Nb : yle.Hd, xu9Var.D);
                } else if (i2 == 10) {
                    u0 = yle.q1(0.5f, yle.u0(xu9Var.D() ? yle.Qc : yle.Pc, xu9Var.D));
                } else {
                    u0 = yle.u0(xu9Var.D() ? yle.Qc : yle.Pc, xu9Var.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= nm.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = nm.M(2.0f) + textPaint.baselineShift;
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
