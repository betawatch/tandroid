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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i62 extends p22 implements zxb, qv7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public g62 F0;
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
    public final lva N;
    public int N0;
    public boolean O;
    public int O0;
    public fr6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final nd S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public v65 V;
    public Object V0;
    public jq5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public eq5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final kd e0;
    public final rj6 f0;
    public final cv g0;
    public final gg9 h0;
    public final f62 i0;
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

    public i62(b32 b32Var, Context context, final cyb cybVar, boolean z) {
        super(b32Var, cybVar, context);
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
        int M = bm.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.R0 = -1.0f;
        this.S0 = new nd(this, (byte) 4);
        this.Z0 = -1;
        this.a1 = -1;
        bm.b0();
        b32 b32Var2 = this.d;
        e eVar = b32Var2.k1;
        final gw1 gw1Var = eVar instanceof gw1 ? (gw1) eVar : null;
        long k0 = b32Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (!z || gw1Var == null || gw1Var.h != null || gw1Var.T7() || wlc.D(gw1Var.h())) {
            this.G0 = (byte) 0;
            i = 0;
        } else {
            this.G0 = (byte) 1;
            i = 1;
        }
        uv7.e().b(this, uv7.A4);
        uv7.e().b(this, uv7.B4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        rj6 rj6Var = this.f0;
        if (rj6Var != null) {
            rj6Var.F();
        }
        f62 f62Var = this.i0;
        if (f62Var != null) {
            f62Var.F();
        }
        this.o0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        lva a = this.d.h2.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        a.setContentDescription(ki6.M0(2131745476, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = gyb.d5;
        izb.X(searchField, i2, cybVar);
        izb.v(searchField, i2, cybVar);
        izb.D(searchField, gyb.Ge, cybVar);
        new FrameLayout.LayoutParams(-1, bm.M(21.0f)).gravity = 83;
        kd kdVar = new kd((byte) 10, context, (Object) this);
        this.e0 = kdVar;
        kdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new mc1(gyb.A0().o()));
        t7 t7Var = new t7(context, null, 0, gyb.u0(gyb.dj, this.c), false, cybVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(bm.M(10.0f));
        t7Var.setAdditionalYOffset(-bm.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, ki6.M0(2131748408, null), true, false, cybVar);
        t7Var.d(3, R.drawable.msg_satellite, null, ki6.M0(2131745588, null), true, false, cybVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, ki6.M0(2131748996, null), true, false, cybVar);
        t7Var.setContentDescription(ki6.M0(2131754834, null));
        int M2 = bm.M(40.0f);
        int i3 = gyb.fj;
        int u0 = gyb.u0(i3, this.c);
        int i4 = gyb.gj;
        zv9 f0 = gyb.f0(M2, u0, gyb.u0(i4, this.c));
        v9f.a(t7Var);
        t7Var.setTranslationZ(bm.M(2.0f));
        sj sjVar = lsc.a;
        t7Var.setOutlineProvider(sjVar);
        ezb M3 = izb.M(i3);
        ezb M4 = izb.M(i4);
        t7Var.setBackground(f0);
        izb.j(t7Var, f0, M3, M4, cybVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        kdVar.addView(t7Var, l3f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new x81(this, (byte) 12));
        t7Var.setDelegate(new x52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        zv9 f02 = gyb.f0(bm.M(40.0f), gyb.u0(i3, this.c), gyb.u0(i4, this.c));
        v9f.a(imageView);
        imageView.setTranslationZ(bm.M(2.0f));
        imageView.setOutlineProvider(sjVar);
        ezb M5 = izb.M(i3);
        ezb M6 = izb.M(i4);
        imageView.setBackground(f02);
        izb.j(imageView, f02, M5, M6, cybVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = gyb.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i5, cybVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(ki6.M0(2131754826, null));
        kdVar.addView(imageView, l3f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new fd1((Object) this, (Object) cybVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, l3f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new y52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        izb.s(imageView2, gyb.Q5, cybVar, mode);
        linearLayout.addView(imageView2, l3f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = gyb.R5;
        izb.X(textView, i6, cybVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        zu2.p(17.0f, 1, 2131747825, textView, null);
        TextView m = ft8.m(linearLayout, textView, l3f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        izb.X(m, i6, cybVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(m, l3f.t(-2, -2, 17, 0, 6, 0, 0));
        cv cvVar = new cv(this, context, cybVar, (byte) 9);
        this.g0 = cvVar;
        setBlur3Capture(cvVar);
        this.n = true;
        cvVar.setClipToPadding(false);
        rj6 rj6Var2 = new rj6(context, i, k0, true, cybVar, this.d.P0, false, false);
        this.f0 = rj6Var2;
        cvVar.setAdapter(rj6Var2);
        b32 b32Var3 = this.d;
        rj6Var2.X = b32Var3 != null && (b32Var3.I0 || b32Var3.Q0);
        cvVar.setItemAnimator(null);
        rj6Var2.O(this.o0, this.n0);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.y1();
        d42 d42Var = new d42(this, cvVar);
        this.k0 = d42Var;
        cvVar.setLayoutManager(d42Var);
        addView(cvVar, l3f.e(-1, -1, 51));
        cvVar.setOnScrollListener(new e62(this, b));
        cvVar.setOnItemClickListener(new uf9(this) { // from class: z52
            public final /* synthetic */ i62 b;

            {
                this.b = this;
            }

            @Override // uf9
            public final void c(int i7, View view2) {
                byte b2 = b;
                cyb cybVar2 = cybVar;
                gw1 gw1Var2 = gw1Var;
                i62 i62Var = this.b;
                switch (b2) {
                    case 0:
                        i62Var.o0(gw1Var2, cybVar2, i7);
                        break;
                    default:
                        i62Var.k0(gw1Var2, cybVar2, i7);
                        break;
                }
            }
        });
        rj6Var2.P(this.H0);
        addView(kdVar, indexOfChild(cvVar), l3f.e(-1, -1, 51));
        jq5 onCreateMapView = ((cff) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        mo2 mo2Var = (mo2) onCreateMapView;
        mo2Var.c = new x52(this);
        mo2Var.d = new q11((Object) this, (Object) cybVar, (byte) 24);
        new Thread(new a62(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        kdVar.addView(imageView3, l3f.e(28, 48, 49));
        gg9 gg9Var = new gg9(context, cybVar);
        this.h0 = gg9Var;
        gg9Var.setSections(true);
        gg9Var.setClipToPadding(false);
        gg9Var.setVisibility(8);
        gg9Var.setLayoutManager(new qb6(1, false));
        f62 f62Var2 = new f62(this, context, cybVar, this.d.P0);
        this.i0 = f62Var2;
        f62Var2.n = new x52(this);
        gg9Var.setItemAnimator(null);
        addView(gg9Var, l3f.e(-1, -1, 51));
        a(gg9Var);
        if (this.d.H4 != null) {
            this.P = new fr6(new w52(this, (byte) 9));
        }
        final byte b2 = 1;
        gg9Var.setOnScrollListener(new e62(this, b2));
        gg9Var.setOnItemClickListener(new uf9(this) { // from class: z52
            public final /* synthetic */ i62 b;

            {
                this.b = this;
            }

            @Override // uf9
            public final void c(int i7, View view2) {
                byte b22 = b2;
                cyb cybVar2 = cybVar;
                gw1 gw1Var2 = gw1Var;
                i62 i62Var = this.b;
                switch (b22) {
                    case 0:
                        i62Var.o0(gw1Var2, cybVar2, i7);
                        break;
                    default:
                        i62Var.k0(gw1Var2, cybVar2, i7);
                        break;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return bm.X1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!h0()) {
            return getMinBottomInset();
        }
        return bm.M(8.0f) + getBottomRoom();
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

    private ek6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return bm.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return bm.M(8.0f) + this.d.T.c;
    }

    private mq5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new mq5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new mq5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private oj7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        return h0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        b32 b32Var = this.d;
        if (b32Var == null || (eVar = b32Var.k1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private ilc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    public final void A0() {
        if (this.W == null || this.e0 == null || getMeasuredHeight() == 0) {
            return;
        }
        cv cvVar = this.g0;
        hh9 M = cvVar.M(0);
        if (M != null) {
            View view = M.a;
            int bottom = view.getBottom();
            rj6 rj6Var = this.f0;
            int b = rj6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.J0 = bottom - view.getBottom();
                    break;
                }
                if (rj6Var.d(i) != 11) {
                    hh9 M2 = cvVar.M(i);
                    if (M2 == null) {
                        break;
                    } else {
                        bottom = Math.max(bottom, M2.a.getBottom());
                    }
                }
                i++;
            }
        }
        int i2 = this.J0;
        if (i2 < 0) {
            int M3 = bm.M(66.0f);
            byte b2 = this.G0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? bm.M(66.0f) + M3 : M3;
        }
        int measuredHeight = (cvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(bm.M(120.0f), measuredHeight - cvVar.getPaddingTop());
        if (measuredHeight2 == this.I0 && max == this.H0) {
            return;
        }
        this.I0 = measuredHeight2;
        this.H0 = max;
        bm.f3(new w52(this, (byte) 3));
    }

    @Override // p22
    public final void B(boolean z) {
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
    public final void C() {
        this.S = false;
        z0();
    }

    @Override // p22
    public final void I() {
        b32 b32Var = this.d;
        this.f0.U = (b32Var == null || b32Var.G) ? false : true;
    }

    @Override // p22
    public final void J(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override // p22
    public final void N() {
        jq5 jq5Var = this.W;
        if (jq5Var != null && this.x0) {
            try {
                ((mo2) jq5Var).z();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        this.y0 = false;
        z0();
    }

    @Override // p22
    public final void O(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.h2.N || b32Var.y2.J() > bm.M(20.0f)) {
            b32Var.J = false;
            i3 = 0;
        } else {
            i3 = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            b32Var.J = true;
        }
        this.g0.x1(0, i3, 0, getMinBottomInset());
        this.h0.x1(0, 0, 0, this.f);
    }

    @Override // p22
    public final void P() {
        jq5 jq5Var = this.W;
        if (jq5Var != null && this.x0) {
            try {
                ((mo2) jq5Var).B();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        this.y0 = true;
        z0();
    }

    @Override // p22
    public final void S(iz izVar) {
        this.L0 = izVar.v;
        t0();
    }

    @Override // p22
    public final void U(p22 p22Var) {
        setHeaderTitle(ki6.M0(2131745090, null));
        byte b = 1;
        if (((p7a) ((mo2) this.W).b).getParent() == null) {
            p7a p7aVar = (p7a) ((mo2) this.W).b;
            FrameLayout.LayoutParams e = l3f.e(-1, bm.M(10.0f) + this.H0, 51);
            kd kdVar = this.e0;
            kdVar.addView(p7aVar, 0, e);
            kdVar.addView(this.d0, 1, l3f.c(-1.0f, -1));
        }
        this.S = true;
        jq5 jq5Var = this.W;
        if (jq5Var != null && this.x0) {
            try {
                ((mo2) jq5Var).B();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        this.y0 = true;
        s0();
        z0();
        v65 v65Var = this.V;
        if (v65Var != null) {
            try {
                v65Var.k(true);
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
        g0();
        bm.g3(new w52(this, b), this.d.d3.V() ? 200L : 0L);
        this.k0.g1(0, 0);
        x0();
    }

    @Override // p22
    public final void W() {
        this.g0.D0(0);
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.h5));
        hashSet.add(Integer.valueOf(gyb.U6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.xi));
        hashSet.add(Integer.valueOf(gyb.Bi));
        hashSet.add(Integer.valueOf(gyb.Xi));
        hashSet.add(Integer.valueOf(gyb.aj));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
    }

    @Override // p22
    public final void c0(ir irVar) {
        irVar.a(this.P0);
        irVar.d(this.O);
        irVar.d(this.R);
        TextureView textureView = this.Q;
        irVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void d0(eq5 eq5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        v65 v65Var = this.V;
        vj2 vj2Var = new vj2(this, obj, false, (byte) 14);
        yt4 yt4Var = v65Var.a;
        el0 el0Var = ((s65) eq5Var).a;
        xl4 xl4Var = new xl4((Object) vj2Var, (byte) 7);
        yt4Var.getClass();
        try {
            n7f.i(el0Var, "CameraUpdate must not be null.");
            wle wleVar = (wle) yt4Var.b;
            mr5 mr5Var = el0Var.a;
            okd okdVar = new okd(xl4Var);
            Parcel R = wleVar.R();
            nwd.c(R, mr5Var);
            nwd.c(R, okdVar);
            wleVar.V(R, 6);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.A4;
        rj6 rj6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            u0();
            if (rj6Var != null) {
                rj6Var.O(this.o0, this.n0);
            }
            v65 v65Var = this.V;
            if (v65Var != null) {
                try {
                    v65Var.k(true);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        } else if (i == uv7.B4) {
            this.o0 = true;
            this.n0 = false;
            if (rj6Var != null) {
                rj6Var.O(true, false);
            }
        }
        g0();
        if (this.Q0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.N.setVisibility(i4);
    }

    public final void e0() {
        kd kdVar;
        if (this.W == null || (kdVar = this.e0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.I0;
            if (i != i2) {
                layoutParams.height = i2;
                kdVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((p7a) ((mo2) this.W).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
            layoutParams2.height = getMapContentHeight() - this.W0;
            ((p7a) ((mo2) this.W).b).setLayoutParams(layoutParams2);
        }
        this.f0.P(this.H0);
        cv cvVar = this.g0;
        hh9 M = cvVar.M(0);
        if (M != null) {
            View view = M.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                view.getLayoutParams().height = this.H0;
                view.requestLayout();
            }
        }
        d42 d42Var = this.k0;
        d42Var.M = 0;
        d42Var.o1();
        cvVar.requestLayout();
        x0();
    }

    @Override // p22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.L, false);
        kd kdVar = this.e0;
        if (kdVar != null && kdVar.getVisibility() == 0 && kdVar.getAlpha() > 0.0f) {
            float x = kdVar.getX();
            float y = kdVar.getY();
            float measuredWidth = x + kdVar.getMeasuredWidth();
            float measuredHeight = (kdVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = gyb.u0(gyb.b5, this.c);
                Paint paint = this.T;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    jq5 jq5Var = this.W;
                    p7a p7aVar = jq5Var != null ? (p7a) ((mo2) jq5Var).b : null;
                    if (p7aVar != null && p7aVar.getParent() == kdVar && p7aVar.getVisibility() == 0 && p7aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, p7aVar, false);
                        } else if (this.P != null) {
                            float x2 = p7aVar.getX() + x;
                            float y2 = p7aVar.getY() + y;
                            float x3 = p7aVar.getX() + x + p7aVar.getWidth();
                            float y3 = p7aVar.getY() + y + p7aVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, p7aVar.getAlpha());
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
        t7 t7Var = this.K;
        if (t7Var != null) {
            t7Var.setIconColor(gyb.u0(gyb.dj, this.c));
            this.K.I(gyb.u0(gyb.A8, this.c));
            this.K.O(gyb.u0(gyb.z8, this.c), true);
            this.K.O(gyb.u0(gyb.y8, this.c), false);
        }
        if (this.V != null) {
            boolean z = gyb.I.o() || bm.B(gyb.u0(gyb.X5, this.c)) < 0.721f;
            boolean z2 = this.l0;
            if (z) {
                if (z2) {
                    return;
                }
                this.l0 = true;
                this.V.i(((cff) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    public final void g0() {
        if (getMeasuredHeight() == 0 || this.W == null) {
            return;
        }
        int N0 = this.d.N0();
        cv cvVar = this.g0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cvVar.getLayoutParams();
        layoutParams.topMargin = N0;
        cvVar.setLayoutParams(layoutParams);
        kd kdVar = this.e0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.I0;
        kdVar.setLayoutParams(layoutParams2);
        gg9 gg9Var = this.h0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gg9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        gg9Var.setLayoutParams(layoutParams3);
        int i = this.H0;
        rj6 rj6Var = this.f0;
        rj6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((p7a) ((mo2) this.W).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = bm.M(10.0f) + this.I0;
            ((p7a) ((mo2) this.W).b).setLayoutParams(layoutParams4);
        }
        rj6Var.f();
        x0();
    }

    @Override // p22
    public int getButtonsHideOffset() {
        return bm.M(56.0f);
    }

    @Override // p22
    public int getCurrentItemTop() {
        cv cvVar = this.g0;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        qf9 qf9Var = (qf9) cvVar.M(0);
        return bm.M(56.0f) + (qf9Var != null ? Math.max((int) qf9Var.a.getY(), 0) : 0);
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override // p22
    public int getSheetTopMoveDelta() {
        return bm.M(11.0f);
    }

    @Override // p22
    public ArrayList<kzb> getThemeDescriptions() {
        ArrayList<kzb> arrayList = new ArrayList<>();
        b20 b20Var = new b20(this, (byte) 3);
        arrayList.add(new kzb(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b5));
        int i = gyb.u5;
        cv cvVar = this.g0;
        arrayList.add(new kzb(cvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        lva lvaVar = this.N;
        arrayList.add(new kzb(lvaVar != null ? lvaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.d5));
        int i2 = gyb.fj;
        ImageView imageView = this.J;
        arrayList.add(new kzb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        int i3 = gyb.gj;
        arrayList.add(new kzb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i3));
        int i4 = gyb.dj;
        t7 t7Var = this.K;
        arrayList.add(new kzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new kzb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.bj));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.cj));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.hj));
        arrayList.add(new kzb(cvVar, 393216, new Class[]{cea.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.Wi));
        arrayList.add(new kzb(cvVar, 393216, new Class[]{cea.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.Zi));
        arrayList.add(new kzb(cvVar, 393248, new Class[]{cea.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.Vi));
        arrayList.add(new kzb(cvVar, 393248, new Class[]{cea.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.Yi));
        arrayList.add(new kzb(cvVar, 196608, new Class[]{fk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (jzb) null, gyb.zi));
        return arrayList;
    }

    public final boolean h0() {
        v12 v12Var = this.d.B2;
        return (v12Var == null || v12Var.getVisibility() == 8) ? false : true;
    }

    public final void i0(v65 v65Var) {
        PackageManager packageManager;
        this.V = v65Var;
        w52 w52Var = new w52(this, (byte) 4);
        yt4 yt4Var = v65Var.a;
        byte b = 5;
        c65 c65Var = new c65(w52Var, b);
        yt4Var.getClass();
        try {
            wle wleVar = (wle) yt4Var.b;
            okd okdVar = new okd(c65Var, (char) 0);
            Parcel R = wleVar.R();
            nwd.c(R, okdVar);
            wleVar.V(R, 42);
            byte b2 = 1;
            if (gyb.I.o() || bm.B(gyb.u0(gyb.X5, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((cff) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                this.V.g().x0();
                this.V.g().y0();
                this.V.g().w0();
                this.V.l(new x52(this));
                v65 v65Var2 = this.V;
                w52 w52Var2 = new w52(this, b);
                yt4 yt4Var2 = v65Var2.a;
                c65 c65Var2 = new c65((Object) w52Var2, (byte) 3);
                yt4Var2.getClass();
                try {
                    wle wleVar2 = (wle) yt4Var2.b;
                    okd okdVar2 = new okd(c65Var2, (byte) 0, false);
                    Parcel R2 = wleVar2.R();
                    nwd.c(R2, okdVar2);
                    wleVar2.V(R2, 99);
                    v65 v65Var3 = this.V;
                    c62 c62Var = new c62(this, (byte) 1);
                    yt4 yt4Var3 = v65Var3.a;
                    c65 c65Var3 = new c65(c62Var, b2);
                    yt4Var3.getClass();
                    try {
                        wle wleVar3 = (wle) yt4Var3.b;
                        okd okdVar3 = new okd(c65Var3, (byte) 0);
                        Parcel R3 = wleVar3.R();
                        nwd.c(R3, okdVar3);
                        wleVar3.V(R3, 36);
                        this.V.m(new p32((byte) 7));
                        u0();
                        bm.g3(new w52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = gyb.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, gyb.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.U = ki6.M0(2131749268, null);
                                    alertDialog$Builder.j(ki6.M0(2131751765, null), new x52(this));
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        bbd.g(e3);
                    }
                } catch (RemoteException e4) {
                    bbd.g(e4);
                }
            }
        } catch (RemoteException e5) {
            bbd.g(e5);
        }
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.e0);
        jq5 jq5Var = this.W;
        arrayList.add(jq5Var != null ? (p7a) ((mo2) jq5Var).b : null);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(jq5 jq5Var) {
        if (this.W == null || getParentActivity() == null) {
            return;
        }
        try {
            ((mo2) jq5Var).x();
            ((cff) a.j()).initializeMaps(a.b);
            ((mo2) this.W).p(new c62(this, (byte) 0));
            this.x0 = true;
            if (this.y0) {
                ((mo2) this.W).B();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // p22
    public final boolean k() {
        return true;
    }

    public final void k0(gw1 gw1Var, cyb cybVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            b32 b32Var = this.d;
            if (b != 7) {
                b32Var.h2.x(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (gw1Var != null && gw1Var.T7()) {
                    dk.I(getParentActivity(), gw1Var.a(), new b62(this, H, (byte) 0), cybVar);
                } else {
                    this.F0.b(H, this.G0, true, 0, 0L);
                    b32Var.W(true);
                }
            }
        }
    }

    @Override // p22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(cyb cybVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dk.A(getParentActivity()).show();
            return;
        }
        if (this.z0 == null || this.V == null) {
            return;
        }
        int i = gyb.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.J;
        izb.s(imageView, i, cybVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.f0.L(null);
        this.D0 = false;
        d0(((cff) a.j()).newCameraUpdateLatLng(new mq5(this.z0.getLatitude(), this.z0.getLongitude())));
    }

    public final /* synthetic */ void m0(gw1 gw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, cyb cybVar, Long l) {
        if (gw1Var != null && gw1Var.T7()) {
            dk.I(getParentActivity(), gw1Var.a(), new cf((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), cybVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final /* synthetic */ void n0(gw1 gw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, cyb cybVar) {
        byte b = 1;
        if (gw1Var != null && gw1Var.T7()) {
            dk.I(getParentActivity(), gw1Var.a(), new b62(this, tL_messageMediaVenue, b), cybVar);
        } else {
            this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
            this.d.W(true);
        }
    }

    public final void o0(gw1 gw1Var, cyb cybVar, int i) {
        i62 i62Var;
        gw1 gw1Var2;
        cyb cybVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        rj6 rj6Var = this.f0;
        b32 b32Var = this.d;
        byte b = 1;
        byte b2 = this.G0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = rj6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                b32Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = rj6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                b32Var.W(true);
                return;
            } else {
                i62Var = this;
                gw1Var2 = gw1Var;
                cybVar2 = cybVar;
            }
        } else {
            if (i == 1) {
                if (this.F0 == null || this.A0 == null) {
                    if (this.o0) {
                        dk.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = bm.c0(this.A0.getLatitude());
                    tL_messageMediaGeo.geo._long = bm.c0(this.A0.getLongitude());
                    dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new tv0((Object) this, (Object) gw1Var, (Object) tL_messageMediaGeo, (Object) cybVar, (byte) 4));
                    return;
                }
            }
            i62Var = this;
            gw1Var2 = gw1Var;
            cybVar2 = cybVar;
            if (i == 2 && b2 == 1) {
                ek6 locationController = i62Var.getLocationController();
                long j = i62Var.q0;
                if (locationController.i(j)) {
                    i62Var.getLocationController().k(j);
                    b32Var.W(true);
                    return;
                } else if (i62Var.z0 == null && i62Var.o0) {
                    dk.A(i62Var.getParentActivity()).show();
                    return;
                } else {
                    if (i62Var.F0 == null || i62Var.getParentActivity() == null || i62Var.z0 == null) {
                        return;
                    }
                    dk.B(i62Var.getParentActivity(), false, si3.D(j) ? b32Var.k1.getMessagesController().X1(Long.valueOf(j)) : null, new mg1(i62Var, b), i62Var.c).show();
                    return;
                }
            }
        }
        Object I = rj6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new tv0((Object) i62Var, (Object) gw1Var2, I, (Object) cybVar2, (byte) 5));
        }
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
            g0();
        }
    }

    public final /* synthetic */ void p0(Location location) {
        byte b;
        b32 b32Var = this.d;
        if (b32Var == null || b32Var.k1 == null) {
            return;
        }
        v0(location);
        rj6 rj6Var = this.f0;
        if (rj6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
            rj6Var.L(this.A0);
        }
        getLocationController().n(location, this.p0);
        this.p0 = false;
    }

    public final /* synthetic */ void q0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    public final /* synthetic */ void r0() {
        Activity parentActivity;
        if (!this.t0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.t0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        rj6 rj6Var = this.f0;
        b32 b32Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!b32Var.P0 || b32Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.n0 = true;
            if (rj6Var != null) {
                rj6Var.O(this.o0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !b32Var.P0 || b32Var.y4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.n0 = true;
        if (rj6Var != null) {
            rj6Var.O(this.o0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, uv7.o3);
    }

    public final void s0() {
        SurfaceView surfaceView;
        jq5 jq5Var;
        if (this.P == null || this.W == null || this.R) {
            return;
        }
        TextureView textureView = this.Q;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (jq5Var = this.W) != null)) {
            p7a p7aVar = (p7a) ((mo2) jq5Var).b;
            TextureView textureView2 = (TextureView) fr6.b(p7aVar, TextureView.class);
            this.Q = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) fr6.b(p7aVar, SurfaceView.class) : null;
            fr6 fr6Var = this.P;
            if (fr6Var.d != surfaceView2) {
                fr6Var.d = surfaceView2;
                fr6Var.c();
            }
            TextureView textureView3 = this.Q;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof h62)) {
                    this.Q.setSurfaceTextureListener(new h62(this, surfaceTextureListener));
                }
            }
            if (this.Q == null && surfaceView2 == null && this.V != null) {
                this.R = true;
                o();
            }
            z0();
        }
        TextureView textureView4 = this.Q;
        if (textureView4 == null) {
            this.P.c();
        } else if (textureView4 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (surfaceTextureListener2 instanceof h62) {
                return;
            }
            this.Q.setSurfaceTextureListener(new h62(this, surfaceTextureListener2));
        }
    }

    public void setDelegate(g62 g62Var) {
        this.F0 = g62Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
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
    public final void t0() {
        kd kdVar;
        cv cvVar;
        int i;
        int M;
        v65 v65Var;
        mq5 mq5Var;
        if (this.W == null || (kdVar = this.e0) == null || (cvVar = this.g0) == null) {
            return;
        }
        byte b = 0;
        hh9 M2 = cvVar.M(0);
        int top = M2 != null ? M2.a.getTop() + cvVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (M2 == null || top >= getMeasuredHeight()) {
            if (((p7a) ((mo2) this.W).b).getVisibility() == 0) {
                ((p7a) ((mo2) this.W).b).setVisibility(4);
                kdVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((p7a) ((mo2) this.W).b).getVisibility() == 4) {
            ((p7a) ((mo2) this.W).b).setVisibility(0);
            kdVar.setVisibility(0);
            z0();
        }
        float f = top;
        if (this.L0 < 1.0f) {
            int[] iArr = this.M0;
            getLocationInWindow(iArr);
            f = Math.min(top, bm.X1(this.L0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, M2.a.getTop()) + cvVar.getTop()) - max;
        int min = (Math.min(this.K0, cvVar.getMeasuredHeight()) + cvVar.getTop()) - max;
        this.N0 = bm.M(32.0f) + max2;
        this.O0 = min;
        this.P0 = Math.max(0, this.I0 - (getMeasuredHeight() - max));
        float f2 = max;
        kdVar.setTranslationY(f2);
        kdVar.invalidate();
        this.K.setTranslationY(max2);
        this.J.setTranslationY(-Math.max(0, this.I0 - min));
        int top2 = cvVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((cvVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.Y0) {
            this.Y0 = ceil;
            bm.f3(new w52(this, b));
        }
        float d = g37.d(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = d - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.Q == null && !this.R && this.W != null) {
            SurfaceView surfaceView = this.X0;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.X0 = (SurfaceView) fr6.b((p7a) ((mo2) this.W).b, SurfaceView.class);
            }
            if (this.X0 != null) {
                i = Math.max(0, (int) Math.ceil(((bm.M(12.0f) * this.L0) + f2) - f4));
                if (i != this.W0) {
                    this.W0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((p7a) ((mo2) this.W).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((p7a) ((mo2) this.W).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((p7a) ((mo2) this.W).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (d - f2)) - bm.M(48.0f);
                if (M != this.B0) {
                    this.B0 = M;
                    this.j0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((p7a) ((mo2) this.W).b).getMeasuredHeight() > 0 ? ((p7a) ((mo2) this.W).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                v65Var = this.V;
                if (v65Var == null) {
                    int i4 = this.Z0;
                    if (i3 == i4 && max4 == this.a1) {
                        return;
                    }
                    if (i4 < 0) {
                        mq5Var = getMapTarget();
                    } else if (ceil2 == this.T0 || this.U0) {
                        mq5Var = null;
                    } else {
                        v65Var.d();
                        mq5Var = (mq5) this.V.d().b;
                    }
                    this.T0 = ceil2;
                    this.Z0 = i3;
                    this.a1 = max4;
                    this.V.n(0, bm.M(6.0f) + i3, 0, bm.M(6.0f) + max4);
                    if (mq5Var != null) {
                        this.V.h(((cff) a.j()).newCameraUpdateLatLng(mq5Var));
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
        ((p7a) ((mo2) this.W).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (d - f2)) - bm.M(48.0f);
        if (M != this.B0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        v65Var = this.V;
        if (v65Var == null) {
        }
    }

    public final void u0() {
        i62 i62Var;
        b32 b32Var = this.d;
        if (!b32Var.P0) {
            Location lastLocation = getLastLocation();
            this.z0 = lastLocation;
            v0(lastLocation);
            return;
        }
        byte b = 2;
        if (b32Var.z4 != null) {
            bm.f3(new w52(this, b));
            return;
        }
        if (this.o0) {
            bm.f3(new w52(this, (byte) 8));
            return;
        }
        File file = b32Var.y4;
        boolean z = b32Var.x4;
        if (file != null) {
            if (!z) {
                i62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    bm.f3(new kz1(i62Var, fArr, (byte) 17));
                    return;
                }
                Location lastLocation2 = i62Var.getLastLocation();
                i62Var.z0 = lastLocation2;
                i62Var.v0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        bm.f3(new mta(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        i62Var = this;
        Location lastLocation22 = i62Var.getLastLocation();
        i62Var.z0 = lastLocation22;
        i62Var.v0(lastLocation22);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            f0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        lva lvaVar = this.N;
        if (lvaVar != null) {
            try {
                if (lvaVar.getSearchField() != null) {
                    lvaVar.getSearchField().setCursorColor(gyb.u0(gyb.d5, this.c));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            v65 v65Var = this.V;
            rj6 rj6Var = this.f0;
            if (v65Var == null) {
                rj6Var.M(location2);
                return;
            }
            mq5 mq5Var = new mq5(location.getLatitude(), location.getLongitude());
            if (rj6Var != null) {
                rj6Var.M(this.z0);
            }
            if (this.D0) {
                return;
            }
            this.A0 = new Location(location);
            if (this.E0) {
                d0(((cff) a.j()).newCameraUpdateLatLng(mq5Var));
                return;
            }
            this.E0 = true;
            this.V.h(((cff) a.j()).newCameraUpdateLatLngZoom(mq5Var, this.V.e() - 4.0f));
        }
    }

    public final void w0(double d, double d2) {
        eq5 newCameraUpdateLatLngZoom;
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
            mq5 mq5Var = new mq5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((cff) a.j()).newCameraUpdateLatLngZoom(mq5Var, this.V.f());
            } else {
                newCameraUpdateLatLngZoom = ((cff) a.j()).newCameraUpdateLatLngZoom(mq5Var, this.V.e() - 4.0f);
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            rj6 rj6Var = this.f0;
            if (d == 0.0d || d2 == 0.0d) {
                rj6Var.M(this.z0);
            } else {
                rj6Var.L(this.A0);
            }
            rj6Var.H();
            this.g0.B0(0, 1, null);
            this.C0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.D0 = true;
        }
    }

    @Override // p22
    public final void x() {
        uv7.e().n(this, uv7.A4);
        uv7.e().n(this, uv7.B4);
        this.O = true;
        kd kdVar = this.e0;
        if (kdVar != null) {
            kdVar.invalidate();
        }
        fr6 fr6Var = this.P;
        if (fr6Var != null) {
            fr6Var.i = true;
            fr6Var.g = false;
            fr6Var.f();
            fr6Var.d = null;
            fr6Var.e = null;
            fr6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof h62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((h62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            v65 v65Var = this.V;
            if (v65Var != null) {
                v65Var.k(false);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        jq5 jq5Var = this.W;
        b32 b32Var = this.d;
        if (jq5Var != null) {
            ((p7a) ((mo2) jq5Var).b).setTranslationY((-b32Var.b.getHeight()) * 3);
        }
        try {
            jq5 jq5Var2 = this.W;
            if (jq5Var2 != null) {
                ((mo2) jq5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            jq5 jq5Var3 = this.W;
            if (jq5Var3 != null) {
                ((mo2) jq5Var3).y();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        rj6 rj6Var = this.f0;
        if (rj6Var != null) {
            rj6Var.F();
        }
        f62 f62Var = this.i0;
        if (f62Var != null) {
            f62Var.F();
        }
        b32Var.h2.x(true);
        b32Var.h2.D().removeView(this.N);
    }

    public final void x0() {
        kd kdVar;
        if (this.W == null || (kdVar = this.e0) == null) {
            return;
        }
        cv cvVar = this.g0;
        hh9 M = cvVar.M(0);
        if (M != null) {
            M.a.getTop();
        } else {
            kdVar.getMeasuredHeight();
        }
        int i = this.J0;
        if (i < 0) {
            int M2 = bm.M(66.0f);
            byte b = this.G0;
            i = (b == 1 || b == 7 || b == 8) ? bm.M(66.0f) + M2 : M2;
        }
        int measuredHeight = (cvVar.getMeasuredHeight() - getBottomInset()) - i;
        this.K0 = measuredHeight;
        if (M != null) {
            int bottom = measuredHeight - M.a.getBottom();
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.T(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        t0();
    }

    @Override // p22
    public final boolean y() {
        x();
        return false;
    }

    public final void y0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.w0;
        gg9 gg9Var = this.h0;
        if (!z2) {
            gg9Var.setEmptyView(linearLayout);
        } else {
            gg9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        jq5 jq5Var;
        kd kdVar;
        fr6 fr6Var = this.P;
        if (fr6Var == null || (jq5Var = this.W) == null) {
            return;
        }
        p7a p7aVar = (p7a) ((mo2) jq5Var).b;
        boolean z = this.Q == null && !this.R && this.S && this.y0 && !this.O && (kdVar = this.e0) != null && o45.f().a && kdVar.getVisibility() == 0 && p7aVar.getParent() != null && p7aVar.getVisibility() == 0;
        if (fr6Var.g != z) {
            fr6Var.g = z;
            if (z) {
                fr6Var.c();
            } else {
                fr6Var.f();
            }
        }
    }
}
