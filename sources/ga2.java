// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ga2 extends qg0 implements fwb {
    public int E;
    public final ImageView s;
    public fa2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ga2(Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.d.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int x0 = nwb.x0(null, nwb.Ki, false);
        this.E = x0;
        imageView.setBackground(nwb.f0(x0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        lxb.s(imageView, nwb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(kh6.M0(2131751556, null));
        boolean z = kh6.a0;
        addView(imageView, k1f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(bm.M(kh6.a0 ? 24.0f : 0.0f), 0, bm.M(kh6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        zc0 zc0Var = this.b;
        zc0Var.p(chat);
        int M = bm.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(chat, zc0Var);
        String str = chat.title;
        ng0 ng0Var = this.d;
        ng0Var.k(dy3.m(str, ng0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = we2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = kh6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = kh6.M0(V ? 2131751348 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(kh6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        lxb.W(this.e, nwb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new cd1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // qg0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(fa2 fa2Var) {
        this.w = fa2Var;
    }

    @Override // fwb
    public final void updateColors() {
        try {
            int x0 = nwb.x0(null, nwb.Ki, false);
            ImageView imageView = this.s;
            if (imageView == null || x0 == this.E) {
                return;
            }
            this.E = x0;
            nwb.H1(imageView.getBackground(), x0, true);
            imageView.invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
