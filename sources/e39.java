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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e39 extends FrameLayout {
    public final rb0 a;
    public final ImageReceiver b;
    public final fsa c;
    public final xg2 d;
    public final ImageView e;
    public final kqb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public e39(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.a = new rb0((kqb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = kqbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        fsa fsaVar = new fsa(context);
        this.c = fsaVar;
        fsaVar.setLines(2);
        fsaVar.setEllipsize(TextUtils.TruncateAt.END);
        nrb.X(fsaVar, pqb.z6, kqbVar);
        fsaVar.setTextSize(1, 14.0f);
        boolean z2 = sc6.a0;
        addView(fsaVar, que.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            nrb.s(imageView, pqb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, que.e(50, 50, (sc6.a0 ? 3 : 5) | ep7.w1));
        } else {
            this.e = null;
        }
        xg2 xg2Var = new xg2(21, kqbVar, getContext());
        this.d = xg2Var;
        xg2Var.b(-1, pqb.d6, pqb.k7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, que.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(i39 i39Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        io5 io5Var;
        String str3 = str;
        this.h = i39Var != null ? i39Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) i39Var.b);
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        int i = pqb.G6;
        kqb kqbVar = this.f;
        spannableStringBuilder.setSpan(new fp4(i, kqbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new fp4(pqb.o6, kqbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        y57 y57Var = i39Var.e;
        fsa fsaVar = this.c;
        if (y57Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = i39Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = i39Var.e.v;
            }
            CharSequence m = yv3.m(new SpannableStringBuilder(charSequence), fsaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = i39Var.e.k;
            if (message != null) {
                y57.A5(m, message.entities, fsaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (i39Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = gl.q.x - gl.M(80.0f);
            int a = i39Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (((enb) t0Var.c).c + gl.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, fsaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        fsaVar.setText(spannableStringBuilder);
        int i3 = pdc.t0;
        TLRPC.MessageMedia m1 = y57.m1(i39Var.e);
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = tc4.x(photo2.sizes, gl.M(36.0f), true, null, true);
                io5 f = io5.f(x, m1.photo);
                y57 y57Var2 = i39Var.e;
                imageReceiver.c0(f, "36_36", y57Var2.I1, x != null ? x.size : 0L, null, y57Var2, 0);
                imageReceiver.q0(gl.M(4.0f));
            } else if (m1.document != null && (y57.K4(i39Var.e.k) || i39Var.e.s4())) {
                TLRPC.PhotoSize x2 = tc4.x(m1.document.thumbs, gl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    io5 b = io5.b(document);
                    j = m1.document.size;
                    io5Var = b;
                    str2 = "g";
                } else {
                    io5 f2 = io5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    io5Var = f2;
                }
                long j2 = j;
                y57 y57Var3 = i39Var.e;
                imageReceiver.c0(io5Var, str2, y57Var3.I1, j2, null, y57Var3, 0);
                imageReceiver.q0(gl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 == null || (webPage = m1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = pdc.h(i3).f();
            rb0 rb0Var = this.a;
            rb0Var.q(f3);
            imageReceiver.U(pdc.h(i3).f(), rb0Var, null);
            imageReceiver.q0(gl.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = tc4.x(photo.sizes, gl.M(36.0f), true, null, true);
            imageReceiver.c0(io5.f(x3, m1.webpage.photo), "36_36", i39Var.e.I1, x3 != null ? x3.size : 0L, null, m1.webpage, 0);
            imageReceiver.q0(gl.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = sc6.a0 ? getMeasuredWidth() - gl.M(51.0f) : gl.M(15.0f);
        float M = gl.M(7.0f);
        float M2 = gl.M(36.0f);
        float M3 = gl.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = pqb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            canvas.drawRect(gl.M(sc6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - gl.M(sc6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), U0);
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
