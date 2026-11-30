// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p82 extends if0 implements hqb {
    public int E;
    public final ImageView s;
    public o82 w;
    public TLRPC.Chat x;
    public boolean y;

    public p82(Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.d.setTypeface(gl.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = pqb.w0(null, pqb.Mi, false);
        this.E = w0;
        imageView.setBackground(pqb.f0(w0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        nrb.s(imageView, pqb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(sc6.M0(2131751555, null));
        boolean z = sc6.a0;
        addView(imageView, que.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(gl.M(sc6.a0 ? 24.0f : 0.0f), 0, gl.M(sc6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        rb0 rb0Var = this.b;
        rb0Var.p(chat);
        int M = gl.M(20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(chat, rb0Var);
        String str = chat.title;
        ff0 ff0Var = this.d;
        ff0Var.k(yv3.m(str, ff0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = fd2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = sc6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = sc6.M0(V ? 2131751347 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(sc6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        nrb.W(this.e, pqb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new ub1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // if0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(o82 o82Var) {
        this.w = o82Var;
    }

    @Override // hqb
    public final void updateColors() {
        try {
            int w0 = pqb.w0(null, pqb.Mi, false);
            ImageView imageView = this.s;
            if (imageView == null || w0 == this.E) {
                return;
            }
            this.E = w0;
            pqb.F1(imageView.getBackground(), w0, true);
            imageView.invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
