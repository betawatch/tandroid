// default package

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kk6 extends e implements ax7 {
    public boolean H;
    public int I;
    public boolean J;
    public l8f a;
    public jva b;
    public boolean c;
    public FrameLayout d;
    public l52 e;
    public FrameLayout f;
    public u91 h;
    public dl2 n;
    public od0 r;
    public boolean s;
    public hub w;
    public k3c x;
    public String y;

    public kk6() {
        super(null);
        this.I = -4;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131752641, null));
        byte b = 4;
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, b));
        this.b = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        byte b2 = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        l52 l52Var = new l52(this, getParentActivity());
        this.e = l52Var;
        l52Var.setTextSize(1, 17.0f);
        ane.D(this.e, yle.B6, null);
        l52 l52Var2 = this.e;
        int i = yle.A6;
        ane.X(l52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, nm.M(42.0f), 0);
        this.e.setGravity((fj6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(fj6.M0(2131752640, null));
        ane.v(this.e, i, null);
        this.e.setCursorSize(nm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new i25(this, b));
        this.e.setFilters(new InputFilter[]{new bk6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, euh.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = yle.X5;
        ane.h(i2, getResourceProvider(), frameLayout3);
        l52 l52Var3 = this.e;
        if (l52Var3 != null) {
            this.c = true;
            l52Var3.setText(this.y);
            l52 l52Var4 = this.e;
            l52Var4.setSelection(l52Var4.getText().length());
            this.c = false;
        }
        this.r = new od0((byte) 6, context, this);
        tqb c = bt3.c(0.2f, yle.Ac);
        ule resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        dl2 dl2Var = new dl2(c);
        this.n = dl2Var;
        dl2Var.setCallback(this.r);
        ane.h(i2, getResourceProvider(), this.r);
        this.h = new u91(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, euh.c(-1.0f, -1));
        this.f.addView(this.h, euh.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        l0();
        l8f l8fVar = new l8f(this, new jz4((Object) this, (byte) 15), new rj6(this, b2), null);
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setSectionsDrawBackground(true);
        l8f l8fVar2 = this.a;
        l8fVar2.j3.r = false;
        frameLayout.addView(l8fVar2, euh.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G0) {
            k0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.b != null) {
            this.b.a(i0(), z);
            l8f l8fVar = this.a;
            if (l8fVar == null || l8fVar.j3 == null) {
                return;
            }
            if (this.J != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.j3.O(true);
            }
        }
    }

    public final boolean i0() {
        k3c k3cVar;
        if (((this.x == null && TextUtils.isEmpty(this.y)) ? false : true) != (this.w != null)) {
            return true;
        }
        boolean z = (this.x == null && TextUtils.isEmpty(this.y)) ? false : true;
        hub hubVar = this.w;
        if (z != ((hubVar == null || (hubVar.geo_point instanceof m3c)) ? false : true)) {
            return true;
        }
        if (!TextUtils.equals(this.y, hubVar != null ? hubVar.address : "")) {
            return true;
        }
        k3c k3cVar2 = this.x;
        boolean z2 = k3cVar2 != null;
        hub hubVar2 = this.w;
        if (z2 != ((hubVar2 == null || hubVar2.geo_point == null) ? false : true)) {
            return true;
        }
        return k3cVar2 != null && (hubVar2 == null || (k3cVar = hubVar2.geo_point) == null || !((k3cVar instanceof m3c) || (k3cVar2.lat == k3cVar.lat && k3cVar2._long == k3cVar._long)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !i0();
    }

    public final void j0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!i0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                oy0.H.a();
                l52 l52Var = this.e;
                int i = -this.I;
                this.I = i;
                nm.F3(i, l52Var, null);
                return;
            }
        }
        this.b.b(true);
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        xpd xpdVar = new xpd();
        if (!z) {
            if (this.x != null) {
                x6c x6cVar = new x6c((byte) 0);
                xpdVar.geo_point = x6cVar;
                k3c k3cVar = this.x;
                x6cVar.lat = k3cVar.lat;
                x6cVar._long = k3cVar._long;
            }
            xpdVar.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                hub hubVar = new hub();
                c2.business_location = hubVar;
                hubVar.address = this.y;
                if (this.x != null) {
                    hubVar.flags |= 1;
                    hubVar.geo_point = new l3c();
                    k3c k3cVar2 = c2.business_location.geo_point;
                    k3c k3cVar3 = this.x;
                    k3cVar2.lat = k3cVar3.lat;
                    k3cVar2._long = k3cVar3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(xpdVar, new yj6(this, b));
        getMessagesStorage().r2(c2, false);
    }

    public final void k0() {
        String str;
        f8f f8fVar;
        if (this.s) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        hub hubVar = c2.business_location;
        this.w = hubVar;
        if (hubVar != null) {
            this.x = hubVar.geo_point;
            str = hubVar.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        l52 l52Var = this.e;
        if (l52Var != null) {
            this.c = true;
            l52Var.setText(str);
            l52 l52Var2 = this.e;
            l52Var2.setSelection(l52Var2.getText().length());
            this.c = false;
        }
        l0();
        l8f l8fVar = this.a;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(true);
        }
        this.s = true;
    }

    public final void l0() {
        od0 od0Var;
        u91 u91Var = this.h;
        if (u91Var == null || (od0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            od0Var.setImageBitmap(null);
            return;
        }
        u91Var.setAlpha(0.0f);
        this.h.setTranslationY(-nm.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? nm.q.x : this.r.getMeasuredWidth();
        float f = nm.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        od0 od0Var2 = this.r;
        k3c k3cVar = this.x;
        od0Var2.q(au5.p(wyf.a(k3cVar.lat, k3cVar._long, 0L, min * i, min * 240, 15, min)), oq1.o(i, "_240"), this.n, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!i0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131743250, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131752633, null);
            alertDialog$Builder.j(fj6.M0(2131754169, null), new rj6(this, b));
            alertDialog$Builder.g(fj6.M0(2131747112, null), new rj6(this, (byte) 2));
            showDialog(zeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
