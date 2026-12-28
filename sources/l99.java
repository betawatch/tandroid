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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l99 extends FrameLayout {
    public final sd0 a;
    public final ImageReceiver b;
    public final vxa c;
    public final ji2 d;
    public final ImageView e;
    public final wie f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public l99(wie wieVar, Context context, boolean z) {
        super(context);
        this.a = new sd0((wie) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = wieVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        vxa vxaVar = new vxa(context);
        this.c = vxaVar;
        vxaVar.setLines(2);
        vxaVar.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(vxaVar, aje.t6, wieVar);
        vxaVar.setTextSize(1, 14.0f);
        boolean z2 = ki6.a0;
        addView(vxaVar, nqh.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            cke.s(imageView, aje.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, nqh.e(50, 50, (ki6.a0 ? 3 : 5) | yv7.w1));
        } else {
            this.e = null;
        }
        ji2 ji2Var = new ji2(21, wieVar, getContext());
        this.d = ji2Var;
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        addView(ji2Var, nqh.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(p99 p99Var, String str, boolean z) {
        j2d j2dVar;
        TLRPC.Photo photo;
        long j;
        String str2;
        yt5 yt5Var;
        String str3 = str;
        this.h = p99Var != null ? p99Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) p99Var.b);
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        int i = aje.A6;
        wie wieVar = this.f;
        spannableStringBuilder.setSpan(new at4(i, wieVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new at4(aje.i6, wieVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        xa7 xa7Var = p99Var.e;
        vxa vxaVar = this.c;
        if (xa7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = p99Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = p99Var.e.v;
            }
            CharSequence m = nz3.m(new SpannableStringBuilder(charSequence), vxaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = p99Var.e.k;
            if (message != null) {
                xa7.P5(m, message.entities, vxaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (p99Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = nm.q.x - nm.M(80.0f);
            int a = p99Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + nm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, vxaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        vxaVar.setText(spannableStringBuilder);
        int i3 = b6f.w0;
        TLRPC.MessageMedia r1 = xa7.r1(p99Var.e);
        ImageReceiver imageReceiver = this.b;
        if (r1 != null) {
            TLRPC.Photo photo2 = r1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = og4.y(photo2.sizes, nm.M(36.0f), true, null, true);
                yt5 f = yt5.f(y, r1.photo);
                xa7 xa7Var2 = p99Var.e;
                imageReceiver.a0(f, "36_36", xa7Var2.I1, y != null ? y.size : 0L, null, xa7Var2, 0);
                imageReceiver.o0(nm.M(4.0f));
            } else if (r1.document != null && (xa7.Y4(p99Var.e.k) || p99Var.e.F4())) {
                TLRPC.PhotoSize y2 = og4.y(r1.document.thumbs, nm.M(36.0f), true, null, true);
                TLRPC.Document document = r1.document;
                if (y2 == null) {
                    yt5 b = yt5.b(document);
                    j = r1.document.size;
                    yt5Var = b;
                    str2 = "g";
                } else {
                    yt5 f2 = yt5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    yt5Var = f2;
                }
                long j2 = j;
                xa7 xa7Var3 = p99Var.e;
                imageReceiver.a0(yt5Var, str2, xa7Var3.I1, j2, null, xa7Var3, 0);
                imageReceiver.o0(nm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (r1 == null || (j2dVar = r1.webpage) == null || (photo = j2dVar.photo) == null) {
            qzc f3 = b6f.h(i3).f();
            sd0 sd0Var = this.a;
            sd0Var.p(f3);
            imageReceiver.S(b6f.h(i3).f(), sd0Var, null);
            imageReceiver.o0(nm.M(36.0f));
        } else {
            TLRPC.PhotoSize y3 = og4.y(photo.sizes, nm.M(36.0f), true, null, true);
            imageReceiver.a0(yt5.f(y3, r1.webpage.photo), "36_36", p99Var.e.I1, y3 != null ? y3.size : 0L, null, r1.webpage, 0);
            imageReceiver.o0(nm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ki6.a0 ? getMeasuredWidth() - nm.M(51.0f) : nm.M(15.0f);
        float M = nm.M(7.0f);
        float M2 = nm.M(36.0f);
        float M3 = nm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = aje.V0(this.f);
            if (V0 == null) {
                V0 = aje.h0;
            }
            canvas.drawRect(nm.M(ki6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - nm.M(ki6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
