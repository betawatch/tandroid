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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kb extends FrameLayout implements ptb {
    public final bf0 a;
    public final ura b;
    public final ura c;
    public final pc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final ei2 r;
    public int s;

    public kb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = ygc.t0;
        this.d = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z2 = qf6.a0;
        addView(bf0Var, sye.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            ei2 ei2Var = new ei2(21, null, context);
            this.r = ei2Var;
            ei2Var.b(-1, wtb.d6, wtb.k7);
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(3);
            boolean z3 = qf6.a0;
            addView(ei2Var, sye.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        ura uraVar = new ura(context);
        this.b = uraVar;
        uub.W(uraVar, wtb.G6, null);
        uraVar.setTextSize(17);
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z4 = qf6.a0;
        addView(uraVar, sye.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(14);
        int i2 = wtb.y6;
        uub.W(uraVar2, i2, null);
        uraVar2.setLinkTextColor(wtb.w0(null, wtb.J6, false));
        uraVar2.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z5 = qf6.a0;
        addView(uraVar2, sye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
        qub M = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, null);
        uub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = qf6.a0;
        addView(imageView, sye.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = a10.k(new StringBuilder(), ah7.s1(this.n).P2, "/");
        this.f = chat;
        pc0 pc0Var = this.d;
        pc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + oe2.K(chat, false));
        spannableStringBuilder.setSpan(new gec("", (psb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, pc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public ura getNameTextView() {
        return this.b;
    }

    public ura getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = wtb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + wtb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ve4.g(e, true);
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
        ura uraVar = this.c;
        if (uraVar != null) {
            uraVar.setLinkTextColor(wtb.w0(null, wtb.J6, false));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
