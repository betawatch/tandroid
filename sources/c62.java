// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c62 extends k22 implements ptb, as7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public a62 F0;
    public final byte G0;
    public int H0;
    public int I0;
    public final ImageView J;
    public int J0;
    public final r7 K;
    public int K0;
    public final LinearLayout L;
    public float L0;
    public final TextView M;
    public final int[] M0;
    public final ira N;
    public int N0;
    public boolean O;
    public int O0;
    public jo6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final et1 S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public h45 V;
    public Object V0;
    public sn5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public nn5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final gd e0;
    public final wg6 f0;
    public final ru g0;
    public final mc9 h0;
    public final z52 i0;
    public final ImageView j0;
    public final y32 k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final long q0;
    public final Paint r0;
    public AnimatorSet s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public Location z0;

    public c62(w22 w22Var, Context context, final stb stbVar, boolean z) {
        super(w22Var, stbVar, context);
        int i;
        this.T = new Paint();
        this.U = new RectF();
        this.m0 = true;
        final byte b = 0;
        this.n0 = false;
        this.o0 = false;
        this.p0 = true;
        this.r0 = new Paint();
        this.t0 = true;
        int M = ol.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.R0 = -1.0f;
        this.S0 = new et1(this, (byte) 2);
        this.Z0 = -1;
        this.a1 = -1;
        ol.b0();
        w22 w22Var2 = this.d;
        e eVar = w22Var2.k1;
        bw1 bw1Var = eVar instanceof bw1 ? (bw1) eVar : null;
        long k0 = w22Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (!z || bw1Var == null || bw1Var.h != null || bw1Var.W7() || mhc.D(bw1Var.i())) {
            this.G0 = (byte) 0;
            i = 0;
        } else {
            this.G0 = (byte) 1;
            i = 1;
        }
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.z4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        wg6 wg6Var = this.f0;
        if (wg6Var != null) {
            wg6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        this.o0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        ira a = this.d.h2.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new o20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        a.setContentDescription(pf6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = xtb.j5;
        vub.X(searchField, i2, stbVar);
        vub.v(searchField, i2, stbVar);
        vub.D(searchField, xtb.Me, stbVar);
        new FrameLayout.LayoutParams(-1, ol.M(21.0f)).gravity = 83;
        gd gdVar = new gd((byte) 10, context, (Object) this);
        this.e0 = gdVar;
        gdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new yb1(xtb.B0().o()));
        final bw1 bw1Var2 = bw1Var;
        r7 r7Var = new r7(context, null, 0, xtb.v0(xtb.lj, this.c), false, stbVar);
        this.K = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(ol.M(10.0f));
        r7Var.setAdditionalYOffset(-ol.M(10.0f));
        r7Var.d(2, R.drawable.msg_map, null, pf6.M0(2131748433, null), true, false, stbVar);
        r7Var.d(3, R.drawable.msg_satellite, null, pf6.M0(2131745663, null), true, false, stbVar);
        r7Var.d(4, R.drawable.msg_hybrid, null, pf6.M0(2131749021, null), true, false, stbVar);
        r7Var.setContentDescription(pf6.M0(2131754834, null));
        int M2 = ol.M(40.0f);
        int i3 = xtb.nj;
        int v0 = xtb.v0(i3, this.c);
        int i4 = xtb.oj;
        eg0 h0 = xtb.h0(M2, v0, xtb.v0(i4, this.c));
        e5f.a(r7Var);
        r7Var.setTranslationZ(ol.M(2.0f));
        fj fjVar = aoc.a;
        r7Var.setOutlineProvider(fjVar);
        rub M3 = vub.M(i3);
        rub M4 = vub.M(i4);
        r7Var.setBackground(h0);
        vub.j(r7Var, h0, M3, M4, stbVar);
        r7Var.setIcon(R.drawable.msg_map_type);
        gdVar.addView(r7Var, tye.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        byte b2 = 11;
        r7Var.setOnClickListener(new r91(this, b2));
        r7Var.setDelegate(new s52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        eg0 h02 = xtb.h0(ol.M(40.0f), xtb.v0(i3, this.c), xtb.v0(i4, this.c));
        e5f.a(imageView);
        imageView.setTranslationZ(ol.M(2.0f));
        imageView.setOutlineProvider(fjVar);
        rub M5 = vub.M(i3);
        rub M6 = vub.M(i4);
        imageView.setBackground(h02);
        vub.j(imageView, h02, M5, M6, stbVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = xtb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView, i5, stbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(pf6.M0(2131754826, null));
        gdVar.addView(imageView, tye.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new rc1(this, stbVar, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, ol.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, tye.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new d12((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        vub.s(imageView2, xtb.W5, stbVar, mode);
        linearLayout.addView(imageView2, tye.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = xtb.X5;
        vub.X(textView, i6, stbVar);
        textView.setGravity(17);
        textView.setTypeface(ol.o());
        wt2.r(17.0f, 1, 2131747897, textView, null);
        TextView m = op8.m(linearLayout, textView, tye.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        vub.X(m, i6, stbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(m, tye.t(-2, -2, 17, 0, 6, 0, 0));
        ru ruVar = new ru(this, context, stbVar, (byte) 9);
        this.g0 = ruVar;
        setBlur3Capture(ruVar);
        this.n = true;
        ruVar.setClipToPadding(false);
        wg6 wg6Var2 = new wg6(context, i, k0, true, stbVar, this.d.P0, false, false);
        this.f0 = wg6Var2;
        ruVar.setAdapter(wg6Var2);
        w22 w22Var3 = this.d;
        wg6Var2.X = w22Var3 != null && (w22Var3.I0 || w22Var3.Q0);
        ruVar.setItemAnimator(null);
        wg6Var2.O(this.o0, this.n0);
        ruVar.setVerticalScrollBarEnabled(false);
        ruVar.y1();
        y32 y32Var = new y32(this, ruVar);
        this.k0 = y32Var;
        ruVar.setLayoutManager(y32Var);
        addView(ruVar, tye.e(-1, -1, 51));
        ruVar.setOnScrollListener(new y52(this, b));
        ruVar.setOnItemClickListener(new ac9(this) { // from class: t52
            public final /* synthetic */ c62 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i7, View view2) {
                byte b3 = b;
                stb stbVar2 = stbVar;
                bw1 bw1Var3 = bw1Var2;
                c62 c62Var = this.b;
                switch (b3) {
                    case 0:
                        c62Var.n0(bw1Var3, stbVar2, i7);
                        break;
                    default:
                        c62Var.j0(bw1Var3, stbVar2, i7);
                        break;
                }
            }
        });
        wg6Var2.P(this.H0);
        addView(gdVar, indexOfChild(ruVar), tye.e(-1, -1, 51));
        sn5 onCreateMapView = ((raf) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        rn2 rn2Var = (rn2) onCreateMapView;
        rn2Var.c = new s52(this);
        rn2Var.d = new f11((Object) this, (Object) stbVar, (byte) 24);
        new Thread(new u52(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        gdVar.addView(imageView3, tye.e(28, 48, 49));
        mc9 mc9Var = new mc9(context, stbVar);
        this.h0 = mc9Var;
        mc9Var.setSections(true);
        mc9Var.setClipToPadding(false);
        mc9Var.setVisibility(8);
        mc9Var.setLayoutManager(new v86(1, false));
        z52 z52Var2 = new z52(this, context, stbVar, this.d.P0);
        this.i0 = z52Var2;
        z52Var2.n = new s52(this);
        mc9Var.setItemAnimator(null);
        addView(mc9Var, tye.e(-1, -1, 51));
        a(mc9Var);
        if (this.d.H4 != null) {
            this.P = new jo6(new r52(this, (byte) 9));
        }
        final byte b3 = 1;
        mc9Var.setOnScrollListener(new y52(this, b3));
        mc9Var.setOnItemClickListener(new ac9(this) { // from class: t52
            public final /* synthetic */ c62 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i7, View view2) {
                byte b32 = b3;
                stb stbVar2 = stbVar;
                bw1 bw1Var3 = bw1Var2;
                c62 c62Var = this.b;
                switch (b32) {
                    case 0:
                        c62Var.n0(bw1Var3, stbVar2, i7);
                        break;
                    default:
                        c62Var.j0(bw1Var3, stbVar2, i7);
                        break;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return ol.V1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!g0()) {
            return getMinBottomInset();
        }
        return ol.M(8.0f) + getBottomRoom();
    }

    private Location getLastLocation() {
        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
        List<String> providers = locationManager.getProviders(true);
        Location location = null;
        for (int size = providers.size() - 1; size >= 0; size--) {
            location = locationManager.getLastKnownLocation(providers.get(size));
            if (location != null) {
                return location;
            }
        }
        return location;
    }

    private jh6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return ol.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return ol.M(8.0f) + this.d.T.c;
    }

    private vn5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new vn5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new vn5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private zg7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        w22 w22Var = this.d;
        if (w22Var == null || (eVar = w22Var.k1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private ygc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    @Override // k22
    public final void A() {
        this.S = false;
        y0();
    }

    @Override // k22
    public final void H() {
        w22 w22Var = this.d;
        this.f0.U = (w22Var == null || w22Var.G) ? false : true;
    }

    @Override // k22
    public final void I(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override // k22
    public final void L() {
        sn5 sn5Var = this.W;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).z();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override // k22
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.h2.N || w22Var.y2.R() > ol.M(20.0f)) {
            w22Var.J = false;
            i3 = 0;
        } else {
            i3 = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ol.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            w22Var.J = true;
        }
        this.g0.x1(0, i3, 0, getMinBottomInset());
        this.h0.x1(0, 0, 0, this.f);
    }

    @Override // k22
    public final void O() {
        sn5 sn5Var = this.W;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override // k22
    public final void R(xy xyVar) {
        this.L0 = xyVar.v;
        s0();
    }

    @Override // k22
    public final void T(k22 k22Var) {
        setHeaderTitle(pf6.M0(2131745171, null));
        byte b = 1;
        if (((eu) ((rn2) this.W).b).getParent() == null) {
            eu euVar = (eu) ((rn2) this.W).b;
            FrameLayout.LayoutParams e = tye.e(-1, ol.M(10.0f) + this.H0, 51);
            gd gdVar = this.e0;
            gdVar.addView(euVar, 0, e);
            gdVar.addView(this.d0, 1, tye.c(-1.0f, -1));
        }
        this.S = true;
        sn5 sn5Var = this.W;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        h45 h45Var = this.V;
        if (h45Var != null) {
            try {
                h45Var.k(true);
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        f0();
        ol.e3(new r52(this, b), this.d.d3.x() ? 200L : 0L);
        this.k0.g1(0, 0);
        w0();
    }

    @Override // k22
    public final void V() {
        this.g0.C0(0);
    }

    @Override // k22
    public final boolean Z() {
        return false;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.n5));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.Ji));
        hashSet.add(Integer.valueOf(xtb.fj));
        hashSet.add(Integer.valueOf(xtb.ij));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
    }

    @Override // k22
    public final void b0(uq uqVar) {
        uqVar.a(this.P0);
        uqVar.d(this.O);
        uqVar.d(this.R);
        TextureView textureView = this.Q;
        uqVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(nn5 nn5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        h45 h45Var = this.V;
        aj2 aj2Var = new aj2(this, obj, false, (byte) 15);
        tp4 tp4Var = h45Var.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        co4 co4Var = new co4((Object) aj2Var, (byte) 5);
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            vo5 vo5Var = (vo5) uu2Var.a;
            cgd cgdVar = new cgd(co4Var);
            Parcel R = jheVar.R();
            csd.c(R, vo5Var);
            csd.c(R, cgdVar);
            jheVar.V(R, 6);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void d0() {
        gd gdVar;
        if (this.W == null || (gdVar = this.e0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gdVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.I0;
            if (i != i2) {
                layoutParams.height = i2;
                gdVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((eu) ((rn2) this.W).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
            layoutParams2.height = getMapContentHeight() - this.W0;
            ((eu) ((rn2) this.W).b).setLayoutParams(layoutParams2);
        }
        this.f0.P(this.H0);
        ru ruVar = this.g0;
        pd9 L = ruVar.L(0);
        if (L != null) {
            View view = L.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                view.getLayoutParams().height = this.H0;
                view.requestLayout();
            }
        }
        y32 y32Var = this.k0;
        y32Var.M = 0;
        y32Var.o1();
        ruVar.requestLayout();
        w0();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.y4;
        wg6 wg6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (wg6Var != null) {
                wg6Var.O(this.o0, this.n0);
            }
            h45 h45Var = this.V;
            if (h45Var != null) {
                try {
                    h45Var.k(true);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        } else if (i == es7.z4) {
            this.o0 = true;
            this.n0 = false;
            if (wg6Var != null) {
                wg6Var.O(true, false);
            }
        }
        f0();
        if (this.Q0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.N.setVisibility(i4);
    }

    public final void e0() {
        r7 r7Var = this.K;
        if (r7Var != null) {
            r7Var.setIconColor(xtb.v0(xtb.lj, this.c));
            this.K.I(xtb.v0(xtb.G8, this.c));
            this.K.O(xtb.v0(xtb.F8, this.c), true);
            this.K.O(xtb.v0(xtb.E8, this.c), false);
        }
        if (this.V != null) {
            boolean z = xtb.I.o() || ol.B(xtb.v0(xtb.d6, this.c)) < 0.721f;
            boolean z2 = this.l0;
            if (z) {
                if (z2) {
                    return;
                }
                this.l0 = true;
                this.V.i(((raf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    @Override // k22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.L, false);
        gd gdVar = this.e0;
        if (gdVar != null && gdVar.getVisibility() == 0 && gdVar.getAlpha() > 0.0f) {
            float x = gdVar.getX();
            float y = gdVar.getY();
            float measuredWidth = x + gdVar.getMeasuredWidth();
            float measuredHeight = (gdVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int v0 = xtb.v0(xtb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(v0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    sn5 sn5Var = this.W;
                    eu euVar = sn5Var != null ? (eu) ((rn2) sn5Var).b : null;
                    if (euVar != null && euVar.getParent() == gdVar && euVar.getVisibility() == 0 && euVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, euVar, false);
                        } else if (this.P != null) {
                            float x2 = euVar.getX() + x;
                            float y2 = euVar.getY() + y;
                            float x3 = euVar.getX() + x + euVar.getWidth();
                            float y3 = euVar.getY() + y + euVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, euVar.getAlpha());
                        }
                    }
                    h(canvas2, rectF, this.d0, false);
                    h(canvas2, rectF, this.j0, false);
                }
                canvas2.restore();
                h(canvas2, rectF, this.g0, false);
                h(canvas2, rectF, this.h0, false);
            }
        }
        canvas2 = canvas;
        h(canvas2, rectF, this.g0, false);
        h(canvas2, rectF, this.h0, false);
    }

    public final void f0() {
        if (getMeasuredHeight() == 0 || this.W == null) {
            return;
        }
        int N0 = this.d.N0();
        ru ruVar = this.g0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ruVar.getLayoutParams();
        layoutParams.topMargin = N0;
        ruVar.setLayoutParams(layoutParams);
        gd gdVar = this.e0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gdVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.I0;
        gdVar.setLayoutParams(layoutParams2);
        mc9 mc9Var = this.h0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mc9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        mc9Var.setLayoutParams(layoutParams3);
        int i = this.H0;
        wg6 wg6Var = this.f0;
        wg6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((eu) ((rn2) this.W).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = ol.M(10.0f) + this.I0;
            ((eu) ((rn2) this.W).b).setLayoutParams(layoutParams4);
        }
        wg6Var.f();
        w0();
    }

    public final boolean g0() {
        q12 q12Var = this.d.B2;
        return (q12Var == null || q12Var.getVisibility() == 8) ? false : true;
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return ol.M(56.0f);
    }

    @Override // k22
    public int getCurrentItemTop() {
        ru ruVar = this.g0;
        if (ruVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        wb9 wb9Var = (wb9) ruVar.L(0);
        return ol.M(56.0f) + (wb9Var != null ? Math.max((int) wb9Var.a.getY(), 0) : 0);
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override // k22
    public int getSheetTopMoveDelta() {
        return ol.M(11.0f);
    }

    @Override // k22
    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        r10 r10Var = new r10(this, (byte) 3);
        arrayList.add(new xub(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h5));
        int i = xtb.A5;
        ru ruVar = this.g0;
        arrayList.add(new xub(ruVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        ira iraVar = this.N;
        arrayList.add(new xub(iraVar != null ? iraVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.j5));
        int i2 = xtb.nj;
        ImageView imageView = this.J;
        arrayList.add(new xub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        int i3 = xtb.oj;
        arrayList.add(new xub(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i3));
        int i4 = xtb.lj;
        r7 r7Var = this.K;
        arrayList.add(new xub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new xub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(r7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.jj));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.kj));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.pj));
        arrayList.add(new xub(ruVar, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.ej));
        arrayList.add(new xub(ruVar, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.hj));
        arrayList.add(new xub(ruVar, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.dj));
        arrayList.add(new xub(ruVar, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.gj));
        arrayList.add(new xub(ruVar, 196608, new Class[]{kh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wub) null, xtb.Hi));
        return arrayList;
    }

    public final void h0(h45 h45Var) {
        PackageManager packageManager;
        this.V = h45Var;
        r52 r52Var = new r52(this, (byte) 4);
        tp4 tp4Var = h45Var.a;
        byte b = 5;
        o35 o35Var = new o35(r52Var, b);
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            cgd cgdVar = new cgd(o35Var, (char) 0);
            Parcel R = jheVar.R();
            csd.c(R, cgdVar);
            jheVar.V(R, 42);
            byte b2 = 1;
            if (xtb.I.o() || ol.B(xtb.v0(xtb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((raf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                this.V.g().h0();
                this.V.g().i0();
                this.V.g().g0();
                this.V.l(new s52(this));
                h45 h45Var2 = this.V;
                r52 r52Var2 = new r52(this, b);
                tp4 tp4Var2 = h45Var2.a;
                o35 o35Var2 = new o35((Object) r52Var2, (byte) 3);
                tp4Var2.getClass();
                try {
                    jhe jheVar2 = (jhe) tp4Var2.b;
                    cgd cgdVar2 = new cgd(o35Var2, (byte) 0, false);
                    Parcel R2 = jheVar2.R();
                    csd.c(R2, cgdVar2);
                    jheVar2.V(R2, 99);
                    h45 h45Var3 = this.V;
                    w52 w52Var = new w52(this, (byte) 1);
                    tp4 tp4Var3 = h45Var3.a;
                    o35 o35Var3 = new o35(w52Var, b2);
                    tp4Var3.getClass();
                    try {
                        jhe jheVar3 = (jhe) tp4Var3.b;
                        cgd cgdVar3 = new cgd(o35Var3, (byte) 0);
                        Parcel R3 = jheVar3.R();
                        csd.c(R3, cgdVar3);
                        jheVar3.V(R3, 36);
                        this.V.m(new k32((byte) 7));
                        t0();
                        ol.e3(new r52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = xtb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, xtb.v0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.U = pf6.M0(2131749293, null);
                                    alertDialog$Builder.j(pf6.M0(2131751763, null), new s52(this));
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        h7d.k(e3);
                    }
                } catch (RemoteException e4) {
                    h7d.k(e4);
                }
            }
        } catch (RemoteException e5) {
            h7d.k(e5);
        }
    }

    public final void i0(sn5 sn5Var) {
        if (this.W == null || getParentActivity() == null) {
            return;
        }
        try {
            ((rn2) sn5Var).w();
            ((raf) a.j()).initializeMaps(a.b);
            ((rn2) this.W).p(new w52(this, (byte) 0));
            this.x0 = true;
            if (this.y0) {
                ((rn2) this.W).A();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.e0);
        sn5 sn5Var = this.W;
        arrayList.add(sn5Var != null ? (eu) ((rn2) sn5Var).b : null);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(bw1 bw1Var, stb stbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            w22 w22Var = this.d;
            if (b != 7) {
                w22Var.h2.w(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (bw1Var != null && bw1Var.W7()) {
                    qj.I(getParentActivity(), bw1Var.a(), new v52(this, H, (byte) 0), stbVar);
                } else {
                    this.F0.b(H, this.G0, true, 0, 0L);
                    w22Var.W(true);
                }
            }
        }
    }

    @Override // k22
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(stb stbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            qj.A(getParentActivity()).show();
            return;
        }
        if (this.z0 == null || this.V == null) {
            return;
        }
        int i = xtb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.J;
        vub.s(imageView, i, stbVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.f0.L(null);
        this.D0 = false;
        c0(((raf) a.j()).newCameraUpdateLatLng(new vn5(this.z0.getLatitude(), this.z0.getLongitude())));
    }

    @Override // k22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(bw1 bw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, stb stbVar, Long l) {
        if (bw1Var != null && bw1Var.W7()) {
            qj.I(getParentActivity(), bw1Var.a(), new pe((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), stbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final /* synthetic */ void m0(bw1 bw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, stb stbVar) {
        byte b = 1;
        if (bw1Var != null && bw1Var.W7()) {
            qj.I(getParentActivity(), bw1Var.a(), new v52(this, tL_messageMediaVenue, b), stbVar);
        } else {
            this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
            this.d.W(true);
        }
    }

    public final void n0(bw1 bw1Var, stb stbVar, int i) {
        c62 c62Var;
        bw1 bw1Var2;
        stb stbVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        wg6 wg6Var = this.f0;
        w22 w22Var = this.d;
        byte b = 1;
        byte b2 = this.G0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = wg6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                w22Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = wg6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                w22Var.W(true);
                return;
            } else {
                c62Var = this;
                bw1Var2 = bw1Var;
                stbVar2 = stbVar;
            }
        } else {
            if (i == 1) {
                if (this.F0 == null || this.A0 == null) {
                    if (this.o0) {
                        qj.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = ol.c0(this.A0.getLatitude());
                    tL_messageMediaGeo.geo._long = ol.c0(this.A0.getLongitude());
                    qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new iv0((Object) this, (Object) bw1Var, (Object) tL_messageMediaGeo, (Object) stbVar, (byte) 4));
                    return;
                }
            }
            c62Var = this;
            bw1Var2 = bw1Var;
            stbVar2 = stbVar;
            if (i == 2 && b2 == 1) {
                jh6 locationController = c62Var.getLocationController();
                long j = c62Var.q0;
                if (locationController.i(j)) {
                    c62Var.getLocationController().k(j);
                    w22Var.W(true);
                    return;
                } else if (c62Var.z0 == null && c62Var.o0) {
                    qj.A(c62Var.getParentActivity()).show();
                    return;
                } else {
                    if (c62Var.F0 == null || c62Var.getParentActivity() == null || c62Var.z0 == null) {
                        return;
                    }
                    qj.B(c62Var.getParentActivity(), false, uh3.D(j) ? w22Var.k1.getMessagesController().X1(Long.valueOf(j)) : null, new ag1(c62Var, b), c62Var.c).show();
                    return;
                }
            }
        }
        Object I = wg6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new iv0((Object) c62Var, (Object) bw1Var2, I, (Object) stbVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        w22 w22Var = this.d;
        if (w22Var == null || w22Var.k1 == null) {
            return;
        }
        u0(location);
        wg6 wg6Var = this.f0;
        if (wg6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
            wg6Var.L(this.A0);
        }
        getLocationController().n(location, this.p0);
        this.p0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.S0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.S0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            f0();
        }
    }

    public final /* synthetic */ void p0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // k22
    public final int q() {
        return 1;
    }

    public final /* synthetic */ void q0() {
        Activity parentActivity;
        if (!this.t0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.t0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        wg6 wg6Var = this.f0;
        w22 w22Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!w22Var.P0 || w22Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.n0 = true;
            if (wg6Var != null) {
                wg6Var.O(this.o0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !w22Var.P0 || w22Var.y4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.n0 = true;
        if (wg6Var != null) {
            wg6Var.O(this.o0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, es7.n3);
    }

    public final void r0() {
        SurfaceView surfaceView;
        sn5 sn5Var;
        if (this.P == null || this.W == null || this.R) {
            return;
        }
        TextureView textureView = this.Q;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (sn5Var = this.W) != null)) {
            eu euVar = (eu) ((rn2) sn5Var).b;
            TextureView textureView2 = (TextureView) jo6.b(euVar, TextureView.class);
            this.Q = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) jo6.b(euVar, SurfaceView.class) : null;
            jo6 jo6Var = this.P;
            if (jo6Var.d != surfaceView2) {
                jo6Var.d = surfaceView2;
                jo6Var.c();
            }
            TextureView textureView3 = this.Q;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof b62)) {
                    this.Q.setSurfaceTextureListener(new b62(this, surfaceTextureListener));
                }
            }
            if (this.Q == null && surfaceView2 == null && this.V != null) {
                this.R = true;
                this.d.e.g();
            }
            y0();
        }
        TextureView textureView4 = this.Q;
        if (textureView4 == null) {
            this.P.c();
        } else if (textureView4 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (surfaceTextureListener2 instanceof b62) {
                return;
            }
            this.Q.setSurfaceTextureListener(new b62(this, surfaceTextureListener2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0() {
        gd gdVar;
        ru ruVar;
        int i;
        int M;
        h45 h45Var;
        vn5 vn5Var;
        if (this.W == null || (gdVar = this.e0) == null || (ruVar = this.g0) == null) {
            return;
        }
        byte b = 0;
        pd9 L = ruVar.L(0);
        int top = L != null ? L.a.getTop() + ruVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (L == null || top >= getMeasuredHeight()) {
            if (((eu) ((rn2) this.W).b).getVisibility() == 0) {
                ((eu) ((rn2) this.W).b).setVisibility(4);
                gdVar.setVisibility(4);
                y0();
                return;
            }
            return;
        }
        if (((eu) ((rn2) this.W).b).getVisibility() == 4) {
            ((eu) ((rn2) this.W).b).setVisibility(0);
            gdVar.setVisibility(0);
            y0();
        }
        float f = top;
        if (this.L0 < 1.0f) {
            int[] iArr = this.M0;
            getLocationInWindow(iArr);
            f = Math.min(top, ol.V1(this.L0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, L.a.getTop()) + ruVar.getTop()) - max;
        int min = (Math.min(this.K0, ruVar.getMeasuredHeight()) + ruVar.getTop()) - max;
        this.N0 = ol.M(32.0f) + max2;
        this.O0 = min;
        this.P0 = Math.max(0, this.I0 - (getMeasuredHeight() - max));
        float f2 = max;
        gdVar.setTranslationY(f2);
        gdVar.invalidate();
        this.K.setTranslationY(max2);
        this.J.setTranslationY(-Math.max(0, this.I0 - min));
        int top2 = ruVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((ruVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.Y0) {
            this.Y0 = ceil;
            ol.d3(new r52(this, b));
        }
        float w = ny6.w(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = w - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.Q == null && !this.R && this.W != null) {
            SurfaceView surfaceView = this.X0;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.X0 = (SurfaceView) jo6.b((eu) ((rn2) this.W).b, SurfaceView.class);
            }
            if (this.X0 != null) {
                i = Math.max(0, (int) Math.ceil(((ol.M(12.0f) * this.L0) + f2) - f4));
                if (i != this.W0) {
                    this.W0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((eu) ((rn2) this.W).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((eu) ((rn2) this.W).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((eu) ((rn2) this.W).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (w - f2)) - ol.M(48.0f);
                if (M != this.B0) {
                    this.B0 = M;
                    this.j0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((eu) ((rn2) this.W).b).getMeasuredHeight() > 0 ? ((eu) ((rn2) this.W).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                h45Var = this.V;
                if (h45Var == null) {
                    int i4 = this.Z0;
                    if (i3 == i4 && max4 == this.a1) {
                        return;
                    }
                    if (i4 < 0) {
                        vn5Var = getMapTarget();
                    } else if (ceil2 == this.T0 || this.U0) {
                        vn5Var = null;
                    } else {
                        h45Var.d();
                        vn5Var = (vn5) this.V.d().b;
                    }
                    this.T0 = ceil2;
                    this.Z0 = i3;
                    this.a1 = max4;
                    this.V.n(0, ol.M(6.0f) + i3, 0, ol.M(6.0f) + max4);
                    if (vn5Var != null) {
                        this.V.h(((raf) a.j()).newCameraUpdateLatLng(vn5Var));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        i = 0;
        if (i != this.W0) {
        }
        float f52 = i;
        ((eu) ((rn2) this.W).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (w - f2)) - ol.M(48.0f);
        if (M != this.B0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        h45Var = this.V;
        if (h45Var == null) {
        }
    }

    public void setDelegate(a62 a62Var) {
        this.F0 = a62Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        c62 c62Var;
        w22 w22Var = this.d;
        if (!w22Var.P0) {
            Location lastLocation = getLastLocation();
            this.z0 = lastLocation;
            u0(lastLocation);
            return;
        }
        byte b = 2;
        if (w22Var.z4 != null) {
            ol.d3(new r52(this, b));
            return;
        }
        if (this.o0) {
            ol.d3(new r52(this, (byte) 8));
            return;
        }
        File file = w22Var.y4;
        boolean z = w22Var.x4;
        if (file != null) {
            if (!z) {
                c62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    ol.d3(new fz1(c62Var, fArr, (byte) 18));
                    return;
                }
                Location lastLocation2 = c62Var.getLastLocation();
                c62Var.z0 = lastLocation2;
                c62Var.u0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        ol.d3(new opa(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        c62Var = this;
        Location lastLocation22 = c62Var.getLastLocation();
        c62Var.z0 = lastLocation22;
        c62Var.u0(lastLocation22);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            h45 h45Var = this.V;
            wg6 wg6Var = this.f0;
            if (h45Var == null) {
                wg6Var.M(location2);
                return;
            }
            vn5 vn5Var = new vn5(location.getLatitude(), location.getLongitude());
            if (wg6Var != null) {
                wg6Var.M(this.z0);
            }
            if (this.D0) {
                return;
            }
            this.A0 = new Location(location);
            if (this.E0) {
                c0(((raf) a.j()).newCameraUpdateLatLng(vn5Var));
                return;
            }
            this.E0 = true;
            this.V.h(((raf) a.j()).newCameraUpdateLatLngZoom(vn5Var, this.V.e() - 4.0f));
        }
    }

    @Override // ptb
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        ira iraVar = this.N;
        if (iraVar != null) {
            try {
                if (iraVar.getSearchField() != null) {
                    iraVar.getSearchField().setCursorColor(xtb.v0(xtb.j5, this.c));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    @Override // k22
    public final void v() {
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.z4);
        this.O = true;
        gd gdVar = this.e0;
        if (gdVar != null) {
            gdVar.invalidate();
        }
        jo6 jo6Var = this.P;
        if (jo6Var != null) {
            jo6Var.i = true;
            jo6Var.g = false;
            jo6Var.f();
            jo6Var.d = null;
            jo6Var.e = null;
            jo6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof b62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((b62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            h45 h45Var = this.V;
            if (h45Var != null) {
                h45Var.k(false);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        sn5 sn5Var = this.W;
        w22 w22Var = this.d;
        if (sn5Var != null) {
            ((eu) ((rn2) sn5Var).b).setTranslationY((-w22Var.b.getHeight()) * 3);
        }
        try {
            sn5 sn5Var2 = this.W;
            if (sn5Var2 != null) {
                ((rn2) sn5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            sn5 sn5Var3 = this.W;
            if (sn5Var3 != null) {
                ((rn2) sn5Var3).y();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        wg6 wg6Var = this.f0;
        if (wg6Var != null) {
            wg6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        w22Var.h2.w(true);
        w22Var.h2.E().removeView(this.N);
    }

    public final void v0(double d, double d2) {
        nn5 newCameraUpdateLatLngZoom;
        if (this.V != null) {
            if (d == 0.0d || d2 == 0.0d) {
                Location location = new Location("");
                this.z0 = location;
                location.reset();
                this.z0.setLatitude(d);
                this.z0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.A0 = location2;
                location2.reset();
                this.A0.setLatitude(d);
                this.A0.setLongitude(d2);
            }
            vn5 vn5Var = new vn5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((raf) a.j()).newCameraUpdateLatLngZoom(vn5Var, this.V.f());
            } else {
                newCameraUpdateLatLngZoom = ((raf) a.j()).newCameraUpdateLatLngZoom(vn5Var, this.V.e() - 4.0f);
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            wg6 wg6Var = this.f0;
            if (d == 0.0d || d2 == 0.0d) {
                wg6Var.M(this.z0);
            } else {
                wg6Var.L(this.A0);
            }
            wg6Var.H();
            this.g0.A0(0, 1, null);
            this.C0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.D0 = true;
        }
    }

    @Override // k22
    public final boolean w() {
        v();
        return false;
    }

    public final void w0() {
        gd gdVar;
        if (this.W == null || (gdVar = this.e0) == null) {
            return;
        }
        ru ruVar = this.g0;
        pd9 L = ruVar.L(0);
        if (L != null) {
            L.a.getTop();
        } else {
            gdVar.getMeasuredHeight();
        }
        int i = this.J0;
        if (i < 0) {
            int M = ol.M(66.0f);
            byte b = this.G0;
            i = (b == 1 || b == 7 || b == 8) ? ol.M(66.0f) + M : M;
        }
        int measuredHeight = (ruVar.getMeasuredHeight() - getBottomInset()) - i;
        this.K0 = measuredHeight;
        if (L != null) {
            int bottom = measuredHeight - L.a.getBottom();
            int childCount = ruVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ruVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        s0();
    }

    public final void x0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.w0;
        mc9 mc9Var = this.h0;
        if (!z2) {
            mc9Var.setEmptyView(linearLayout);
        } else {
            mc9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void y0() {
        sn5 sn5Var;
        gd gdVar;
        jo6 jo6Var = this.P;
        if (jo6Var == null || (sn5Var = this.W) == null) {
            return;
        }
        eu euVar = (eu) ((rn2) sn5Var).b;
        boolean z = this.Q == null && !this.R && this.S && this.y0 && !this.O && (gdVar = this.e0) != null && e25.f().a && gdVar.getVisibility() == 0 && euVar.getParent() != null && euVar.getVisibility() == 0;
        if (jo6Var.g != z) {
            jo6Var.g = z;
            if (z) {
                jo6Var.c();
            } else {
                jo6Var.f();
            }
        }
    }

    @Override // k22
    public final void z(boolean z) {
        int i;
        this.Q0 = z;
        if (z) {
            this.d.getClass();
            i = 0;
        } else {
            i = 8;
        }
        this.N.setVisibility(i);
    }

    public final void z0() {
        if (this.W == null || this.e0 == null || getMeasuredHeight() == 0) {
            return;
        }
        ru ruVar = this.g0;
        pd9 L = ruVar.L(0);
        if (L != null) {
            View view = L.a;
            int bottom = view.getBottom();
            wg6 wg6Var = this.f0;
            int b = wg6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.J0 = bottom - view.getBottom();
                    break;
                }
                if (wg6Var.d(i) != 11) {
                    pd9 L2 = ruVar.L(i);
                    if (L2 == null) {
                        break;
                    } else {
                        bottom = Math.max(bottom, L2.a.getBottom());
                    }
                }
                i++;
            }
        }
        int i2 = this.J0;
        if (i2 < 0) {
            int M = ol.M(66.0f);
            byte b2 = this.G0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? ol.M(66.0f) + M : M;
        }
        int measuredHeight = (ruVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(ol.M(120.0f), measuredHeight - ruVar.getPaddingTop());
        if (measuredHeight2 == this.I0 && max == this.H0) {
            return;
        }
        this.I0 = measuredHeight2;
        this.H0 = max;
        ol.d3(new r52(this, (byte) 3));
    }
}
