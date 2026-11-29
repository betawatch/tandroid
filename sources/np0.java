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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class np0 extends FrameLayout {
    public final wqb a;
    public final df0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final n86 h;

    public np0(Activity activity, wqb wqbVar) {
        super(activity);
        this.a = wqbVar;
        LinearLayout m = ht2.m(activity, 0);
        m.setPadding(hm.L(16.0f), hm.L(5.0f), hm.L(8.0f), hm.L(5.0f));
        s1f.b(m, 0.025f, 1.4f);
        addView(m, dve.e(-1, -1, op7.D1));
        int i = brb.Fi;
        Drawable Y = brb.Y(brb.p1(0.1f, brb.v0(i, wqbVar)), 0, 0);
        wrb K = asb.K(0.1f, i);
        setBackground(Y);
        asb.j(this, Y, null, K, wqbVar);
        LinearLayout m2 = ht2.m(activity, 1);
        m.addView(m2, dve.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, dve.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        textView.setTypeface(hm.o());
        linearLayout.addView(textView, dve.p(-2, -2, 0.0f, 16));
        op7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        asb.X(textView2, i, wqbVar);
        s1f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(hm.L(6.33f), 0, hm.L(6.33f), 0);
        ShapeDrawable b0 = brb.b0(hm.L(9.0f), brb.p1(0.1f, brb.v0(i, wqbVar)));
        wrb K2 = asb.K(0.1f, i);
        textView2.setBackground(b0);
        asb.j(textView2, b0, K2, null, wqbVar);
        textView2.setText(nd6.M0(2131753116, null));
        linearLayout.addView(textView2, dve.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        asb.X(textView3, i2, wqbVar);
        textView3.setTypeface(hm.o());
        m2.addView(textView3, dve.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        op7.i(textView3);
        n86 n86Var = new n86(activity, null);
        this.h = n86Var;
        n86Var.setTextSize(1, 13.0f);
        asb.G(n86Var, brb.Xc, wqbVar);
        asb.X(n86Var, i2, wqbVar);
        m2.addView(n86Var, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        op7.i(n86Var);
        df0 df0Var = new df0(activity);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(4.0f));
        df0Var.setVisibility(8);
        m.addView(df0Var, dve.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(brb.f0(5, brb.p1(0.2f, brb.v0(brb.W5, wqbVar)), -1));
        s1f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.Ue, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new x10((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, dve.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final zv1 zv1Var, final s67 s67Var, mz mzVar, mz mzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (s67Var == null) {
            return;
        }
        String str = s67Var.S0;
        TextView textView = this.d;
        CharSequence m = uw3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = s67Var.v;
        n86 n86Var = this.h;
        CharSequence m2 = uw3.m(charSequence, n86Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = s67Var.T0;
        TLRPC.MessageMedia messageMedia = s67Var.a1;
        ImageView imageView = this.c;
        df0 df0Var = this.b;
        if (messageMedia != null) {
            df0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = s67Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 48, false, null, false);
                ep5 b = ep5.b(s67Var.a1.document);
                ep5 c = ep5.c(w, s67Var.a1.document);
                z = true;
                df0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize w2 = ad4.w(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize w3 = ad4.w(s67Var.a1.photo.sizes, 48, true, w2, false);
                    z = true;
                    df0Var.i(0, 0L, ep5.i(w2, s67Var.a1.photo), ep5.i(w3, s67Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = s67Var.V0;
            if (photo2 == null) {
                df0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131744883, null));
                int i = brb.Fi;
                wqb wqbVar = this.a;
                spannableStringBuilder.setSpan(new kp4(i, wqbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float L = hm.q.x - hm.L(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((L - textView2.getPaint().measureText(textView2.getText().toString())) - hm.L(32.0f)) - hm.L(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131744883, null));
                    spannableStringBuilder.setSpan(new kp4(i, wqbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                n86Var.setText(m2);
                n86Var.setOnLinkPressListener(new m86() { // from class: mp0
                    @Override // m86
                    public final void a(ClickableSpan clickableSpan) {
                        s67 s67Var2 = s67Var;
                        zv1 zv1Var2 = zv1Var;
                        zv1Var2.Z9(s67Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                zv1Var2.ta(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(np0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(mzVar, (byte) 17));
                setOnClickListener(new ch((Object) this, (Object) zv1Var, (Object) s67Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(mzVar2, (byte) 18));
            }
            TLRPC.PhotoSize w4 = ad4.w(photo2.sizes, 48, true, null, true);
            df0Var.i(0, 0L, ep5.i(w4, s67Var.V0), ep5.i(ad4.w(s67Var.V0.sizes, 48, true, w4, false), s67Var.V0), null, "48_48", "48_48", null);
            df0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131744883, null));
        int i2 = brb.Fi;
        wqb wqbVar2 = this.a;
        spannableStringBuilder2.setSpan(new kp4(i2, wqbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float L2 = hm.q.x - hm.L(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((L2 - textView22.getPaint().measureText(textView22.getText().toString())) - hm.L(32.0f)) - hm.L(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        n86Var.setText(m2);
        n86Var.setOnLinkPressListener(new m86() { // from class: mp0
            @Override // m86
            public final void a(ClickableSpan clickableSpan) {
                s67 s67Var2 = s67Var;
                zv1 zv1Var2 = zv1Var;
                zv1Var2.Z9(s67Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        zv1Var2.ta(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(np0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(mzVar, (byte) 17));
        setOnClickListener(new ch((Object) this, (Object) zv1Var, (Object) s67Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(mzVar2, (byte) 18));
    }
}
