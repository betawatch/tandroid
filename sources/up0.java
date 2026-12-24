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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class up0 extends FrameLayout {
    public final k0c a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ud6 h;

    public up0(Activity activity, k0c k0cVar) {
        super(activity);
        this.a = k0cVar;
        LinearLayout k = xu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        bdf.b(k, 0.025f, 1.4f);
        addView(k, n6f.e(-1, -1, xw7.D1));
        int i = p0c.xi;
        Drawable W = p0c.W(p0c.p1(0.1f, p0c.u0(i, k0cVar)), 0, 0);
        n1c K = r1c.K(0.1f, i);
        setBackground(W);
        r1c.j(this, W, null, K, k0cVar);
        LinearLayout k2 = xu2.k(activity, 1);
        k.addView(k2, n6f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, n6f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = p0c.A6;
        r1c.X(textView, i2, k0cVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, n6f.p(-2, -2, 0.0f, 16));
        xw7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        r1c.X(textView2, i, k0cVar);
        bdf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Z = p0c.Z(bm.M(9.0f), p0c.p1(0.1f, p0c.u0(i, k0cVar)));
        n1c K2 = r1c.K(0.1f, i);
        textView2.setBackground(Z);
        r1c.j(textView2, Z, K2, null, k0cVar);
        textView2.setText(wi6.M0(2131753142, null));
        linearLayout.addView(textView2, n6f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        r1c.X(textView3, i2, k0cVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, n6f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        xw7.i(textView3);
        ud6 ud6Var = new ud6(activity, null);
        this.h = ud6Var;
        ud6Var.setTextSize(1, 13.0f);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        r1c.X(ud6Var, i2, k0cVar);
        k2.addView(ud6Var, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        xw7.i(ud6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, n6f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(p0c.d0(5, p0c.p1(0.2f, p0c.u0(p0c.Q5, k0cVar)), -1));
        bdf.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.Oe, k0cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, n6f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final zv1 zv1Var, final fc7 fc7Var, yz yzVar, an1 an1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (fc7Var == null) {
            return;
        }
        String str = fc7Var.S0;
        TextView textView = this.d;
        CharSequence m = sy3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = fc7Var.v;
        ud6 ud6Var = this.h;
        CharSequence m2 = sy3.m(charSequence, ud6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = fc7Var.T0;
        TLRPC.MessageMedia messageMedia = fc7Var.a1;
        ImageView imageView = this.c;
        mf0 mf0Var = this.b;
        if (messageMedia != null) {
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = fc7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = uf4.y(document.thumbs, 48, false, null, false);
                gu5 b = gu5.b(fc7Var.a1.document);
                gu5 c = gu5.c(y, fc7Var.a1.document);
                z = true;
                mf0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = uf4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = uf4.y(fc7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    mf0Var.i(0, 0L, gu5.i(y2, fc7Var.a1.photo), gu5.i(y3, fc7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = fc7Var.V0;
            if (photo2 == null) {
                mf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131744739, null));
                int i = p0c.xi;
                k0c k0cVar = this.a;
                spannableStringBuilder.setSpan(new fs4(i, k0cVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = bm.q.x - bm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131744739, null));
                    spannableStringBuilder.setSpan(new fs4(i, k0cVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                ud6Var.setText(m2);
                ud6Var.setOnLinkPressListener(new td6() { // from class: tp0
                    @Override // td6
                    public final void a(ClickableSpan clickableSpan) {
                        fc7 fc7Var2 = fc7Var;
                        zv1 zv1Var2 = zv1Var;
                        zv1Var2.X9(fc7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                zv1Var2.ra(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(up0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(yzVar, (byte) 17));
                setOnClickListener(new wg((Object) this, (Object) zv1Var, (Object) fc7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(an1Var, (byte) 18));
            }
            TLRPC.PhotoSize y4 = uf4.y(photo2.sizes, 48, true, null, true);
            mf0Var.i(0, 0L, gu5.i(y4, fc7Var.V0), gu5.i(uf4.y(fc7Var.V0.sizes, 48, true, y4, false), fc7Var.V0), null, "48_48", "48_48", null);
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131744739, null));
        int i2 = p0c.xi;
        k0c k0cVar2 = this.a;
        spannableStringBuilder2.setSpan(new fs4(i2, k0cVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = bm.q.x - bm.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        ud6Var.setText(m2);
        ud6Var.setOnLinkPressListener(new td6() { // from class: tp0
            @Override // td6
            public final void a(ClickableSpan clickableSpan) {
                fc7 fc7Var2 = fc7Var;
                zv1 zv1Var2 = zv1Var;
                zv1Var2.X9(fc7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        zv1Var2.ra(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(up0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(yzVar, (byte) 17));
        setOnClickListener(new wg((Object) this, (Object) zv1Var, (Object) fc7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(an1Var, (byte) 18));
    }
}
