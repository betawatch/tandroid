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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class tnc extends FrameLayout implements w6c {
    public final z6c a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final dl2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public tnc(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        setClipToPadding(false);
        setPadding(cn.M(20.0f), cn.M(12.0f), cn.M(20.0f), cn.M(6.0f));
        LinearLayout j = hd9.j(context, 0);
        addView(j, eff.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.r1("fonts/rextrabold.ttf"));
        j.addView(textView, eff.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(cn.M(6.0f), cn.M(1.0f), cn.M(2.0f), cn.M(1.0f));
        slf.a(linearLayout);
        j.addView(linearLayout, eff.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, eff.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.arrows_select);
        linearLayout.addView(imageView, eff.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(cn.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, eff.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(cn.M(4.0f), cn.M(3.0f), cn.M(4.0f), cn.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        dl2 dl2Var = new dl2(20, z6cVar, context);
        this.n = dl2Var;
        dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(dl2Var, eff.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        pl4.w(textView4, d7c.d5, z6cVar, 1, 14.0f);
        textView4.setText(uo6.M0(2131754992, null));
        linearLayout2.addView(textView4, eff.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, eff.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        slf.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(cn.M(6.0f), cn.M(3.0f), cn.M(6.0f), cn.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, eff.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        slf.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(R.drawable.mini_replace2);
        linearLayout3.addView(imageView2, eff.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(cn.o());
        textView5.setText(uo6.M0(2131755000, null));
        linearLayout3.addView(textView5, eff.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new i1c(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.c.setTextColor(d7c.u0(i, z6cVar));
        int i2 = d7c.F6;
        this.d.setTextColor(d7c.u0(i2, z6cVar));
        this.e.setTextColor(d7c.u0(i, z6cVar));
        this.f.setColorFilter(new PorterDuffColorFilter(d7c.u0(i2, z6cVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        linearLayout.setBackground(linearLayout.isClickable() ? d7c.W(d7c.q1(0.1f, d7c.v0(null, i2, false)), cn.M(10.0f), cn.M(10.0f)) : null);
        if (linearLayout.isClickable()) {
            slf.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(d7c.W(d7c.u0(d7c.c6, z6cVar), 24, 24));
        int i3 = d7c.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(d7c.u0(i3, z6cVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(d7c.u0(i3, z6cVar));
        this.r.setBackground(d7c.W(d7c.q1(0.1f, d7c.u0(i3, z6cVar)), cn.M(8.0f), cn.M(8.0f)));
    }
}
