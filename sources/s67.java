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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s67 extends FrameLayout implements xue {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ce0 d;
    public final nka e;
    public final int f;
    public final boolean h;
    public final fl4 n;
    public boolean r;
    public tve s;
    public int w;

    public s67(Context context, int i, n57 n57Var, jlb jlbVar) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = n57Var.u4() || n57.f5(n57Var.k);
        this.h = z;
        fl4 fl4Var = new fl4(context, null);
        this.n = fl4Var;
        fl4Var.e(eve.A8, eve.c6, -1);
        fl4Var.setViewType(13);
        fl4Var.setIsSingleCell(false);
        addView(fl4Var, f2i.c(-1.0f, -2));
        nka nkaVar = new nka(context);
        this.e = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setEllipsizeByGradient(true);
        nkaVar.setRightPadding(pm.M(62.0f));
        addView(nkaVar, f2i.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        ce0 ce0Var = new ce0(context, false);
        this.d = ce0Var;
        ce0Var.setStyle(11);
        ce0Var.setAvatarsTextSize(pm.M(22.0f));
        addView(ce0Var, f2i.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        fwe.W(nkaVar, eve.y8, null);
        dbe dbeVar = new dbe();
        dbeVar.msg_id = n57Var.j1();
        dbeVar.peer = rd7.w1(i).n1(n57.E0(n57Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, f2i.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        fwe.x(this, mutate, eve.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        ce0Var.setAlpha(0.0f);
        nkaVar.setAlpha(0.0f);
        ylc ylcVar = n57Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(dbeVar, new bi(this, ylcVar != null ? ylcVar.user_id : 0L, i, jlbVar));
        int v0 = eve.v0(null, eve.C5, false);
        this.w = v0;
        setBackground(eve.W(v0, 6, 0));
        setEnabled(false);
    }

    public final a89 a() {
        tve tveVar = this.s;
        if (tveVar != null) {
            return tveVar;
        }
        tve tveVar2 = new tve(getContext(), null, (byte) 9);
        this.s = tveVar2;
        getContext();
        tveVar2.setLayoutManager(new h66());
        this.s.i(new ys(this, (byte) 11));
        this.s.setAdapter(new xc(this, (byte) 16));
        return this.s;
    }

    public final void b() {
        ce0 ce0Var;
        ArrayList arrayList = this.c;
        setEnabled(arrayList.size() > 0);
        int i = 0;
        while (true) {
            ce0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                ce0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                ce0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            ce0Var.setTranslationX(pm.M(24.0f));
        } else if (arrayList.size() == 2) {
            ce0Var.setTranslationX(pm.M(12.0f));
        } else {
            ce0Var.setTranslationX(0.0f);
        }
        int M = pm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        nka nkaVar = this.e;
        nkaVar.setRightPadding(M);
        ce0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            nkaVar.l(wu2.p((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            nkaVar.l(md6.M0(2131747660, null), false);
        } else {
            nkaVar.l(md6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        nkaVar.animate().alpha(1.0f).setDuration(220L).start();
        ce0Var.animate().alpha(1.0f).setDuration(220L).start();
        fl4 fl4Var = this.n;
        fl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ph4(fl4Var)).start();
        tve tveVar = this.s;
        if (tveVar != null) {
            tveVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        fl4 fl4Var = this.n;
        boolean z = fl4Var.getVisibility() == 0;
        nka nkaVar = this.e;
        nkaVar.setVisibility(8);
        if (z) {
            fl4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            fl4Var.getLayoutParams().width = getMeasuredWidth();
            fl4Var.setVisibility(0);
        }
        nkaVar.setVisibility(0);
        nkaVar.getLayoutParams().width = getMeasuredWidth() - pm.M(40.0f);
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

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                eve.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
