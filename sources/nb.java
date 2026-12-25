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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements w6c {
    public final yg0 a;
    public final q4b b;
    public final q4b c;
    public final le0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final dl2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = yuc.w0;
        this.d = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z2 = uo6.a0;
        addView(yg0Var, eff.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            dl2 dl2Var = new dl2(21, null, context);
            this.r = dl2Var;
            dl2Var.b(-1, d7c.X5, d7c.e7);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(3);
            boolean z3 = uo6.a0;
            addView(dl2Var, eff.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTextSize(17);
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z4 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.c = q4bVar2;
        q4bVar2.setTextSize(14);
        int i2 = d7c.s6;
        f8c.W(q4bVar2, i2, null);
        q4bVar2.setLinkTextColor(d7c.v0(null, d7c.D6, false));
        q4bVar2.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z5 = uo6.a0;
        addView(q4bVar2, eff.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.v0(null, i3, false), 1, -1);
        b8c M = f8c.M(i3);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, null);
        f8c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = uo6.a0;
        addView(imageView, eff.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = y50.k(new StringBuilder(), cq7.w1(this.n).S2, "/");
        this.f = chat;
        le0 le0Var = this.d;
        le0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + fh2.K(chat, false));
        spannableStringBuilder.setSpan(new csc("", (v5c) null), k.length(), spannableStringBuilder.length(), 33);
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

    public q4b getNameTextView() {
        return this.b;
    }

    public q4b getStatusTextView() {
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

    @Override // w6c
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = d7c.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + d7c.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                rk4.g(e, true);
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
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            q4bVar.setLinkTextColor(d7c.v0(null, d7c.D6, false));
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
