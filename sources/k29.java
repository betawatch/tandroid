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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k29 extends FrameLayout implements zu7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final l61 H;
    public ArrayList I;
    public boolean J;
    public final goa a;
    public final int b;
    public final iwb c;
    public boolean d;
    public j5b e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public k29(goa goaVar, int i, iwb iwbVar) {
        super(goaVar.getContext());
        this.n = bm.q.y;
        Context context = goaVar.getContext();
        this.a = goaVar;
        this.b = i;
        this.c = iwbVar;
        za zaVar = new za(context, i, new mq8(this, (byte) 6), new d29(this), new d29(this), iwbVar, goaVar);
        this.f = zaVar;
        zaVar.h3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, k1f.e(-1, -1, dv7.D1));
        h();
        zaVar.j(new ok1(this, goaVar, (byte) 8));
        g29 g29Var = new g29(goaVar);
        g29Var.m = false;
        g29Var.C = false;
        g29Var.o(t63.h);
        g29Var.n(350L);
        zaVar.setItemAnimator(g29Var);
        new c06(new h29(this, goaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (goaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.E = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.E, k1f.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.F = textView;
            textView.setTextSize(1, 20.0f);
            this.F.setTypeface(bm.o());
            lxb.X(this.F, nwb.G6, iwbVar);
            this.F.setText(kh6.M0(2131750197, null));
            this.E.addView(this.F, k1f.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.G = textView2;
            textView2.setTextSize(1, 14.0f);
            lxb.X(this.G, nwb.y6, iwbVar);
            this.G.setText(kh6.M0(2131750198, null));
            this.E.addView(this.G, k1f.t(-2, -2, 1, 0, 10, 0, 0));
            l61 l61Var = new l61(iwbVar, getContext(), true);
            this.H = l61Var;
            l61Var.i(kh6.M0(2131750199, null), false, true);
            this.E.addView(this.H, k1f.t(dv7.d3, 44, 1, 0, 19, 0, 12));
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: c29
                public final /* synthetic */ k29 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    k29 k29Var = this.b;
                    switch (b2) {
                        case 0:
                            j5b j5bVar = k29Var.e;
                            if (j5bVar != null) {
                                if (!j5bVar.e || j5bVar.g != 783) {
                                    j5bVar.g = 783;
                                    j5bVar.e = true;
                                    j5bVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            k29Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, k1f.d(-1, -1.0f, dv7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(goaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, k1f.e(-2, -2, 17));
        lf0 lf0Var = new lf0(getContext());
        lf0Var.setImageDrawable(new ia9(R.raw.utyan_empty, bm.M(120.0f), bm.M(120.0f)));
        this.s.addView(lf0Var, k1f.t(dv7.E1, dv7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(bm.o());
        lxb.X(this.w, nwb.G6, iwbVar);
        this.w.setText(kh6.M0(2131746335, null));
        this.s.addView(this.w, k1f.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = nwb.Di;
        lxb.X(textView5, i2, iwbVar);
        this.x.setText(kh6.M0(2131746336, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: c29
            public final /* synthetic */ k29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                k29 k29Var = this.b;
                switch (b2) {
                    case 0:
                        j5b j5bVar = k29Var.e;
                        if (j5bVar != null) {
                            if (!j5bVar.e || j5bVar.g != 783) {
                                j5bVar.g = 783;
                                j5bVar.e = true;
                                j5bVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        k29Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
        lxb.R(this.x, nwb.Y(nwb.r1(0.1f, nwb.w0(i2, iwbVar)), 4, 4), null, lxb.K(0.1f, i2), iwbVar);
        w7f.a(this.x);
        this.s.addView(this.x, k1f.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, k1f.e(-1, -1, dv7.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                j5b j5bVar = this.e;
                this.I = j5bVar != null ? new ArrayList(j5bVar.l) : null;
            }
            goa goaVar = this.a;
            boolean h = goaVar.h();
            kra kraVar = goaVar.b0;
            kraVar.setReorderSaveShown(h);
            kraVar.L1(true);
            kraVar.U0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof u25) {
                    ((u25) childAt).e(z, true);
                }
                i++;
            }
            bic bicVar = zaVar.h3;
            if (bicVar != null) {
                bicVar.T();
            }
        }
    }

    public final void b() {
        q29 q29Var;
        if (this.h) {
            j5b j5bVar = this.e;
            if (j5bVar != null && j5bVar.l(this.I)) {
                j5b j5bVar2 = this.e;
                ArrayList arrayList = this.I;
                ArrayList arrayList2 = j5bVar2.l;
                j5bVar2.q = null;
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
                            if (s5b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
                goa goaVar = this.a;
                if (z) {
                    goaVar.e.o(this.e.d);
                    goaVar.f(true);
                }
                e eVar = goaVar.a;
                if ((eVar instanceof ProfileActivity) && (q29Var = ((ProfileActivity) eVar).w0) != null) {
                    q29Var.c();
                }
                bic bicVar = this.f.h3;
                if (bicVar != null) {
                    bicVar.O(true);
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

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof bo4)) {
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
            j5b j5bVar = this.e;
            if (j5bVar != null) {
                ArrayList arrayList = this.I;
                j5bVar.q = null;
                if (arrayList == null || j5bVar.l(arrayList)) {
                    j5bVar.q();
                }
            }
            this.I = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        bic bicVar;
        za zaVar = this.f;
        if (zaVar == null || (bicVar = zaVar.h3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        bicVar.O(z);
        if (canScrollVertically) {
            return;
        }
        zaVar.z0(0);
    }

    public float getTabsHeight() {
        za zaVar = this.f;
        float y = zaVar.getY();
        for (int i = 0; i < zaVar.getChildCount(); i++) {
            View childAt = zaVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof u25) {
                if (S == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (S == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        goa goaVar = this.a;
        setClipChildren(goaVar.N == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -goaVar.N;
        if (i != i2 || marginLayoutParams.bottomMargin != (-goaVar.O)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -goaVar.O;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(bm.M(9.0f), goaVar.N + goaVar.M, bm.M(9.0f), bm.M(86.0f) + goaVar.O);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.b).b(this, dv7.J3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.b).n(this, dv7.J3);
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
            zaVar.z0(0);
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
