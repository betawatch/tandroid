// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ff4 extends FrameLayout {
    public final float[] H;
    public final /* synthetic */ xc I;
    public final FrameLayout a;
    public final nka b;
    public final nka c;
    public final ImageView d;
    public final ze4 e;
    public final ac f;
    public final ac h;
    public final TextView n;
    public final e r;
    public String s;
    public float w;
    public ValueAnimator x;
    public o8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff4(xc xcVar, Activity activity, e eVar) {
        super(activity);
        this.I = xcVar;
        this.H = new float[2];
        this.r = eVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        int M = pm.M(8.0f);
        int i = eve.Y6;
        int v0 = eve.v0(null, i, false);
        int v02 = eve.v0(null, i, false);
        int i2 = eve.c6;
        int s = eve.s(v02, eve.v0(null, i2, false));
        Drawable h0 = eve.h0(M, M, M, M, v0, s, s);
        bwe M2 = fwe.M(i);
        bwe p = fwe.p(i, i2);
        frameLayout.setBackground(h0);
        fwe.j(frameLayout, h0, M2, p, null);
        frameLayout.setOnClickListener(new we4(this, (byte) 0));
        addView(frameLayout, f2i.d(-1, 48.0f, 55, 22.0f, 9.0f, 22.0f, 0.0f));
        nka nkaVar = new nka(activity);
        this.b = nkaVar;
        nkaVar.setTextSize(16);
        int i3 = eve.A6;
        fwe.W(nkaVar, i3, null);
        SpannableString spannableString = new SpannableString("t.me/folder/N3k/dImA/bIo");
        ute uteVar = new ute();
        uteVar.a |= 256;
        spannableString.setSpan(new vte(uteVar, 0), 0, spannableString.length(), 33);
        nkaVar.l(spannableString, false);
        nkaVar.setAlpha(1.0f);
        frameLayout.addView(nkaVar, f2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 40.0f, 0.0f));
        nka nkaVar2 = new nka(activity);
        this.c = nkaVar2;
        nkaVar2.setTextSize(16);
        fwe.W(nkaVar2, i3, null);
        nkaVar2.l(spannableString, false);
        nkaVar2.setAlpha(0.0f);
        frameLayout.addView(nkaVar2, f2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.l5, null, PorterDuff.Mode.SRC_IN);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(8);
        imageView.setContentDescription(md6.M0(2131754834, null));
        imageView.setOnClickListener(new we4(this, (byte) 1));
        frameLayout.addView(imageView, f2i.d(40, 40.0f, 21, 4.0f, 4.0f, 4.0f, 4.0f));
        ze4 ze4Var = new ze4(activity);
        this.e = ze4Var;
        addView(ze4Var, f2i.d(-1, 42.0f, 55, 22.0f, 69.0f, 22.0f, 0.0f));
        ac acVar = new ac(activity, (byte) 23);
        this.f = acVar;
        acVar.setGravity(17);
        int i4 = eve.Bi;
        fwe.X(acVar, i4, null);
        acVar.setBackground(eve.W(822083583, 8, 8));
        acVar.setTypeface(pm.o());
        acVar.setTextSize(14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new jm2(0, activity.getDrawable(R.drawable.msg_copy_filled)), 0, 1, 0);
        spannableStringBuilder.setSpan(new dg3(pm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) md6.M0(2131748562, null));
        spannableStringBuilder.append((CharSequence) ".").setSpan(new dg3(pm.M(5.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        acVar.setText(spannableStringBuilder);
        acVar.setOnClickListener(new we4(this, (byte) 2));
        acVar.setAlpha(0.0f);
        acVar.setVisibility(8);
        ze4Var.addView(acVar, f2i.e(-1, -1, 3));
        ac acVar2 = new ac(activity, (byte) 24);
        this.h = acVar2;
        acVar2.setGravity(17);
        fwe.X(acVar2, i4, null);
        acVar2.setBackground(eve.W(822083583, 8, 8));
        acVar2.setTypeface(pm.o());
        acVar2.setTextSize(14.0f);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new jm2(0, activity.getDrawable(R.drawable.msg_share_filled)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new dg3(pm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) md6.M0(2131748561, null));
        spannableStringBuilder2.append((CharSequence) ".").setSpan(new dg3(pm.M(5.0f)), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 0);
        acVar2.setText(spannableStringBuilder2);
        acVar2.setOnClickListener(new we4(this, (byte) 3));
        acVar2.setAlpha(0.0f);
        acVar2.setVisibility(8);
        ze4Var.addView(acVar2, f2i.e(-1, -1, 5));
        TextView textView = new TextView(activity);
        this.n = textView;
        textView.setGravity(17);
        fwe.X(textView, i4, null);
        textView.setBackground(eve.W(822083583, 8, 8));
        textView.setTypeface(pm.o());
        textView.setTextSize(14.0f);
        textView.setText("Generate Invite Link");
        textView.setOnClickListener(new t20(this, (byte) 6));
        textView.setAlpha(1.0f);
        textView.setVisibility(0);
        ze4Var.addView(textView, f2i.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.view.View] */
    public static void a(FrameLayout frameLayout, FrameLayout frameLayout2, float[] fArr) {
        float f = 0.0f;
        float f2 = 0.0f;
        while (frameLayout != frameLayout2) {
            float y = frameLayout.getY() + f;
            f2 += frameLayout.getX();
            if (frameLayout instanceof ScrollView) {
                y -= frameLayout.getScrollY();
            }
            f = y;
            if (!(frameLayout.getParent() instanceof View)) {
                break;
            }
            frameLayout = (View) frameLayout.getParent();
            if (!(frameLayout instanceof ViewGroup)) {
                return;
            }
        }
        fArr[0] = f2 - frameLayout2.getPaddingLeft();
        fArr[1] = f - frameLayout2.getPaddingTop();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(127.0f), TLObject.FLAG_30));
    }
}
