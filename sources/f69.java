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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f69 extends FrameLayout {
    public final oc0 a;
    public final ImageReceiver b;
    public final kva c;
    public final di2 d;
    public final ImageView e;
    public final rtb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public f69(rtb rtbVar, Context context, boolean z) {
        super(context);
        this.a = new oc0((rtb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = rtbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        kva kvaVar = new kva(context);
        this.c = kvaVar;
        kvaVar.setLines(2);
        kvaVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(kvaVar, wtb.z6, rtbVar);
        kvaVar.setTextSize(1, 14.0f);
        boolean z2 = of6.a0;
        addView(kvaVar, sye.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            uub.s(imageView, wtb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, sye.e(50, 50, (of6.a0 ? 3 : 5) | ds7.w1));
        } else {
            this.e = null;
        }
        di2 di2Var = new di2(21, rtbVar, getContext());
        this.d = di2Var;
        di2Var.b(-1, wtb.d6, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, sye.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(j69 j69Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        cr5 cr5Var;
        String str3 = str;
        this.h = j69Var != null ? j69Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) j69Var.b);
        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
        int i = wtb.G6;
        rtb rtbVar = this.f;
        spannableStringBuilder.setSpan(new zq4(i, rtbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new zq4(wtb.o6, rtbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        s87 s87Var = j69Var.e;
        kva kvaVar = this.c;
        if (s87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = j69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = j69Var.e.v;
            }
            CharSequence m = sx3.m(new SpannableStringBuilder(charSequence), kvaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = j69Var.e.k;
            if (message != null) {
                s87.B5(m, message.entities, kvaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (j69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = ol.q.x - ol.M(80.0f);
            int a = j69Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + ol.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, kvaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        kvaVar.setText(spannableStringBuilder);
        int i3 = xgc.t0;
        TLRPC.MessageMedia m1 = s87.m1(j69Var.e);
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = pe4.x(photo2.sizes, ol.M(36.0f), true, null, true);
                cr5 f = cr5.f(x, m1.photo);
                s87 s87Var2 = j69Var.e;
                imageReceiver.c0(f, "36_36", s87Var2.I1, x != null ? x.size : 0L, null, s87Var2, 0);
                imageReceiver.q0(ol.M(4.0f));
            } else if (m1.document != null && (s87.K4(j69Var.e.k) || j69Var.e.s4())) {
                TLRPC.PhotoSize x2 = pe4.x(m1.document.thumbs, ol.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    cr5 b = cr5.b(document);
                    j = m1.document.size;
                    cr5Var = b;
                    str2 = "g";
                } else {
                    cr5 f2 = cr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    cr5Var = f2;
                }
                long j2 = j;
                s87 s87Var3 = j69Var.e;
                imageReceiver.c0(cr5Var, str2, s87Var3.I1, j2, null, s87Var3, 0);
                imageReceiver.q0(ol.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 == null || (webPage = m1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = xgc.h(i3).f();
            oc0 oc0Var = this.a;
            oc0Var.q(f3);
            imageReceiver.U(xgc.h(i3).f(), oc0Var, null);
            imageReceiver.q0(ol.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = pe4.x(photo.sizes, ol.M(36.0f), true, null, true);
            imageReceiver.c0(cr5.f(x3, m1.webpage.photo), "36_36", j69Var.e.I1, x3 != null ? x3.size : 0L, null, m1.webpage, 0);
            imageReceiver.q0(ol.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = of6.a0 ? getMeasuredWidth() - ol.M(51.0f) : ol.M(15.0f);
        float M = ol.M(7.0f);
        float M2 = ol.M(36.0f);
        float M3 = ol.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = wtb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(ol.M(of6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - ol.M(of6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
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
