// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nj9 extends TextView {
    public final no2 a;
    public final int b;
    public final boolean c;

    public nj9(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            jwb.X(this, lvb.G6, hvbVar);
            setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = pl.M(40.0f);
        } else {
            int i = lvb.y8;
            int v0 = lvb.v0(i, hvbVar);
            jwb.X(this, i, hvbVar);
            fg0 Z = lvb.Z(lvb.p1(0.08f, v0), lvb.p1(0.15f, v0), pl.M(13.0f), pl.M(13.0f));
            fwb K = jwb.K(0.08f, i);
            fwb K2 = jwb.K(0.15f, i);
            setBackground(Z);
            jwb.j(this, Z, K, K2, hvbVar);
            setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
            this.b = pl.M(26.0f);
        }
        setGravity(17);
        setTypeface(pl.o());
        if (!z) {
            x6f.a(this);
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
    public void setSorting(uj9 uj9Var) {
        no2 no2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        no2 no2Var2 = null;
        if (uj9Var == uj9.b) {
            no2Var = new no2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ag6.M0(2131745813, null));
        } else {
            if (uj9Var != uj9.a) {
                if (uj9Var == uj9.c) {
                    no2Var = new no2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) ag6.M0(2131745811, null));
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
            spannableStringBuilder.append((CharSequence) ag6.M0(2131745809, null));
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
