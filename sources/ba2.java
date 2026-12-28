// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ba2 extends gh0 implements tie {
    public int H;
    public final ImageView s;
    public aa2 w;
    public tub x;
    public boolean y;

    public ba2(Context context, wie wieVar) {
        super(context, wieVar);
        this.d.setTypeface(nm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = aje.v0(null, aje.Ei, false);
        this.H = v0;
        imageView.setBackground(aje.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        cke.s(imageView, aje.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(ki6.M0(2131751521, null));
        boolean z = ki6.a0;
        addView(imageView, nqh.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(nm.M(ki6.a0 ? 24.0f : 0.0f), 0, nm.M(ki6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(tub tubVar, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = tubVar;
        sd0 sd0Var = this.b;
        sd0Var.o(tubVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(tubVar, sd0Var);
        String str = tubVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(nz3.m(str, eh0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = pe2.V(tubVar);
        if (z) {
            if (i2 >= 1) {
                M0 = ki6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = ki6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(ki6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        cke.W(this.e, aje.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new gd1((Object) this, (Object) tubVar, (byte) 14));
    }

    public tub getChat() {
        return this.x;
    }

    @Override // gh0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(aa2 aa2Var) {
        this.w = aa2Var;
    }

    @Override // tie
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            aje.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
