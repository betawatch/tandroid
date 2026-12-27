// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rj9 extends FrameLayout {
    public final ht4 a;
    public final TextView b;
    public final bf0 c;
    public final ImageView d;
    public final vg0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final hh7 s;
    public int w;
    public fy2 x;

    public rj9(Context context, int i, hh7 hh7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = hh7Var;
        ht4 ht4Var = new ht4(context, null);
        this.a = ht4Var;
        ht4Var.e(fqd.A8, fqd.c6, -1);
        ht4Var.setViewType(13);
        ht4Var.setIsSingleCell(false);
        addView(ht4Var, hyg.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        hrd.X(textView, fqd.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, hyg.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        bf0 bf0Var = new bf0(context, false);
        this.c = bf0Var;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(22.0f));
        addView(bf0Var, hyg.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, hyg.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_reactions).mutate();
        hrd.x(this, mutate, fqd.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        addView(vg0Var, hyg.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        bf0Var.setAlpha(0.0f);
        setBackground(fqd.L0(false));
    }

    public final void a() {
        int i = this.f;
        wp7 w1 = wp7.w1(i);
        q5d q5dVar = new q5d();
        hh7 hh7Var = this.s;
        q5dVar.peer = w1.n1(hh7.E0(hh7Var.k));
        q5dVar.id = hh7Var.i1();
        q5dVar.limit = 3;
        q5dVar.reaction = null;
        q5dVar.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(q5dVar, new jk5(this, (byte) 23), 64);
    }

    public List<qj9> getSeenUsers() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.f;
        wp7 w1 = wp7.w1(i);
        hh7 hh7Var = this.s;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(hh7Var.y0()));
        TLRPC.ChatFull P0 = w1.P0(hh7Var.y0());
        if (O0 == null || !hh7Var.a4() || !hh7Var.B4() || hh7Var.k3() || hh7Var.z4() || hh7Var.y4() || hh7Var.k.media_unread || hh7Var.R4() || ConnectionsManager.getInstance(i).getCurrentTime() - hh7Var.k.date >= 604800 || ((!xg2.n0(O0) && xg2.T(O0)) || P0 == null || P0.participants_count > wp7.w1(i).r4.d1.f() || (hh7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            a();
            return;
        }
        r5d r5dVar = new r5d();
        r5dVar.msg_id = hh7Var.i1();
        r5dVar.peer = wp7.w1(i).n1(hh7.E0(hh7Var.k));
        TLRPC.Peer peer = hh7Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(r5dVar, new kl7((Object) this, peer != null ? peer.user_id : 0L, (Object) O0, (byte) 14), 64);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.w;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        }
        ht4 ht4Var = this.a;
        if (ht4Var.getVisibility() != 0) {
            super.onMeasure(i, i2);
            return;
        }
        this.h = true;
        ht4Var.setVisibility(8);
        super.onMeasure(i, i2);
        ht4Var.getLayoutParams().width = getMeasuredWidth();
        ht4Var.setVisibility(0);
        this.h = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setSeenCallback(fy2 fy2Var) {
        this.x = fy2Var;
    }
}
