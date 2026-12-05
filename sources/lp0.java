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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lp0 extends FrameLayout {
    public final hvb a;
    public final bf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ya6 h;

    public lp0(Activity activity, hvb hvbVar) {
        super(activity);
        this.a = hvbVar;
        LinearLayout l = tg4.l(activity, 0);
        l.setPadding(pl.M(16.0f), pl.M(5.0f), pl.M(8.0f), pl.M(5.0f));
        x6f.b(l, 0.025f, 1.4f);
        addView(l, j0f.e(-1, -1, rt7.D1));
        int i = lvb.Fi;
        Drawable Y = lvb.Y(lvb.p1(0.1f, lvb.v0(i, hvbVar)), 0, 0);
        fwb K = jwb.K(0.1f, i);
        setBackground(Y);
        jwb.j(this, Y, null, K, hvbVar);
        LinearLayout l2 = tg4.l(activity, 1);
        l.addView(l2, j0f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, j0f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = lvb.G6;
        jwb.X(textView, i2, hvbVar);
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, j0f.p(-2, -2, 0.0f, 16));
        rt7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        jwb.X(textView2, i, hvbVar);
        x6f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pl.M(6.33f), 0, pl.M(6.33f), 0);
        ShapeDrawable b0 = lvb.b0(pl.M(9.0f), lvb.p1(0.1f, lvb.v0(i, hvbVar)));
        fwb K2 = jwb.K(0.1f, i);
        textView2.setBackground(b0);
        jwb.j(textView2, b0, K2, null, hvbVar);
        textView2.setText(ag6.M0(2131753140, null));
        linearLayout.addView(textView2, j0f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        jwb.X(textView3, i2, hvbVar);
        textView3.setTypeface(pl.o());
        l2.addView(textView3, j0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        rt7.i(textView3);
        ya6 ya6Var = new ya6(activity, null);
        this.h = ya6Var;
        ya6Var.setTextSize(1, 13.0f);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        jwb.X(ya6Var, i2, hvbVar);
        l2.addView(ya6Var, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rt7.i(ya6Var);
        bf0 bf0Var = new bf0(activity);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(4.0f));
        bf0Var.setVisibility(8);
        l.addView(bf0Var, j0f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(lvb.f0(5, lvb.p1(0.2f, lvb.v0(lvb.W5, hvbVar)), -1));
        x6f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.Ue, hvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new w10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, j0f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final bw1 bw1Var, final e97 e97Var, mz mzVar, mz mzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (e97Var == null) {
            return;
        }
        String str = e97Var.S0;
        TextView textView = this.d;
        CharSequence m = ux3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = e97Var.v;
        ya6 ya6Var = this.h;
        CharSequence m2 = ux3.m(charSequence, ya6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = e97Var.T0;
        TLRPC.MessageMedia messageMedia = e97Var.a1;
        ImageView imageView = this.c;
        bf0 bf0Var = this.b;
        if (messageMedia != null) {
            bf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = e97Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = ze4.x(document.thumbs, 48, false, null, false);
                lr5 b = lr5.b(e97Var.a1.document);
                lr5 c = lr5.c(x, e97Var.a1.document);
                z = true;
                bf0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = ze4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = ze4.x(e97Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    bf0Var.h(0, 0L, lr5.i(x2, e97Var.a1.photo), lr5.i(x3, e97Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = e97Var.V0;
            if (photo2 == null) {
                bf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131744856, null));
                int i = lvb.Fi;
                hvb hvbVar = this.a;
                spannableStringBuilder.setSpan(new jr4(i, hvbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = pl.q.x - pl.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - pl.M(32.0f)) - pl.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131744856, null));
                    spannableStringBuilder.setSpan(new jr4(i, hvbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                ya6Var.setText(m2);
                ya6Var.setOnLinkPressListener(new xa6() { // from class: kp0
                    @Override // xa6
                    public final void a(ClickableSpan clickableSpan) {
                        e97 e97Var2 = e97Var;
                        bw1 bw1Var2 = bw1Var;
                        bw1Var2.Y9(e97Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                bw1Var2.sa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(lp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(mzVar, (byte) 16));
                setOnClickListener(new kg((Object) this, (Object) bw1Var, (Object) e97Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(mzVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = ze4.x(photo2.sizes, 48, true, null, true);
            bf0Var.h(0, 0L, lr5.i(x4, e97Var.V0), lr5.i(ze4.x(e97Var.V0.sizes, 48, true, x4, false), e97Var.V0), null, "48_48", "48_48", null);
            bf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131744856, null));
        int i2 = lvb.Fi;
        hvb hvbVar2 = this.a;
        spannableStringBuilder2.setSpan(new jr4(i2, hvbVar2), 0, spannableStringBuilder2.length(), 33);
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
        ya6Var.setText(m2);
        ya6Var.setOnLinkPressListener(new xa6() { // from class: kp0
            @Override // xa6
            public final void a(ClickableSpan clickableSpan) {
                e97 e97Var2 = e97Var;
                bw1 bw1Var2 = bw1Var;
                bw1Var2.Y9(e97Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        bw1Var2.sa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(lp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(mzVar, (byte) 16));
        setOnClickListener(new kg((Object) this, (Object) bw1Var, (Object) e97Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(mzVar2, (byte) 17));
    }
}
