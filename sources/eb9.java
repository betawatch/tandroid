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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eb9 extends FrameLayout {
    public final sd0 a;
    public final ImageReceiver b;
    public final qza c;
    public final ki2 d;
    public final ImageView e;
    public final ule f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public eb9(ule uleVar, Context context, boolean z) {
        super(context);
        this.a = new sd0((ule) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = uleVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        qza qzaVar = new qza(context);
        this.c = qzaVar;
        qzaVar.setLines(2);
        qzaVar.setEllipsize(TextUtils.TruncateAt.END);
        ane.X(qzaVar, yle.t6, uleVar);
        qzaVar.setTextSize(1, 14.0f);
        boolean z2 = fj6.a0;
        addView(qzaVar, euh.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            ane.s(imageView, yle.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, euh.e(50, 50, (fj6.a0 ? 3 : 5) | ex7.w1));
        } else {
            this.e = null;
        }
        ki2 ki2Var = new ki2(21, uleVar, getContext());
        this.d = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var, euh.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ib9 ib9Var, String str, boolean z) {
        d5d d5dVar;
        TLRPC.Photo photo;
        long j;
        String str2;
        au5 au5Var;
        String str3 = str;
        this.h = ib9Var != null ? ib9Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ib9Var.b);
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        int i = yle.A6;
        ule uleVar = this.f;
        spannableStringBuilder.setSpan(new bt4(i, uleVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new bt4(yle.i6, uleVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        dc7 dc7Var = ib9Var.e;
        qza qzaVar = this.c;
        if (dc7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ib9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ib9Var.e.v;
            }
            CharSequence m = oz3.m(new SpannableStringBuilder(charSequence), qzaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ib9Var.e.k;
            if (message != null) {
                dc7.Q5(m, message.entities, qzaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ib9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = nm.q.x - nm.M(80.0f);
            int a = ib9Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + nm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, qzaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qzaVar.setText(spannableStringBuilder);
        int i3 = t9f.w0;
        TLRPC.MessageMedia r1 = dc7.r1(ib9Var.e);
        ImageReceiver imageReceiver = this.b;
        if (r1 != null) {
            TLRPC.Photo photo2 = r1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = pg4.y(photo2.sizes, nm.M(36.0f), true, null, true);
                au5 f = au5.f(y, r1.photo);
                dc7 dc7Var2 = ib9Var.e;
                imageReceiver.a0(f, "36_36", dc7Var2.I1, y != null ? y.size : 0L, null, dc7Var2, 0);
                imageReceiver.o0(nm.M(4.0f));
            } else if (r1.document != null && (dc7.Z4(ib9Var.e.k) || ib9Var.e.G4())) {
                TLRPC.PhotoSize y2 = pg4.y(r1.document.thumbs, nm.M(36.0f), true, null, true);
                TLRPC.Document document = r1.document;
                if (y2 == null) {
                    au5 b = au5.b(document);
                    j = r1.document.size;
                    au5Var = b;
                    str2 = "g";
                } else {
                    au5 f2 = au5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    au5Var = f2;
                }
                long j2 = j;
                dc7 dc7Var3 = ib9Var.e;
                imageReceiver.a0(au5Var, str2, dc7Var3.I1, j2, null, dc7Var3, 0);
                imageReceiver.o0(nm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (r1 == null || (d5dVar = r1.webpage) == null || (photo = d5dVar.photo) == null) {
            k2d f3 = t9f.h(i3).f();
            sd0 sd0Var = this.a;
            sd0Var.p(f3);
            imageReceiver.S(t9f.h(i3).f(), sd0Var, null);
            imageReceiver.o0(nm.M(36.0f));
        } else {
            TLRPC.PhotoSize y3 = pg4.y(photo.sizes, nm.M(36.0f), true, null, true);
            imageReceiver.a0(au5.f(y3, r1.webpage.photo), "36_36", ib9Var.e.I1, y3 != null ? y3.size : 0L, null, r1.webpage, 0);
            imageReceiver.o0(nm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = fj6.a0 ? getMeasuredWidth() - nm.M(51.0f) : nm.M(15.0f);
        float M = nm.M(7.0f);
        float M2 = nm.M(36.0f);
        float M3 = nm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = yle.V0(this.f);
            if (V0 == null) {
                V0 = yle.h0;
            }
            canvas.drawRect(nm.M(fj6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - nm.M(fj6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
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
