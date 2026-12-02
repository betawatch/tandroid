// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hi9 extends TextView {
    public final mo2 a;
    public final int b;
    public final boolean c;

    public hi9(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            vub.X(this, xtb.G6, stbVar);
            setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = ol.M(40.0f);
        } else {
            int i = xtb.y8;
            int v0 = xtb.v0(i, stbVar);
            vub.X(this, i, stbVar);
            eg0 Z = xtb.Z(xtb.p1(0.08f, v0), xtb.p1(0.15f, v0), ol.M(13.0f), ol.M(13.0f));
            rub K = vub.K(0.08f, i);
            rub K2 = vub.K(0.15f, i);
            setBackground(Z);
            vub.j(this, Z, K, K2, stbVar);
            setPadding(ol.M(11.0f), 0, ol.M(11.0f), 0);
            this.b = ol.M(26.0f);
        }
        setGravity(17);
        setTypeface(ol.o());
        if (!z) {
            e5f.a(this);
        }
        mo2 mo2Var = new mo2(R.drawable.arrows_select, 0);
        this.a = mo2Var;
        mo2Var.H = 0.8f;
        float M = ol.M(1.0f);
        mo2Var.r = 0.0f;
        mo2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b, TLObject.FLAG_30));
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c && super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(oi9 oi9Var) {
        mo2 mo2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        mo2 mo2Var2 = null;
        if (oi9Var == oi9.b) {
            mo2Var = new mo2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) pf6.M0(2131745856, null));
        } else {
            if (oi9Var != oi9.a) {
                if (oi9Var == oi9.c) {
                    mo2Var = new mo2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131745854, null));
                }
                if (mo2Var2 != null) {
                    float M = ol.M(1.0f);
                    mo2Var2.r = 0.0f;
                    mo2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            mo2Var = new mo2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) pf6.M0(2131745852, null));
        }
        mo2Var2 = mo2Var;
        if (mo2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
