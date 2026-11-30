// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gf9 extends TextView {
    public final fn2 a;
    public final int b;
    public final boolean c;

    public gf9(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            nrb.X(this, pqb.G6, kqbVar);
            setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = gl.M(40.0f);
        } else {
            int i = pqb.y8;
            int v0 = pqb.v0(i, kqbVar);
            nrb.X(this, i, kqbVar);
            hf0 Z = pqb.Z(pqb.p1(0.08f, v0), pqb.p1(0.15f, v0), gl.M(13.0f), gl.M(13.0f));
            jrb K = nrb.K(0.08f, i);
            jrb K2 = nrb.K(0.15f, i);
            setBackground(Z);
            nrb.j(this, Z, K, K2, kqbVar);
            setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
            this.b = gl.M(26.0f);
        }
        setGravity(17);
        setTypeface(gl.o());
        if (!z) {
            g1f.a(this);
        }
        fn2 fn2Var = new fn2(R.drawable.arrows_select, 0);
        this.a = fn2Var;
        fn2Var.H = 0.8f;
        float M = gl.M(1.0f);
        fn2Var.r = 0.0f;
        fn2Var.s = M;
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
    public void setSorting(nf9 nf9Var) {
        fn2 fn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        fn2 fn2Var2 = null;
        if (nf9Var == nf9.b) {
            fn2Var = new fn2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131745861, null));
        } else {
            if (nf9Var != nf9.a) {
                if (nf9Var == nf9.c) {
                    fn2Var = new fn2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131745859, null));
                }
                if (fn2Var2 != null) {
                    float M = gl.M(1.0f);
                    fn2Var2.r = 0.0f;
                    fn2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            fn2Var = new fn2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131745857, null));
        }
        fn2Var2 = fn2Var;
        if (fn2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
