// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dt0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final at0 I;
    public final /* synthetic */ lxa J;
    public inb a;
    public int b;
    public final xs0 c;
    public final nsc d;
    public final pg3 e;
    public final z32 f;
    public final zg5 h;
    public final ys0 n;
    public final zs0 r;
    public final rkb s;
    public final w8 w;
    public final f71 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt0(lxa lxaVar, Context context) {
        super(context);
        this.J = lxaVar;
        this.b = Utilities.j(hwa.q1, 6, 2);
        this.f = new z32();
        byte b = 0;
        this.y = false;
        this.H = false;
        nsc nscVar = new nsc();
        this.d = nscVar;
        nscVar.O = new ws0(this, b);
        nscVar.x1(this.b);
        pg3 pg3Var = new pg3();
        this.e = pg3Var;
        pg3Var.n(280L);
        pg3Var.o(i83.h);
        pg3Var.m = false;
        xs0 xs0Var = new xs0(this, context);
        this.c = xs0Var;
        byte b2 = 1;
        xs0Var.setScrollingTouchSlop(1);
        xs0Var.setPinnedSectionOffsetY(-cm.M(2.0f));
        xs0Var.setPadding(0, cm.M(2.0f), 0, 0);
        xs0Var.setItemAnimator(null);
        xs0Var.setClipToPadding(false);
        xs0Var.setSectionsType(2);
        xs0Var.setLayoutManager(nscVar);
        addView(xs0Var, zdf.c(-1.0f, -1));
        xs0Var.i(new ls(this, b2));
        xs0Var.setOnItemClickListener(new t(this, (byte) 7));
        xs0Var.setOnItemLongClickListener(new xh0(this, (byte) 11));
        ys0 ys0Var = new ys0(this, context);
        this.n = ys0Var;
        xs0Var.setAdapter(ys0Var);
        zs0 zs0Var = new zs0(this, context);
        this.r = zs0Var;
        zs0Var.x = false;
        rkb rkbVar = new rkb(context, zs0Var, 1, null);
        this.s = rkbVar;
        rkbVar.setVisibility(8);
        rkbVar.setAnimateLayoutChange(true);
        addView(rkbVar, zdf.c(-1.0f, -1));
        rkbVar.setOnTouchListener(new s8((byte) 17));
        rkbVar.e(true, false);
        rkbVar.b.setVisibility(8);
        rkbVar.d.setText(on6.M0(2131746304, null));
        rkbVar.e.setText(on6.G(ep7.s1(lxaVar.b).q4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = on6.M0(2131746308, null);
        f71 f71Var = rkbVar.f;
        f71Var.i(M0, false, true);
        f71Var.setVisibility(0);
        f71Var.setOnClickListener(new vs0(this, b));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = j6c.s6;
        f6c f6cVar = lxaVar.c;
        m7c.X(w8Var, i, f6cVar);
        w8Var.setText(on6.M0(2131746309, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(cm.o());
        LinearLayout.LayoutParams t = zdf.t(v18.u2, -2, 17, 0, 17, 0, 12);
        y6c y6cVar = rkbVar.a;
        y6cVar.addView(w8Var, t);
        f71 f71Var2 = new f71(f6cVar, context, false);
        this.x = f71Var2;
        f71Var2.setMinWidth(cm.M(200.0f));
        y6cVar.addView(f71Var2, zdf.r(-2, 44, 17));
        rkbVar.addView(zs0Var, 0, zdf.c(-1.0f, -1));
        xs0Var.setEmptyView(rkbVar);
        xs0Var.a2 = true;
        xs0Var.b2 = false;
        new e66(new j30(this, b2)).h(xs0Var);
        o97 o97Var = new o97();
        o97Var.b = this;
        o97Var.a = new z32();
        zg5 zg5Var = new zg5(xs0Var, o97Var, ht0.K);
        this.h = zg5Var;
        dh5 dh5Var = new dh5(xs0Var, zg5Var, o97Var);
        xs0Var.t3 = zg5Var;
        xs0Var.u3 = dh5Var;
        xs0Var.k(zg5Var.d);
        at0 at0Var = new at0(context, f6cVar);
        this.I = at0Var;
        addView(at0Var, zdf.e(-1, -2, 48));
    }

    public final void a(p0b p0bVar) {
        zg5 zg5Var = this.h;
        if (zg5Var != null && zg5Var.g()) {
            p0bVar.d0 = false;
            p0bVar.c0 = false;
            p0bVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(p0bVar);
        int i = this.d.J;
        p0bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        p0bVar.c0 = i2 == 0;
        p0bVar.d0 = i2 == i - 1;
    }

    public final void b() {
        xs0 xs0Var = this.c;
        int childCount = xs0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = xs0Var.getChildAt(i);
            if (childAt instanceof p0b) {
                a((p0b) childAt);
                childAt.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        String M0;
        int i2 = this.J.b;
        inb inbVar = this.a;
        int size = inbVar == null ? 0 : inbVar.i.size();
        inb inbVar2 = this.a;
        byte b = 1;
        boolean z = inbVar2 == null || TextUtils.isEmpty(inbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        at0 at0Var = this.I;
        at0Var.setVisibility(i3);
        String M02 = z ? on6.M0(2131746301, null) : on6.a0(null, null, 2131746300, rmc.F0(this.a.E, null, null, false));
        String M03 = on6.M0(2131746323, null);
        a00 a00Var = new a00(this, (byte) 25);
        if (z) {
            i = 2131746303;
        } else {
            if (size > 0) {
                M0 = null;
                ytc ytcVar = (!z || size <= 0) ? new ytc((byte) 4, this, z) : null;
                f71 f71Var = (f71) at0Var.e;
                ((TextView) at0Var.b).setText(M02);
                xb xbVar = (xb) at0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new j1(a00Var, (byte) 20));
                w8 w8Var = (w8) at0Var.d;
                if (M0 != null) {
                    w8Var.setVisibility(8);
                    f71Var.setVisibility(8);
                } else {
                    w8Var.setVisibility(0);
                    f71Var.setVisibility(0);
                    f71Var.i(M0, false, true);
                    f71Var.setOnClickListener(new j1(ytcVar, (byte) 21));
                }
                w8 w8Var2 = this.w;
                f71 f71Var2 = this.x;
                rkb rkbVar = this.s;
                if (z) {
                    rkbVar.d.setVisibility(8);
                    rkbVar.e.setText(on6.a0(null, null, 2131746300, rmc.F0(this.a.E, null, null, false)));
                    rkbVar.f.i(on6.M0(2131746308, null), false, true);
                    w8Var2.setVisibility(0);
                    f71Var2.setVisibility(0);
                    f71Var2.i(on6.M0(2131746302, null), false, true);
                    f71Var2.setOnClickListener(new vs0(this, b));
                } else {
                    rkbVar.d.setVisibility(0);
                    rkbVar.d.setText(on6.M0(2131746304, null));
                    rkbVar.e.setText(on6.G(ep7.s1(i2).q4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    rkbVar.f.i(on6.M0(2131746308, null), false, true);
                    w8Var2.setVisibility(8);
                    f71Var2.setVisibility(8);
                }
                rkbVar.f.setVisibility(this.n.b() >= ep7.s1(i2).q4.C2.f() ? 8 : 0);
            }
            i = 2131746302;
        }
        M0 = on6.M0(i, null);
        if (z) {
        }
        f71 f71Var3 = (f71) at0Var.e;
        ((TextView) at0Var.b).setText(M02);
        xb xbVar2 = (xb) at0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new j1(a00Var, (byte) 20));
        w8 w8Var3 = (w8) at0Var.d;
        if (M0 != null) {
        }
        w8 w8Var22 = this.w;
        f71 f71Var22 = this.x;
        rkb rkbVar2 = this.s;
        if (z) {
        }
        rkbVar2.f.setVisibility(this.n.b() >= ep7.s1(i2).q4.C2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = cm.M(2.0f);
            int i2 = this.d.J;
            int M2 = cm.M(2.0f);
            z32 z32Var = this.f;
            z32Var.b(i, M, i2, M2);
            int i3 = z32Var.d;
            int i4 = z32Var.e;
            xs0 xs0Var = this.c;
            if (xs0Var.getPaddingLeft() == i3 && xs0Var.getPaddingRight() == i4) {
                return;
            }
            xs0Var.setPadding(i3, xs0Var.getPaddingTop(), i4, xs0Var.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xs0 xs0Var = this.c;
        xs0Var.setPadding(xs0Var.getPaddingLeft(), xs0Var.j3, xs0Var.getPaddingRight(), this.I.getMeasuredHeight() + cm.M(42.0f));
    }

    public void setList(inb inbVar) {
        if (this.a != inbVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = inbVar;
        ys0 ys0Var = this.n;
        ys0Var.e = inbVar;
        ys0Var.M();
        ys0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, cm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
