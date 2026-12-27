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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class la9 extends FrameLayout implements m28 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final y71 K;
    public ArrayList L;
    public boolean M;
    public final vxa a;
    public final int b;
    public final bqd c;
    public boolean d;
    public kfb e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public la9(vxa vxaVar, int i, bqd bqdVar) {
        super(vxaVar.getContext());
        this.n = an.q.y;
        Context context = vxaVar.getContext();
        this.a = vxaVar;
        this.b = i;
        this.c = bqdVar;
        za zaVar = new za(context, i, new hy8(this, (byte) 6), new ea9(this), new ea9(this), bqdVar, vxaVar);
        this.f = zaVar;
        zaVar.j3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, hyg.e(-1, -1, q28.D1));
        h();
        zaVar.l(new bm1(this, vxaVar, (byte) 8));
        ha9 ha9Var = new ha9(vxaVar);
        ha9Var.m = false;
        ha9Var.C = false;
        ha9Var.o(c93.h);
        ha9Var.n(350L);
        zaVar.setItemAnimator(ha9Var);
        new c76(new ia9(this, vxaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (vxaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.H = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.H, hyg.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.I = textView;
            textView.setTextSize(1, 20.0f);
            this.I.setTypeface(an.o());
            hrd.X(this.I, fqd.A6, bqdVar);
            this.I.setText(oo6.M0(2131750123, null));
            this.H.addView(this.I, hyg.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.J = textView2;
            textView2.setTextSize(1, 14.0f);
            hrd.X(this.J, fqd.s6, bqdVar);
            this.J.setText(oo6.M0(2131750124, null));
            this.H.addView(this.J, hyg.t(-2, -2, 1, 0, 10, 0, 0));
            y71 y71Var = new y71(bqdVar, getContext(), true);
            this.K = y71Var;
            y71Var.i(oo6.M0(2131750125, null), false, true);
            this.H.addView(this.K, hyg.t(q28.d3, 44, 1, 0, 19, 0, 12));
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: da9
                public final /* synthetic */ la9 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    la9 la9Var = this.b;
                    switch (b2) {
                        case 0:
                            kfb kfbVar = la9Var.e;
                            if (kfbVar != null) {
                                if (!kfbVar.e || kfbVar.g != 783) {
                                    kfbVar.g = 783;
                                    kfbVar.e = true;
                                    kfbVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            la9Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, hyg.d(-1, -1.0f, q28.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.H;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(vxaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, hyg.e(-2, -2, 17));
        vg0 vg0Var = new vg0(getContext());
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(120.0f), an.M(120.0f)));
        this.s.addView(vg0Var, hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(an.o());
        hrd.X(this.w, fqd.A6, bqdVar);
        this.w.setText(oo6.M0(2131746233, null));
        this.s.addView(this.w, hyg.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = fqd.xi;
        hrd.X(textView5, i2, bqdVar);
        this.x.setText(oo6.M0(2131746234, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: da9
            public final /* synthetic */ la9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                la9 la9Var = this.b;
                switch (b2) {
                    case 0:
                        kfb kfbVar = la9Var.e;
                        if (kfbVar != null) {
                            if (!kfbVar.e || kfbVar.g != 783) {
                                kfbVar.g = 783;
                                kfbVar.e = true;
                                kfbVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        la9Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(an.M(10.0f), an.M(4.0f), an.M(10.0f), an.M(4.0f));
        hrd.R(this.x, fqd.W(fqd.q1(0.1f, fqd.u0(i2, bqdVar)), 4, 4), null, hrd.K(0.1f, i2), bqdVar);
        y4h.a(this.x);
        this.s.addView(this.x, hyg.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, hyg.e(-1, -1, q28.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                kfb kfbVar = this.e;
                this.L = kfbVar != null ? new ArrayList(kfbVar.l) : null;
            }
            vxa vxaVar = this.a;
            boolean h = vxaVar.h();
            t0b t0bVar = vxaVar.e0;
            t0bVar.setReorderSaveShown(h);
            t0bVar.L1(true);
            t0bVar.W0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof q85) {
                    ((q85) childAt).e(z, true);
                }
                i++;
            }
            kce kceVar = zaVar.j3;
            if (kceVar != null) {
                kceVar.T();
            }
        }
    }

    public final void b() {
        sa9 sa9Var;
        if (this.h) {
            kfb kfbVar = this.e;
            if (kfbVar != null && kfbVar.l(this.L)) {
                kfb kfbVar2 = this.e;
                ArrayList arrayList = this.L;
                ArrayList arrayList2 = kfbVar2.l;
                kfbVar2.q = null;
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
                            if (tfb.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
                vxa vxaVar = this.a;
                if (z) {
                    vxaVar.e.o(this.e.d);
                    vxaVar.f(true);
                }
                e eVar = vxaVar.a;
                if ((eVar instanceof ProfileActivity) && (sa9Var = ((ProfileActivity) eVar).z0) != null) {
                    sa9Var.c();
                }
                kce kceVar = this.f.j3;
                if (kceVar != null) {
                    kceVar.O(true);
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof ht4)) {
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
            kfb kfbVar = this.e;
            if (kfbVar != null) {
                ArrayList arrayList = this.L;
                kfbVar.q = null;
                if (arrayList == null || kfbVar.l(arrayList)) {
                    kfbVar.q();
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        kce kceVar;
        za zaVar = this.f;
        if (zaVar == null || (kceVar = zaVar.j3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        kceVar.O(z);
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
            if (childAt instanceof q85) {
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
        vxa vxaVar = this.a;
        setClipChildren(vxaVar.Q == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -vxaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-vxaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -vxaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(an.M(9.0f), vxaVar.Q + vxaVar.P, an.M(9.0f), an.M(86.0f) + vxaVar.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.b).b(this, q28.M3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.b).n(this, q28.M3);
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
        float l = Utilities.l(an.B1(i, an.M(150.0f), an.M(220.0f)));
        float V1 = an.V1(0.6f, 1.0f, l);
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
