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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lr0 extends FrameLayout {
    public final z6c a;
    public final yg0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final tj6 h;

    public lr0(Activity activity, z6c z6cVar) {
        super(activity);
        this.a = z6cVar;
        LinearLayout m = pl4.m(activity, 0);
        m.setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        slf.b(m, 0.025f, 1.4f);
        addView(m, eff.e(-1, -1, v28.D1));
        int i = d7c.xi;
        Drawable W = d7c.W(d7c.q1(0.1f, d7c.u0(i, z6cVar)), 0, 0);
        b8c K = f8c.K(0.1f, i);
        setBackground(W);
        f8c.j(this, W, null, K, z6cVar);
        LinearLayout m2 = pl4.m(activity, 1);
        m.addView(m2, eff.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        m2.addView(linearLayout, eff.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        textView.setTypeface(cn.o());
        linearLayout.addView(textView, eff.p(-2, -2, 0.0f, 16));
        v28.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        f8c.X(textView2, i, z6cVar);
        slf.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(cn.M(6.33f), 0, cn.M(6.33f), 0);
        ShapeDrawable Z = d7c.Z(cn.M(9.0f), d7c.q1(0.1f, d7c.u0(i, z6cVar)));
        b8c K2 = f8c.K(0.1f, i);
        textView2.setBackground(Z);
        f8c.j(textView2, Z, K2, null, z6cVar);
        textView2.setText(uo6.M0(2131753110, null));
        linearLayout.addView(textView2, eff.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        f8c.X(textView3, i2, z6cVar);
        textView3.setTypeface(cn.o());
        m2.addView(textView3, eff.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        v28.i(textView3);
        tj6 tj6Var = new tj6(activity, null);
        this.h = tj6Var;
        tj6Var.setTextSize(1, 13.0f);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        f8c.X(tj6Var, i2, z6cVar);
        m2.addView(tj6Var, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        v28.i(tj6Var);
        yg0 yg0Var = new yg0(activity);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(4.0f));
        yg0Var.setVisibility(8);
        m.addView(yg0Var, eff.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(d7c.d0(5, d7c.q1(0.2f, d7c.u0(d7c.Q5, z6cVar)), -1));
        slf.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.Oe, z6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new q30((byte) 1));
        imageView.setVisibility(8);
        m.addView(imageView, eff.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final wx1 wx1Var, final qh7 qh7Var, d10 d10Var, vo1 vo1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (qh7Var == null) {
            return;
        }
        String str = qh7Var.S0;
        TextView textView = this.d;
        CharSequence m = s24.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = qh7Var.v;
        tj6 tj6Var = this.h;
        CharSequence m2 = s24.m(charSequence, tj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = qh7Var.T0;
        TLRPC.MessageMedia messageMedia = qh7Var.a1;
        ImageView imageView = this.c;
        yg0 yg0Var = this.b;
        if (messageMedia != null) {
            yg0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = qh7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize y = mk4.y(document.thumbs, 48, false, null, false);
                tz5 b = tz5.b(qh7Var.a1.document);
                tz5 c = tz5.c(y, qh7Var.a1.document);
                z = true;
                yg0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = mk4.y(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize y3 = mk4.y(qh7Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    yg0Var.h(0, 0L, tz5.i(y2, qh7Var.a1.photo), tz5.i(y3, qh7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = qh7Var.V0;
            if (photo2 == null) {
                yg0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131744711, null));
                int i = d7c.xi;
                z6c z6cVar = this.a;
                spannableStringBuilder.setSpan(new dx4(i, z6cVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = cn.q.x - cn.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - cn.M(32.0f)) - cn.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131744711, null));
                    spannableStringBuilder.setSpan(new dx4(i, z6cVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                tj6Var.setText(m2);
                tj6Var.setOnLinkPressListener(new sj6() { // from class: kr0
                    @Override // sj6
                    public final void a(ClickableSpan clickableSpan) {
                        qh7 qh7Var2 = qh7Var;
                        wx1 wx1Var2 = wx1Var;
                        wx1Var2.ga(qh7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                wx1Var2.Aa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(lr0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(d10Var, (byte) 18));
                setOnClickListener(new xh((Object) this, (Object) wx1Var, (Object) qh7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(vo1Var, (byte) 19));
            }
            TLRPC.PhotoSize y4 = mk4.y(photo2.sizes, 48, true, null, true);
            yg0Var.h(0, 0L, tz5.i(y4, qh7Var.V0), tz5.i(mk4.y(qh7Var.V0.sizes, 48, true, y4, false), qh7Var.V0), null, "48_48", "48_48", null);
            yg0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131744711, null));
        int i2 = d7c.xi;
        z6c z6cVar2 = this.a;
        spannableStringBuilder2.setSpan(new dx4(i2, z6cVar2), 0, spannableStringBuilder2.length(), 33);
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
        tj6Var.setText(m2);
        tj6Var.setOnLinkPressListener(new sj6() { // from class: kr0
            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                qh7 qh7Var2 = qh7Var;
                wx1 wx1Var2 = wx1Var;
                wx1Var2.ga(qh7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        wx1Var2.Aa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(lr0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(d10Var, (byte) 18));
        setOnClickListener(new xh((Object) this, (Object) wx1Var, (Object) qh7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(vo1Var, (byte) 19));
    }
}
