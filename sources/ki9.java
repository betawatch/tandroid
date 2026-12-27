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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ki9 extends FrameLayout {
    public final je0 a;
    public final ImageReceiver b;
    public final x8b c;
    public final wk2 d;
    public final ImageView e;
    public final krd f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public ki9(krd krdVar, Context context, boolean z) {
        super(context);
        this.a = new je0((krd) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = krdVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        x8b x8bVar = new x8b(context);
        this.c = x8bVar;
        x8bVar.setLines(2);
        x8bVar.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(x8bVar, ord.t6, krdVar);
        x8bVar.setTextSize(1, 14.0f);
        boolean z2 = qo6.a0;
        addView(x8bVar, tzg.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            qsd.s(imageView, ord.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, tzg.e(50, 50, (qo6.a0 ? 3 : 5) | e38.w1));
        } else {
            this.e = null;
        }
        wk2 wk2Var = new wk2(21, krdVar, getContext());
        this.d = wk2Var;
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        addView(wk2Var, tzg.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(oi9 oi9Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        oz5 oz5Var;
        String str3 = str;
        this.h = oi9Var != null ? oi9Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) oi9Var.b);
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        int i = ord.A6;
        krd krdVar = this.f;
        spannableStringBuilder.setSpan(new zw4(i, krdVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new zw4(ord.i6, krdVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        vh7 vh7Var = oi9Var.e;
        x8b x8bVar = this.c;
        if (vh7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = oi9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = oi9Var.e.v;
            }
            CharSequence m = p24.m(new SpannableStringBuilder(charSequence), x8bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = oi9Var.e.k;
            if (message != null) {
                vh7.O5(m, message.entities, x8bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (oi9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = an.q.x - an.M(80.0f);
            int a = oi9Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + an.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, x8bVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        x8bVar.setText(spannableStringBuilder);
        int i3 = mfe.w0;
        TLRPC.MessageMedia q1 = vh7.q1(oi9Var.e);
        ImageReceiver imageReceiver = this.b;
        if (q1 != null) {
            TLRPC.Photo photo2 = q1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = hk4.y(photo2.sizes, an.M(36.0f), true, null, true);
                oz5 f = oz5.f(y, q1.photo);
                vh7 vh7Var2 = oi9Var.e;
                imageReceiver.b0(f, "36_36", vh7Var2.I1, y != null ? y.size : 0L, null, vh7Var2, 0);
                imageReceiver.p0(an.M(4.0f));
            } else if (q1.document != null && (vh7.X4(oi9Var.e.k) || oi9Var.e.E4())) {
                TLRPC.PhotoSize y2 = hk4.y(q1.document.thumbs, an.M(36.0f), true, null, true);
                TLRPC.Document document = q1.document;
                if (y2 == null) {
                    oz5 b = oz5.b(document);
                    j = q1.document.size;
                    oz5Var = b;
                    str2 = "g";
                } else {
                    oz5 f2 = oz5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    oz5Var = f2;
                }
                long j2 = j;
                vh7 vh7Var3 = oi9Var.e;
                imageReceiver.b0(oz5Var, str2, vh7Var3.I1, j2, null, vh7Var3, 0);
                imageReceiver.p0(an.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (q1 == null || (webPage = q1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = mfe.h(i3).f();
            je0 je0Var = this.a;
            je0Var.q(f3);
            imageReceiver.T(mfe.h(i3).f(), je0Var, null);
            imageReceiver.p0(an.M(36.0f));
        } else {
            TLRPC.PhotoSize y3 = hk4.y(photo.sizes, an.M(36.0f), true, null, true);
            imageReceiver.b0(oz5.f(y3, q1.webpage.photo), "36_36", oi9Var.e.I1, y3 != null ? y3.size : 0L, null, q1.webpage, 0);
            imageReceiver.p0(an.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = qo6.a0 ? getMeasuredWidth() - an.M(51.0f) : an.M(15.0f);
        float M = an.M(7.0f);
        float M2 = an.M(36.0f);
        float M3 = an.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = ord.V0(this.f);
            if (V0 == null) {
                V0 = ord.h0;
            }
            canvas.drawRect(an.M(qo6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - an.M(qo6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
