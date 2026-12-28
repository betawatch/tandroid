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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ec7 extends FrameLayout implements tie {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ie0 d;
    public final hua e;
    public final int f;
    public final boolean h;
    public final kp4 n;
    public boolean r;
    public qje s;
    public int w;

    public ec7(Context context, int i, xa7 xa7Var, tub tubVar) {
        super(context);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        boolean z = xa7Var.t4() || xa7.e5(xa7Var.k);
        this.h = z;
        kp4 kp4Var = new kp4(context, null);
        this.n = kp4Var;
        kp4Var.e(aje.A8, aje.c6, -1);
        kp4Var.setViewType(13);
        kp4Var.setIsSingleCell(false);
        addView(kp4Var, nqh.c(-1.0f, -2));
        hua huaVar = new hua(context);
        this.e = huaVar;
        huaVar.setTextSize(16);
        huaVar.setEllipsizeByGradient(true);
        huaVar.setRightPadding(nm.M(62.0f));
        addView(huaVar, nqh.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.d = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, nqh.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        cke.W(huaVar, aje.y8, null);
        azd azdVar = new azd();
        azdVar.msg_id = xa7Var.j1();
        azdVar.peer = gj7.w1(i).n1(xa7.E0(xa7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, nqh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(z ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        cke.x(this, mutate, aje.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        ie0Var.setAlpha(0.0f);
        huaVar.setAlpha(0.0f);
        cic cicVar = xa7Var.k.from_id;
        ConnectionsManager.getInstance(i).sendRequest(azdVar, new yh(this, cicVar != null ? cicVar.user_id : 0L, i, tubVar));
        int v0 = aje.v0(null, aje.C5, false);
        this.w = v0;
        setBackground(aje.W(v0, 6, 0));
        setEnabled(false);
    }

    public final kf9 a() {
        qje qjeVar = this.s;
        if (qjeVar != null) {
            return qjeVar;
        }
        qje qjeVar2 = new qje(getContext(), null, (byte) 9);
        this.s = qjeVar2;
        getContext();
        qjeVar2.setLayoutManager(new tb6());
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
        hua huaVar = this.e;
        huaVar.setRightPadding(M);
        ie0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            huaVar.l(hx2.p((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            huaVar.l(ki6.M0(2131747693, null), false);
        } else {
            huaVar.l(ki6.G(arrayList2.size(), this.h ? "MessagePlayed" : "MessageSeen", new Object[0]), false);
        }
        huaVar.animate().alpha(1.0f).setDuration(220L).start();
        ie0Var.animate().alpha(1.0f).setDuration(220L).start();
        kp4 kp4Var = this.n;
        kp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new vl4(kp4Var)).start();
        qje qjeVar = this.s;
        if (qjeVar != null) {
            qjeVar.getAdapter();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.r = true;
        kp4 kp4Var = this.n;
        boolean z = kp4Var.getVisibility() == 0;
        hua huaVar = this.e;
        huaVar.setVisibility(8);
        if (z) {
            kp4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            kp4Var.getLayoutParams().width = getMeasuredWidth();
            kp4Var.setVisibility(0);
        }
        huaVar.setVisibility(0);
        huaVar.getLayoutParams().width = getMeasuredWidth() - nm.M(40.0f);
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

    @Override // tie
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                aje.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
