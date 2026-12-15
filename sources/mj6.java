// default package

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mj6 extends e implements nv7 {
    public boolean E;
    public int F;
    public boolean G;
    public wjc a;
    public eva b;
    public boolean c;
    public FrameLayout d;
    public s52 e;
    public FrameLayout f;
    public ej6 h;
    public tl2 n;
    public vc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public mj6() {
        super(null);
        this.F = -4;
    }

    public final void a0(boolean z) {
        if (this.b != null) {
            this.b.a(b0(), z);
            wjc wjcVar = this.a;
            if (wjcVar == null || wjcVar.h3 == null) {
                return;
            }
            if (this.G != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.h3.O(true);
            }
        }
    }

    public final boolean b0() {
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

    public final void c0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!b0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                gy0.E.a();
                s52 s52Var = this.e;
                int i = -this.F;
                this.F = i;
                bm.D3(i, s52Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
        if (!z) {
            if (this.x != null) {
                updatebusinesslocation.flags |= 2;
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                updatebusinesslocation.geo_point = tL_inputGeoPoint;
                TLRPC.GeoPoint geoPoint = this.x;
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
            }
            updatebusinesslocation.flags |= 1;
            updatebusinesslocation.address = this.y;
            if (Y1 != null) {
                Y1.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                Y1.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = Y1.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -3;
            Y1.business_location = null;
        }
        getConnectionsManager().sendRequest(updatebusinesslocation, new zi6(this, b));
        getMessagesStorage().p2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131752673, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 4));
        this.b = this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        byte b = 0;
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s52 s52Var = new s52(this, getParentActivity());
        this.e = s52Var;
        s52Var.setTextSize(1, 17.0f);
        ezb.D(this.e, cyb.B6, null);
        s52 s52Var2 = this.e;
        int i = cyb.A6;
        ezb.X(s52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, bm.M(42.0f), 0);
        this.e.setGravity((hi6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(hi6.M0(2131752672, null));
        ezb.v(this.e, i, null);
        this.e.setCursorSize(bm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 28));
        this.e.setFilters(new InputFilter[]{new cj6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, h3f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = cyb.X5;
        ezb.h(i2, getResourceProvider(), frameLayout3);
        s52 s52Var3 = this.e;
        if (s52Var3 != null) {
            this.c = true;
            s52Var3.setText(this.y);
            s52 s52Var4 = this.e;
            s52Var4.setSelection(s52Var4.getText().length());
            this.c = false;
        }
        this.r = new vc0((byte) 6, context, this);
        hqb c = ks3.c(0.2f, cyb.Ac);
        yxb resourceProvider = getResourceProvider();
        c.m = i;
        c.o = resourceProvider;
        c.t = true;
        c.k = this.r.getImageReceiver();
        tl2 tl2Var = new tl2(c);
        this.n = tl2Var;
        tl2Var.setCallback(this.r);
        ezb.h(i2, getResourceProvider(), this.r);
        this.h = new ej6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, h3f.c(-1.0f, -1));
        this.f.addView(this.h, h3f.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        e0();
        wjc wjcVar = new wjc(this, new gy4((Object) this, (byte) 15), new si6(this, b), null);
        this.a = wjcVar;
        wjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        wjc wjcVar2 = this.a;
        wjcVar2.h3.r = false;
        frameLayout.addView(wjcVar2, h3f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        String str;
        rjc rjcVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = Y1.business_location;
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
        s52 s52Var = this.e;
        if (s52Var != null) {
            this.c = true;
            s52Var.setText(str);
            s52 s52Var2 = this.e;
            s52Var2.setSelection(s52Var2.getText().length());
            this.c = false;
        }
        e0();
        wjc wjcVar = this.a;
        if (wjcVar != null && (rjcVar = wjcVar.h3) != null) {
            rjcVar.O(true);
        }
        this.s = true;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.G0) {
            d0();
        }
    }

    public final void e0() {
        vc0 vc0Var;
        ej6 ej6Var = this.h;
        if (ej6Var == null || (vc0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            vc0Var.setImageBitmap(null);
            return;
        }
        ej6Var.setAlpha(0.0f);
        this.h.setTranslationY(-bm.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? bm.q.x : this.r.getMeasuredWidth();
        float f = bm.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        vc0 vc0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        vc0Var2.q(st5.p(k8d.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * rv7.O3, 15, min)), ds1.q(i, "_240"), this.n, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!b0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = hi6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131752665, null);
            alertDialog$Builder.j(hi6.M0(2131754201, null), new si6(this, b));
            alertDialog$Builder.g(hi6.M0(2131747222, null), new si6(this, (byte) 2));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rv7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
