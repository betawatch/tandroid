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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pj6 extends e implements uv7 {
    public boolean H;
    public int I;
    public boolean J;
    public t4f a;
    public pta b;
    public boolean c;
    public FrameLayout d;
    public k52 e;
    public FrameLayout f;
    public t91 h;
    public cl2 n;
    public od0 r;
    public boolean s;
    public zrb w;
    public t0c x;
    public String y;

    public pj6() {
        super(null);
        this.I = -4;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131752641, null));
        byte b = 4;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, b));
        this.b = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        byte b2 = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        k52 k52Var = new k52(this, getParentActivity());
        this.e = k52Var;
        k52Var.setTextSize(1, 17.0f);
        cke.D(this.e, aje.B6, null);
        k52 k52Var2 = this.e;
        int i = aje.A6;
        cke.X(k52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, nm.M(42.0f), 0);
        this.e.setGravity((ki6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(ki6.M0(2131752640, null));
        cke.v(this.e, i, null);
        this.e.setCursorSize(nm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new h25(this, b));
        this.e.setFilters(new InputFilter[]{new gj6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, nqh.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = aje.X5;
        cke.h(i2, getResourceProvider(), frameLayout3);
        k52 k52Var3 = this.e;
        if (k52Var3 != null) {
            this.c = true;
            k52Var3.setText(this.y);
            k52 k52Var4 = this.e;
            k52Var4.setSelection(k52Var4.getText().length());
            this.c = false;
        }
        this.r = new od0((byte) 6, context, this);
        lob c = at3.c(0.2f, aje.Ac);
        wie resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        cl2 cl2Var = new cl2(c);
        this.n = cl2Var;
        cl2Var.setCallback(this.r);
        cke.h(i2, getResourceProvider(), this.r);
        this.h = new t91(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, nqh.c(-1.0f, -1));
        this.f.addView(this.h, nqh.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        l0();
        t4f t4fVar = new t4f(this, new iz4((Object) this, (byte) 15), new wi6(this, b2), null);
        this.a = t4fVar;
        t4fVar.z1();
        this.a.setSectionsDrawBackground(true);
        t4f t4fVar2 = this.a;
        t4fVar2.j3.r = false;
        frameLayout.addView(t4fVar2, nqh.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G0) {
            k0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.b != null) {
            this.b.a(i0(), z);
            t4f t4fVar = this.a;
            if (t4fVar == null || t4fVar.j3 == null) {
                return;
            }
            if (this.J != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.j3.O(true);
            }
        }
    }

    public final boolean i0() {
        t0c t0cVar;
        if (((this.x == null && TextUtils.isEmpty(this.y)) ? false : true) != (this.w != null)) {
            return true;
        }
        boolean z = (this.x == null && TextUtils.isEmpty(this.y)) ? false : true;
        zrb zrbVar = this.w;
        if (z != ((zrbVar == null || (zrbVar.geo_point instanceof v0c)) ? false : true)) {
            return true;
        }
        if (!TextUtils.equals(this.y, zrbVar != null ? zrbVar.address : "")) {
            return true;
        }
        t0c t0cVar2 = this.x;
        boolean z2 = t0cVar2 != null;
        zrb zrbVar2 = this.w;
        if (z2 != ((zrbVar2 == null || zrbVar2.geo_point == null) ? false : true)) {
            return true;
        }
        return t0cVar2 != null && (zrbVar2 == null || (t0cVar = zrbVar2.geo_point) == null || !((t0cVar instanceof v0c) || (t0cVar2.lat == t0cVar.lat && t0cVar2._long == t0cVar._long)));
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
                k52 k52Var = this.e;
                int i = -this.I;
                this.I = i;
                nm.F3(i, k52Var, null);
                return;
            }
        }
        this.b.b(true);
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        cnd cndVar = new cnd();
        if (!z) {
            if (this.x != null) {
                g4c g4cVar = new g4c((byte) 0);
                cndVar.geo_point = g4cVar;
                t0c t0cVar = this.x;
                g4cVar.lat = t0cVar.lat;
                g4cVar._long = t0cVar._long;
            }
            cndVar.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                zrb zrbVar = new zrb();
                c2.business_location = zrbVar;
                zrbVar.address = this.y;
                if (this.x != null) {
                    zrbVar.flags |= 1;
                    zrbVar.geo_point = new u0c();
                    t0c t0cVar2 = c2.business_location.geo_point;
                    t0c t0cVar3 = this.x;
                    t0cVar2.lat = t0cVar3.lat;
                    t0cVar2._long = t0cVar3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(cndVar, new dj6(this, b));
        getMessagesStorage().q2(c2, false);
    }

    public final void k0() {
        String str;
        o4f o4fVar;
        if (this.s) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        zrb zrbVar = c2.business_location;
        this.w = zrbVar;
        if (zrbVar != null) {
            this.x = zrbVar.geo_point;
            str = zrbVar.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        k52 k52Var = this.e;
        if (k52Var != null) {
            this.c = true;
            k52Var.setText(str);
            k52 k52Var2 = this.e;
            k52Var2.setSelection(k52Var2.getText().length());
            this.c = false;
        }
        l0();
        t4f t4fVar = this.a;
        if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
        this.s = true;
    }

    public final void l0() {
        od0 od0Var;
        t91 t91Var = this.h;
        if (t91Var == null || (od0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            od0Var.setImageBitmap(null);
            return;
        }
        t91Var.setAlpha(0.0f);
        this.h.setTranslationY(-nm.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? nm.q.x : this.r.getMeasuredWidth();
        float f = nm.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        od0 od0Var2 = this.r;
        t0c t0cVar = this.x;
        od0Var2.q(yt5.p(zuf.a(t0cVar.lat, t0cVar._long, 0L, min * i, min * yv7.P3, 15, min)), mq1.o(i, "_240"), this.n, null);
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
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752633, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new wi6(this, b));
            alertDialog$Builder.g(ki6.M0(2131747145, null), new wi6(this, (byte) 2));
            showDialog(zeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
