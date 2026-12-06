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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kh6 extends e implements ut7 {
    public boolean E;
    public int F;
    public boolean G;
    public mhc a;
    public dta b;
    public boolean c;
    public FrameLayout d;
    public s52 e;
    public FrameLayout f;
    public ch6 h;
    public dl2 n;
    public pc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public kh6() {
        super(null);
        this.F = -4;
    }

    public final void Z(boolean z) {
        if (this.b != null) {
            this.b.a(a0(), z);
            mhc mhcVar = this.a;
            if (mhcVar == null || mhcVar.h3 == null) {
                return;
            }
            if (this.G != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.h3.O(true);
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
                by0.E.a();
                s52 s52Var = this.e;
                int i = -this.F;
                this.F = i;
                ul.C3(i, s52Var, null);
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
        getConnectionsManager().sendRequest(updatebusinesslocation, new xg6(this, b));
        getMessagesStorage().m2(Y1, false);
    }

    public final void c0() {
        String str;
        hhc hhcVar;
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
        d0();
        mhc mhcVar = this.a;
        if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
            hhcVar.O(true);
        }
        this.s = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fg6.M0(2131752672, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 4));
        this.b = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        byte b = 0;
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s52 s52Var = new s52(this, getParentActivity());
        this.e = s52Var;
        s52Var.setTextSize(1, 17.0f);
        qwb.D(this.e, svb.H6, null);
        s52 s52Var2 = this.e;
        int i = svb.G6;
        qwb.X(s52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, ul.M(42.0f), 0);
        this.e.setGravity((fg6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(fg6.M0(2131752671, null));
        qwb.v(this.e, i, null);
        this.e.setCursorSize(ul.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 26));
        this.e.setFilters(new InputFilter[]{new ah6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, n0f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = svb.d6;
        qwb.h(i2, getResourceProvider(), frameLayout3);
        s52 s52Var3 = this.e;
        if (s52Var3 != null) {
            this.c = true;
            s52Var3.setText(this.y);
            s52 s52Var4 = this.e;
            s52Var4.setSelection(s52Var4.getText().length());
            this.c = false;
        }
        this.r = new pc0((byte) 6, context, this);
        xnb c = sr3.c(0.2f, svb.Gc);
        nvb resourceProvider = getResourceProvider();
        c.m = i;
        c.o = resourceProvider;
        c.t = true;
        c.k = this.r.getImageReceiver();
        dl2 dl2Var = new dl2(c);
        this.n = dl2Var;
        dl2Var.setCallback(this.r);
        qwb.h(i2, getResourceProvider(), this.r);
        this.h = new ch6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, n0f.c(-1.0f, -1));
        this.f.addView(this.h, n0f.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        d0();
        mhc mhcVar = new mhc(this, new ox4((Object) this, (byte) 15), new qg6(this, b), null);
        this.a = mhcVar;
        mhcVar.y1();
        this.a.setSectionsDrawBackground(true);
        mhc mhcVar2 = this.a;
        mhcVar2.h3.r = false;
        frameLayout.addView(mhcVar2, n0f.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        pc0 pc0Var;
        ch6 ch6Var = this.h;
        if (ch6Var == null || (pc0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            pc0Var.setImageBitmap(null);
            return;
        }
        ch6Var.setAlpha(0.0f);
        this.h.setTranslationY(-ul.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? ul.q.x : this.r.getMeasuredWidth();
        float f = ul.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        pc0 pc0Var2 = this.r;
        TLRPC.GeoPoint geoPoint = this.x;
        pc0Var2.q(sr5.p(x5d.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * yt7.O3, 15, min)), iq1.p(i, "_240"), this.n, null);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.G0) {
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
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
            String M0 = fg6.M0(2131743432, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131752664, null);
            alertDialog$Builder.j(fg6.M0(2131754201, null), new qg6(this, b));
            alertDialog$Builder.g(fg6.M0(2131747255, null), new qg6(this, (byte) 2));
            showDialog(wdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
