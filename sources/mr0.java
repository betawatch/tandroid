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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mr0 extends FrameLayout {
    public final h8c a;
    public final yg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final vj6 h;

    public mr0(Activity activity, h8c h8cVar) {
        super(activity);
        this.a = h8cVar;
        LinearLayout m = rl4.m(activity, 0);
        m.setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        anf.b(m, 0.025f, 1.4f);
        addView(m, mgf.e(-1, -1, j38.D1));
        int i = l8c.xi;
        Drawable W = l8c.W(l8c.q1(0.1f, l8c.u0(i, h8cVar)), 0, 0);
        j9c K = n9c.K(0.1f, i);
        setBackground(W);
        n9c.j(this, W, null, K, h8cVar);
        LinearLayout m2 = rl4.m(activity, 1);
        m.addView(m2, mgf.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, mgf.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        textView.setTypeface(cn.o());
        linearLayout.addView(textView, mgf.p(-2, -2, 0.0f, 16));
        j38.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        n9c.X(textView2, i, h8cVar);
        anf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(cn.M(6.33f), 0, cn.M(6.33f), 0);
        ShapeDrawable Z = l8c.Z(cn.M(9.0f), l8c.q1(0.1f, l8c.u0(i, h8cVar)));
        j9c K2 = n9c.K(0.1f, i);
        textView2.setBackground(Z);
        n9c.j(textView2, Z, K2, null, h8cVar);
        textView2.setText(xo6.M0(2131753110, null));
        linearLayout.addView(textView2, mgf.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        n9c.X(textView3, i2, h8cVar);
        textView3.setTypeface(cn.o());
        m2.addView(textView3, mgf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        j38.i(textView3);
        vj6 vj6Var = new vj6(activity, null);
        this.h = vj6Var;
        vj6Var.setTextSize(1, 13.0f);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        n9c.X(vj6Var, i2, h8cVar);
        m2.addView(vj6Var, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        j38.i(vj6Var);
        yg0 yg0Var = new yg0(activity);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(4.0f));
        yg0Var.setVisibility(8);
        m.addView(yg0Var, mgf.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(l8c.d0(5, l8c.q1(0.2f, l8c.u0(l8c.Q5, h8cVar)), -1));
        anf.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.Oe, h8cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new q30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, mgf.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final yx1 yx1Var, final fi7 fi7Var, d10 d10Var, xo1 xo1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (fi7Var == null) {
            return;
        }
        String str = fi7Var.S0;
        TextView textView = this.d;
        CharSequence m = u24.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = fi7Var.v;
        vj6 vj6Var = this.h;
        CharSequence m2 = u24.m(charSequence, vj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = fi7Var.T0;
        TLRPC.MessageMedia messageMedia = fi7Var.a1;
        ImageView imageView = this.c;
        yg0 yg0Var = this.b;
        if (messageMedia != null) {
            yg0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = fi7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 48, false, null, false);
                xz5 b = xz5.b(fi7Var.a1.document);
                xz5 c = xz5.c(y, fi7Var.a1.document);
                z = true;
                yg0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = ok4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = ok4.y(fi7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    yg0Var.h(0, 0L, xz5.i(y2, fi7Var.a1.photo), xz5.i(y3, fi7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = fi7Var.V0;
            if (photo2 == null) {
                yg0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131744708, null));
                int i = l8c.xi;
                h8c h8cVar = this.a;
                spannableStringBuilder.setSpan(new fx4(i, h8cVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = cn.q.x - cn.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - cn.M(32.0f)) - cn.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131744708, null));
                    spannableStringBuilder.setSpan(new fx4(i, h8cVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                vj6Var.setText(m2);
                vj6Var.setOnLinkPressListener(new uj6() { // from class: lr0
                    @Override // uj6
                    public final void a(ClickableSpan clickableSpan) {
                        fi7 fi7Var2 = fi7Var;
                        yx1 yx1Var2 = yx1Var;
                        yx1Var2.fa(fi7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                yx1Var2.za(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(mr0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(d10Var, (byte) 18));
                setOnClickListener(new xh((Object) this, (Object) yx1Var, (Object) fi7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(xo1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = ok4.y(photo2.sizes, 48, true, null, true);
            yg0Var.h(0, 0L, xz5.i(y4, fi7Var.V0), xz5.i(ok4.y(fi7Var.V0.sizes, 48, true, y4, false), fi7Var.V0), null, "48_48", "48_48", null);
            yg0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131744708, null));
        int i2 = l8c.xi;
        h8c h8cVar2 = this.a;
        spannableStringBuilder2.setSpan(new fx4(i2, h8cVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = cn.q.x - cn.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - cn.M(32.0f)) - cn.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        vj6Var.setText(m2);
        vj6Var.setOnLinkPressListener(new uj6() { // from class: lr0
            @Override // uj6
            public final void a(ClickableSpan clickableSpan) {
                fi7 fi7Var2 = fi7Var;
                yx1 yx1Var2 = yx1Var;
                yx1Var2.fa(fi7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        yx1Var2.za(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(mr0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(d10Var, (byte) 18));
        setOnClickListener(new xh((Object) this, (Object) yx1Var, (Object) fi7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(xo1Var, (byte) 19));
    }
}
