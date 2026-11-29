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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kb extends FrameLayout implements tqb {
    public final df0 a;
    public final yoa b;
    public final yoa c;
    public final rc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final vh2 r;
    public int s;

    public kb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = aec.t0;
        this.d = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z2 = nd6.a0;
        addView(df0Var, dve.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            vh2 vh2Var = new vh2(21, null, context);
            this.r = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = nd6.a0;
            addView(vh2Var, dve.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(17);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z4 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(14);
        int i2 = brb.y6;
        asb.W(yoaVar2, i2, null);
        yoaVar2.setLinkTextColor(brb.w0(null, brb.J6, false));
        yoaVar2.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z5 = nd6.a0;
        addView(yoaVar2, dve.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.w0(null, i3, false), 1, -1);
        wrb M = asb.M(i3);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, null);
        asb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = nd6.a0;
        addView(imageView, dve.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = b10.k(new StringBuilder(), ye7.t1(this.n).N2, "/");
        this.f = chat;
        rc0 rc0Var = this.d;
        rc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + de2.K(chat, false));
        spannableStringBuilder.setSpan(new ibc("", (spb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, rc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public yoa getNameTextView() {
        return this.b;
    }

    public yoa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = brb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + brb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                fd4.g(e, true);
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
        yoa yoaVar = this.c;
        if (yoaVar != null) {
            yoaVar.setLinkTextColor(brb.w0(null, brb.J6, false));
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
