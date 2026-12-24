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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dq6 extends e implements f38 {
    public boolean H;
    public int I;
    public boolean J;
    public yuc a;
    public y4b b;
    public boolean c;
    public FrameLayout d;
    public r72 e;
    public FrameLayout f;
    public vp6 h;
    public zn2 n;
    public ge0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public dq6() {
        super(null);
        this.I = -4;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131752641, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 4));
        this.b = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        byte b = 0;
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        r72 r72Var = new r72(this, getParentActivity());
        this.e = r72Var;
        r72Var.setTextSize(1, 17.0f);
        n9c.D(this.e, l8c.B6, null);
        r72 r72Var2 = this.e;
        int i = l8c.A6;
        n9c.X(r72Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, cn.M(42.0f), 0);
        this.e.setGravity((xo6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(xo6.M0(2131752640, null));
        n9c.v(this.e, i, null);
        this.e.setCursorSize(cn.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 29));
        this.e.setFilters(new InputFilter[]{new tp6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, mgf.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = l8c.X5;
        n9c.h(i2, getResourceProvider(), frameLayout3);
        r72 r72Var3 = this.e;
        if (r72Var3 != null) {
            this.c = true;
            r72Var3.setText(this.y);
            r72 r72Var4 = this.e;
            r72Var4.setSelection(r72Var4.getText().length());
            this.c = false;
        }
        this.r = new ge0((byte) 6, context, this);
        q0c c = hw3.c(0.2f, l8c.Ac);
        h8c resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        zn2 zn2Var = new zn2(c);
        this.n = zn2Var;
        zn2Var.setCallback(this.r);
        n9c.h(i2, getResourceProvider(), this.r);
        this.h = new vp6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, mgf.c(-1.0f, -1));
        this.f.addView(this.h, mgf.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        k0();
        yuc yucVar = new yuc(this, new o35((Object) this, (byte) 15), new jp6(this, b), null);
        this.a = yucVar;
        yucVar.z1();
        this.a.setSectionsDrawBackground(true);
        yuc yucVar2 = this.a;
        yucVar2.j3.r = false;
        frameLayout.addView(yucVar2, mgf.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.G0) {
            j0();
        }
    }

    public final void g0(boolean z) {
        if (this.b != null) {
            this.b.a(h0(), z);
            yuc yucVar = this.a;
            if (yucVar == null || yucVar.j3 == null) {
                return;
            }
            if (this.J != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.j3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0() {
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

    public final void i0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!h0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                tz0.H.a();
                r72 r72Var = this.e;
                int i = -this.I;
                this.I = i;
                cn.E3(i, r72Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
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
            if (b2 != null) {
                b2.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                b2.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = b2.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (b2 != null) {
            b2.flags2 &= -3;
            b2.business_location = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new qp6(this, b));
        getMessagesStorage().p2(b2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !h0();
    }

    public final void j0() {
        String str;
        suc sucVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = b2.business_location;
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
        r72 r72Var = this.e;
        if (r72Var != null) {
            this.c = true;
            r72Var.setText(str);
            r72 r72Var2 = this.e;
            r72Var2.setSelection(r72Var2.getText().length());
            this.c = false;
        }
        k0();
        yuc yucVar = this.a;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
        this.s = true;
    }

    public final void k0() {
        ge0 ge0Var;
        vp6 vp6Var = this.h;
        if (vp6Var == null || (ge0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            ge0Var.setImageBitmap(null);
            return;
        }
        vp6Var.setAlpha(0.0f);
        this.h.setTranslationY(-cn.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? cn.q.x : this.r.getMeasuredWidth();
        float f = cn.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        ge0 ge0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        ge0Var2.q(xz5.p(kld.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * 240, 15, min)), ds1.o(i, "_240"), this.n, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!h0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131743281, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131752633, null);
            alertDialog$Builder.j(xo6.M0(2131754169, null), new jp6(this, b));
            alertDialog$Builder.g(xo6.M0(2131747142, null), new jp6(this, (byte) 2));
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
