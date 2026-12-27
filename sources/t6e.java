// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class t6e extends FrameLayout implements ypd {
    public final bqd a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final vk2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public t6e(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        setClipToPadding(false);
        setPadding(an.M(20.0f), an.M(12.0f), an.M(20.0f), an.M(6.0f));
        LinearLayout j = dd9.j(context, 0);
        addView(j, hyg.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.r1("fonts/rextrabold.ttf"));
        j.addView(textView, hyg.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(an.M(6.0f), an.M(1.0f), an.M(2.0f), an.M(1.0f));
        y4h.a(linearLayout);
        j.addView(linearLayout, hyg.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, hyg.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.arrows_select);
        linearLayout.addView(imageView, hyg.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(an.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, hyg.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(an.M(4.0f), an.M(3.0f), an.M(4.0f), an.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        vk2 vk2Var = new vk2(20, bqdVar, context);
        this.n = vk2Var;
        vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(false, false);
        vk2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(vk2Var, hyg.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        jl4.w(textView4, fqd.d5, bqdVar, 1, 14.0f);
        textView4.setText(oo6.M0(2131754992, null));
        linearLayout2.addView(textView4, hyg.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, hyg.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        y4h.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(an.M(6.0f), an.M(3.0f), an.M(6.0f), an.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        y4h.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(R.drawable.mini_replace2);
        linearLayout3.addView(imageView2, hyg.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(an.o());
        textView5.setText(oo6.M0(2131755000, null));
        linearLayout3.addView(textView5, hyg.r(-2, -2, 16));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3) {
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
        this.e.setText(charSequence3);
        this.f.setVisibility(onClickListener != null ? 0 : 8);
        LinearLayout linearLayout = this.b;
        linearLayout.setOnClickListener(onClickListener);
        linearLayout.setClickable(onClickListener != null);
        this.n.a(z, false);
        int i = onClickListener2 != null ? 0 : 8;
        LinearLayout linearLayout2 = this.h;
        linearLayout2.setVisibility(i);
        linearLayout2.setOnClickListener(onClickListener2);
        int i2 = onClickListener3 != null ? 0 : 8;
        LinearLayout linearLayout3 = this.r;
        linearLayout3.setVisibility(i2);
        linearLayout3.setOnClickListener(new kkd(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.c.setTextColor(fqd.u0(i, bqdVar));
        int i2 = fqd.F6;
        this.d.setTextColor(fqd.u0(i2, bqdVar));
        this.e.setTextColor(fqd.u0(i, bqdVar));
        this.f.setColorFilter(new PorterDuffColorFilter(fqd.u0(i2, bqdVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        linearLayout.setBackground(linearLayout.isClickable() ? fqd.W(fqd.q1(0.1f, fqd.v0(null, i2, false)), an.M(10.0f), an.M(10.0f)) : null);
        if (linearLayout.isClickable()) {
            y4h.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(fqd.W(fqd.u0(fqd.c6, bqdVar), 24, 24));
        int i3 = fqd.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(fqd.u0(i3, bqdVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(fqd.u0(i3, bqdVar));
        this.r.setBackground(fqd.W(fqd.q1(0.1f, fqd.u0(i3, bqdVar)), an.M(8.0f), an.M(8.0f)));
    }
}
