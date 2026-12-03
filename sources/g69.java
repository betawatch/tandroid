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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g69 extends FrameLayout {
    public final pc0 a;
    public final ImageReceiver b;
    public final lva c;
    public final ei2 d;
    public final ImageView e;
    public final stb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public g69(stb stbVar, Context context, boolean z) {
        super(context);
        this.a = new pc0((stb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = stbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        lva lvaVar = new lva(context);
        this.c = lvaVar;
        lvaVar.setLines(2);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(lvaVar, wtb.z6, stbVar);
        lvaVar.setTextSize(1, 14.0f);
        boolean z2 = qf6.a0;
        addView(lvaVar, sye.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            uub.s(imageView, wtb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, sye.e(50, 50, (qf6.a0 ? 3 : 5) | es7.w1));
        } else {
            this.e = null;
        }
        ei2 ei2Var = new ei2(21, stbVar, getContext());
        this.d = ei2Var;
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(3);
        addView(ei2Var, sye.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(k69 k69Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        er5 er5Var;
        String str3 = str;
        this.h = k69Var != null ? k69Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) k69Var.b);
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        int i = wtb.G6;
        stb stbVar = this.f;
        spannableStringBuilder.setSpan(new br4(i, stbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new br4(wtb.o6, stbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        u87 u87Var = k69Var.e;
        lva lvaVar = this.c;
        if (u87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = k69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = k69Var.e.v;
            }
            CharSequence m = tx3.m(new SpannableStringBuilder(charSequence), lvaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = k69Var.e.k;
            if (message != null) {
                u87.C5(m, message.entities, lvaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (k69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pl.q.x - pl.M(80.0f);
            int a = k69Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + pl.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, lvaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        lvaVar.setText(spannableStringBuilder);
        int i3 = ygc.t0;
        TLRPC.MessageMedia n1 = u87.n1(k69Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = qe4.x(photo2.sizes, pl.M(36.0f), true, null, true);
                er5 f = er5.f(x, n1.photo);
                u87 u87Var2 = k69Var.e;
                imageReceiver.c0(f, "36_36", u87Var2.I1, x != null ? x.size : 0L, null, u87Var2, 0);
                imageReceiver.q0(pl.M(4.0f));
            } else if (n1.document != null && (u87.L4(k69Var.e.k) || k69Var.e.t4())) {
                TLRPC.PhotoSize x2 = qe4.x(n1.document.thumbs, pl.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    er5 b = er5.b(document);
                    j = n1.document.size;
                    er5Var = b;
                    str2 = "g";
                } else {
                    er5 f2 = er5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    er5Var = f2;
                }
                long j2 = j;
                u87 u87Var3 = k69Var.e;
                imageReceiver.c0(er5Var, str2, u87Var3.I1, j2, null, u87Var3, 0);
                imageReceiver.q0(pl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = ygc.h(i3).f();
            pc0 pc0Var = this.a;
            pc0Var.q(f3);
            imageReceiver.U(ygc.h(i3).f(), pc0Var, null);
            imageReceiver.q0(pl.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = qe4.x(photo.sizes, pl.M(36.0f), true, null, true);
            imageReceiver.c0(er5.f(x3, n1.webpage.photo), "36_36", k69Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(pl.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = qf6.a0 ? getMeasuredWidth() - pl.M(51.0f) : pl.M(15.0f);
        float M = pl.M(7.0f);
        float M2 = pl.M(36.0f);
        float M3 = pl.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = wtb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(pl.M(qf6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pl.M(qf6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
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
