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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e4f extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final wq9 M;
    public final k09 N;
    public final d4b O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public a89 a;
    public a89 b;
    public TextView c;
    public c4f d;
    public z6a e;
    public final ArrayList f;
    public final ArrayList h;
    public eg8 n;
    public q24 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public f4f y;

    public e4f(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = pm.M(64.0f);
        this.M = new wq9(this, (byte) 18);
        this.N = new k09(this, (byte) 25);
        this.O = new d4b((Object) this, (byte) 12);
        this.arguments = s98.h(i, TeXSymbolParser.TYPE_ATTR);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.zi));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.a9));
        hashSet.add(Integer.valueOf(eve.g9));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = this.arguments.getInt(TeXSymbolParser.TYPE_ATTR, 0);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(md6.M0(2131748614, null));
        this.actionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 1));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new a4f(this);
        a.setContentDescription(md6.M0(2131745365, null));
        a.setSearchFieldHint(md6.M0(2131745365, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.setLayoutManager(new h66());
        a89 a89Var2 = this.a;
        c4f c4fVar = new c4f(this);
        this.d = c4fVar;
        a89Var2.setAdapter(c4fVar);
        this.a.setClipToPadding(false);
        a89 a89Var3 = this.a;
        k09 k09Var = this.N;
        a89Var3.setOnItemClickListener(k09Var);
        a89 a89Var4 = this.a;
        d4b d4bVar = this.O;
        a89Var4.setOnItemLongClickListener(d4bVar);
        a89 a89Var5 = new a89(context, null);
        this.b = a89Var5;
        a89Var5.setLayoutManager(new h66());
        a89 a89Var6 = this.b;
        z6a z6aVar = new z6a(this);
        this.e = z6aVar;
        a89Var6.setAdapter(z6aVar);
        this.b.setOnItemClickListener(k09Var);
        this.b.setOnItemLongClickListener(d4bVar);
        this.b.setOnScrollListener(new uha(this, (byte) 13));
        q24 q24Var = new q24(context, null);
        this.r = q24Var;
        q24Var.setShowAtCenter(true);
        this.r.setText(md6.M0(2131747703, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, f2i.c(-2.0f, -2));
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
        pm.i3(this.M, 500L);
        getConnectionsManager().sendRequest(new jwd((byte) 19), new xfa(this, (byte) 12));
        View view = this.fragmentView;
        int i = eve.X5;
        fwe.h(i, null, view);
        eg8 eg8Var = new eg8(context, (byte) 22);
        this.n = eg8Var;
        eg8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        fwe.X(textView, eve.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pm.o());
        this.c.setBackground(wue.f(eve.xi, 4.0f));
        frameLayout.addView(this.n, f2i.e(-1, 64, 80));
        fwe.h(i, null, this.n);
        this.n.addView(this.c, f2i.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new baa(this, (byte) 29));
        return this.fragmentView;
    }

    public final void e0() {
        int v0;
        if (this.c != null && ((v0 = eve.v0(null, eve.xi, false)) != this.R || this.S != eve.I.o())) {
            this.S = eve.I.o();
            this.R = v0;
            eve.G1(this.c.getBackground(), v0, false);
            eve.G1(this.c.getBackground(), wue.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(eve.v0(null, eve.b6, false));
        }
    }

    public final void g0() {
        try {
            if (this.a != null) {
                int v0 = eve.v0(null, eve.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof uba) && (childAt.getBackground() instanceof mm2)) {
                        eve.A1(childAt.getBackground(), eve.v0(null, eve.U6, false), false);
                        Drawable drawable = ((mm2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        p20 p20Var = new p20(this, (byte) 23);
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w8));
        arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x8));
        int i = eve.Ji;
        arrayList.add(new hwe(this.a, 4, new Class[]{xe5.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.c7;
        arrayList.add(new hwe(this.a, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        int i3 = eve.d7;
        arrayList.add(new hwe(this.a, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i3));
        int i4 = eve.e7;
        arrayList.add(new hwe(this.a, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i4));
        arrayList.add(new hwe(this.b, 4, new Class[]{xe5.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.b, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.b, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.b, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i4));
        arrayList.add(new hwe(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.xi));
        arrayList.add(new hwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
            g0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
