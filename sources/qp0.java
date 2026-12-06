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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qp0 extends FrameLayout {
    public final nvb a;
    public final gf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final db6 h;

    public qp0(Activity activity, nvb nvbVar) {
        super(activity);
        this.a = nvbVar;
        LinearLayout l = gu2.l(activity, 0);
        l.setPadding(ul.M(16.0f), ul.M(5.0f), ul.M(8.0f), ul.M(5.0f));
        b7f.b(l, 0.025f, 1.4f);
        addView(l, n0f.e(-1, -1, yt7.D1));
        int i = svb.Di;
        Drawable Y = svb.Y(svb.r1(0.1f, svb.w0(i, nvbVar)), 0, 0);
        mwb K = qwb.K(0.1f, i);
        setBackground(Y);
        qwb.j(this, Y, null, K, nvbVar);
        LinearLayout l2 = gu2.l(activity, 1);
        l.addView(l2, n0f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, n0f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        textView.setTypeface(ul.o());
        linearLayout.addView(textView, n0f.p(-2, -2, 0.0f, 16));
        yt7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        qwb.X(textView2, i, nvbVar);
        b7f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(ul.M(6.33f), 0, ul.M(6.33f), 0);
        ShapeDrawable b0 = svb.b0(ul.M(9.0f), svb.r1(0.1f, svb.w0(i, nvbVar)));
        mwb K2 = qwb.K(0.1f, i);
        textView2.setBackground(b0);
        qwb.j(textView2, b0, K2, null, nvbVar);
        textView2.setText(fg6.M0(2131753141, null));
        linearLayout.addView(textView2, n0f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        qwb.X(textView3, i2, nvbVar);
        textView3.setTypeface(ul.o());
        l2.addView(textView3, n0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        yt7.i(textView3);
        db6 db6Var = new db6(activity, null);
        this.h = db6Var;
        db6Var.setTextSize(1, 13.0f);
        qwb.G(db6Var, svb.Xc, nvbVar);
        qwb.X(db6Var, i2, nvbVar);
        l2.addView(db6Var, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        yt7.i(db6Var);
        gf0 gf0Var = new gf0(activity);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(4.0f));
        gf0Var.setVisibility(8);
        l.addView(gf0Var, n0f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(svb.f0(5, svb.r1(0.2f, svb.w0(svb.W5, nvbVar)), -1));
        b7f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.Ue, nvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new b20((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, n0f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final gw1 gw1Var, final k97 k97Var, rz rzVar, rz rzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (k97Var == null) {
            return;
        }
        String str = k97Var.S0;
        TextView textView = this.d;
        CharSequence m = yx3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = k97Var.v;
        db6 db6Var = this.h;
        CharSequence m2 = yx3.m(charSequence, db6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = k97Var.T0;
        TLRPC.MessageMedia messageMedia = k97Var.a1;
        ImageView imageView = this.c;
        gf0 gf0Var = this.b;
        if (messageMedia != null) {
            gf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = k97Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = df4.x(document.thumbs, 48, false, null, false);
                sr5 b = sr5.b(k97Var.a1.document);
                sr5 c = sr5.c(x, k97Var.a1.document);
                z = true;
                gf0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = df4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = df4.x(k97Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    gf0Var.i(0, 0L, sr5.i(x2, k97Var.a1.photo), sr5.i(x3, k97Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = k97Var.V0;
            if (photo2 == null) {
                gf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131744857, null));
                int i = svb.Di;
                nvb nvbVar = this.a;
                spannableStringBuilder.setSpan(new lr4(i, nvbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = ul.q.x - ul.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - ul.M(32.0f)) - ul.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131744857, null));
                    spannableStringBuilder.setSpan(new lr4(i, nvbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                db6Var.setText(m2);
                db6Var.setOnLinkPressListener(new cb6() { // from class: pp0
                    @Override // cb6
                    public final void a(ClickableSpan clickableSpan) {
                        k97 k97Var2 = k97Var;
                        gw1 gw1Var2 = gw1Var;
                        gw1Var2.Y9(k97Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                gw1Var2.sa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(qp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(rzVar, (byte) 16));
                setOnClickListener(new qg((Object) this, (Object) gw1Var, (Object) k97Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(rzVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = df4.x(photo2.sizes, 48, true, null, true);
            gf0Var.i(0, 0L, sr5.i(x4, k97Var.V0), sr5.i(df4.x(k97Var.V0.sizes, 48, true, x4, false), k97Var.V0), null, "48_48", "48_48", null);
            gf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131744857, null));
        int i2 = svb.Di;
        nvb nvbVar2 = this.a;
        spannableStringBuilder2.setSpan(new lr4(i2, nvbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = ul.q.x - ul.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - ul.M(32.0f)) - ul.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        db6Var.setText(m2);
        db6Var.setOnLinkPressListener(new cb6() { // from class: pp0
            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                k97 k97Var2 = k97Var;
                gw1 gw1Var2 = gw1Var;
                gw1Var2.Y9(k97Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        gw1Var2.sa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(qp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(rzVar, (byte) 16));
        setOnClickListener(new qg((Object) this, (Object) gw1Var, (Object) k97Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(rzVar2, (byte) 17));
    }
}
