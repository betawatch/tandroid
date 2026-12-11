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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u89 extends FrameLayout {
    public final zc0 a;
    public final ImageReceiver b;
    public final xxa c;
    public final mi2 d;
    public final ImageView e;
    public final ewb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public u89(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.a = new zc0((ewb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = ewbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setLines(2);
        xxaVar.setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(xxaVar, jwb.z6, ewbVar);
        xxaVar.setTextSize(1, 14.0f);
        boolean z2 = jh6.a0;
        addView(xxaVar, b1f.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            hxb.s(imageView, jwb.Ji, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, b1f.e(50, 50, (jh6.a0 ? 3 : 5) | ru7.w1));
        } else {
            this.e = null;
        }
        mi2 mi2Var = new mi2(21, ewbVar, getContext());
        this.d = mi2Var;
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, b1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(y89 y89Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        vs5 vs5Var;
        String str3 = str;
        this.h = y89Var != null ? y89Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) y89Var.b);
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        int i = jwb.G6;
        ewb ewbVar = this.f;
        spannableStringBuilder.setSpan(new pr4(i, ewbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new pr4(jwb.o6, ewbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        ca7 ca7Var = y89Var.e;
        xxa xxaVar = this.c;
        if (ca7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = y89Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = y89Var.e.v;
            }
            CharSequence m = ay3.m(new SpannableStringBuilder(charSequence), xxaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = y89Var.e.k;
            if (message != null) {
                ca7.D5(m, message.entities, xxaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (y89Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = am.q.x - am.M(80.0f);
            int a = y89Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + am.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, xxaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        xxaVar.setText(spannableStringBuilder);
        int i3 = djc.t0;
        TLRPC.MessageMedia n1 = ca7.n1(y89Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = gf4.x(photo2.sizes, am.M(36.0f), true, null, true);
                vs5 f = vs5.f(x, n1.photo);
                ca7 ca7Var2 = y89Var.e;
                imageReceiver.c0(f, "36_36", ca7Var2.I1, x != null ? x.size : 0L, null, ca7Var2, 0);
                imageReceiver.q0(am.M(4.0f));
            } else if (n1.document != null && (ca7.L4(y89Var.e.k) || y89Var.e.t4())) {
                TLRPC.PhotoSize x2 = gf4.x(n1.document.thumbs, am.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    vs5 b = vs5.b(document);
                    j = n1.document.size;
                    vs5Var = b;
                    str2 = "g";
                } else {
                    vs5 f2 = vs5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    vs5Var = f2;
                }
                long j2 = j;
                ca7 ca7Var3 = y89Var.e;
                imageReceiver.c0(vs5Var, str2, ca7Var3.I1, j2, null, ca7Var3, 0);
                imageReceiver.q0(am.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = djc.h(i3).f();
            zc0 zc0Var = this.a;
            zc0Var.q(f3);
            imageReceiver.U(djc.h(i3).f(), zc0Var, null);
            imageReceiver.q0(am.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = gf4.x(photo.sizes, am.M(36.0f), true, null, true);
            imageReceiver.c0(vs5.f(x3, n1.webpage.photo), "36_36", y89Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(am.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = jh6.a0 ? getMeasuredWidth() - am.M(51.0f) : am.M(15.0f);
        float M = am.M(7.0f);
        float M2 = am.M(36.0f);
        float M3 = am.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = jwb.V0("paintDivider", this.f);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            canvas.drawRect(am.M(jh6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - am.M(jh6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
