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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements oxb {
    public final mf0 a;
    public final sva b;
    public final sva c;
    public final ad0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final yi2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = wkc.t0;
        this.d = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z2 = fi6.a0;
        addView(mf0Var, x2f.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.r = yi2Var;
            yi2Var.b(-1, vxb.X5, vxb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fi6.a0;
            addView(yi2Var, x2f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        sva svaVar = new sva(context);
        this.b = svaVar;
        xyb.W(svaVar, vxb.A6, null);
        svaVar.setTextSize(17);
        svaVar.setGravity((fi6.a0 ? 5 : 3) | 48);
        boolean z4 = fi6.a0;
        addView(svaVar, x2f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        sva svaVar2 = new sva(context);
        this.c = svaVar2;
        svaVar2.setTextSize(14);
        int i2 = vxb.s6;
        xyb.W(svaVar2, i2, null);
        svaVar2.setLinkTextColor(vxb.v0(null, vxb.D6, false));
        svaVar2.setGravity((fi6.a0 ? 5 : 3) | 48);
        boolean z5 = fi6.a0;
        addView(svaVar2, x2f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.v0(null, i3, false), 1, -1);
        tyb M = xyb.M(i3);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, null);
        xyb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = fi6.a0;
        addView(imageView, x2f.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String l = o40.l(new StringBuilder(), ij7.s1(this.n).P2, "/");
        this.f = chat;
        ad0 ad0Var = this.d;
        ad0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l + bf2.K(chat, false));
        spannableStringBuilder.setSpan(new dic("", (owb) null), l.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, ad0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public sva getNameTextView() {
        return this.b;
    }

    public sva getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = vxb.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + vxb.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                zf4.g(e, true);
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
        sva svaVar = this.c;
        if (svaVar != null) {
            svaVar.setLinkTextColor(vxb.v0(null, vxb.D6, false));
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
