// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class am3 extends FrameLayout implements tqb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final gn c;
    public final n86 d;
    public final ImageView e;
    public final ImageView f;
    public final df0 h;
    public final jd0 n;
    public boolean r;

    public am3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(hm.L(9.0f), hm.L(5.0f), hm.L(9.0f), hm.L(7.0f));
        jd0 jd0Var = new jd0(context, false);
        this.n = jd0Var;
        jd0Var.setStepFactor(0.56790125f);
        jd0Var.setVisibility(8);
        jd0Var.setCount(0);
        df0 df0Var = new df0(context);
        this.h = df0Var;
        df0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nd6.a0 ? hm.L(24.0f) : 0, 0, nd6.a0 ? 0 : hm.L(24.0f), 0);
        gn gnVar = new gn(context);
        this.c = gnVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        gnVar.setEllipsize(truncateAt);
        gnVar.setTextSize(1, 14.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setMaxLines(5);
        linearLayout.addView(gnVar, dve.p(-2, -2, 0.0f, (nd6.a0 ? 5 : 3) | 48));
        n86 n86Var = new n86(context, null);
        this.d = n86Var;
        n86Var.setTextSize(1, 13.0f);
        n86Var.setEllipsize(truncateAt);
        n86Var.setMaxLines(5);
        linearLayout.addView(n86Var, dve.p(-1, -2, 0.0f, 48));
        op7.i(gnVar);
        op7.i(n86Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (nd6.a0) {
            linearLayout2.addView(linearLayout, dve.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(jd0Var, dve.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(df0Var, dve.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(df0Var, dve.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(jd0Var, dve.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, dve.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, dve.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, dve.d(16, 16.0f, (nd6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        addView(imageView2, dve.d(36, 36.0f, (nd6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        jd0 jd0Var = this.n;
        boolean z = min != jd0Var.a.n;
        if (min <= 1) {
            jd0Var.setAvatarsTextSize(hm.L(22.0f));
            jd0Var.setSize(hm.L(36.0f));
        } else {
            jd0Var.setAvatarsTextSize(hm.L(20.0f));
            jd0Var.setSize(hm.L(30.0f));
        }
        jd0Var.setCount(min);
        jd0Var.setVisibility(min <= 0 ? 8 : 0);
        jd0Var.getLayoutParams().width = min <= 1 ? hm.L(36.0f) : hm.L(bq1.h(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                jd0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        jd0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        gn gnVar = this.c;
        gnVar.setVisibility(i2);
        gnVar.setText(charSequence);
        gnVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int L = z ? hm.L(24.0f) : 0;
        if (nd6.a0) {
            i = L;
            L = 0;
        } else {
            i = 0;
        }
        this.b.setPadding(i, 0, L, 0);
        updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Point point = hm.q;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
        LinearLayout linearLayout = this.b;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(linearLayout.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight(), TLObject.FLAG_30));
        this.f.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.n.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.h.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.e.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(new sf3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // tqb
    public final void updateColors() {
        this.c.setTextColor(brb.w0(null, this.r ? brb.q7 : brb.G6, false));
        int i = brb.y6;
        int w0 = brb.w0(null, i, false);
        n86 n86Var = this.d;
        n86Var.setTextColor(w0);
        n86Var.setLinkTextColor(brb.w0(null, brb.Xc, false));
        int w02 = brb.w0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = brb.w0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(sqb.c(null, sqb.b(brb.w0(null, sqb.a, false))));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
