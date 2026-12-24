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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements e8c {
    public final yg0 a;
    public final p5b b;
    public final p5b c;
    public final le0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final fl2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = hwc.w0;
        this.d = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z2 = xo6.a0;
        addView(yg0Var, mgf.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            fl2 fl2Var = new fl2(21, null, context);
            this.r = fl2Var;
            fl2Var.b(-1, l8c.X5, l8c.e7);
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(3);
            boolean z3 = xo6.a0;
            addView(fl2Var, mgf.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(17);
        p5bVar.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z4 = xo6.a0;
        addView(p5bVar, mgf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(14);
        int i2 = l8c.s6;
        n9c.W(p5bVar2, i2, null);
        p5bVar2.setLinkTextColor(l8c.v0(null, l8c.D6, false));
        p5bVar2.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z5 = xo6.a0;
        addView(p5bVar2, mgf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i3, false), 1, -1);
        j9c M = n9c.M(i3);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, null);
        n9c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = xo6.a0;
        addView(imageView, mgf.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = y50.k(new StringBuilder(), pq7.v1(this.n).S2, "/");
        this.f = chat;
        le0 le0Var = this.d;
        le0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + hh2.K(chat, false));
        spannableStringBuilder.setSpan(new ltc("", (c7c) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, le0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public p5b getNameTextView() {
        return this.b;
    }

    public p5b getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = l8c.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + l8c.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                tk4.g(e, true);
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
        p5b p5bVar = this.c;
        if (p5bVar != null) {
            p5bVar.setLinkTextColor(l8c.v0(null, l8c.D6, false));
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
