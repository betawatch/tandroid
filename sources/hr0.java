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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hr0 extends FrameLayout {
    public final bqd a;
    public final vg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final nj6 h;

    public hr0(Activity activity, bqd bqdVar) {
        super(activity);
        this.a = bqdVar;
        LinearLayout m = jl4.m(activity, 0);
        m.setPadding(an.M(16.0f), an.M(5.0f), an.M(8.0f), an.M(5.0f));
        y4h.b(m, 0.025f, 1.4f);
        addView(m, hyg.e(-1, -1, q28.D1));
        int i = fqd.xi;
        Drawable W = fqd.W(fqd.q1(0.1f, fqd.u0(i, bqdVar)), 0, 0);
        drd K = hrd.K(0.1f, i);
        setBackground(W);
        hrd.j(this, W, null, K, bqdVar);
        LinearLayout m2 = jl4.m(activity, 1);
        m.addView(m2, hyg.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, hyg.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        textView.setTypeface(an.o());
        linearLayout.addView(textView, hyg.p(-2, -2, 0.0f, 16));
        q28.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        hrd.X(textView2, i, bqdVar);
        y4h.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(an.M(6.33f), 0, an.M(6.33f), 0);
        ShapeDrawable Z = fqd.Z(an.M(9.0f), fqd.q1(0.1f, fqd.u0(i, bqdVar)));
        drd K2 = hrd.K(0.1f, i);
        textView2.setBackground(Z);
        hrd.j(textView2, Z, K2, null, bqdVar);
        textView2.setText(oo6.M0(2131753110, null));
        linearLayout.addView(textView2, hyg.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        hrd.X(textView3, i2, bqdVar);
        textView3.setTypeface(an.o());
        m2.addView(textView3, hyg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        q28.i(textView3);
        nj6 nj6Var = new nj6(activity, null);
        this.h = nj6Var;
        nj6Var.setTextSize(1, 13.0f);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        hrd.X(nj6Var, i2, bqdVar);
        m2.addView(nj6Var, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        q28.i(nj6Var);
        vg0 vg0Var = new vg0(activity);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(4.0f));
        vg0Var.setVisibility(8);
        m.addView(vg0Var, hyg.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(fqd.d0(5, fqd.q1(0.2f, fqd.u0(fqd.Q5, bqdVar)), -1));
        y4h.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(imageView, fqd.Oe, bqdVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new o30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, hyg.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final qx1 qx1Var, final hh7 hh7Var, b10 b10Var, qo1 qo1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (hh7Var == null) {
            return;
        }
        String str = hh7Var.S0;
        TextView textView = this.d;
        CharSequence m = o24.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = hh7Var.v;
        nj6 nj6Var = this.h;
        CharSequence m2 = o24.m(charSequence, nj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = hh7Var.T0;
        TLRPC.MessageMedia messageMedia = hh7Var.a1;
        ImageView imageView = this.c;
        vg0 vg0Var = this.b;
        if (messageMedia != null) {
            vg0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = hh7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = gk4.y(document.thumbs, 48, false, null, false);
                mz5 b = mz5.b(hh7Var.a1.document);
                mz5 c = mz5.c(y, hh7Var.a1.document);
                z = true;
                vg0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = gk4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = gk4.y(hh7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    vg0Var.h(0, 0L, mz5.i(y2, hh7Var.a1.photo), mz5.i(y3, hh7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = hh7Var.V0;
            if (photo2 == null) {
                vg0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131744711, null));
                int i = fqd.xi;
                bqd bqdVar = this.a;
                spannableStringBuilder.setSpan(new yw4(i, bqdVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = an.q.x - an.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - an.M(32.0f)) - an.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131744711, null));
                    spannableStringBuilder.setSpan(new yw4(i, bqdVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                nj6Var.setText(m2);
                nj6Var.setOnLinkPressListener(new mj6() { // from class: gr0
                    @Override // mj6
                    public final void a(ClickableSpan clickableSpan) {
                        hh7 hh7Var2 = hh7Var;
                        qx1 qx1Var2 = qx1Var;
                        qx1Var2.ja(hh7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                qx1Var2.Da(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(hr0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(b10Var, (byte) 18));
                setOnClickListener(new wh((Object) this, (Object) qx1Var, (Object) hh7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(qo1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = gk4.y(photo2.sizes, 48, true, null, true);
            vg0Var.h(0, 0L, mz5.i(y4, hh7Var.V0), mz5.i(gk4.y(hh7Var.V0.sizes, 48, true, y4, false), hh7Var.V0), null, "48_48", "48_48", null);
            vg0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oo6.M0(2131744711, null));
        int i2 = fqd.xi;
        bqd bqdVar2 = this.a;
        spannableStringBuilder2.setSpan(new yw4(i2, bqdVar2), 0, spannableStringBuilder2.length(), 33);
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
        nj6Var.setText(m2);
        nj6Var.setOnLinkPressListener(new mj6() { // from class: gr0
            @Override // mj6
            public final void a(ClickableSpan clickableSpan) {
                hh7 hh7Var2 = hh7Var;
                qx1 qx1Var2 = qx1Var;
                qx1Var2.ja(hh7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        qx1Var2.Da(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(hr0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(b10Var, (byte) 18));
        setOnClickListener(new wh((Object) this, (Object) qx1Var, (Object) hh7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(qo1Var, (byte) 19));
    }
}
