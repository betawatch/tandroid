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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements fwb {
    public final lf0 a;
    public final qua b;
    public final qua c;
    public final zc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final mi2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = njc.t0;
        this.d = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(24.0f));
        boolean z2 = kh6.a0;
        addView(lf0Var, k1f.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            mi2 mi2Var = new mi2(21, null, context);
            this.r = mi2Var;
            mi2Var.b(-1, nwb.d6, nwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = kh6.a0;
            addView(mi2Var, k1f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        qua quaVar = new qua(context);
        this.b = quaVar;
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTextSize(17);
        quaVar.setGravity((kh6.a0 ? 5 : 3) | 48);
        boolean z4 = kh6.a0;
        addView(quaVar, k1f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        qua quaVar2 = new qua(context);
        this.c = quaVar2;
        quaVar2.setTextSize(14);
        int i2 = nwb.y6;
        lxb.W(quaVar2, i2, null);
        quaVar2.setLinkTextColor(nwb.x0(null, nwb.J6, false));
        quaVar2.setGravity((kh6.a0 ? 5 : 3) | 48);
        boolean z5 = kh6.a0;
        addView(quaVar2, k1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.x0(null, i3, false), 1, -1);
        hxb M = lxb.M(i3);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, null);
        lxb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = kh6.a0;
        addView(imageView, k1f.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = k10.k(new StringBuilder(), xi7.s1(this.n).P2, "/");
        this.f = chat;
        zc0 zc0Var = this.d;
        zc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + we2.K(chat, false));
        spannableStringBuilder.setSpan(new wgc("", (fvb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, zc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public qua getNameTextView() {
        return this.b;
    }

    public qua getStatusTextView() {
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

    @Override // fwb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = nwb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + nwb.x0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                mf4.g(e, true);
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
        qua quaVar = this.c;
        if (quaVar != null) {
            quaVar.setLinkTextColor(nwb.x0(null, nwb.J6, false));
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
