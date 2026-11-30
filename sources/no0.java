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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class no0 extends FrameLayout {
    public final trb a;
    public final de0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final v86 h;

    public no0(Activity activity, trb trbVar) {
        super(activity);
        this.a = trbVar;
        LinearLayout l = se4.l(activity, 0);
        l.setPadding(hl.M(16.0f), hl.M(5.0f), hl.M(8.0f), hl.M(5.0f));
        c3f.b(l, 0.025f, 1.4f);
        addView(l, rwe.e(-1, -1, lq7.D1));
        int i = xrb.Fi;
        Drawable Y = xrb.Y(xrb.p1(0.1f, xrb.v0(i, trbVar)), 0, 0);
        rsb K = vsb.K(0.1f, i);
        setBackground(Y);
        vsb.j(this, Y, null, K, trbVar);
        LinearLayout l2 = se4.l(activity, 1);
        l.addView(l2, rwe.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, rwe.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        textView.setTypeface(hl.o());
        linearLayout.addView(textView, rwe.p(-2, -2, 0.0f, 16));
        lq7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        vsb.X(textView2, i, trbVar);
        c3f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(hl.M(6.33f), 0, hl.M(6.33f), 0);
        ShapeDrawable b0 = xrb.b0(hl.M(9.0f), xrb.p1(0.1f, xrb.v0(i, trbVar)));
        rsb K2 = vsb.K(0.1f, i);
        textView2.setBackground(b0);
        vsb.j(textView2, b0, K2, null, trbVar);
        textView2.setText(xd6.M0(2131753140, null));
        linearLayout.addView(textView2, rwe.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        vsb.X(textView3, i2, trbVar);
        textView3.setTypeface(hl.o());
        l2.addView(textView3, rwe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        lq7.i(textView3);
        v86 v86Var = new v86(activity, null);
        this.h = v86Var;
        v86Var.setTextSize(1, 13.0f);
        vsb.G(v86Var, xrb.Xc, trbVar);
        vsb.X(v86Var, i2, trbVar);
        l2.addView(v86Var, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        lq7.i(v86Var);
        de0 de0Var = new de0(activity);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(4.0f));
        de0Var.setVisibility(8);
        l.addView(de0Var, rwe.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(xrb.f0(5, xrb.p1(0.2f, xrb.v0(xrb.W5, trbVar)), -1));
        c3f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.Ue, trbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new x00((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, rwe.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final cv1 cv1Var, final a77 a77Var, my myVar, my myVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (a77Var == null) {
            return;
        }
        String str = a77Var.S0;
        TextView textView = this.d;
        CharSequence m = bw3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = a77Var.v;
        v86 v86Var = this.h;
        CharSequence m2 = bw3.m(charSequence, v86Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = a77Var.T0;
        TLRPC.MessageMedia messageMedia = a77Var.a1;
        ImageView imageView = this.c;
        de0 de0Var = this.b;
        if (messageMedia != null) {
            de0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = a77Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = zc4.x(document.thumbs, 48, false, null, false);
                mp5 b = mp5.b(a77Var.a1.document);
                mp5 c = mp5.c(x, a77Var.a1.document);
                z = true;
                de0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = zc4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = zc4.x(a77Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    de0Var.i(0, 0L, mp5.i(x2, a77Var.a1.photo), mp5.i(x3, a77Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = a77Var.V0;
            if (photo2 == null) {
                de0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131744907, null));
                int i = xrb.Fi;
                trb trbVar = this.a;
                spannableStringBuilder.setSpan(new kp4(i, trbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = hl.q.x - hl.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - hl.M(32.0f)) - hl.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131744907, null));
                    spannableStringBuilder.setSpan(new kp4(i, trbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                v86Var.setText(m2);
                v86Var.setOnLinkPressListener(new u86() { // from class: mo0
                    @Override // u86
                    public final void a(ClickableSpan clickableSpan) {
                        a77 a77Var2 = a77Var;
                        cv1 cv1Var2 = cv1Var;
                        cv1Var2.X9(a77Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                cv1Var2.ra(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(no0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(myVar, (byte) 16));
                setOnClickListener(new cg((Object) this, (Object) cv1Var, (Object) a77Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(myVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = zc4.x(photo2.sizes, 48, true, null, true);
            de0Var.i(0, 0L, mp5.i(x4, a77Var.V0), mp5.i(zc4.x(a77Var.V0.sizes, 48, true, x4, false), a77Var.V0), null, "48_48", "48_48", null);
            de0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131744907, null));
        int i2 = xrb.Fi;
        trb trbVar2 = this.a;
        spannableStringBuilder2.setSpan(new kp4(i2, trbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = hl.q.x - hl.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - hl.M(32.0f)) - hl.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        v86Var.setText(m2);
        v86Var.setOnLinkPressListener(new u86() { // from class: mo0
            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                a77 a77Var2 = a77Var;
                cv1 cv1Var2 = cv1Var;
                cv1Var2.X9(a77Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        cv1Var2.ra(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(no0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(myVar, (byte) 16));
        setOnClickListener(new cg((Object) this, (Object) cv1Var, (Object) a77Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(myVar2, (byte) 17));
    }
}
