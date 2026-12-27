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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ri7 extends FrameLayout implements ypd {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final bf0 d;
    public final j4b e;
    public final int f;
    public final boolean h;
    public final ht4 n;
    public boolean r;
    public vqd s;
    public int w;

    public ri7(Context context, int i, hh7 hh7Var, TLRPC.Chat chat) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = hh7Var.s4() || hh7.d5(hh7Var.k);
        this.h = z;
        ht4 ht4Var = new ht4(context, null);
        this.n = ht4Var;
        ht4Var.e(fqd.A8, fqd.c6, -1);
        ht4Var.setViewType(13);
        ht4Var.setIsSingleCell(false);
        addView(ht4Var, hyg.c(-1.0f, -2));
        j4b j4bVar = new j4b(context);
        this.e = j4bVar;
        j4bVar.setTextSize(16);
        j4bVar.setEllipsizeByGradient(true);
        j4bVar.setRightPadding(an.M(62.0f));
        addView(j4bVar, hyg.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context, false);
        this.d = bf0Var;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(22.0f));
        addView(bf0Var, hyg.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        hrd.W(j4bVar, fqd.y8, null);
        r5d r5dVar = new r5d();
        r5dVar.msg_id = hh7Var.i1();
        r5dVar.peer = wp7.w1(i).n1(hh7.E0(hh7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, hyg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        hrd.x(this, mutate, fqd.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        bf0Var.setAlpha(0.0f);
        j4bVar.setAlpha(0.0f);
        TLRPC.Peer peer = hh7Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(r5dVar, new ai(this, peer != null ? peer.user_id : 0L, i, chat));
        int v0 = fqd.v0(null, fqd.C5, false);
        this.w = v0;
        setBackground(fqd.W(v0, 6, 0));
        setEnabled(false);
    }

    public final pn9 a() {
        vqd vqdVar = this.s;
        if (vqdVar != null) {
            return vqdVar;
        }
        vqd vqdVar2 = new vqd(getContext(), null, (byte) 9);
        this.s = vqdVar2;
        getContext();
        vqdVar2.setLayoutManager(new vh6());
        this.s.i(new kt(this, (byte) 10));
        this.s.setAdapter(new zc(this, (byte) 8));
        return this.s;
    }

    public final void b() {
        bf0 bf0Var;
        ArrayList arrayList = this.c;
        setEnabled(arrayList.size() > 0);
        int i = 0;
        while (true) {
            bf0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                bf0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                bf0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            bf0Var.setTranslationX(an.M(24.0f));
        } else if (arrayList.size() == 2) {
            bf0Var.setTranslationX(an.M(12.0f));
        } else {
            bf0Var.setTranslationX(0.0f);
        }
        int M = an.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        j4b j4bVar = this.e;
        j4bVar.setRightPadding(M);
        bf0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            j4bVar.l(a03.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            j4bVar.l(oo6.M0(2131747693, null), false);
        } else {
            j4bVar.l(oo6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        j4bVar.animate().alpha(1.0f).setDuration(220L).start();
        bf0Var.animate().alpha(1.0f).setDuration(220L).start();
        ht4 ht4Var = this.n;
        ht4Var.animate().alpha(0.0f).setDuration(220L).setListener(new op4(ht4Var)).start();
        vqd vqdVar = this.s;
        if (vqdVar != null) {
            vqdVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        ht4 ht4Var = this.n;
        boolean z = ht4Var.getVisibility() == 0;
        j4b j4bVar = this.e;
        j4bVar.setVisibility(8);
        if (z) {
            ht4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            ht4Var.getLayoutParams().width = getMeasuredWidth();
            ht4Var.setVisibility(0);
        }
        j4bVar.setVisibility(0);
        j4bVar.getLayoutParams().width = getMeasuredWidth() - an.M(40.0f);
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

    @Override // ypd
    public final void updateColors() {
        try {
            int v0 = fqd.v0(null, fqd.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                fqd.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
