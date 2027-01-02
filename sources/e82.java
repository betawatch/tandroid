// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e82 extends zg0 implements xue {
    public int H;
    public final ImageView s;
    public d82 w;
    public jlb x;
    public boolean y;

    public e82(Context context, ave aveVar) {
        super(context, aveVar);
        this.d.setTypeface(pm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = eve.v0(null, eve.Ei, false);
        this.H = v0;
        imageView.setBackground(eve.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        fwe.s(imageView, eve.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(md6.M0(2131751521, null));
        boolean z = md6.a0;
        addView(imageView, f2i.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(pm.M(md6.a0 ? 24.0f : 0.0f), 0, pm.M(md6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(jlb jlbVar, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = jlbVar;
        md0 md0Var = this.b;
        md0Var.o(jlbVar);
        int M = pm.M(20.0f);
        vf0 vf0Var = this.c;
        vf0Var.setRoundRadius(M);
        vf0Var.h(jlbVar, md0Var);
        String str = jlbVar.title;
        xg0 xg0Var = this.d;
        xg0Var.k(lw3.m(str, xg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = lc2.V(jlbVar);
        if (z) {
            if (i2 >= 1) {
                M0 = md6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = md6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(md6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        fwe.W(this.e, eve.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new mc1((Object) this, (Object) jlbVar, (byte) 13));
    }

    public jlb getChat() {
        return this.x;
    }

    @Override // zg0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(d82 d82Var) {
        this.w = d82Var;
    }

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            eve.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
