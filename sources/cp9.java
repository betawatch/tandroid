// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cp9 extends MetricAffectingSpan {
    public final fp9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public cp9(fp9 fp9Var, int i, boolean z) {
        this.a = fp9Var;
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
            r1 = pm.o();
        } else if (i2 >= 1 && i2 <= 6) {
            r1 = TLObject.hasFlag(i, 32) ? pm.r1("fonts/rmediumitalic.ttf") : pm.o();
        } else if (TLObject.hasFlag(i, 256)) {
            r1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            r1 = hasFlag ? z ? pm.r1("fonts/rmediumitalic.ttf") : pm.o() : z ? pm.r1("fonts/ritalic.ttf") : null;
        }
        if (r1 != null) {
            textPaint.setTypeface(r1);
        }
        int i3 = oia.S0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = pm.M(i3 + 4);
                    break;
                case 2:
                    M = pm.M(i3 + 2);
                    break;
                case 3:
                    M = pm.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = pm.M(i3);
                    break;
                case 7:
                case 13:
                    M = pm.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = pm.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = pm.M(i3 - 2);
                    break;
                case 10:
                    M = pm.M(i3 - 2);
                    break;
                case 14:
                    M = pm.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = pm.M(i3 - 2);
                    break;
                default:
                    M = pm.M(i3);
                    break;
            }
        } else {
            M = pm.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= pm.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                fp9 fp9Var = this.a;
                if (i2 == 11) {
                    u0 = ave.u0(fp9Var.D() ? ave.Nb : ave.Hd, fp9Var.D);
                } else if (i2 == 10) {
                    u0 = ave.q1(0.5f, ave.u0(fp9Var.D() ? ave.Qc : ave.Pc, fp9Var.D));
                } else {
                    u0 = ave.u0(fp9Var.D() ? ave.Qc : ave.Pc, fp9Var.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= pm.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = pm.M(2.0f) + textPaint.baselineShift;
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
