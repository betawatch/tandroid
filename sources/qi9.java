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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qi9 extends FrameLayout {
    public final le0 a;
    public final ImageReceiver b;
    public final e9b c;
    public final fl2 d;
    public final ImageView e;
    public final h8c f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public qi9(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.a = new le0((h8c) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = h8cVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        e9b e9bVar = new e9b(context);
        this.c = e9bVar;
        e9bVar.setLines(2);
        e9bVar.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(e9bVar, l8c.t6, h8cVar);
        e9bVar.setTextSize(1, 14.0f);
        boolean z2 = xo6.a0;
        addView(e9bVar, mgf.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            n9c.s(imageView, l8c.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, mgf.e(50, 50, (xo6.a0 ? 3 : 5) | j38.w1));
        } else {
            this.e = null;
        }
        fl2 fl2Var = new fl2(21, h8cVar, getContext());
        this.d = fl2Var;
        fl2Var.b(-1, l8c.X5, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(3);
        addView(fl2Var, mgf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ui9 ui9Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        xz5 xz5Var;
        String str3 = str;
        this.h = ui9Var != null ? ui9Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ui9Var.b);
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        int i = l8c.A6;
        h8c h8cVar = this.f;
        spannableStringBuilder.setSpan(new fx4(i, h8cVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new fx4(l8c.i6, h8cVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        fi7 fi7Var = ui9Var.e;
        e9b e9bVar = this.c;
        if (fi7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ui9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ui9Var.e.v;
            }
            CharSequence m = u24.m(new SpannableStringBuilder(charSequence), e9bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ui9Var.e.k;
            if (message != null) {
                fi7.O5(m, message.entities, e9bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ui9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = cn.q.x - cn.M(80.0f);
            int a = ui9Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + cn.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, e9bVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        e9bVar.setText(spannableStringBuilder);
        int i3 = hwc.w0;
        TLRPC.MessageMedia q1 = fi7.q1(ui9Var.e);
        ImageReceiver imageReceiver = this.b;
        if (q1 != null) {
            TLRPC.Photo photo2 = q1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = ok4.y(photo2.sizes, cn.M(36.0f), true, null, true);
                xz5 f = xz5.f(y, q1.photo);
                fi7 fi7Var2 = ui9Var.e;
                imageReceiver.b0(f, "36_36", fi7Var2.I1, y != null ? y.size : 0L, null, fi7Var2, 0);
                imageReceiver.p0(cn.M(4.0f));
            } else if (q1.document != null && (fi7.X4(ui9Var.e.k) || ui9Var.e.E4())) {
                TLRPC.PhotoSize y2 = ok4.y(q1.document.thumbs, cn.M(36.0f), true, null, true);
                TLRPC.Document document = q1.document;
                if (y2 == null) {
                    xz5 b = xz5.b(document);
                    j = q1.document.size;
                    xz5Var = b;
                    str2 = "g";
                } else {
                    xz5 f2 = xz5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    xz5Var = f2;
                }
                long j2 = j;
                fi7 fi7Var3 = ui9Var.e;
                imageReceiver.b0(xz5Var, str2, fi7Var3.I1, j2, null, fi7Var3, 0);
                imageReceiver.p0(cn.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (q1 == null || (webPage = q1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = hwc.h(i3).f();
            le0 le0Var = this.a;
            le0Var.q(f3);
            imageReceiver.T(hwc.h(i3).f(), le0Var, null);
            imageReceiver.p0(cn.M(36.0f));
        } else {
            TLRPC.PhotoSize y3 = ok4.y(photo.sizes, cn.M(36.0f), true, null, true);
            imageReceiver.b0(xz5.f(y3, q1.webpage.photo), "36_36", ui9Var.e.I1, y3 != null ? y3.size : 0L, null, q1.webpage, 0);
            imageReceiver.p0(cn.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = xo6.a0 ? getMeasuredWidth() - cn.M(51.0f) : cn.M(15.0f);
        float M = cn.M(7.0f);
        float M2 = cn.M(36.0f);
        float M3 = cn.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = l8c.V0(this.f);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            canvas.drawRect(cn.M(xo6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - cn.M(xo6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
