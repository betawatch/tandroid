// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dc2 extends zh0 implements hrd {
    public int H;
    public final ImageView s;
    public cc2 w;
    public TLRPC.Chat x;
    public boolean y;

    public dc2(Context context, krd krdVar) {
        super(context, krdVar);
        this.d.setTypeface(an.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = ord.v0(null, ord.Ei, false);
        this.H = v0;
        imageView.setBackground(ord.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        qsd.s(imageView, ord.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(qo6.M0(2131751521, null));
        boolean z = qo6.a0;
        addView(imageView, tzg.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(an.M(qo6.a0 ? 24.0f : 0.0f), 0, an.M(qo6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        je0 je0Var = this.b;
        je0Var.p(chat);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(chat, je0Var);
        String str = chat.title;
        xh0 xh0Var = this.d;
        xh0Var.k(p24.m(str, xh0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = yg2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = qo6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = qo6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(qo6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        qsd.W(this.e, ord.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new pe1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // zh0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(cc2 cc2Var) {
        this.w = cc2Var;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            ord.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
