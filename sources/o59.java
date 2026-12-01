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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class o59 extends FrameLayout {
    public final bc0 a;
    public final ImageReceiver b;
    public final sua c;
    public final qh2 d;
    public final ImageView e;
    public final atb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public o59(atb atbVar, Context context, boolean z) {
        super(context);
        this.a = new bc0((atb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = atbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        sua suaVar = new sua(context);
        this.c = suaVar;
        suaVar.setLines(2);
        suaVar.setEllipsize(TextUtils.TruncateAt.END);
        cub.X(suaVar, etb.z6, atbVar);
        suaVar.setTextSize(1, 14.0f);
        boolean z2 = ue6.a0;
        addView(suaVar, vxe.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            cub.s(imageView, etb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, vxe.e(50, 50, (ue6.a0 ? 3 : 5) | or7.w1));
        } else {
            this.e = null;
        }
        qh2 qh2Var = new qh2(21, atbVar, getContext());
        this.d = qh2Var;
        qh2Var.b(-1, etb.d6, etb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, vxe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(s59 s59Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        iq5 iq5Var;
        String str3 = str;
        this.h = s59Var != null ? s59Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) s59Var.b);
        spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
        int i = etb.G6;
        atb atbVar = this.f;
        spannableStringBuilder.setSpan(new gq4(i, atbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new gq4(etb.o6, atbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        z77 z77Var = s59Var.e;
        sua suaVar = this.c;
        if (z77Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = s59Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = s59Var.e.v;
            }
            CharSequence m = yw3.m(new SpannableStringBuilder(charSequence), suaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = s59Var.e.k;
            if (message != null) {
                z77.A5(m, message.entities, suaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (s59Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = gl.q.x - gl.M(80.0f);
            int a = s59Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + gl.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, suaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        suaVar.setText(spannableStringBuilder);
        int i3 = dgc.t0;
        TLRPC.MessageMedia m1 = z77.m1(s59Var.e);
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = ud4.x(photo2.sizes, gl.M(36.0f), true, null, true);
                iq5 f = iq5.f(x, m1.photo);
                z77 z77Var2 = s59Var.e;
                imageReceiver.c0(f, "36_36", z77Var2.I1, x != null ? x.size : 0L, null, z77Var2, 0);
                imageReceiver.q0(gl.M(4.0f));
            } else if (m1.document != null && (z77.K4(s59Var.e.k) || s59Var.e.s4())) {
                TLRPC.PhotoSize x2 = ud4.x(m1.document.thumbs, gl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    iq5 b = iq5.b(document);
                    j = m1.document.size;
                    iq5Var = b;
                    str2 = "g";
                } else {
                    iq5 f2 = iq5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    iq5Var = f2;
                }
                long j2 = j;
                z77 z77Var3 = s59Var.e;
                imageReceiver.c0(iq5Var, str2, z77Var3.I1, j2, null, z77Var3, 0);
                imageReceiver.q0(gl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 == null || (webPage = m1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = dgc.h(i3).f();
            bc0 bc0Var = this.a;
            bc0Var.q(f3);
            imageReceiver.U(dgc.h(i3).f(), bc0Var, null);
            imageReceiver.q0(gl.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = ud4.x(photo.sizes, gl.M(36.0f), true, null, true);
            imageReceiver.c0(iq5.f(x3, m1.webpage.photo), "36_36", s59Var.e.I1, x3 != null ? x3.size : 0L, null, m1.webpage, 0);
            imageReceiver.q0(gl.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ue6.a0 ? getMeasuredWidth() - gl.M(51.0f) : gl.M(15.0f);
        float M = gl.M(7.0f);
        float M2 = gl.M(36.0f);
        float M3 = gl.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = etb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = etb.j0;
            }
            canvas.drawRect(gl.M(ue6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - gl.M(ue6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
