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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mq0 extends FrameLayout {
    public final f6c a;
    public final xf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final mi6 h;

    public mq0(Activity activity, f6c f6cVar) {
        super(activity);
        this.a = f6cVar;
        LinearLayout m = nk4.m(activity, 0);
        m.setPadding(cm.M(16.0f), cm.M(5.0f), cm.M(8.0f), cm.M(5.0f));
        nkf.b(m, 0.025f, 1.4f);
        addView(m, zdf.e(-1, -1, v18.D1));
        int i = j6c.xi;
        Drawable V = j6c.V(j6c.p1(0.1f, j6c.u0(i, f6cVar)), 0, 0);
        i7c K = m7c.K(0.1f, i);
        setBackground(V);
        m7c.j(this, V, null, K, f6cVar);
        LinearLayout m2 = nk4.m(activity, 1);
        m.addView(m2, zdf.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, zdf.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        textView.setTypeface(cm.o());
        linearLayout.addView(textView, zdf.p(-2, -2, 0.0f, 16));
        v18.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        m7c.X(textView2, i, f6cVar);
        nkf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(cm.M(6.33f), 0, cm.M(6.33f), 0);
        ShapeDrawable Y = j6c.Y(cm.M(9.0f), j6c.p1(0.1f, j6c.u0(i, f6cVar)));
        i7c K2 = m7c.K(0.1f, i);
        textView2.setBackground(Y);
        m7c.j(textView2, Y, K2, null, f6cVar);
        textView2.setText(on6.M0(2131753142, null));
        linearLayout.addView(textView2, zdf.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        m7c.X(textView3, i2, f6cVar);
        textView3.setTypeface(cm.o());
        m2.addView(textView3, zdf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        v18.i(textView3);
        mi6 mi6Var = new mi6(activity, null);
        this.h = mi6Var;
        mi6Var.setTextSize(1, 13.0f);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        m7c.X(mi6Var, i2, f6cVar);
        m2.addView(mi6Var, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        v18.i(mi6Var);
        xf0 xf0Var = new xf0(activity);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(4.0f));
        xf0Var.setVisibility(8);
        m.addView(xf0Var, zdf.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(j6c.c0(5, j6c.p1(0.2f, j6c.u0(j6c.Q5, f6cVar)), -1));
        nkf.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.Oe, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new p20((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, zdf.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final zw1 zw1Var, final ug7 ug7Var, d00 d00Var, d00 d00Var2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (ug7Var == null) {
            return;
        }
        String str = ug7Var.S0;
        TextView textView = this.d;
        CharSequence m = m14.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = ug7Var.v;
        mi6 mi6Var = this.h;
        CharSequence m2 = m14.m(charSequence, mi6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = ug7Var.T0;
        TLRPC.MessageMedia messageMedia = ug7Var.a1;
        ImageView imageView = this.c;
        xf0 xf0Var = this.b;
        if (messageMedia != null) {
            xf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = ug7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 48, false, null, false);
                qy5 b = qy5.b(ug7Var.a1.document);
                qy5 c = qy5.c(x, ug7Var.a1.document);
                z = true;
                xf0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = kj4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = kj4.x(ug7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    xf0Var.h(0, 0L, qy5.i(x2, ug7Var.a1.photo), qy5.i(x3, ug7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = ug7Var.V0;
            if (photo2 == null) {
                xf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131744782, null));
                int i = j6c.xi;
                f6c f6cVar = this.a;
                spannableStringBuilder.setSpan(new bw4(i, f6cVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = cm.q.x - cm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - cm.M(32.0f)) - cm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131744782, null));
                    spannableStringBuilder.setSpan(new bw4(i, f6cVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                mi6Var.setText(m2);
                mi6Var.setOnLinkPressListener(new li6() { // from class: lq0
                    @Override // li6
                    public final void a(ClickableSpan clickableSpan) {
                        ug7 ug7Var2 = ug7Var;
                        zw1 zw1Var2 = zw1Var;
                        zw1Var2.ca(ug7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                zw1Var2.wa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(mq0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(d00Var, (byte) 17));
                setOnClickListener(new xg((Object) this, (Object) zw1Var, (Object) ug7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(d00Var2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = kj4.x(photo2.sizes, 48, true, null, true);
            xf0Var.h(0, 0L, qy5.i(x4, ug7Var.V0), qy5.i(kj4.x(ug7Var.V0.sizes, 48, true, x4, false), ug7Var.V0), null, "48_48", "48_48", null);
            xf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131744782, null));
        int i2 = j6c.xi;
        f6c f6cVar2 = this.a;
        spannableStringBuilder2.setSpan(new bw4(i2, f6cVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = cm.q.x - cm.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - cm.M(32.0f)) - cm.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        mi6Var.setText(m2);
        mi6Var.setOnLinkPressListener(new li6() { // from class: lq0
            @Override // li6
            public final void a(ClickableSpan clickableSpan) {
                ug7 ug7Var2 = ug7Var;
                zw1 zw1Var2 = zw1Var;
                zw1Var2.ca(ug7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        zw1Var2.wa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(mq0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(d00Var, (byte) 17));
        setOnClickListener(new xg((Object) this, (Object) zw1Var, (Object) ug7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(d00Var2, (byte) 18));
    }
}
