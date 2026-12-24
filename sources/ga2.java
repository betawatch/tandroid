// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ga2 extends qg0 implements h0c {
    public int E;
    public final ImageView s;
    public fa2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ga2(Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.d.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = p0c.v0(null, p0c.Ei, false);
        this.E = v0;
        imageView.setBackground(p0c.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        r1c.s(imageView, p0c.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(wi6.M0(2131751554, null));
        boolean z = wi6.a0;
        addView(imageView, n6f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(bm.M(wi6.a0 ? 24.0f : 0.0f), 0, bm.M(wi6.a0 ? 0.0f : 24.0f), 0);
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
        og0Var.k(sy3.m(str, og0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = bf2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = wi6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = wi6.M0(V ? 2131751346 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(wi6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        r1c.W(this.e, p0c.l5, this.a);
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

    @Override // h0c
    public final void updateColors() {
        try {
            int v0 = p0c.v0(null, p0c.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.E) {
                return;
            }
            this.E = v0;
            p0c.F1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
