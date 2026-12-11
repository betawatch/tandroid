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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oi6 extends e implements nu7 {
    public boolean E;
    public int F;
    public boolean G;
    public whc a;
    public tta b;
    public boolean c;
    public FrameLayout d;
    public s52 e;
    public FrameLayout f;
    public gi6 h;
    public hl2 n;
    public uc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public oi6() {
        super(null);
        this.F = -4;
    }

    public final void a0(boolean z) {
        if (this.b != null) {
            this.b.a(b0(), z);
            whc whcVar = this.a;
            if (whcVar == null || whcVar.h3 == null) {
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
                am.D3(i, s52Var, null);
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
        getConnectionsManager().sendRequest(updatebusinesslocation, new bi6(this, b));
        getMessagesStorage().m2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131752673, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 4));
        this.b = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        byte b = 0;
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s52 s52Var = new s52(this, getParentActivity());
        this.e = s52Var;
        s52Var.setTextSize(1, 17.0f);
        hxb.D(this.e, jwb.H6, null);
        s52 s52Var2 = this.e;
        int i = jwb.G6;
        hxb.X(s52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, am.M(42.0f), 0);
        this.e.setGravity((jh6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(jh6.M0(2131752672, null));
        hxb.v(this.e, i, null);
        this.e.setCursorSize(am.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 28));
        this.e.setFilters(new InputFilter[]{new ei6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, b1f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = jwb.d6;
        hxb.h(i2, getResourceProvider(), frameLayout3);
        s52 s52Var3 = this.e;
        if (s52Var3 != null) {
            this.c = true;
            s52Var3.setText(this.y);
            s52 s52Var4 = this.e;
            s52Var4.setSelection(s52Var4.getText().length());
            this.c = false;
        }
        this.r = new uc0((byte) 6, context, this);
        pob c = ur3.c(0.2f, jwb.Gc);
        ewb resourceProvider = getResourceProvider();
        c.m = i;
        c.o = resourceProvider;
        c.t = true;
        c.k = this.r.getImageReceiver();
        hl2 hl2Var = new hl2(c);
        this.n = hl2Var;
        hl2Var.setCallback(this.r);
        hxb.h(i2, getResourceProvider(), this.r);
        this.h = new gi6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, b1f.c(-1.0f, -1));
        this.f.addView(this.h, b1f.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        e0();
        whc whcVar = new whc(this, new qx4((Object) this, (byte) 15), new uh6(this, b), null);
        this.a = whcVar;
        whcVar.y1();
        this.a.setSectionsDrawBackground(true);
        whc whcVar2 = this.a;
        whcVar2.h3.r = false;
        frameLayout.addView(whcVar2, b1f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        String str;
        rhc rhcVar;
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
        whc whcVar = this.a;
        if (whcVar != null && (rhcVar = whcVar.h3) != null) {
            rhcVar.O(true);
        }
        this.s = true;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.G0) {
            d0();
        }
    }

    public final void e0() {
        uc0 uc0Var;
        gi6 gi6Var = this.h;
        if (gi6Var == null || (uc0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            uc0Var.setImageBitmap(null);
            return;
        }
        gi6Var.setAlpha(0.0f);
        this.h.setTranslationY(-am.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? am.q.x : this.r.getMeasuredWidth();
        float f = am.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        uc0 uc0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        uc0Var2.q(vs5.p(g6d.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * ru7.O3, 15, min)), kq1.p(i, "_240"), this.n, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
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
            String M0 = jh6.M0(2131743409, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131752665, null);
            alertDialog$Builder.j(jh6.M0(2131754201, null), new uh6(this, b));
            alertDialog$Builder.g(jh6.M0(2131747238, null), new uh6(this, (byte) 2));
            showDialog(ceVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
