// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sr9 extends MetricAffectingSpan {
    public final vr9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public sr9(vr9 vr9Var, int i, boolean z) {
        this.a = vr9Var;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        Typeface p1;
        int M;
        int v0;
        int i = this.b;
        int i2 = i & 15;
        if (i2 == 8) {
            p1 = Typeface.MONOSPACE;
        } else if (i2 == 11) {
            p1 = pl.o();
        } else if (i2 >= 1 && i2 <= 6) {
            p1 = TLObject.hasFlag(i, 32) ? pl.p1("fonts/rmediumitalic.ttf") : pl.o();
        } else if (TLObject.hasFlag(i, 256)) {
            p1 = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i, 16);
            boolean z = TLObject.hasFlag(i, 32) || i2 == 12;
            p1 = hasFlag ? z ? pl.p1("fonts/rmediumitalic.ttf") : pl.o() : z ? pl.p1("fonts/ritalic.ttf") : null;
        }
        if (p1 != null) {
            textPaint.setTypeface(p1);
        }
        int i3 = tla.R0;
        if (i2 != 14 || !this.d) {
            switch (i2) {
                case 1:
                    M = pl.M(i3 + 4);
                    break;
                case 2:
                    M = pl.M(i3 + 2);
                    break;
                case 3:
                    M = pl.M(i3 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = pl.M(i3);
                    break;
                case 7:
                case 13:
                    M = pl.M(i3 - 2);
                    break;
                case 8:
                    int i4 = i3 - 2;
                    M = pl.M(Math.max(Math.min(10, i4), i4 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = pl.M(i3 - 2);
                    break;
                case 10:
                    M = pl.M(i3 - 2);
                    break;
                case 14:
                    M = pl.M(Math.max(8, i3 - 2));
                    break;
                case 15:
                    M = pl.M(i3 - 2);
                    break;
                default:
                    M = pl.M(i3);
                    break;
            }
        } else {
            M = pl.M(i3);
        }
        if (TLObject.hasFlag(i, 6144)) {
            M -= pl.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i, 64)), 16, TLObject.hasFlag(i, 128)));
            if (i2 != 8) {
                vr9 vr9Var = this.a;
                if (i2 == 11) {
                    v0 = lvb.v0(vr9Var.D() ? lvb.Tb : lvb.Nd, vr9Var.D);
                } else if (i2 == 10) {
                    v0 = lvb.p1(0.5f, lvb.v0(vr9Var.D() ? lvb.Wc : lvb.Vc, vr9Var.D));
                } else {
                    v0 = lvb.v0(vr9Var.D() ? lvb.Wc : lvb.Vc, vr9Var.D);
                }
                textPaint.setColor(v0);
            }
        }
        if (TLObject.hasFlag(i, TLObject.FLAG_12)) {
            textPaint.baselineShift -= pl.M(6.0f);
        } else if (TLObject.hasFlag(i, 2048)) {
            textPaint.baselineShift = pl.M(2.0f) + textPaint.baselineShift;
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
