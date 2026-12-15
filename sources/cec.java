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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class cec extends FrameLayout implements vxb {
    public final yxb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final yi2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public cec(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), bm.M(12.0f), bm.M(20.0f), bm.M(6.0f));
        LinearLayout i = ps9.i(context, 0);
        addView(i, h3f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        i.addView(textView, h3f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        r9f.a(linearLayout);
        i.addView(linearLayout, h3f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, h3f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.arrows_select);
        linearLayout.addView(imageView, h3f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(bm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        i.addView(textView3, h3f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(bm.M(4.0f), bm.M(3.0f), bm.M(4.0f), bm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        yi2 yi2Var = new yi2(20, yxbVar, context);
        this.n = yi2Var;
        yi2Var.b(cyb.b7, cyb.d7, cyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, h3f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        zu2.s(textView4, cyb.d5, yxbVar, 1, 14.0f);
        textView4.setText(hi6.M0(2131754992, null));
        linearLayout2.addView(textView4, h3f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, h3f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        r9f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(bm.M(6.0f), bm.M(3.0f), bm.M(6.0f), bm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, h3f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        r9f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(R.drawable.mini_replace2);
        linearLayout3.addView(imageView2, h3f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(bm.o());
        textView5.setText(hi6.M0(2131755000, null));
        linearLayout3.addView(textView5, h3f.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new fsb(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // vxb
    public void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.c.setTextColor(cyb.u0(i, yxbVar));
        int i2 = cyb.F6;
        this.d.setTextColor(cyb.u0(i2, yxbVar));
        this.e.setTextColor(cyb.u0(i, yxbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(cyb.u0(i2, yxbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        linearLayout.setBackground(linearLayout.isClickable() ? cyb.V(cyb.p1(0.1f, cyb.v0(null, i2, false)), bm.M(10.0f), bm.M(10.0f)) : null);
        if (linearLayout.isClickable()) {
            r9f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(cyb.V(cyb.u0(cyb.c6, yxbVar), 24, 24));
        int i3 = cyb.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(cyb.u0(i3, yxbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(cyb.u0(i3, yxbVar));
        this.r.setBackground(cyb.V(cyb.p1(0.1f, cyb.u0(i3, yxbVar)), bm.M(8.0f), bm.M(8.0f)));
    }
}
