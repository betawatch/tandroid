// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k92 extends sf0 implements vsb {
    public int E;
    public final ImageView s;
    public j92 w;
    public TLRPC.Chat x;
    public boolean y;

    public k92(Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.d.setTypeface(gl.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = ctb.w0(null, ctb.Mi, false);
        this.E = w0;
        imageView.setBackground(ctb.f0(w0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        aub.s(imageView, ctb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(ve6.M0(2131751555, null));
        boolean z = ve6.a0;
        addView(imageView, uxe.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(gl.M(ve6.a0 ? 24.0f : 0.0f), 0, gl.M(ve6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        bc0 bc0Var = this.b;
        bc0Var.p(chat);
        int M = gl.M(20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(chat, bc0Var);
        String str = chat.title;
        pf0 pf0Var = this.d;
        pf0Var.k(zw3.m(str, pf0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ae2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = ve6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = ve6.M0(V ? 2131751347 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(ve6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        aub.W(this.e, ctb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new fc1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // sf0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(j92 j92Var) {
        this.w = j92Var;
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int w0 = ctb.w0(null, ctb.Mi, false);
            ImageView imageView = this.s;
            if (imageView == null || w0 == this.E) {
                return;
            }
            this.E = w0;
            ctb.F1(imageView.getBackground(), w0, true);
            imageView.invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
