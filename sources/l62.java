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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l62 extends t22 implements fwb, zu7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public j62 F0;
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
    public final eua N;
    public int N0;
    public boolean O;
    public int O0;
    public hq6 P;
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
    public a65 V;
    public Object V0;
    public kp5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public fp5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final kd e0;
    public final ri6 f0;
    public final cv g0;
    public final hf9 h0;
    public final i62 i0;
    public final ImageView j0;
    public final h42 k0;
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

    public l62(f32 f32Var, Context context, final iwb iwbVar, boolean z) {
        super(f32Var, iwbVar, context);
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
        f32 f32Var2 = this.d;
        e eVar = f32Var2.k1;
        final kw1 kw1Var = eVar instanceof kw1 ? (kw1) eVar : null;
        long k0 = f32Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (!z || kw1Var == null || kw1Var.h != null || kw1Var.W7() || bkc.D(kw1Var.i())) {
            this.G0 = (byte) 0;
            i = 0;
        } else {
            this.G0 = (byte) 1;
            i = 1;
        }
        dv7.e().b(this, dv7.A4);
        dv7.e().b(this, dv7.B4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        ri6 ri6Var = this.f0;
        if (ri6Var != null) {
            ri6Var.F();
        }
        i62 i62Var = this.i0;
        if (i62Var != null) {
            i62Var.F();
        }
        this.o0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        eua a = this.d.h2.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new z20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        a.setContentDescription(kh6.M0(2131745500, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = nwb.j5;
        lxb.X(searchField, i2, iwbVar);
        lxb.v(searchField, i2, iwbVar);
        lxb.D(searchField, nwb.Me, iwbVar);
        new FrameLayout.LayoutParams(-1, bm.M(21.0f)).gravity = 83;
        kd kdVar = new kd((byte) 10, context, (Object) this);
        this.e0 = kdVar;
        kdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new jc1(nwb.C0().o()));
        t7 t7Var = new t7(context, null, 0, nwb.w0(nwb.jj, this.c), false, iwbVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(bm.M(10.0f));
        t7Var.setAdditionalYOffset(-bm.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, kh6.M0(2131748425, null), true, false, iwbVar);
        t7Var.d(3, R.drawable.msg_satellite, null, kh6.M0(2131745612, null), true, false, iwbVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, kh6.M0(2131749013, null), true, false, iwbVar);
        t7Var.setContentDescription(kh6.M0(2131754834, null));
        int M2 = bm.M(40.0f);
        int i3 = nwb.lj;
        int w0 = nwb.w0(i3, this.c);
        int i4 = nwb.mj;
        pg0 h0 = nwb.h0(M2, w0, nwb.w0(i4, this.c));
        w7f.a(t7Var);
        t7Var.setTranslationZ(bm.M(2.0f));
        sj sjVar = qqc.a;
        t7Var.setOutlineProvider(sjVar);
        hxb M3 = lxb.M(i3);
        hxb M4 = lxb.M(i4);
        t7Var.setBackground(h0);
        lxb.j(t7Var, h0, M3, M4, iwbVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        kdVar.addView(t7Var, k1f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new u81(this, (byte) 12));
        t7Var.setDelegate(new b62(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        pg0 h02 = nwb.h0(bm.M(40.0f), nwb.w0(i3, this.c), nwb.w0(i4, this.c));
        w7f.a(imageView);
        imageView.setTranslationZ(bm.M(2.0f));
        imageView.setOutlineProvider(sjVar);
        hxb M5 = lxb.M(i3);
        hxb M6 = lxb.M(i4);
        imageView.setBackground(h02);
        lxb.j(imageView, h02, M5, M6, iwbVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = nwb.kj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i5, iwbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(kh6.M0(2131754826, null));
        kdVar.addView(imageView, k1f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new cd1((Object) this, (Object) iwbVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, k1f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new m12((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        lxb.s(imageView2, nwb.W5, iwbVar, mode);
        linearLayout.addView(imageView2, k1f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = nwb.X5;
        lxb.X(textView, i6, iwbVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        lu2.q(17.0f, 1, 2131747849, textView, null);
        TextView m = js8.m(linearLayout, textView, k1f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        lxb.X(m, i6, iwbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(m, k1f.t(-2, -2, 17, 0, 6, 0, 0));
        cv cvVar = new cv(this, context, iwbVar, (byte) 9);
        this.g0 = cvVar;
        setBlur3Capture(cvVar);
        this.n = true;
        cvVar.setClipToPadding(false);
        ri6 ri6Var2 = new ri6(context, i, k0, true, iwbVar, this.d.P0, false, false);
        this.f0 = ri6Var2;
        cvVar.setAdapter(ri6Var2);
        f32 f32Var3 = this.d;
        ri6Var2.X = f32Var3 != null && (f32Var3.I0 || f32Var3.Q0);
        cvVar.setItemAnimator(null);
        ri6Var2.O(this.o0, this.n0);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.y1();
        h42 h42Var = new h42(this, cvVar);
        this.k0 = h42Var;
        cvVar.setLayoutManager(h42Var);
        addView(cvVar, k1f.e(-1, -1, 51));
        cvVar.setOnScrollListener(new h62(this, b));
        cvVar.setOnItemClickListener(new ve9(this) { // from class: c62
            public final /* synthetic */ l62 b;

            {
                this.b = this;
            }

            @Override // ve9
            public final void d(int i7, View view2) {
                byte b2 = b;
                iwb iwbVar2 = iwbVar;
                kw1 kw1Var2 = kw1Var;
                l62 l62Var = this.b;
                switch (b2) {
                    case 0:
                        l62Var.n0(kw1Var2, iwbVar2, i7);
                        break;
                    default:
                        l62Var.j0(kw1Var2, iwbVar2, i7);
                        break;
                }
            }
        });
        ri6Var2.P(this.H0);
        addView(kdVar, indexOfChild(cvVar), k1f.e(-1, -1, 51));
        kp5 onCreateMapView = ((edf) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        ao2 ao2Var = (ao2) onCreateMapView;
        ao2Var.c = new b62(this);
        ao2Var.d = new q11((Object) this, (Object) iwbVar, (byte) 24);
        new Thread(new d62(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        kdVar.addView(imageView3, k1f.e(28, 48, 49));
        hf9 hf9Var = new hf9(context, iwbVar);
        this.h0 = hf9Var;
        hf9Var.setSections(true);
        hf9Var.setClipToPadding(false);
        hf9Var.setVisibility(8);
        hf9Var.setLayoutManager(new ra6(1, false));
        i62 i62Var2 = new i62(this, context, iwbVar, this.d.P0);
        this.i0 = i62Var2;
        i62Var2.n = new b62(this);
        hf9Var.setItemAnimator(null);
        addView(hf9Var, k1f.e(-1, -1, 51));
        a(hf9Var);
        if (this.d.H4 != null) {
            this.P = new hq6(new a62(this, (byte) 9));
        }
        final byte b2 = 1;
        hf9Var.setOnScrollListener(new h62(this, b2));
        hf9Var.setOnItemClickListener(new ve9(this) { // from class: c62
            public final /* synthetic */ l62 b;

            {
                this.b = this;
            }

            @Override // ve9
            public final void d(int i7, View view2) {
                byte b22 = b2;
                iwb iwbVar2 = iwbVar;
                kw1 kw1Var2 = kw1Var;
                l62 l62Var = this.b;
                switch (b22) {
                    case 0:
                        l62Var.n0(kw1Var2, iwbVar2, i7);
                        break;
                    default:
                        l62Var.j0(kw1Var2, iwbVar2, i7);
                        break;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return bm.X1(0.0f, getDefaultBottomInset(), getMinBottomInset());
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

    private ej6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return bm.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return bm.M(8.0f) + this.d.T.c;
    }

    private np5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new np5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new np5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private xi7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        f32 f32Var = this.d;
        if (f32Var == null || (eVar = f32Var.k1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private njc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    @Override // t22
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

    @Override // t22
    public final void B() {
        this.S = false;
        y0();
    }

    @Override // t22
    public final void H() {
        f32 f32Var = this.d;
        this.f0.U = (f32Var == null || f32Var.G) ? false : true;
    }

    @Override // t22
    public final void I(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override // t22
    public final void L() {
        kp5 kp5Var = this.W;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).A();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override // t22
    public final void N(int i, int i2) {
        int i3;
        f32 f32Var = this.d;
        if (f32Var.h2.N || f32Var.y2.J() > bm.M(20.0f)) {
            f32Var.J = false;
            i3 = 0;
        } else {
            i3 = (f32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            f32Var.J = true;
        }
        this.g0.x1(0, i3, 0, getMinBottomInset());
        this.h0.x1(0, 0, 0, this.f);
    }

    @Override // t22
    public final void O() {
        kp5 kp5Var = this.W;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).B();
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override // t22
    public final void R(jz jzVar) {
        this.L0 = jzVar.v;
        s0();
    }

    @Override // t22
    public final void T(t22 t22Var) {
        setHeaderTitle(kh6.M0(2131745120, null));
        byte b = 1;
        if (((pu) ((ao2) this.W).b).getParent() == null) {
            pu puVar = (pu) ((ao2) this.W).b;
            FrameLayout.LayoutParams e = k1f.e(-1, bm.M(10.0f) + this.H0, 51);
            kd kdVar = this.e0;
            kdVar.addView(puVar, 0, e);
            kdVar.addView(this.d0, 1, k1f.c(-1.0f, -1));
        }
        this.S = true;
        kp5 kp5Var = this.W;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).B();
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        a65 a65Var = this.V;
        if (a65Var != null) {
            try {
                a65Var.k(true);
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
        f0();
        bm.g3(new a62(this, b), this.d.d3.w() ? 200L : 0L);
        this.k0.g1(0, 0);
        w0();
    }

    @Override // t22
    public final void V() {
        this.g0.C0(0);
    }

    @Override // t22
    public final boolean Z() {
        return false;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.n5));
        hashSet.add(Integer.valueOf(nwb.a7));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.Hi));
        hashSet.add(Integer.valueOf(nwb.dj));
        hashSet.add(Integer.valueOf(nwb.gj));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
    }

    @Override // t22
    public final void b0(hr hrVar) {
        hrVar.a(this.P0);
        hrVar.d(this.O);
        hrVar.d(this.R);
        TextureView textureView = this.Q;
        hrVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(fp5 fp5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        a65 a65Var = this.V;
        jj2 jj2Var = new jj2(this, obj, false, (byte) 14);
        kt4 kt4Var = a65Var.a;
        dl0 dl0Var = ((x55) fp5Var).a;
        wr3 wr3Var = new wr3((Object) jj2Var, (byte) 9);
        kt4Var.getClass();
        try {
            o5f.i(dl0Var, "CameraUpdate must not be null.");
            wje wjeVar = (wje) kt4Var.b;
            nq5 nq5Var = dl0Var.a;
            pid pidVar = new pid(wr3Var);
            Parcel R = wjeVar.R();
            oud.c(R, nq5Var);
            oud.c(R, pidVar);
            wjeVar.V(R, 6);
        } catch (RemoteException e) {
            c9d.j(e);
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
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((pu) ((ao2) this.W).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
            layoutParams2.height = getMapContentHeight() - this.W0;
            ((pu) ((ao2) this.W).b).setLayoutParams(layoutParams2);
        }
        this.f0.P(this.H0);
        cv cvVar = this.g0;
        ig9 L = cvVar.L(0);
        if (L != null) {
            View view = L.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                view.getLayoutParams().height = this.H0;
                view.requestLayout();
            }
        }
        h42 h42Var = this.k0;
        h42Var.M = 0;
        h42Var.o1();
        cvVar.requestLayout();
        w0();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.A4;
        ri6 ri6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (ri6Var != null) {
                ri6Var.O(this.o0, this.n0);
            }
            a65 a65Var = this.V;
            if (a65Var != null) {
                try {
                    a65Var.k(true);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        } else if (i == dv7.B4) {
            this.o0 = true;
            this.n0 = false;
            if (ri6Var != null) {
                ri6Var.O(true, false);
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
            t7Var.setIconColor(nwb.w0(nwb.jj, this.c));
            this.K.I(nwb.w0(nwb.G8, this.c));
            this.K.O(nwb.w0(nwb.F8, this.c), true);
            this.K.O(nwb.w0(nwb.E8, this.c), false);
        }
        if (this.V != null) {
            boolean z = nwb.I.o() || bm.B(nwb.w0(nwb.d6, this.c)) < 0.721f;
            boolean z2 = this.l0;
            if (z) {
                if (z2) {
                    return;
                }
                this.l0 = true;
                this.V.i(((edf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    @Override // t22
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
                int w0 = nwb.w0(nwb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(w0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    kp5 kp5Var = this.W;
                    pu puVar = kp5Var != null ? (pu) ((ao2) kp5Var).b : null;
                    if (puVar != null && puVar.getParent() == kdVar && puVar.getVisibility() == 0 && puVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, puVar, false);
                        } else if (this.P != null) {
                            float x2 = puVar.getX() + x;
                            float y2 = puVar.getY() + y;
                            float x3 = puVar.getX() + x + puVar.getWidth();
                            float y3 = puVar.getY() + y + puVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, puVar.getAlpha());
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
        hf9 hf9Var = this.h0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) hf9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        hf9Var.setLayoutParams(layoutParams3);
        int i = this.H0;
        ri6 ri6Var = this.f0;
        ri6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((pu) ((ao2) this.W).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = bm.M(10.0f) + this.I0;
            ((pu) ((ao2) this.W).b).setLayoutParams(layoutParams4);
        }
        ri6Var.f();
        w0();
    }

    public final boolean g0() {
        z12 z12Var = this.d.B2;
        return (z12Var == null || z12Var.getVisibility() == 8) ? false : true;
    }

    @Override // t22
    public int getButtonsHideOffset() {
        return bm.M(56.0f);
    }

    @Override // t22
    public int getCurrentItemTop() {
        cv cvVar = this.g0;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        re9 re9Var = (re9) cvVar.L(0);
        return bm.M(56.0f) + (re9Var != null ? Math.max((int) re9Var.a.getY(), 0) : 0);
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // t22
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override // t22
    public int getSheetTopMoveDelta() {
        return bm.M(11.0f);
    }

    @Override // t22
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        c20 c20Var = new c20(this, (byte) 3);
        arrayList.add(new nxb(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        int i = nwb.A5;
        cv cvVar = this.g0;
        arrayList.add(new nxb(cvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        eua euaVar = this.N;
        arrayList.add(new nxb(euaVar != null ? euaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        int i2 = nwb.lj;
        ImageView imageView = this.J;
        arrayList.add(new nxb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        int i3 = nwb.mj;
        arrayList.add(new nxb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        int i4 = nwb.jj;
        t7 t7Var = this.K;
        arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i4));
        arrayList.add(new nxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.hj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ij));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.nj));
        arrayList.add(new nxb(cvVar, 393216, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.cj));
        arrayList.add(new nxb(cvVar, 393216, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.fj));
        arrayList.add(new nxb(cvVar, 393248, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.bj));
        arrayList.add(new nxb(cvVar, 393248, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.ej));
        arrayList.add(new nxb(cvVar, 196608, new Class[]{fj6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.Fi));
        return arrayList;
    }

    public final void h0(a65 a65Var) {
        PackageManager packageManager;
        this.V = a65Var;
        byte b = 4;
        a62 a62Var = new a62(this, b);
        kt4 kt4Var = a65Var.a;
        byte b2 = 6;
        c35 c35Var = new c35(a62Var, b2);
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            pid pidVar = new pid(c35Var, (char) 0);
            Parcel R = wjeVar.R();
            oud.c(R, pidVar);
            wjeVar.V(R, 42);
            if (nwb.I.o() || bm.B(nwb.w0(nwb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((edf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                this.V.g().o0();
                this.V.g().p0();
                this.V.g().n0();
                this.V.l(new b62(this));
                a65 a65Var2 = this.V;
                a62 a62Var2 = new a62(this, (byte) 5);
                kt4 kt4Var2 = a65Var2.a;
                c35 c35Var2 = new c35(a62Var2, b);
                kt4Var2.getClass();
                try {
                    wje wjeVar2 = (wje) kt4Var2.b;
                    pid pidVar2 = new pid(c35Var2, (byte) 0, false);
                    Parcel R2 = wjeVar2.R();
                    oud.c(R2, pidVar2);
                    wjeVar2.V(R2, 99);
                    a65 a65Var3 = this.V;
                    f62 f62Var = new f62(this, (byte) 1);
                    kt4 kt4Var3 = a65Var3.a;
                    c35 c35Var3 = new c35((Object) f62Var, (byte) 2);
                    kt4Var3.getClass();
                    try {
                        wje wjeVar3 = (wje) kt4Var3.b;
                        pid pidVar3 = new pid(c35Var3, (byte) 0);
                        Parcel R3 = wjeVar3.R();
                        oud.c(R3, pidVar3);
                        wjeVar3.V(R3, 36);
                        this.V.m(new t32((byte) 7));
                        t0();
                        bm.g3(new a62(this, b2), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = nwb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, nwb.w0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.U = kh6.M0(2131749285, null);
                                    alertDialog$Builder.j(kh6.M0(2131751764, null), new b62(this));
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        c9d.j(e3);
                    }
                } catch (RemoteException e4) {
                    c9d.j(e4);
                }
            }
        } catch (RemoteException e5) {
            c9d.j(e5);
        }
    }

    public final void i0(kp5 kp5Var) {
        if (this.W == null || getParentActivity() == null) {
            return;
        }
        try {
            ((ao2) kp5Var).y();
            ((edf) a.j()).initializeMaps(a.b);
            ((ao2) this.W).o(new f62(this, (byte) 0));
            this.x0 = true;
            if (this.y0) {
                ((ao2) this.W).B();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // t22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.e0);
        kp5 kp5Var = this.W;
        arrayList.add(kp5Var != null ? (pu) ((ao2) kp5Var).b : null);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(kw1 kw1Var, iwb iwbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            f32 f32Var = this.d;
            if (b != 7) {
                f32Var.h2.x(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (kw1Var != null && kw1Var.W7()) {
                    dk.I(getParentActivity(), kw1Var.a(), new e62(this, H, (byte) 0), iwbVar);
                } else {
                    this.F0.b(H, this.G0, true, 0, 0L);
                    f32Var.W(true);
                }
            }
        }
    }

    @Override // t22
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(iwb iwbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dk.A(getParentActivity()).show();
            return;
        }
        if (this.z0 == null || this.V == null) {
            return;
        }
        int i = nwb.kj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.J;
        lxb.s(imageView, i, iwbVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.f0.L(null);
        this.D0 = false;
        c0(((edf) a.j()).newCameraUpdateLatLng(new np5(this.z0.getLatitude(), this.z0.getLongitude())));
    }

    @Override // t22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(kw1 kw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, iwb iwbVar, Long l) {
        if (kw1Var != null && kw1Var.W7()) {
            dk.I(getParentActivity(), kw1Var.a(), new cf((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), iwbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final /* synthetic */ void m0(kw1 kw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, iwb iwbVar) {
        byte b = 1;
        if (kw1Var != null && kw1Var.W7()) {
            dk.I(getParentActivity(), kw1Var.a(), new e62(this, tL_messageMediaVenue, b), iwbVar);
        } else {
            this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
            this.d.W(true);
        }
    }

    public final void n0(kw1 kw1Var, iwb iwbVar, int i) {
        l62 l62Var;
        kw1 kw1Var2;
        iwb iwbVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        ri6 ri6Var = this.f0;
        f32 f32Var = this.d;
        byte b = 1;
        byte b2 = this.G0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = ri6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                f32Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = ri6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                f32Var.W(true);
                return;
            } else {
                l62Var = this;
                kw1Var2 = kw1Var;
                iwbVar2 = iwbVar;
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
                    dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + 1, new tv0((Object) this, (Object) kw1Var, (Object) tL_messageMediaGeo, (Object) iwbVar, (byte) 4));
                    return;
                }
            }
            l62Var = this;
            kw1Var2 = kw1Var;
            iwbVar2 = iwbVar;
            if (i == 2 && b2 == 1) {
                ej6 locationController = l62Var.getLocationController();
                long j = l62Var.q0;
                if (locationController.i(j)) {
                    l62Var.getLocationController().k(j);
                    f32Var.W(true);
                    return;
                } else if (l62Var.z0 == null && l62Var.o0) {
                    dk.A(l62Var.getParentActivity()).show();
                    return;
                } else {
                    if (l62Var.F0 == null || l62Var.getParentActivity() == null || l62Var.z0 == null) {
                        return;
                    }
                    dk.B(l62Var.getParentActivity(), false, gi3.D(j) ? f32Var.k1.getMessagesController().X1(Long.valueOf(j)) : null, new kg1(l62Var, b), l62Var.c).show();
                    return;
                }
            }
        }
        Object I = ri6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + 1, new tv0((Object) l62Var, (Object) kw1Var2, I, (Object) iwbVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        f32 f32Var = this.d;
        if (f32Var == null || f32Var.k1 == null) {
            return;
        }
        u0(location);
        ri6 ri6Var = this.f0;
        if (ri6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
            ri6Var.L(this.A0);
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

    @Override // t22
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
        ri6 ri6Var = this.f0;
        f32 f32Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!f32Var.P0 || f32Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.n0 = true;
            if (ri6Var != null) {
                ri6Var.O(this.o0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !f32Var.P0 || f32Var.y4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.n0 = true;
        if (ri6Var != null) {
            ri6Var.O(this.o0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, dv7.o3);
    }

    public final void r0() {
        SurfaceView surfaceView;
        kp5 kp5Var;
        if (this.P == null || this.W == null || this.R) {
            return;
        }
        TextureView textureView = this.Q;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (kp5Var = this.W) != null)) {
            pu puVar = (pu) ((ao2) kp5Var).b;
            TextureView textureView2 = (TextureView) hq6.b(puVar, TextureView.class);
            this.Q = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) hq6.b(puVar, SurfaceView.class) : null;
            hq6 hq6Var = this.P;
            if (hq6Var.d != surfaceView2) {
                hq6Var.d = surfaceView2;
                hq6Var.c();
            }
            TextureView textureView3 = this.Q;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof k62)) {
                    this.Q.setSurfaceTextureListener(new k62(this, surfaceTextureListener));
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
            if (surfaceTextureListener2 instanceof k62) {
                return;
            }
            this.Q.setSurfaceTextureListener(new k62(this, surfaceTextureListener2));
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
        kd kdVar;
        cv cvVar;
        int i;
        int M;
        a65 a65Var;
        np5 np5Var;
        if (this.W == null || (kdVar = this.e0) == null || (cvVar = this.g0) == null) {
            return;
        }
        byte b = 0;
        ig9 L = cvVar.L(0);
        int top = L != null ? L.a.getTop() + cvVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (L == null || top >= getMeasuredHeight()) {
            if (((pu) ((ao2) this.W).b).getVisibility() == 0) {
                ((pu) ((ao2) this.W).b).setVisibility(4);
                kdVar.setVisibility(4);
                y0();
                return;
            }
            return;
        }
        if (((pu) ((ao2) this.W).b).getVisibility() == 4) {
            ((pu) ((ao2) this.W).b).setVisibility(0);
            kdVar.setVisibility(0);
            y0();
        }
        float f = top;
        if (this.L0 < 1.0f) {
            int[] iArr = this.M0;
            getLocationInWindow(iArr);
            f = Math.min(top, bm.X1(this.L0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, L.a.getTop()) + cvVar.getTop()) - max;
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
            bm.f3(new a62(this, b));
        }
        float w = j07.w(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = w - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.Q == null && !this.R && this.W != null) {
            SurfaceView surfaceView = this.X0;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.X0 = (SurfaceView) hq6.b((pu) ((ao2) this.W).b, SurfaceView.class);
            }
            if (this.X0 != null) {
                i = Math.max(0, (int) Math.ceil(((bm.M(12.0f) * this.L0) + f2) - f4));
                if (i != this.W0) {
                    this.W0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((pu) ((ao2) this.W).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((pu) ((ao2) this.W).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((pu) ((ao2) this.W).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (w - f2)) - bm.M(48.0f);
                if (M != this.B0) {
                    this.B0 = M;
                    this.j0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((pu) ((ao2) this.W).b).getMeasuredHeight() > 0 ? ((pu) ((ao2) this.W).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                a65Var = this.V;
                if (a65Var == null) {
                    int i4 = this.Z0;
                    if (i3 == i4 && max4 == this.a1) {
                        return;
                    }
                    if (i4 < 0) {
                        np5Var = getMapTarget();
                    } else if (ceil2 == this.T0 || this.U0) {
                        np5Var = null;
                    } else {
                        a65Var.d();
                        np5Var = (np5) this.V.d().b;
                    }
                    this.T0 = ceil2;
                    this.Z0 = i3;
                    this.a1 = max4;
                    this.V.n(0, bm.M(6.0f) + i3, 0, bm.M(6.0f) + max4);
                    if (np5Var != null) {
                        this.V.h(((edf) a.j()).newCameraUpdateLatLng(np5Var));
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
        ((pu) ((ao2) this.W).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (w - f2)) - bm.M(48.0f);
        if (M != this.B0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        a65Var = this.V;
        if (a65Var == null) {
        }
    }

    public void setDelegate(j62 j62Var) {
        this.F0 = j62Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        l62 l62Var;
        f32 f32Var = this.d;
        if (!f32Var.P0) {
            Location lastLocation = getLastLocation();
            this.z0 = lastLocation;
            u0(lastLocation);
            return;
        }
        byte b = 2;
        if (f32Var.z4 != null) {
            bm.f3(new a62(this, b));
            return;
        }
        if (this.o0) {
            bm.f3(new a62(this, (byte) 8));
            return;
        }
        File file = f32Var.y4;
        boolean z = f32Var.x4;
        if (file != null) {
            if (!z) {
                l62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    bm.f3(new kz1(l62Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = l62Var.getLastLocation();
                l62Var.z0 = lastLocation2;
                l62Var.u0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        bm.f3(new esa(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        l62Var = this;
        Location lastLocation22 = l62Var.getLastLocation();
        l62Var.z0 = lastLocation22;
        l62Var.u0(lastLocation22);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            a65 a65Var = this.V;
            ri6 ri6Var = this.f0;
            if (a65Var == null) {
                ri6Var.M(location2);
                return;
            }
            np5 np5Var = new np5(location.getLatitude(), location.getLongitude());
            if (ri6Var != null) {
                ri6Var.M(this.z0);
            }
            if (this.D0) {
                return;
            }
            this.A0 = new Location(location);
            if (this.E0) {
                c0(((edf) a.j()).newCameraUpdateLatLng(np5Var));
                return;
            }
            this.E0 = true;
            this.V.h(((edf) a.j()).newCameraUpdateLatLngZoom(np5Var, this.V.e() - 4.0f));
        }
    }

    @Override // fwb
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        eua euaVar = this.N;
        if (euaVar != null) {
            try {
                if (euaVar.getSearchField() != null) {
                    euaVar.getSearchField().setCursorColor(nwb.w0(nwb.j5, this.c));
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
    }

    public final void v0(double d, double d2) {
        fp5 newCameraUpdateLatLngZoom;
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
            np5 np5Var = new np5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((edf) a.j()).newCameraUpdateLatLngZoom(np5Var, this.V.f());
            } else {
                newCameraUpdateLatLngZoom = ((edf) a.j()).newCameraUpdateLatLngZoom(np5Var, this.V.e() - 4.0f);
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            ri6 ri6Var = this.f0;
            if (d == 0.0d || d2 == 0.0d) {
                ri6Var.M(this.z0);
            } else {
                ri6Var.L(this.A0);
            }
            ri6Var.H();
            this.g0.A0(0, 1, null);
            this.C0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.D0 = true;
        }
    }

    @Override // t22
    public final void w() {
        dv7.e().n(this, dv7.A4);
        dv7.e().n(this, dv7.B4);
        this.O = true;
        kd kdVar = this.e0;
        if (kdVar != null) {
            kdVar.invalidate();
        }
        hq6 hq6Var = this.P;
        if (hq6Var != null) {
            hq6Var.i = true;
            hq6Var.g = false;
            hq6Var.f();
            hq6Var.d = null;
            hq6Var.e = null;
            hq6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof k62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((k62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            a65 a65Var = this.V;
            if (a65Var != null) {
                a65Var.k(false);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        kp5 kp5Var = this.W;
        f32 f32Var = this.d;
        if (kp5Var != null) {
            ((pu) ((ao2) kp5Var).b).setTranslationY((-f32Var.b.getHeight()) * 3);
        }
        try {
            kp5 kp5Var2 = this.W;
            if (kp5Var2 != null) {
                ((ao2) kp5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            kp5 kp5Var3 = this.W;
            if (kp5Var3 != null) {
                ((ao2) kp5Var3).z();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        ri6 ri6Var = this.f0;
        if (ri6Var != null) {
            ri6Var.F();
        }
        i62 i62Var = this.i0;
        if (i62Var != null) {
            i62Var.F();
        }
        f32Var.h2.x(true);
        f32Var.h2.E().removeView(this.N);
    }

    public final void w0() {
        kd kdVar;
        if (this.W == null || (kdVar = this.e0) == null) {
            return;
        }
        cv cvVar = this.g0;
        ig9 L = cvVar.L(0);
        if (L != null) {
            L.a.getTop();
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
        if (L != null) {
            int bottom = measuredHeight - L.a.getBottom();
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        s0();
    }

    @Override // t22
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
        hf9 hf9Var = this.h0;
        if (!z2) {
            hf9Var.setEmptyView(linearLayout);
        } else {
            hf9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void y0() {
        kp5 kp5Var;
        kd kdVar;
        hq6 hq6Var = this.P;
        if (hq6Var == null || (kp5Var = this.W) == null) {
            return;
        }
        pu puVar = (pu) ((ao2) kp5Var).b;
        boolean z = this.Q == null && !this.R && this.S && this.y0 && !this.O && (kdVar = this.e0) != null && y35.f().a && kdVar.getVisibility() == 0 && puVar.getParent() != null && puVar.getVisibility() == 0;
        if (hq6Var.g != z) {
            hq6Var.g = z;
            if (z) {
                hq6Var.c();
            } else {
                hq6Var.f();
            }
        }
    }

    public final void z0() {
        if (this.W == null || this.e0 == null || getMeasuredHeight() == 0) {
            return;
        }
        cv cvVar = this.g0;
        ig9 L = cvVar.L(0);
        if (L != null) {
            View view = L.a;
            int bottom = view.getBottom();
            ri6 ri6Var = this.f0;
            int b = ri6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.J0 = bottom - view.getBottom();
                    break;
                }
                if (ri6Var.d(i) != 11) {
                    ig9 L2 = cvVar.L(i);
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
        bm.f3(new a62(this, (byte) 3));
    }
}
