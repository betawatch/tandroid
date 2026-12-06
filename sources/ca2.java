// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ca2 extends lg0 implements kvb {
    public int E;
    public final ImageView s;
    public ba2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ca2(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.d.setTypeface(ul.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int x0 = svb.x0(null, svb.Ki, false);
        this.E = x0;
        imageView.setBackground(svb.f0(x0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        qwb.s(imageView, svb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(fg6.M0(2131751556, null));
        boolean z = fg6.a0;
        addView(imageView, n0f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(ul.M(fg6.a0 ? 24.0f : 0.0f), 0, ul.M(fg6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        uc0 uc0Var = this.b;
        uc0Var.p(chat);
        int M = ul.M(20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(chat, uc0Var);
        String str = chat.title;
        ig0 ig0Var = this.d;
        ig0Var.k(yx3.m(str, ig0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = se2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = fg6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = fg6.M0(V ? 2131751348 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(fg6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        qwb.W(this.e, svb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new xc1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // lg0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(ba2 ba2Var) {
        this.w = ba2Var;
    }

    @Override // kvb
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.Ki, false);
            ImageView imageView = this.s;
            if (imageView == null || x0 == this.E) {
                return;
            }
            this.E = x0;
            svb.H1(imageView.getBackground(), x0, true);
            imageView.invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
