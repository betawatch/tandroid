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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ba9 extends FrameLayout {
    public final ad0 a;
    public final ImageReceiver b;
    public final nza c;
    public final yi2 d;
    public final ImageView e;
    public final cyb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public ba9(cyb cybVar, Context context, boolean z) {
        super(context);
        this.a = new ad0((cyb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = cybVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        nza nzaVar = new nza(context);
        this.c = nzaVar;
        nzaVar.setLines(2);
        nzaVar.setEllipsize(TextUtils.TruncateAt.END);
        izb.X(nzaVar, gyb.t6, cybVar);
        nzaVar.setTextSize(1, 14.0f);
        boolean z2 = ki6.a0;
        addView(nzaVar, l3f.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            izb.s(imageView, gyb.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, l3f.e(50, 50, (ki6.a0 ? 3 : 5) | uv7.w1));
        } else {
            this.e = null;
        }
        yi2 yi2Var = new yi2(21, cybVar, getContext());
        this.d = yi2Var;
        yi2Var.b(-1, gyb.X5, gyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, l3f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(fa9 fa9Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        vt5 vt5Var;
        String str3 = str;
        this.h = fa9Var != null ? fa9Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) fa9Var.b);
        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = gyb.A6;
        cyb cybVar = this.f;
        spannableStringBuilder.setSpan(new fs4(i, cybVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new fs4(gyb.i6, cybVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        db7 db7Var = fa9Var.e;
        nza nzaVar = this.c;
        if (db7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = fa9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = fa9Var.e.v;
            }
            CharSequence m = ry3.m(new SpannableStringBuilder(charSequence), nzaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = fa9Var.e.k;
            if (message != null) {
                db7.E5(m, message.entities, nzaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (fa9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int a = fa9Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + bm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, nzaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        nzaVar.setText(spannableStringBuilder);
        int i3 = ilc.t0;
        TLRPC.MessageMedia n1 = db7.n1(fa9Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = xf4.x(photo2.sizes, bm.M(36.0f), true, null, true);
                vt5 f = vt5.f(x, n1.photo);
                db7 db7Var2 = fa9Var.e;
                imageReceiver.c0(f, "36_36", db7Var2.I1, x != null ? x.size : 0L, null, db7Var2, 0);
                imageReceiver.q0(bm.M(4.0f));
            } else if (n1.document != null && (db7.N4(fa9Var.e.k) || fa9Var.e.u4())) {
                TLRPC.PhotoSize x2 = xf4.x(n1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    vt5 b = vt5.b(document);
                    j = n1.document.size;
                    vt5Var = b;
                    str2 = "g";
                } else {
                    vt5 f2 = vt5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    vt5Var = f2;
                }
                long j2 = j;
                db7 db7Var3 = fa9Var.e;
                imageReceiver.c0(vt5Var, str2, db7Var3.I1, j2, null, db7Var3, 0);
                imageReceiver.q0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = ilc.h(i3).f();
            ad0 ad0Var = this.a;
            ad0Var.q(f3);
            imageReceiver.U(ilc.h(i3).f(), ad0Var, null);
            imageReceiver.q0(bm.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = xf4.x(photo.sizes, bm.M(36.0f), true, null, true);
            imageReceiver.c0(vt5.f(x3, n1.webpage.photo), "36_36", fa9Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(bm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ki6.a0 ? getMeasuredWidth() - bm.M(51.0f) : bm.M(15.0f);
        float M = bm.M(7.0f);
        float M2 = bm.M(36.0f);
        float M3 = bm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint T0 = gyb.T0(this.f);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            canvas.drawRect(bm.M(ki6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(ki6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
