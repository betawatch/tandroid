// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ha2 extends qg0 implements xxb {
    public int E;
    public final ImageView s;
    public ga2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ha2(Context context, ayb aybVar) {
        super(context, aybVar);
        this.d.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = eyb.v0(null, eyb.Ei, false);
        this.E = v0;
        imageView.setBackground(eyb.c0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        gzb.s(imageView, eyb.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(ii6.M0(2131751557, null));
        boolean z = ii6.a0;
        addView(imageView, j3f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(bm.M(ii6.a0 ? 24.0f : 0.0f), 0, bm.M(ii6.a0 ? 0.0f : 24.0f), 0);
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
        og0Var.k(ry3.m(str, og0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = bf2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = ii6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = ii6.M0(V ? 2131751349 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(ii6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        gzb.W(this.e, eyb.l5, this.a);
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

    @Override // xxb
    public final void updateColors() {
        try {
            int v0 = eyb.v0(null, eyb.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.E) {
                return;
            }
            this.E = v0;
            eyb.F1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
