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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lh9 extends FrameLayout {
    public final je0 a;
    public final ImageReceiver b;
    public final y7b c;
    public final vk2 d;
    public final ImageView e;
    public final bqd f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public lh9(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.a = new je0((bqd) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = bqdVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        y7b y7bVar = new y7b(context);
        this.c = y7bVar;
        y7bVar.setLines(2);
        y7bVar.setEllipsize(TextUtils.TruncateAt.END);
        hrd.X(y7bVar, fqd.t6, bqdVar);
        y7bVar.setTextSize(1, 14.0f);
        boolean z2 = oo6.a0;
        addView(y7bVar, hyg.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            hrd.s(imageView, fqd.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, hyg.e(50, 50, (oo6.a0 ? 3 : 5) | q28.w1));
        } else {
            this.e = null;
        }
        vk2 vk2Var = new vk2(21, bqdVar, getContext());
        this.d = vk2Var;
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(3);
        addView(vk2Var, hyg.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ph9 ph9Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        mz5 mz5Var;
        String str3 = str;
        this.h = ph9Var != null ? ph9Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ph9Var.b);
        spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
        int i = fqd.A6;
        bqd bqdVar = this.f;
        spannableStringBuilder.setSpan(new yw4(i, bqdVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new yw4(fqd.i6, bqdVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        hh7 hh7Var = ph9Var.e;
        y7b y7bVar = this.c;
        if (hh7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ph9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ph9Var.e.v;
            }
            CharSequence m = o24.m(new SpannableStringBuilder(charSequence), y7bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ph9Var.e.k;
            if (message != null) {
                hh7.O5(m, message.entities, y7bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ph9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = an.q.x - an.M(80.0f);
            int a = ph9Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + an.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, y7bVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        y7bVar.setText(spannableStringBuilder);
        int i3 = aee.w0;
        TLRPC.MessageMedia q1 = hh7.q1(ph9Var.e);
        ImageReceiver imageReceiver = this.b;
        if (q1 != null) {
            TLRPC.Photo photo2 = q1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = gk4.y(photo2.sizes, an.M(36.0f), true, null, true);
                mz5 f = mz5.f(y, q1.photo);
                hh7 hh7Var2 = ph9Var.e;
                imageReceiver.b0(f, "36_36", hh7Var2.I1, y != null ? y.size : 0L, null, hh7Var2, 0);
                imageReceiver.p0(an.M(4.0f));
            } else if (q1.document != null && (hh7.X4(ph9Var.e.k) || ph9Var.e.E4())) {
                TLRPC.PhotoSize y2 = gk4.y(q1.document.thumbs, an.M(36.0f), true, null, true);
                TLRPC.Document document = q1.document;
                if (y2 == null) {
                    mz5 b = mz5.b(document);
                    j = q1.document.size;
                    mz5Var = b;
                    str2 = "g";
                } else {
                    mz5 f2 = mz5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    mz5Var = f2;
                }
                long j2 = j;
                hh7 hh7Var3 = ph9Var.e;
                imageReceiver.b0(mz5Var, str2, hh7Var3.I1, j2, null, hh7Var3, 0);
                imageReceiver.p0(an.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (q1 == null || (webPage = q1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = aee.h(i3).f();
            je0 je0Var = this.a;
            je0Var.q(f3);
            imageReceiver.T(aee.h(i3).f(), je0Var, null);
            imageReceiver.p0(an.M(36.0f));
        } else {
            TLRPC.PhotoSize y3 = gk4.y(photo.sizes, an.M(36.0f), true, null, true);
            imageReceiver.b0(mz5.f(y3, q1.webpage.photo), "36_36", ph9Var.e.I1, y3 != null ? y3.size : 0L, null, q1.webpage, 0);
            imageReceiver.p0(an.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = oo6.a0 ? getMeasuredWidth() - an.M(51.0f) : an.M(15.0f);
        float M = an.M(7.0f);
        float M2 = an.M(36.0f);
        float M3 = an.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = fqd.V0(this.f);
            if (V0 == null) {
                V0 = fqd.h0;
            }
            canvas.drawRect(an.M(oo6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - an.M(oo6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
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
