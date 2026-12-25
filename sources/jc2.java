// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jc2 extends ci0 implements w6c {
    public int H;
    public final ImageView s;
    public ic2 w;
    public TLRPC.Chat x;
    public boolean y;

    public jc2(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.d.setTypeface(cn.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = d7c.v0(null, d7c.Ei, false);
        this.H = v0;
        imageView.setBackground(d7c.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        f8c.s(imageView, d7c.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(uo6.M0(2131751521, null));
        boolean z = uo6.a0;
        addView(imageView, eff.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(cn.M(uo6.a0 ? 24.0f : 0.0f), 0, cn.M(uo6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        le0 le0Var = this.b;
        le0Var.p(chat);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str = chat.title;
        ai0 ai0Var = this.d;
        ai0Var.k(s24.m(str, ai0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = fh2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = uo6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = uo6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(uo6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        f8c.W(this.e, d7c.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new te1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // ci0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(ic2 ic2Var) {
        this.w = ic2Var;
    }

    @Override // w6c
    public final void updateColors() {
        try {
            int v0 = d7c.v0(null, d7c.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            d7c.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
