// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hi9 extends TextView {
    public final no2 a;
    public final int b;
    public final boolean c;

    public hi9(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            uub.X(this, wtb.G6, stbVar);
            setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = pl.M(40.0f);
        } else {
            int i = wtb.y8;
            int v0 = wtb.v0(i, stbVar);
            uub.X(this, i, stbVar);
            fg0 Z = wtb.Z(wtb.p1(0.08f, v0), wtb.p1(0.15f, v0), pl.M(13.0f), pl.M(13.0f));
            qub K = uub.K(0.08f, i);
            qub K2 = uub.K(0.15f, i);
            setBackground(Z);
            uub.j(this, Z, K, K2, stbVar);
            setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
            this.b = pl.M(26.0f);
        }
        setGravity(17);
        setTypeface(pl.o());
        if (!z) {
            d5f.a(this);
        }
        no2 no2Var = new no2(R.drawable.arrows_select, 0);
        this.a = no2Var;
        no2Var.H = 0.8f;
        float M = pl.M(1.0f);
        no2Var.r = 0.0f;
        no2Var.s = M;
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
        no2 no2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        no2 no2Var2 = null;
        if (oi9Var == oi9.b) {
            no2Var = new no2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131745853, null));
        } else {
            if (oi9Var != oi9.a) {
                if (oi9Var == oi9.c) {
                    no2Var = new no2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) qf6.M0(2131745851, null));
                }
                if (no2Var2 != null) {
                    float M = pl.M(1.0f);
                    no2Var2.r = 0.0f;
                    no2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            no2Var = new no2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131745849, null));
        }
        no2Var2 = no2Var;
        if (no2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
