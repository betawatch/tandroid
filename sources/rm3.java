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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rm3 extends FrameLayout implements ptb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final om c;
    public final oa6 d;
    public final ImageView e;
    public final ImageView f;
    public final bf0 h;
    public final hd0 n;
    public boolean r;

    public rm3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(pl.M(9.0f), pl.M(5.0f), pl.M(9.0f), pl.M(7.0f));
        hd0 hd0Var = new hd0(context, false);
        this.n = hd0Var;
        hd0Var.setStepFactor(0.56790125f);
        hd0Var.setVisibility(8);
        hd0Var.setCount(0);
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        bf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(qf6.a0 ? pl.M(24.0f) : 0, 0, qf6.a0 ? 0 : pl.M(24.0f), 0);
        om omVar = new om(context);
        this.c = omVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        omVar.setEllipsize(truncateAt);
        omVar.setTextSize(1, 14.0f);
        omVar.setTypeface(pl.o());
        omVar.setMaxLines(5);
        linearLayout.addView(omVar, sye.p(-2, -2, 0.0f, (qf6.a0 ? 5 : 3) | 48));
        oa6 oa6Var = new oa6(context, null);
        this.d = oa6Var;
        oa6Var.setTextSize(1, 13.0f);
        oa6Var.setEllipsize(truncateAt);
        oa6Var.setMaxLines(5);
        linearLayout.addView(oa6Var, sye.p(-1, -2, 0.0f, 48));
        es7.i(omVar);
        es7.i(oa6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (qf6.a0) {
            linearLayout2.addView(linearLayout, sye.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(hd0Var, sye.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(bf0Var, sye.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(bf0Var, sye.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(hd0Var, sye.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, sye.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, sye.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, sye.d(16, 16.0f, (qf6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        addView(imageView2, sye.d(36, 36.0f, (qf6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        hd0 hd0Var = this.n;
        boolean z = min != hd0Var.a.n;
        if (min <= 1) {
            hd0Var.setAvatarsTextSize(pl.M(22.0f));
            hd0Var.setSize(pl.M(36.0f));
        } else {
            hd0Var.setAvatarsTextSize(pl.M(20.0f));
            hd0Var.setSize(pl.M(30.0f));
        }
        hd0Var.setCount(min);
        hd0Var.setVisibility(min <= 0 ? 8 : 0);
        hd0Var.getLayoutParams().width = min <= 1 ? pl.M(36.0f) : pl.M(dq1.i(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                hd0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        hd0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        om omVar = this.c;
        omVar.setVisibility(i2);
        omVar.setText(charSequence);
        omVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? pl.M(24.0f) : 0;
        if (qf6.a0) {
            i = M;
            M = 0;
        } else {
            i = 0;
        }
        this.b.setPadding(i, 0, M, 0);
        updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Point point = pl.q;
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
        super.setOnClickListener(new jg3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // ptb
    public final void updateColors() {
        this.c.setTextColor(wtb.w0(null, this.r ? wtb.q7 : wtb.G6, false));
        int i = wtb.y6;
        int w0 = wtb.w0(null, i, false);
        oa6 oa6Var = this.d;
        oa6Var.setTextColor(w0);
        oa6Var.setLinkTextColor(wtb.w0(null, wtb.Xc, false));
        int w02 = wtb.w0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = wtb.w0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(otb.c(null, otb.b(wtb.w0(null, otb.a, false))));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
