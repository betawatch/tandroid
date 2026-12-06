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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class da9 extends FrameLayout {
    public final wn4 a;
    public final TextView b;
    public final md0 c;
    public final ImageView d;
    public final gf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final k97 s;
    public int w;
    public pv2 x;

    public da9(Context context, int i, k97 k97Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = k97Var;
        wn4 wn4Var = new wn4(context, null);
        this.a = wn4Var;
        wn4Var.e(svb.G8, svb.i6, -1);
        wn4Var.setViewType(13);
        wn4Var.setIsSingleCell(false);
        addView(wn4Var, n0f.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        qwb.X(textView, svb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n0f.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        md0 md0Var = new md0(context, false);
        this.c = md0Var;
        md0Var.setStyle(11);
        md0Var.setAvatarsTextSize(ul.M(22.0f));
        addView(md0Var, n0f.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, n0f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_reactions).mutate();
        qwb.x(this, mutate, svb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        addView(gf0Var, n0f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        md0Var.setAlpha(0.0f);
        setBackground(svb.M0(false));
    }

    public final void a() {
        int i = this.f;
        qh7 s1 = qh7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        k97 k97Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(k97.B0(k97Var.k));
        tL_messages_getMessageReactionsList.id = k97Var.f1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new v55(this, (byte) 25), 64);
    }

    public List<ca9> getSeenUsers() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.f;
        qh7 s1 = qh7.s1(i);
        k97 k97Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(k97Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(k97Var.x0());
        if (M0 == null || !k97Var.P3() || !k97Var.q4() || k97Var.Z2() || k97Var.o4() || k97Var.n4() || k97Var.k.media_unread || k97Var.F4() || ConnectionsManager.getInstance(i).getCurrentTime() - k97Var.k.date >= 604800 || ((!se2.n0(M0) && se2.T(M0)) || N0 == null || N0.participants_count > qh7.s1(i).n4.Y0.f() || (k97Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            a();
            return;
        }
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = k97Var.f1();
        tL_messages_getMessageReadParticipants.peer = qh7.s1(i).j1(k97.B0(k97Var.k));
        TLRPC.Peer peer = k97Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new jd7((Object) this, peer != null ? peer.user_id : 0L, (Object) M0, (byte) 14), 64);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.w;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        }
        wn4 wn4Var = this.a;
        if (wn4Var.getVisibility() != 0) {
            super.onMeasure(i, i2);
            return;
        }
        this.h = true;
        wn4Var.setVisibility(8);
        super.onMeasure(i, i2);
        wn4Var.getLayoutParams().width = getMeasuredWidth();
        wn4Var.setVisibility(0);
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

    public void setSeenCallback(pv2 pv2Var) {
        this.x = pv2Var;
    }
}
