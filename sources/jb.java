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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jb extends FrameLayout implements hqb {
    public final de0 a;
    public final qoa b;
    public final qoa c;
    public final rb0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final xg2 r;
    public int s;

    public jb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = pdc.t0;
        this.d = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(24.0f));
        boolean z2 = sc6.a0;
        addView(de0Var, que.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            xg2 xg2Var = new xg2(21, null, context);
            this.r = xg2Var;
            xg2Var.b(-1, pqb.d6, pqb.k7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = sc6.a0;
            addView(xg2Var, que.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(17);
        qoaVar.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z4 = sc6.a0;
        addView(qoaVar, que.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.c = qoaVar2;
        qoaVar2.setTextSize(14);
        int i2 = pqb.y6;
        nrb.W(qoaVar2, i2, null);
        qoaVar2.setLinkTextColor(pqb.w0(null, pqb.J6, false));
        qoaVar2.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z5 = sc6.a0;
        addView(qoaVar2, que.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.w0(null, i3, false), 1, -1);
        jrb M = nrb.M(i3);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, null);
        nrb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = sc6.a0;
        addView(imageView, que.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = b00.k(new StringBuilder(), ce7.s1(this.n).N2, "/");
        this.f = chat;
        rb0 rb0Var = this.d;
        rb0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + fd2.K(chat, false));
        spannableStringBuilder.setSpan(new xac("", (hpb) null), k.length(), spannableStringBuilder.length(), 33);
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

    public qoa getNameTextView() {
        return this.b;
    }

    public qoa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = pqb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + pqb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                yc4.g(e, true);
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
        qoa qoaVar = this.c;
        if (qoaVar != null) {
            qoaVar.setLinkTextColor(pqb.w0(null, pqb.J6, false));
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
