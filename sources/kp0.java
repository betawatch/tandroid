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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kp0 extends FrameLayout {
    public final stb a;
    public final af0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final na6 h;

    public kp0(Activity activity, stb stbVar) {
        super(activity);
        this.a = stbVar;
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(ol.M(16.0f), ol.M(5.0f), ol.M(8.0f), ol.M(5.0f));
        e5f.b(m, 0.025f, 1.4f);
        addView(m, tye.e(-1, -1, es7.D1));
        int i = xtb.Fi;
        Drawable Y = xtb.Y(xtb.p1(0.1f, xtb.v0(i, stbVar)), 0, 0);
        rub K = vub.K(0.1f, i);
        setBackground(Y);
        vub.j(this, Y, null, K, stbVar);
        LinearLayout m2 = wt2.m(activity, 1);
        m.addView(m2, tye.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, tye.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        textView.setTypeface(ol.o());
        linearLayout.addView(textView, tye.p(-2, -2, 0.0f, 16));
        es7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        vub.X(textView2, i, stbVar);
        e5f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(ol.M(6.33f), 0, ol.M(6.33f), 0);
        ShapeDrawable b0 = xtb.b0(ol.M(9.0f), xtb.p1(0.1f, xtb.v0(i, stbVar)));
        rub K2 = vub.K(0.1f, i);
        textView2.setBackground(b0);
        vub.j(textView2, b0, K2, null, stbVar);
        textView2.setText(pf6.M0(2131753140, null));
        linearLayout.addView(textView2, tye.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        vub.X(textView3, i2, stbVar);
        textView3.setTypeface(ol.o());
        m2.addView(textView3, tye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        es7.i(textView3);
        na6 na6Var = new na6(activity, null);
        this.h = na6Var;
        na6Var.setTextSize(1, 13.0f);
        vub.G(na6Var, xtb.Xc, stbVar);
        vub.X(na6Var, i2, stbVar);
        m2.addView(na6Var, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        es7.i(na6Var);
        af0 af0Var = new af0(activity);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(4.0f));
        af0Var.setVisibility(8);
        m.addView(af0Var, tye.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(xtb.f0(5, xtb.p1(0.2f, xtb.v0(xtb.W5, stbVar)), -1));
        e5f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.Ue, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new v10((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, tye.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final bw1 bw1Var, final t87 t87Var, lz lzVar, lz lzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (t87Var == null) {
            return;
        }
        String str = t87Var.S0;
        TextView textView = this.d;
        CharSequence m = sx3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = t87Var.v;
        na6 na6Var = this.h;
        CharSequence m2 = sx3.m(charSequence, na6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = t87Var.T0;
        TLRPC.MessageMedia messageMedia = t87Var.a1;
        ImageView imageView = this.c;
        af0 af0Var = this.b;
        if (messageMedia != null) {
            af0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = t87Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 48, false, null, false);
                dr5 b = dr5.b(t87Var.a1.document);
                dr5 c = dr5.c(x, t87Var.a1.document);
                z = true;
                af0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = qe4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = qe4.x(t87Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    af0Var.i(0, 0L, dr5.i(x2, t87Var.a1.photo), dr5.i(x3, t87Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = t87Var.V0;
            if (photo2 == null) {
                af0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131744901, null));
                int i = xtb.Fi;
                stb stbVar = this.a;
                spannableStringBuilder.setSpan(new ar4(i, stbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = ol.q.x - ol.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - ol.M(32.0f)) - ol.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131744901, null));
                    spannableStringBuilder.setSpan(new ar4(i, stbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                na6Var.setText(m2);
                na6Var.setOnLinkPressListener(new ma6() { // from class: jp0
                    @Override // ma6
                    public final void a(ClickableSpan clickableSpan) {
                        t87 t87Var2 = t87Var;
                        bw1 bw1Var2 = bw1Var;
                        bw1Var2.Y9(t87Var2, false, false);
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
                        clickableSpan.onClick(kp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(lzVar, (byte) 16));
                setOnClickListener(new jg((Object) this, (Object) bw1Var, (Object) t87Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(lzVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = qe4.x(photo2.sizes, 48, true, null, true);
            af0Var.i(0, 0L, dr5.i(x4, t87Var.V0), dr5.i(qe4.x(t87Var.V0.sizes, 48, true, x4, false), t87Var.V0), null, "48_48", "48_48", null);
            af0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pf6.M0(2131744901, null));
        int i2 = xtb.Fi;
        stb stbVar2 = this.a;
        spannableStringBuilder2.setSpan(new ar4(i2, stbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = ol.q.x - ol.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - ol.M(32.0f)) - ol.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        na6Var.setText(m2);
        na6Var.setOnLinkPressListener(new ma6() { // from class: jp0
            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                t87 t87Var2 = t87Var;
                bw1 bw1Var2 = bw1Var;
                bw1Var2.Y9(t87Var2, false, false);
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
                clickableSpan.onClick(kp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(lzVar, (byte) 16));
        setOnClickListener(new jg((Object) this, (Object) bw1Var, (Object) t87Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(lzVar2, (byte) 17));
    }
}
