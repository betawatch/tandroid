// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kb2 extends bh0 implements c6c {
    public int H;
    public final ImageView s;
    public jb2 w;
    public TLRPC.Chat x;
    public boolean y;

    public kb2(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.d.setTypeface(cm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = j6c.v0(null, j6c.Ei, false);
        this.H = v0;
        imageView.setBackground(j6c.c0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        m7c.s(imageView, j6c.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(on6.M0(2131751557, null));
        boolean z = on6.a0;
        addView(imageView, zdf.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(cm.M(on6.a0 ? 24.0f : 0.0f), 0, cm.M(on6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        ld0 ld0Var = this.b;
        ld0Var.p(chat);
        int M = cm.M(20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(chat, ld0Var);
        String str = chat.title;
        zg0 zg0Var = this.d;
        zg0Var.k(m14.m(str, zg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = dg2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = on6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = on6.M0(V ? 2131751349 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(on6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        m7c.W(this.e, j6c.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new wd1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // bh0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(jb2 jb2Var) {
        this.w = jb2Var;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            j6c.F1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
