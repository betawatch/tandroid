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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jq0 extends FrameLayout {
    public final wie a;
    public final cg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final kd6 h;

    public jq0(Activity activity, wie wieVar) {
        super(activity);
        this.a = wieVar;
        LinearLayout m = rh4.m(activity, 0);
        m.setPadding(nm.M(16.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        cxh.b(m, 0.025f, 1.4f);
        addView(m, nqh.e(-1, -1, yv7.D1));
        int i = aje.xi;
        Drawable W = aje.W(aje.q1(0.1f, aje.u0(i, wieVar)), 0, 0);
        yje K = cke.K(0.1f, i);
        setBackground(W);
        cke.j(this, W, null, K, wieVar);
        LinearLayout m2 = rh4.m(activity, 1);
        m.addView(m2, nqh.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, nqh.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, nqh.p(-2, -2, 0.0f, 16));
        yv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        cke.X(textView2, i, wieVar);
        cxh.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(nm.M(6.33f), 0, nm.M(6.33f), 0);
        ShapeDrawable Z = aje.Z(nm.M(9.0f), aje.q1(0.1f, aje.u0(i, wieVar)));
        yje K2 = cke.K(0.1f, i);
        textView2.setBackground(Z);
        cke.j(textView2, Z, K2, null, wieVar);
        textView2.setText(ki6.M0(2131753110, null));
        linearLayout.addView(textView2, nqh.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        cke.X(textView3, i2, wieVar);
        textView3.setTypeface(nm.o());
        m2.addView(textView3, nqh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        yv7.i(textView3);
        kd6 kd6Var = new kd6(activity, null);
        this.h = kd6Var;
        kd6Var.setTextSize(1, 13.0f);
        cke.G(kd6Var, aje.Rc, wieVar);
        cke.X(kd6Var, i2, wieVar);
        m2.addView(kd6Var, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        yv7.i(kd6Var);
        cg0 cg0Var = new cg0(activity);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(4.0f));
        cg0Var.setVisibility(8);
        m.addView(cg0Var, nqh.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(aje.d0(5, aje.q1(0.2f, aje.u0(aje.Q5, wieVar)), -1));
        cxh.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.Oe, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new z20((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, nqh.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final yv1 yv1Var, final xa7 xa7Var, m00 m00Var, gn1 gn1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (xa7Var == null) {
            return;
        }
        String str = xa7Var.S0;
        TextView textView = this.d;
        CharSequence m = nz3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = xa7Var.v;
        kd6 kd6Var = this.h;
        CharSequence m2 = nz3.m(charSequence, kd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = xa7Var.T0;
        TLRPC.MessageMedia messageMedia = xa7Var.a1;
        ImageView imageView = this.c;
        cg0 cg0Var = this.b;
        if (messageMedia != null) {
            cg0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = xa7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = og4.y(document.thumbs, 48, false, null, false);
                yt5 b = yt5.b(xa7Var.a1.document);
                yt5 c = yt5.c(y, xa7Var.a1.document);
                z = true;
                cg0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = og4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = og4.y(xa7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    cg0Var.h(0, 0L, yt5.i(y2, xa7Var.a1.photo), yt5.i(y3, xa7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = xa7Var.V0;
            if (photo2 == null) {
                cg0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131744711, null));
                int i = aje.xi;
                wie wieVar = this.a;
                spannableStringBuilder.setSpan(new at4(i, wieVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = nm.q.x - nm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - nm.M(32.0f)) - nm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131744711, null));
                    spannableStringBuilder.setSpan(new at4(i, wieVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                kd6Var.setText(m2);
                kd6Var.setOnLinkPressListener(new jd6() { // from class: iq0
                    @Override // jd6
                    public final void a(ClickableSpan clickableSpan) {
                        xa7 xa7Var2 = xa7Var;
                        yv1 yv1Var2 = yv1Var;
                        yv1Var2.ja(xa7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                yv1Var2.Da(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(jq0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(m00Var, (byte) 18));
                setOnClickListener(new th((Object) this, (Object) yv1Var, (Object) xa7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(gn1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = og4.y(photo2.sizes, 48, true, null, true);
            cg0Var.h(0, 0L, yt5.i(y4, xa7Var.V0), yt5.i(og4.y(xa7Var.V0.sizes, 48, true, y4, false), xa7Var.V0), null, "48_48", "48_48", null);
            cg0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131744711, null));
        int i2 = aje.xi;
        wie wieVar2 = this.a;
        spannableStringBuilder2.setSpan(new at4(i2, wieVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = nm.q.x - nm.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - nm.M(32.0f)) - nm.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        kd6Var.setText(m2);
        kd6Var.setOnLinkPressListener(new jd6() { // from class: iq0
            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                xa7 xa7Var2 = xa7Var;
                yv1 yv1Var2 = yv1Var;
                yv1Var2.ja(xa7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        yv1Var2.Da(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(jq0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(m00Var, (byte) 18));
        setOnClickListener(new th((Object) this, (Object) yv1Var, (Object) xa7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(gn1Var, (byte) 19));
    }
}
