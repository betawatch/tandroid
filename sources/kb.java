// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kb extends FrameLayout implements qrb {
    public final de0 a;
    public final xpa b;
    public final xpa c;
    public final rb0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final yg2 r;
    public int s;

    public kb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = wec.t0;
        this.d = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(24.0f));
        boolean z2 = xd6.a0;
        addView(de0Var, rwe.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            yg2 yg2Var = new yg2(21, null, context);
            this.r = yg2Var;
            yg2Var.b(-1, xrb.d6, xrb.k7);
            yg2Var.setDrawUnchecked(false);
            yg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = xd6.a0;
            addView(yg2Var, rwe.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(17);
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z4 = xd6.a0;
        addView(xpaVar, rwe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.c = xpaVar2;
        xpaVar2.setTextSize(14);
        int i2 = xrb.y6;
        vsb.W(xpaVar2, i2, null);
        xpaVar2.setLinkTextColor(xrb.w0(null, xrb.J6, false));
        xpaVar2.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z5 = xd6.a0;
        addView(xpaVar2, rwe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.w0(null, i3, false), 1, -1);
        rsb M = vsb.M(i3);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, null);
        vsb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = xd6.a0;
        addView(imageView, rwe.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = b00.k(new StringBuilder(), ef7.s1(this.n).N2, "/");
        this.f = chat;
        rb0 rb0Var = this.d;
        rb0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + gd2.K(chat, false));
        spannableStringBuilder.setSpan(new ecc("", (pqb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, rb0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public xpa getNameTextView() {
        return this.b;
    }

    public xpa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = xrb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + xrb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            TLRPC.Chat chat = this.f;
            if (chat != null) {
                this.d.p(chat);
                this.a.invalidate();
            }
        }
        xpa xpaVar = this.c;
        if (xpaVar != null) {
            xpaVar.setLinkTextColor(xrb.w0(null, xrb.J6, false));
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
