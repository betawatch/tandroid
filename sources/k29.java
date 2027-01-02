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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k29 extends FrameLayout {
    public final md0 a;
    public final ImageReceiver b;
    public final coa c;
    public final cg2 d;
    public final ImageView e;
    public final ave f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public k29(ave aveVar, Context context, boolean z) {
        super(context);
        this.a = new md0((ave) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = aveVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        coa coaVar = new coa(context);
        this.c = coaVar;
        coaVar.setLines(2);
        coaVar.setEllipsize(TextUtils.TruncateAt.END);
        fwe.X(coaVar, eve.t6, aveVar);
        coaVar.setTextSize(1, 14.0f);
        boolean z2 = md6.a0;
        addView(coaVar, f2i.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            fwe.s(imageView, eve.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, f2i.e(50, 50, (md6.a0 ? 3 : 5) | jq7.w1));
        } else {
            this.e = null;
        }
        cg2 cg2Var = new cg2(21, aveVar, getContext());
        this.d = cg2Var;
        cg2Var.b(-1, eve.X5, eve.e7);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(3);
        addView(cg2Var, f2i.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(o29 o29Var, String str, boolean z) {
        xcd xcdVar;
        TLRPC.Photo photo;
        long j;
        String str2;
        vo5 vo5Var;
        String str3 = str;
        this.h = o29Var != null ? o29Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) o29Var.b);
        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
        int i = eve.A6;
        ave aveVar = this.f;
        spannableStringBuilder.setSpan(new to4(i, aveVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new to4(eve.i6, aveVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        n57 n57Var = o29Var.e;
        coa coaVar = this.c;
        if (n57Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = o29Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = o29Var.e.v;
            }
            CharSequence m = lw3.m(new SpannableStringBuilder(charSequence), coaVar.getPaint().getFontMetricsInt(), false, null, 0);
            a9c a9cVar = o29Var.e.k;
            if (a9cVar != null) {
                n57.Q5(m, a9cVar.entities, coaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (o29Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pm.q.x - pm.M(80.0f);
            int a = o29Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + pm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, coaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        coaVar.setText(spannableStringBuilder);
        int i3 = yhf.w0;
        fec r1 = n57.r1(o29Var.e);
        ImageReceiver imageReceiver = this.b;
        if (r1 != null) {
            TLRPC.Photo photo2 = r1.photo;
            if (photo2 != null) {
                qnc y = sc4.y(photo2.sizes, pm.M(36.0f), true, null, true);
                vo5 f = vo5.f(y, r1.photo);
                n57 n57Var2 = o29Var.e;
                imageReceiver.a0(f, "36_36", n57Var2.I1, y != null ? y.size : 0L, null, n57Var2, 0);
                imageReceiver.o0(pm.M(4.0f));
            } else if (r1.document != null && (n57.Z4(o29Var.e.k) || o29Var.e.G4())) {
                qnc y2 = sc4.y(r1.document.thumbs, pm.M(36.0f), true, null, true);
                dsb dsbVar = r1.document;
                if (y2 == null) {
                    vo5 b = vo5.b(dsbVar);
                    j = r1.document.size;
                    vo5Var = b;
                    str2 = "g";
                } else {
                    vo5 f2 = vo5.f(y2, dsbVar);
                    j = y2.size;
                    str2 = "36_36";
                    vo5Var = f2;
                }
                long j2 = j;
                n57 n57Var3 = o29Var.e;
                imageReceiver.a0(vo5Var, str2, n57Var3.I1, j2, null, n57Var3, 0);
                imageReceiver.o0(pm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (r1 == null || (xcdVar = r1.webpage) == null || (photo = xcdVar.photo) == null) {
            w8d f3 = yhf.h(i3).f();
            md0 md0Var = this.a;
            md0Var.p(f3);
            imageReceiver.S(yhf.h(i3).f(), md0Var, null);
            imageReceiver.o0(pm.M(36.0f));
        } else {
            qnc y3 = sc4.y(photo.sizes, pm.M(36.0f), true, null, true);
            imageReceiver.a0(vo5.f(y3, r1.webpage.photo), "36_36", o29Var.e.I1, y3 != null ? y3.size : 0L, null, r1.webpage, 0);
            imageReceiver.o0(pm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = md6.a0 ? getMeasuredWidth() - pm.M(51.0f) : pm.M(15.0f);
        float M = pm.M(7.0f);
        float M2 = pm.M(36.0f);
        float M3 = pm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = eve.V0(this.f);
            if (V0 == null) {
                V0 = eve.h0;
            }
            canvas.drawRect(pm.M(md6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pm.M(md6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
