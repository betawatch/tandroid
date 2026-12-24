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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c62 extends i22 implements h0c, tw7 {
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
    public final t7 K;
    public int K0;
    public final LinearLayout L;
    public float L0;
    public final TextView M;
    public final int[] M0;
    public final kxa N;
    public int N0;
    public boolean O;
    public int O0;
    public as6 P;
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
    public d75 V;
    public Object V0;
    public uq5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public pq5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final kd e0;
    public final dk6 f0;
    public final cv g0;
    public final bi9 h0;
    public final z52 i0;
    public final ImageView j0;
    public final x32 k0;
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

    public c62(u22 u22Var, Context context, final k0c k0cVar, boolean z) {
        super(u22Var, k0cVar, context);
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
        u22 u22Var2 = this.d;
        e eVar = u22Var2.k1;
        final zv1 zv1Var = eVar instanceof zv1 ? (zv1) eVar : null;
        long j0 = u22Var2.j0();
        this.q0 = j0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (!z || zv1Var == null || zv1Var.h != null || zv1Var.U7() || moc.D(zv1Var.i())) {
            this.G0 = (byte) 0;
            i = 0;
        } else {
            this.G0 = (byte) 1;
            i = 1;
        }
        xw7.e().b(this, xw7.D4);
        xw7.e().b(this, xw7.E4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        dk6 dk6Var = this.f0;
        if (dk6Var != null) {
            dk6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        this.o0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        kxa a = this.d.h2.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        a.setContentDescription(wi6.M0(2131745426, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = p0c.d5;
        r1c.X(searchField, i2, k0cVar);
        r1c.v(searchField, i2, k0cVar);
        r1c.D(searchField, p0c.Ge, k0cVar);
        new FrameLayout.LayoutParams(-1, bm.M(21.0f)).gravity = 83;
        kd kdVar = new kd((byte) 10, context, (Object) this);
        this.e0 = kdVar;
        kdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new jc1(p0c.B0().o()));
        t7 t7Var = new t7(context, null, 0, p0c.u0(p0c.dj, this.c), false, k0cVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(bm.M(10.0f));
        t7Var.setAdditionalYOffset(-bm.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, wi6.M0(2131748359, null), true, false, k0cVar);
        t7Var.d(3, R.drawable.msg_satellite, null, wi6.M0(2131745538, null), true, false, k0cVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, wi6.M0(2131748947, null), true, false, k0cVar);
        t7Var.setContentDescription(wi6.M0(2131754834, null));
        int M2 = bm.M(40.0f);
        int i3 = p0c.fj;
        int u0 = p0c.u0(i3, this.c);
        int i4 = p0c.gj;
        tx9 g0 = p0c.g0(M2, u0, p0c.u0(i4, this.c));
        cdf.a(t7Var);
        t7Var.setTranslationZ(bm.M(2.0f));
        sj sjVar = svc.a;
        t7Var.setOutlineProvider(sjVar);
        n1c M3 = r1c.M(i3);
        n1c M4 = r1c.M(i4);
        t7Var.setBackground(g0);
        r1c.j(t7Var, g0, M3, M4, k0cVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        kdVar.addView(t7Var, o6f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new u81(this, (byte) 12));
        t7Var.setDelegate(new r52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        tx9 g02 = p0c.g0(bm.M(40.0f), p0c.u0(i3, this.c), p0c.u0(i4, this.c));
        cdf.a(imageView);
        imageView.setTranslationZ(bm.M(2.0f));
        imageView.setOutlineProvider(sjVar);
        n1c M5 = r1c.M(i3);
        n1c M6 = r1c.M(i4);
        imageView.setBackground(g02);
        r1c.j(imageView, g02, M5, M6, k0cVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = p0c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i5, k0cVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(wi6.M0(2131754826, null));
        kdVar.addView(imageView, o6f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new cd1((Object) this, (Object) k0cVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, o6f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        r1c.s(imageView2, p0c.Q5, k0cVar, mode);
        linearLayout.addView(imageView2, o6f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = p0c.R5;
        r1c.X(textView, i6, k0cVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        xu2.p(17.0f, 1, 2131747776, textView, null);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = j;
        r1c.X(j, i6, k0cVar);
        j.setGravity(17);
        j.setTextSize(1, 15.0f);
        j.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(j, o6f.t(-2, -2, 17, 0, 6, 0, 0));
        cv cvVar = new cv(this, context, k0cVar, (byte) 9);
        this.g0 = cvVar;
        setBlur3Capture(cvVar);
        this.n = true;
        cvVar.setClipToPadding(false);
        dk6 dk6Var2 = new dk6(context, i, j0, true, k0cVar, this.d.P0, false, false);
        this.f0 = dk6Var2;
        cvVar.setAdapter(dk6Var2);
        u22 u22Var3 = this.d;
        dk6Var2.X = u22Var3 != null && (u22Var3.I0 || u22Var3.Q0);
        cvVar.setItemAnimator(null);
        dk6Var2.O(this.o0, this.n0);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.z1();
        x32 x32Var = new x32(this, cvVar);
        this.k0 = x32Var;
        cvVar.setLayoutManager(x32Var);
        addView(cvVar, o6f.e(-1, -1, 51));
        cvVar.setOnScrollListener(new y52(this, b));
        cvVar.setOnItemClickListener(new ph9(this) { // from class: t52
            public final /* synthetic */ c62 b;

            {
                this.b = this;
            }

            @Override // ph9
            public final void e(int i7, View view2) {
                byte b2 = b;
                k0c k0cVar2 = k0cVar;
                zv1 zv1Var2 = zv1Var;
                c62 c62Var = this.b;
                switch (b2) {
                    case 0:
                        c62Var.n0(zv1Var2, k0cVar2, i7);
                        break;
                    default:
                        c62Var.j0(zv1Var2, k0cVar2, i7);
                        break;
                }
            }
        });
        dk6Var2.P(this.H0);
        addView(kdVar, indexOfChild(cvVar), o6f.e(-1, -1, 51));
        uq5 onCreateMapView = ((lif) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        ko2 ko2Var = (ko2) onCreateMapView;
        ko2Var.c = new r52(this);
        ko2Var.d = new n11((Object) this, (Object) k0cVar, (byte) 24);
        new Thread(new u52(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        kdVar.addView(imageView3, o6f.e(28, 48, 49));
        bi9 bi9Var = new bi9(context, k0cVar);
        this.h0 = bi9Var;
        bi9Var.setSections(true);
        bi9Var.setClipToPadding(false);
        bi9Var.setVisibility(8);
        bi9Var.setLayoutManager(new cc6(1, false));
        z52 z52Var2 = new z52(this, context, k0cVar, this.d.P0);
        this.i0 = z52Var2;
        z52Var2.n = new r52(this);
        bi9Var.setItemAnimator(null);
        addView(bi9Var, o6f.e(-1, -1, 51));
        a(bi9Var);
        if (this.d.H4 != null) {
            this.P = new as6(new q52(this, (byte) 9));
        }
        final byte b2 = 1;
        bi9Var.setOnScrollListener(new y52(this, b2));
        bi9Var.setOnItemClickListener(new ph9(this) { // from class: t52
            public final /* synthetic */ c62 b;

            {
                this.b = this;
            }

            @Override // ph9
            public final void e(int i7, View view2) {
                byte b22 = b2;
                k0c k0cVar2 = k0cVar;
                zv1 zv1Var2 = zv1Var;
                c62 c62Var = this.b;
                switch (b22) {
                    case 0:
                        c62Var.n0(zv1Var2, k0cVar2, i7);
                        break;
                    default:
                        c62Var.j0(zv1Var2, k0cVar2, i7);
                        break;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        g0();
        return bm.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!g0()) {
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

    private qk6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return bm.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return bm.M(8.0f) + this.d.T.c;
    }

    private xq5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new xq5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new xq5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private pk7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        u22 u22Var = this.d;
        if (u22Var == null || (eVar = u22Var.k1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private znc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    public final void A0() {
        if (this.W == null || this.e0 == null || getMeasuredHeight() == 0) {
            return;
        }
        cv cvVar = this.g0;
        cj9 N = cvVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            dk6 dk6Var = this.f0;
            int b = dk6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.J0 = bottom - view.getBottom();
                    break;
                }
                if (dk6Var.d(i) != 11) {
                    cj9 N2 = cvVar.N(i);
                    if (N2 == null) {
                        break;
                    } else {
                        bottom = Math.max(bottom, N2.a.getBottom());
                    }
                }
                i++;
            }
        }
        int i2 = this.J0;
        if (i2 < 0) {
            int M = bm.M(66.0f);
            byte b2 = this.G0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? bm.M(66.0f) + M : M;
        }
        int measuredHeight = (cvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(bm.M(120.0f), measuredHeight - cvVar.getPaddingTop());
        if (measuredHeight2 == this.I0 && max == this.H0) {
            return;
        }
        this.I0 = measuredHeight2;
        this.H0 = max;
        bm.g3(new q52(this, (byte) 3));
    }

    @Override // i22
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

    @Override // i22
    public final void C() {
        this.S = false;
        z0();
    }

    @Override // i22
    public final void H() {
        u22 u22Var = this.d;
        this.f0.U = (u22Var == null || u22Var.G) ? false : true;
    }

    @Override // i22
    public final void I(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override // i22
    public final void M() {
        uq5 uq5Var = this.W;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).y();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        this.y0 = false;
        z0();
    }

    @Override // i22
    public final void N(int i, int i2) {
        int i3;
        u22 u22Var = this.d;
        if (u22Var.h2.N || u22Var.y2.J() > bm.M(20.0f)) {
            u22Var.J = false;
            i3 = 0;
        } else {
            i3 = (u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            u22Var.J = true;
        }
        this.g0.y1(0, i3, 0, getMinBottomInset());
        this.h0.y1(0, 0, 0, this.f);
    }

    @Override // i22
    public final void O() {
        uq5 uq5Var = this.W;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).z();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        this.y0 = true;
        z0();
    }

    @Override // i22
    public final void R(iz izVar) {
        this.L0 = izVar.v;
        t0();
    }

    @Override // i22
    public final void T(i22 i22Var) {
        setHeaderTitle(wi6.M0(2131745040, null));
        byte b = 1;
        if (((k9a) ((ko2) this.W).b).getParent() == null) {
            k9a k9aVar = (k9a) ((ko2) this.W).b;
            FrameLayout.LayoutParams e = o6f.e(-1, bm.M(10.0f) + this.H0, 51);
            kd kdVar = this.e0;
            kdVar.addView(k9aVar, 0, e);
            kdVar.addView(this.d0, 1, o6f.c(-1.0f, -1));
        }
        this.S = true;
        uq5 uq5Var = this.W;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).z();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        this.y0 = true;
        s0();
        z0();
        d75 d75Var = this.V;
        if (d75Var != null) {
            try {
                d75Var.k(true);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        f0();
        bm.h3(new q52(this, b), this.d.d3.I() ? 200L : 0L);
        this.k0.g1(0, 0);
        x0();
    }

    @Override // i22
    public final void V() {
        this.g0.E0(0);
    }

    @Override // i22
    public final boolean Z() {
        return false;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.h5));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.Bi));
        hashSet.add(Integer.valueOf(p0c.Xi));
        hashSet.add(Integer.valueOf(p0c.aj));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
    }

    @Override // i22
    public final void b0(ir irVar) {
        irVar.a(this.P0);
        irVar.d(this.O);
        irVar.d(this.R);
        TextureView textureView = this.Q;
        irVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(pq5 pq5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        d75 d75Var = this.V;
        a57 a57Var = new a57((Object) this, obj, (byte) 13);
        xq4 xq4Var = d75Var.a;
        dl0 dl0Var = ((a75) pq5Var).a;
        pr4 pr4Var = new pr4((Object) a57Var, (byte) 5);
        xq4Var.getClass();
        try {
            saf.i(dl0Var, "CameraUpdate must not be null.");
            epe epeVar = (epe) xq4Var.b;
            xr5 xr5Var = dl0Var.a;
            wnd wndVar = new wnd(pr4Var);
            Parcel R = epeVar.R();
            xzd.c(R, xr5Var);
            xzd.c(R, wndVar);
            epeVar.V(R, 6);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final void d0() {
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
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.W).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
            layoutParams2.height = getMapContentHeight() - this.W0;
            ((k9a) ((ko2) this.W).b).setLayoutParams(layoutParams2);
        }
        this.f0.P(this.H0);
        cv cvVar = this.g0;
        cj9 N = cvVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                view.getLayoutParams().height = this.H0;
                view.requestLayout();
            }
        }
        x32 x32Var = this.k0;
        x32Var.M = 0;
        x32Var.o1();
        cvVar.requestLayout();
        x0();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.D4;
        dk6 dk6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            u0();
            if (dk6Var != null) {
                dk6Var.O(this.o0, this.n0);
            }
            d75 d75Var = this.V;
            if (d75Var != null) {
                try {
                    d75Var.k(true);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else if (i == xw7.E4) {
            this.o0 = true;
            this.n0 = false;
            if (dk6Var != null) {
                dk6Var.O(true, false);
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
            t7Var.setIconColor(p0c.u0(p0c.dj, this.c));
            this.K.I(p0c.u0(p0c.A8, this.c));
            this.K.O(p0c.u0(p0c.z8, this.c), true);
            this.K.O(p0c.u0(p0c.y8, this.c), false);
        }
        if (this.V != null) {
            boolean z = p0c.I.o() || bm.B(p0c.u0(p0c.X5, this.c)) < 0.721f;
            boolean z2 = this.l0;
            if (z) {
                if (z2) {
                    return;
                }
                this.l0 = true;
                this.V.i(((lif) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    @Override // i22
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
                int u0 = p0c.u0(p0c.b5, this.c);
                Paint paint = this.T;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    uq5 uq5Var = this.W;
                    k9a k9aVar = uq5Var != null ? (k9a) ((ko2) uq5Var).b : null;
                    if (k9aVar != null && k9aVar.getParent() == kdVar && k9aVar.getVisibility() == 0 && k9aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, k9aVar, false);
                        } else if (this.P != null) {
                            float x2 = k9aVar.getX() + x;
                            float y2 = k9aVar.getY() + y;
                            float x3 = k9aVar.getX() + x + k9aVar.getWidth();
                            float y3 = k9aVar.getY() + y + k9aVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, k9aVar.getAlpha());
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
        cv cvVar = this.g0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cvVar.getLayoutParams();
        layoutParams.topMargin = N0;
        cvVar.setLayoutParams(layoutParams);
        kd kdVar = this.e0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.I0;
        kdVar.setLayoutParams(layoutParams2);
        bi9 bi9Var = this.h0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bi9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        bi9Var.setLayoutParams(layoutParams3);
        int i = this.H0;
        dk6 dk6Var = this.f0;
        dk6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.W).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = bm.M(10.0f) + this.I0;
            ((k9a) ((ko2) this.W).b).setLayoutParams(layoutParams4);
        }
        dk6Var.f();
        x0();
    }

    public final boolean g0() {
        o12 o12Var = this.d.B2;
        return (o12Var == null || o12Var.getVisibility() == 8) ? false : true;
    }

    @Override // i22
    public int getButtonsHideOffset() {
        return bm.M(56.0f);
    }

    @Override // i22
    public int getCurrentItemTop() {
        cv cvVar = this.g0;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        lh9 lh9Var = (lh9) cvVar.N(0);
        return bm.M(56.0f) + (lh9Var != null ? Math.max((int) lh9Var.a.getY(), 0) : 0);
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // i22
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override // i22
    public int getSheetTopMoveDelta() {
        return bm.M(11.0f);
    }

    @Override // i22
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        b20 b20Var = new b20(this, (byte) 3);
        arrayList.add(new t1c(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        int i = p0c.u5;
        cv cvVar = this.g0;
        arrayList.add(new t1c(cvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        kxa kxaVar = this.N;
        arrayList.add(new t1c(kxaVar != null ? kxaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        int i2 = p0c.fj;
        ImageView imageView = this.J;
        arrayList.add(new t1c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.gj;
        arrayList.add(new t1c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        int i4 = p0c.dj;
        t7 t7Var = this.K;
        arrayList.add(new t1c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new t1c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.bj));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.cj));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hj));
        arrayList.add(new t1c(cvVar, 393216, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Wi));
        arrayList.add(new t1c(cvVar, 393216, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Zi));
        arrayList.add(new t1c(cvVar, 393248, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Vi));
        arrayList.add(new t1c(cvVar, 393248, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Yi));
        arrayList.add(new t1c(cvVar, 196608, new Class[]{rk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.zi));
        return arrayList;
    }

    public final void h0(d75 d75Var) {
        PackageManager packageManager;
        this.V = d75Var;
        byte b = 4;
        q52 q52Var = new q52(this, b);
        xq4 xq4Var = d75Var.a;
        byte b2 = 6;
        c45 c45Var = new c45(q52Var, b2);
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            wnd wndVar = new wnd(c45Var, (char) 0);
            Parcel R = epeVar.R();
            xzd.c(R, wndVar);
            epeVar.V(R, 42);
            if (p0c.I.o() || bm.B(p0c.u0(p0c.X5, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((lif) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                this.V.g().Q0();
                this.V.g().R0();
                this.V.g().P0();
                this.V.l(new r52(this));
                d75 d75Var2 = this.V;
                q52 q52Var2 = new q52(this, (byte) 5);
                xq4 xq4Var2 = d75Var2.a;
                c45 c45Var2 = new c45(q52Var2, b);
                xq4Var2.getClass();
                try {
                    epe epeVar2 = (epe) xq4Var2.b;
                    wnd wndVar2 = new wnd(c45Var2, (byte) 0, false);
                    Parcel R2 = epeVar2.R();
                    xzd.c(R2, wndVar2);
                    epeVar2.V(R2, 99);
                    d75 d75Var3 = this.V;
                    w52 w52Var = new w52(this, (byte) 1);
                    xq4 xq4Var3 = d75Var3.a;
                    c45 c45Var3 = new c45((Object) w52Var, (byte) 2);
                    xq4Var3.getClass();
                    try {
                        epe epeVar3 = (epe) xq4Var3.b;
                        wnd wndVar3 = new wnd(c45Var3, (byte) 0);
                        Parcel R3 = epeVar3.R();
                        xzd.c(R3, wndVar3);
                        epeVar3.V(R3, 36);
                        this.V.m(new i32((byte) 7));
                        u0();
                        bm.h3(new q52(this, b2), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = p0c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, p0c.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.U = wi6.M0(2131749219, null);
                                    alertDialog$Builder.j(wi6.M0(2131751762, null), new r52(this));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        hed.f(e3);
                    }
                } catch (RemoteException e4) {
                    hed.f(e4);
                }
            }
        } catch (RemoteException e5) {
            hed.f(e5);
        }
    }

    public final void i0(uq5 uq5Var) {
        if (this.W == null || getParentActivity() == null) {
            return;
        }
        try {
            ((ko2) uq5Var).w();
            ((lif) a.j()).initializeMaps(a.b);
            ((ko2) this.W).p(new w52(this, (byte) 0));
            this.x0 = true;
            if (this.y0) {
                ((ko2) this.W).z();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.e0);
        uq5 uq5Var = this.W;
        arrayList.add(uq5Var != null ? (k9a) ((ko2) uq5Var).b : null);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(zv1 zv1Var, k0c k0cVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            u22 u22Var = this.d;
            if (b != 7) {
                u22Var.h2.w(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (zv1Var != null && zv1Var.U7()) {
                    dk.I(getParentActivity(), zv1Var.a(), new v52(this, H, (byte) 0), k0cVar);
                } else {
                    this.F0.b(H, this.G0, true, 0, 0L);
                    u22Var.V(true);
                }
            }
        }
    }

    @Override // i22
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(k0c k0cVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dk.A(getParentActivity()).show();
            return;
        }
        if (this.z0 == null || this.V == null) {
            return;
        }
        int i = p0c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.J;
        r1c.s(imageView, i, k0cVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.f0.L(null);
        this.D0 = false;
        c0(((lif) a.j()).newCameraUpdateLatLng(new xq5(this.z0.getLatitude(), this.z0.getLongitude())));
    }

    @Override // i22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(zv1 zv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, k0c k0cVar, Long l) {
        if (zv1Var != null && zv1Var.U7()) {
            dk.I(getParentActivity(), zv1Var.a(), new cf((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), k0cVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void m0(zv1 zv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, k0c k0cVar) {
        byte b = 1;
        if (zv1Var != null && zv1Var.U7()) {
            dk.I(getParentActivity(), zv1Var.a(), new v52(this, tL_messageMediaVenue, b), k0cVar);
        } else {
            this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void n0(zv1 zv1Var, k0c k0cVar, int i) {
        c62 c62Var;
        zv1 zv1Var2;
        k0c k0cVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        dk6 dk6Var = this.f0;
        u22 u22Var = this.d;
        byte b = 1;
        byte b2 = this.G0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = dk6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                u22Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = dk6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                u22Var.V(true);
                return;
            } else {
                c62Var = this;
                zv1Var2 = zv1Var;
                k0cVar2 = k0cVar;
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
                    dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + 1, new pv0((Object) this, (Object) zv1Var, (Object) tL_messageMediaGeo, (Object) k0cVar, (byte) 4));
                    return;
                }
            }
            c62Var = this;
            zv1Var2 = zv1Var;
            k0cVar2 = k0cVar;
            if (i == 2 && b2 == 1) {
                qk6 locationController = c62Var.getLocationController();
                long j = c62Var.q0;
                if (locationController.i(j)) {
                    c62Var.getLocationController().k(j);
                    u22Var.V(true);
                    return;
                } else if (c62Var.z0 == null && c62Var.o0) {
                    dk.A(c62Var.getParentActivity()).show();
                    return;
                } else {
                    if (c62Var.F0 == null || c62Var.getParentActivity() == null || c62Var.z0 == null) {
                        return;
                    }
                    dk.B(c62Var.getParentActivity(), false, qi3.D(j) ? u22Var.k1.getMessagesController().Z1(Long.valueOf(j)) : null, new jg1(c62Var, b), c62Var.c).show();
                    return;
                }
            }
        }
        Object I = dk6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + 1, new pv0((Object) c62Var, (Object) zv1Var2, I, (Object) k0cVar2, (byte) 5));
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
            f0();
        }
    }

    public final /* synthetic */ void p0(Location location) {
        byte b;
        u22 u22Var = this.d;
        if (u22Var == null || u22Var.k1 == null) {
            return;
        }
        v0(location);
        dk6 dk6Var = this.f0;
        if (dk6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
            dk6Var.L(this.A0);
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

    @Override // i22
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
        dk6 dk6Var = this.f0;
        u22 u22Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!u22Var.P0 || u22Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.n0 = true;
            if (dk6Var != null) {
                dk6Var.O(this.o0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !u22Var.P0 || u22Var.y4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.n0 = true;
        if (dk6Var != null) {
            dk6Var.O(this.o0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, xw7.o3);
    }

    public final void s0() {
        SurfaceView surfaceView;
        uq5 uq5Var;
        if (this.P == null || this.W == null || this.R) {
            return;
        }
        TextureView textureView = this.Q;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (uq5Var = this.W) != null)) {
            k9a k9aVar = (k9a) ((ko2) uq5Var).b;
            TextureView textureView2 = (TextureView) as6.b(k9aVar, TextureView.class);
            this.Q = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) as6.b(k9aVar, SurfaceView.class) : null;
            as6 as6Var = this.P;
            if (as6Var.d != surfaceView2) {
                as6Var.d = surfaceView2;
                as6Var.c();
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
                o();
            }
            z0();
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

    public void setDelegate(a62 a62Var) {
        this.F0 = a62Var;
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
        d75 d75Var;
        xq5 xq5Var;
        if (this.W == null || (kdVar = this.e0) == null || (cvVar = this.g0) == null) {
            return;
        }
        byte b = 0;
        cj9 N = cvVar.N(0);
        int top = N != null ? N.a.getTop() + cvVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((k9a) ((ko2) this.W).b).getVisibility() == 0) {
                ((k9a) ((ko2) this.W).b).setVisibility(4);
                kdVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((k9a) ((ko2) this.W).b).getVisibility() == 4) {
            ((k9a) ((ko2) this.W).b).setVisibility(0);
            kdVar.setVisibility(0);
            z0();
        }
        float f = top;
        if (this.L0 < 1.0f) {
            int[] iArr = this.M0;
            getLocationInWindow(iArr);
            f = Math.min(top, bm.Y1(this.L0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, N.a.getTop()) + cvVar.getTop()) - max;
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
            bm.g3(new q52(this, b));
        }
        float d = j47.d(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = d - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.Q == null && !this.R && this.W != null) {
            SurfaceView surfaceView = this.X0;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.X0 = (SurfaceView) as6.b((k9a) ((ko2) this.W).b, SurfaceView.class);
            }
            if (this.X0 != null) {
                i = Math.max(0, (int) Math.ceil(((bm.M(12.0f) * this.L0) + f2) - f4));
                if (i != this.W0) {
                    this.W0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.W).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((k9a) ((ko2) this.W).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((k9a) ((ko2) this.W).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (d - f2)) - bm.M(48.0f);
                if (M != this.B0) {
                    this.B0 = M;
                    this.j0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((k9a) ((ko2) this.W).b).getMeasuredHeight() > 0 ? ((k9a) ((ko2) this.W).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                d75Var = this.V;
                if (d75Var == null) {
                    int i4 = this.Z0;
                    if (i3 == i4 && max4 == this.a1) {
                        return;
                    }
                    if (i4 < 0) {
                        xq5Var = getMapTarget();
                    } else if (ceil2 == this.T0 || this.U0) {
                        xq5Var = null;
                    } else {
                        d75Var.d();
                        xq5Var = (xq5) this.V.d().b;
                    }
                    this.T0 = ceil2;
                    this.Z0 = i3;
                    this.a1 = max4;
                    this.V.n(0, bm.M(6.0f) + i3, 0, bm.M(6.0f) + max4);
                    if (xq5Var != null) {
                        this.V.h(((lif) a.j()).newCameraUpdateLatLng(xq5Var));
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
        ((k9a) ((ko2) this.W).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (d - f2)) - bm.M(48.0f);
        if (M != this.B0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        d75Var = this.V;
        if (d75Var == null) {
        }
    }

    public final void u0() {
        c62 c62Var;
        u22 u22Var = this.d;
        if (!u22Var.P0) {
            Location lastLocation = getLastLocation();
            this.z0 = lastLocation;
            v0(lastLocation);
            return;
        }
        byte b = 2;
        if (u22Var.z4 != null) {
            bm.g3(new q52(this, b));
            return;
        }
        if (this.o0) {
            bm.g3(new q52(this, (byte) 8));
            return;
        }
        File file = u22Var.y4;
        boolean z = u22Var.x4;
        if (file != null) {
            if (!z) {
                c62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    bm.g3(new dz1(c62Var, fArr, (byte) 17));
                    return;
                }
                Location lastLocation2 = c62Var.getLastLocation();
                c62Var.z0 = lastLocation2;
                c62Var.v0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        bm.g3(new dva(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        c62Var = this;
        Location lastLocation22 = c62Var.getLastLocation();
        c62Var.z0 = lastLocation22;
        c62Var.v0(lastLocation22);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        kxa kxaVar = this.N;
        if (kxaVar != null) {
            try {
                if (kxaVar.getSearchField() != null) {
                    kxaVar.getSearchField().setCursorColor(p0c.u0(p0c.d5, this.c));
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            d75 d75Var = this.V;
            dk6 dk6Var = this.f0;
            if (d75Var == null) {
                dk6Var.M(location2);
                return;
            }
            xq5 xq5Var = new xq5(location.getLatitude(), location.getLongitude());
            if (dk6Var != null) {
                dk6Var.M(this.z0);
            }
            if (this.D0) {
                return;
            }
            this.A0 = new Location(location);
            if (this.E0) {
                c0(((lif) a.j()).newCameraUpdateLatLng(xq5Var));
                return;
            }
            this.E0 = true;
            this.V.h(((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, this.V.e() - 4.0f));
        }
    }

    @Override // i22
    public final void w() {
        xw7.e().n(this, xw7.D4);
        xw7.e().n(this, xw7.E4);
        this.O = true;
        kd kdVar = this.e0;
        if (kdVar != null) {
            kdVar.invalidate();
        }
        as6 as6Var = this.P;
        if (as6Var != null) {
            as6Var.i = true;
            as6Var.g = false;
            as6Var.f();
            as6Var.d = null;
            as6Var.e = null;
            as6Var.f = null;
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
            d75 d75Var = this.V;
            if (d75Var != null) {
                d75Var.k(false);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        uq5 uq5Var = this.W;
        u22 u22Var = this.d;
        if (uq5Var != null) {
            ((k9a) ((ko2) uq5Var).b).setTranslationY((-u22Var.b.getHeight()) * 3);
        }
        try {
            uq5 uq5Var2 = this.W;
            if (uq5Var2 != null) {
                ((ko2) uq5Var2).y();
            }
        } catch (Exception unused) {
        }
        try {
            uq5 uq5Var3 = this.W;
            if (uq5Var3 != null) {
                ((ko2) uq5Var3).x();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        dk6 dk6Var = this.f0;
        if (dk6Var != null) {
            dk6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        u22Var.h2.w(true);
        u22Var.h2.D().removeView(this.N);
    }

    public final void w0(double d, double d2) {
        pq5 newCameraUpdateLatLngZoom;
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
            xq5 xq5Var = new xq5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, this.V.f());
            } else {
                newCameraUpdateLatLngZoom = ((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, this.V.e() - 4.0f);
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            dk6 dk6Var = this.f0;
            if (d == 0.0d || d2 == 0.0d) {
                dk6Var.M(this.z0);
            } else {
                dk6Var.L(this.A0);
            }
            dk6Var.H();
            this.g0.C0(0, 1, null);
            this.C0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.D0 = true;
        }
    }

    @Override // i22
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        kd kdVar;
        if (this.W == null || (kdVar = this.e0) == null) {
            return;
        }
        cv cvVar = this.g0;
        cj9 N = cvVar.N(0);
        if (N != null) {
            N.a.getTop();
        } else {
            kdVar.getMeasuredHeight();
        }
        int i = this.J0;
        if (i < 0) {
            int M = bm.M(66.0f);
            byte b = this.G0;
            i = (b == 1 || b == 7 || b == 8) ? bm.M(66.0f) + M : M;
        }
        int measuredHeight = (cvVar.getMeasuredHeight() - getBottomInset()) - i;
        this.K0 = measuredHeight;
        if (N != null) {
            int bottom = measuredHeight - N.a.getBottom();
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        t0();
    }

    public final void y0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.w0;
        bi9 bi9Var = this.h0;
        if (!z2) {
            bi9Var.setEmptyView(linearLayout);
        } else {
            bi9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        uq5 uq5Var;
        kd kdVar;
        as6 as6Var = this.P;
        if (as6Var == null || (uq5Var = this.W) == null) {
            return;
        }
        k9a k9aVar = (k9a) ((ko2) uq5Var).b;
        boolean z = this.Q == null && !this.R && this.S && this.y0 && !this.O && (kdVar = this.e0) != null && x45.f().a && kdVar.getVisibility() == 0 && k9aVar.getParent() != null && k9aVar.getVisibility() == 0;
        if (as6Var.g != z) {
            as6Var.g = z;
            if (z) {
                as6Var.c();
            } else {
                as6Var.f();
            }
        }
    }
}
