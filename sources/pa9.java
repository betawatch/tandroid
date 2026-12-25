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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pa9 extends FrameLayout implements r28 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final d81 K;
    public ArrayList L;
    public boolean M;
    public final dya a;
    public final int b;
    public final z6c c;
    public boolean d;
    public qfb e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public pa9(dya dyaVar, int i, z6c z6cVar) {
        super(dyaVar.getContext());
        this.n = cn.q.y;
        Context context = dyaVar.getContext();
        this.a = dyaVar;
        this.b = i;
        this.c = z6cVar;
        za zaVar = new za(context, i, new my8(this, (byte) 6), new ia9(this), new ia9(this), z6cVar, dyaVar);
        this.f = zaVar;
        zaVar.j3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, eff.e(-1, -1, v28.D1));
        h();
        zaVar.l(new gm1(this, dyaVar, (byte) 8));
        la9 la9Var = new la9(dyaVar);
        la9Var.m = false;
        la9Var.C = false;
        la9Var.o(k93.h);
        la9Var.n(350L);
        zaVar.setItemAnimator(la9Var);
        new j76(new ma9(this, dyaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (dyaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.H = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.H, eff.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.I = textView;
            textView.setTextSize(1, 20.0f);
            this.I.setTypeface(cn.o());
            f8c.X(this.I, d7c.A6, z6cVar);
            this.I.setText(uo6.M0(2131750123, null));
            this.H.addView(this.I, eff.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.J = textView2;
            textView2.setTextSize(1, 14.0f);
            f8c.X(this.J, d7c.s6, z6cVar);
            this.J.setText(uo6.M0(2131750124, null));
            this.H.addView(this.J, eff.t(-2, -2, 1, 0, 10, 0, 0));
            d81 d81Var = new d81(z6cVar, getContext(), true);
            this.K = d81Var;
            d81Var.i(uo6.M0(2131750125, null), false, true);
            this.H.addView(this.K, eff.t(v28.d3, 44, 1, 0, 19, 0, 12));
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: ha9
                public final /* synthetic */ pa9 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    pa9 pa9Var = this.b;
                    switch (b2) {
                        case 0:
                            qfb qfbVar = pa9Var.e;
                            if (qfbVar != null) {
                                if (!qfbVar.e || qfbVar.g != 783) {
                                    qfbVar.g = 783;
                                    qfbVar.e = true;
                                    qfbVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            pa9Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, eff.d(-1, -1.0f, v28.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.H;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(dyaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, eff.e(-2, -2, 17));
        yg0 yg0Var = new yg0(getContext());
        yg0Var.setImageDrawable(new vi9(R.raw.utyan_empty, cn.M(120.0f), cn.M(120.0f)));
        this.s.addView(yg0Var, eff.t(v28.E1, v28.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(cn.o());
        f8c.X(this.w, d7c.A6, z6cVar);
        this.w.setText(uo6.M0(2131746233, null));
        this.s.addView(this.w, eff.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = d7c.xi;
        f8c.X(textView5, i2, z6cVar);
        this.x.setText(uo6.M0(2131746234, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: ha9
            public final /* synthetic */ pa9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                pa9 pa9Var = this.b;
                switch (b2) {
                    case 0:
                        qfb qfbVar = pa9Var.e;
                        if (qfbVar != null) {
                            if (!qfbVar.e || qfbVar.g != 783) {
                                qfbVar.g = 783;
                                qfbVar.e = true;
                                qfbVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        pa9Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(cn.M(10.0f), cn.M(4.0f), cn.M(10.0f), cn.M(4.0f));
        f8c.R(this.x, d7c.W(d7c.q1(0.1f, d7c.u0(i2, z6cVar)), 4, 4), null, f8c.K(0.1f, i2), z6cVar);
        slf.a(this.x);
        this.s.addView(this.x, eff.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, eff.e(-1, -1, v28.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                qfb qfbVar = this.e;
                this.L = qfbVar != null ? new ArrayList(qfbVar.l) : null;
            }
            dya dyaVar = this.a;
            boolean h = dyaVar.h();
            a1b a1bVar = dyaVar.e0;
            a1bVar.setReorderSaveShown(h);
            a1bVar.L1(true);
            a1bVar.W0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof u85) {
                    ((u85) childAt).e(z, true);
                }
                i++;
            }
            jtc jtcVar = zaVar.j3;
            if (jtcVar != null) {
                jtcVar.T();
            }
        }
    }

    public final void b() {
        wa9 wa9Var;
        if (this.h) {
            qfb qfbVar = this.e;
            if (qfbVar != null && qfbVar.l(this.L)) {
                qfb qfbVar2 = this.e;
                ArrayList arrayList = this.L;
                ArrayList arrayList2 = qfbVar2.l;
                qfbVar2.q = null;
                if (arrayList != null) {
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList3.size()) {
                                break;
                            }
                            if (zfb.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
                                arrayList4.add((TL_stars.SavedStarGift) arrayList3.remove(i2));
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
                dya dyaVar = this.a;
                if (z) {
                    dyaVar.e.o(this.e.d);
                    dyaVar.f(true);
                }
                e eVar = dyaVar.a;
                if ((eVar instanceof ProfileActivity) && (wa9Var = ((ProfileActivity) eVar).z0) != null) {
                    wa9Var.c();
                }
                jtc jtcVar = this.f.j3;
                if (jtcVar != null) {
                    jtcVar.O(true);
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof nt4)) {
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
            qfb qfbVar = this.e;
            if (qfbVar != null) {
                ArrayList arrayList = this.L;
                qfbVar.q = null;
                if (arrayList == null || qfbVar.l(arrayList)) {
                    qfbVar.q();
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        jtc jtcVar;
        za zaVar = this.f;
        if (zaVar == null || (jtcVar = zaVar.j3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        jtcVar.O(z);
        if (canScrollVertically) {
            return;
        }
        zaVar.B0(0);
    }

    public float getTabsHeight() {
        za zaVar = this.f;
        float y = zaVar.getY();
        for (int i = 0; i < zaVar.getChildCount(); i++) {
            View childAt = zaVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (childAt instanceof u85) {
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
        dya dyaVar = this.a;
        setClipChildren(dyaVar.Q == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -dyaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-dyaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -dyaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(cn.M(9.0f), dyaVar.Q + dyaVar.P, cn.M(9.0f), cn.M(86.0f) + dyaVar.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.b).b(this, v28.M3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.b).n(this, v28.M3);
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
        za zaVar = this.f;
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        zaVar.j3.O(true);
        if (!canScrollVertically) {
            zaVar.B0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(cn.B1(i, cn.M(150.0f), cn.M(220.0f)));
        float V1 = cn.V1(0.6f, 1.0f, l);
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
