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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k49 extends FrameLayout {
    public final rb0 a;
    public final ImageReceiver b;
    public final nta c;
    public final yg2 d;
    public final ImageView e;
    public final trb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public k49(trb trbVar, Context context, boolean z) {
        super(context);
        this.a = new rb0((trb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = trbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        nta ntaVar = new nta(context);
        this.c = ntaVar;
        ntaVar.setLines(2);
        ntaVar.setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(ntaVar, xrb.z6, trbVar);
        ntaVar.setTextSize(1, 14.0f);
        boolean z2 = xd6.a0;
        addView(ntaVar, rwe.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            vsb.s(imageView, xrb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, rwe.e(50, 50, (xd6.a0 ? 3 : 5) | lq7.w1));
        } else {
            this.e = null;
        }
        yg2 yg2Var = new yg2(21, trbVar, getContext());
        this.d = yg2Var;
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var, rwe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(o49 o49Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        mp5 mp5Var;
        String str3 = str;
        this.h = o49Var != null ? o49Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) o49Var.b);
        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
        int i = xrb.G6;
        trb trbVar = this.f;
        spannableStringBuilder.setSpan(new kp4(i, trbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new kp4(xrb.o6, trbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        a77 a77Var = o49Var.e;
        nta ntaVar = this.c;
        if (a77Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = o49Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = o49Var.e.v;
            }
            CharSequence m = bw3.m(new SpannableStringBuilder(charSequence), ntaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = o49Var.e.k;
            if (message != null) {
                a77.A5(m, message.entities, ntaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (o49Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = hl.q.x - hl.M(80.0f);
            int a = o49Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + hl.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ntaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ntaVar.setText(spannableStringBuilder);
        int i3 = wec.t0;
        TLRPC.MessageMedia m1 = a77.m1(o49Var.e);
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = zc4.x(photo2.sizes, hl.M(36.0f), true, null, true);
                mp5 f = mp5.f(x, m1.photo);
                a77 a77Var2 = o49Var.e;
                imageReceiver.c0(f, "36_36", a77Var2.I1, x != null ? x.size : 0L, null, a77Var2, 0);
                imageReceiver.q0(hl.M(4.0f));
            } else if (m1.document != null && (a77.K4(o49Var.e.k) || o49Var.e.s4())) {
                TLRPC.PhotoSize x2 = zc4.x(m1.document.thumbs, hl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    mp5 b = mp5.b(document);
                    j = m1.document.size;
                    mp5Var = b;
                    str2 = "g";
                } else {
                    mp5 f2 = mp5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    mp5Var = f2;
                }
                long j2 = j;
                a77 a77Var3 = o49Var.e;
                imageReceiver.c0(mp5Var, str2, a77Var3.I1, j2, null, a77Var3, 0);
                imageReceiver.q0(hl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 == null || (webPage = m1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = wec.h(i3).f();
            rb0 rb0Var = this.a;
            rb0Var.q(f3);
            imageReceiver.U(wec.h(i3).f(), rb0Var, null);
            imageReceiver.q0(hl.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = zc4.x(photo.sizes, hl.M(36.0f), true, null, true);
            imageReceiver.c0(mp5.f(x3, m1.webpage.photo), "36_36", o49Var.e.I1, x3 != null ? x3.size : 0L, null, m1.webpage, 0);
            imageReceiver.q0(hl.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = xd6.a0 ? getMeasuredWidth() - hl.M(51.0f) : hl.M(15.0f);
        float M = hl.M(7.0f);
        float M2 = hl.M(36.0f);
        float M3 = hl.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = xrb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            canvas.drawRect(hl.M(xd6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - hl.M(xd6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
