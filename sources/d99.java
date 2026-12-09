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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d99 extends FrameLayout {
    public final zc0 a;
    public final ImageReceiver b;
    public final dya c;
    public final mi2 d;
    public final ImageView e;
    public final iwb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public d99(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.a = new zc0((iwb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = iwbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        dya dyaVar = new dya(context);
        this.c = dyaVar;
        dyaVar.setLines(2);
        dyaVar.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(dyaVar, nwb.z6, iwbVar);
        dyaVar.setTextSize(1, 14.0f);
        boolean z2 = kh6.a0;
        addView(dyaVar, k1f.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            lxb.s(imageView, nwb.Ji, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, k1f.e(50, 50, (kh6.a0 ? 3 : 5) | dv7.w1));
        } else {
            this.e = null;
        }
        mi2 mi2Var = new mi2(21, iwbVar, getContext());
        this.d = mi2Var;
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, k1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(h99 h99Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        ws5 ws5Var;
        String str3 = str;
        this.h = h99Var != null ? h99Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) h99Var.b);
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = nwb.G6;
        iwb iwbVar = this.f;
        spannableStringBuilder.setSpan(new rr4(i, iwbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new rr4(nwb.o6, iwbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        pa7 pa7Var = h99Var.e;
        dya dyaVar = this.c;
        if (pa7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = h99Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = h99Var.e.v;
            }
            CharSequence m = dy3.m(new SpannableStringBuilder(charSequence), dyaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = h99Var.e.k;
            if (message != null) {
                pa7.C5(m, message.entities, dyaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (h99Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int a = h99Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + bm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, dyaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        dyaVar.setText(spannableStringBuilder);
        int i3 = njc.t0;
        TLRPC.MessageMedia n1 = pa7.n1(h99Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = hf4.x(photo2.sizes, bm.M(36.0f), true, null, true);
                ws5 f = ws5.f(x, n1.photo);
                pa7 pa7Var2 = h99Var.e;
                imageReceiver.c0(f, "36_36", pa7Var2.I1, x != null ? x.size : 0L, null, pa7Var2, 0);
                imageReceiver.q0(bm.M(4.0f));
            } else if (n1.document != null && (pa7.L4(h99Var.e.k) || h99Var.e.t4())) {
                TLRPC.PhotoSize x2 = hf4.x(n1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    ws5 b = ws5.b(document);
                    j = n1.document.size;
                    ws5Var = b;
                    str2 = "g";
                } else {
                    ws5 f2 = ws5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    ws5Var = f2;
                }
                long j2 = j;
                pa7 pa7Var3 = h99Var.e;
                imageReceiver.c0(ws5Var, str2, pa7Var3.I1, j2, null, pa7Var3, 0);
                imageReceiver.q0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = njc.h(i3).f();
            zc0 zc0Var = this.a;
            zc0Var.q(f3);
            imageReceiver.U(njc.h(i3).f(), zc0Var, null);
            imageReceiver.q0(bm.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = hf4.x(photo.sizes, bm.M(36.0f), true, null, true);
            imageReceiver.c0(ws5.f(x3, n1.webpage.photo), "36_36", h99Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(bm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = kh6.a0 ? getMeasuredWidth() - bm.M(51.0f) : bm.M(15.0f);
        float M = bm.M(7.0f);
        float M2 = bm.M(36.0f);
        float M3 = bm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = nwb.V0("paintDivider", this.f);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            canvas.drawRect(bm.M(kh6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(kh6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
