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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h82 extends o42 implements e8c, f38 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public f82 I0;
    public final byte J0;
    public int K0;
    public int L0;
    public final ImageView M;
    public int M0;
    public final t7 N;
    public int N0;
    public final LinearLayout O;
    public float O0;
    public final TextView P;
    public final int[] P0;
    public final c5b Q;
    public int Q0;
    public boolean R;
    public int R0;
    public cy6 S;
    public int S0;
    public TextureView T;
    public boolean T0;
    public boolean U;
    public float U0;
    public boolean V;
    public final gc V0;
    public final Paint W;
    public int W0;
    public boolean X0;
    public Object Y0;
    public int Z0;
    public final RectF a0;
    public SurfaceView a1;
    public sc5 b0;
    public int b1;
    public iw5 c0;
    public int c1;
    public dw5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final me h0;
    public final fq6 i0;
    public final ew j0;
    public final uo9 k0;
    public final e82 l0;
    public final ImageView m0;
    public final c62 n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public final long t0;
    public final Paint u0;
    public AnimatorSet v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public h82(a52 a52Var, Context context, final h8c h8cVar, boolean z) {
        super(a52Var, h8cVar, context);
        int i;
        this.W = new Paint();
        this.a0 = new RectF();
        this.p0 = true;
        final byte b = 0;
        this.q0 = false;
        this.r0 = false;
        this.s0 = true;
        this.u0 = new Paint();
        this.w0 = true;
        int M = cn.M(120.0f);
        this.K0 = M;
        this.L0 = M;
        this.M0 = -1;
        this.N0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.O0 = 1.0f;
        this.P0 = new int[2];
        this.R0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.U0 = -1.0f;
        this.V0 = new gc(this, (byte) 6);
        this.c1 = -1;
        this.d1 = -1;
        cn.b0();
        a52 a52Var2 = this.d;
        e eVar = a52Var2.n1;
        final yx1 yx1Var = eVar instanceof yx1 ? (yx1) eVar : null;
        long j0 = a52Var2.j0();
        this.t0 = j0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (!z || yx1Var == null || yx1Var.h != null || yx1Var.b8() || uwc.D(yx1Var.j())) {
            this.J0 = (byte) 0;
            i = 0;
        } else {
            this.J0 = (byte) 1;
            i = 1;
        }
        j38.e().b(this, j38.E4);
        j38.e().b(this, j38.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        fq6 fq6Var = this.i0;
        if (fq6Var != null) {
            fq6Var.F();
        }
        e82 e82Var = this.l0;
        if (e82Var != null) {
            e82Var.F();
        }
        this.r0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        c5b a = this.d.k2.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        a.setContentDescription(xo6.M0(2131745395, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = l8c.d5;
        n9c.X(searchField, i2, h8cVar);
        n9c.v(searchField, i2, h8cVar);
        n9c.D(searchField, l8c.Ge, h8cVar);
        new FrameLayout.LayoutParams(-1, cn.M(21.0f)).gravity = 83;
        me meVar = new me((byte) 10, context, (Object) this);
        this.h0 = meVar;
        meVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new ce1(l8c.B0().o()));
        t7 t7Var = new t7(context, null, 0, l8c.u0(l8c.dj, this.c), false, h8cVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(cn.M(10.0f));
        t7Var.setAdditionalYOffset(-cn.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, xo6.M0(2131748326, null), true, false, h8cVar);
        t7Var.d(3, R.drawable.msg_satellite, null, xo6.M0(2131745507, null), true, false, h8cVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, xo6.M0(2131748914, null), true, false, h8cVar);
        t7Var.setContentDescription(xo6.M0(2131754834, null));
        int M2 = cn.M(40.0f);
        int i3 = l8c.fj;
        int u0 = l8c.u0(i3, this.c);
        int i4 = l8c.gj;
        l4a g0 = l8c.g0(M2, u0, l8c.u0(i4, this.c));
        anf.a(t7Var);
        t7Var.setTranslationZ(cn.M(2.0f));
        tk tkVar = d5d.a;
        t7Var.setOutlineProvider(tkVar);
        j9c M3 = n9c.M(i3);
        j9c M4 = n9c.M(i4);
        t7Var.setBackground(g0);
        n9c.j(t7Var, g0, M3, M4, h8cVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        meVar.addView(t7Var, mgf.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new z91(this, (byte) 13));
        t7Var.setDelegate(new w72(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        l4a g02 = l8c.g0(cn.M(40.0f), l8c.u0(i3, this.c), l8c.u0(i4, this.c));
        anf.a(imageView);
        imageView.setTranslationZ(cn.M(2.0f));
        imageView.setOutlineProvider(tkVar);
        j9c M5 = n9c.M(i3);
        j9c M6 = n9c.M(i4);
        imageView.setBackground(g02);
        n9c.j(imageView, g02, M5, M6, h8cVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = l8c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i5, h8cVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(xo6.M0(2131754826, null));
        meVar.addView(imageView, mgf.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new ve1((Object) this, (Object) h8cVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cn.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, mgf.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new x72((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        n9c.s(imageView2, l8c.Q5, h8cVar, mode);
        linearLayout.addView(imageView2, mgf.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = l8c.R5;
        n9c.X(textView, i6, h8cVar);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        ax2.q(17.0f, 1, 2131747745, textView, null);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        n9c.X(l, i6, h8cVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(l, mgf.t(-2, -2, 17, 0, 6, 0, 0));
        ew ewVar = new ew(this, context, h8cVar, (byte) 9);
        this.j0 = ewVar;
        setBlur3Capture(ewVar);
        this.n = true;
        ewVar.setClipToPadding(false);
        fq6 fq6Var2 = new fq6(context, i, j0, true, h8cVar, this.d.S0, false, false);
        this.i0 = fq6Var2;
        ewVar.setAdapter(fq6Var2);
        a52 a52Var3 = this.d;
        fq6Var2.a0 = a52Var3 != null && (a52Var3.L0 || a52Var3.T0);
        ewVar.setItemAnimator(null);
        fq6Var2.O(this.r0, this.q0);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.z1();
        c62 c62Var = new c62(this, ewVar);
        this.n0 = c62Var;
        ewVar.setLayoutManager(c62Var);
        addView(ewVar, mgf.e(-1, -1, 51));
        ewVar.setOnScrollListener(new d82(this, b));
        ewVar.setOnItemClickListener(new io9(this) { // from class: y72
            public final /* synthetic */ h82 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i7, View view2) {
                byte b2 = b;
                h8c h8cVar2 = h8cVar;
                yx1 yx1Var2 = yx1Var;
                h82 h82Var = this.b;
                switch (b2) {
                    case 0:
                        h82Var.n0(yx1Var2, h8cVar2, i7);
                        break;
                    default:
                        h82Var.j0(yx1Var2, h8cVar2, i7);
                        break;
                }
            }
        });
        fq6Var2.P(this.K0);
        addView(meVar, indexOfChild(ewVar), mgf.e(-1, -1, 51));
        iw5 onCreateMapView = ((sye) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        rq2 rq2Var = (rq2) onCreateMapView;
        rq2Var.c = new w72(this);
        rq2Var.d = new g31((Object) this, (Object) h8cVar, (byte) 24);
        new Thread(new z72(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        meVar.addView(imageView3, mgf.e(28, 48, 49));
        uo9 uo9Var = new uo9(context, h8cVar);
        this.k0 = uo9Var;
        uo9Var.setSections(true);
        uo9Var.setClipToPadding(false);
        uo9Var.setVisibility(8);
        uo9Var.setLayoutManager(new di6(1, false));
        e82 e82Var2 = new e82(this, context, h8cVar, this.d.S0);
        this.l0 = e82Var2;
        e82Var2.n = new w72(this);
        uo9Var.setItemAnimator(null);
        addView(uo9Var, mgf.e(-1, -1, 51));
        a(uo9Var);
        if (this.d.K4 != null) {
            this.S = new cy6(new v72(this, (byte) 9));
        }
        final byte b2 = 1;
        uo9Var.setOnScrollListener(new d82(this, b2));
        uo9Var.setOnItemClickListener(new io9(this) { // from class: y72
            public final /* synthetic */ h82 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i7, View view2) {
                byte b22 = b2;
                h8c h8cVar2 = h8cVar;
                yx1 yx1Var2 = yx1Var;
                h82 h82Var = this.b;
                switch (b22) {
                    case 0:
                        h82Var.n0(yx1Var2, h8cVar2, i7);
                        break;
                    default:
                        h82Var.j0(yx1Var2, h8cVar2, i7);
                        break;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        g0();
        return cn.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!g0()) {
            return getMinBottomInset();
        }
        return cn.M(8.0f) + getBottomRoom();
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

    private sq6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return cn.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return cn.M(8.0f) + this.d.W.c;
    }

    private lw5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new lw5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new lw5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private pq7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        a52 a52Var = this.d;
        if (a52Var == null || (eVar = a52Var.n1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private hwc getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    public final void A0() {
        if (this.c0 == null || this.h0 == null || getMeasuredHeight() == 0) {
            return;
        }
        ew ewVar = this.j0;
        vp9 N = ewVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            fq6 fq6Var = this.i0;
            int b = fq6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.M0 = bottom - view.getBottom();
                    break;
                }
                if (fq6Var.d(i) != 11) {
                    vp9 N2 = ewVar.N(i);
                    if (N2 == null) {
                        break;
                    } else {
                        bottom = Math.max(bottom, N2.a.getBottom());
                    }
                }
                i++;
            }
        }
        int i2 = this.M0;
        if (i2 < 0) {
            int M = cn.M(66.0f);
            byte b2 = this.J0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? cn.M(66.0f) + M : M;
        }
        int measuredHeight = (ewVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(cn.M(120.0f), measuredHeight - ewVar.getPaddingTop());
        if (measuredHeight2 == this.L0 && max == this.K0) {
            return;
        }
        this.L0 = measuredHeight2;
        this.K0 = max;
        cn.g3(new v72(this, (byte) 3));
    }

    @Override // o42
    public final void B(boolean z) {
        int i;
        this.T0 = z;
        if (z) {
            this.d.getClass();
            i = 0;
        } else {
            i = 8;
        }
        this.Q.setVisibility(i);
    }

    @Override // o42
    public final void C() {
        this.V = false;
        z0();
    }

    @Override // o42
    public final void H() {
        a52 a52Var = this.d;
        this.i0.X = (a52Var == null || a52Var.J) ? false : true;
    }

    @Override // o42
    public final void I(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override // o42
    public final void L() {
        iw5 iw5Var = this.c0;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).A();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override // o42
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        if (a52Var.k2.Q || a52Var.B2.J() > cn.M(20.0f)) {
            a52Var.M = false;
            i3 = 0;
        } else {
            i3 = (a52Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            a52Var.M = true;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override // o42
    public final void N() {
        iw5 iw5Var = this.c0;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).B();
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override // o42
    public final void R(p00 p00Var) {
        this.O0 = p00Var.v;
        s0();
    }

    @Override // o42
    public final void T(o42 o42Var) {
        setHeaderTitle(xo6.M0(2131745009, null));
        byte b = 1;
        if (((wga) ((rq2) this.c0).b).getParent() == null) {
            wga wgaVar = (wga) ((rq2) this.c0).b;
            FrameLayout.LayoutParams e = mgf.e(-1, cn.M(10.0f) + this.K0, 51);
            me meVar = this.h0;
            meVar.addView(wgaVar, 0, e);
            meVar.addView(this.g0, 1, mgf.c(-1.0f, -1));
        }
        this.V = true;
        iw5 iw5Var = this.c0;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).B();
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        this.B0 = true;
        r0();
        z0();
        sc5 sc5Var = this.b0;
        if (sc5Var != null) {
            try {
                sc5Var.k(true);
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
        f0();
        cn.h3(new v72(this, b), this.d.g3.K() ? 200L : 0L);
        this.n0.g1(0, 0);
        x0();
    }

    @Override // o42
    public final void V() {
        this.j0.E0(0);
    }

    @Override // o42
    public final boolean Z() {
        return false;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.h5));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.Bi));
        hashSet.add(Integer.valueOf(l8c.Xi));
        hashSet.add(Integer.valueOf(l8c.aj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
    }

    @Override // o42
    public final void b0(js jsVar) {
        jsVar.a(this.S0);
        jsVar.d(this.R);
        jsVar.d(this.U);
        TextureView textureView = this.T;
        jsVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(dw5 dw5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        sc5 sc5Var = this.b0;
        bm2 bm2Var = new bm2(this, obj, (byte) 14);
        ct4 ct4Var = sc5Var.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        lo4 lo4Var = new lo4((Object) bm2Var, (byte) 8);
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            qxd qxdVar = new qxd(lo4Var);
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            j9e.c(R, qxdVar);
            qyeVar.V(R, 6);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void d0() {
        me meVar;
        if (this.c0 == null || (meVar = this.h0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) meVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.L0;
            if (i != i2) {
                layoutParams.height = i2;
                meVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((wga) ((rq2) this.c0).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
            layoutParams2.height = getMapContentHeight() - this.Z0;
            ((wga) ((rq2) this.c0).b).setLayoutParams(layoutParams2);
        }
        this.i0.P(this.K0);
        ew ewVar = this.j0;
        vp9 N = ewVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                view.getLayoutParams().height = this.K0;
                view.requestLayout();
            }
        }
        c62 c62Var = this.n0;
        c62Var.M = 0;
        c62Var.o1();
        ewVar.requestLayout();
        x0();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.E4;
        fq6 fq6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            t0();
            if (fq6Var != null) {
                fq6Var.O(this.r0, this.q0);
            }
            sc5 sc5Var = this.b0;
            if (sc5Var != null) {
                try {
                    sc5Var.k(true);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        } else if (i == j38.F4) {
            this.r0 = true;
            this.q0 = false;
            if (fq6Var != null) {
                fq6Var.O(true, false);
            }
        }
        f0();
        if (this.T0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
    }

    public final void e0() {
        t7 t7Var = this.N;
        if (t7Var != null) {
            t7Var.setIconColor(l8c.u0(l8c.dj, this.c));
            this.N.I(l8c.u0(l8c.A8, this.c));
            this.N.O(l8c.u0(l8c.z8, this.c), true);
            this.N.O(l8c.u0(l8c.y8, this.c), false);
        }
        if (this.b0 != null) {
            boolean z = l8c.I.o() || cn.B(l8c.u0(l8c.X5, this.c)) < 0.721f;
            boolean z2 = this.o0;
            if (z) {
                if (z2) {
                    return;
                }
                this.o0 = true;
                this.b0.i(((sye) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    @Override // o42
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.O, false);
        me meVar = this.h0;
        if (meVar != null && meVar.getVisibility() == 0 && meVar.getAlpha() > 0.0f) {
            float x = meVar.getX();
            float y = meVar.getY();
            float measuredWidth = x + meVar.getMeasuredWidth();
            float measuredHeight = (meVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = l8c.u0(l8c.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    iw5 iw5Var = this.c0;
                    wga wgaVar = iw5Var != null ? (wga) ((rq2) iw5Var).b : null;
                    if (wgaVar != null && wgaVar.getParent() == meVar && wgaVar.getVisibility() == 0 && wgaVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, wgaVar, false);
                        } else if (this.S != null) {
                            float x2 = wgaVar.getX() + x;
                            float y2 = wgaVar.getY() + y;
                            float x3 = wgaVar.getX() + x + wgaVar.getWidth();
                            float y3 = wgaVar.getY() + y + wgaVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, wgaVar.getAlpha());
                        }
                    }
                    h(canvas2, rectF, this.g0, false);
                    h(canvas2, rectF, this.m0, false);
                }
                canvas2.restore();
                h(canvas2, rectF, this.j0, false);
                h(canvas2, rectF, this.k0, false);
            }
        }
        canvas2 = canvas;
        h(canvas2, rectF, this.j0, false);
        h(canvas2, rectF, this.k0, false);
    }

    public final void f0() {
        if (getMeasuredHeight() == 0 || this.c0 == null) {
            return;
        }
        int N0 = this.d.N0();
        ew ewVar = this.j0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ewVar.getLayoutParams();
        layoutParams.topMargin = N0;
        ewVar.setLayoutParams(layoutParams);
        me meVar = this.h0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) meVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.L0;
        meVar.setLayoutParams(layoutParams2);
        uo9 uo9Var = this.k0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) uo9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        uo9Var.setLayoutParams(layoutParams3);
        int i = this.K0;
        fq6 fq6Var = this.i0;
        fq6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((wga) ((rq2) this.c0).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = cn.M(10.0f) + this.L0;
            ((wga) ((rq2) this.c0).b).setLayoutParams(layoutParams4);
        }
        fq6Var.f();
        x0();
    }

    public final boolean g0() {
        u32 u32Var = this.d.E2;
        return (u32Var == null || u32Var.getVisibility() == 8) ? false : true;
    }

    @Override // o42
    public int getButtonsHideOffset() {
        return cn.M(56.0f);
    }

    @Override // o42
    public int getCurrentItemTop() {
        ew ewVar = this.j0;
        if (ewVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        eo9 eo9Var = (eo9) ewVar.N(0);
        return cn.M(56.0f) + (eo9Var != null ? Math.max((int) eo9Var.a.getY(), 0) : 0);
    }

    @Override // o42
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override // o42
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override // o42
    public int getSheetTopMoveDelta() {
        return cn.M(11.0f);
    }

    @Override // o42
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        m30 m30Var = new m30(this, (byte) 3);
        arrayList.add(new p9c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        int i = l8c.u5;
        ew ewVar = this.j0;
        arrayList.add(new p9c(ewVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        c5b c5bVar = this.Q;
        arrayList.add(new p9c(c5bVar != null ? c5bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        int i2 = l8c.fj;
        ImageView imageView = this.M;
        arrayList.add(new p9c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.gj;
        arrayList.add(new p9c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        int i4 = l8c.dj;
        t7 t7Var = this.N;
        arrayList.add(new p9c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new p9c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.bj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.cj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hj));
        arrayList.add(new p9c(ewVar, 393216, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Wi));
        arrayList.add(new p9c(ewVar, 393216, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Zi));
        arrayList.add(new p9c(ewVar, 393248, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Vi));
        arrayList.add(new p9c(ewVar, 393248, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Yi));
        arrayList.add(new p9c(ewVar, 196608, new Class[]{tq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.zi));
        return arrayList;
    }

    public final void h0(sc5 sc5Var) {
        PackageManager packageManager;
        this.b0 = sc5Var;
        byte b = 4;
        v72 v72Var = new v72(this, b);
        ct4 ct4Var = sc5Var.a;
        g75 g75Var = new g75((Object) v72Var, (byte) 8);
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            qxd qxdVar = new qxd(g75Var, (char) 0);
            Parcel R = qyeVar.R();
            j9e.c(R, qxdVar);
            qyeVar.V(R, 42);
            if (l8c.I.o() || cn.B(l8c.u0(l8c.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((sye) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                this.b0.g().U0();
                this.b0.g().V0();
                this.b0.g().T0();
                this.b0.l(new w72(this));
                sc5 sc5Var2 = this.b0;
                v72 v72Var2 = new v72(this, (byte) 5);
                ct4 ct4Var2 = sc5Var2.a;
                byte b2 = 6;
                g75 g75Var2 = new g75(v72Var2, b2);
                ct4Var2.getClass();
                try {
                    qye qyeVar2 = (qye) ct4Var2.b;
                    qxd qxdVar2 = new qxd(g75Var2, (byte) 0, false);
                    Parcel R2 = qyeVar2.R();
                    j9e.c(R2, qxdVar2);
                    qyeVar2.V(R2, 99);
                    sc5 sc5Var3 = this.b0;
                    b82 b82Var = new b82(this, (byte) 1);
                    ct4 ct4Var3 = sc5Var3.a;
                    g75 g75Var3 = new g75(b82Var, b);
                    ct4Var3.getClass();
                    try {
                        qye qyeVar3 = (qye) ct4Var3.b;
                        qxd qxdVar3 = new qxd(g75Var3, (byte) 0);
                        Parcel R3 = qyeVar3.R();
                        j9e.c(R3, qxdVar3);
                        qyeVar3.V(R3, 36);
                        this.b0.m(new b02((byte) 10));
                        t0();
                        cn.h3(new v72(this, b2), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = l8c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, l8c.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.X = xo6.M0(2131749186, null);
                                    alertDialog$Builder.j(xo6.M0(2131751729, null), new w72(this));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                tk4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        uod.k(e3);
                    }
                } catch (RemoteException e4) {
                    uod.k(e4);
                }
            }
        } catch (RemoteException e5) {
            uod.k(e5);
        }
    }

    public final void i0(iw5 iw5Var) {
        if (this.c0 == null || getParentActivity() == null) {
            return;
        }
        try {
            ((rq2) iw5Var).x();
            ((sye) a.j()).initializeMaps(a.b);
            ((rq2) this.c0).m(new b82(this, (byte) 0));
            this.A0 = true;
            if (this.B0) {
                ((rq2) this.c0).B();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // o42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.h0);
        iw5 iw5Var = this.c0;
        arrayList.add(iw5Var != null ? (wga) ((rq2) iw5Var).b : null);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(yx1 yx1Var, h8c h8cVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            a52 a52Var = this.d;
            if (b != 7) {
                a52Var.k2.y(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.I0 != null) {
                if (yx1Var != null && yx1Var.b8()) {
                    el.I(getParentActivity(), yx1Var.a(), new a82(this, H, (byte) 0), h8cVar);
                } else {
                    this.I0.b(H, this.J0, true, 0, 0L);
                    a52Var.V(true);
                }
            }
        }
    }

    @Override // o42
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(h8c h8cVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            el.A(getParentActivity()).show();
            return;
        }
        if (this.C0 == null || this.b0 == null) {
            return;
        }
        int i = l8c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.M;
        n9c.s(imageView, i, h8cVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.i0.L(null);
        this.G0 = false;
        c0(((sye) a.j()).newCameraUpdateLatLng(new lw5(this.C0.getLatitude(), this.C0.getLongitude())));
    }

    @Override // o42
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(yx1 yx1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, h8c h8cVar, Long l) {
        if (yx1Var != null && yx1Var.b8()) {
            el.I(getParentActivity(), yx1Var.a(), new eg((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), h8cVar);
            return;
        }
        this.I0.b(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void m0(yx1 yx1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, h8c h8cVar) {
        byte b = 1;
        if (yx1Var != null && yx1Var.b8()) {
            el.I(getParentActivity(), yx1Var.a(), new a82(this, tL_messageMediaVenue, b), h8cVar);
        } else {
            this.I0.b(tL_messageMediaVenue, this.J0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void n0(yx1 yx1Var, h8c h8cVar, int i) {
        h82 h82Var;
        yx1 yx1Var2;
        h8c h8cVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        fq6 fq6Var = this.i0;
        a52 a52Var = this.d;
        byte b = 1;
        byte b2 = this.J0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = fq6Var.Y) != null) {
                this.I0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                a52Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = fq6Var.Z) != null) {
                this.I0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                a52Var.V(true);
                return;
            } else {
                h82Var = this;
                yx1Var2 = yx1Var;
                h8cVar2 = h8cVar;
            }
        } else {
            if (i == 1) {
                if (this.I0 == null || this.D0 == null) {
                    if (this.r0) {
                        el.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = cn.c0(this.D0.getLatitude());
                    tL_messageMediaGeo.geo._long = cn.c0(this.D0.getLongitude());
                    el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + 1, new gx0((Object) this, (Object) yx1Var, (Object) tL_messageMediaGeo, (Object) h8cVar, (byte) 4));
                    return;
                }
            }
            h82Var = this;
            yx1Var2 = yx1Var;
            h8cVar2 = h8cVar;
            if (i == 2 && b2 == 1) {
                sq6 locationController = h82Var.getLocationController();
                long j = h82Var.t0;
                if (locationController.i(j)) {
                    h82Var.getLocationController().k(j);
                    a52Var.V(true);
                    return;
                } else if (h82Var.C0 == null && h82Var.r0) {
                    el.A(h82Var.getParentActivity()).show();
                    return;
                } else {
                    if (h82Var.I0 == null || h82Var.getParentActivity() == null || h82Var.C0 == null) {
                        return;
                    }
                    el.B(h82Var.getParentActivity(), false, km3.D(j) ? a52Var.n1.getMessagesController().a2(Long.valueOf(j)) : null, new ei1(h82Var, b), h82Var.c).show();
                    return;
                }
            }
        }
        Object I = fq6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + 1, new gx0((Object) h82Var, (Object) yx1Var2, I, (Object) h8cVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        a52 a52Var = this.d;
        if (a52Var == null || a52Var.n1 == null) {
            return;
        }
        u0(location);
        fq6 fq6Var = this.i0;
        if (fq6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
            fq6Var.L(this.D0);
        }
        getLocationController().n(location, this.s0);
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.V0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.V0);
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

    public final /* synthetic */ void q0() {
        Activity parentActivity;
        if (!this.w0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.w0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        fq6 fq6Var = this.i0;
        a52 a52Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!a52Var.S0 || a52Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.q0 = true;
            if (fq6Var != null) {
                fq6Var.O(this.r0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !a52Var.S0 || a52Var.B4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.q0 = true;
        if (fq6Var != null) {
            fq6Var.O(this.r0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, j38.o3);
    }

    @Override // o42
    public final int r() {
        return 1;
    }

    public final void r0() {
        SurfaceView surfaceView;
        iw5 iw5Var;
        if (this.S == null || this.c0 == null || this.U) {
            return;
        }
        TextureView textureView = this.T;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (iw5Var = this.c0) != null)) {
            wga wgaVar = (wga) ((rq2) iw5Var).b;
            TextureView textureView2 = (TextureView) cy6.b(wgaVar, TextureView.class);
            this.T = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) cy6.b(wgaVar, SurfaceView.class) : null;
            cy6 cy6Var = this.S;
            if (cy6Var.d != surfaceView2) {
                cy6Var.d = surfaceView2;
                cy6Var.c();
            }
            TextureView textureView3 = this.T;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof g82)) {
                    this.T.setSurfaceTextureListener(new g82(this, surfaceTextureListener));
                }
            }
            if (this.T == null && surfaceView2 == null && this.b0 != null) {
                this.U = true;
                o();
            }
            z0();
        }
        TextureView textureView4 = this.T;
        if (textureView4 == null) {
            this.S.c();
        } else if (textureView4 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (surfaceTextureListener2 instanceof g82) {
                return;
            }
            this.T.setSurfaceTextureListener(new g82(this, surfaceTextureListener2));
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
        me meVar;
        ew ewVar;
        int i;
        int M;
        sc5 sc5Var;
        lw5 lw5Var;
        if (this.c0 == null || (meVar = this.h0) == null || (ewVar = this.j0) == null) {
            return;
        }
        byte b = 0;
        vp9 N = ewVar.N(0);
        int top = N != null ? N.a.getTop() + ewVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((wga) ((rq2) this.c0).b).getVisibility() == 0) {
                ((wga) ((rq2) this.c0).b).setVisibility(4);
                meVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((wga) ((rq2) this.c0).b).getVisibility() == 4) {
            ((wga) ((rq2) this.c0).b).setVisibility(0);
            meVar.setVisibility(0);
            z0();
        }
        float f = top;
        if (this.O0 < 1.0f) {
            int[] iArr = this.P0;
            getLocationInWindow(iArr);
            f = Math.min(top, cn.Y1(this.O0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, N.a.getTop()) + ewVar.getTop()) - max;
        int min = (Math.min(this.N0, ewVar.getMeasuredHeight()) + ewVar.getTop()) - max;
        this.Q0 = cn.M(32.0f) + max2;
        this.R0 = min;
        this.S0 = Math.max(0, this.L0 - (getMeasuredHeight() - max));
        float f2 = max;
        meVar.setTranslationY(f2);
        meVar.invalidate();
        this.N.setTranslationY(max2);
        this.M.setTranslationY(-Math.max(0, this.L0 - min));
        int top2 = ewVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((ewVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.b1) {
            this.b1 = ceil;
            cn.g3(new v72(this, b));
        }
        float x = yz6.x(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = x - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.T == null && !this.U && this.c0 != null) {
            SurfaceView surfaceView = this.a1;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.a1 = (SurfaceView) cy6.b((wga) ((rq2) this.c0).b, SurfaceView.class);
            }
            if (this.a1 != null) {
                i = Math.max(0, (int) Math.ceil(((cn.M(12.0f) * this.O0) + f2) - f4));
                if (i != this.Z0) {
                    this.Z0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((wga) ((rq2) this.c0).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((wga) ((rq2) this.c0).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((wga) ((rq2) this.c0).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (x - f2)) - cn.M(48.0f);
                if (M != this.E0) {
                    this.E0 = M;
                    this.m0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((wga) ((rq2) this.c0).b).getMeasuredHeight() > 0 ? ((wga) ((rq2) this.c0).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                sc5Var = this.b0;
                if (sc5Var == null) {
                    int i4 = this.c1;
                    if (i3 == i4 && max4 == this.d1) {
                        return;
                    }
                    if (i4 < 0) {
                        lw5Var = getMapTarget();
                    } else if (ceil2 == this.W0 || this.X0) {
                        lw5Var = null;
                    } else {
                        sc5Var.d();
                        lw5Var = (lw5) this.b0.d().b;
                    }
                    this.W0 = ceil2;
                    this.c1 = i3;
                    this.d1 = max4;
                    this.b0.n(0, cn.M(6.0f) + i3, 0, cn.M(6.0f) + max4);
                    if (lw5Var != null) {
                        this.b0.h(((sye) a.j()).newCameraUpdateLatLng(lw5Var));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        i = 0;
        if (i != this.Z0) {
        }
        float f52 = i;
        ((wga) ((rq2) this.c0).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (x - f2)) - cn.M(48.0f);
        if (M != this.E0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        sc5Var = this.b0;
        if (sc5Var == null) {
        }
    }

    public void setDelegate(f82 f82Var) {
        this.I0 = f82Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    public final void t0() {
        h82 h82Var;
        a52 a52Var = this.d;
        if (!a52Var.S0) {
            Location lastLocation = getLastLocation();
            this.C0 = lastLocation;
            u0(lastLocation);
            return;
        }
        byte b = 2;
        if (a52Var.C4 != null) {
            cn.g3(new v72(this, b));
            return;
        }
        if (this.r0) {
            cn.g3(new v72(this, (byte) 8));
            return;
        }
        File file = a52Var.B4;
        boolean z = a52Var.A4;
        if (file != null) {
            if (!z) {
                h82Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    cn.g3(new c12(h82Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = h82Var.getLastLocation();
                h82Var.C0 = lastLocation2;
                h82Var.u0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        cn.g3(new t2b(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        h82Var = this;
        Location lastLocation22 = h82Var.getLastLocation();
        h82Var.C0 = lastLocation22;
        h82Var.u0(lastLocation22);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            sc5 sc5Var = this.b0;
            fq6 fq6Var = this.i0;
            if (sc5Var == null) {
                fq6Var.M(location2);
                return;
            }
            lw5 lw5Var = new lw5(location.getLatitude(), location.getLongitude());
            if (fq6Var != null) {
                fq6Var.M(this.C0);
            }
            if (this.G0) {
                return;
            }
            this.D0 = new Location(location);
            if (this.H0) {
                c0(((sye) a.j()).newCameraUpdateLatLng(lw5Var));
                return;
            }
            this.H0 = true;
            this.b0.h(((sye) a.j()).newCameraUpdateLatLngZoom(lw5Var, this.b0.e() - 4.0f));
        }
    }

    @Override // e8c
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        c5b c5bVar = this.Q;
        if (c5bVar != null) {
            try {
                if (c5bVar.getSearchField() != null) {
                    c5bVar.getSearchField().setCursorColor(l8c.u0(l8c.d5, this.c));
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
    }

    public final void w0(double d, double d2) {
        dw5 newCameraUpdateLatLngZoom;
        if (this.b0 != null) {
            if (d == 0.0d || d2 == 0.0d) {
                Location location = new Location("");
                this.C0 = location;
                location.reset();
                this.C0.setLatitude(d);
                this.C0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.D0 = location2;
                location2.reset();
                this.D0.setLatitude(d);
                this.D0.setLongitude(d2);
            }
            lw5 lw5Var = new lw5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((sye) a.j()).newCameraUpdateLatLngZoom(lw5Var, this.b0.f());
            } else {
                newCameraUpdateLatLngZoom = ((sye) a.j()).newCameraUpdateLatLngZoom(lw5Var, this.b0.e() - 4.0f);
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            fq6 fq6Var = this.i0;
            if (d == 0.0d || d2 == 0.0d) {
                fq6Var.M(this.C0);
            } else {
                fq6Var.L(this.D0);
            }
            fq6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.G0 = true;
        }
    }

    @Override // o42
    public final void x() {
        j38.e().n(this, j38.E4);
        j38.e().n(this, j38.F4);
        this.R = true;
        me meVar = this.h0;
        if (meVar != null) {
            meVar.invalidate();
        }
        cy6 cy6Var = this.S;
        if (cy6Var != null) {
            cy6Var.i = true;
            cy6Var.g = false;
            cy6Var.f();
            cy6Var.d = null;
            cy6Var.e = null;
            cy6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof g82)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((g82) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            sc5 sc5Var = this.b0;
            if (sc5Var != null) {
                sc5Var.k(false);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        iw5 iw5Var = this.c0;
        a52 a52Var = this.d;
        if (iw5Var != null) {
            ((wga) ((rq2) iw5Var).b).setTranslationY((-a52Var.b.getHeight()) * 3);
        }
        try {
            iw5 iw5Var2 = this.c0;
            if (iw5Var2 != null) {
                ((rq2) iw5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            iw5 iw5Var3 = this.c0;
            if (iw5Var3 != null) {
                ((rq2) iw5Var3).y();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        fq6 fq6Var = this.i0;
        if (fq6Var != null) {
            fq6Var.F();
        }
        e82 e82Var = this.l0;
        if (e82Var != null) {
            e82Var.F();
        }
        a52Var.k2.y(true);
        a52Var.k2.E().removeView(this.Q);
    }

    public final void x0() {
        me meVar;
        if (this.c0 == null || (meVar = this.h0) == null) {
            return;
        }
        ew ewVar = this.j0;
        vp9 N = ewVar.N(0);
        if (N != null) {
            N.a.getTop();
        } else {
            meVar.getMeasuredHeight();
        }
        int i = this.M0;
        if (i < 0) {
            int M = cn.M(66.0f);
            byte b = this.J0;
            i = (b == 1 || b == 7 || b == 8) ? cn.M(66.0f) + M : M;
        }
        int measuredHeight = (ewVar.getMeasuredHeight() - getBottomInset()) - i;
        this.N0 = measuredHeight;
        if (N != null) {
            int bottom = measuredHeight - N.a.getBottom();
            int childCount = ewVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ewVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        s0();
    }

    @Override // o42
    public final boolean y() {
        x();
        return false;
    }

    public final void y0() {
        boolean z = this.x0;
        LinearLayout linearLayout = this.O;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.z0;
        uo9 uo9Var = this.k0;
        if (!z2) {
            uo9Var.setEmptyView(linearLayout);
        } else {
            uo9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        iw5 iw5Var;
        me meVar;
        cy6 cy6Var = this.S;
        if (cy6Var == null || (iw5Var = this.c0) == null) {
            return;
        }
        wga wgaVar = (wga) ((rq2) iw5Var).b;
        boolean z = this.T == null && !this.U && this.V && this.B0 && !this.R && (meVar = this.h0) != null && ka5.f().a && meVar.getVisibility() == 0 && wgaVar.getParent() != null && wgaVar.getVisibility() == 0;
        if (cy6Var.g != z) {
            cy6Var.g = z;
            if (z) {
                cy6Var.c();
            } else {
                cy6Var.f();
            }
        }
    }
}
