// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ea2 extends qg0 implements bwb {
    public int E;
    public final ImageView s;
    public da2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ea2(Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.d.setTypeface(am.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int x0 = jwb.x0(null, jwb.Ki, false);
        this.E = x0;
        imageView.setBackground(jwb.f0(x0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        hxb.s(imageView, jwb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(jh6.M0(2131751557, null));
        boolean z = jh6.a0;
        addView(imageView, b1f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(am.M(jh6.a0 ? 24.0f : 0.0f), 0, am.M(jh6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        zc0 zc0Var = this.b;
        zc0Var.p(chat);
        int M = am.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(chat, zc0Var);
        String str = chat.title;
        ng0 ng0Var = this.d;
        ng0Var.k(ay3.m(str, ng0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ve2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = jh6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = jh6.M0(V ? 2131751349 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(jh6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        hxb.W(this.e, jwb.r5, this.a);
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
        this.s.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(da2 da2Var) {
        this.w = da2Var;
    }

    @Override // bwb
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.Ki, false);
            ImageView imageView = this.s;
            if (imageView == null || x0 == this.E) {
                return;
            }
            this.E = x0;
            jwb.H1(imageView.getBackground(), x0, true);
            imageView.invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
