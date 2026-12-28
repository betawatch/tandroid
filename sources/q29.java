// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q29 extends FrameLayout implements uv7 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final v61 K;
    public ArrayList L;
    public boolean M;
    public final loa a;
    public final int b;
    public final wie c;
    public boolean d;
    public f5b e;
    public final xa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public q29(loa loaVar, int i, wie wieVar) {
        super(loaVar.getContext());
        this.n = nm.q.y;
        Context context = loaVar.getContext();
        this.a = loaVar;
        this.b = i;
        this.c = wieVar;
        xa xaVar = new xa(context, i, new xq8(this, (byte) 6), new k29(this), new k29(this), wieVar, loaVar);
        this.f = xaVar;
        xaVar.j3.r = false;
        xaVar.setSelectorType(9);
        xaVar.setSelectorDrawableColor(0);
        xaVar.setClipToPadding(false);
        xaVar.setClipChildren(false);
        addView(xaVar, nqh.e(-1, -1, yv7.D1));
        h();
        xaVar.l(new rk1(this, loaVar, (byte) 9));
        n29 n29Var = new n29(loaVar);
        n29Var.m = false;
        n29Var.C = false;
        n29Var.o(h63.h);
        n29Var.n(350L);
        xaVar.setItemAnimator(n29Var);
        new m16(new al4(this, loaVar)).h(xaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (loaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.H = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.H, nqh.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.I = textView;
            textView.setTextSize(1, 20.0f);
            this.I.setTypeface(nm.o());
            cke.X(this.I, aje.A6, wieVar);
            this.I.setText(ki6.M0(2131750123, null));
            this.H.addView(this.I, nqh.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.J = textView2;
            textView2.setTextSize(1, 14.0f);
            cke.X(this.J, aje.s6, wieVar);
            this.J.setText(ki6.M0(2131750124, null));
            this.H.addView(this.J, nqh.t(-2, -2, 1, 0, 10, 0, 0));
            v61 v61Var = new v61(wieVar, getContext(), true);
            this.K = v61Var;
            v61Var.i(ki6.M0(2131750125, null), false, true);
            this.H.addView(this.K, nqh.t(yv7.d3, 44, 1, 0, 19, 0, 12));
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: j29
                public final /* synthetic */ q29 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    q29 q29Var = this.b;
                    switch (b2) {
                        case 0:
                            f5b f5bVar = q29Var.e;
                            if (f5bVar != null) {
                                if (!f5bVar.e || f5bVar.g != 783) {
                                    f5bVar.g = 783;
                                    f5bVar.e = true;
                                    f5bVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            q29Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, nqh.d(-1, -1.0f, yv7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            xaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.H;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(loaVar.e.h() ? (byte) 0 : (byte) 8);
                return;
            }
            return;
        }
        this.y = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.H = null;
        this.r = new FrameLayout(getContext());
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        this.s = linearLayout3;
        linearLayout3.setOrientation(1);
        this.r.addView(this.s, nqh.e(-2, -2, 17));
        cg0 cg0Var = new cg0(getContext());
        cg0Var.setImageDrawable(new pa9(R.raw.utyan_empty, nm.M(120.0f), nm.M(120.0f)));
        this.s.addView(cg0Var, nqh.t(yv7.E1, yv7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(nm.o());
        cke.X(this.w, aje.A6, wieVar);
        this.w.setText(ki6.M0(2131746233, null));
        this.s.addView(this.w, nqh.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = aje.xi;
        cke.X(textView5, i2, wieVar);
        this.x.setText(ki6.M0(2131746234, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: j29
            public final /* synthetic */ q29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                q29 q29Var = this.b;
                switch (b2) {
                    case 0:
                        f5b f5bVar = q29Var.e;
                        if (f5bVar != null) {
                            if (!f5bVar.e || f5bVar.g != 783) {
                                f5bVar.g = 783;
                                f5bVar.e = true;
                                f5bVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        q29Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(nm.M(10.0f), nm.M(4.0f), nm.M(10.0f), nm.M(4.0f));
        cke.R(this.x, aje.W(aje.q1(0.1f, aje.u0(i2, wieVar)), 4, 4), null, cke.K(0.1f, i2), wieVar);
        cxh.a(this.x);
        this.s.addView(this.x, nqh.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, nqh.e(-1, -1, yv7.D1));
        xaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        xa xaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                f5b f5bVar = this.e;
                this.L = f5bVar != null ? new ArrayList(f5bVar.l) : null;
            }
            loa loaVar = this.a;
            boolean h = loaVar.h();
            uqa uqaVar = loaVar.e0;
            uqaVar.setReorderSaveShown(h);
            uqaVar.M1(true);
            uqaVar.X0();
            int i = 0;
            while (true) {
                xaVar = this.f;
                if (i >= xaVar.getChildCount()) {
                    break;
                }
                View childAt = xaVar.getChildAt(i);
                if (childAt instanceof p45) {
                    ((p45) childAt).e(z, true);
                }
                i++;
            }
            o4f o4fVar = xaVar.j3;
            if (o4fVar != null) {
                o4fVar.T();
            }
        }
    }

    public final void b() {
        w29 w29Var;
        if (this.h) {
            f5b f5bVar = this.e;
            if (f5bVar != null && f5bVar.l(this.L)) {
                f5b f5bVar2 = this.e;
                ArrayList arrayList = this.L;
                ArrayList arrayList2 = f5bVar2.l;
                f5bVar2.q = null;
                if (arrayList != null) {
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dmc dmcVar = (dmc) obj;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList3.size()) {
                                break;
                            }
                            if (o5b.h(dmcVar, (dmc) arrayList3.get(i2))) {
                                arrayList4.add((dmc) arrayList3.remove(i2));
                                break;
                            }
                            i2++;
                        }
                    }
                    arrayList4.addAll(arrayList3);
                    arrayList2.clear();
                    arrayList2.addAll(arrayList4);
                }
                boolean z = this.d;
                loa loaVar = this.a;
                if (z) {
                    loaVar.e.o(this.e.d);
                    loaVar.f(true);
                }
                e eVar = loaVar.a;
                if ((eVar instanceof ProfileActivity) && (w29Var = ((ProfileActivity) eVar).z0) != null) {
                    w29Var.c();
                }
                o4f o4fVar = this.f.j3;
                if (o4fVar != null) {
                    o4fVar.O(true);
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final /* synthetic */ void c() {
        setReordering(true);
    }

    public final /* synthetic */ void d() {
        setReordering(true);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            xa xaVar = this.f;
            if (xaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < xaVar.getChildCount(); i3++) {
                    if (!(xaVar.getChildAt(i3) instanceof kp4)) {
                    }
                }
                return;
            }
            this.e.a();
        }
    }

    public final /* synthetic */ void e() {
        setReordering(true);
    }

    public final void f() {
        if (this.h) {
            f5b f5bVar = this.e;
            if (f5bVar != null) {
                ArrayList arrayList = this.L;
                f5bVar.q = null;
                if (arrayList == null || f5bVar.l(arrayList)) {
                    f5bVar.q();
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        o4f o4fVar;
        xa xaVar = this.f;
        if (xaVar == null || (o4fVar = xaVar.j3) == null) {
            return;
        }
        boolean canScrollVertically = xaVar.canScrollVertically(-1);
        o4fVar.O(z);
        if (canScrollVertically) {
            return;
        }
        xaVar.B0(0);
    }

    public float getTabsHeight() {
        xa xaVar = this.f;
        float y = xaVar.getY();
        for (int i = 0; i < xaVar.getChildCount(); i++) {
            View childAt = xaVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (childAt instanceof p45) {
                if (U == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (U == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        loa loaVar = this.a;
        setClipChildren(loaVar.Q == 0);
        xa xaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -loaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-loaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -loaVar.R;
            xaVar.setLayoutParams(marginLayoutParams);
        }
        xaVar.setPadding(nm.M(9.0f), loaVar.Q + loaVar.P, nm.M(9.0f), nm.M(86.0f) + loaVar.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.b).b(this, yv7.M3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.b).n(this, yv7.M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        xa xaVar = this.f;
        boolean canScrollVertically = xaVar.canScrollVertically(-1);
        xaVar.j3.O(true);
        if (!canScrollVertically) {
            xaVar.B0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(nm.B1(i, nm.M(150.0f), nm.M(220.0f)));
        float V1 = nm.V1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(V1);
            this.s.setScaleY(V1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.H;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.H.setScaleX(V1);
            this.H.setScaleY(V1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
