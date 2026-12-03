// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lp0 extends FrameLayout {
    public final stb a;
    public final bf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final oa6 h;

    public lp0(Activity activity, stb stbVar) {
        super(activity);
        this.a = stbVar;
        LinearLayout l = zt2.l(activity, 0);
        l.setPadding(pl.M(16.0f), pl.M(5.0f), pl.M(8.0f), pl.M(5.0f));
        d5f.b(l, 0.025f, 1.4f);
        addView(l, sye.e(-1, -1, es7.D1));
        int i = wtb.Fi;
        Drawable Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i, stbVar)), 0, 0);
        qub K = uub.K(0.1f, i);
        setBackground(Y);
        uub.j(this, Y, null, K, stbVar);
        LinearLayout l2 = zt2.l(activity, 1);
        l.addView(l2, sye.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, sye.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = wtb.G6;
        uub.X(textView, i2, stbVar);
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, sye.p(-2, -2, 0.0f, 16));
        es7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        uub.X(textView2, i, stbVar);
        d5f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pl.M(6.33f), 0, pl.M(6.33f), 0);
        ShapeDrawable b0 = wtb.b0(pl.M(9.0f), wtb.p1(0.1f, wtb.v0(i, stbVar)));
        qub K2 = uub.K(0.1f, i);
        textView2.setBackground(b0);
        uub.j(textView2, b0, K2, null, stbVar);
        textView2.setText(qf6.M0(2131753140, null));
        linearLayout.addView(textView2, sye.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, i2, stbVar);
        textView3.setTypeface(pl.o());
        l2.addView(textView3, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        es7.i(textView3);
        oa6 oa6Var = new oa6(activity, null);
        this.h = oa6Var;
        oa6Var.setTextSize(1, 13.0f);
        uub.G(oa6Var, wtb.Xc, stbVar);
        uub.X(oa6Var, i2, stbVar);
        l2.addView(oa6Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        es7.i(oa6Var);
        bf0 bf0Var = new bf0(activity);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(4.0f));
        bf0Var.setVisibility(8);
        l.addView(bf0Var, sye.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(wtb.f0(5, wtb.p1(0.2f, wtb.v0(wtb.W5, stbVar)), -1));
        d5f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.Ue, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new w10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, sye.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final cw1 cw1Var, final u87 u87Var, mz mzVar, mz mzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (u87Var == null) {
            return;
        }
        String str = u87Var.S0;
        TextView textView = this.d;
        CharSequence m = tx3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = u87Var.v;
        oa6 oa6Var = this.h;
        CharSequence m2 = tx3.m(charSequence, oa6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = u87Var.T0;
        TLRPC.MessageMedia messageMedia = u87Var.a1;
        ImageView imageView = this.c;
        bf0 bf0Var = this.b;
        if (messageMedia != null) {
            bf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = u87Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 48, false, null, false);
                er5 b = er5.b(u87Var.a1.document);
                er5 c = er5.c(x, u87Var.a1.document);
                z = true;
                bf0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = qe4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = qe4.x(u87Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    bf0Var.i(0, 0L, er5.i(x2, u87Var.a1.photo), er5.i(x3, u87Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = u87Var.V0;
            if (photo2 == null) {
                bf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131744898, null));
                int i = wtb.Fi;
                stb stbVar = this.a;
                spannableStringBuilder.setSpan(new br4(i, stbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = pl.q.x - pl.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - pl.M(32.0f)) - pl.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131744898, null));
                    spannableStringBuilder.setSpan(new br4(i, stbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                oa6Var.setText(m2);
                oa6Var.setOnLinkPressListener(new na6() { // from class: kp0
                    @Override // na6
                    public final void a(ClickableSpan clickableSpan) {
                        u87 u87Var2 = u87Var;
                        cw1 cw1Var2 = cw1Var;
                        cw1Var2.Y9(u87Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                cw1Var2.sa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(lp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(mzVar, (byte) 16));
                setOnClickListener(new kg((Object) this, (Object) cw1Var, (Object) u87Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(mzVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = qe4.x(photo2.sizes, 48, true, null, true);
            bf0Var.i(0, 0L, er5.i(x4, u87Var.V0), er5.i(qe4.x(u87Var.V0.sizes, 48, true, x4, false), u87Var.V0), null, "48_48", "48_48", null);
            bf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131744898, null));
        int i2 = wtb.Fi;
        stb stbVar2 = this.a;
        spannableStringBuilder2.setSpan(new br4(i2, stbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = pl.q.x - pl.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - pl.M(32.0f)) - pl.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        oa6Var.setText(m2);
        oa6Var.setOnLinkPressListener(new na6() { // from class: kp0
            @Override // na6
            public final void a(ClickableSpan clickableSpan) {
                u87 u87Var2 = u87Var;
                cw1 cw1Var2 = cw1Var;
                cw1Var2.Y9(u87Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        cw1Var2.sa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(lp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(mzVar, (byte) 16));
        setOnClickListener(new kg((Object) this, (Object) cw1Var, (Object) u87Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(mzVar2, (byte) 17));
    }
}
