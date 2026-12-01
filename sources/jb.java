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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jb extends FrameLayout implements vsb {
    public final ne0 a;
    public final dra b;
    public final dra c;
    public final bc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final qh2 r;
    public int s;

    public jb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = bgc.t0;
        this.d = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z2 = ve6.a0;
        addView(ne0Var, uxe.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            qh2 qh2Var = new qh2(21, null, context);
            this.r = qh2Var;
            qh2Var.b(-1, ctb.d6, ctb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ve6.a0;
            addView(qh2Var, uxe.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        dra draVar = new dra(context);
        this.b = draVar;
        aub.W(draVar, ctb.G6, null);
        draVar.setTextSize(17);
        draVar.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z4 = ve6.a0;
        addView(draVar, uxe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        dra draVar2 = new dra(context);
        this.c = draVar2;
        draVar2.setTextSize(14);
        int i2 = ctb.y6;
        aub.W(draVar2, i2, null);
        draVar2.setLinkTextColor(ctb.w0(null, ctb.J6, false));
        draVar2.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z5 = ve6.a0;
        addView(draVar2, uxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.w0(null, i3, false), 1, -1);
        wtb M = aub.M(i3);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, null);
        aub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = ve6.a0;
        addView(imageView, uxe.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = m00.k(new StringBuilder(), fg7.s1(this.n).N2, "/");
        this.f = chat;
        bc0 bc0Var = this.d;
        bc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + ae2.K(chat, false));
        spannableStringBuilder.setSpan(new jdc("", (urb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, bc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public dra getNameTextView() {
        return this.b;
    }

    public dra getStatusTextView() {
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

    @Override // vsb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = ctb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + ctb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ae4.g(e, true);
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
        dra draVar = this.c;
        if (draVar != null) {
            draVar.setLinkTextColor(ctb.w0(null, ctb.J6, false));
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
