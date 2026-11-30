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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class no0 extends FrameLayout {
    public final kqb a;
    public final de0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final s76 h;

    public no0(Activity activity, kqb kqbVar) {
        super(activity);
        this.a = kqbVar;
        LinearLayout m = ks2.m(activity, 0);
        m.setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        g1f.b(m, 0.025f, 1.4f);
        addView(m, que.e(-1, -1, ep7.D1));
        int i = pqb.Fi;
        Drawable Y = pqb.Y(pqb.p1(0.1f, pqb.v0(i, kqbVar)), 0, 0);
        jrb K = nrb.K(0.1f, i);
        setBackground(Y);
        nrb.j(this, Y, null, K, kqbVar);
        LinearLayout m2 = ks2.m(activity, 1);
        m.addView(m2, que.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, que.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, que.p(-2, -2, 0.0f, 16));
        ep7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        nrb.X(textView2, i, kqbVar);
        g1f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        ShapeDrawable b0 = pqb.b0(gl.M(9.0f), pqb.p1(0.1f, pqb.v0(i, kqbVar)));
        jrb K2 = nrb.K(0.1f, i);
        textView2.setBackground(b0);
        nrb.j(textView2, b0, K2, null, kqbVar);
        textView2.setText(sc6.M0(2131753140, null));
        linearLayout.addView(textView2, que.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        nrb.X(textView3, i2, kqbVar);
        textView3.setTypeface(gl.o());
        m2.addView(textView3, que.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ep7.i(textView3);
        s76 s76Var = new s76(activity, null);
        this.h = s76Var;
        s76Var.setTextSize(1, 13.0f);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        nrb.X(s76Var, i2, kqbVar);
        m2.addView(s76Var, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ep7.i(s76Var);
        de0 de0Var = new de0(activity);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(4.0f));
        de0Var.setVisibility(8);
        m.addView(de0Var, que.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(pqb.f0(5, pqb.p1(0.2f, pqb.v0(pqb.W5, kqbVar)), -1));
        g1f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.Ue, kqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new x00((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, que.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final cv1 cv1Var, final y57 y57Var, my myVar, my myVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (y57Var == null) {
            return;
        }
        String str = y57Var.S0;
        TextView textView = this.d;
        CharSequence m = yv3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = y57Var.v;
        s76 s76Var = this.h;
        CharSequence m2 = yv3.m(charSequence, s76Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = y57Var.T0;
        TLRPC.MessageMedia messageMedia = y57Var.a1;
        ImageView imageView = this.c;
        de0 de0Var = this.b;
        if (messageMedia != null) {
            de0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = y57Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = tc4.x(document.thumbs, 48, false, null, false);
                io5 b = io5.b(y57Var.a1.document);
                io5 c = io5.c(x, y57Var.a1.document);
                z = true;
                de0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = tc4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = tc4.x(y57Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    de0Var.h(0, 0L, io5.i(x2, y57Var.a1.photo), io5.i(x3, y57Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = y57Var.V0;
            if (photo2 == null) {
                de0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131744907, null));
                int i = pqb.Fi;
                kqb kqbVar = this.a;
                spannableStringBuilder.setSpan(new fp4(i, kqbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = gl.q.x - gl.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - gl.M(32.0f)) - gl.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131744907, null));
                    spannableStringBuilder.setSpan(new fp4(i, kqbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                s76Var.setText(m2);
                s76Var.setOnLinkPressListener(new r76() { // from class: mo0
                    @Override // r76
                    public final void a(ClickableSpan clickableSpan) {
                        y57 y57Var2 = y57Var;
                        cv1 cv1Var2 = cv1Var;
                        cv1Var2.Y9(y57Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                cv1Var2.sa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(no0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(myVar, (byte) 16));
                setOnClickListener(new bg((Object) this, (Object) cv1Var, (Object) y57Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(myVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = tc4.x(photo2.sizes, 48, true, null, true);
            de0Var.h(0, 0L, io5.i(x4, y57Var.V0), io5.i(tc4.x(y57Var.V0.sizes, 48, true, x4, false), y57Var.V0), null, "48_48", "48_48", null);
            de0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131744907, null));
        int i2 = pqb.Fi;
        kqb kqbVar2 = this.a;
        spannableStringBuilder2.setSpan(new fp4(i2, kqbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = gl.q.x - gl.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - gl.M(32.0f)) - gl.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        s76Var.setText(m2);
        s76Var.setOnLinkPressListener(new r76() { // from class: mo0
            @Override // r76
            public final void a(ClickableSpan clickableSpan) {
                y57 y57Var2 = y57Var;
                cv1 cv1Var2 = cv1Var;
                cv1Var2.Y9(y57Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        cv1Var2.sa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(no0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(myVar, (byte) 16));
        setOnClickListener(new bg((Object) this, (Object) cv1Var, (Object) y57Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(myVar2, (byte) 17));
    }
}
