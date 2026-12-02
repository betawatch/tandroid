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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ks extends FrameLayout implements as7 {
    public final int a;
    public final na6 b;
    public final Runnable c;

    public ks(Context context, int i, stb stbVar, Runnable runnable, bf3 bf3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        ix2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = ol.M(80.0f);
        int i2 = xtb.K7;
        ShapeDrawable K = xtb.K(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        imageView.setBackground(K);
        vub.j(imageView, K, M2, null, stbVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, tye.t(80, 80, 49, 0, bf3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        vub.X(textView, xtb.j5, stbVar);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        textView.setText(pf6.M0(2131754152, null));
        linearLayout.addView(textView, tye.t(-1, -2, 1, 32, 0, 32, 9));
        na6 na6Var = new na6(context, null);
        this.b = na6Var;
        na6Var.setTextSize(1, 14.0f);
        vub.X(na6Var, xtb.z6, stbVar);
        na6Var.setGravity(1);
        b();
        linearLayout.addView(na6Var, tye.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, pf6.N0("ArchiveHintSection1"), pf6.N0("ArchiveHintSection1Info"), stbVar), tye.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, pf6.N0("ArchiveHintSection2"), pf6.N0("ArchiveHintSection2Info"), stbVar), tye.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, pf6.N0("ArchiveHintSection3"), pf6.N0("ArchiveHintSection3Info"), stbVar), tye.t(-1, -2, 7, 32, 0, 32, 16));
        if (bf3Var != null) {
            a61 i3 = utb.i(24, stbVar, context, true);
            i3.i(pf6.N0("GotIt"), false, true);
            i3.setOnClickListener(new k1(bf3Var, (byte) 9));
            linearLayout.addView(i3, tye.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, stb stbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = xtb.j5;
        vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, tye.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        vub.X(textView, i2, stbVar);
        textView.setTypeface(ol.o());
        textView.setTextSize(0, ol.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, tye.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        vub.X(textView2, xtb.z6, stbVar);
        textView2.setTextSize(0, ol.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, tye.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, tye.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = ix2.r(this.a).Y;
        String N0 = pf6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = xtb.Xc;
        SpannableStringBuilder O2 = ol.O2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        mo2 mo2Var = new mo2(0, mutate);
        mo2Var.a(i);
        mo2Var.c(ol.M(18.0f));
        mo2Var.F = ol.M(11.0f);
        mo2Var.r = -ol.M(5.0f);
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        this.b.setText(ol.H2(O2, spannableString, ">"));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.k0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.k0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.k0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
