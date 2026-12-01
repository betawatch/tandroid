// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rh9 extends TextView {
    public final zn2 a;
    public final int b;
    public final boolean c;

    public rh9(ysb ysbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            aub.X(this, ctb.G6, ysbVar);
            setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = gl.M(40.0f);
        } else {
            int i = ctb.y8;
            int v0 = ctb.v0(i, ysbVar);
            aub.X(this, i, ysbVar);
            rf0 Z = ctb.Z(ctb.p1(0.08f, v0), ctb.p1(0.15f, v0), gl.M(13.0f), gl.M(13.0f));
            wtb K = aub.K(0.08f, i);
            wtb K2 = aub.K(0.15f, i);
            setBackground(Z);
            aub.j(this, Z, K, K2, ysbVar);
            setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
            this.b = gl.M(26.0f);
        }
        setGravity(17);
        setTypeface(gl.o());
        if (!z) {
            f4f.a(this);
        }
        zn2 zn2Var = new zn2(R.drawable.arrows_select, 0);
        this.a = zn2Var;
        zn2Var.H = 0.8f;
        float M = gl.M(1.0f);
        zn2Var.r = 0.0f;
        zn2Var.s = M;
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
    public void setSorting(yh9 yh9Var) {
        zn2 zn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        zn2 zn2Var2 = null;
        if (yh9Var == yh9.b) {
            zn2Var = new zn2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ve6.M0(2131745861, null));
        } else {
            if (yh9Var != yh9.a) {
                if (yh9Var == yh9.c) {
                    zn2Var = new zn2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131745859, null));
                }
                if (zn2Var2 != null) {
                    float M = gl.M(1.0f);
                    zn2Var2.r = 0.0f;
                    zn2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            zn2Var = new zn2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ve6.M0(2131745857, null));
        }
        zn2Var2 = zn2Var;
        if (zn2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
