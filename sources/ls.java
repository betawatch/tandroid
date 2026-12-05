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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ls extends FrameLayout implements nt7 {
    public final int a;
    public final ya6 b;
    public final Runnable c;

    public ls(Context context, int i, hvb hvbVar, Runnable runnable, bf3 bf3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        ix2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = pl.M(80.0f);
        int i2 = lvb.K7;
        ShapeDrawable K = lvb.K(M, lvb.v0(i2, hvbVar));
        fwb M2 = jwb.M(i2);
        imageView.setBackground(K);
        jwb.j(imageView, K, M2, null, hvbVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, j0f.t(80, 80, 49, 0, bf3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        jwb.X(textView, lvb.j5, hvbVar);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        textView.setText(ag6.M0(2131754152, null));
        linearLayout.addView(textView, j0f.t(-1, -2, 1, 32, 0, 32, 9));
        ya6 ya6Var = new ya6(context, null);
        this.b = ya6Var;
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        ya6Var.setGravity(1);
        b();
        linearLayout.addView(ya6Var, j0f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, ag6.N0("ArchiveHintSection1"), ag6.N0("ArchiveHintSection1Info"), hvbVar), j0f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, ag6.N0("ArchiveHintSection2"), ag6.N0("ArchiveHintSection2Info"), hvbVar), j0f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, ag6.N0("ArchiveHintSection3"), ag6.N0("ArchiveHintSection3Info"), hvbVar), j0f.t(-1, -2, 7, 32, 0, 32, 16));
        if (bf3Var != null) {
            b61 i3 = wub.i(24, hvbVar, context, true);
            i3.i(ag6.N0("GotIt"), false, true);
            i3.setOnClickListener(new k1(bf3Var, (byte) 9));
            linearLayout.addView(i3, j0f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, hvb hvbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = lvb.j5;
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, j0f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        jwb.X(textView, i2, hvbVar);
        textView.setTypeface(pl.o());
        textView.setTextSize(0, pl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, j0f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        jwb.X(textView2, lvb.z6, hvbVar);
        textView2.setTextSize(0, pl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, j0f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, j0f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = ix2.r(this.a).Y;
        String N0 = ag6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = lvb.Xc;
        SpannableStringBuilder P2 = pl.P2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        no2 no2Var = new no2(0, mutate);
        no2Var.a(i);
        no2Var.c(pl.M(18.0f));
        no2Var.F = pl.M(11.0f);
        no2Var.r = -pl.M(5.0f);
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        this.b.setText(pl.I2(P2, spannableString, ">"));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.a).b(this, rt7.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.a).n(this, rt7.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
