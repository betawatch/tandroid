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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kb9 extends FrameLayout implements a38 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final z71 K;
    public ArrayList L;
    public boolean M;
    public final uya a;
    public final int b;
    public final krd c;
    public boolean d;
    public jgb e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public kb9(uya uyaVar, int i, krd krdVar) {
        super(uyaVar.getContext());
        this.n = an.q.y;
        Context context = uyaVar.getContext();
        this.a = uyaVar;
        this.b = i;
        this.c = krdVar;
        za zaVar = new za(context, i, new hz8(this, (byte) 6), new db9(this), new db9(this), krdVar, uyaVar);
        this.f = zaVar;
        zaVar.j3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, tzg.e(-1, -1, e38.D1));
        h();
        zaVar.l(new cm1(this, uyaVar, (byte) 8));
        gb9 gb9Var = new gb9(uyaVar);
        gb9Var.m = false;
        gb9Var.C = false;
        gb9Var.o(d93.h);
        gb9Var.n(350L);
        zaVar.setItemAnimator(gb9Var);
        new e76(new hb9(this, uyaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (uyaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.H = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.H, tzg.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.I = textView;
            textView.setTextSize(1, 20.0f);
            this.I.setTypeface(an.o());
            qsd.X(this.I, ord.A6, krdVar);
            this.I.setText(qo6.M0(2131750123, null));
            this.H.addView(this.I, tzg.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.J = textView2;
            textView2.setTextSize(1, 14.0f);
            qsd.X(this.J, ord.s6, krdVar);
            this.J.setText(qo6.M0(2131750124, null));
            this.H.addView(this.J, tzg.t(-2, -2, 1, 0, 10, 0, 0));
            z71 z71Var = new z71(krdVar, getContext(), true);
            this.K = z71Var;
            z71Var.i(qo6.M0(2131750125, null), false, true);
            this.H.addView(this.K, tzg.t(e38.d3, 44, 1, 0, 19, 0, 12));
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: cb9
                public final /* synthetic */ kb9 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    kb9 kb9Var = this.b;
                    switch (b2) {
                        case 0:
                            jgb jgbVar = kb9Var.e;
                            if (jgbVar != null) {
                                if (!jgbVar.e || jgbVar.g != 783) {
                                    jgbVar.g = 783;
                                    jgbVar.e = true;
                                    jgbVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            kb9Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, tzg.d(-1, -1.0f, e38.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.H;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(uyaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, tzg.e(-2, -2, 17));
        vg0 vg0Var = new vg0(getContext());
        vg0Var.setImageDrawable(new qj9(R.raw.utyan_empty, an.M(120.0f), an.M(120.0f)));
        this.s.addView(vg0Var, tzg.t(e38.E1, e38.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(an.o());
        qsd.X(this.w, ord.A6, krdVar);
        this.w.setText(qo6.M0(2131746233, null));
        this.s.addView(this.w, tzg.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = ord.xi;
        qsd.X(textView5, i2, krdVar);
        this.x.setText(qo6.M0(2131746234, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: cb9
            public final /* synthetic */ kb9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                kb9 kb9Var = this.b;
                switch (b2) {
                    case 0:
                        jgb jgbVar = kb9Var.e;
                        if (jgbVar != null) {
                            if (!jgbVar.e || jgbVar.g != 783) {
                                jgbVar.g = 783;
                                jgbVar.e = true;
                                jgbVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        kb9Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(an.M(10.0f), an.M(4.0f), an.M(10.0f), an.M(4.0f));
        qsd.R(this.x, ord.W(ord.q1(0.1f, ord.u0(i2, krdVar)), 4, 4), null, qsd.K(0.1f, i2), krdVar);
        m6h.a(this.x);
        this.s.addView(this.x, tzg.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, tzg.e(-1, -1, e38.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                jgb jgbVar = this.e;
                this.L = jgbVar != null ? new ArrayList(jgbVar.l) : null;
            }
            uya uyaVar = this.a;
            boolean h = uyaVar.h();
            s1b s1bVar = uyaVar.e0;
            s1bVar.setReorderSaveShown(h);
            s1bVar.L1(true);
            s1bVar.W0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof r85) {
                    ((r85) childAt).e(z, true);
                }
                i++;
            }
            wde wdeVar = zaVar.j3;
            if (wdeVar != null) {
                wdeVar.T();
            }
        }
    }

    public final void b() {
        rb9 rb9Var;
        if (this.h) {
            jgb jgbVar = this.e;
            if (jgbVar != null && jgbVar.l(this.L)) {
                jgb jgbVar2 = this.e;
                ArrayList arrayList = this.L;
                ArrayList arrayList2 = jgbVar2.l;
                jgbVar2.q = null;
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
                            if (sgb.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
                uya uyaVar = this.a;
                if (z) {
                    uyaVar.e.o(this.e.d);
                    uyaVar.f(true);
                }
                e eVar = uyaVar.a;
                if ((eVar instanceof ProfileActivity) && (rb9Var = ((ProfileActivity) eVar).z0) != null) {
                    rb9Var.c();
                }
                wde wdeVar = this.f.j3;
                if (wdeVar != null) {
                    wdeVar.O(true);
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof it4)) {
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
            jgb jgbVar = this.e;
            if (jgbVar != null) {
                ArrayList arrayList = this.L;
                jgbVar.q = null;
                if (arrayList == null || jgbVar.l(arrayList)) {
                    jgbVar.q();
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        wde wdeVar;
        za zaVar = this.f;
        if (zaVar == null || (wdeVar = zaVar.j3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        wdeVar.O(z);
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
            if (childAt instanceof r85) {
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
        uya uyaVar = this.a;
        setClipChildren(uyaVar.Q == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -uyaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-uyaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -uyaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(an.M(9.0f), uyaVar.Q + uyaVar.P, an.M(9.0f), an.M(86.0f) + uyaVar.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.b).b(this, e38.M3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.b).n(this, e38.M3);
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
