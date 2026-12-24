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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ob9 extends FrameLayout implements f38 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final f81 K;
    public ArrayList L;
    public boolean M;
    public final dza a;
    public final int b;
    public final h8c c;
    public boolean d;
    public pgb e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public ob9(dza dzaVar, int i, h8c h8cVar) {
        super(dzaVar.getContext());
        this.n = cn.q.y;
        Context context = dzaVar.getContext();
        this.a = dzaVar;
        this.b = i;
        this.c = h8cVar;
        za zaVar = new za(context, i, new mz8(this, (byte) 6), new hb9(this), new hb9(this), h8cVar, dzaVar);
        this.f = zaVar;
        zaVar.j3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, mgf.e(-1, -1, j38.D1));
        h();
        zaVar.l(new im1(this, dzaVar, (byte) 8));
        kb9 kb9Var = new kb9(dzaVar);
        kb9Var.m = false;
        kb9Var.C = false;
        kb9Var.o(m93.h);
        kb9Var.n(350L);
        zaVar.setItemAnimator(kb9Var);
        new m76(new lb9(this, dzaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (dzaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.H = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.H, mgf.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.I = textView;
            textView.setTextSize(1, 20.0f);
            this.I.setTypeface(cn.o());
            n9c.X(this.I, l8c.A6, h8cVar);
            this.I.setText(xo6.M0(2131750124, null));
            this.H.addView(this.I, mgf.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.J = textView2;
            textView2.setTextSize(1, 14.0f);
            n9c.X(this.J, l8c.s6, h8cVar);
            this.J.setText(xo6.M0(2131750125, null));
            this.H.addView(this.J, mgf.t(-2, -2, 1, 0, 10, 0, 0));
            f81 f81Var = new f81(h8cVar, getContext(), true);
            this.K = f81Var;
            f81Var.i(xo6.M0(2131750126, null), false, true);
            this.H.addView(this.K, mgf.t(j38.d3, 44, 1, 0, 19, 0, 12));
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: gb9
                public final /* synthetic */ ob9 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    ob9 ob9Var = this.b;
                    switch (b2) {
                        case 0:
                            pgb pgbVar = ob9Var.e;
                            if (pgbVar != null) {
                                if (!pgbVar.e || pgbVar.g != 783) {
                                    pgbVar.g = 783;
                                    pgbVar.e = true;
                                    pgbVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            ob9Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, mgf.d(-1, -1.0f, j38.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.H;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(dzaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, mgf.e(-2, -2, 17));
        yg0 yg0Var = new yg0(getContext());
        yg0Var.setImageDrawable(new vj9(R.raw.utyan_empty, cn.M(120.0f), cn.M(120.0f)));
        this.s.addView(yg0Var, mgf.t(j38.E1, j38.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(cn.o());
        n9c.X(this.w, l8c.A6, h8cVar);
        this.w.setText(xo6.M0(2131746230, null));
        this.s.addView(this.w, mgf.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = l8c.xi;
        n9c.X(textView5, i2, h8cVar);
        this.x.setText(xo6.M0(2131746231, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: gb9
            public final /* synthetic */ ob9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                ob9 ob9Var = this.b;
                switch (b2) {
                    case 0:
                        pgb pgbVar = ob9Var.e;
                        if (pgbVar != null) {
                            if (!pgbVar.e || pgbVar.g != 783) {
                                pgbVar.g = 783;
                                pgbVar.e = true;
                                pgbVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        ob9Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(cn.M(10.0f), cn.M(4.0f), cn.M(10.0f), cn.M(4.0f));
        n9c.R(this.x, l8c.W(l8c.q1(0.1f, l8c.u0(i2, h8cVar)), 4, 4), null, n9c.K(0.1f, i2), h8cVar);
        anf.a(this.x);
        this.s.addView(this.x, mgf.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, mgf.e(-1, -1, j38.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                pgb pgbVar = this.e;
                this.L = pgbVar != null ? new ArrayList(pgbVar.l) : null;
            }
            dza dzaVar = this.a;
            boolean h = dzaVar.h();
            a2b a2bVar = dzaVar.e0;
            a2bVar.setReorderSaveShown(h);
            a2bVar.L1(true);
            a2bVar.W0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof w85) {
                    ((w85) childAt).e(z, true);
                }
                i++;
            }
            suc sucVar = zaVar.j3;
            if (sucVar != null) {
                sucVar.T();
            }
        }
    }

    public final void b() {
        vb9 vb9Var;
        if (this.h) {
            pgb pgbVar = this.e;
            if (pgbVar != null && pgbVar.l(this.L)) {
                pgb pgbVar2 = this.e;
                ArrayList arrayList = this.L;
                ArrayList arrayList2 = pgbVar2.l;
                pgbVar2.q = null;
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
                            if (ygb.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
                dza dzaVar = this.a;
                if (z) {
                    dzaVar.e.o(this.e.d);
                    dzaVar.f(true);
                }
                e eVar = dzaVar.a;
                if ((eVar instanceof ProfileActivity) && (vb9Var = ((ProfileActivity) eVar).z0) != null) {
                    vb9Var.c();
                }
                suc sucVar = this.f.j3;
                if (sucVar != null) {
                    sucVar.O(true);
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof pt4)) {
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
            pgb pgbVar = this.e;
            if (pgbVar != null) {
                ArrayList arrayList = this.L;
                pgbVar.q = null;
                if (arrayList == null || pgbVar.l(arrayList)) {
                    pgbVar.q();
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        suc sucVar;
        za zaVar = this.f;
        if (zaVar == null || (sucVar = zaVar.j3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        sucVar.O(z);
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
            if (childAt instanceof w85) {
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
        dza dzaVar = this.a;
        setClipChildren(dzaVar.Q == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -dzaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-dzaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -dzaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(cn.M(9.0f), dzaVar.Q + dzaVar.P, cn.M(9.0f), cn.M(86.0f) + dzaVar.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.b).b(this, j38.M3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.b).n(this, j38.M3);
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
