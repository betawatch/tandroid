// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g69 extends FrameLayout {
    public final oc0 a;
    public final ImageReceiver b;
    public final lva c;
    public final di2 d;
    public final ImageView e;
    public final stb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public g69(stb stbVar, Context context, boolean z) {
        super(context);
        this.a = new oc0((stb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = stbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        lva lvaVar = new lva(context);
        this.c = lvaVar;
        lvaVar.setLines(2);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        vub.X(lvaVar, xtb.z6, stbVar);
        lvaVar.setTextSize(1, 14.0f);
        boolean z2 = pf6.a0;
        addView(lvaVar, tye.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            vub.s(imageView, xtb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, tye.e(50, 50, (pf6.a0 ? 3 : 5) | es7.w1));
        } else {
            this.e = null;
        }
        di2 di2Var = new di2(21, stbVar, getContext());
        this.d = di2Var;
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, tye.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(k69 k69Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        dr5 dr5Var;
        String str3 = str;
        this.h = k69Var != null ? k69Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) k69Var.b);
        spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
        int i = xtb.G6;
        stb stbVar = this.f;
        spannableStringBuilder.setSpan(new ar4(i, stbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new ar4(xtb.o6, stbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        t87 t87Var = k69Var.e;
        lva lvaVar = this.c;
        if (t87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = k69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = k69Var.e.v;
            }
            CharSequence m = sx3.m(new SpannableStringBuilder(charSequence), lvaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = k69Var.e.k;
            if (message != null) {
                t87.B5(m, message.entities, lvaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (k69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = ol.q.x - ol.M(80.0f);
            int a = k69Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + ol.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, lvaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        lvaVar.setText(spannableStringBuilder);
        int i3 = ygc.t0;
        TLRPC.MessageMedia m1 = t87.m1(k69Var.e);
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = qe4.x(photo2.sizes, ol.M(36.0f), true, null, true);
                dr5 f = dr5.f(x, m1.photo);
                t87 t87Var2 = k69Var.e;
                imageReceiver.c0(f, "36_36", t87Var2.I1, x != null ? x.size : 0L, null, t87Var2, 0);
                imageReceiver.q0(ol.M(4.0f));
            } else if (m1.document != null && (t87.K4(k69Var.e.k) || k69Var.e.s4())) {
                TLRPC.PhotoSize x2 = qe4.x(m1.document.thumbs, ol.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    dr5 b = dr5.b(document);
                    j = m1.document.size;
                    dr5Var = b;
                    str2 = "g";
                } else {
                    dr5 f2 = dr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    dr5Var = f2;
                }
                long j2 = j;
                t87 t87Var3 = k69Var.e;
                imageReceiver.c0(dr5Var, str2, t87Var3.I1, j2, null, t87Var3, 0);
                imageReceiver.q0(ol.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 == null || (webPage = m1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = ygc.h(i3).f();
            oc0 oc0Var = this.a;
            oc0Var.q(f3);
            imageReceiver.U(ygc.h(i3).f(), oc0Var, null);
            imageReceiver.q0(ol.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = qe4.x(photo.sizes, ol.M(36.0f), true, null, true);
            imageReceiver.c0(dr5.f(x3, m1.webpage.photo), "36_36", k69Var.e.I1, x3 != null ? x3.size : 0L, null, m1.webpage, 0);
            imageReceiver.q0(ol.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = pf6.a0 ? getMeasuredWidth() - ol.M(51.0f) : ol.M(15.0f);
        float M = ol.M(7.0f);
        float M2 = ol.M(36.0f);
        float M3 = ol.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = xtb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = xtb.j0;
            }
            canvas.drawRect(ol.M(pf6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - ol.M(pf6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
