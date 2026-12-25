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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f82 extends m42 implements w6c, r28 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public d82 I0;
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
    public final c4b Q;
    public int Q0;
    public boolean R;
    public int R0;
    public ux6 S;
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
    public pc5 b0;
    public int b1;
    public ew5 c0;
    public int c1;
    public zv5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final me h0;
    public final cq6 i0;
    public final ew j0;
    public final un9 k0;
    public final c82 l0;
    public final ImageView m0;
    public final a62 n0;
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

    public f82(y42 y42Var, Context context, final z6c z6cVar, boolean z) {
        super(y42Var, z6cVar, context);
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
        y42 y42Var2 = this.d;
        e eVar = y42Var2.n1;
        final wx1 wx1Var = eVar instanceof wx1 ? (wx1) eVar : null;
        long j0 = y42Var2.j0();
        this.t0 = j0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (!z || wx1Var == null || wx1Var.h != null || wx1Var.c8() || lvc.D(wx1Var.j())) {
            this.J0 = (byte) 0;
            i = 0;
        } else {
            this.J0 = (byte) 1;
            i = 1;
        }
        v28.e().b(this, v28.E4);
        v28.e().b(this, v28.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        cq6 cq6Var = this.i0;
        if (cq6Var != null) {
            cq6Var.F();
        }
        c82 c82Var = this.l0;
        if (c82Var != null) {
            c82Var.F();
        }
        this.r0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        c4b a = this.d.k2.F().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        a.setContentDescription(uo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = d7c.d5;
        f8c.X(searchField, i2, z6cVar);
        f8c.v(searchField, i2, z6cVar);
        f8c.D(searchField, d7c.Ge, z6cVar);
        new FrameLayout.LayoutParams(-1, cn.M(21.0f)).gravity = 83;
        me meVar = new me((byte) 10, context, (Object) this);
        this.h0 = meVar;
        meVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new ae1(d7c.B0().o()));
        t7 t7Var = new t7(context, null, 0, d7c.u0(d7c.dj, this.c), false, z6cVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(cn.M(10.0f));
        t7Var.setAdditionalYOffset(-cn.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, uo6.M0(2131748329, null), true, false, z6cVar);
        t7Var.d(3, R.drawable.msg_satellite, null, uo6.M0(2131745510, null), true, false, z6cVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, uo6.M0(2131748917, null), true, false, z6cVar);
        t7Var.setContentDescription(uo6.M0(2131754834, null));
        int M2 = cn.M(40.0f);
        int i3 = d7c.fj;
        int u0 = d7c.u0(i3, this.c);
        int i4 = d7c.gj;
        k3a g0 = d7c.g0(M2, u0, d7c.u0(i4, this.c));
        slf.a(t7Var);
        t7Var.setTranslationZ(cn.M(2.0f));
        tk tkVar = s3d.a;
        t7Var.setOutlineProvider(tkVar);
        b8c M3 = f8c.M(i3);
        b8c M4 = f8c.M(i4);
        t7Var.setBackground(g0);
        f8c.j(t7Var, g0, M3, M4, z6cVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        meVar.addView(t7Var, eff.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new x91(this, (byte) 13));
        t7Var.setDelegate(new u72(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        k3a g02 = d7c.g0(cn.M(40.0f), d7c.u0(i3, this.c), d7c.u0(i4, this.c));
        slf.a(imageView);
        imageView.setTranslationZ(cn.M(2.0f));
        imageView.setOutlineProvider(tkVar);
        b8c M5 = f8c.M(i3);
        b8c M6 = f8c.M(i4);
        imageView.setBackground(g02);
        f8c.j(imageView, g02, M5, M6, z6cVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = d7c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i5, z6cVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(uo6.M0(2131754826, null));
        meVar.addView(imageView, eff.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new te1((Object) this, (Object) z6cVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cn.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, eff.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new v72((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        f8c.s(imageView2, d7c.Q5, z6cVar, mode);
        linearLayout.addView(imageView2, eff.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = d7c.R5;
        f8c.X(textView, i6, z6cVar);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        yw2.q(17.0f, 1, 2131747748, textView, null);
        TextView l = hd9.l(linearLayout, textView, eff.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        f8c.X(l, i6, z6cVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(l, eff.t(-2, -2, 17, 0, 6, 0, 0));
        ew ewVar = new ew(this, context, z6cVar, (byte) 9);
        this.j0 = ewVar;
        setBlur3Capture(ewVar);
        this.n = true;
        ewVar.setClipToPadding(false);
        cq6 cq6Var2 = new cq6(context, i, j0, true, z6cVar, this.d.S0, false, false);
        this.i0 = cq6Var2;
        ewVar.setAdapter(cq6Var2);
        y42 y42Var3 = this.d;
        cq6Var2.a0 = y42Var3 != null && (y42Var3.L0 || y42Var3.T0);
        ewVar.setItemAnimator(null);
        cq6Var2.O(this.r0, this.q0);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.z1();
        a62 a62Var = new a62(this, ewVar);
        this.n0 = a62Var;
        ewVar.setLayoutManager(a62Var);
        addView(ewVar, eff.e(-1, -1, 51));
        ewVar.setOnScrollListener(new b82(this, b));
        ewVar.setOnItemClickListener(new in9(this) { // from class: w72
            public final /* synthetic */ f82 b;

            {
                this.b = this;
            }

            @Override // in9
            public final void d(int i7, View view2) {
                byte b2 = b;
                z6c z6cVar2 = z6cVar;
                wx1 wx1Var2 = wx1Var;
                f82 f82Var = this.b;
                switch (b2) {
                    case 0:
                        f82Var.n0(wx1Var2, z6cVar2, i7);
                        break;
                    default:
                        f82Var.j0(wx1Var2, z6cVar2, i7);
                        break;
                }
            }
        });
        cq6Var2.P(this.K0);
        addView(meVar, indexOfChild(ewVar), eff.e(-1, -1, 51));
        ew5 onCreateMapView = ((jxe) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        pq2 pq2Var = (pq2) onCreateMapView;
        pq2Var.c = new u72(this);
        pq2Var.d = new e31((Object) this, (Object) z6cVar, (byte) 24);
        new Thread(new x72(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        meVar.addView(imageView3, eff.e(28, 48, 49));
        un9 un9Var = new un9(context, z6cVar);
        this.k0 = un9Var;
        un9Var.setSections(true);
        un9Var.setClipToPadding(false);
        un9Var.setVisibility(8);
        un9Var.setLayoutManager(new bi6(1, false));
        c82 c82Var2 = new c82(this, context, z6cVar, this.d.S0);
        this.l0 = c82Var2;
        c82Var2.n = new u72(this);
        un9Var.setItemAnimator(null);
        addView(un9Var, eff.e(-1, -1, 51));
        a(un9Var);
        if (this.d.K4 != null) {
            this.S = new ux6(new t72(this, (byte) 9));
        }
        final byte b2 = 1;
        un9Var.setOnScrollListener(new b82(this, b2));
        un9Var.setOnItemClickListener(new in9(this) { // from class: w72
            public final /* synthetic */ f82 b;

            {
                this.b = this;
            }

            @Override // in9
            public final void d(int i7, View view2) {
                byte b22 = b2;
                z6c z6cVar2 = z6cVar;
                wx1 wx1Var2 = wx1Var;
                f82 f82Var = this.b;
                switch (b22) {
                    case 0:
                        f82Var.n0(wx1Var2, z6cVar2, i7);
                        break;
                    default:
                        f82Var.j0(wx1Var2, z6cVar2, i7);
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

    private pq6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return cn.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return cn.M(8.0f) + this.d.W.c;
    }

    private hw5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new hw5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new hw5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private cq7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        y42 y42Var = this.d;
        if (y42Var == null || (eVar = y42Var.n1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private yuc getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    public final void A0() {
        if (this.c0 == null || this.h0 == null || getMeasuredHeight() == 0) {
            return;
        }
        ew ewVar = this.j0;
        vo9 N = ewVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            cq6 cq6Var = this.i0;
            int b = cq6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.M0 = bottom - view.getBottom();
                    break;
                }
                if (cq6Var.d(i) != 11) {
                    vo9 N2 = ewVar.N(i);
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
        cn.g3(new t72(this, (byte) 3));
    }

    @Override // m42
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

    @Override // m42
    public final void C() {
        this.V = false;
        z0();
    }

    @Override // m42
    public final void H() {
        y42 y42Var = this.d;
        this.i0.X = (y42Var == null || y42Var.J) ? false : true;
    }

    @Override // m42
    public final void I(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override // m42
    public final void L() {
        ew5 ew5Var = this.c0;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).A();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override // m42
    public final void M(int i, int i2) {
        int i3;
        y42 y42Var = this.d;
        if (y42Var.k2.Q || y42Var.B2.J() > cn.M(20.0f)) {
            y42Var.M = false;
            i3 = 0;
        } else {
            i3 = (y42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            y42Var.M = true;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override // m42
    public final void N() {
        ew5 ew5Var = this.c0;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).B();
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override // m42
    public final void R(p00 p00Var) {
        this.O0 = p00Var.v;
        s0();
    }

    @Override // m42
    public final void T(m42 m42Var) {
        setHeaderTitle(uo6.M0(2131745012, null));
        byte b = 1;
        if (((xfa) ((pq2) this.c0).b).getParent() == null) {
            xfa xfaVar = (xfa) ((pq2) this.c0).b;
            FrameLayout.LayoutParams e = eff.e(-1, cn.M(10.0f) + this.K0, 51);
            me meVar = this.h0;
            meVar.addView(xfaVar, 0, e);
            meVar.addView(this.g0, 1, eff.c(-1.0f, -1));
        }
        this.V = true;
        ew5 ew5Var = this.c0;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).B();
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        this.B0 = true;
        r0();
        z0();
        pc5 pc5Var = this.b0;
        if (pc5Var != null) {
            try {
                pc5Var.k(true);
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        f0();
        cn.h3(new t72(this, b), this.d.g3.K() ? 200L : 0L);
        this.n0.g1(0, 0);
        x0();
    }

    @Override // m42
    public final void V() {
        this.j0.E0(0);
    }

    @Override // m42
    public final boolean Z() {
        return false;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.h5));
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.Bi));
        hashSet.add(Integer.valueOf(d7c.Xi));
        hashSet.add(Integer.valueOf(d7c.aj));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
    }

    @Override // m42
    public final void b0(js jsVar) {
        jsVar.a(this.S0);
        jsVar.d(this.R);
        jsVar.d(this.U);
        TextureView textureView = this.T;
        jsVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(zv5 zv5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        pc5 pc5Var = this.b0;
        zl2 zl2Var = new zl2(this, obj, (byte) 14);
        at4 at4Var = pc5Var.a;
        pm0 pm0Var = ((mc5) zv5Var).a;
        jo4 jo4Var = new jo4((Object) zl2Var, (byte) 8);
        at4Var.getClass();
        try {
            rjf.i(pm0Var, "CameraUpdate must not be null.");
            hxe hxeVar = (hxe) at4Var.b;
            hx5 hx5Var = pm0Var.a;
            hwd hwdVar = new hwd(jo4Var);
            Parcel R = hxeVar.R();
            a8e.c(R, hx5Var);
            a8e.c(R, hwdVar);
            hxeVar.V(R, 6);
        } catch (RemoteException e) {
            pod.k(e);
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
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.c0).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
            layoutParams2.height = getMapContentHeight() - this.Z0;
            ((xfa) ((pq2) this.c0).b).setLayoutParams(layoutParams2);
        }
        this.i0.P(this.K0);
        ew ewVar = this.j0;
        vo9 N = ewVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                view.getLayoutParams().height = this.K0;
                view.requestLayout();
            }
        }
        a62 a62Var = this.n0;
        a62Var.M = 0;
        a62Var.o1();
        ewVar.requestLayout();
        x0();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.E4;
        cq6 cq6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            t0();
            if (cq6Var != null) {
                cq6Var.O(this.r0, this.q0);
            }
            pc5 pc5Var = this.b0;
            if (pc5Var != null) {
                try {
                    pc5Var.k(true);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        } else if (i == v28.F4) {
            this.r0 = true;
            this.q0 = false;
            if (cq6Var != null) {
                cq6Var.O(true, false);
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
            t7Var.setIconColor(d7c.u0(d7c.dj, this.c));
            this.N.I(d7c.u0(d7c.A8, this.c));
            this.N.O(d7c.u0(d7c.z8, this.c), true);
            this.N.O(d7c.u0(d7c.y8, this.c), false);
        }
        if (this.b0 != null) {
            boolean z = d7c.I.o() || cn.B(d7c.u0(d7c.X5, this.c)) < 0.721f;
            boolean z2 = this.o0;
            if (z) {
                if (z2) {
                    return;
                }
                this.o0 = true;
                this.b0.i(((jxe) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    @Override // m42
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
                int u0 = d7c.u0(d7c.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    ew5 ew5Var = this.c0;
                    xfa xfaVar = ew5Var != null ? (xfa) ((pq2) ew5Var).b : null;
                    if (xfaVar != null && xfaVar.getParent() == meVar && xfaVar.getVisibility() == 0 && xfaVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, xfaVar, false);
                        } else if (this.S != null) {
                            float x2 = xfaVar.getX() + x;
                            float y2 = xfaVar.getY() + y;
                            float x3 = xfaVar.getX() + x + xfaVar.getWidth();
                            float y3 = xfaVar.getY() + y + xfaVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, xfaVar.getAlpha());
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
        un9 un9Var = this.k0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) un9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        un9Var.setLayoutParams(layoutParams3);
        int i = this.K0;
        cq6 cq6Var = this.i0;
        cq6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.c0).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = cn.M(10.0f) + this.L0;
            ((xfa) ((pq2) this.c0).b).setLayoutParams(layoutParams4);
        }
        cq6Var.f();
        x0();
    }

    public final boolean g0() {
        s32 s32Var = this.d.E2;
        return (s32Var == null || s32Var.getVisibility() == 8) ? false : true;
    }

    @Override // m42
    public int getButtonsHideOffset() {
        return cn.M(56.0f);
    }

    @Override // m42
    public int getCurrentItemTop() {
        ew ewVar = this.j0;
        if (ewVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        en9 en9Var = (en9) ewVar.N(0);
        return cn.M(56.0f) + (en9Var != null ? Math.max((int) en9Var.a.getY(), 0) : 0);
    }

    @Override // m42
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override // m42
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override // m42
    public int getSheetTopMoveDelta() {
        return cn.M(11.0f);
    }

    @Override // m42
    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        m30 m30Var = new m30(this, (byte) 3);
        arrayList.add(new h8c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        int i = d7c.u5;
        ew ewVar = this.j0;
        arrayList.add(new h8c(ewVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        c4b c4bVar = this.Q;
        arrayList.add(new h8c(c4bVar != null ? c4bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        int i2 = d7c.fj;
        ImageView imageView = this.M;
        arrayList.add(new h8c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.gj;
        arrayList.add(new h8c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        int i4 = d7c.dj;
        t7 t7Var = this.N;
        arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new h8c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.bj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.cj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.hj));
        arrayList.add(new h8c(ewVar, 393216, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Wi));
        arrayList.add(new h8c(ewVar, 393216, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Zi));
        arrayList.add(new h8c(ewVar, 393248, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Vi));
        arrayList.add(new h8c(ewVar, 393248, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Yi));
        arrayList.add(new h8c(ewVar, 196608, new Class[]{qq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.zi));
        return arrayList;
    }

    public final void h0(pc5 pc5Var) {
        PackageManager packageManager;
        this.b0 = pc5Var;
        t72 t72Var = new t72(this, (byte) 4);
        at4 at4Var = pc5Var.a;
        w55 w55Var = new w55((Object) t72Var, (byte) 9);
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            hwd hwdVar = new hwd(w55Var, (char) 0);
            Parcel R = hxeVar.R();
            a8e.c(R, hwdVar);
            hxeVar.V(R, 42);
            if (d7c.I.o() || cn.B(d7c.u0(d7c.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((jxe) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                this.b0.g().U0();
                this.b0.g().W0();
                this.b0.g().T0();
                this.b0.l(new u72(this));
                pc5 pc5Var2 = this.b0;
                byte b = 5;
                t72 t72Var2 = new t72(this, b);
                at4 at4Var2 = pc5Var2.a;
                w55 w55Var2 = new w55((Object) t72Var2, (byte) 7);
                at4Var2.getClass();
                try {
                    hxe hxeVar2 = (hxe) at4Var2.b;
                    hwd hwdVar2 = new hwd(w55Var2, (byte) 0, false);
                    Parcel R2 = hxeVar2.R();
                    a8e.c(R2, hwdVar2);
                    hxeVar2.V(R2, 99);
                    pc5 pc5Var3 = this.b0;
                    z72 z72Var = new z72(this, (byte) 1);
                    at4 at4Var3 = pc5Var3.a;
                    w55 w55Var3 = new w55(z72Var, b);
                    at4Var3.getClass();
                    try {
                        hxe hxeVar3 = (hxe) at4Var3.b;
                        hwd hwdVar3 = new hwd(w55Var3, (byte) 0);
                        Parcel R3 = hxeVar3.R();
                        a8e.c(R3, hwdVar3);
                        hxeVar3.V(R3, 36);
                        this.b0.m(new zz1((byte) 10));
                        t0();
                        cn.h3(new t72(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = d7c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, d7c.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.X = uo6.M0(2131749189, null);
                                    alertDialog$Builder.j(uo6.M0(2131751729, null), new u72(this));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                rk4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        pod.k(e3);
                    }
                } catch (RemoteException e4) {
                    pod.k(e4);
                }
            }
        } catch (RemoteException e5) {
            pod.k(e5);
        }
    }

    public final void i0(ew5 ew5Var) {
        if (this.c0 == null || getParentActivity() == null) {
            return;
        }
        try {
            ((pq2) ew5Var).x();
            ((jxe) a.j()).initializeMaps(a.b);
            ((pq2) this.c0).m(new z72(this, (byte) 0));
            this.A0 = true;
            if (this.B0) {
                ((pq2) this.c0).B();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // m42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.h0);
        ew5 ew5Var = this.c0;
        arrayList.add(ew5Var != null ? (xfa) ((pq2) ew5Var).b : null);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(wx1 wx1Var, z6c z6cVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            y42 y42Var = this.d;
            if (b != 7) {
                y42Var.k2.z(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.I0 != null) {
                if (wx1Var != null && wx1Var.c8()) {
                    el.I(getParentActivity(), wx1Var.a(), new y72(this, H, (byte) 0), z6cVar);
                } else {
                    this.I0.b(H, this.J0, true, 0, 0L);
                    y42Var.V(true);
                }
            }
        }
    }

    @Override // m42
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(z6c z6cVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            el.A(getParentActivity()).show();
            return;
        }
        if (this.C0 == null || this.b0 == null) {
            return;
        }
        int i = d7c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.M;
        f8c.s(imageView, i, z6cVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.i0.L(null);
        this.G0 = false;
        c0(((jxe) a.j()).newCameraUpdateLatLng(new hw5(this.C0.getLatitude(), this.C0.getLongitude())));
    }

    @Override // m42
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(wx1 wx1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, z6c z6cVar, Long l) {
        if (wx1Var != null && wx1Var.c8()) {
            el.I(getParentActivity(), wx1Var.a(), new eg((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), z6cVar);
            return;
        }
        this.I0.b(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void m0(wx1 wx1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, z6c z6cVar) {
        byte b = 1;
        if (wx1Var != null && wx1Var.c8()) {
            el.I(getParentActivity(), wx1Var.a(), new y72(this, tL_messageMediaVenue, b), z6cVar);
        } else {
            this.I0.b(tL_messageMediaVenue, this.J0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void n0(wx1 wx1Var, z6c z6cVar, int i) {
        f82 f82Var;
        wx1 wx1Var2;
        z6c z6cVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        cq6 cq6Var = this.i0;
        y42 y42Var = this.d;
        byte b = 1;
        byte b2 = this.J0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = cq6Var.Y) != null) {
                this.I0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                y42Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = cq6Var.Z) != null) {
                this.I0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                y42Var.V(true);
                return;
            } else {
                f82Var = this;
                wx1Var2 = wx1Var;
                z6cVar2 = z6cVar;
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
                    el.X(y42Var.Q2, y42Var.j0(), y42Var.e0() + 1, new fx0((Object) this, (Object) wx1Var, (Object) tL_messageMediaGeo, (Object) z6cVar, (byte) 4));
                    return;
                }
            }
            f82Var = this;
            wx1Var2 = wx1Var;
            z6cVar2 = z6cVar;
            if (i == 2 && b2 == 1) {
                pq6 locationController = f82Var.getLocationController();
                long j = f82Var.t0;
                if (locationController.i(j)) {
                    f82Var.getLocationController().k(j);
                    y42Var.V(true);
                    return;
                } else if (f82Var.C0 == null && f82Var.r0) {
                    el.A(f82Var.getParentActivity()).show();
                    return;
                } else {
                    if (f82Var.I0 == null || f82Var.getParentActivity() == null || f82Var.C0 == null) {
                        return;
                    }
                    el.B(f82Var.getParentActivity(), false, im3.D(j) ? y42Var.n1.getMessagesController().b2(Long.valueOf(j)) : null, new ci1(f82Var, b), f82Var.c).show();
                    return;
                }
            }
        }
        Object I = cq6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            el.X(y42Var.Q2, y42Var.j0(), y42Var.e0() + 1, new fx0((Object) f82Var, (Object) wx1Var2, I, (Object) z6cVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        y42 y42Var = this.d;
        if (y42Var == null || y42Var.n1 == null) {
            return;
        }
        v0(location);
        cq6 cq6Var = this.i0;
        if (cq6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
            cq6Var.L(this.D0);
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
        cq6 cq6Var = this.i0;
        y42 y42Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!y42Var.S0 || y42Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.q0 = true;
            if (cq6Var != null) {
                cq6Var.O(this.r0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !y42Var.S0 || y42Var.B4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.q0 = true;
        if (cq6Var != null) {
            cq6Var.O(this.r0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, v28.o3);
    }

    @Override // m42
    public final int r() {
        return 1;
    }

    public final void r0() {
        SurfaceView surfaceView;
        ew5 ew5Var;
        if (this.S == null || this.c0 == null || this.U) {
            return;
        }
        TextureView textureView = this.T;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (ew5Var = this.c0) != null)) {
            xfa xfaVar = (xfa) ((pq2) ew5Var).b;
            TextureView textureView2 = (TextureView) ux6.b(xfaVar, TextureView.class);
            this.T = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) ux6.b(xfaVar, SurfaceView.class) : null;
            ux6 ux6Var = this.S;
            if (ux6Var.d != surfaceView2) {
                ux6Var.d = surfaceView2;
                ux6Var.c();
            }
            TextureView textureView3 = this.T;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof e82)) {
                    this.T.setSurfaceTextureListener(new e82(this, surfaceTextureListener));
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
            if (surfaceTextureListener2 instanceof e82) {
                return;
            }
            this.T.setSurfaceTextureListener(new e82(this, surfaceTextureListener2));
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
        pc5 pc5Var;
        hw5 hw5Var;
        if (this.c0 == null || (meVar = this.h0) == null || (ewVar = this.j0) == null) {
            return;
        }
        byte b = 0;
        vo9 N = ewVar.N(0);
        int top = N != null ? N.a.getTop() + ewVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((xfa) ((pq2) this.c0).b).getVisibility() == 0) {
                ((xfa) ((pq2) this.c0).b).setVisibility(4);
                meVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((xfa) ((pq2) this.c0).b).getVisibility() == 4) {
            ((xfa) ((pq2) this.c0).b).setVisibility(0);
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
            cn.g3(new t72(this, b));
        }
        float y = jz6.y(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = y - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.T == null && !this.U && this.c0 != null) {
            SurfaceView surfaceView = this.a1;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.a1 = (SurfaceView) ux6.b((xfa) ((pq2) this.c0).b, SurfaceView.class);
            }
            if (this.a1 != null) {
                i = Math.max(0, (int) Math.ceil(((cn.M(12.0f) * this.O0) + f2) - f4));
                if (i != this.Z0) {
                    this.Z0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.c0).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((xfa) ((pq2) this.c0).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((xfa) ((pq2) this.c0).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (y - f2)) - cn.M(48.0f);
                if (M != this.E0) {
                    this.E0 = M;
                    this.m0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((xfa) ((pq2) this.c0).b).getMeasuredHeight() > 0 ? ((xfa) ((pq2) this.c0).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                pc5Var = this.b0;
                if (pc5Var == null) {
                    int i4 = this.c1;
                    if (i3 == i4 && max4 == this.d1) {
                        return;
                    }
                    if (i4 < 0) {
                        hw5Var = getMapTarget();
                    } else if (ceil2 == this.W0 || this.X0) {
                        hw5Var = null;
                    } else {
                        pc5Var.d();
                        hw5Var = (hw5) this.b0.d().b;
                    }
                    this.W0 = ceil2;
                    this.c1 = i3;
                    this.d1 = max4;
                    this.b0.n(0, cn.M(6.0f) + i3, 0, cn.M(6.0f) + max4);
                    if (hw5Var != null) {
                        this.b0.h(((jxe) a.j()).newCameraUpdateLatLng(hw5Var));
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
        ((xfa) ((pq2) this.c0).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (y - f2)) - cn.M(48.0f);
        if (M != this.E0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        pc5Var = this.b0;
        if (pc5Var == null) {
        }
    }

    public void setDelegate(d82 d82Var) {
        this.I0 = d82Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    public final void t0() {
        f82 f82Var;
        y42 y42Var = this.d;
        if (!y42Var.S0) {
            Location lastLocation = getLastLocation();
            this.C0 = lastLocation;
            v0(lastLocation);
            return;
        }
        byte b = 2;
        if (y42Var.C4 != null) {
            cn.g3(new t72(this, b));
            return;
        }
        if (this.r0) {
            cn.g3(new t72(this, (byte) 8));
            return;
        }
        File file = y42Var.B4;
        boolean z = y42Var.A4;
        if (file != null) {
            if (!z) {
                f82Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    cn.g3(new a12(f82Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = f82Var.getLastLocation();
                f82Var.C0 = lastLocation2;
                f82Var.v0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        cn.g3(new t1b(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        f82Var = this;
        Location lastLocation22 = f82Var.getLastLocation();
        f82Var.C0 = lastLocation22;
        f82Var.v0(lastLocation22);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        c4b c4bVar = this.Q;
        if (c4bVar != null) {
            try {
                if (c4bVar.getSearchField() != null) {
                    c4bVar.getSearchField().setCursorColor(d7c.u0(d7c.d5, this.c));
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            pc5 pc5Var = this.b0;
            cq6 cq6Var = this.i0;
            if (pc5Var == null) {
                cq6Var.M(location2);
                return;
            }
            hw5 hw5Var = new hw5(location.getLatitude(), location.getLongitude());
            if (cq6Var != null) {
                cq6Var.M(this.C0);
            }
            if (this.G0) {
                return;
            }
            this.D0 = new Location(location);
            if (this.H0) {
                c0(((jxe) a.j()).newCameraUpdateLatLng(hw5Var));
                return;
            }
            this.H0 = true;
            this.b0.h(((jxe) a.j()).newCameraUpdateLatLngZoom(hw5Var, this.b0.e() - 4.0f));
        }
    }

    public final void w0(double d, double d2) {
        zv5 newCameraUpdateLatLngZoom;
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
            hw5 hw5Var = new hw5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((jxe) a.j()).newCameraUpdateLatLngZoom(hw5Var, this.b0.f());
            } else {
                newCameraUpdateLatLngZoom = ((jxe) a.j()).newCameraUpdateLatLngZoom(hw5Var, this.b0.e() - 4.0f);
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            cq6 cq6Var = this.i0;
            if (d == 0.0d || d2 == 0.0d) {
                cq6Var.M(this.C0);
            } else {
                cq6Var.L(this.D0);
            }
            cq6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.G0 = true;
        }
    }

    @Override // m42
    public final void x() {
        v28.e().n(this, v28.E4);
        v28.e().n(this, v28.F4);
        this.R = true;
        me meVar = this.h0;
        if (meVar != null) {
            meVar.invalidate();
        }
        ux6 ux6Var = this.S;
        if (ux6Var != null) {
            ux6Var.i = true;
            ux6Var.g = false;
            ux6Var.f();
            ux6Var.d = null;
            ux6Var.e = null;
            ux6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof e82)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((e82) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            pc5 pc5Var = this.b0;
            if (pc5Var != null) {
                pc5Var.k(false);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        ew5 ew5Var = this.c0;
        y42 y42Var = this.d;
        if (ew5Var != null) {
            ((xfa) ((pq2) ew5Var).b).setTranslationY((-y42Var.b.getHeight()) * 3);
        }
        try {
            ew5 ew5Var2 = this.c0;
            if (ew5Var2 != null) {
                ((pq2) ew5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            ew5 ew5Var3 = this.c0;
            if (ew5Var3 != null) {
                ((pq2) ew5Var3).y();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        cq6 cq6Var = this.i0;
        if (cq6Var != null) {
            cq6Var.F();
        }
        c82 c82Var = this.l0;
        if (c82Var != null) {
            c82Var.F();
        }
        y42Var.k2.z(true);
        y42Var.k2.F().removeView(this.Q);
    }

    public final void x0() {
        me meVar;
        if (this.c0 == null || (meVar = this.h0) == null) {
            return;
        }
        ew ewVar = this.j0;
        vo9 N = ewVar.N(0);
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

    @Override // m42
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
        un9 un9Var = this.k0;
        if (!z2) {
            un9Var.setEmptyView(linearLayout);
        } else {
            un9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        ew5 ew5Var;
        me meVar;
        ux6 ux6Var = this.S;
        if (ux6Var == null || (ew5Var = this.c0) == null) {
            return;
        }
        xfa xfaVar = (xfa) ((pq2) ew5Var).b;
        boolean z = this.T == null && !this.U && this.V && this.B0 && !this.R && (meVar = this.h0) != null && ia5.f().a && meVar.getVisibility() == 0 && xfaVar.getParent() != null && xfaVar.getVisibility() == 0;
        if (ux6Var.g != z) {
            ux6Var.g = z;
            if (z) {
                ux6Var.c();
            } else {
                ux6Var.f();
            }
        }
    }
}
