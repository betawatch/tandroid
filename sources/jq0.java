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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jq0 extends FrameLayout {
    public final ule a;
    public final cg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final od6 h;

    public jq0(Activity activity, ule uleVar) {
        super(activity);
        this.a = uleVar;
        LinearLayout m = sh4.m(activity, 0);
        m.setPadding(nm.M(16.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        u0i.b(m, 0.025f, 1.4f);
        addView(m, euh.e(-1, -1, ex7.D1));
        int i = yle.xi;
        Drawable W = yle.W(yle.q1(0.1f, yle.u0(i, uleVar)), 0, 0);
        wme K = ane.K(0.1f, i);
        setBackground(W);
        ane.j(this, W, null, K, uleVar);
        LinearLayout m2 = sh4.m(activity, 1);
        m.addView(m2, euh.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, euh.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, euh.p(-2, -2, 0.0f, 16));
        ex7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        ane.X(textView2, i, uleVar);
        u0i.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(nm.M(6.33f), 0, nm.M(6.33f), 0);
        ShapeDrawable Z = yle.Z(nm.M(9.0f), yle.q1(0.1f, yle.u0(i, uleVar)));
        wme K2 = ane.K(0.1f, i);
        textView2.setBackground(Z);
        ane.j(textView2, Z, K2, null, uleVar);
        textView2.setText(fj6.M0(2131753110, null));
        linearLayout.addView(textView2, euh.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        ane.X(textView3, i2, uleVar);
        textView3.setTypeface(nm.o());
        m2.addView(textView3, euh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ex7.i(textView3);
        od6 od6Var = new od6(activity, null);
        this.h = od6Var;
        od6Var.setTextSize(1, 13.0f);
        ane.G(od6Var, yle.Rc, uleVar);
        ane.X(od6Var, i2, uleVar);
        m2.addView(od6Var, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ex7.i(od6Var);
        cg0 cg0Var = new cg0(activity);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(4.0f));
        cg0Var.setVisibility(8);
        m.addView(cg0Var, euh.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(yle.d0(5, yle.q1(0.2f, yle.u0(yle.Q5, uleVar)), -1));
        u0i.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.Oe, uleVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new z20((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, euh.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final yv1 yv1Var, final dc7 dc7Var, m00 m00Var, hn1 hn1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (dc7Var == null) {
            return;
        }
        String str = dc7Var.S0;
        TextView textView = this.d;
        CharSequence m = oz3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = dc7Var.v;
        od6 od6Var = this.h;
        CharSequence m2 = oz3.m(charSequence, od6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = dc7Var.T0;
        TLRPC.MessageMedia messageMedia = dc7Var.a1;
        ImageView imageView = this.c;
        cg0 cg0Var = this.b;
        if (messageMedia != null) {
            cg0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = dc7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 48, false, null, false);
                au5 b = au5.b(dc7Var.a1.document);
                au5 c = au5.c(y, dc7Var.a1.document);
                z = true;
                cg0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = pg4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = pg4.y(dc7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    cg0Var.h(0, 0L, au5.i(y2, dc7Var.a1.photo), au5.i(y3, dc7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = dc7Var.V0;
            if (photo2 == null) {
                cg0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131744678, null));
                int i = yle.xi;
                ule uleVar = this.a;
                spannableStringBuilder.setSpan(new bt4(i, uleVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = nm.q.x - nm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - nm.M(32.0f)) - nm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131744678, null));
                    spannableStringBuilder.setSpan(new bt4(i, uleVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                od6Var.setText(m2);
                od6Var.setOnLinkPressListener(new nd6() { // from class: iq0
                    @Override // nd6
                    public final void a(ClickableSpan clickableSpan) {
                        dc7 dc7Var2 = dc7Var;
                        yv1 yv1Var2 = yv1Var;
                        yv1Var2.ja(dc7Var2, false, false);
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
                setOnClickListener(new th((Object) this, (Object) yv1Var, (Object) dc7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(hn1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = pg4.y(photo2.sizes, 48, true, null, true);
            cg0Var.h(0, 0L, au5.i(y4, dc7Var.V0), au5.i(pg4.y(dc7Var.V0.sizes, 48, true, y4, false), dc7Var.V0), null, "48_48", "48_48", null);
            cg0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131744678, null));
        int i2 = yle.xi;
        ule uleVar2 = this.a;
        spannableStringBuilder2.setSpan(new bt4(i2, uleVar2), 0, spannableStringBuilder2.length(), 33);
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
        od6Var.setText(m2);
        od6Var.setOnLinkPressListener(new nd6() { // from class: iq0
            @Override // nd6
            public final void a(ClickableSpan clickableSpan) {
                dc7 dc7Var2 = dc7Var;
                yv1 yv1Var2 = yv1Var;
                yv1Var2.ja(dc7Var2, false, false);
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
        setOnClickListener(new th((Object) this, (Object) yv1Var, (Object) dc7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(hn1Var, (byte) 19));
    }
}
