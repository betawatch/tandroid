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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hr0 extends FrameLayout {
    public final krd a;
    public final vg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final pj6 h;

    public hr0(Activity activity, krd krdVar) {
        super(activity);
        this.a = krdVar;
        LinearLayout m = kl4.m(activity, 0);
        m.setPadding(an.M(16.0f), an.M(5.0f), an.M(8.0f), an.M(5.0f));
        m6h.b(m, 0.025f, 1.4f);
        addView(m, tzg.e(-1, -1, e38.D1));
        int i = ord.xi;
        Drawable W = ord.W(ord.q1(0.1f, ord.u0(i, krdVar)), 0, 0);
        msd K = qsd.K(0.1f, i);
        setBackground(W);
        qsd.j(this, W, null, K, krdVar);
        LinearLayout m2 = kl4.m(activity, 1);
        m.addView(m2, tzg.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, tzg.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        textView.setTypeface(an.o());
        linearLayout.addView(textView, tzg.p(-2, -2, 0.0f, 16));
        e38.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        qsd.X(textView2, i, krdVar);
        m6h.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(an.M(6.33f), 0, an.M(6.33f), 0);
        ShapeDrawable Z = ord.Z(an.M(9.0f), ord.q1(0.1f, ord.u0(i, krdVar)));
        msd K2 = qsd.K(0.1f, i);
        textView2.setBackground(Z);
        qsd.j(textView2, Z, K2, null, krdVar);
        textView2.setText(qo6.M0(2131753110, null));
        linearLayout.addView(textView2, tzg.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        qsd.X(textView3, i2, krdVar);
        textView3.setTypeface(an.o());
        m2.addView(textView3, tzg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        e38.i(textView3);
        pj6 pj6Var = new pj6(activity, null);
        this.h = pj6Var;
        pj6Var.setTextSize(1, 13.0f);
        qsd.G(pj6Var, ord.Rc, krdVar);
        qsd.X(pj6Var, i2, krdVar);
        m2.addView(pj6Var, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        e38.i(pj6Var);
        vg0 vg0Var = new vg0(activity);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(4.0f));
        vg0Var.setVisibility(8);
        m.addView(vg0Var, tzg.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(ord.d0(5, ord.q1(0.2f, ord.u0(ord.Q5, krdVar)), -1));
        m6h.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.Oe, krdVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new o30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, tzg.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final rx1 rx1Var, final vh7 vh7Var, b10 b10Var, ro1 ro1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (vh7Var == null) {
            return;
        }
        String str = vh7Var.S0;
        TextView textView = this.d;
        CharSequence m = p24.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = vh7Var.v;
        pj6 pj6Var = this.h;
        CharSequence m2 = p24.m(charSequence, pj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = vh7Var.T0;
        TLRPC.MessageMedia messageMedia = vh7Var.a1;
        ImageView imageView = this.c;
        vg0 vg0Var = this.b;
        if (messageMedia != null) {
            vg0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = vh7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 48, false, null, false);
                oz5 b = oz5.b(vh7Var.a1.document);
                oz5 c = oz5.c(y, vh7Var.a1.document);
                z = true;
                vg0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = hk4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = hk4.y(vh7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    vg0Var.h(0, 0L, oz5.i(y2, vh7Var.a1.photo), oz5.i(y3, vh7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = vh7Var.V0;
            if (photo2 == null) {
                vg0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131744711, null));
                int i = ord.xi;
                krd krdVar = this.a;
                spannableStringBuilder.setSpan(new zw4(i, krdVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = an.q.x - an.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - an.M(32.0f)) - an.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131744711, null));
                    spannableStringBuilder.setSpan(new zw4(i, krdVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                pj6Var.setText(m2);
                pj6Var.setOnLinkPressListener(new oj6() { // from class: gr0
                    @Override // oj6
                    public final void a(ClickableSpan clickableSpan) {
                        vh7 vh7Var2 = vh7Var;
                        rx1 rx1Var2 = rx1Var;
                        rx1Var2.ja(vh7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                rx1Var2.Da(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(hr0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(b10Var, (byte) 18));
                setOnClickListener(new wh((Object) this, (Object) rx1Var, (Object) vh7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(ro1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = hk4.y(photo2.sizes, 48, true, null, true);
            vg0Var.h(0, 0L, oz5.i(y4, vh7Var.V0), oz5.i(hk4.y(vh7Var.V0.sizes, 48, true, y4, false), vh7Var.V0), null, "48_48", "48_48", null);
            vg0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131744711, null));
        int i2 = ord.xi;
        krd krdVar2 = this.a;
        spannableStringBuilder2.setSpan(new zw4(i2, krdVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = an.q.x - an.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - an.M(32.0f)) - an.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        pj6Var.setText(m2);
        pj6Var.setOnLinkPressListener(new oj6() { // from class: gr0
            @Override // oj6
            public final void a(ClickableSpan clickableSpan) {
                vh7 vh7Var2 = vh7Var;
                rx1 rx1Var2 = rx1Var;
                rx1Var2.ja(vh7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        rx1Var2.Da(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(hr0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(b10Var, (byte) 18));
        setOnClickListener(new wh((Object) this, (Object) rx1Var, (Object) vh7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(ro1Var, (byte) 19));
    }
}
