// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lc2 extends ci0 implements e8c {
    public int H;
    public final ImageView s;
    public kc2 w;
    public TLRPC.Chat x;
    public boolean y;

    public lc2(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.d.setTypeface(cn.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = l8c.v0(null, l8c.Ei, false);
        this.H = v0;
        imageView.setBackground(l8c.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        n9c.s(imageView, l8c.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(xo6.M0(2131751521, null));
        boolean z = xo6.a0;
        addView(imageView, mgf.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(cn.M(xo6.a0 ? 24.0f : 0.0f), 0, cn.M(xo6.a0 ? 0.0f : 24.0f), 0);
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
        ai0Var.k(u24.m(str, ai0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = hh2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = xo6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = xo6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(xo6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        n9c.W(this.e, l8c.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new ve1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // ci0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(kc2 kc2Var) {
        this.w = kc2Var;
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int v0 = l8c.v0(null, l8c.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            l8c.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
