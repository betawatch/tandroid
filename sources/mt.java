// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mt extends FrameLayout implements fq7 {
    public final int a;
    public final x76 b;
    public final Runnable c;

    public mt(Context context, int i, ave aveVar, Runnable runnable, la3 la3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        wu2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = pm.M(80.0f);
        int i2 = eve.E7;
        ShapeDrawable I = eve.I(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        imageView.setBackground(I);
        fwe.j(imageView, I, M2, null, aveVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, f2i.t(80, 80, 49, 0, la3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        fwe.X(textView, eve.d5, aveVar);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        textView.setText(md6.M0(2131754120, null));
        linearLayout.addView(textView, f2i.t(-1, -2, 1, 32, 0, 32, 9));
        x76 x76Var = new x76(context, null);
        this.b = x76Var;
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, eve.t6, aveVar);
        x76Var.setGravity(1);
        b();
        linearLayout.addView(x76Var, f2i.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, md6.N0("ArchiveHintSection1"), md6.N0("ArchiveHintSection1Info"), aveVar), f2i.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, md6.N0("ArchiveHintSection2"), md6.N0("ArchiveHintSection2Info"), aveVar), f2i.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, md6.N0("ArchiveHintSection3"), md6.N0("ArchiveHintSection3Info"), aveVar), f2i.t(-1, -2, 7, 32, 0, 32, 16));
        if (la3Var != null) {
            e61 g = dja.g(24, aveVar, context, true);
            g.i(md6.N0("GotIt"), false, true);
            g.setOnClickListener(new j1(la3Var, (byte) 11));
            linearLayout.addView(g, f2i.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, ave aveVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = eve.d5;
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, f2i.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        fwe.X(textView, i2, aveVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(0, pm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, f2i.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        fwe.X(textView2, eve.t6, aveVar);
        textView2.setTextSize(0, pm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, f2i.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, f2i.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        iwb iwbVar = wu2.r(this.a).b0;
        String N0 = md6.N0(iwbVar != null ? iwbVar.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = eve.Rc;
        SpannableStringBuilder S2 = pm.S2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        jm2 jm2Var = new jm2(0, mutate);
        jm2Var.a(i);
        jm2Var.c(pm.M(18.0f));
        jm2Var.I = pm.M(11.0f);
        jm2Var.r = -pm.M(5.0f);
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        this.b.setText(pm.L2(S2, spannableString, ">"));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.a).b(this, jq7.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
