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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qm3 extends FrameLayout implements ptb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final nm c;
    public final na6 d;
    public final ImageView e;
    public final ImageView f;
    public final af0 h;
    public final gd0 n;
    public boolean r;

    public qm3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(ol.M(9.0f), ol.M(5.0f), ol.M(9.0f), ol.M(7.0f));
        gd0 gd0Var = new gd0(context, false);
        this.n = gd0Var;
        gd0Var.setStepFactor(0.56790125f);
        gd0Var.setVisibility(8);
        gd0Var.setCount(0);
        af0 af0Var = new af0(context);
        this.h = af0Var;
        af0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pf6.a0 ? ol.M(24.0f) : 0, 0, pf6.a0 ? 0 : ol.M(24.0f), 0);
        nm nmVar = new nm(context);
        this.c = nmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        nmVar.setEllipsize(truncateAt);
        nmVar.setTextSize(1, 14.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setMaxLines(5);
        linearLayout.addView(nmVar, tye.p(-2, -2, 0.0f, (pf6.a0 ? 5 : 3) | 48));
        na6 na6Var = new na6(context, null);
        this.d = na6Var;
        na6Var.setTextSize(1, 13.0f);
        na6Var.setEllipsize(truncateAt);
        na6Var.setMaxLines(5);
        linearLayout.addView(na6Var, tye.p(-1, -2, 0.0f, 48));
        es7.i(nmVar);
        es7.i(na6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (pf6.a0) {
            linearLayout2.addView(linearLayout, tye.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(gd0Var, tye.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(af0Var, tye.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(af0Var, tye.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(gd0Var, tye.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, tye.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, tye.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, tye.d(16, 16.0f, (pf6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        addView(imageView2, tye.d(36, 36.0f, (pf6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        gd0 gd0Var = this.n;
        boolean z = min != gd0Var.a.n;
        if (min <= 1) {
            gd0Var.setAvatarsTextSize(ol.M(22.0f));
            gd0Var.setSize(ol.M(36.0f));
        } else {
            gd0Var.setAvatarsTextSize(ol.M(20.0f));
            gd0Var.setSize(ol.M(30.0f));
        }
        gd0Var.setCount(min);
        gd0Var.setVisibility(min <= 0 ? 8 : 0);
        gd0Var.getLayoutParams().width = min <= 1 ? ol.M(36.0f) : ol.M(cq1.h(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                gd0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        gd0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        nm nmVar = this.c;
        nmVar.setVisibility(i2);
        nmVar.setText(charSequence);
        nmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? ol.M(24.0f) : 0;
        if (pf6.a0) {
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
        Point point = ol.q;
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
        super.setOnClickListener(new ig3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // ptb
    public final void updateColors() {
        this.c.setTextColor(xtb.w0(null, this.r ? xtb.q7 : xtb.G6, false));
        int i = xtb.y6;
        int w0 = xtb.w0(null, i, false);
        na6 na6Var = this.d;
        na6Var.setTextColor(w0);
        na6Var.setLinkTextColor(xtb.w0(null, xtb.Xc, false));
        int w02 = xtb.w0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = xtb.w0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(otb.c(null, otb.b(xtb.w0(null, otb.a, false))));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
