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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h62 extends p22 implements kvb, ut7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public f62 F0;
    public final byte G0;
    public int H0;
    public int I0;
    public final ImageView J;
    public int J0;
    public final t7 K;
    public int K0;
    public final LinearLayout L;
    public float L0;
    public final TextView M;
    public final int[] M0;
    public final hta N;
    public int N0;
    public boolean O;
    public int O0;
    public ap6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final od S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public w45 V;
    public Object V0;
    public go5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public bo5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final ld e0;
    public final mh6 f0;
    public final xu g0;
    public final ce9 h0;
    public final e62 i0;
    public final ImageView j0;
    public final d42 k0;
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

    public h62(b32 b32Var, Context context, final nvb nvbVar, boolean z) {
        super(b32Var, nvbVar, context);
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
        int M = ul.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.R0 = -1.0f;
        byte b2 = 3;
        this.S0 = new od(this, b2);
        this.Z0 = -1;
        this.a1 = -1;
        ul.b0();
        b32 b32Var2 = this.d;
        e eVar = b32Var2.k1;
        final gw1 gw1Var = eVar instanceof gw1 ? (gw1) eVar : null;
        long k0 = b32Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (!z || gw1Var == null || gw1Var.h != null || gw1Var.W7() || ijc.D(gw1Var.i())) {
            this.G0 = (byte) 0;
            i = 0;
        } else {
            this.G0 = (byte) 1;
            i = 1;
        }
        yt7.e().b(this, yt7.A4);
        yt7.e().b(this, yt7.B4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        mh6 mh6Var = this.f0;
        if (mh6Var != null) {
            mh6Var.F();
        }
        e62 e62Var = this.i0;
        if (e62Var != null) {
            e62Var.F();
        }
        this.o0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        hta a = this.d.h2.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new u20(this, b2);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        a.setContentDescription(fg6.M0(2131745509, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = svb.j5;
        qwb.X(searchField, i2, nvbVar);
        qwb.v(searchField, i2, nvbVar);
        qwb.D(searchField, svb.Me, nvbVar);
        new FrameLayout.LayoutParams(-1, ul.M(21.0f)).gravity = 83;
        ld ldVar = new ld((byte) 10, context, (Object) this);
        this.e0 = ldVar;
        ldVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new ec1(svb.C0().o()));
        t7 t7Var = new t7(context, null, 0, svb.w0(svb.jj, this.c), false, nvbVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(ul.M(10.0f));
        t7Var.setAdditionalYOffset(-ul.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, fg6.M0(2131748434, null), true, false, nvbVar);
        t7Var.d(3, R.drawable.msg_satellite, null, fg6.M0(2131745621, null), true, false, nvbVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, fg6.M0(2131749022, null), true, false, nvbVar);
        t7Var.setContentDescription(fg6.M0(2131754834, null));
        int M2 = ul.M(40.0f);
        int i3 = svb.lj;
        int w0 = svb.w0(i3, this.c);
        int i4 = svb.mj;
        kg0 h0 = svb.h0(M2, w0, svb.w0(i4, this.c));
        b7f.a(t7Var);
        t7Var.setTranslationZ(ul.M(2.0f));
        mj mjVar = wpc.a;
        t7Var.setOutlineProvider(mjVar);
        mwb M3 = qwb.M(i3);
        mwb M4 = qwb.M(i4);
        t7Var.setBackground(h0);
        qwb.j(t7Var, h0, M3, M4, nvbVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        ldVar.addView(t7Var, n0f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        byte b3 = 11;
        t7Var.setOnClickListener(new x91(this, b3));
        t7Var.setDelegate(new x52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        kg0 h02 = svb.h0(ul.M(40.0f), svb.w0(i3, this.c), svb.w0(i4, this.c));
        b7f.a(imageView);
        imageView.setTranslationZ(ul.M(2.0f));
        imageView.setOutlineProvider(mjVar);
        mwb M5 = qwb.M(i3);
        mwb M6 = qwb.M(i4);
        imageView.setBackground(h02);
        qwb.j(imageView, h02, M5, M6, nvbVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = svb.kj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i5, nvbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(fg6.M0(2131754826, null));
        ldVar.addView(imageView, n0f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new xc1(this, nvbVar, b3));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, ul.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, n0f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new i12((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        qwb.s(imageView2, svb.W5, nvbVar, mode);
        linearLayout.addView(imageView2, n0f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = svb.X5;
        qwb.X(textView, i6, nvbVar);
        textView.setGravity(17);
        textView.setTypeface(ul.o());
        gu2.q(17.0f, 1, 2131747858, textView, null);
        TextView m = er8.m(linearLayout, textView, n0f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        qwb.X(m, i6, nvbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
        linearLayout.addView(m, n0f.t(-2, -2, 17, 0, 6, 0, 0));
        xu xuVar = new xu(this, context, nvbVar, (byte) 9);
        this.g0 = xuVar;
        setBlur3Capture(xuVar);
        this.n = true;
        xuVar.setClipToPadding(false);
        mh6 mh6Var2 = new mh6(context, i, k0, true, nvbVar, this.d.P0, false, false);
        this.f0 = mh6Var2;
        xuVar.setAdapter(mh6Var2);
        b32 b32Var3 = this.d;
        mh6Var2.X = b32Var3 != null && (b32Var3.I0 || b32Var3.Q0);
        xuVar.setItemAnimator(null);
        mh6Var2.O(this.o0, this.n0);
        xuVar.setVerticalScrollBarEnabled(false);
        xuVar.y1();
        d42 d42Var = new d42(this, xuVar);
        this.k0 = d42Var;
        xuVar.setLayoutManager(d42Var);
        addView(xuVar, n0f.e(-1, -1, 51));
        xuVar.setOnScrollListener(new d62(this, b));
        xuVar.setOnItemClickListener(new qd9(this) { // from class: y52
            public final /* synthetic */ h62 b;

            {
                this.b = this;
            }

            @Override // qd9
            public final void d(int i7, View view2) {
                byte b4 = b;
                nvb nvbVar2 = nvbVar;
                gw1 gw1Var2 = gw1Var;
                h62 h62Var = this.b;
                switch (b4) {
                    case 0:
                        h62Var.n0(gw1Var2, nvbVar2, i7);
                        break;
                    default:
                        h62Var.j0(gw1Var2, nvbVar2, i7);
                        break;
                }
            }
        });
        mh6Var2.P(this.H0);
        addView(ldVar, indexOfChild(xuVar), n0f.e(-1, -1, 51));
        go5 onCreateMapView = ((lcf) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        vn2 vn2Var = (vn2) onCreateMapView;
        vn2Var.c = new x52(this);
        vn2Var.d = new l11((Object) this, (Object) nvbVar, (byte) 24);
        new Thread(new z52(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        ldVar.addView(imageView3, n0f.e(28, 48, 49));
        ce9 ce9Var = new ce9(context, nvbVar);
        this.h0 = ce9Var;
        ce9Var.setSections(true);
        ce9Var.setClipToPadding(false);
        ce9Var.setVisibility(8);
        ce9Var.setLayoutManager(new l96(1, false));
        e62 e62Var2 = new e62(this, context, nvbVar, this.d.P0);
        this.i0 = e62Var2;
        e62Var2.n = new x52(this);
        ce9Var.setItemAnimator(null);
        addView(ce9Var, n0f.e(-1, -1, 51));
        a(ce9Var);
        if (this.d.H4 != null) {
            this.P = new ap6(new w52(this, (byte) 9));
        }
        final byte b4 = 1;
        ce9Var.setOnScrollListener(new d62(this, b4));
        ce9Var.setOnItemClickListener(new qd9(this) { // from class: y52
            public final /* synthetic */ h62 b;

            {
                this.b = this;
            }

            @Override // qd9
            public final void d(int i7, View view2) {
                byte b42 = b4;
                nvb nvbVar2 = nvbVar;
                gw1 gw1Var2 = gw1Var;
                h62 h62Var = this.b;
                switch (b42) {
                    case 0:
                        h62Var.n0(gw1Var2, nvbVar2, i7);
                        break;
                    default:
                        h62Var.j0(gw1Var2, nvbVar2, i7);
                        break;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return ul.W1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!g0()) {
            return getMinBottomInset();
        }
        return ul.M(8.0f) + getBottomRoom();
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

    private zh6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return ul.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return ul.M(8.0f) + this.d.T.c;
    }

    private jo5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new jo5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new jo5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private qh7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        b32 b32Var = this.d;
        if (b32Var == null || (eVar = b32Var.k1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private uic getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    @Override // p22
    public final void A(boolean z) {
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

    @Override // p22
    public final void B() {
        this.S = false;
        y0();
    }

    @Override // p22
    public final void G() {
        b32 b32Var = this.d;
        this.f0.U = (b32Var == null || b32Var.G) ? false : true;
    }

    @Override // p22
    public final void H(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override // p22
    public final void L() {
        go5 go5Var = this.W;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).A();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override // p22
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.h2.N || b32Var.y2.J() > ul.M(20.0f)) {
            b32Var.J = false;
            i3 = 0;
        } else {
            i3 = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ul.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            b32Var.J = true;
        }
        this.g0.x1(0, i3, 0, getMinBottomInset());
        this.h0.x1(0, 0, 0, this.f);
    }

    @Override // p22
    public final void O() {
        go5 go5Var = this.W;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).B();
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override // p22
    public final void R(dz dzVar) {
        this.L0 = dzVar.v;
        s0();
    }

    @Override // p22
    public final void T(p22 p22Var) {
        setHeaderTitle(fg6.M0(2131745129, null));
        byte b = 1;
        if (((ku) ((vn2) this.W).b).getParent() == null) {
            ku kuVar = (ku) ((vn2) this.W).b;
            FrameLayout.LayoutParams e = n0f.e(-1, ul.M(10.0f) + this.H0, 51);
            ld ldVar = this.e0;
            ldVar.addView(kuVar, 0, e);
            ldVar.addView(this.d0, 1, n0f.c(-1.0f, -1));
        }
        this.S = true;
        go5 go5Var = this.W;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).B();
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        w45 w45Var = this.V;
        if (w45Var != null) {
            try {
                w45Var.k(true);
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
        f0();
        ul.f3(new w52(this, b), this.d.d3.x() ? 200L : 0L);
        this.k0.g1(0, 0);
        w0();
    }

    @Override // p22
    public final void V() {
        this.g0.C0(0);
    }

    @Override // p22
    public final boolean Z() {
        return false;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.n5));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.Hi));
        hashSet.add(Integer.valueOf(svb.dj));
        hashSet.add(Integer.valueOf(svb.gj));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
    }

    @Override // p22
    public final void b0(ar arVar) {
        arVar.a(this.P0);
        arVar.d(this.O);
        arVar.d(this.R);
        TextureView textureView = this.Q;
        arVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(bo5 bo5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        w45 w45Var = this.V;
        fj2 fj2Var = new fj2(this, obj, false, (byte) 14);
        et4 et4Var = w45Var.a;
        yk0 yk0Var = ((t45) bo5Var).a;
        kt4 kt4Var = new kt4((Object) fj2Var, (byte) 3);
        et4Var.getClass();
        try {
            r4f.i(yk0Var, "CameraUpdate must not be null.");
            dje djeVar = (dje) et4Var.b;
            jp5 jp5Var = yk0Var.a;
            whd whdVar = new whd(kt4Var);
            Parcel R = djeVar.R();
            wtd.c(R, jp5Var);
            wtd.c(R, whdVar);
            djeVar.V(R, 6);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void d0() {
        ld ldVar;
        if (this.W == null || (ldVar = this.e0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ldVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.I0;
            if (i != i2) {
                layoutParams.height = i2;
                ldVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ku) ((vn2) this.W).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
            layoutParams2.height = getMapContentHeight() - this.W0;
            ((ku) ((vn2) this.W).b).setLayoutParams(layoutParams2);
        }
        this.f0.P(this.H0);
        xu xuVar = this.g0;
        ef9 L = xuVar.L(0);
        if (L != null) {
            View view = L.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                view.getLayoutParams().height = this.H0;
                view.requestLayout();
            }
        }
        d42 d42Var = this.k0;
        d42Var.M = 0;
        d42Var.o1();
        xuVar.requestLayout();
        w0();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.A4;
        mh6 mh6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (mh6Var != null) {
                mh6Var.O(this.o0, this.n0);
            }
            w45 w45Var = this.V;
            if (w45Var != null) {
                try {
                    w45Var.k(true);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        } else if (i == yt7.B4) {
            this.o0 = true;
            this.n0 = false;
            if (mh6Var != null) {
                mh6Var.O(true, false);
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
        t7 t7Var = this.K;
        if (t7Var != null) {
            t7Var.setIconColor(svb.w0(svb.jj, this.c));
            this.K.I(svb.w0(svb.G8, this.c));
            this.K.O(svb.w0(svb.F8, this.c), true);
            this.K.O(svb.w0(svb.E8, this.c), false);
        }
        if (this.V != null) {
            boolean z = svb.I.o() || ul.B(svb.w0(svb.d6, this.c)) < 0.721f;
            boolean z2 = this.l0;
            if (z) {
                if (z2) {
                    return;
                }
                this.l0 = true;
                this.V.i(((lcf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    @Override // p22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.L, false);
        ld ldVar = this.e0;
        if (ldVar != null && ldVar.getVisibility() == 0 && ldVar.getAlpha() > 0.0f) {
            float x = ldVar.getX();
            float y = ldVar.getY();
            float measuredWidth = x + ldVar.getMeasuredWidth();
            float measuredHeight = (ldVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int w0 = svb.w0(svb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(w0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    go5 go5Var = this.W;
                    ku kuVar = go5Var != null ? (ku) ((vn2) go5Var).b : null;
                    if (kuVar != null && kuVar.getParent() == ldVar && kuVar.getVisibility() == 0 && kuVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, kuVar, false);
                        } else if (this.P != null) {
                            float x2 = kuVar.getX() + x;
                            float y2 = kuVar.getY() + y;
                            float x3 = kuVar.getX() + x + kuVar.getWidth();
                            float y3 = kuVar.getY() + y + kuVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, kuVar.getAlpha());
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
        xu xuVar = this.g0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xuVar.getLayoutParams();
        layoutParams.topMargin = N0;
        xuVar.setLayoutParams(layoutParams);
        ld ldVar = this.e0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ldVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.I0;
        ldVar.setLayoutParams(layoutParams2);
        ce9 ce9Var = this.h0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ce9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        ce9Var.setLayoutParams(layoutParams3);
        int i = this.H0;
        mh6 mh6Var = this.f0;
        mh6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((ku) ((vn2) this.W).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = ul.M(10.0f) + this.I0;
            ((ku) ((vn2) this.W).b).setLayoutParams(layoutParams4);
        }
        mh6Var.f();
        w0();
    }

    public final boolean g0() {
        v12 v12Var = this.d.B2;
        return (v12Var == null || v12Var.getVisibility() == 8) ? false : true;
    }

    @Override // p22
    public int getButtonsHideOffset() {
        return ul.M(56.0f);
    }

    @Override // p22
    public int getCurrentItemTop() {
        xu xuVar = this.g0;
        if (xuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        md9 md9Var = (md9) xuVar.L(0);
        return ul.M(56.0f) + (md9Var != null ? Math.max((int) md9Var.a.getY(), 0) : 0);
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override // p22
    public int getSheetTopMoveDelta() {
        return ul.M(11.0f);
    }

    @Override // p22
    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        x10 x10Var = new x10(this, (byte) 3);
        arrayList.add(new swb(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        int i = svb.A5;
        xu xuVar = this.g0;
        arrayList.add(new swb(xuVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        hta htaVar = this.N;
        arrayList.add(new swb(htaVar != null ? htaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.j5));
        int i2 = svb.lj;
        ImageView imageView = this.J;
        arrayList.add(new swb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        int i3 = svb.mj;
        arrayList.add(new swb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        int i4 = svb.jj;
        t7 t7Var = this.K;
        arrayList.add(new swb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i4));
        arrayList.add(new swb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.hj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ij));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.nj));
        arrayList.add(new swb(xuVar, 393216, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.cj));
        arrayList.add(new swb(xuVar, 393216, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.fj));
        arrayList.add(new swb(xuVar, 393248, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.bj));
        arrayList.add(new swb(xuVar, 393248, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.ej));
        arrayList.add(new swb(xuVar, 196608, new Class[]{ai6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.Fi));
        return arrayList;
    }

    public final void h0(w45 w45Var) {
        PackageManager packageManager;
        this.V = w45Var;
        w52 w52Var = new w52(this, (byte) 4);
        et4 et4Var = w45Var.a;
        byte b = 5;
        d45 d45Var = new d45(w52Var, b);
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            whd whdVar = new whd(d45Var, (char) 0);
            Parcel R = djeVar.R();
            wtd.c(R, whdVar);
            djeVar.V(R, 42);
            byte b2 = 1;
            if (svb.I.o() || ul.B(svb.w0(svb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((lcf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                this.V.g().i0();
                this.V.g().j0();
                this.V.g().g0();
                this.V.l(new x52(this));
                w45 w45Var2 = this.V;
                w52 w52Var2 = new w52(this, b);
                et4 et4Var2 = w45Var2.a;
                d45 d45Var2 = new d45((Object) w52Var2, (byte) 3);
                et4Var2.getClass();
                try {
                    dje djeVar2 = (dje) et4Var2.b;
                    whd whdVar2 = new whd(d45Var2, (byte) 0, false);
                    Parcel R2 = djeVar2.R();
                    wtd.c(R2, whdVar2);
                    djeVar2.V(R2, 99);
                    w45 w45Var3 = this.V;
                    b62 b62Var = new b62(this, (byte) 1);
                    et4 et4Var3 = w45Var3.a;
                    d45 d45Var3 = new d45(b62Var, b2);
                    et4Var3.getClass();
                    try {
                        dje djeVar3 = (dje) et4Var3.b;
                        whd whdVar3 = new whd(d45Var3, (byte) 0);
                        Parcel R3 = djeVar3.R();
                        wtd.c(R3, whdVar3);
                        djeVar3.V(R3, 36);
                        this.V.m(new p32((byte) 7));
                        t0();
                        ul.f3(new w52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = svb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, svb.w0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.U = fg6.M0(2131749294, null);
                                    alertDialog$Builder.j(fg6.M0(2131751764, null), new x52(this));
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        i8d.j(e3);
                    }
                } catch (RemoteException e4) {
                    i8d.j(e4);
                }
            }
        } catch (RemoteException e5) {
            i8d.j(e5);
        }
    }

    public final void i0(go5 go5Var) {
        if (this.W == null || getParentActivity() == null) {
            return;
        }
        try {
            ((vn2) go5Var).y();
            ((lcf) a.j()).initializeMaps(a.b);
            ((vn2) this.W).p(new b62(this, (byte) 0));
            this.x0 = true;
            if (this.y0) {
                ((vn2) this.W).B();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.e0);
        go5 go5Var = this.W;
        arrayList.add(go5Var != null ? (ku) ((vn2) go5Var).b : null);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(gw1 gw1Var, nvb nvbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            b32 b32Var = this.d;
            if (b != 7) {
                b32Var.h2.x(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (gw1Var != null && gw1Var.W7()) {
                    xj.I(getParentActivity(), gw1Var.a(), new a62(this, H, (byte) 0), nvbVar);
                } else {
                    this.F0.b(H, this.G0, true, 0, 0L);
                    b32Var.W(true);
                }
            }
        }
    }

    @Override // p22
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(nvb nvbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            xj.A(getParentActivity()).show();
            return;
        }
        if (this.z0 == null || this.V == null) {
            return;
        }
        int i = svb.kj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.J;
        qwb.s(imageView, i, nvbVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.f0.L(null);
        this.D0 = false;
        c0(((lcf) a.j()).newCameraUpdateLatLng(new jo5(this.z0.getLatitude(), this.z0.getLongitude())));
    }

    @Override // p22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(gw1 gw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, nvb nvbVar, Long l) {
        if (gw1Var != null && gw1Var.W7()) {
            xj.I(getParentActivity(), gw1Var.a(), new we((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), nvbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final /* synthetic */ void m0(gw1 gw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, nvb nvbVar) {
        byte b = 1;
        if (gw1Var != null && gw1Var.W7()) {
            xj.I(getParentActivity(), gw1Var.a(), new a62(this, tL_messageMediaVenue, b), nvbVar);
        } else {
            this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
            this.d.W(true);
        }
    }

    public final void n0(gw1 gw1Var, nvb nvbVar, int i) {
        h62 h62Var;
        gw1 gw1Var2;
        nvb nvbVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        mh6 mh6Var = this.f0;
        b32 b32Var = this.d;
        byte b = 1;
        byte b2 = this.G0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = mh6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                b32Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = mh6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                b32Var.W(true);
                return;
            } else {
                h62Var = this;
                gw1Var2 = gw1Var;
                nvbVar2 = nvbVar;
            }
        } else {
            if (i == 1) {
                if (this.F0 == null || this.A0 == null) {
                    if (this.o0) {
                        xj.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = ul.c0(this.A0.getLatitude());
                    tL_messageMediaGeo.geo._long = ul.c0(this.A0.getLongitude());
                    xj.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new ov0((Object) this, (Object) gw1Var, (Object) tL_messageMediaGeo, (Object) nvbVar, (byte) 4));
                    return;
                }
            }
            h62Var = this;
            gw1Var2 = gw1Var;
            nvbVar2 = nvbVar;
            if (i == 2 && b2 == 1) {
                zh6 locationController = h62Var.getLocationController();
                long j = h62Var.q0;
                if (locationController.i(j)) {
                    h62Var.getLocationController().k(j);
                    b32Var.W(true);
                    return;
                } else if (h62Var.z0 == null && h62Var.o0) {
                    xj.A(h62Var.getParentActivity()).show();
                    return;
                } else {
                    if (h62Var.F0 == null || h62Var.getParentActivity() == null || h62Var.z0 == null) {
                        return;
                    }
                    xj.B(h62Var.getParentActivity(), false, ai3.D(j) ? b32Var.k1.getMessagesController().X1(Long.valueOf(j)) : null, new gg1(h62Var, b), h62Var.c).show();
                    return;
                }
            }
        }
        Object I = mh6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            xj.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new ov0((Object) h62Var, (Object) gw1Var2, I, (Object) nvbVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        b32 b32Var = this.d;
        if (b32Var == null || b32Var.k1 == null) {
            return;
        }
        u0(location);
        mh6 mh6Var = this.f0;
        if (mh6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
            mh6Var.L(this.A0);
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

    public final /* synthetic */ void q0() {
        Activity parentActivity;
        if (!this.t0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.t0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        mh6 mh6Var = this.f0;
        b32 b32Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!b32Var.P0 || b32Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.n0 = true;
            if (mh6Var != null) {
                mh6Var.O(this.o0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !b32Var.P0 || b32Var.y4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.n0 = true;
        if (mh6Var != null) {
            mh6Var.O(this.o0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, yt7.o3);
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    public final void r0() {
        SurfaceView surfaceView;
        go5 go5Var;
        if (this.P == null || this.W == null || this.R) {
            return;
        }
        TextureView textureView = this.Q;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (go5Var = this.W) != null)) {
            ku kuVar = (ku) ((vn2) go5Var).b;
            TextureView textureView2 = (TextureView) ap6.b(kuVar, TextureView.class);
            this.Q = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) ap6.b(kuVar, SurfaceView.class) : null;
            ap6 ap6Var = this.P;
            if (ap6Var.d != surfaceView2) {
                ap6Var.d = surfaceView2;
                ap6Var.c();
            }
            TextureView textureView3 = this.Q;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof g62)) {
                    this.Q.setSurfaceTextureListener(new g62(this, surfaceTextureListener));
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
            if (surfaceTextureListener2 instanceof g62) {
                return;
            }
            this.Q.setSurfaceTextureListener(new g62(this, surfaceTextureListener2));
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
        ld ldVar;
        xu xuVar;
        int i;
        int M;
        w45 w45Var;
        jo5 jo5Var;
        if (this.W == null || (ldVar = this.e0) == null || (xuVar = this.g0) == null) {
            return;
        }
        byte b = 0;
        ef9 L = xuVar.L(0);
        int top = L != null ? L.a.getTop() + xuVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (L == null || top >= getMeasuredHeight()) {
            if (((ku) ((vn2) this.W).b).getVisibility() == 0) {
                ((ku) ((vn2) this.W).b).setVisibility(4);
                ldVar.setVisibility(4);
                y0();
                return;
            }
            return;
        }
        if (((ku) ((vn2) this.W).b).getVisibility() == 4) {
            ((ku) ((vn2) this.W).b).setVisibility(0);
            ldVar.setVisibility(0);
            y0();
        }
        float f = top;
        if (this.L0 < 1.0f) {
            int[] iArr = this.M0;
            getLocationInWindow(iArr);
            f = Math.min(top, ul.W1(this.L0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, L.a.getTop()) + xuVar.getTop()) - max;
        int min = (Math.min(this.K0, xuVar.getMeasuredHeight()) + xuVar.getTop()) - max;
        this.N0 = ul.M(32.0f) + max2;
        this.O0 = min;
        this.P0 = Math.max(0, this.I0 - (getMeasuredHeight() - max));
        float f2 = max;
        ldVar.setTranslationY(f2);
        ldVar.invalidate();
        this.K.setTranslationY(max2);
        this.J.setTranslationY(-Math.max(0, this.I0 - min));
        int top2 = xuVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((xuVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.Y0) {
            this.Y0 = ceil;
            ul.e3(new w52(this, b));
        }
        float w = ez6.w(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = w - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.Q == null && !this.R && this.W != null) {
            SurfaceView surfaceView = this.X0;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.X0 = (SurfaceView) ap6.b((ku) ((vn2) this.W).b, SurfaceView.class);
            }
            if (this.X0 != null) {
                i = Math.max(0, (int) Math.ceil(((ul.M(12.0f) * this.L0) + f2) - f4));
                if (i != this.W0) {
                    this.W0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((ku) ((vn2) this.W).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((ku) ((vn2) this.W).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((ku) ((vn2) this.W).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (w - f2)) - ul.M(48.0f);
                if (M != this.B0) {
                    this.B0 = M;
                    this.j0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((ku) ((vn2) this.W).b).getMeasuredHeight() > 0 ? ((ku) ((vn2) this.W).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                w45Var = this.V;
                if (w45Var == null) {
                    int i4 = this.Z0;
                    if (i3 == i4 && max4 == this.a1) {
                        return;
                    }
                    if (i4 < 0) {
                        jo5Var = getMapTarget();
                    } else if (ceil2 == this.T0 || this.U0) {
                        jo5Var = null;
                    } else {
                        w45Var.d();
                        jo5Var = (jo5) this.V.d().b;
                    }
                    this.T0 = ceil2;
                    this.Z0 = i3;
                    this.a1 = max4;
                    this.V.n(0, ul.M(6.0f) + i3, 0, ul.M(6.0f) + max4);
                    if (jo5Var != null) {
                        this.V.h(((lcf) a.j()).newCameraUpdateLatLng(jo5Var));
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
        ((ku) ((vn2) this.W).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (w - f2)) - ul.M(48.0f);
        if (M != this.B0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        w45Var = this.V;
        if (w45Var == null) {
        }
    }

    public void setDelegate(f62 f62Var) {
        this.F0 = f62Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        h62 h62Var;
        b32 b32Var = this.d;
        if (!b32Var.P0) {
            Location lastLocation = getLastLocation();
            this.z0 = lastLocation;
            u0(lastLocation);
            return;
        }
        byte b = 2;
        if (b32Var.z4 != null) {
            ul.e3(new w52(this, b));
            return;
        }
        if (this.o0) {
            ul.e3(new w52(this, (byte) 8));
            return;
        }
        File file = b32Var.y4;
        boolean z = b32Var.x4;
        if (file != null) {
            if (!z) {
                h62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    ul.e3(new kz1(h62Var, fArr, (byte) 18));
                    return;
                }
                Location lastLocation2 = h62Var.getLastLocation();
                h62Var.z0 = lastLocation2;
                h62Var.u0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        ul.e3(new ira(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        h62Var = this;
        Location lastLocation22 = h62Var.getLastLocation();
        h62Var.z0 = lastLocation22;
        h62Var.u0(lastLocation22);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            w45 w45Var = this.V;
            mh6 mh6Var = this.f0;
            if (w45Var == null) {
                mh6Var.M(location2);
                return;
            }
            jo5 jo5Var = new jo5(location.getLatitude(), location.getLongitude());
            if (mh6Var != null) {
                mh6Var.M(this.z0);
            }
            if (this.D0) {
                return;
            }
            this.A0 = new Location(location);
            if (this.E0) {
                c0(((lcf) a.j()).newCameraUpdateLatLng(jo5Var));
                return;
            }
            this.E0 = true;
            this.V.h(((lcf) a.j()).newCameraUpdateLatLngZoom(jo5Var, this.V.e() - 4.0f));
        }
    }

    @Override // kvb
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            if4.g(e, true);
        }
        hta htaVar = this.N;
        if (htaVar != null) {
            try {
                if (htaVar.getSearchField() != null) {
                    htaVar.getSearchField().setCursorColor(svb.w0(svb.j5, this.c));
                }
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
    }

    public final void v0(double d, double d2) {
        bo5 newCameraUpdateLatLngZoom;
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
            jo5 jo5Var = new jo5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((lcf) a.j()).newCameraUpdateLatLngZoom(jo5Var, this.V.f());
            } else {
                newCameraUpdateLatLngZoom = ((lcf) a.j()).newCameraUpdateLatLngZoom(jo5Var, this.V.e() - 4.0f);
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            mh6 mh6Var = this.f0;
            if (d == 0.0d || d2 == 0.0d) {
                mh6Var.M(this.z0);
            } else {
                mh6Var.L(this.A0);
            }
            mh6Var.H();
            this.g0.A0(0, 1, null);
            this.C0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.D0 = true;
        }
    }

    @Override // p22
    public final void w() {
        yt7.e().n(this, yt7.A4);
        yt7.e().n(this, yt7.B4);
        this.O = true;
        ld ldVar = this.e0;
        if (ldVar != null) {
            ldVar.invalidate();
        }
        ap6 ap6Var = this.P;
        if (ap6Var != null) {
            ap6Var.i = true;
            ap6Var.g = false;
            ap6Var.f();
            ap6Var.d = null;
            ap6Var.e = null;
            ap6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof g62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((g62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            w45 w45Var = this.V;
            if (w45Var != null) {
                w45Var.k(false);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        go5 go5Var = this.W;
        b32 b32Var = this.d;
        if (go5Var != null) {
            ((ku) ((vn2) go5Var).b).setTranslationY((-b32Var.b.getHeight()) * 3);
        }
        try {
            go5 go5Var2 = this.W;
            if (go5Var2 != null) {
                ((vn2) go5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            go5 go5Var3 = this.W;
            if (go5Var3 != null) {
                ((vn2) go5Var3).z();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        mh6 mh6Var = this.f0;
        if (mh6Var != null) {
            mh6Var.F();
        }
        e62 e62Var = this.i0;
        if (e62Var != null) {
            e62Var.F();
        }
        b32Var.h2.x(true);
        b32Var.h2.D().removeView(this.N);
    }

    public final void w0() {
        ld ldVar;
        if (this.W == null || (ldVar = this.e0) == null) {
            return;
        }
        xu xuVar = this.g0;
        ef9 L = xuVar.L(0);
        if (L != null) {
            L.a.getTop();
        } else {
            ldVar.getMeasuredHeight();
        }
        int i = this.J0;
        if (i < 0) {
            int M = ul.M(66.0f);
            byte b = this.G0;
            i = (b == 1 || b == 7 || b == 8) ? ul.M(66.0f) + M : M;
        }
        int measuredHeight = (xuVar.getMeasuredHeight() - getBottomInset()) - i;
        this.K0 = measuredHeight;
        if (L != null) {
            int bottom = measuredHeight - L.a.getBottom();
            int childCount = xuVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = xuVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        s0();
    }

    @Override // p22
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.w0;
        ce9 ce9Var = this.h0;
        if (!z2) {
            ce9Var.setEmptyView(linearLayout);
        } else {
            ce9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void y0() {
        go5 go5Var;
        ld ldVar;
        ap6 ap6Var = this.P;
        if (ap6Var == null || (go5Var = this.W) == null) {
            return;
        }
        ku kuVar = (ku) ((vn2) go5Var).b;
        boolean z = this.Q == null && !this.R && this.S && this.y0 && !this.O && (ldVar = this.e0) != null && t25.f().a && ldVar.getVisibility() == 0 && kuVar.getParent() != null && kuVar.getVisibility() == 0;
        if (ap6Var.g != z) {
            ap6Var.g = z;
            if (z) {
                ap6Var.c();
            } else {
                ap6Var.f();
            }
        }
    }

    public final void z0() {
        if (this.W == null || this.e0 == null || getMeasuredHeight() == 0) {
            return;
        }
        xu xuVar = this.g0;
        ef9 L = xuVar.L(0);
        if (L != null) {
            View view = L.a;
            int bottom = view.getBottom();
            mh6 mh6Var = this.f0;
            int b = mh6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.J0 = bottom - view.getBottom();
                    break;
                }
                if (mh6Var.d(i) != 11) {
                    ef9 L2 = xuVar.L(i);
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
            int M = ul.M(66.0f);
            byte b2 = this.G0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? ul.M(66.0f) + M : M;
        }
        int measuredHeight = (xuVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(ul.M(120.0f), measuredHeight - xuVar.getPaddingTop());
        if (measuredHeight2 == this.I0 && max == this.H0) {
            return;
        }
        this.I0 = measuredHeight2;
        this.H0 = max;
        ul.e3(new w52(this, (byte) 3));
    }
}
