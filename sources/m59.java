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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m59 extends FrameLayout {
    public final bc0 a;
    public final ImageReceiver b;
    public final rua c;
    public final qh2 d;
    public final ImageView e;
    public final ysb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public m59(ysb ysbVar, Context context, boolean z) {
        super(context);
        this.a = new bc0((ysb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = ysbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        rua ruaVar = new rua(context);
        this.c = ruaVar;
        ruaVar.setLines(2);
        ruaVar.setEllipsize(TextUtils.TruncateAt.END);
        aub.X(ruaVar, ctb.z6, ysbVar);
        ruaVar.setTextSize(1, 14.0f);
        boolean z2 = ve6.a0;
        addView(ruaVar, uxe.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            aub.s(imageView, ctb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, uxe.e(50, 50, (ve6.a0 ? 3 : 5) | nr7.w1));
        } else {
            this.e = null;
        }
        qh2 qh2Var = new qh2(21, ysbVar, getContext());
        this.d = qh2Var;
        qh2Var.b(-1, ctb.d6, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, uxe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(q59 q59Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        jq5 jq5Var;
        String str3 = str;
        this.h = q59Var != null ? q59Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) q59Var.b);
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        int i = ctb.G6;
        ysb ysbVar = this.f;
        spannableStringBuilder.setSpan(new hq4(i, ysbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new hq4(ctb.o6, ysbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        a87 a87Var = q59Var.e;
        rua ruaVar = this.c;
        if (a87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = q59Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = q59Var.e.v;
            }
            CharSequence m = zw3.m(new SpannableStringBuilder(charSequence), ruaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = q59Var.e.k;
            if (message != null) {
                a87.A5(m, message.entities, ruaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (q59Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = gl.q.x - gl.M(80.0f);
            int a = q59Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + gl.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ruaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ruaVar.setText(spannableStringBuilder);
        int i3 = bgc.t0;
        TLRPC.MessageMedia m1 = a87.m1(q59Var.e);
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = vd4.x(photo2.sizes, gl.M(36.0f), true, null, true);
                jq5 f = jq5.f(x, m1.photo);
                a87 a87Var2 = q59Var.e;
                imageReceiver.c0(f, "36_36", a87Var2.I1, x != null ? x.size : 0L, null, a87Var2, 0);
                imageReceiver.q0(gl.M(4.0f));
            } else if (m1.document != null && (a87.K4(q59Var.e.k) || q59Var.e.s4())) {
                TLRPC.PhotoSize x2 = vd4.x(m1.document.thumbs, gl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    jq5 b = jq5.b(document);
                    j = m1.document.size;
                    jq5Var = b;
                    str2 = "g";
                } else {
                    jq5 f2 = jq5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    jq5Var = f2;
                }
                long j2 = j;
                a87 a87Var3 = q59Var.e;
                imageReceiver.c0(jq5Var, str2, a87Var3.I1, j2, null, a87Var3, 0);
                imageReceiver.q0(gl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 == null || (webPage = m1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = bgc.h(i3).f();
            bc0 bc0Var = this.a;
            bc0Var.q(f3);
            imageReceiver.U(bgc.h(i3).f(), bc0Var, null);
            imageReceiver.q0(gl.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = vd4.x(photo.sizes, gl.M(36.0f), true, null, true);
            imageReceiver.c0(jq5.f(x3, m1.webpage.photo), "36_36", q59Var.e.I1, x3 != null ? x3.size : 0L, null, m1.webpage, 0);
            imageReceiver.q0(gl.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ve6.a0 ? getMeasuredWidth() - gl.M(51.0f) : gl.M(15.0f);
        float M = gl.M(7.0f);
        float M2 = gl.M(36.0f);
        float M3 = gl.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = ctb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = ctb.j0;
            }
            canvas.drawRect(gl.M(ve6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - gl.M(ve6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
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
