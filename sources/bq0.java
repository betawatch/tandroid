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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bq0 extends FrameLayout {
    public final wue a;
    public final wf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final aa6 h;

    public bq0(Activity activity, wue wueVar) {
        super(activity);
        this.a = wueVar;
        LinearLayout n = of4.n(activity, 0);
        n.setPadding(pm.M(16.0f), pm.M(5.0f), pm.M(8.0f), pm.M(5.0f));
        u8i.b(n, 0.025f, 1.4f);
        addView(n, g2i.e(-1, -1, ws7.D1));
        int i = ave.xi;
        Drawable W = ave.W(ave.q1(0.1f, ave.u0(i, wueVar)), 0, 0);
        xve K = bwe.K(0.1f, i);
        setBackground(W);
        bwe.j(this, W, null, K, wueVar);
        LinearLayout n2 = of4.n(activity, 1);
        n.addView(n2, g2i.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        n2.addView(linearLayout, g2i.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        textView.setTypeface(pm.o());
        linearLayout.addView(textView, g2i.p(-2, -2, 0.0f, 16));
        ws7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        bwe.X(textView2, i, wueVar);
        u8i.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pm.M(6.33f), 0, pm.M(6.33f), 0);
        ShapeDrawable Z = ave.Z(pm.M(9.0f), ave.q1(0.1f, ave.u0(i, wueVar)));
        xve K2 = bwe.K(0.1f, i);
        textView2.setBackground(Z);
        bwe.j(textView2, Z, K2, null, wueVar);
        textView2.setText(rf6.M0(2131753110, null));
        linearLayout.addView(textView2, g2i.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        bwe.X(textView3, i2, wueVar);
        textView3.setTypeface(pm.o());
        n2.addView(textView3, g2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ws7.i(textView3);
        aa6 aa6Var = new aa6(activity, null);
        this.h = aa6Var;
        aa6Var.setTextSize(1, 13.0f);
        bwe.G(aa6Var, ave.Rc, wueVar);
        bwe.X(aa6Var, i2, wueVar);
        n2.addView(aa6Var, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ws7.i(aa6Var);
        wf0 wf0Var = new wf0(activity);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(4.0f));
        wf0Var.setVisibility(8);
        n.addView(wf0Var, g2i.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(ave.d0(5, ave.q1(0.2f, ave.u0(ave.Q5, wueVar)), -1));
        u8i.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.Oe, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new u20((byte) 1));
        imageView.setVisibility(8);
        n.addView(imageView, g2i.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final wu1 wu1Var, final z77 z77Var, i00 i00Var, om1 om1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (z77Var == null) {
            return;
        }
        String str = z77Var.S0;
        TextView textView = this.d;
        CharSequence m = wx3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = z77Var.v;
        aa6 aa6Var = this.h;
        CharSequence m2 = wx3.m(charSequence, aa6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = z77Var.T0;
        mfc mfcVar = z77Var.a1;
        ImageView imageView = this.c;
        wf0 wf0Var = this.b;
        if (mfcVar != null) {
            wf0Var.setVisibility(0);
            imageView.setVisibility(8);
            mfc mfcVar2 = z77Var.a1;
            TLRPC.Document document = mfcVar2.document;
            if (document != null) {
                TLRPC.PhotoSize y = le4.y(document.thumbs, 48, false, null, false);
                tq5 c = tq5.c(z77Var.a1.document);
                tq5 d = tq5.d(y, z77Var.a1.document);
                z = true;
                wf0Var.h(0, 0L, c, d, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = mfcVar2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = le4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = le4.y(z77Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    wf0Var.h(0, 0L, tq5.j(y2, z77Var.a1.photo), tq5.j(y3, z77Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = z77Var.V0;
            if (photo2 == null) {
                wf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131744676, null));
                int i = ave.xi;
                wue wueVar = this.a;
                spannableStringBuilder.setSpan(new nq4(i, wueVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = pm.q.x - pm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - pm.M(32.0f)) - pm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131744676, null));
                    spannableStringBuilder.setSpan(new nq4(i, wueVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                aa6Var.setText(m2);
                aa6Var.setOnLinkPressListener(new z96() { // from class: aq0
                    @Override // z96
                    public final void a(ClickableSpan clickableSpan) {
                        z77 z77Var2 = z77Var;
                        wu1 wu1Var2 = wu1Var;
                        wu1Var2.ja(z77Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                wu1Var2.Da(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(bq0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(i00Var, (byte) 18));
                setOnClickListener(new vh((Object) this, (Object) wu1Var, (Object) z77Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(om1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = le4.y(photo2.sizes, 48, true, null, true);
            wf0Var.h(0, 0L, tq5.j(y4, z77Var.V0), tq5.j(le4.y(z77Var.V0.sizes, 48, true, y4, false), z77Var.V0), null, "48_48", "48_48", null);
            wf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131744676, null));
        int i2 = ave.xi;
        wue wueVar2 = this.a;
        spannableStringBuilder2.setSpan(new nq4(i2, wueVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = pm.q.x - pm.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - pm.M(32.0f)) - pm.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        aa6Var.setText(m2);
        aa6Var.setOnLinkPressListener(new z96() { // from class: aq0
            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var2 = z77Var;
                wu1 wu1Var2 = wu1Var;
                wu1Var2.ja(z77Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        wu1Var2.Da(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(bq0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(i00Var, (byte) 18));
        setOnClickListener(new vh((Object) this, (Object) wu1Var, (Object) z77Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(om1Var, (byte) 19));
    }
}
