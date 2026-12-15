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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mn3 extends FrameLayout implements xxb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final an c;
    public final gd6 d;
    public final ImageView e;
    public final ImageView f;
    public final mf0 h;
    public final sd0 n;
    public boolean r;

    public mn3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(bm.M(9.0f), bm.M(5.0f), bm.M(9.0f), bm.M(7.0f));
        sd0 sd0Var = new sd0(context, false);
        this.n = sd0Var;
        sd0Var.setStepFactor(0.56790125f);
        sd0Var.setVisibility(8);
        sd0Var.setCount(0);
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        mf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ii6.a0 ? bm.M(24.0f) : 0, 0, ii6.a0 ? 0 : bm.M(24.0f), 0);
        an anVar = new an(context);
        this.c = anVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        anVar.setEllipsize(truncateAt);
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        anVar.setMaxLines(5);
        linearLayout.addView(anVar, j3f.p(-2, -2, 0.0f, (ii6.a0 ? 5 : 3) | 48));
        gd6 gd6Var = new gd6(context, null);
        this.d = gd6Var;
        gd6Var.setTextSize(1, 13.0f);
        gd6Var.setEllipsize(truncateAt);
        gd6Var.setMaxLines(5);
        linearLayout.addView(gd6Var, j3f.p(-1, -2, 0.0f, 48));
        sv7.i(anVar);
        sv7.i(gd6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (ii6.a0) {
            linearLayout2.addView(linearLayout, j3f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(sd0Var, j3f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(mf0Var, j3f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(mf0Var, j3f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(sd0Var, j3f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, j3f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, j3f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, j3f.d(16, 16.0f, (ii6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(imageView2, j3f.d(36, 36.0f, (ii6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        sd0 sd0Var = this.n;
        boolean z = min != sd0Var.a.n;
        if (min <= 1) {
            sd0Var.setAvatarsTextSize(bm.M(22.0f));
            sd0Var.setSize(bm.M(36.0f));
        } else {
            sd0Var.setAvatarsTextSize(bm.M(20.0f));
            sd0Var.setSize(bm.M(30.0f));
        }
        sd0Var.setCount(min);
        sd0Var.setVisibility(min <= 0 ? 8 : 0);
        sd0Var.getLayoutParams().width = min <= 1 ? bm.M(36.0f) : bm.M(ds1.l(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                sd0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        sd0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        an anVar = this.c;
        anVar.setVisibility(i2);
        anVar.setText(charSequence);
        anVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? bm.M(24.0f) : 0;
        if (ii6.a0) {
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
        Point point = bm.q;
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
        super.setOnClickListener(new eh3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // xxb
    public final void updateColors() {
        this.c.setTextColor(eyb.v0(null, this.r ? eyb.k7 : eyb.A6, false));
        int i = eyb.s6;
        int v0 = eyb.v0(null, i, false);
        gd6 gd6Var = this.d;
        gd6Var.setTextColor(v0);
        gd6Var.setLinkTextColor(eyb.v0(null, eyb.Rc, false));
        int v02 = eyb.v0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = eyb.v0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(wxb.c(null, wxb.b(eyb.v0(null, wxb.a, false))));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
