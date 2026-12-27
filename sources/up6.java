// default package

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class up6 extends e implements m28 {
    public boolean H;
    public int I;
    public boolean J;
    public qce a;
    public r3b b;
    public boolean c;
    public FrameLayout d;
    public j72 e;
    public FrameLayout f;
    public mp6 h;
    public qn2 n;
    public ee0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public up6() {
        super(null);
        this.I = -4;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131752641, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 4));
        this.b = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        byte b = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        j72 j72Var = new j72(this, getParentActivity());
        this.e = j72Var;
        j72Var.setTextSize(1, 17.0f);
        hrd.D(this.e, fqd.B6, null);
        j72 j72Var2 = this.e;
        int i = fqd.A6;
        hrd.X(j72Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, an.M(42.0f), 0);
        this.e.setGravity((oo6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(oo6.M0(2131752640, null));
        hrd.v(this.e, i, null);
        this.e.setCursorSize(an.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 29));
        this.e.setFilters(new InputFilter[]{new kp6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, hyg.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = fqd.X5;
        hrd.h(i2, getResourceProvider(), frameLayout3);
        j72 j72Var3 = this.e;
        if (j72Var3 != null) {
            this.c = true;
            j72Var3.setText(this.y);
            j72 j72Var4 = this.e;
            j72Var4.setSelection(j72Var4.getText().length());
            this.c = false;
        }
        this.r = new ee0((byte) 6, context, this);
        czb c = aw3.c(0.2f, fqd.Ac);
        bqd resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        qn2 qn2Var = new qn2(c);
        this.n = qn2Var;
        qn2Var.setCallback(this.r);
        hrd.h(i2, getResourceProvider(), this.r);
        this.h = new mp6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, hyg.c(-1.0f, -1));
        this.f.addView(this.h, hyg.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        l0();
        qce qceVar = new qce(this, new i35((Object) this, (byte) 15), new ap6(this, b), null);
        this.a = qceVar;
        qceVar.z1();
        this.a.setSectionsDrawBackground(true);
        qce qceVar2 = this.a;
        qceVar2.j3.r = false;
        frameLayout.addView(qceVar2, hyg.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.G0) {
            k0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.b != null) {
            this.b.a(i0(), z);
            qce qceVar = this.a;
            if (qceVar == null || qceVar.j3 == null) {
                return;
            }
            if (this.J != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.j3.O(true);
            }
        }
    }

    public final boolean i0() {
        TLRPC.GeoPoint geoPoint;
        if (((this.x == null && TextUtils.isEmpty(this.y)) ? false : true) != (this.w != null)) {
            return true;
        }
        boolean z = (this.x == null && TextUtils.isEmpty(this.y)) ? false : true;
        TLRPC.TL_businessLocation tL_businessLocation = this.w;
        if (z != ((tL_businessLocation == null || (tL_businessLocation.geo_point instanceof TLRPC.TL_geoPointEmpty)) ? false : true)) {
            return true;
        }
        if (!TextUtils.equals(this.y, tL_businessLocation != null ? tL_businessLocation.address : "")) {
            return true;
        }
        TLRPC.GeoPoint geoPoint2 = this.x;
        boolean z2 = geoPoint2 != null;
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w;
        if (z2 != ((tL_businessLocation2 == null || tL_businessLocation2.geo_point == null) ? false : true)) {
            return true;
        }
        return geoPoint2 != null && (tL_businessLocation2 == null || (geoPoint = tL_businessLocation2.geo_point) == null || !((geoPoint instanceof TLRPC.TL_geoPointEmpty) || (geoPoint2.lat == geoPoint.lat && geoPoint2._long == geoPoint._long)));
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
                oz0.H.a();
                j72 j72Var = this.e;
                int i = -this.I;
                this.I = i;
                an.F3(i, j72Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        ptc ptcVar = new ptc();
        if (!z) {
            if (this.x != null) {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                ptcVar.geo_point = tL_inputGeoPoint;
                TLRPC.GeoPoint geoPoint = this.x;
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
            }
            ptcVar.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                c2.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = c2.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(ptcVar, new hp6(this, b));
        getMessagesStorage().q2(c2, false);
    }

    public final void k0() {
        String str;
        kce kceVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = c2.business_location;
        this.w = tL_businessLocation;
        if (tL_businessLocation != null) {
            this.x = tL_businessLocation.geo_point;
            str = tL_businessLocation.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        j72 j72Var = this.e;
        if (j72Var != null) {
            this.c = true;
            j72Var.setText(str);
            j72 j72Var2 = this.e;
            j72Var2.setSelection(j72Var2.getText().length());
            this.c = false;
        }
        l0();
        qce qceVar = this.a;
        if (qceVar != null && (kceVar = qceVar.j3) != null) {
            kceVar.O(true);
        }
        this.s = true;
    }

    public final void l0() {
        ee0 ee0Var;
        mp6 mp6Var = this.h;
        if (mp6Var == null || (ee0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            ee0Var.setImageBitmap(null);
            return;
        }
        mp6Var.setAlpha(0.0f);
        this.h.setTranslationY(-an.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? an.q.x : this.r.getMeasuredWidth();
        float f = an.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        ee0 ee0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        ee0Var2.q(mz5.p(b3f.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * q28.P3, 15, min)), wr1.o(i, "_240"), this.n, null);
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
            String M0 = oo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131752633, null);
            alertDialog$Builder.j(oo6.M0(2131754169, null), new ap6(this, b));
            alertDialog$Builder.g(oo6.M0(2131747145, null), new ap6(this, (byte) 2));
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
