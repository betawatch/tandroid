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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class di7 extends FrameLayout implements c6c {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final de0 d;
    public final t3b e;
    public final int f;
    public final boolean h;
    public final js4 n;
    public boolean r;
    public a7c s;
    public int w;

    public di7(Context context, int i, ug7 ug7Var, TLRPC.Chat chat) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = ug7Var.l4() || ug7.W4(ug7Var.k);
        this.h = z;
        js4 js4Var = new js4(context, null);
        this.n = js4Var;
        js4Var.e(j6c.A8, j6c.c6, -1);
        js4Var.setViewType(13);
        js4Var.setIsSingleCell(false);
        addView(js4Var, zdf.c(-1.0f, -2));
        t3b t3bVar = new t3b(context);
        this.e = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.setRightPadding(cm.M(62.0f));
        addView(t3bVar, zdf.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context, false);
        this.d = de0Var;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(cm.M(22.0f));
        addView(de0Var, zdf.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        m7c.W(t3bVar, j6c.y8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = ug7Var.f1();
        tL_messages_getMessageReadParticipants.peer = ep7.s1(i).j1(ug7.B0(ug7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, zdf.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        m7c.x(this, mutate, j6c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        de0Var.setAlpha(0.0f);
        t3bVar.setAlpha(0.0f);
        TLRPC.Peer peer = ug7Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new bh(this, peer != null ? peer.user_id : 0L, i, chat));
        int v0 = j6c.v0(null, j6c.C5, false);
        this.w = v0;
        setBackground(j6c.V(v0, 6, 0));
        setEnabled(false);
    }

    public final bn9 a() {
        a7c a7cVar = this.s;
        if (a7cVar != null) {
            return a7cVar;
        }
        a7c a7cVar2 = new a7c(getContext(), null, (byte) 9);
        this.s = a7cVar2;
        getContext();
        a7cVar2.setLayoutManager(new ug6());
        this.s.i(new ls(this, (byte) 8));
        this.s.setAdapter(new kz0(this, (byte) 5));
        return this.s;
    }

    public final void b() {
        de0 de0Var;
        ArrayList arrayList = this.c;
        setEnabled(arrayList.size() > 0);
        int i = 0;
        while (true) {
            de0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                de0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                de0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            de0Var.setTranslationX(cm.M(24.0f));
        } else if (arrayList.size() == 2) {
            de0Var.setTranslationX(cm.M(12.0f));
        } else {
            de0Var.setTranslationX(0.0f);
        }
        int M = cm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        t3b t3bVar = this.e;
        t3bVar.setRightPadding(M);
        de0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            t3bVar.l(gz2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            t3bVar.l(on6.M0(2131747734, null), false);
        } else {
            t3bVar.l(on6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        t3bVar.animate().alpha(1.0f).setDuration(220L).start();
        de0Var.animate().alpha(1.0f).setDuration(220L).start();
        js4 js4Var = this.n;
        js4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ro4(js4Var)).start();
        a7c a7cVar = this.s;
        if (a7cVar != null) {
            a7cVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        js4 js4Var = this.n;
        boolean z = js4Var.getVisibility() == 0;
        t3b t3bVar = this.e;
        t3bVar.setVisibility(8);
        if (z) {
            js4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            js4Var.getLayoutParams().width = getMeasuredWidth();
            js4Var.setVisibility(0);
        }
        t3bVar.setVisibility(0);
        t3bVar.getLayoutParams().width = getMeasuredWidth() - cm.M(40.0f);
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

    @Override // c6c
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                j6c.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
