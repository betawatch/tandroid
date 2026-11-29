// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m92 extends ig0 implements tqb {
    public int E;
    public final ImageView s;
    public l92 w;
    public TLRPC.Chat x;
    public boolean y;

    public m92(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.d.setTypeface(hm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = brb.w0(null, brb.Mi, false);
        this.E = w0;
        imageView.setBackground(brb.f0(w0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        asb.s(imageView, brb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(nd6.M0(2131751531, null));
        boolean z = nd6.a0;
        addView(imageView, dve.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(hm.L(nd6.a0 ? 24.0f : 0.0f), 0, hm.L(nd6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        rc0 rc0Var = this.b;
        rc0Var.p(chat);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(chat, rc0Var);
        String str = chat.title;
        fg0 fg0Var = this.d;
        fg0Var.k(uw3.m(str, fg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = de2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = nd6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = nd6.M0(V ? 2131751323 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(nd6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        asb.W(this.e, brb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new tc1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // ig0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(l92 l92Var) {
        this.w = l92Var;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            int w0 = brb.w0(null, brb.Mi, false);
            ImageView imageView = this.s;
            if (imageView == null || w0 == this.E) {
                return;
            }
            this.E = w0;
            brb.F1(imageView.getBackground(), w0, true);
            imageView.invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
