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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mb extends FrameLayout implements bwb {
    public final lf0 a;
    public final kua b;
    public final kua c;
    public final zc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final mi2 r;
    public int s;

    public mb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = djc.t0;
        this.d = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(24.0f));
        boolean z2 = jh6.a0;
        addView(lf0Var, b1f.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            mi2 mi2Var = new mi2(21, null, context);
            this.r = mi2Var;
            mi2Var.b(-1, jwb.d6, jwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = jh6.a0;
            addView(mi2Var, b1f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        hxb.W(kuaVar, jwb.G6, null);
        kuaVar.setTextSize(17);
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z4 = jh6.a0;
        addView(kuaVar, b1f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        kua kuaVar2 = new kua(context);
        this.c = kuaVar2;
        kuaVar2.setTextSize(14);
        int i2 = jwb.y6;
        hxb.W(kuaVar2, i2, null);
        kuaVar2.setLinkTextColor(jwb.x0(null, jwb.J6, false));
        kuaVar2.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z5 = jh6.a0;
        addView(kuaVar2, b1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.x0(null, i3, false), 1, -1);
        dxb M = hxb.M(i3);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, null);
        hxb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = jh6.a0;
        addView(imageView, b1f.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = j10.k(new StringBuilder(), li7.s1(this.n).P2, "/");
        this.f = chat;
        zc0 zc0Var = this.d;
        zc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + ve2.K(chat, false));
        spannableStringBuilder.setSpan(new kgc("", (bvb) null), k.length(), spannableStringBuilder.length(), 33);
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

    public kua getNameTextView() {
        return this.b;
    }

    public kua getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = jwb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + jwb.x0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                lf4.g(e, true);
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
        kua kuaVar = this.c;
        if (kuaVar != null) {
            kuaVar.setLinkTextColor(jwb.x0(null, jwb.J6, false));
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
