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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kp0 extends FrameLayout {
    public final rtb a;
    public final af0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ma6 h;

    public kp0(Activity activity, rtb rtbVar) {
        super(activity);
        this.a = rtbVar;
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(ol.M(16.0f), ol.M(5.0f), ol.M(8.0f), ol.M(5.0f));
        d5f.b(m, 0.025f, 1.4f);
        addView(m, sye.e(-1, -1, ds7.D1));
        int i = wtb.Fi;
        Drawable Y = wtb.Y(wtb.p1(0.1f, wtb.v0(i, rtbVar)), 0, 0);
        qub K = uub.K(0.1f, i);
        setBackground(Y);
        uub.j(this, Y, null, K, rtbVar);
        LinearLayout m2 = wt2.m(activity, 1);
        m.addView(m2, sye.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, sye.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        textView.setTypeface(ol.o());
        linearLayout.addView(textView, sye.p(-2, -2, 0.0f, 16));
        ds7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        uub.X(textView2, i, rtbVar);
        d5f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(ol.M(6.33f), 0, ol.M(6.33f), 0);
        ShapeDrawable b0 = wtb.b0(ol.M(9.0f), wtb.p1(0.1f, wtb.v0(i, rtbVar)));
        qub K2 = uub.K(0.1f, i);
        textView2.setBackground(b0);
        uub.j(textView2, b0, K2, null, rtbVar);
        textView2.setText(of6.M0(2131753140, null));
        linearLayout.addView(textView2, sye.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, i2, rtbVar);
        textView3.setTypeface(ol.o());
        m2.addView(textView3, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ds7.i(textView3);
        ma6 ma6Var = new ma6(activity, null);
        this.h = ma6Var;
        ma6Var.setTextSize(1, 13.0f);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        uub.X(ma6Var, i2, rtbVar);
        m2.addView(ma6Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ds7.i(ma6Var);
        af0 af0Var = new af0(activity);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(4.0f));
        af0Var.setVisibility(8);
        m.addView(af0Var, sye.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(wtb.f0(5, wtb.p1(0.2f, wtb.v0(wtb.W5, rtbVar)), -1));
        d5f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.Ue, rtbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new v10((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, sye.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final bw1 bw1Var, final s87 s87Var, lz lzVar, lz lzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (s87Var == null) {
            return;
        }
        String str = s87Var.S0;
        TextView textView = this.d;
        CharSequence m = sx3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = s87Var.v;
        ma6 ma6Var = this.h;
        CharSequence m2 = sx3.m(charSequence, ma6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = s87Var.T0;
        TLRPC.MessageMedia messageMedia = s87Var.a1;
        ImageView imageView = this.c;
        af0 af0Var = this.b;
        if (messageMedia != null) {
            af0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = s87Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = pe4.x(document.thumbs, 48, false, null, false);
                cr5 b = cr5.b(s87Var.a1.document);
                cr5 c = cr5.c(x, s87Var.a1.document);
                z = true;
                af0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = pe4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = pe4.x(s87Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    af0Var.i(0, 0L, cr5.i(x2, s87Var.a1.photo), cr5.i(x3, s87Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = s87Var.V0;
            if (photo2 == null) {
                af0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131744901, null));
                int i = wtb.Fi;
                rtb rtbVar = this.a;
                spannableStringBuilder.setSpan(new zq4(i, rtbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = ol.q.x - ol.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - ol.M(32.0f)) - ol.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131744901, null));
                    spannableStringBuilder.setSpan(new zq4(i, rtbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                ma6Var.setText(m2);
                ma6Var.setOnLinkPressListener(new la6() { // from class: jp0
                    @Override // la6
                    public final void a(ClickableSpan clickableSpan) {
                        s87 s87Var2 = s87Var;
                        bw1 bw1Var2 = bw1Var;
                        bw1Var2.Y9(s87Var2, false, false);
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
                setOnClickListener(new jg((Object) this, (Object) bw1Var, (Object) s87Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(lzVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = pe4.x(photo2.sizes, 48, true, null, true);
            af0Var.i(0, 0L, cr5.i(x4, s87Var.V0), cr5.i(pe4.x(s87Var.V0.sizes, 48, true, x4, false), s87Var.V0), null, "48_48", "48_48", null);
            af0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131744901, null));
        int i2 = wtb.Fi;
        rtb rtbVar2 = this.a;
        spannableStringBuilder2.setSpan(new zq4(i2, rtbVar2), 0, spannableStringBuilder2.length(), 33);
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
        ma6Var.setText(m2);
        ma6Var.setOnLinkPressListener(new la6() { // from class: jp0
            @Override // la6
            public final void a(ClickableSpan clickableSpan) {
                s87 s87Var2 = s87Var;
                bw1 bw1Var2 = bw1Var;
                bw1Var2.Y9(s87Var2, false, false);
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
        setOnClickListener(new jg((Object) this, (Object) bw1Var, (Object) s87Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(lzVar2, (byte) 17));
    }
}
