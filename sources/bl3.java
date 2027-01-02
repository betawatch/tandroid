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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bl3 extends FrameLayout implements xue {
    public final LinearLayout a;
    public final LinearLayout b;
    public final on c;
    public final x76 d;
    public final ImageView e;
    public final ImageView f;
    public final vf0 h;
    public final ce0 n;
    public boolean r;

    public bl3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(pm.M(9.0f), pm.M(5.0f), pm.M(9.0f), pm.M(7.0f));
        ce0 ce0Var = new ce0(context, false);
        this.n = ce0Var;
        ce0Var.setStepFactor(0.56790125f);
        ce0Var.setVisibility(8);
        ce0Var.setCount(0);
        vf0 vf0Var = new vf0(context);
        this.h = vf0Var;
        vf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(md6.a0 ? pm.M(24.0f) : 0, 0, md6.a0 ? 0 : pm.M(24.0f), 0);
        on onVar = new on(context);
        this.c = onVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        onVar.setEllipsize(truncateAt);
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        onVar.setMaxLines(5);
        linearLayout.addView(onVar, f2i.p(-2, -2, 0.0f, (md6.a0 ? 5 : 3) | 48));
        x76 x76Var = new x76(context, null);
        this.d = x76Var;
        x76Var.setTextSize(1, 13.0f);
        x76Var.setEllipsize(truncateAt);
        x76Var.setMaxLines(5);
        linearLayout.addView(x76Var, f2i.p(-1, -2, 0.0f, 48));
        jq7.i(onVar);
        jq7.i(x76Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (md6.a0) {
            linearLayout2.addView(linearLayout, f2i.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(ce0Var, f2i.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(vf0Var, f2i.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(vf0Var, f2i.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(ce0Var, f2i.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, f2i.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, f2i.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, f2i.d(16, 16.0f, (md6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        addView(imageView2, f2i.d(36, 36.0f, (md6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        ce0 ce0Var = this.n;
        boolean z = min != ce0Var.a.n;
        if (min <= 1) {
            ce0Var.setAvatarsTextSize(pm.M(22.0f));
            ce0Var.setSize(pm.M(36.0f));
        } else {
            ce0Var.setAvatarsTextSize(pm.M(20.0f));
            ce0Var.setSize(pm.M(30.0f));
        }
        ce0Var.setCount(min);
        ce0Var.setVisibility(min <= 0 ? 8 : 0);
        ce0Var.getLayoutParams().width = min <= 1 ? pm.M(36.0f) : pm.M(op1.i(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                ce0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        ce0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        on onVar = this.c;
        onVar.setVisibility(i2);
        onVar.setText(charSequence);
        onVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? pm.M(24.0f) : 0;
        if (md6.a0) {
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
        Point point = pm.q;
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
        super.setOnClickListener(new sf3(this, onClickListener, (byte) 6));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // xue
    public final void updateColors() {
        this.c.setTextColor(eve.v0(null, this.r ? eve.k7 : eve.A6, false));
        int i = eve.s6;
        int v0 = eve.v0(null, i, false);
        x76 x76Var = this.d;
        x76Var.setTextColor(v0);
        x76Var.setLinkTextColor(eve.v0(null, eve.Rc, false));
        int v02 = eve.v0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = eve.v0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(wue.c(null, wue.b(eve.v0(null, wue.a, false))));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
