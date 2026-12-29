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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kd7 extends FrameLayout implements rle {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ie0 d;
    public final bwa e;
    public final int f;
    public final boolean h;
    public final lp4 n;
    public boolean r;
    public ome s;
    public int w;

    public kd7(Context context, int i, dc7 dc7Var, bxb bxbVar) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = dc7Var.u4() || dc7.f5(dc7Var.k);
        this.h = z;
        lp4 lp4Var = new lp4(context, null);
        this.n = lp4Var;
        lp4Var.e(yle.A8, yle.c6, -1);
        lp4Var.setViewType(13);
        lp4Var.setIsSingleCell(false);
        addView(lp4Var, euh.c(-1.0f, -2));
        bwa bwaVar = new bwa(context);
        this.e = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setRightPadding(nm.M(62.0f));
        addView(bwaVar, euh.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.d = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, euh.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        ane.W(bwaVar, yle.y8, null);
        x1e x1eVar = new x1e();
        x1eVar.msg_id = dc7Var.j1();
        x1eVar.peer = mk7.w1(i).n1(dc7.E0(dc7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, euh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        ane.x(this, mutate, yle.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        ie0Var.setAlpha(0.0f);
        bwaVar.setAlpha(0.0f);
        ukc ukcVar = dc7Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(x1eVar, new yh(this, ukcVar != null ? ukcVar.user_id : 0L, i, bxbVar));
        int v0 = yle.v0(null, yle.C5, false);
        this.w = v0;
        setBackground(yle.W(v0, 6, 0));
        setEnabled(false);
    }

    public final ch9 a() {
        ome omeVar = this.s;
        if (omeVar != null) {
            return omeVar;
        }
        ome omeVar2 = new ome(getContext(), null, (byte) 9);
        this.s = omeVar2;
        getContext();
        omeVar2.setLayoutManager(new xb6());
        this.s.i(new ws(this, (byte) 10));
        this.s.setAdapter(new vc(this, (byte) 12));
        return this.s;
    }

    public final void b() {
        ie0 ie0Var;
        ArrayList arrayList = this.c;
        setEnabled(arrayList.size() > 0);
        int i = 0;
        while (true) {
            ie0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                ie0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                ie0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            ie0Var.setTranslationX(nm.M(24.0f));
        } else if (arrayList.size() == 2) {
            ie0Var.setTranslationX(nm.M(12.0f));
        } else {
            ie0Var.setTranslationX(0.0f);
        }
        int M = nm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        bwa bwaVar = this.e;
        bwaVar.setRightPadding(M);
        ie0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            bwaVar.l(jx2.p((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            bwaVar.l(fj6.M0(2131747660, null), false);
        } else {
            bwaVar.l(fj6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        bwaVar.animate().alpha(1.0f).setDuration(220L).start();
        ie0Var.animate().alpha(1.0f).setDuration(220L).start();
        lp4 lp4Var = this.n;
        lp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wl4(lp4Var)).start();
        ome omeVar = this.s;
        if (omeVar != null) {
            omeVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        lp4 lp4Var = this.n;
        boolean z = lp4Var.getVisibility() == 0;
        bwa bwaVar = this.e;
        bwaVar.setVisibility(8);
        if (z) {
            lp4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            lp4Var.getLayoutParams().width = getMeasuredWidth();
            lp4Var.setVisibility(0);
        }
        bwaVar.setVisibility(0);
        bwaVar.getLayoutParams().width = getMeasuredWidth() - nm.M(40.0f);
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

    @Override // rle
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                yle.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
