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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ca7 extends FrameLayout implements otb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final gd0 d;
    public final tra e;
    public final int f;
    public final boolean h;
    public final kn4 n;
    public boolean r;
    public mub s;
    public int w;

    public ca7(Context context, int i, s87 s87Var, TLRPC.Chat chat) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = s87Var.g4() || s87.Q4(s87Var.k);
        this.h = z;
        kn4 kn4Var = new kn4(context, null);
        this.n = kn4Var;
        kn4Var.e(wtb.G8, wtb.i6, -1);
        kn4Var.setViewType(13);
        kn4Var.setIsSingleCell(false);
        addView(kn4Var, sye.c(-1.0f, -2));
        tra traVar = new tra(context);
        this.e = traVar;
        traVar.setTextSize(16);
        traVar.setEllipsizeByGradient(true);
        traVar.setRightPadding(ol.M(62.0f));
        addView(traVar, sye.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        gd0 gd0Var = new gd0(context, false);
        this.d = gd0Var;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(22.0f));
        addView(gd0Var, sye.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        uub.W(traVar, wtb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = s87Var.e1();
        tL_messages_getMessageReadParticipants.peer = yg7.s1(i).j1(s87.B0(s87Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, sye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        uub.x(this, mutate, wtb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        gd0Var.setAlpha(0.0f);
        traVar.setAlpha(0.0f);
        TLRPC.Peer peer = s87Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ng(this, peer != null ? peer.user_id : 0L, i, chat));
        int w0 = wtb.w0(null, wtb.I5, false);
        this.w = w0;
        setBackground(wtb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final lc9 a() {
        mub mubVar = this.s;
        if (mubVar != null) {
            return mubVar;
        }
        mub mubVar2 = new mub(getContext(), null, (byte) 9);
        this.s = mubVar2;
        getContext();
        mubVar2.setLayoutManager(new u86());
        this.s.i(new wr(this, (byte) 6));
        this.s.setAdapter(new ly0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        gd0 gd0Var;
        ArrayList arrayList = this.c;
        setEnabled(arrayList.size() > 0);
        int i = 0;
        while (true) {
            gd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                gd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                gd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            gd0Var.setTranslationX(ol.M(24.0f));
        } else if (arrayList.size() == 2) {
            gd0Var.setTranslationX(ol.M(12.0f));
        } else {
            gd0Var.setTranslationX(0.0f);
        }
        int M = ol.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        tra traVar = this.e;
        traVar.setRightPadding(M);
        gd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            traVar.l(ix2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            traVar.l(of6.M0(2131747842, null), false);
        } else {
            traVar.l(of6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        traVar.animate().alpha(1.0f).setDuration(220L).start();
        gd0Var.animate().alpha(1.0f).setDuration(220L).start();
        kn4 kn4Var = this.n;
        kn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new zh4(kn4Var)).start();
        mub mubVar = this.s;
        if (mubVar != null) {
            mubVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        kn4 kn4Var = this.n;
        boolean z = kn4Var.getVisibility() == 0;
        tra traVar = this.e;
        traVar.setVisibility(8);
        if (z) {
            kn4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            kn4Var.getLayoutParams().width = getMeasuredWidth();
            kn4Var.setVisibility(0);
        }
        traVar.setVisibility(0);
        traVar.getLayoutParams().width = getMeasuredWidth() - ol.M(40.0f);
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

    @Override // otb
    public final void updateColors() {
        try {
            int w0 = wtb.w0(null, wtb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                wtb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
