// default package

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bk6 extends e implements tw7 {
    public boolean E;
    public int F;
    public boolean G;
    public pmc a;
    public gxa b;
    public boolean c;
    public FrameLayout d;
    public m52 e;
    public FrameLayout f;
    public tj6 h;
    public tl2 n;
    public vc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public bk6() {
        super(null);
        this.F = -4;
    }

    public final void Z(boolean z) {
        if (this.b != null) {
            this.b.a(a0(), z);
            pmc pmcVar = this.a;
            if (pmcVar == null || pmcVar.g3 == null) {
                return;
            }
            if (this.G != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.g3.O(true);
            }
        }
    }

    public final boolean a0() {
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

    public final void b0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!a0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                cy0.E.a();
                m52 m52Var = this.e;
                int i = -this.F;
                this.F = i;
                bm.E3(i, m52Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
        if (!z) {
            if (this.x != null) {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tLMethod_account_updateBusinessLocation.geo_point = tL_inputGeoPoint;
                TLRPC.GeoPoint geoPoint = this.x;
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
            }
            tLMethod_account_updateBusinessLocation.address = this.y;
            if (a2 != null) {
                a2.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                a2.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = a2.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (a2 != null) {
            a2.flags2 &= -3;
            a2.business_location = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new oj6(this, b));
        getMessagesStorage().p2(a2, false);
    }

    public final void c0() {
        String str;
        jmc jmcVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (a2 == null) {
            getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = a2.business_location;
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
        m52 m52Var = this.e;
        if (m52Var != null) {
            this.c = true;
            m52Var.setText(str);
            m52 m52Var2 = this.e;
            m52Var2.setSelection(m52Var2.getText().length());
            this.c = false;
        }
        d0();
        pmc pmcVar = this.a;
        if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(true);
        }
        this.s = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131752673, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 4));
        this.b = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        m52 m52Var = new m52(this, getParentActivity());
        this.e = m52Var;
        m52Var.setTextSize(1, 17.0f);
        r1c.D(this.e, p0c.B6, null);
        m52 m52Var2 = this.e;
        int i = p0c.A6;
        r1c.X(m52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, bm.M(42.0f), 0);
        this.e.setGravity((wi6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(wi6.M0(2131752672, null));
        r1c.v(this.e, i, null);
        this.e.setCursorSize(bm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 28));
        this.e.setFilters(new InputFilter[]{new rj6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, n6f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = p0c.X5;
        r1c.h(i2, getResourceProvider(), frameLayout3);
        m52 m52Var3 = this.e;
        if (m52Var3 != null) {
            this.c = true;
            m52Var3.setText(this.y);
            m52 m52Var4 = this.e;
            m52Var4.setSelection(m52Var4.getText().length());
            this.c = false;
        }
        this.r = new vc0((byte) 6, context, this);
        tsb c = os3.c(0.2f, p0c.Ac);
        k0c resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        tl2 tl2Var = new tl2(c);
        this.n = tl2Var;
        tl2Var.setCallback(this.r);
        r1c.h(i2, getResourceProvider(), this.r);
        this.h = new tj6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, n6f.c(-1.0f, -1));
        this.f.addView(this.h, n6f.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        d0();
        pmc pmcVar = new pmc(this, new ny4((Object) this, (byte) 15), new hj6(this, b), null);
        this.a = pmcVar;
        pmcVar.z1();
        this.a.setSectionsDrawBackground(true);
        pmc pmcVar2 = this.a;
        pmcVar2.g3.r = false;
        frameLayout.addView(pmcVar2, n6f.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        vc0 vc0Var;
        tj6 tj6Var = this.h;
        if (tj6Var == null || (vc0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            vc0Var.setImageBitmap(null);
            return;
        }
        tj6Var.setAlpha(0.0f);
        this.h.setTranslationY(-bm.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? bm.q.x : this.r.getMeasuredWidth();
        float f = bm.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        vc0 vc0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        vc0Var2.q(gu5.p(vbd.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * xw7.P3, 15, min)), xr1.q(i, "_240"), this.n, null);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G0) {
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!a0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131743312, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131752665, null);
            alertDialog$Builder.j(wi6.M0(2131754201, null), new hj6(this, b));
            alertDialog$Builder.g(wi6.M0(2131747173, null), new hj6(this, (byte) 2));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
