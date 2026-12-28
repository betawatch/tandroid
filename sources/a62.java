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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a62 extends j22 implements tie, uv7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public y52 I0;
    public final byte J0;
    public int K0;
    public int L0;
    public final ImageView M;
    public int M0;
    public final r7 N;
    public int N0;
    public final LinearLayout O;
    public float O0;
    public final TextView P;
    public final int[] P0;
    public final tta Q;
    public int Q0;
    public boolean R;
    public int R0;
    public er6 S;
    public int S0;
    public TextureView T;
    public boolean T0;
    public boolean U;
    public float U0;
    public boolean V;
    public final ec V0;
    public final Paint W;
    public int W0;
    public boolean X0;
    public Object Y0;
    public int Z0;
    public final RectF a0;
    public SurfaceView a1;
    public j85 b0;
    public int b1;
    public kq5 c0;
    public int c1;
    public fq5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final ie h0;
    public final rj6 i0;
    public final ov j0;
    public final kf9 k0;
    public final x52 l0;
    public final ImageView m0;
    public final x32 n0;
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

    public a62(v22 v22Var, Context context, final wie wieVar, boolean z) {
        super(v22Var, wieVar, context);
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
        int M = nm.M(120.0f);
        this.K0 = M;
        this.L0 = M;
        this.M0 = -1;
        this.N0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.O0 = 1.0f;
        this.P0 = new int[2];
        this.R0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.U0 = -1.0f;
        this.V0 = new ec(this, (byte) 6);
        this.c1 = -1;
        this.d1 = -1;
        nm.b0();
        v22 v22Var2 = this.d;
        e eVar = v22Var2.n1;
        final yv1 yv1Var = eVar instanceof yv1 ? (yv1) eVar : null;
        long k0 = v22Var2.k0();
        this.t0 = k0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (!z || yv1Var == null || yv1Var.h != null || yv1Var.f8() || n6f.D(yv1Var.i())) {
            this.J0 = (byte) 0;
            i = 0;
        } else {
            this.J0 = (byte) 1;
            i = 1;
        }
        yv7.e().b(this, yv7.E4);
        yv7.e().b(this, yv7.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        rj6 rj6Var = this.i0;
        if (rj6Var != null) {
            rj6Var.F();
        }
        x52 x52Var = this.l0;
        if (x52Var != null) {
            x52Var.F();
        }
        this.r0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        tta a = this.d.k2.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new s30(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        a.setContentDescription(ki6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = aje.d5;
        cke.X(searchField, i2, wieVar);
        cke.v(searchField, i2, wieVar);
        cke.D(searchField, aje.Ge, wieVar);
        new FrameLayout.LayoutParams(-1, nm.M(21.0f)).gravity = 83;
        ie ieVar = new ie((byte) 11, context, this);
        this.h0 = ieVar;
        ieVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new oc1(aje.B0().o()));
        r7 r7Var = new r7(context, null, 0, aje.u0(aje.dj, this.c), false, wieVar);
        this.N = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(nm.M(10.0f));
        r7Var.setAdditionalYOffset(-nm.M(10.0f));
        r7Var.d(2, R.drawable.msg_map, null, ki6.M0(2131748329, null), true, false, wieVar);
        r7Var.d(3, R.drawable.msg_satellite, null, ki6.M0(2131745510, null), true, false, wieVar);
        r7Var.d(4, R.drawable.msg_hybrid, null, ki6.M0(2131748917, null), true, false, wieVar);
        r7Var.setContentDescription(ki6.M0(2131754834, null));
        int M2 = nm.M(40.0f);
        int i3 = aje.fj;
        int u0 = aje.u0(i3, this.c);
        int i4 = aje.gj;
        wu9 g0 = aje.g0(M2, u0, aje.u0(i4, this.c));
        cxh.a(r7Var);
        r7Var.setTranslationZ(nm.M(2.0f));
        hk hkVar = xef.a;
        r7Var.setOutlineProvider(hkVar);
        yje M3 = cke.M(i3);
        yje M4 = cke.M(i4);
        r7Var.setBackground(g0);
        cke.j(r7Var, g0, M3, M4, wieVar);
        r7Var.setIcon(R.drawable.msg_map_type);
        ieVar.addView(r7Var, nqh.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        r7Var.setOnClickListener(new o81(this, (byte) 13));
        r7Var.setDelegate(new p52(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        wu9 g02 = aje.g0(nm.M(40.0f), aje.u0(i3, this.c), aje.u0(i4, this.c));
        cxh.a(imageView);
        imageView.setTranslationZ(nm.M(2.0f));
        imageView.setOutlineProvider(hkVar);
        yje M5 = cke.M(i3);
        yje M6 = cke.M(i4);
        imageView.setBackground(g02);
        cke.j(imageView, g02, M5, M6, wieVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = aje.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i5, wieVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(ki6.M0(2131754826, null));
        ieVar.addView(imageView, nqh.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new gd1((Object) this, (Object) wieVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, nm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, nqh.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new q52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        cke.s(imageView2, aje.Q5, wieVar, mode);
        linearLayout.addView(imageView2, nqh.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = aje.R5;
        cke.X(textView, i6, wieVar);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        du2.q(17.0f, 1, 2131747748, textView, null);
        TextView l = g59.l(linearLayout, textView, nqh.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        cke.X(l, i6, wieVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        linearLayout.addView(l, nqh.t(-2, -2, 17, 0, 6, 0, 0));
        ov ovVar = new ov(this, context, wieVar, (byte) 9);
        this.j0 = ovVar;
        setBlur3Capture(ovVar);
        this.n = true;
        ovVar.setClipToPadding(false);
        rj6 rj6Var2 = new rj6(context, i, k0, true, wieVar, this.d.S0, false, false);
        this.i0 = rj6Var2;
        ovVar.setAdapter(rj6Var2);
        v22 v22Var3 = this.d;
        rj6Var2.a0 = v22Var3 != null && (v22Var3.L0 || v22Var3.T0);
        ovVar.setItemAnimator(null);
        rj6Var2.O(this.r0, this.q0);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.z1();
        x32 x32Var = new x32(this, ovVar);
        this.n0 = x32Var;
        ovVar.setLayoutManager(x32Var);
        addView(ovVar, nqh.e(-1, -1, 51));
        ovVar.setOnScrollListener(new w52(this, b));
        ovVar.setOnItemClickListener(new ye9(this) { // from class: r52
            public final /* synthetic */ a62 b;

            {
                this.b = this;
            }

            @Override // ye9
            public final void f(int i7, View view2) {
                byte b2 = b;
                wie wieVar2 = wieVar;
                yv1 yv1Var2 = yv1Var;
                a62 a62Var = this.b;
                switch (b2) {
                    case 0:
                        a62Var.o0(yv1Var2, wieVar2, i7);
                        break;
                    default:
                        a62Var.k0(yv1Var2, wieVar2, i7);
                        break;
                }
            }
        });
        rj6Var2.P(this.K0);
        addView(ieVar, indexOfChild(ovVar), nqh.e(-1, -1, 51));
        kq5 onCreateMapView = ((q7i) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        un2 un2Var = (un2) onCreateMapView;
        un2Var.c = new p52(this);
        un2Var.d = new y11(this, wieVar, (byte) 24);
        new Thread(new s52(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        ieVar.addView(imageView3, nqh.e(28, 48, 49));
        kf9 kf9Var = new kf9(context, wieVar);
        this.k0 = kf9Var;
        kf9Var.setSections(true);
        kf9Var.setClipToPadding(false);
        kf9Var.setVisibility(8);
        kf9Var.setLayoutManager(new tb6(1, false));
        x52 x52Var2 = new x52(this, context, wieVar, this.d.S0);
        this.l0 = x52Var2;
        x52Var2.n = new p52(this);
        kf9Var.setItemAnimator(null);
        addView(kf9Var, nqh.e(-1, -1, 51));
        a(kf9Var);
        if (this.d.K4 != null) {
            this.S = new er6(new o52(this, (byte) 9));
        }
        final byte b2 = 1;
        kf9Var.setOnScrollListener(new w52(this, b2));
        kf9Var.setOnItemClickListener(new ye9(this) { // from class: r52
            public final /* synthetic */ a62 b;

            {
                this.b = this;
            }

            @Override // ye9
            public final void f(int i7, View view2) {
                byte b22 = b2;
                wie wieVar2 = wieVar;
                yv1 yv1Var2 = yv1Var;
                a62 a62Var = this.b;
                switch (b22) {
                    case 0:
                        a62Var.o0(yv1Var2, wieVar2, i7);
                        break;
                    default:
                        a62Var.k0(yv1Var2, wieVar2, i7);
                        break;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return nm.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!h0()) {
            return getMinBottomInset();
        }
        return nm.M(8.0f) + getBottomRoom();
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
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return nm.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return nm.M(8.0f) + this.d.W.c;
    }

    private nq5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new nq5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new nq5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private gj7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        return h0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        v22 v22Var = this.d;
        if (v22Var == null || (eVar = v22Var.n1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private b6f getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    @Override // j22
    public final void A(boolean z) {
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

    public final void A0() {
        if (this.c0 == null || this.h0 == null || getMeasuredHeight() == 0) {
            return;
        }
        ov ovVar = this.j0;
        kg9 N = ovVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            rj6 rj6Var = this.i0;
            int b = rj6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.M0 = bottom - view.getBottom();
                    break;
                }
                if (rj6Var.d(i) != 11) {
                    kg9 N2 = ovVar.N(i);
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
            int M = nm.M(66.0f);
            byte b2 = this.J0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? nm.M(66.0f) + M : M;
        }
        int measuredHeight = (ovVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(nm.M(120.0f), measuredHeight - ovVar.getPaddingTop());
        if (measuredHeight2 == this.L0 && max == this.K0) {
            return;
        }
        this.L0 = measuredHeight2;
        this.K0 = max;
        nm.h3(new o52(this, (byte) 3));
    }

    @Override // j22
    public final void B() {
        this.V = false;
        z0();
    }

    @Override // j22
    public final void H() {
        v22 v22Var = this.d;
        this.i0.X = (v22Var == null || v22Var.J) ? false : true;
    }

    @Override // j22
    public final void I(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override // j22
    public final void L() {
        kq5 kq5Var = this.c0;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).C();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override // j22
    public final void M(int i, int i2) {
        int i3;
        v22 v22Var = this.d;
        if (v22Var.k2.Q || v22Var.B2.J() > nm.M(20.0f)) {
            v22Var.M = false;
            i3 = 0;
        } else {
            i3 = (v22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            v22Var.M = true;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override // j22
    public final void N() {
        kq5 kq5Var = this.c0;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).D();
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override // j22
    public final void Q(yz yzVar) {
        this.O0 = yzVar.v;
        t0();
    }

    @Override // j22
    public final void T(j22 j22Var) {
        setHeaderTitle(ki6.M0(2131745012, null));
        byte b = 1;
        if (((u6a) ((un2) this.c0).b).getParent() == null) {
            u6a u6aVar = (u6a) ((un2) this.c0).b;
            FrameLayout.LayoutParams e = nqh.e(-1, nm.M(10.0f) + this.K0, 51);
            ie ieVar = this.h0;
            ieVar.addView(u6aVar, 0, e);
            ieVar.addView(this.g0, 1, nqh.c(-1.0f, -1));
        }
        this.V = true;
        kq5 kq5Var = this.c0;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).D();
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        this.B0 = true;
        s0();
        z0();
        j85 j85Var = this.b0;
        if (j85Var != null) {
            try {
                j85Var.k(true);
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
        g0();
        nm.i3(new o52(this, b), this.d.g3.a0() ? 200L : 0L);
        this.n0.g1(0, 0);
        x0();
    }

    @Override // j22
    public final void V() {
        this.j0.E0(0);
    }

    @Override // j22
    public final boolean Z() {
        return false;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.h5));
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.Bi));
        hashSet.add(Integer.valueOf(aje.Xi));
        hashSet.add(Integer.valueOf(aje.aj));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
    }

    @Override // j22
    public final void c0(ur urVar) {
        urVar.a(this.S0);
        urVar.d(this.R);
        urVar.d(this.U);
        TextureView textureView = this.T;
        urVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void d0(fq5 fq5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        j85 j85Var = this.b0;
        v37 v37Var = new v37(this, obj, false, (byte) 14);
        jf4 jf4Var = j85Var.a;
        u6g u6gVar = ((g85) fq5Var).a;
        mk4 mk4Var = new mk4(v37Var);
        jf4Var.getClass();
        try {
            dvh.i(u6gVar, "CameraUpdate must not be null.");
            e8h e8hVar = (e8h) jf4Var.b;
            nr5 nr5Var = (nr5) u6gVar.a;
            d7g d7gVar = new d7g(mk4Var);
            Parcel R = e8hVar.R();
            yig.c(R, nr5Var);
            yig.c(R, d7gVar);
            e8hVar.V(R, 6);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.E4;
        rj6 rj6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            u0();
            if (rj6Var != null) {
                rj6Var.O(this.r0, this.q0);
            }
            j85 j85Var = this.b0;
            if (j85Var != null) {
                try {
                    j85Var.k(true);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        } else if (i == yv7.F4) {
            this.r0 = true;
            this.q0 = false;
            if (rj6Var != null) {
                rj6Var.O(true, false);
            }
        }
        g0();
        if (this.T0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
    }

    public final void e0() {
        ie ieVar;
        if (this.c0 == null || (ieVar = this.h0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ieVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.L0;
            if (i != i2) {
                layoutParams.height = i2;
                ieVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((u6a) ((un2) this.c0).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
            layoutParams2.height = getMapContentHeight() - this.Z0;
            ((u6a) ((un2) this.c0).b).setLayoutParams(layoutParams2);
        }
        this.i0.P(this.K0);
        ov ovVar = this.j0;
        kg9 N = ovVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                view.getLayoutParams().height = this.K0;
                view.requestLayout();
            }
        }
        x32 x32Var = this.n0;
        x32Var.M = 0;
        x32Var.o1();
        ovVar.requestLayout();
        x0();
    }

    @Override // j22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.O, false);
        ie ieVar = this.h0;
        if (ieVar != null && ieVar.getVisibility() == 0 && ieVar.getAlpha() > 0.0f) {
            float x = ieVar.getX();
            float y = ieVar.getY();
            float measuredWidth = x + ieVar.getMeasuredWidth();
            float measuredHeight = (ieVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = aje.u0(aje.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    kq5 kq5Var = this.c0;
                    u6a u6aVar = kq5Var != null ? (u6a) ((un2) kq5Var).b : null;
                    if (u6aVar != null && u6aVar.getParent() == ieVar && u6aVar.getVisibility() == 0 && u6aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, u6aVar, false);
                        } else if (this.S != null) {
                            float x2 = u6aVar.getX() + x;
                            float y2 = u6aVar.getY() + y;
                            float x3 = u6aVar.getX() + x + u6aVar.getWidth();
                            float y3 = u6aVar.getY() + y + u6aVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, u6aVar.getAlpha());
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
        r7 r7Var = this.N;
        if (r7Var != null) {
            r7Var.setIconColor(aje.u0(aje.dj, this.c));
            this.N.I(aje.u0(aje.A8, this.c));
            this.N.O(aje.u0(aje.z8, this.c), true);
            this.N.O(aje.u0(aje.y8, this.c), false);
        }
        if (this.b0 != null) {
            boolean z = aje.I.o() || nm.B(aje.u0(aje.X5, this.c)) < 0.721f;
            boolean z2 = this.o0;
            if (z) {
                if (z2) {
                    return;
                }
                this.o0 = true;
                this.b0.i(((q7i) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    public final void g0() {
        if (getMeasuredHeight() == 0 || this.c0 == null) {
            return;
        }
        int N0 = this.d.N0();
        ov ovVar = this.j0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ovVar.getLayoutParams();
        layoutParams.topMargin = N0;
        ovVar.setLayoutParams(layoutParams);
        ie ieVar = this.h0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ieVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.L0;
        ieVar.setLayoutParams(layoutParams2);
        kf9 kf9Var = this.k0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) kf9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        kf9Var.setLayoutParams(layoutParams3);
        int i = this.K0;
        rj6 rj6Var = this.i0;
        rj6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((u6a) ((un2) this.c0).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = nm.M(10.0f) + this.L0;
            ((u6a) ((un2) this.c0).b).setLayoutParams(layoutParams4);
        }
        rj6Var.f();
        x0();
    }

    @Override // j22
    public int getButtonsHideOffset() {
        return nm.M(56.0f);
    }

    @Override // j22
    public int getCurrentItemTop() {
        ov ovVar = this.j0;
        if (ovVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        ue9 ue9Var = (ue9) ovVar.N(0);
        return nm.M(56.0f) + (ue9Var != null ? Math.max((int) ue9Var.a.getY(), 0) : 0);
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // j22
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override // j22
    public int getSheetTopMoveDelta() {
        return nm.M(11.0f);
    }

    @Override // j22
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        v20 v20Var = new v20(this, (byte) 3);
        arrayList.add(new eke(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        int i = aje.u5;
        ov ovVar = this.j0;
        arrayList.add(new eke(ovVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        tta ttaVar = this.Q;
        arrayList.add(new eke(ttaVar != null ? ttaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        int i2 = aje.fj;
        ImageView imageView = this.M;
        arrayList.add(new eke(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.gj;
        arrayList.add(new eke(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        int i4 = aje.dj;
        r7 r7Var = this.N;
        arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i4));
        arrayList.add(new eke(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(r7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.bj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.cj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.hj));
        arrayList.add(new eke(ovVar, 393216, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Wi));
        arrayList.add(new eke(ovVar, 393216, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Zi));
        arrayList.add(new eke(ovVar, 393248, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Vi));
        arrayList.add(new eke(ovVar, 393248, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Yi));
        arrayList.add(new eke(ovVar, 196608, new Class[]{fk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.zi));
        return arrayList;
    }

    public final boolean h0() {
        s12 s12Var = this.d.E2;
        return (s12Var == null || s12Var.getVisibility() == 8) ? false : true;
    }

    public final void i0(j85 j85Var) {
        PackageManager packageManager;
        this.b0 = j85Var;
        o52 o52Var = new o52(this, (byte) 4);
        jf4 jf4Var = j85Var.a;
        s15 s15Var = new s15((Object) o52Var, (byte) 9);
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            d7g d7gVar = new d7g(s15Var, (char) 0);
            Parcel R = e8hVar.R();
            yig.c(R, d7gVar);
            e8hVar.V(R, 42);
            if (aje.I.o() || nm.B(aje.u0(aje.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((q7i) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                this.b0.g().A0();
                this.b0.g().B0();
                this.b0.g().z0();
                this.b0.l(new p52(this));
                j85 j85Var2 = this.b0;
                byte b = 5;
                o52 o52Var2 = new o52(this, b);
                jf4 jf4Var2 = j85Var2.a;
                s15 s15Var2 = new s15((Object) o52Var2, (byte) 7);
                jf4Var2.getClass();
                try {
                    e8h e8hVar2 = (e8h) jf4Var2.b;
                    d7g d7gVar2 = new d7g(s15Var2, (byte) 0, false);
                    Parcel R2 = e8hVar2.R();
                    yig.c(R2, d7gVar2);
                    e8hVar2.V(R2, 99);
                    j85 j85Var3 = this.b0;
                    u52 u52Var = new u52(this, (byte) 1);
                    jf4 jf4Var3 = j85Var3.a;
                    s15 s15Var3 = new s15(u52Var, b);
                    jf4Var3.getClass();
                    try {
                        e8h e8hVar3 = (e8h) jf4Var3.b;
                        d7g d7gVar3 = new d7g(s15Var3, (byte) 0);
                        Parcel R3 = e8hVar3.R();
                        yig.c(R3, d7gVar3);
                        e8hVar3.V(R3, 36);
                        this.b0.m(new zx1((byte) 10));
                        u0();
                        nm.i3(new o52(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = aje.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, aje.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.X = ki6.M0(2131749189, null);
                                    alertDialog$Builder.j(ki6.M0(2131751729, null), new p52(this));
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                tg4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        i1g.i(e3);
                    }
                } catch (RemoteException e4) {
                    i1g.i(e4);
                }
            }
        } catch (RemoteException e5) {
            i1g.i(e5);
        }
    }

    @Override // j22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.h0);
        kq5 kq5Var = this.c0;
        arrayList.add(kq5Var != null ? (u6a) ((un2) kq5Var).b : null);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(kq5 kq5Var) {
        if (this.c0 == null || getParentActivity() == null) {
            return;
        }
        try {
            ((un2) kq5Var).z();
            ((q7i) a.j()).initializeMaps(a.b);
            ((un2) this.c0).r(new u52(this, (byte) 0));
            this.A0 = true;
            if (this.B0) {
                ((un2) this.c0).D();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // j22
    public final boolean k() {
        return true;
    }

    public final void k0(yv1 yv1Var, wie wieVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            v22 v22Var = this.d;
            if (b != 7) {
                v22Var.k2.y(true);
                t0c t0cVar = H.geo;
                w0(t0cVar.lat, t0cVar._long);
            } else if (this.I0 != null) {
                if (yv1Var != null && yv1Var.f8()) {
                    qk.I(getParentActivity(), yv1Var.a(), new t52(this, H, (byte) 0), wieVar);
                } else {
                    this.I0.c(H, this.J0, true, 0, 0L);
                    v22Var.V(true);
                }
            }
        }
    }

    @Override // j22
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(wie wieVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            qk.A(getParentActivity()).show();
            return;
        }
        if (this.C0 == null || this.b0 == null) {
            return;
        }
        int i = aje.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.M;
        cke.s(imageView, i, wieVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.i0.L(null);
        this.G0 = false;
        d0(((q7i) a.j()).newCameraUpdateLatLng(new nq5(this.C0.getLatitude(), this.C0.getLongitude())));
    }

    public final /* synthetic */ void m0(yv1 yv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, wie wieVar, Long l) {
        if (yv1Var != null && yv1Var.f8()) {
            qk.I(getParentActivity(), yv1Var.a(), new ag((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), wieVar);
            return;
        }
        this.I0.c(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void n0(yv1 yv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, wie wieVar) {
        byte b = 1;
        if (yv1Var != null && yv1Var.f8()) {
            qk.I(getParentActivity(), yv1Var.a(), new t52(this, tL_messageMediaVenue, b), wieVar);
        } else {
            this.I0.c(tL_messageMediaVenue, this.J0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void o0(yv1 yv1Var, wie wieVar, int i) {
        a62 a62Var;
        yv1 yv1Var2;
        wie wieVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        rj6 rj6Var = this.i0;
        v22 v22Var = this.d;
        byte b = 1;
        byte b2 = this.J0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = rj6Var.Y) != null) {
                this.I0.c(tL_messageMediaVenue2, b2, true, 0, 0L);
                v22Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = rj6Var.Z) != null) {
                this.I0.c(tL_messageMediaVenue, b2, true, 0, 0L);
                v22Var.V(true);
                return;
            } else {
                a62Var = this;
                yv1Var2 = yv1Var;
                wieVar2 = wieVar;
            }
        } else {
            if (i == 1) {
                if (this.I0 == null || this.D0 == null) {
                    if (this.r0) {
                        qk.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    u0c u0cVar = new u0c();
                    tL_messageMediaGeo.geo = u0cVar;
                    u0cVar.lat = nm.c0(this.D0.getLatitude());
                    tL_messageMediaGeo.geo._long = nm.c0(this.D0.getLongitude());
                    qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + 1, new bw0((Object) this, (Object) yv1Var, (Object) tL_messageMediaGeo, (Object) wieVar, (byte) 4));
                    return;
                }
            }
            a62Var = this;
            yv1Var2 = yv1Var;
            wieVar2 = wieVar;
            if (i == 2 && b2 == 1) {
                ek6 locationController = a62Var.getLocationController();
                long j = a62Var.t0;
                if (locationController.i(j)) {
                    a62Var.getLocationController().k(j);
                    v22Var.V(true);
                    return;
                } else if (a62Var.C0 == null && a62Var.r0) {
                    qk.A(a62Var.getParentActivity()).show();
                    return;
                } else {
                    if (a62Var.I0 == null || a62Var.getParentActivity() == null || a62Var.C0 == null) {
                        return;
                    }
                    qk.B(a62Var.getParentActivity(), false, fj3.D(j) ? v22Var.n1.getMessagesController().b2(Long.valueOf(j)) : null, new qg1(a62Var, b), a62Var.c).show();
                    return;
                }
            }
        }
        Object I = rj6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + 1, new bw0((Object) a62Var, (Object) yv1Var2, I, (Object) wieVar2, (byte) 5));
        }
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
            g0();
        }
    }

    public final /* synthetic */ void p0(Location location) {
        byte b;
        v22 v22Var = this.d;
        if (v22Var == null || v22Var.n1 == null) {
            return;
        }
        v0(location);
        rj6 rj6Var = this.i0;
        if (rj6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
            rj6Var.L(this.D0);
        }
        getLocationController().n(location, this.s0);
        this.s0 = false;
    }

    public final /* synthetic */ void q0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // j22
    public final int r() {
        return 1;
    }

    public final /* synthetic */ void r0() {
        Activity parentActivity;
        if (!this.w0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.w0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        rj6 rj6Var = this.i0;
        v22 v22Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!v22Var.S0 || v22Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.q0 = true;
            if (rj6Var != null) {
                rj6Var.O(this.r0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !v22Var.S0 || v22Var.B4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.q0 = true;
        if (rj6Var != null) {
            rj6Var.O(this.r0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, yv7.o3);
    }

    public final void s0() {
        SurfaceView surfaceView;
        kq5 kq5Var;
        if (this.S == null || this.c0 == null || this.U) {
            return;
        }
        TextureView textureView = this.T;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (kq5Var = this.c0) != null)) {
            u6a u6aVar = (u6a) ((un2) kq5Var).b;
            TextureView textureView2 = (TextureView) er6.b(u6aVar, TextureView.class);
            this.T = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) er6.b(u6aVar, SurfaceView.class) : null;
            er6 er6Var = this.S;
            if (er6Var.d != surfaceView2) {
                er6Var.d = surfaceView2;
                er6Var.c();
            }
            TextureView textureView3 = this.T;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof z52)) {
                    this.T.setSurfaceTextureListener(new z52(this, surfaceTextureListener));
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
            if (surfaceTextureListener2 instanceof z52) {
                return;
            }
            this.T.setSurfaceTextureListener(new z52(this, surfaceTextureListener2));
        }
    }

    public void setDelegate(y52 y52Var) {
        this.I0 = y52Var;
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
        ie ieVar;
        ov ovVar;
        int i;
        int M;
        j85 j85Var;
        nq5 nq5Var;
        if (this.c0 == null || (ieVar = this.h0) == null || (ovVar = this.j0) == null) {
            return;
        }
        byte b = 0;
        kg9 N = ovVar.N(0);
        int top = N != null ? N.a.getTop() + ovVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((u6a) ((un2) this.c0).b).getVisibility() == 0) {
                ((u6a) ((un2) this.c0).b).setVisibility(4);
                ieVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((u6a) ((un2) this.c0).b).getVisibility() == 4) {
            ((u6a) ((un2) this.c0).b).setVisibility(0);
            ieVar.setVisibility(0);
            z0();
        }
        float f = top;
        if (this.O0 < 1.0f) {
            int[] iArr = this.P0;
            getLocationInWindow(iArr);
            f = Math.min(top, nm.Y1(this.O0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, N.a.getTop()) + ovVar.getTop()) - max;
        int min = (Math.min(this.N0, ovVar.getMeasuredHeight()) + ovVar.getTop()) - max;
        this.Q0 = nm.M(32.0f) + max2;
        this.R0 = min;
        this.S0 = Math.max(0, this.L0 - (getMeasuredHeight() - max));
        float f2 = max;
        ieVar.setTranslationY(f2);
        ieVar.invalidate();
        this.N.setTranslationY(max2);
        this.M.setTranslationY(-Math.max(0, this.L0 - min));
        int top2 = ovVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((ovVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.b1) {
            this.b1 = ceil;
            nm.h3(new o52(this, b));
        }
        float z = ss6.z(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = z - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.T == null && !this.U && this.c0 != null) {
            SurfaceView surfaceView = this.a1;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.a1 = (SurfaceView) er6.b((u6a) ((un2) this.c0).b, SurfaceView.class);
            }
            if (this.a1 != null) {
                i = Math.max(0, (int) Math.ceil(((nm.M(12.0f) * this.O0) + f2) - f4));
                if (i != this.Z0) {
                    this.Z0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((u6a) ((un2) this.c0).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((u6a) ((un2) this.c0).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((u6a) ((un2) this.c0).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (z - f2)) - nm.M(48.0f);
                if (M != this.E0) {
                    this.E0 = M;
                    this.m0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((u6a) ((un2) this.c0).b).getMeasuredHeight() > 0 ? ((u6a) ((un2) this.c0).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                j85Var = this.b0;
                if (j85Var == null) {
                    int i4 = this.c1;
                    if (i3 == i4 && max4 == this.d1) {
                        return;
                    }
                    if (i4 < 0) {
                        nq5Var = getMapTarget();
                    } else if (ceil2 == this.W0 || this.X0) {
                        nq5Var = null;
                    } else {
                        j85Var.d();
                        nq5Var = (nq5) this.b0.d().b;
                    }
                    this.W0 = ceil2;
                    this.c1 = i3;
                    this.d1 = max4;
                    this.b0.n(0, nm.M(6.0f) + i3, 0, nm.M(6.0f) + max4);
                    if (nq5Var != null) {
                        this.b0.h(((q7i) a.j()).newCameraUpdateLatLng(nq5Var));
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
        ((u6a) ((un2) this.c0).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (z - f2)) - nm.M(48.0f);
        if (M != this.E0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        j85Var = this.b0;
        if (j85Var == null) {
        }
    }

    public final void u0() {
        a62 a62Var;
        v22 v22Var = this.d;
        if (!v22Var.S0) {
            Location lastLocation = getLastLocation();
            this.C0 = lastLocation;
            v0(lastLocation);
            return;
        }
        byte b = 2;
        if (v22Var.C4 != null) {
            nm.h3(new o52(this, b));
            return;
        }
        if (this.r0) {
            nm.h3(new o52(this, (byte) 8));
            return;
        }
        File file = v22Var.B4;
        boolean z = v22Var.A4;
        if (file != null) {
            if (!z) {
                a62Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    nm.h3(new az1(a62Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = a62Var.getLastLocation();
                a62Var.C0 = lastLocation2;
                a62Var.v0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        nm.h3(new nra(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        a62Var = this;
        Location lastLocation22 = a62Var.getLastLocation();
        a62Var.C0 = lastLocation22;
        a62Var.v0(lastLocation22);
    }

    @Override // tie
    public final void updateColors() {
        try {
            f0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        tta ttaVar = this.Q;
        if (ttaVar != null) {
            try {
                if (ttaVar.getSearchField() != null) {
                    ttaVar.getSearchField().setCursorColor(aje.u0(aje.d5, this.c));
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            j85 j85Var = this.b0;
            rj6 rj6Var = this.i0;
            if (j85Var == null) {
                rj6Var.M(location2);
                return;
            }
            nq5 nq5Var = new nq5(location.getLatitude(), location.getLongitude());
            if (rj6Var != null) {
                rj6Var.M(this.C0);
            }
            if (this.G0) {
                return;
            }
            this.D0 = new Location(location);
            if (this.H0) {
                d0(((q7i) a.j()).newCameraUpdateLatLng(nq5Var));
                return;
            }
            this.H0 = true;
            this.b0.h(((q7i) a.j()).newCameraUpdateLatLngZoom(nq5Var, this.b0.e() - 4.0f));
        }
    }

    @Override // j22
    public final void w() {
        yv7.e().n(this, yv7.E4);
        yv7.e().n(this, yv7.F4);
        this.R = true;
        ie ieVar = this.h0;
        if (ieVar != null) {
            ieVar.invalidate();
        }
        er6 er6Var = this.S;
        if (er6Var != null) {
            er6Var.i = true;
            er6Var.g = false;
            er6Var.f();
            er6Var.d = null;
            er6Var.e = null;
            er6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof z52)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((z52) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            j85 j85Var = this.b0;
            if (j85Var != null) {
                j85Var.k(false);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        kq5 kq5Var = this.c0;
        v22 v22Var = this.d;
        if (kq5Var != null) {
            ((u6a) ((un2) kq5Var).b).setTranslationY((-v22Var.b.getHeight()) * 3);
        }
        try {
            kq5 kq5Var2 = this.c0;
            if (kq5Var2 != null) {
                ((un2) kq5Var2).C();
            }
        } catch (Exception unused) {
        }
        try {
            kq5 kq5Var3 = this.c0;
            if (kq5Var3 != null) {
                ((un2) kq5Var3).A();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        rj6 rj6Var = this.i0;
        if (rj6Var != null) {
            rj6Var.F();
        }
        x52 x52Var = this.l0;
        if (x52Var != null) {
            x52Var.F();
        }
        v22Var.k2.y(true);
        v22Var.k2.E().removeView(this.Q);
    }

    public final void w0(double d, double d2) {
        fq5 newCameraUpdateLatLngZoom;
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
            nq5 nq5Var = new nq5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((q7i) a.j()).newCameraUpdateLatLngZoom(nq5Var, this.b0.f());
            } else {
                newCameraUpdateLatLngZoom = ((q7i) a.j()).newCameraUpdateLatLngZoom(nq5Var, this.b0.e() - 4.0f);
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            rj6 rj6Var = this.i0;
            if (d == 0.0d || d2 == 0.0d) {
                rj6Var.M(this.C0);
            } else {
                rj6Var.L(this.D0);
            }
            rj6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.G0 = true;
        }
    }

    @Override // j22
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        ie ieVar;
        if (this.c0 == null || (ieVar = this.h0) == null) {
            return;
        }
        ov ovVar = this.j0;
        kg9 N = ovVar.N(0);
        if (N != null) {
            N.a.getTop();
        } else {
            ieVar.getMeasuredHeight();
        }
        int i = this.M0;
        if (i < 0) {
            int M = nm.M(66.0f);
            byte b = this.J0;
            i = (b == 1 || b == 7 || b == 8) ? nm.M(66.0f) + M : M;
        }
        int measuredHeight = (ovVar.getMeasuredHeight() - getBottomInset()) - i;
        this.N0 = measuredHeight;
        if (N != null) {
            int bottom = measuredHeight - N.a.getBottom();
            int childCount = ovVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ovVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        t0();
    }

    public final void y0() {
        boolean z = this.x0;
        LinearLayout linearLayout = this.O;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.z0;
        kf9 kf9Var = this.k0;
        if (!z2) {
            kf9Var.setEmptyView(linearLayout);
        } else {
            kf9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        kq5 kq5Var;
        ie ieVar;
        er6 er6Var = this.S;
        if (er6Var == null || (kq5Var = this.c0) == null) {
            return;
        }
        u6a u6aVar = (u6a) ((un2) kq5Var).b;
        boolean z = this.T == null && !this.U && this.V && this.B0 && !this.R && (ieVar = this.h0) != null && c65.f().a && ieVar.getVisibility() == 0 && u6aVar.getParent() != null && u6aVar.getVisibility() == 0;
        if (er6Var.g != z) {
            er6Var.g = z;
            if (z) {
                er6Var.c();
            } else {
                er6Var.f();
            }
        }
    }
}
