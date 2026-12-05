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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c62 extends k22 implements evb, nt7 {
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
    public final s7 K;
    public int K0;
    public final LinearLayout L;
    public float L0;
    public final TextView M;
    public final int[] M0;
    public final usa N;
    public int N0;
    public boolean O;
    public int O0;
    public uo6 P;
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
    public q45 V;
    public Object V0;
    public ao5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public vn5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final hd e0;
    public final hh6 f0;
    public final su g0;
    public final td9 h0;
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

    public c62(w22 w22Var, Context context, final hvb hvbVar, boolean z) {
        super(w22Var, hvbVar, context);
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
        int M = pl.M(120.0f);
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
        pl.b0();
        w22 w22Var2 = this.d;
        e eVar = w22Var2.k1;
        bw1 bw1Var = eVar instanceof bw1 ? (bw1) eVar : null;
        long k0 = w22Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (!z || bw1Var == null || bw1Var.h != null || bw1Var.W7() || bjc.D(bw1Var.h())) {
            this.G0 = (byte) 0;
            i = 0;
        } else {
            this.G0 = (byte) 1;
            i = 1;
        }
        rt7.e().b(this, rt7.A4);
        rt7.e().b(this, rt7.B4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        hh6 hh6Var = this.f0;
        if (hh6Var != null) {
            hh6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        this.o0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        usa a = this.d.h2.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        a.setContentDescription(ag6.M0(2131745508, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = lvb.j5;
        jwb.X(searchField, i2, hvbVar);
        jwb.v(searchField, i2, hvbVar);
        jwb.D(searchField, lvb.Me, hvbVar);
        new FrameLayout.LayoutParams(-1, pl.M(21.0f)).gravity = 83;
        hd hdVar = new hd((byte) 10, context, (Object) this);
        this.e0 = hdVar;
        hdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new zb1(lvb.B0().o()));
        final bw1 bw1Var2 = bw1Var;
        s7 s7Var = new s7(context, null, 0, lvb.v0(lvb.lj, this.c), false, hvbVar);
        this.K = s7Var;
        s7Var.setClickable(true);
        s7Var.setSubMenuOpenSide(2);
        s7Var.setAdditionalXOffset(pl.M(10.0f));
        s7Var.setAdditionalYOffset(-pl.M(10.0f));
        s7Var.d(2, R.drawable.msg_map, null, ag6.M0(2131748433, null), true, false, hvbVar);
        s7Var.d(3, R.drawable.msg_satellite, null, ag6.M0(2131745620, null), true, false, hvbVar);
        s7Var.d(4, R.drawable.msg_hybrid, null, ag6.M0(2131749021, null), true, false, hvbVar);
        s7Var.setContentDescription(ag6.M0(2131754834, null));
        int M2 = pl.M(40.0f);
        int i3 = lvb.nj;
        int v0 = lvb.v0(i3, this.c);
        int i4 = lvb.oj;
        fg0 h0 = lvb.h0(M2, v0, lvb.v0(i4, this.c));
        x6f.a(s7Var);
        s7Var.setTranslationZ(pl.M(2.0f));
        gj gjVar = ppc.a;
        s7Var.setOutlineProvider(gjVar);
        fwb M3 = jwb.M(i3);
        fwb M4 = jwb.M(i4);
        s7Var.setBackground(h0);
        jwb.j(s7Var, h0, M3, M4, hvbVar);
        s7Var.setIcon(R.drawable.msg_map_type);
        hdVar.addView(s7Var, j0f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        byte b2 = 11;
        s7Var.setOnClickListener(new s91(this, b2));
        s7Var.setDelegate(new s52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        fg0 h02 = lvb.h0(pl.M(40.0f), lvb.v0(i3, this.c), lvb.v0(i4, this.c));
        x6f.a(imageView);
        imageView.setTranslationZ(pl.M(2.0f));
        imageView.setOutlineProvider(gjVar);
        fwb M5 = jwb.M(i3);
        fwb M6 = jwb.M(i4);
        imageView.setBackground(h02);
        jwb.j(imageView, h02, M5, M6, hvbVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = lvb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i5, hvbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(ag6.M0(2131754826, null));
        hdVar.addView(imageView, j0f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new sc1(this, hvbVar, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pl.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, j0f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new d12((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        jwb.s(imageView2, lvb.W5, hvbVar, mode);
        linearLayout.addView(imageView2, j0f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = lvb.X5;
        jwb.X(textView, i6, hvbVar);
        textView.setGravity(17);
        textView.setTypeface(pl.o());
        zt2.q(17.0f, 1, 2131747857, textView, null);
        TextView m = xq8.m(linearLayout, textView, j0f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        jwb.X(m, i6, hvbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        linearLayout.addView(m, j0f.t(-2, -2, 17, 0, 6, 0, 0));
        su suVar = new su(this, context, hvbVar, (byte) 9);
        this.g0 = suVar;
        setBlur3Capture(suVar);
        this.n = true;
        suVar.setClipToPadding(false);
        hh6 hh6Var2 = new hh6(context, i, k0, true, hvbVar, this.d.P0, false, false);
        this.f0 = hh6Var2;
        suVar.setAdapter(hh6Var2);
        w22 w22Var3 = this.d;
        hh6Var2.X = w22Var3 != null && (w22Var3.I0 || w22Var3.Q0);
        suVar.setItemAnimator(null);
        hh6Var2.O(this.o0, this.n0);
        suVar.setVerticalScrollBarEnabled(false);
        suVar.x1();
        y32 y32Var = new y32(this, suVar);
        this.k0 = y32Var;
        suVar.setLayoutManager(y32Var);
        addView(suVar, j0f.e(-1, -1, 51));
        suVar.setOnScrollListener(new y52(this, b));
        suVar.setOnItemClickListener(new hd9(this) { // from class: t52
            public final /* synthetic */ c62 b;

            {
                this.b = this;
            }

            @Override // hd9
            public final void c(int i7, View view2) {
                byte b3 = b;
                hvb hvbVar2 = hvbVar;
                bw1 bw1Var3 = bw1Var2;
                c62 c62Var = this.b;
                switch (b3) {
                    case 0:
                        c62Var.n0(bw1Var3, hvbVar2, i7);
                        break;
                    default:
                        c62Var.j0(bw1Var3, hvbVar2, i7);
                        break;
                }
            }
        });
        hh6Var2.P(this.H0);
        addView(hdVar, indexOfChild(suVar), j0f.e(-1, -1, 51));
        ao5 onCreateMapView = ((fcf) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        rn2 rn2Var = (rn2) onCreateMapView;
        rn2Var.c = new s52(this);
        rn2Var.d = new g11((Object) this, (Object) hvbVar, (byte) 24);
        new Thread(new u52(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        hdVar.addView(imageView3, j0f.e(28, 48, 49));
        td9 td9Var = new td9(context, hvbVar);
        this.h0 = td9Var;
        td9Var.setSections(true);
        td9Var.setClipToPadding(false);
        td9Var.setVisibility(8);
        td9Var.setLayoutManager(new g96(1, false));
        z52 z52Var2 = new z52(this, context, hvbVar, this.d.P0);
        this.i0 = z52Var2;
        z52Var2.n = new s52(this);
        td9Var.setItemAnimator(null);
        addView(td9Var, j0f.e(-1, -1, 51));
        a(td9Var);
        if (this.d.H4 != null) {
            this.P = new uo6(new r52(this, (byte) 9));
        }
        final byte b3 = 1;
        td9Var.setOnScrollListener(new y52(this, b3));
        td9Var.setOnItemClickListener(new hd9(this) { // from class: t52
            public final /* synthetic */ c62 b;

            {
                this.b = this;
            }

            @Override // hd9
            public final void c(int i7, View view2) {
                byte b32 = b3;
                hvb hvbVar2 = hvbVar;
                bw1 bw1Var3 = bw1Var2;
                c62 c62Var = this.b;
                switch (b32) {
                    case 0:
                        c62Var.n0(bw1Var3, hvbVar2, i7);
                        break;
                    default:
                        c62Var.j0(bw1Var3, hvbVar2, i7);
                        break;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return pl.W1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!g0()) {
            return getMinBottomInset();
        }
        return pl.M(8.0f) + getBottomRoom();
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

    private uh6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return pl.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return pl.M(8.0f) + this.d.T.c;
    }

    private do5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new do5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new do5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private kh7 getMessagesController() {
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

    private nic getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    @Override // k22
    public final void B() {
        this.S = false;
        y0();
    }

    @Override // k22
    public final void G() {
        w22 w22Var = this.d;
        this.f0.U = (w22Var == null || w22Var.G) ? false : true;
    }

    @Override // k22
    public final void H(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override // k22
    public final void L() {
        ao5 ao5Var = this.W;
        if (ao5Var != null && this.x0) {
            try {
                ((rn2) ao5Var).z();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override // k22
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.h2.N || w22Var.y2.R() > pl.M(20.0f)) {
            w22Var.J = false;
            i3 = 0;
        } else {
            i3 = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pl.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            w22Var.J = true;
        }
        this.g0.w1(0, i3, 0, getMinBottomInset());
        this.h0.w1(0, 0, 0, this.f);
    }

    @Override // k22
    public final void O() {
        ao5 ao5Var = this.W;
        if (ao5Var != null && this.x0) {
            try {
                ((rn2) ao5Var).B();
            } catch (Throwable th) {
                ef4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override // k22
    public final void R(yy yyVar) {
        this.L0 = yyVar.v;
        s0();
    }

    @Override // k22
    public final void T(k22 k22Var) {
        setHeaderTitle(ag6.M0(2131745128, null));
        byte b = 1;
        if (((fu) ((rn2) this.W).b).getParent() == null) {
            fu fuVar = (fu) ((rn2) this.W).b;
            FrameLayout.LayoutParams e = j0f.e(-1, pl.M(10.0f) + this.H0, 51);
            hd hdVar = this.e0;
            hdVar.addView(fuVar, 0, e);
            hdVar.addView(this.d0, 1, j0f.c(-1.0f, -1));
        }
        this.S = true;
        ao5 ao5Var = this.W;
        if (ao5Var != null && this.x0) {
            try {
                ((rn2) ao5Var).B();
            } catch (Throwable th) {
                ef4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        q45 q45Var = this.V;
        if (q45Var != null) {
            try {
                q45Var.k(true);
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        }
        f0();
        pl.f3(new r52(this, b), this.d.d3.x() ? 200L : 0L);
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.n5));
        hashSet.add(Integer.valueOf(lvb.a7));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.Fi));
        hashSet.add(Integer.valueOf(lvb.Ji));
        hashSet.add(Integer.valueOf(lvb.fj));
        hashSet.add(Integer.valueOf(lvb.ij));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
    }

    @Override // k22
    public final void b0(vq vqVar) {
        vqVar.a(this.P0);
        vqVar.d(this.O);
        vqVar.d(this.R);
        TextureView textureView = this.Q;
        vqVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(vn5 vn5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        q45 q45Var = this.V;
        aj2 aj2Var = new aj2(this, obj, false, (byte) 15);
        cq4 cq4Var = q45Var.a;
        p35 p35Var = ((n45) vn5Var).a;
        yi4 yi4Var = new yi4((Object) aj2Var, (byte) 7);
        cq4Var.getClass();
        try {
            n4f.i(p35Var, "CameraUpdate must not be null.");
            yie yieVar = (yie) cq4Var.b;
            dp5 dp5Var = (dp5) p35Var.a;
            qhd qhdVar = new qhd(yi4Var);
            Parcel R = yieVar.R();
            rtd.c(R, dp5Var);
            rtd.c(R, qhdVar);
            yieVar.V(R, 6);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void d0() {
        hd hdVar;
        if (this.W == null || (hdVar = this.e0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hdVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.I0;
            if (i != i2) {
                layoutParams.height = i2;
                hdVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((fu) ((rn2) this.W).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
            layoutParams2.height = getMapContentHeight() - this.W0;
            ((fu) ((rn2) this.W).b).setLayoutParams(layoutParams2);
        }
        this.f0.P(this.H0);
        su suVar = this.g0;
        ue9 L = suVar.L(0);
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
        suVar.requestLayout();
        w0();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.A4;
        hh6 hh6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (hh6Var != null) {
                hh6Var.O(this.o0, this.n0);
            }
            q45 q45Var = this.V;
            if (q45Var != null) {
                try {
                    q45Var.k(true);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        } else if (i == rt7.B4) {
            this.o0 = true;
            this.n0 = false;
            if (hh6Var != null) {
                hh6Var.O(true, false);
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
        s7 s7Var = this.K;
        if (s7Var != null) {
            s7Var.setIconColor(lvb.v0(lvb.lj, this.c));
            this.K.I(lvb.v0(lvb.G8, this.c));
            this.K.O(lvb.v0(lvb.F8, this.c), true);
            this.K.O(lvb.v0(lvb.E8, this.c), false);
        }
        if (this.V != null) {
            boolean z = lvb.I.o() || pl.B(lvb.v0(lvb.d6, this.c)) < 0.721f;
            boolean z2 = this.l0;
            if (z) {
                if (z2) {
                    return;
                }
                this.l0 = true;
                this.V.i(((fcf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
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
        hd hdVar = this.e0;
        if (hdVar != null && hdVar.getVisibility() == 0 && hdVar.getAlpha() > 0.0f) {
            float x = hdVar.getX();
            float y = hdVar.getY();
            float measuredWidth = x + hdVar.getMeasuredWidth();
            float measuredHeight = (hdVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int v0 = lvb.v0(lvb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(v0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    ao5 ao5Var = this.W;
                    fu fuVar = ao5Var != null ? (fu) ((rn2) ao5Var).b : null;
                    if (fuVar != null && fuVar.getParent() == hdVar && fuVar.getVisibility() == 0 && fuVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, fuVar, false);
                        } else if (this.P != null) {
                            float x2 = fuVar.getX() + x;
                            float y2 = fuVar.getY() + y;
                            float x3 = fuVar.getX() + x + fuVar.getWidth();
                            float y3 = fuVar.getY() + y + fuVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, fuVar.getAlpha());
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
        su suVar = this.g0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) suVar.getLayoutParams();
        layoutParams.topMargin = N0;
        suVar.setLayoutParams(layoutParams);
        hd hdVar = this.e0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hdVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.I0;
        hdVar.setLayoutParams(layoutParams2);
        td9 td9Var = this.h0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) td9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        td9Var.setLayoutParams(layoutParams3);
        int i = this.H0;
        hh6 hh6Var = this.f0;
        hh6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((fu) ((rn2) this.W).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = pl.M(10.0f) + this.I0;
            ((fu) ((rn2) this.W).b).setLayoutParams(layoutParams4);
        }
        hh6Var.f();
        w0();
    }

    public final boolean g0() {
        q12 q12Var = this.d.B2;
        return (q12Var == null || q12Var.getVisibility() == 8) ? false : true;
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return pl.M(56.0f);
    }

    @Override // k22
    public int getCurrentItemTop() {
        su suVar = this.g0;
        if (suVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        dd9 dd9Var = (dd9) suVar.L(0);
        return pl.M(56.0f) + (dd9Var != null ? Math.max((int) dd9Var.a.getY(), 0) : 0);
    }

    @Override // k22
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override // k22
    public int getSheetTopMoveDelta() {
        return pl.M(11.0f);
    }

    @Override // k22
    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        s10 s10Var = new s10(this, (byte) 3);
        arrayList.add(new lwb(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        int i = lvb.A5;
        su suVar = this.g0;
        arrayList.add(new lwb(suVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        usa usaVar = this.N;
        arrayList.add(new lwb(usaVar != null ? usaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.j5));
        int i2 = lvb.nj;
        ImageView imageView = this.J;
        arrayList.add(new lwb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        int i3 = lvb.oj;
        arrayList.add(new lwb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i3));
        int i4 = lvb.lj;
        s7 s7Var = this.K;
        arrayList.add(new lwb(s7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i4));
        arrayList.add(new lwb(s7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(s7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.jj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.kj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.pj));
        arrayList.add(new lwb(suVar, 393216, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.ej));
        arrayList.add(new lwb(suVar, 393216, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.hj));
        arrayList.add(new lwb(suVar, 393248, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.dj));
        arrayList.add(new lwb(suVar, 393248, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.gj));
        arrayList.add(new lwb(suVar, 196608, new Class[]{vh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (kwb) null, lvb.Hi));
        return arrayList;
    }

    public final void h0(q45 q45Var) {
        PackageManager packageManager;
        this.V = q45Var;
        r52 r52Var = new r52(this, (byte) 4);
        cq4 cq4Var = q45Var.a;
        byte b = 5;
        x35 x35Var = new x35(r52Var, b);
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            qhd qhdVar = new qhd(x35Var, (char) 0);
            Parcel R = yieVar.R();
            rtd.c(R, qhdVar);
            yieVar.V(R, 42);
            byte b2 = 1;
            if (lvb.I.o() || pl.B(lvb.v0(lvb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((fcf) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                this.V.g().Z();
                this.V.g().a0();
                this.V.g().Y();
                this.V.l(new s52(this));
                q45 q45Var2 = this.V;
                r52 r52Var2 = new r52(this, b);
                cq4 cq4Var2 = q45Var2.a;
                x35 x35Var2 = new x35((Object) r52Var2, (byte) 3);
                cq4Var2.getClass();
                try {
                    yie yieVar2 = (yie) cq4Var2.b;
                    qhd qhdVar2 = new qhd(x35Var2, (byte) 0, false);
                    Parcel R2 = yieVar2.R();
                    rtd.c(R2, qhdVar2);
                    yieVar2.V(R2, 99);
                    q45 q45Var3 = this.V;
                    w52 w52Var = new w52(this, (byte) 1);
                    cq4 cq4Var3 = q45Var3.a;
                    x35 x35Var3 = new x35(w52Var, b2);
                    cq4Var3.getClass();
                    try {
                        yie yieVar3 = (yie) cq4Var3.b;
                        qhd qhdVar3 = new qhd(x35Var3, (byte) 0);
                        Parcel R3 = yieVar3.R();
                        rtd.c(R3, qhdVar3);
                        yieVar3.V(R3, 36);
                        this.V.m(new k32((byte) 7));
                        t0();
                        pl.f3(new r52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = lvb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, lvb.v0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.U = ag6.M0(2131749293, null);
                                    alertDialog$Builder.j(ag6.M0(2131751763, null), new s52(this));
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                ef4.g(e2, true);
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        b8d.j(e3);
                    }
                } catch (RemoteException e4) {
                    b8d.j(e4);
                }
            }
        } catch (RemoteException e5) {
            b8d.j(e5);
        }
    }

    public final void i0(ao5 ao5Var) {
        if (this.W == null || getParentActivity() == null) {
            return;
        }
        try {
            ((rn2) ao5Var).v();
            ((fcf) a.j()).initializeMaps(a.b);
            ((rn2) this.W).m(new w52(this, (byte) 0));
            this.x0 = true;
            if (this.y0) {
                ((rn2) this.W).B();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.e0);
        ao5 ao5Var = this.W;
        arrayList.add(ao5Var != null ? (fu) ((rn2) ao5Var).b : null);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(bw1 bw1Var, hvb hvbVar, int i) {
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
                    rj.I(getParentActivity(), bw1Var.a(), new v52(this, H, (byte) 0), hvbVar);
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

    public final /* synthetic */ void k0(hvb hvbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            rj.A(getParentActivity()).show();
            return;
        }
        if (this.z0 == null || this.V == null) {
            return;
        }
        int i = lvb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.J;
        jwb.s(imageView, i, hvbVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.f0.L(null);
        this.D0 = false;
        c0(((fcf) a.j()).newCameraUpdateLatLng(new do5(this.z0.getLatitude(), this.z0.getLongitude())));
    }

    @Override // k22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(bw1 bw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, hvb hvbVar, Long l) {
        if (bw1Var != null && bw1Var.W7()) {
            rj.I(getParentActivity(), bw1Var.a(), new qe((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), hvbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final /* synthetic */ void m0(bw1 bw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, hvb hvbVar) {
        byte b = 1;
        if (bw1Var != null && bw1Var.W7()) {
            rj.I(getParentActivity(), bw1Var.a(), new v52(this, tL_messageMediaVenue, b), hvbVar);
        } else {
            this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
            this.d.W(true);
        }
    }

    public final void n0(bw1 bw1Var, hvb hvbVar, int i) {
        c62 c62Var;
        bw1 bw1Var2;
        hvb hvbVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        hh6 hh6Var = this.f0;
        w22 w22Var = this.d;
        byte b = 1;
        byte b2 = this.G0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = hh6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                w22Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = hh6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                w22Var.W(true);
                return;
            } else {
                c62Var = this;
                bw1Var2 = bw1Var;
                hvbVar2 = hvbVar;
            }
        } else {
            if (i == 1) {
                if (this.F0 == null || this.A0 == null) {
                    if (this.o0) {
                        rj.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = pl.c0(this.A0.getLatitude());
                    tL_messageMediaGeo.geo._long = pl.c0(this.A0.getLongitude());
                    rj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new jv0((Object) this, (Object) bw1Var, (Object) tL_messageMediaGeo, (Object) hvbVar, (byte) 4));
                    return;
                }
            }
            c62Var = this;
            bw1Var2 = bw1Var;
            hvbVar2 = hvbVar;
            if (i == 2 && b2 == 1) {
                uh6 locationController = c62Var.getLocationController();
                long j = c62Var.q0;
                if (locationController.i(j)) {
                    c62Var.getLocationController().k(j);
                    w22Var.W(true);
                    return;
                } else if (c62Var.z0 == null && c62Var.o0) {
                    rj.A(c62Var.getParentActivity()).show();
                    return;
                } else {
                    if (c62Var.F0 == null || c62Var.getParentActivity() == null || c62Var.z0 == null) {
                        return;
                    }
                    rj.B(c62Var.getParentActivity(), false, uh3.D(j) ? w22Var.k1.getMessagesController().X1(Long.valueOf(j)) : null, new ag1(c62Var, b), c62Var.c).show();
                    return;
                }
            }
        }
        Object I = hh6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            rj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new jv0((Object) c62Var, (Object) bw1Var2, I, (Object) hvbVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        w22 w22Var = this.d;
        if (w22Var == null || w22Var.k1 == null) {
            return;
        }
        u0(location);
        hh6 hh6Var = this.f0;
        if (hh6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
            hh6Var.L(this.A0);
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
        hh6 hh6Var = this.f0;
        w22 w22Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!w22Var.P0 || w22Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.n0 = true;
            if (hh6Var != null) {
                hh6Var.O(this.o0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !w22Var.P0 || w22Var.y4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.n0 = true;
        if (hh6Var != null) {
            hh6Var.O(this.o0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, rt7.o3);
    }

    public final void r0() {
        SurfaceView surfaceView;
        ao5 ao5Var;
        if (this.P == null || this.W == null || this.R) {
            return;
        }
        TextureView textureView = this.Q;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (ao5Var = this.W) != null)) {
            fu fuVar = (fu) ((rn2) ao5Var).b;
            TextureView textureView2 = (TextureView) uo6.b(fuVar, TextureView.class);
            this.Q = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) uo6.b(fuVar, SurfaceView.class) : null;
            uo6 uo6Var = this.P;
            if (uo6Var.d != surfaceView2) {
                uo6Var.d = surfaceView2;
                uo6Var.c();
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
        hd hdVar;
        su suVar;
        int i;
        int M;
        q45 q45Var;
        do5 do5Var;
        if (this.W == null || (hdVar = this.e0) == null || (suVar = this.g0) == null) {
            return;
        }
        byte b = 0;
        ue9 L = suVar.L(0);
        int top = L != null ? L.a.getTop() + suVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (L == null || top >= getMeasuredHeight()) {
            if (((fu) ((rn2) this.W).b).getVisibility() == 0) {
                ((fu) ((rn2) this.W).b).setVisibility(4);
                hdVar.setVisibility(4);
                y0();
                return;
            }
            return;
        }
        if (((fu) ((rn2) this.W).b).getVisibility() == 4) {
            ((fu) ((rn2) this.W).b).setVisibility(0);
            hdVar.setVisibility(0);
            y0();
        }
        float f = top;
        if (this.L0 < 1.0f) {
            int[] iArr = this.M0;
            getLocationInWindow(iArr);
            f = Math.min(top, pl.W1(this.L0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, L.a.getTop()) + suVar.getTop()) - max;
        int min = (Math.min(this.K0, suVar.getMeasuredHeight()) + suVar.getTop()) - max;
        this.N0 = pl.M(32.0f) + max2;
        this.O0 = min;
        this.P0 = Math.max(0, this.I0 - (getMeasuredHeight() - max));
        float f2 = max;
        hdVar.setTranslationY(f2);
        hdVar.invalidate();
        this.K.setTranslationY(max2);
        this.J.setTranslationY(-Math.max(0, this.I0 - min));
        int top2 = suVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((suVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.Y0) {
            this.Y0 = ceil;
            pl.e3(new r52(this, b));
        }
        float x = wx6.x(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = x - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.Q == null && !this.R && this.W != null) {
            SurfaceView surfaceView = this.X0;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.X0 = (SurfaceView) uo6.b((fu) ((rn2) this.W).b, SurfaceView.class);
            }
            if (this.X0 != null) {
                i = Math.max(0, (int) Math.ceil(((pl.M(12.0f) * this.L0) + f2) - f4));
                if (i != this.W0) {
                    this.W0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((fu) ((rn2) this.W).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((fu) ((rn2) this.W).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((fu) ((rn2) this.W).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (x - f2)) - pl.M(48.0f);
                if (M != this.B0) {
                    this.B0 = M;
                    this.j0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((fu) ((rn2) this.W).b).getMeasuredHeight() > 0 ? ((fu) ((rn2) this.W).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                q45Var = this.V;
                if (q45Var == null) {
                    int i4 = this.Z0;
                    if (i3 == i4 && max4 == this.a1) {
                        return;
                    }
                    if (i4 < 0) {
                        do5Var = getMapTarget();
                    } else if (ceil2 == this.T0 || this.U0) {
                        do5Var = null;
                    } else {
                        q45Var.d();
                        do5Var = (do5) this.V.d().b;
                    }
                    this.T0 = ceil2;
                    this.Z0 = i3;
                    this.a1 = max4;
                    this.V.n(0, pl.M(6.0f) + i3, 0, pl.M(6.0f) + max4);
                    if (do5Var != null) {
                        this.V.h(((fcf) a.j()).newCameraUpdateLatLng(do5Var));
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
        ((fu) ((rn2) this.W).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (x - f2)) - pl.M(48.0f);
        if (M != this.B0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        q45Var = this.V;
        if (q45Var == null) {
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
            pl.e3(new r52(this, b));
            return;
        }
        if (this.o0) {
            pl.e3(new r52(this, (byte) 8));
            return;
        }
        File file = w22Var.y4;
        boolean z = w22Var.x4;
        if (file != null) {
            if (!z) {
                c62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    pl.e3(new fz1(c62Var, fArr, (byte) 18));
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
                        pl.e3(new vqa(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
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
            q45 q45Var = this.V;
            hh6 hh6Var = this.f0;
            if (q45Var == null) {
                hh6Var.M(location2);
                return;
            }
            do5 do5Var = new do5(location.getLatitude(), location.getLongitude());
            if (hh6Var != null) {
                hh6Var.M(this.z0);
            }
            if (this.D0) {
                return;
            }
            this.A0 = new Location(location);
            if (this.E0) {
                c0(((fcf) a.j()).newCameraUpdateLatLng(do5Var));
                return;
            }
            this.E0 = true;
            this.V.h(((fcf) a.j()).newCameraUpdateLatLngZoom(do5Var, this.V.e() - 4.0f));
        }
    }

    @Override // evb
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        usa usaVar = this.N;
        if (usaVar != null) {
            try {
                if (usaVar.getSearchField() != null) {
                    usaVar.getSearchField().setCursorColor(lvb.v0(lvb.j5, this.c));
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        }
    }

    @Override // k22
    public final void v() {
        rt7.e().n(this, rt7.A4);
        rt7.e().n(this, rt7.B4);
        this.O = true;
        hd hdVar = this.e0;
        if (hdVar != null) {
            hdVar.invalidate();
        }
        uo6 uo6Var = this.P;
        if (uo6Var != null) {
            uo6Var.i = true;
            uo6Var.g = false;
            uo6Var.f();
            uo6Var.d = null;
            uo6Var.e = null;
            uo6Var.f = null;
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
            q45 q45Var = this.V;
            if (q45Var != null) {
                q45Var.k(false);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        ao5 ao5Var = this.W;
        w22 w22Var = this.d;
        if (ao5Var != null) {
            ((fu) ((rn2) ao5Var).b).setTranslationY((-w22Var.b.getHeight()) * 3);
        }
        try {
            ao5 ao5Var2 = this.W;
            if (ao5Var2 != null) {
                ((rn2) ao5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            ao5 ao5Var3 = this.W;
            if (ao5Var3 != null) {
                ((rn2) ao5Var3).w();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        hh6 hh6Var = this.f0;
        if (hh6Var != null) {
            hh6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        w22Var.h2.w(true);
        w22Var.h2.D().removeView(this.N);
    }

    public final void v0(double d, double d2) {
        vn5 newCameraUpdateLatLngZoom;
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
            do5 do5Var = new do5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((fcf) a.j()).newCameraUpdateLatLngZoom(do5Var, this.V.f());
            } else {
                newCameraUpdateLatLngZoom = ((fcf) a.j()).newCameraUpdateLatLngZoom(do5Var, this.V.e() - 4.0f);
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            hh6 hh6Var = this.f0;
            if (d == 0.0d || d2 == 0.0d) {
                hh6Var.M(this.z0);
            } else {
                hh6Var.L(this.A0);
            }
            hh6Var.H();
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
        hd hdVar;
        if (this.W == null || (hdVar = this.e0) == null) {
            return;
        }
        su suVar = this.g0;
        ue9 L = suVar.L(0);
        if (L != null) {
            L.a.getTop();
        } else {
            hdVar.getMeasuredHeight();
        }
        int i = this.J0;
        if (i < 0) {
            int M = pl.M(66.0f);
            byte b = this.G0;
            i = (b == 1 || b == 7 || b == 8) ? pl.M(66.0f) + M : M;
        }
        int measuredHeight = (suVar.getMeasuredHeight() - getBottomInset()) - i;
        this.K0 = measuredHeight;
        if (L != null) {
            int bottom = measuredHeight - L.a.getBottom();
            int childCount = suVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = suVar.getChildAt(i2);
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
        td9 td9Var = this.h0;
        if (!z2) {
            td9Var.setEmptyView(linearLayout);
        } else {
            td9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void y0() {
        ao5 ao5Var;
        hd hdVar;
        uo6 uo6Var = this.P;
        if (uo6Var == null || (ao5Var = this.W) == null) {
            return;
        }
        fu fuVar = (fu) ((rn2) ao5Var).b;
        boolean z = this.Q == null && !this.R && this.S && this.y0 && !this.O && (hdVar = this.e0) != null && n25.f().a && hdVar.getVisibility() == 0 && fuVar.getParent() != null && fuVar.getVisibility() == 0;
        if (uo6Var.g != z) {
            uo6Var.g = z;
            if (z) {
                uo6Var.c();
            } else {
                uo6Var.f();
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
        su suVar = this.g0;
        ue9 L = suVar.L(0);
        if (L != null) {
            View view = L.a;
            int bottom = view.getBottom();
            hh6 hh6Var = this.f0;
            int b = hh6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.J0 = bottom - view.getBottom();
                    break;
                }
                if (hh6Var.d(i) != 11) {
                    ue9 L2 = suVar.L(i);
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
            int M = pl.M(66.0f);
            byte b2 = this.G0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? pl.M(66.0f) + M : M;
        }
        int measuredHeight = (suVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(pl.M(120.0f), measuredHeight - suVar.getPaddingTop());
        if (measuredHeight2 == this.I0 && max == this.H0) {
            return;
        }
        this.I0 = measuredHeight2;
        this.H0 = max;
        pl.e3(new r52(this, (byte) 3));
    }
}
