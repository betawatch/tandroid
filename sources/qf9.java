// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qf9 extends TextView {
    public final do2 a;
    public final int b;
    public final boolean c;

    public qf9(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            asb.X(this, brb.G6, wqbVar);
            setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = hm.L(40.0f);
        } else {
            int i = brb.y8;
            int v0 = brb.v0(i, wqbVar);
            asb.X(this, i, wqbVar);
            hg0 Z = brb.Z(brb.p1(0.08f, v0), brb.p1(0.15f, v0), hm.L(13.0f), hm.L(13.0f));
            wrb K = asb.K(0.08f, i);
            wrb K2 = asb.K(0.15f, i);
            setBackground(Z);
            asb.j(this, Z, K, K2, wqbVar);
            setPadding(hm.L(11.0f), 0, hm.L(11.0f), 0);
            this.b = hm.L(26.0f);
        }
        setGravity(17);
        setTypeface(hm.o());
        if (!z) {
            s1f.a(this);
        }
        do2 do2Var = new do2(R.drawable.arrows_select, 0);
        this.a = do2Var;
        do2Var.H = 0.8f;
        float L = hm.L(1.0f);
        do2Var.r = 0.0f;
        do2Var.s = L;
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
    public void setSorting(xf9 xf9Var) {
        do2 do2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        do2 do2Var2 = null;
        if (xf9Var == xf9.b) {
            do2Var = new do2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131745837, null));
        } else {
            if (xf9Var != xf9.a) {
                if (xf9Var == xf9.c) {
                    do2Var = new do2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131745835, null));
                }
                if (do2Var2 != null) {
                    float L = hm.L(1.0f);
                    do2Var2.r = 0.0f;
                    do2Var2.s = L;
                }
                setText(spannableStringBuilder);
            }
            do2Var = new do2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131745833, null));
        }
        do2Var2 = do2Var;
        if (do2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
