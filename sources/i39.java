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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i39 extends FrameLayout implements qv7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final o61 H;
    public ArrayList I;
    public boolean J;
    public final opa a;
    public final int b;
    public final cyb c;
    public boolean d;
    public x6b e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public i39(opa opaVar, int i, cyb cybVar) {
        super(opaVar.getContext());
        this.n = bm.q.y;
        Context context = opaVar.getContext();
        this.a = opaVar;
        this.b = i;
        this.c = cybVar;
        za zaVar = new za(context, i, new ir8(this, (byte) 6), new b39(this), new b39(this), cybVar, opaVar);
        this.f = zaVar;
        zaVar.h3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, l3f.e(-1, -1, uv7.D1));
        h();
        zaVar.k(new ok1(this, opaVar, (byte) 8));
        e39 e39Var = new e39(opaVar);
        e39Var.m = false;
        e39Var.C = false;
        e39Var.o(f73.h);
        e39Var.n(350L);
        zaVar.setItemAnimator(e39Var);
        new b16(new f39(this, opaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (opaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.E = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.E, l3f.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.F = textView;
            textView.setTextSize(1, 20.0f);
            this.F.setTypeface(bm.o());
            izb.X(this.F, gyb.A6, cybVar);
            this.F.setText(ki6.M0(2131750194, null));
            this.E.addView(this.F, l3f.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.G = textView2;
            textView2.setTextSize(1, 14.0f);
            izb.X(this.G, gyb.s6, cybVar);
            this.G.setText(ki6.M0(2131750195, null));
            this.E.addView(this.G, l3f.t(-2, -2, 1, 0, 10, 0, 0));
            o61 o61Var = new o61(cybVar, getContext(), true);
            this.H = o61Var;
            o61Var.i(ki6.M0(2131750196, null), false, true);
            this.E.addView(this.H, l3f.t(uv7.d3, 44, 1, 0, 19, 0, 12));
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: a39
                public final /* synthetic */ i39 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    i39 i39Var = this.b;
                    switch (b2) {
                        case 0:
                            x6b x6bVar = i39Var.e;
                            if (x6bVar != null) {
                                if (!x6bVar.e || x6bVar.g != 783) {
                                    x6bVar.g = 783;
                                    x6bVar.e = true;
                                    x6bVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            i39Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, l3f.d(-1, -1.0f, uv7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(opaVar.e.h() ? (byte) 0 : (byte) 8);
                return;
            }
            return;
        }
        this.y = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.E = null;
        this.r = new FrameLayout(getContext());
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        this.s = linearLayout3;
        linearLayout3.setOrientation(1);
        this.r.addView(this.s, l3f.e(-2, -2, 17));
        mf0 mf0Var = new mf0(getContext());
        mf0Var.setImageDrawable(new gb9(R.raw.utyan_empty, bm.M(120.0f), bm.M(120.0f)));
        this.s.addView(mf0Var, l3f.t(uv7.E1, uv7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(bm.o());
        izb.X(this.w, gyb.A6, cybVar);
        this.w.setText(ki6.M0(2131746311, null));
        this.s.addView(this.w, l3f.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = gyb.xi;
        izb.X(textView5, i2, cybVar);
        this.x.setText(ki6.M0(2131746312, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: a39
            public final /* synthetic */ i39 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                i39 i39Var = this.b;
                switch (b2) {
                    case 0:
                        x6b x6bVar = i39Var.e;
                        if (x6bVar != null) {
                            if (!x6bVar.e || x6bVar.g != 783) {
                                x6bVar.g = 783;
                                x6bVar.e = true;
                                x6bVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        i39Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
        izb.R(this.x, gyb.V(gyb.p1(0.1f, gyb.u0(i2, cybVar)), 4, 4), null, izb.K(0.1f, i2), cybVar);
        v9f.a(this.x);
        this.s.addView(this.x, l3f.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, l3f.e(-1, -1, uv7.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                x6b x6bVar = this.e;
                this.I = x6bVar != null ? new ArrayList(x6bVar.l) : null;
            }
            opa opaVar = this.a;
            boolean h = opaVar.h();
            tsa tsaVar = opaVar.b0;
            tsaVar.setReorderSaveShown(h);
            tsaVar.L1(true);
            tsaVar.U0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof m35) {
                    ((m35) childAt).e(z, true);
                }
                i++;
            }
            vjc vjcVar = zaVar.h3;
            if (vjcVar != null) {
                vjcVar.T();
            }
        }
    }

    public final void b() {
        o39 o39Var;
        if (this.h) {
            x6b x6bVar = this.e;
            if (x6bVar != null && x6bVar.l(this.I)) {
                x6b x6bVar2 = this.e;
                ArrayList arrayList = this.I;
                ArrayList arrayList2 = x6bVar2.l;
                x6bVar2.q = null;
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
                            if (g7b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
                opa opaVar = this.a;
                if (z) {
                    opaVar.e.o(this.e.d);
                    opaVar.f(true);
                }
                e eVar = opaVar.a;
                if ((eVar instanceof ProfileActivity) && (o39Var = ((ProfileActivity) eVar).w0) != null) {
                    o39Var.c();
                }
                vjc vjcVar = this.f.h3;
                if (vjcVar != null) {
                    vjcVar.O(true);
                }
            }
            this.I = null;
            setReordering(false);
        }
    }

    public final /* synthetic */ void c() {
        setReordering(true);
    }

    public final /* synthetic */ void d() {
        setReordering(true);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof ro4)) {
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
            x6b x6bVar = this.e;
            if (x6bVar != null) {
                ArrayList arrayList = this.I;
                x6bVar.q = null;
                if (arrayList == null || x6bVar.l(arrayList)) {
                    x6bVar.q();
                }
            }
            this.I = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        vjc vjcVar;
        za zaVar = this.f;
        if (zaVar == null || (vjcVar = zaVar.h3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        vjcVar.O(z);
        if (canScrollVertically) {
            return;
        }
        zaVar.A0(0);
    }

    public float getTabsHeight() {
        za zaVar = this.f;
        float y = zaVar.getY();
        for (int i = 0; i < zaVar.getChildCount(); i++) {
            View childAt = zaVar.getChildAt(i);
            int T = RecyclerView.T(childAt);
            if (childAt instanceof m35) {
                if (T == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (T == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        opa opaVar = this.a;
        setClipChildren(opaVar.N == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -opaVar.N;
        if (i != i2 || marginLayoutParams.bottomMargin != (-opaVar.O)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -opaVar.O;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(bm.M(9.0f), opaVar.N + opaVar.M, bm.M(9.0f), bm.M(86.0f) + opaVar.O);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.b).b(this, uv7.J3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.b).n(this, uv7.J3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        za zaVar = this.f;
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        zaVar.h3.O(true);
        if (!canScrollVertically) {
            zaVar.A0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(bm.A1(i, bm.M(150.0f), bm.M(220.0f)));
        float U1 = bm.U1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(U1);
            this.s.setScaleY(U1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(U1);
            this.E.setScaleY(U1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
