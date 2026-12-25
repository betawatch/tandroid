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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dr3 extends FrameLayout implements w6c {
    public final LinearLayout a;
    public final LinearLayout b;
    public final bo c;
    public final tj6 d;
    public final ImageView e;
    public final ImageView f;
    public final yg0 h;
    public final df0 n;
    public boolean r;

    public dr3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(cn.M(9.0f), cn.M(5.0f), cn.M(9.0f), cn.M(7.0f));
        df0 df0Var = new df0(context, false);
        this.n = df0Var;
        df0Var.setStepFactor(0.56790125f);
        df0Var.setVisibility(8);
        df0Var.setCount(0);
        yg0 yg0Var = new yg0(context);
        this.h = yg0Var;
        yg0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(uo6.a0 ? cn.M(24.0f) : 0, 0, uo6.a0 ? 0 : cn.M(24.0f), 0);
        bo boVar = new bo(context);
        this.c = boVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        boVar.setEllipsize(truncateAt);
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        boVar.setMaxLines(5);
        linearLayout.addView(boVar, eff.p(-2, -2, 0.0f, (uo6.a0 ? 5 : 3) | 48));
        tj6 tj6Var = new tj6(context, null);
        this.d = tj6Var;
        tj6Var.setTextSize(1, 13.0f);
        tj6Var.setEllipsize(truncateAt);
        tj6Var.setMaxLines(5);
        linearLayout.addView(tj6Var, eff.p(-1, -2, 0.0f, 48));
        v28.i(boVar);
        v28.i(tj6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (uo6.a0) {
            linearLayout2.addView(linearLayout, eff.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(df0Var, eff.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(yg0Var, eff.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(yg0Var, eff.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(df0Var, eff.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, eff.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, eff.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, eff.d(16, 16.0f, (uo6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        addView(imageView2, eff.d(36, 36.0f, (uo6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        df0 df0Var = this.n;
        boolean z = min != df0Var.a.n;
        if (min <= 1) {
            df0Var.setAvatarsTextSize(cn.M(22.0f));
            df0Var.setSize(cn.M(36.0f));
        } else {
            df0Var.setAvatarsTextSize(cn.M(20.0f));
            df0Var.setSize(cn.M(30.0f));
        }
        df0Var.setCount(min);
        df0Var.setVisibility(min <= 0 ? 8 : 0);
        df0Var.getLayoutParams().width = min <= 1 ? cn.M(36.0f) : cn.M(bs1.i(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                df0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        df0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        bo boVar = this.c;
        boVar.setVisibility(i2);
        boVar.setText(charSequence);
        boVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? cn.M(24.0f) : 0;
        if (uo6.a0) {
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
        Point point = cn.q;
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
        super.setOnClickListener(new wk3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // w6c
    public final void updateColors() {
        this.c.setTextColor(d7c.v0(null, this.r ? d7c.k7 : d7c.A6, false));
        int i = d7c.s6;
        int v0 = d7c.v0(null, i, false);
        tj6 tj6Var = this.d;
        tj6Var.setTextColor(v0);
        tj6Var.setLinkTextColor(d7c.v0(null, d7c.Rc, false));
        int v02 = d7c.v0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = d7c.v0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(v6c.c(null, v6c.b(d7c.v0(null, v6c.a, false))));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
