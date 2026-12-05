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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p79 extends FrameLayout {
    public final pc0 a;
    public final ImageReceiver b;
    public final ywa c;
    public final di2 d;
    public final ImageView e;
    public final hvb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public p79(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.a = new pc0((hvb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = hvbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        ywa ywaVar = new ywa(context);
        this.c = ywaVar;
        ywaVar.setLines(2);
        ywaVar.setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(ywaVar, lvb.z6, hvbVar);
        ywaVar.setTextSize(1, 14.0f);
        boolean z2 = ag6.a0;
        addView(ywaVar, j0f.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            jwb.s(imageView, lvb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, j0f.e(50, 50, (ag6.a0 ? 3 : 5) | rt7.w1));
        } else {
            this.e = null;
        }
        di2 di2Var = new di2(21, hvbVar, getContext());
        this.d = di2Var;
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, j0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(t79 t79Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        lr5 lr5Var;
        String str3 = str;
        this.h = t79Var != null ? t79Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) t79Var.b);
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        int i = lvb.G6;
        hvb hvbVar = this.f;
        spannableStringBuilder.setSpan(new jr4(i, hvbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new jr4(lvb.o6, hvbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        e97 e97Var = t79Var.e;
        ywa ywaVar = this.c;
        if (e97Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = t79Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = t79Var.e.v;
            }
            CharSequence m = ux3.m(new SpannableStringBuilder(charSequence), ywaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = t79Var.e.k;
            if (message != null) {
                e97.C5(m, message.entities, ywaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (t79Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pl.q.x - pl.M(80.0f);
            int a = t79Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + pl.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ywaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ywaVar.setText(spannableStringBuilder);
        int i3 = nic.t0;
        TLRPC.MessageMedia n1 = e97.n1(t79Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = ze4.x(photo2.sizes, pl.M(36.0f), true, null, true);
                lr5 f = lr5.f(x, n1.photo);
                e97 e97Var2 = t79Var.e;
                imageReceiver.c0(f, "36_36", e97Var2.I1, x != null ? x.size : 0L, null, e97Var2, 0);
                imageReceiver.q0(pl.M(4.0f));
            } else if (n1.document != null && (e97.L4(t79Var.e.k) || t79Var.e.t4())) {
                TLRPC.PhotoSize x2 = ze4.x(n1.document.thumbs, pl.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    lr5 b = lr5.b(document);
                    j = n1.document.size;
                    lr5Var = b;
                    str2 = "g";
                } else {
                    lr5 f2 = lr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    lr5Var = f2;
                }
                long j2 = j;
                e97 e97Var3 = t79Var.e;
                imageReceiver.c0(lr5Var, str2, e97Var3.I1, j2, null, e97Var3, 0);
                imageReceiver.q0(pl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = nic.h(i3).f();
            pc0 pc0Var = this.a;
            pc0Var.q(f3);
            imageReceiver.U(nic.h(i3).f(), pc0Var, null);
            imageReceiver.q0(pl.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = ze4.x(photo.sizes, pl.M(36.0f), true, null, true);
            imageReceiver.c0(lr5.f(x3, n1.webpage.photo), "36_36", t79Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(pl.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ag6.a0 ? getMeasuredWidth() - pl.M(51.0f) : pl.M(15.0f);
        float M = pl.M(7.0f);
        float M2 = pl.M(36.0f);
        float M3 = pl.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = lvb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            canvas.drawRect(pl.M(ag6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pl.M(ag6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
