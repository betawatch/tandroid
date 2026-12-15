// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hc7 extends FrameLayout implements oxb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final sd0 d;
    public final sva e;
    public final int f;
    public final boolean h;
    public final oo4 n;
    public boolean r;
    public lyb s;
    public int w;

    public hc7(Context context, int i, xa7 xa7Var, TLRPC.Chat chat) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = xa7Var.i4() || xa7.T4(xa7Var.k);
        this.h = z;
        oo4 oo4Var = new oo4(context, null);
        this.n = oo4Var;
        oo4Var.e(vxb.A8, vxb.c6, -1);
        oo4Var.setViewType(13);
        oo4Var.setIsSingleCell(false);
        addView(oo4Var, x2f.c(-1.0f, -2));
        sva svaVar = new sva(context);
        this.e = svaVar;
        svaVar.setTextSize(16);
        svaVar.setEllipsizeByGradient(true);
        svaVar.setRightPadding(bm.M(62.0f));
        addView(svaVar, x2f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.d = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, x2f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        xyb.W(svaVar, vxb.y8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = xa7Var.f1();
        tL_messages_getMessageReadParticipants.peer = ij7.s1(i).j1(xa7.B0(xa7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, x2f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        xyb.x(this, mutate, vxb.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        sd0Var.setAlpha(0.0f);
        svaVar.setAlpha(0.0f);
        TLRPC.Peer peer = xa7Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ah(this, peer != null ? peer.user_id : 0L, i, chat));
        int v0 = vxb.v0(null, vxb.C5, false);
        this.w = v0;
        setBackground(vxb.V(v0, 6, 0));
        setEnabled(false);
    }

    public final ag9 a() {
        lyb lybVar = this.s;
        if (lybVar != null) {
            return lybVar;
        }
        lyb lybVar2 = new lyb(getContext(), null, (byte) 9);
        this.s = lybVar2;
        getContext();
        lybVar2.setLayoutManager(new lb6());
        this.s.i(new ks(this, (byte) 7));
        this.s.setAdapter(new wy0(this, (byte) 5));
        return this.s;
    }

    public final void b() {
        sd0 sd0Var;
        ArrayList arrayList = this.c;
        setEnabled(arrayList.size() > 0);
        int i = 0;
        while (true) {
            sd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                sd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                sd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            sd0Var.setTranslationX(bm.M(24.0f));
        } else if (arrayList.size() == 2) {
            sd0Var.setTranslationX(bm.M(12.0f));
        } else {
            sd0Var.setTranslationX(0.0f);
        }
        int M = bm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        sva svaVar = this.e;
        svaVar.setRightPadding(M);
        sd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            svaVar.l(by2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            svaVar.l(fi6.M0(2131747770, null), false);
        } else {
            svaVar.l(fi6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        svaVar.animate().alpha(1.0f).setDuration(220L).start();
        sd0Var.animate().alpha(1.0f).setDuration(220L).start();
        oo4 oo4Var = this.n;
        oo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dj4(oo4Var)).start();
        lyb lybVar = this.s;
        if (lybVar != null) {
            lybVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        oo4 oo4Var = this.n;
        boolean z = oo4Var.getVisibility() == 0;
        sva svaVar = this.e;
        svaVar.setVisibility(8);
        if (z) {
            oo4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            oo4Var.getLayoutParams().width = getMeasuredWidth();
            oo4Var.setVisibility(0);
        }
        svaVar.setVisibility(0);
        svaVar.getLayoutParams().width = getMeasuredWidth() - bm.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override // oxb
    public final void updateColors() {
        try {
            int v0 = vxb.v0(null, vxb.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                vxb.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
