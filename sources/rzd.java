// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rzd extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final e2b M;
    public final if9 N;
    public final tjd O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public pn9 a;
    public pn9 b;
    public TextView c;
    public ozd d;
    public qzd e;
    public final ArrayList f;
    public final ArrayList h;
    public l69 n;
    public v94 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public szd y;

    public rzd(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = an.M(64.0f);
        this.M = new e2b((Object) this, (byte) 10);
        this.N = new if9(this, (byte) 25);
        this.O = new tjd((Object) this, (byte) 8);
        this.arguments = dd9.i(i, TeXSymbolParser.TYPE_ATTR);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.j7));
        hashSet.add(Integer.valueOf(fqd.zi));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.U6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.a9));
        hashSet.add(Integer.valueOf(fqd.g9));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = this.arguments.getInt(TeXSymbolParser.TYPE_ATTR, 0);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(oo6.M0(2131748617, null));
        this.actionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 21));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new mzd(this);
        a.setContentDescription(oo6.M0(2131745398, null));
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.a = pn9Var;
        pn9Var.setLayoutManager(new vh6());
        pn9 pn9Var2 = this.a;
        ozd ozdVar = new ozd(this);
        this.d = ozdVar;
        pn9Var2.setAdapter(ozdVar);
        this.a.setClipToPadding(false);
        pn9 pn9Var3 = this.a;
        if9 if9Var = this.N;
        pn9Var3.setOnItemClickListener(if9Var);
        pn9 pn9Var4 = this.a;
        tjd tjdVar = this.O;
        pn9Var4.setOnItemLongClickListener(tjdVar);
        pn9 pn9Var5 = new pn9(context, null);
        this.b = pn9Var5;
        pn9Var5.setLayoutManager(new vh6());
        pn9 pn9Var6 = this.b;
        qzd qzdVar = new qzd(this);
        this.e = qzdVar;
        pn9Var6.setAdapter(qzdVar);
        this.b.setOnItemClickListener(if9Var);
        this.b.setOnItemLongClickListener(tjdVar);
        this.b.setOnScrollListener(new obb(this, (byte) 8));
        v94 v94Var = new v94(context, null);
        this.r = v94Var;
        v94Var.setShowAtCenter(true);
        this.r.setText(oo6.M0(2131747736, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, hyg.c(-2.0f, -2));
        this.d.E();
        this.J.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.I = 0.0f;
        an.i3(this.M, 500L);
        getConnectionsManager().sendRequest(new sqc((byte) 12), new sia(this, (byte) 13));
        View view = this.fragmentView;
        int i = fqd.X5;
        hrd.h(i, null, view);
        l69 l69Var = new l69(context, (byte) 17);
        this.n = l69Var;
        l69Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        hrd.X(textView, fqd.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(an.o());
        this.c.setBackground(xpd.f(fqd.xi, 4.0f));
        frameLayout.addView(this.n, hyg.e(-1, 64, 80));
        hrd.h(i, null, this.n);
        this.n.addView(this.c, hyg.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new nsa(this, (byte) 28));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 23);
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.w8));
        arrayList.add(new jrd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.x8));
        int i = fqd.Ji;
        arrayList.add(new jrd(this.a, 4, new Class[]{bp5.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i));
        int i2 = fqd.c7;
        arrayList.add(new jrd(this.a, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        int i3 = fqd.d7;
        arrayList.add(new jrd(this.a, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i3));
        int i4 = fqd.e7;
        arrayList.add(new jrd(this.a, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i4));
        arrayList.add(new jrd(this.b, 4, new Class[]{bp5.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.b, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.b, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.b, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i4));
        arrayList.add(new jrd(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, fqd.xi));
        arrayList.add(new jrd(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, fqd.zi));
        return arrayList;
    }

    public final void h0() {
        int v0;
        if (this.c != null && ((v0 = fqd.v0(null, fqd.xi, false)) != this.R || this.S != fqd.I.o())) {
            this.S = fqd.I.o();
            this.R = v0;
            fqd.G1(this.c.getBackground(), v0, false);
            fqd.G1(this.c.getBackground(), xpd.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(fqd.v0(null, fqd.b6, false));
        }
    }

    public final void i0() {
        try {
            if (this.a != null) {
                int v0 = fqd.v0(null, fqd.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof iua) && (childAt.getBackground() instanceof jr2)) {
                        fqd.A1(childAt.getBackground(), fqd.v0(null, fqd.U6, false), false);
                        Drawable drawable = ((jr2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
            i0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
