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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uv8 extends FrameLayout implements fq7 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final e61 K;
    public ArrayList L;
    public boolean M;
    public final cfa a;
    public final int b;
    public final ave c;
    public boolean d;
    public eva e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public uv8(cfa cfaVar, int i, ave aveVar) {
        super(cfaVar.getContext());
        this.n = pm.q.y;
        Context context = cfaVar.getContext();
        this.a = cfaVar;
        this.b = i;
        this.c = aveVar;
        za zaVar = new za(context, i, new uk8(this, (byte) 6), new nv8(this), new nv8(this), aveVar, cfaVar);
        this.f = zaVar;
        zaVar.j3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, f2i.e(-1, -1, jq7.D1));
        h();
        zaVar.l(new tj1(this, cfaVar, (byte) 9));
        rv8 rv8Var = new rv8(cfaVar);
        rv8Var.m = false;
        rv8Var.C = false;
        rv8Var.o(q33.h);
        rv8Var.n(350L);
        zaVar.setItemAnimator(rv8Var);
        new zv5(new xg4(this, cfaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (cfaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.H = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.H, f2i.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.I = textView;
            textView.setTextSize(1, 20.0f);
            this.I.setTypeface(pm.o());
            fwe.X(this.I, eve.A6, aveVar);
            this.I.setText(md6.M0(2131750123, null));
            this.H.addView(this.I, f2i.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.J = textView2;
            textView2.setTextSize(1, 14.0f);
            fwe.X(this.J, eve.s6, aveVar);
            this.J.setText(md6.M0(2131750124, null));
            this.H.addView(this.J, f2i.t(-2, -2, 1, 0, 10, 0, 0));
            e61 e61Var = new e61(aveVar, getContext(), true);
            this.K = e61Var;
            e61Var.i(md6.M0(2131750125, null), false, true);
            this.H.addView(this.K, f2i.t(jq7.d3, 44, 1, 0, 19, 0, 12));
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: mv8
                public final /* synthetic */ uv8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    uv8 uv8Var = this.b;
                    switch (b2) {
                        case 0:
                            eva evaVar = uv8Var.e;
                            if (evaVar != null) {
                                if (!evaVar.e || evaVar.g != 783) {
                                    evaVar.g = 783;
                                    evaVar.e = true;
                                    evaVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            uv8Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, f2i.d(-1, -1.0f, jq7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            zaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.H;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(cfaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, f2i.e(-2, -2, 17));
        vf0 vf0Var = new vf0(getContext());
        vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(120.0f), pm.M(120.0f)));
        this.s.addView(vf0Var, f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(pm.o());
        fwe.X(this.w, eve.A6, aveVar);
        this.w.setText(md6.M0(2131746200, null));
        this.s.addView(this.w, f2i.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = eve.xi;
        fwe.X(textView5, i2, aveVar);
        this.x.setText(md6.M0(2131746201, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: mv8
            public final /* synthetic */ uv8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                uv8 uv8Var = this.b;
                switch (b2) {
                    case 0:
                        eva evaVar = uv8Var.e;
                        if (evaVar != null) {
                            if (!evaVar.e || evaVar.g != 783) {
                                evaVar.g = 783;
                                evaVar.e = true;
                                evaVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        uv8Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(pm.M(10.0f), pm.M(4.0f), pm.M(10.0f), pm.M(4.0f));
        fwe.R(this.x, eve.W(eve.q1(0.1f, eve.u0(i2, aveVar)), 4, 4), null, fwe.K(0.1f, i2), aveVar);
        bai.a(this.x);
        this.s.addView(this.x, f2i.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, f2i.e(-1, -1, jq7.D1));
        zaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        za zaVar;
        if (this.h != z) {
            this.h = z;
            if (z) {
                eva evaVar = this.e;
                this.L = evaVar != null ? new ArrayList(evaVar.l) : null;
            }
            cfa cfaVar = this.a;
            boolean h = cfaVar.h();
            yga ygaVar = cfaVar.e0;
            ygaVar.setReorderSaveShown(h);
            ygaVar.M1(true);
            ygaVar.X0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof b05) {
                    ((b05) childAt).e(z, true);
                }
                i++;
            }
            jgf jgfVar = zaVar.j3;
            if (jgfVar != null) {
                jgfVar.T();
            }
        }
    }

    public final void b() {
        aw8 aw8Var;
        if (this.h) {
            eva evaVar = this.e;
            if (evaVar != null && evaVar.l(this.L)) {
                eva evaVar2 = this.e;
                ArrayList arrayList = this.L;
                ArrayList arrayList2 = evaVar2.l;
                evaVar2.q = null;
                if (arrayList != null) {
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        btc btcVar = (btc) obj;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList3.size()) {
                                break;
                            }
                            if (nva.h(btcVar, (btc) arrayList3.get(i2))) {
                                arrayList4.add((btc) arrayList3.remove(i2));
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
                cfa cfaVar = this.a;
                if (z) {
                    cfaVar.e.o(this.e.d);
                    cfaVar.f(true);
                }
                e eVar = cfaVar.a;
                if ((eVar instanceof ProfileActivity) && (aw8Var = ((ProfileActivity) eVar).z0) != null) {
                    aw8Var.c();
                }
                jgf jgfVar = this.f.j3;
                if (jgfVar != null) {
                    jgfVar.O(true);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            za zaVar = this.f;
            if (zaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                    if (!(zaVar.getChildAt(i3) instanceof fl4)) {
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
            eva evaVar = this.e;
            if (evaVar != null) {
                ArrayList arrayList = this.L;
                evaVar.q = null;
                if (arrayList == null || evaVar.l(arrayList)) {
                    evaVar.q();
                }
            }
            this.L = null;
            setReordering(false);
        }
    }

    public final void g(boolean z) {
        jgf jgfVar;
        za zaVar = this.f;
        if (zaVar == null || (jgfVar = zaVar.j3) == null) {
            return;
        }
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        jgfVar.O(z);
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
            if (childAt instanceof b05) {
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
        cfa cfaVar = this.a;
        setClipChildren(cfaVar.Q == 0);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -cfaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-cfaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -cfaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(pm.M(9.0f), cfaVar.Q + cfaVar.P, pm.M(9.0f), pm.M(86.0f) + cfaVar.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.b).b(this, jq7.M3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.b).n(this, jq7.M3);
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
        float l = Utilities.l(pm.B1(i, pm.M(150.0f), pm.M(220.0f)));
        float V1 = pm.V1(0.6f, 1.0f, l);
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
