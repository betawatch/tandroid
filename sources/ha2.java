// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ha2 extends qg0 implements vxb {
    public int E;
    public final ImageView s;
    public ga2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ha2(Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.d.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = cyb.v0(null, cyb.Ei, false);
        this.E = v0;
        imageView.setBackground(cyb.c0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        ezb.s(imageView, cyb.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(hi6.M0(2131751557, null));
        boolean z = hi6.a0;
        addView(imageView, h3f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(bm.M(hi6.a0 ? 24.0f : 0.0f), 0, bm.M(hi6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        ad0 ad0Var = this.b;
        ad0Var.p(chat);
        int M = bm.M(20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(chat, ad0Var);
        String str = chat.title;
        og0 og0Var = this.d;
        og0Var.k(qy3.m(str, og0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = bf2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = hi6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = hi6.M0(V ? 2131751349 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(hi6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        ezb.W(this.e, cyb.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new fd1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // qg0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(ga2 ga2Var) {
        this.w = ga2Var;
    }

    @Override // vxb
    public final void updateColors() {
        try {
            int v0 = cyb.v0(null, cyb.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.E) {
                return;
            }
            this.E = v0;
            cyb.F1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
