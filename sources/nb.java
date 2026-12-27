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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements hrd {
    public final vg0 a;
    public final i5b b;
    public final i5b c;
    public final je0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final wk2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = mfe.w0;
        this.d = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z2 = qo6.a0;
        addView(vg0Var, tzg.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            wk2 wk2Var = new wk2(21, null, context);
            this.r = wk2Var;
            wk2Var.b(-1, ord.X5, ord.e7);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(3);
            boolean z3 = qo6.a0;
            addView(wk2Var, tzg.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTextSize(17);
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z4 = qo6.a0;
        addView(i5bVar, tzg.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        i5b i5bVar2 = new i5b(context);
        this.c = i5bVar2;
        i5bVar2.setTextSize(14);
        int i2 = ord.s6;
        qsd.W(i5bVar2, i2, null);
        i5bVar2.setLinkTextColor(ord.v0(null, ord.D6, false));
        i5bVar2.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z5 = qo6.a0;
        addView(i5bVar2, tzg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.v0(null, i3, false), 1, -1);
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, null);
        qsd.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = qo6.a0;
        addView(imageView, tzg.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = w50.k(new StringBuilder(), kq7.w1(this.n).S2, "/");
        this.f = chat;
        je0 je0Var = this.d;
        je0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + yg2.K(chat, false));
        spannableStringBuilder.setSpan(new pce("", (gqd) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, je0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public i5b getNameTextView() {
        return this.b;
    }

    public i5b getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = ord.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + ord.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                mk4.g(e, true);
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
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            i5bVar.setLinkTextColor(ord.v0(null, ord.D6, false));
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
