// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ca2 extends gh0 implements rle {
    public int H;
    public final ImageView s;
    public ba2 w;
    public bxb x;
    public boolean y;

    public ca2(Context context, ule uleVar) {
        super(context, uleVar);
        this.d.setTypeface(nm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = yle.v0(null, yle.Ei, false);
        this.H = v0;
        imageView.setBackground(yle.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        ane.s(imageView, yle.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(fj6.M0(2131751521, null));
        boolean z = fj6.a0;
        addView(imageView, euh.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(nm.M(fj6.a0 ? 24.0f : 0.0f), 0, nm.M(fj6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(bxb bxbVar, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = bxbVar;
        sd0 sd0Var = this.b;
        sd0Var.o(bxbVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(bxbVar, sd0Var);
        String str = bxbVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(oz3.m(str, eh0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = qe2.V(bxbVar);
        if (z) {
            if (i2 >= 1) {
                M0 = fj6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = fj6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(fj6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        ane.W(this.e, yle.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new hd1((Object) this, (Object) bxbVar, (byte) 14));
    }

    public bxb getChat() {
        return this.x;
    }

    @Override // gh0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(ba2 ba2Var) {
        this.w = ba2Var;
    }

    @Override // rle
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            yle.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
