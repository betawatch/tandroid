// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ng9 extends TextView {
    public final gn2 a;
    public final int b;
    public final boolean c;

    public ng9(trb trbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            vsb.X(this, xrb.G6, trbVar);
            setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = hl.M(40.0f);
        } else {
            int i = xrb.y8;
            int v0 = xrb.v0(i, trbVar);
            vsb.X(this, i, trbVar);
            hf0 Z = xrb.Z(xrb.p1(0.08f, v0), xrb.p1(0.15f, v0), hl.M(13.0f), hl.M(13.0f));
            rsb K = vsb.K(0.08f, i);
            rsb K2 = vsb.K(0.15f, i);
            setBackground(Z);
            vsb.j(this, Z, K, K2, trbVar);
            setPadding(hl.M(11.0f), 0, hl.M(11.0f), 0);
            this.b = hl.M(26.0f);
        }
        setGravity(17);
        setTypeface(hl.o());
        if (!z) {
            c3f.a(this);
        }
        gn2 gn2Var = new gn2(R.drawable.arrows_select, 0);
        this.a = gn2Var;
        gn2Var.H = 0.8f;
        float M = hl.M(1.0f);
        gn2Var.r = 0.0f;
        gn2Var.s = M;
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
    public void setSorting(ug9 ug9Var) {
        gn2 gn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        gn2 gn2Var2 = null;
        if (ug9Var == ug9.b) {
            gn2Var = new gn2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131745861, null));
        } else {
            if (ug9Var != ug9.a) {
                if (ug9Var == ug9.c) {
                    gn2Var = new gn2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131745859, null));
                }
                if (gn2Var2 != null) {
                    float M = hl.M(1.0f);
                    gn2Var2.r = 0.0f;
                    gn2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            gn2Var = new gn2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131745857, null));
        }
        gn2Var2 = gn2Var;
        if (gn2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
