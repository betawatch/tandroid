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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k42 extends t02 implements xue, fq7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public i42 I0;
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
    public final zja Q;
    public int Q0;
    public boolean R;
    public int R0;
    public gm6 S;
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
    public t35 b0;
    public int b1;
    public il5 c0;
    public int c1;
    public dl5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final ke h0;
    public final re6 i0;
    public final pv j0;
    public final a89 k0;
    public final h42 l0;
    public final ImageView m0;
    public final h22 n0;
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

    public k42(f12 f12Var, Context context, final ave aveVar, boolean z) {
        super(f12Var, aveVar, context);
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
        int M = pm.M(120.0f);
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
        pm.b0();
        f12 f12Var2 = this.d;
        e eVar = f12Var2.n1;
        final ku1 ku1Var = eVar instanceof ku1 ? (ku1) eVar : null;
        long k0 = f12Var2.k0();
        this.t0 = k0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (!z || ku1Var == null || ku1Var.h != null || ku1Var.f8() || hif.D(ku1Var.l())) {
            this.J0 = (byte) 0;
            i = 0;
        } else {
            this.J0 = (byte) 1;
            i = 1;
        }
        jq7.e().b(this, jq7.E4);
        jq7.e().b(this, jq7.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        re6 re6Var = this.i0;
        if (re6Var != null) {
            re6Var.F();
        }
        h42 h42Var = this.l0;
        if (h42Var != null) {
            h42Var.F();
        }
        this.r0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        zja a = this.d.k2.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(md6.M0(2131745365, null));
        a.setContentDescription(md6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = eve.d5;
        fwe.X(searchField, i2, aveVar);
        fwe.v(searchField, i2, aveVar);
        fwe.D(searchField, eve.Ge, aveVar);
        new FrameLayout.LayoutParams(-1, pm.M(21.0f)).gravity = 83;
        ke keVar = new ke((byte) 11, context, (Object) this);
        this.h0 = keVar;
        keVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new ub1(eve.B0().o()));
        t7 t7Var = new t7(context, null, 0, eve.u0(eve.dj, this.c), false, aveVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(pm.M(10.0f));
        t7Var.setAdditionalYOffset(-pm.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, md6.M0(2131748296, null), true, false, aveVar);
        t7Var.d(3, R.drawable.msg_satellite, null, md6.M0(2131745477, null), true, false, aveVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, md6.M0(2131748917, null), true, false, aveVar);
        t7Var.setContentDescription(md6.M0(2131754834, null));
        int M2 = pm.M(40.0f);
        int i3 = eve.fj;
        int u0 = eve.u0(i3, this.c);
        int i4 = eve.gj;
        km9 g0 = eve.g0(M2, u0, eve.u0(i4, this.c));
        bai.a(t7Var);
        t7Var.setTranslationZ(pm.M(2.0f));
        jk jkVar = xqf.a;
        t7Var.setOutlineProvider(jkVar);
        bwe M3 = fwe.M(i3);
        bwe M4 = fwe.M(i4);
        t7Var.setBackground(g0);
        fwe.j(t7Var, g0, M3, M4, aveVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        keVar.addView(t7Var, f2i.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new x71(this, (byte) 13));
        t7Var.setDelegate(new z32(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        km9 g02 = eve.g0(pm.M(40.0f), eve.u0(i3, this.c), eve.u0(i4, this.c));
        bai.a(imageView);
        imageView.setTranslationZ(pm.M(2.0f));
        imageView.setOutlineProvider(jkVar);
        bwe M5 = fwe.M(i3);
        bwe M6 = fwe.M(i4);
        imageView.setBackground(g02);
        fwe.j(imageView, g02, M5, M6, aveVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = eve.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i5, aveVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(md6.M0(2131754826, null));
        keVar.addView(imageView, f2i.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new mc1((Object) this, (Object) aveVar, (byte) 10));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, f2i.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new a42((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        fwe.s(imageView2, eve.Q5, aveVar, mode);
        linearLayout.addView(imageView2, f2i.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = eve.R5;
        fwe.X(textView, i6, aveVar);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        s98.l(17.0f, 1, 2131747715, textView, null);
        TextView i7 = dja.i(linearLayout, textView, f2i.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = i7;
        fwe.X(i7, i6, aveVar);
        i7.setGravity(17);
        i7.setTextSize(1, 15.0f);
        i7.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        linearLayout.addView(i7, f2i.t(-2, -2, 17, 0, 6, 0, 0));
        pv pvVar = new pv(this, context, aveVar, (byte) 9);
        this.j0 = pvVar;
        setBlur3Capture(pvVar);
        this.n = true;
        pvVar.setClipToPadding(false);
        re6 re6Var2 = new re6(context, i, k0, true, aveVar, this.d.S0, false, false);
        this.i0 = re6Var2;
        pvVar.setAdapter(re6Var2);
        f12 f12Var3 = this.d;
        re6Var2.a0 = f12Var3 != null && (f12Var3.L0 || f12Var3.T0);
        pvVar.setItemAnimator(null);
        re6Var2.O(this.r0, this.q0);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.z1();
        h22 h22Var = new h22(this, pvVar);
        this.n0 = h22Var;
        pvVar.setLayoutManager(h22Var);
        addView(pvVar, f2i.e(-1, -1, 51));
        pvVar.setOnScrollListener(new g42(this, b));
        pvVar.setOnItemClickListener(new o79(this) { // from class: b42
            public final /* synthetic */ k42 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i8, View view2) {
                byte b2 = b;
                ave aveVar2 = aveVar;
                ku1 ku1Var2 = ku1Var;
                k42 k42Var = this.b;
                switch (b2) {
                    case 0:
                        k42Var.o0(ku1Var2, aveVar2, i8);
                        break;
                    default:
                        k42Var.k0(ku1Var2, aveVar2, i8);
                        break;
                }
            }
        });
        re6Var2.P(this.K0);
        addView(keVar, indexOfChild(pvVar), f2i.e(-1, -1, 51));
        il5 onCreateMapView = ((qii) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        ll2 ll2Var = (ll2) onCreateMapView;
        ll2Var.c = new z32(this);
        ll2Var.d = new j11((Object) this, (Object) aveVar, (byte) 24);
        new Thread(new c42(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        keVar.addView(imageView3, f2i.e(28, 48, 49));
        a89 a89Var = new a89(context, aveVar);
        this.k0 = a89Var;
        a89Var.setSections(true);
        a89Var.setClipToPadding(false);
        a89Var.setVisibility(8);
        a89Var.setLayoutManager(new h66(1, false));
        h42 h42Var2 = new h42(this, context, aveVar, this.d.S0);
        this.l0 = h42Var2;
        h42Var2.n = new z32(this);
        a89Var.setItemAnimator(null);
        addView(a89Var, f2i.e(-1, -1, 51));
        a(a89Var);
        if (this.d.K4 != null) {
            this.S = new gm6(new y32(this, (byte) 9));
        }
        final byte b2 = 1;
        a89Var.setOnScrollListener(new g42(this, b2));
        a89Var.setOnItemClickListener(new o79(this) { // from class: b42
            public final /* synthetic */ k42 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i8, View view2) {
                byte b22 = b2;
                ave aveVar2 = aveVar;
                ku1 ku1Var2 = ku1Var;
                k42 k42Var = this.b;
                switch (b22) {
                    case 0:
                        k42Var.o0(ku1Var2, aveVar2, i8);
                        break;
                    default:
                        k42Var.k0(ku1Var2, aveVar2, i8);
                        break;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return pm.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!h0()) {
            return getMinBottomInset();
        }
        return pm.M(8.0f) + getBottomRoom();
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

    private df6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return pm.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return pm.M(8.0f) + this.d.W.c;
    }

    private ll5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new ll5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new ll5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private rd7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        return h0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        f12 f12Var = this.d;
        if (f12Var == null || (eVar = f12Var.n1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private yhf getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    @Override // t02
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
        pv pvVar = this.j0;
        z89 N = pvVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            re6 re6Var = this.i0;
            int b = re6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.M0 = bottom - view.getBottom();
                    break;
                }
                if (re6Var.d(i) != 11) {
                    z89 N2 = pvVar.N(i);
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
            int M = pm.M(66.0f);
            byte b2 = this.J0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? pm.M(66.0f) + M : M;
        }
        int measuredHeight = (pvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(pm.M(120.0f), measuredHeight - pvVar.getPaddingTop());
        if (measuredHeight2 == this.L0 && max == this.K0) {
            return;
        }
        this.L0 = measuredHeight2;
        this.K0 = max;
        pm.h3(new y32(this, (byte) 3));
    }

    @Override // t02
    public final void B() {
        this.V = false;
        z0();
    }

    @Override // t02
    public final void G() {
        f12 f12Var = this.d;
        this.i0.X = (f12Var == null || f12Var.J) ? false : true;
    }

    @Override // t02
    public final void H(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override // t02
    public final void L() {
        il5 il5Var = this.c0;
        if (il5Var != null && this.A0) {
            try {
                ((ll2) il5Var).D();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override // t02
    public final void M(int i, int i2) {
        int i3;
        f12 f12Var = this.d;
        if (f12Var.k2.Q || f12Var.B2.J() > pm.M(20.0f)) {
            f12Var.M = false;
            i3 = 0;
        } else {
            i3 = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            f12Var.M = true;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override // t02
    public final void N() {
        il5 il5Var = this.c0;
        if (il5Var != null && this.A0) {
            try {
                ((ll2) il5Var).E();
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override // t02
    public final void Q(tz tzVar) {
        this.O0 = tzVar.v;
        t0();
    }

    @Override // t02
    public final void T(t02 t02Var) {
        setHeaderTitle(md6.M0(2131744979, null));
        byte b = 1;
        if (((ey9) ((ll2) this.c0).b).getParent() == null) {
            ey9 ey9Var = (ey9) ((ll2) this.c0).b;
            FrameLayout.LayoutParams e = f2i.e(-1, pm.M(10.0f) + this.K0, 51);
            ke keVar = this.h0;
            keVar.addView(ey9Var, 0, e);
            keVar.addView(this.g0, 1, f2i.c(-1.0f, -1));
        }
        this.V = true;
        il5 il5Var = this.c0;
        if (il5Var != null && this.A0) {
            try {
                ((ll2) il5Var).E();
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        this.B0 = true;
        s0();
        z0();
        t35 t35Var = this.b0;
        if (t35Var != null) {
            try {
                t35Var.k(true);
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        g0();
        pm.i3(new y32(this, b), this.d.g3.x0() ? 200L : 0L);
        this.n0.g1(0, 0);
        x0();
    }

    @Override // t02
    public final void V() {
        this.j0.E0(0);
    }

    @Override // t02
    public final boolean Z() {
        return false;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.h5));
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.Bi));
        hashSet.add(Integer.valueOf(eve.Xi));
        hashSet.add(Integer.valueOf(eve.aj));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
    }

    @Override // t02
    public final void b0(wr wrVar) {
        wrVar.a(this.S0);
        wrVar.d(this.R);
        wrVar.d(this.U);
        TextureView textureView = this.T;
        wrVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(dl5 dl5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        t35 t35Var = this.b0;
        xy6 xy6Var = new xy6(this, obj, false, (byte) 15);
        nf3 nf3Var = t35Var.a;
        mm9 mm9Var = ((q35) dl5Var).a;
        kg4 kg4Var = new kg4(xy6Var);
        nf3Var.getClass();
        try {
            c7i.i(mm9Var, "CameraUpdate must not be null.");
            fjh fjhVar = (fjh) nf3Var.b;
            lm5 lm5Var = (lm5) mm9Var.b;
            hig higVar = new hig(kg4Var);
            Parcel R = fjhVar.R();
            aug.c(R, lm5Var);
            aug.c(R, higVar);
            fjhVar.V(R, 6);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void d0() {
        ke keVar;
        if (this.c0 == null || (keVar = this.h0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) keVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.L0;
            if (i != i2) {
                layoutParams.height = i2;
                keVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ey9) ((ll2) this.c0).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
            layoutParams2.height = getMapContentHeight() - this.Z0;
            ((ey9) ((ll2) this.c0).b).setLayoutParams(layoutParams2);
        }
        this.i0.P(this.K0);
        pv pvVar = this.j0;
        z89 N = pvVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                view.getLayoutParams().height = this.K0;
                view.requestLayout();
            }
        }
        h22 h22Var = this.n0;
        h22Var.M = 0;
        h22Var.o1();
        pvVar.requestLayout();
        x0();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.E4;
        re6 re6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            u0();
            if (re6Var != null) {
                re6Var.O(this.r0, this.q0);
            }
            t35 t35Var = this.b0;
            if (t35Var != null) {
                try {
                    t35Var.k(true);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        } else if (i == jq7.F4) {
            this.r0 = true;
            this.q0 = false;
            if (re6Var != null) {
                re6Var.O(true, false);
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
        t7 t7Var = this.N;
        if (t7Var != null) {
            t7Var.setIconColor(eve.u0(eve.dj, this.c));
            this.N.J(eve.u0(eve.A8, this.c));
            this.N.P(eve.u0(eve.z8, this.c), true);
            this.N.P(eve.u0(eve.y8, this.c), false);
        }
        if (this.b0 != null) {
            boolean z = eve.I.o() || pm.B(eve.u0(eve.X5, this.c)) < 0.721f;
            boolean z2 = this.o0;
            if (z) {
                if (z2) {
                    return;
                }
                this.o0 = true;
                this.b0.i(((qii) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    @Override // t02
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.O, false);
        ke keVar = this.h0;
        if (keVar != null && keVar.getVisibility() == 0 && keVar.getAlpha() > 0.0f) {
            float x = keVar.getX();
            float y = keVar.getY();
            float measuredWidth = x + keVar.getMeasuredWidth();
            float measuredHeight = (keVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = eve.u0(eve.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    il5 il5Var = this.c0;
                    ey9 ey9Var = il5Var != null ? (ey9) ((ll2) il5Var).b : null;
                    if (ey9Var != null && ey9Var.getParent() == keVar && ey9Var.getVisibility() == 0 && ey9Var.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, ey9Var, false);
                        } else if (this.S != null) {
                            float x2 = ey9Var.getX() + x;
                            float y2 = ey9Var.getY() + y;
                            float x3 = ey9Var.getX() + x + ey9Var.getWidth();
                            float y3 = ey9Var.getY() + y + ey9Var.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, ey9Var.getAlpha());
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

    public final void g0() {
        if (getMeasuredHeight() == 0 || this.c0 == null) {
            return;
        }
        int N0 = this.d.N0();
        pv pvVar = this.j0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pvVar.getLayoutParams();
        layoutParams.topMargin = N0;
        pvVar.setLayoutParams(layoutParams);
        ke keVar = this.h0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) keVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.L0;
        keVar.setLayoutParams(layoutParams2);
        a89 a89Var = this.k0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) a89Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        a89Var.setLayoutParams(layoutParams3);
        int i = this.K0;
        re6 re6Var = this.i0;
        re6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((ey9) ((ll2) this.c0).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = pm.M(10.0f) + this.L0;
            ((ey9) ((ll2) this.c0).b).setLayoutParams(layoutParams4);
        }
        re6Var.f();
        x0();
    }

    @Override // t02
    public int getButtonsHideOffset() {
        return pm.M(56.0f);
    }

    @Override // t02
    public int getCurrentItemTop() {
        pv pvVar = this.j0;
        if (pvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        k79 k79Var = (k79) pvVar.N(0);
        return pm.M(56.0f) + (k79Var != null ? Math.max((int) k79Var.a.getY(), 0) : 0);
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override // t02
    public int getSheetTopMoveDelta() {
        return pm.M(11.0f);
    }

    @Override // t02
    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        p20 p20Var = new p20(this, (byte) 3);
        arrayList.add(new hwe(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b5));
        int i = eve.u5;
        pv pvVar = this.j0;
        arrayList.add(new hwe(pvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        zja zjaVar = this.Q;
        arrayList.add(new hwe(zjaVar != null ? zjaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.d5));
        int i2 = eve.fj;
        ImageView imageView = this.M;
        arrayList.add(new hwe(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        int i3 = eve.gj;
        arrayList.add(new hwe(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        int i4 = eve.dj;
        t7 t7Var = this.N;
        arrayList.add(new hwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i4));
        arrayList.add(new hwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.bj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.cj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.hj));
        arrayList.add(new hwe(pvVar, 393216, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Wi));
        arrayList.add(new hwe(pvVar, 393216, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Zi));
        arrayList.add(new hwe(pvVar, 393248, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Vi));
        arrayList.add(new hwe(pvVar, 393248, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Yi));
        arrayList.add(new hwe(pvVar, 196608, new Class[]{ef6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (gwe) null, eve.zi));
        return arrayList;
    }

    public final boolean h0() {
        c02 c02Var = this.d.E2;
        return (c02Var == null || c02Var.getVisibility() == 8) ? false : true;
    }

    public final void i0(t35 t35Var) {
        PackageManager packageManager;
        this.b0 = t35Var;
        y32 y32Var = new y32(this, (byte) 4);
        nf3 nf3Var = t35Var.a;
        ix4 ix4Var = new ix4((Object) y32Var, (byte) 9);
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            hig higVar = new hig(ix4Var, (char) 0);
            Parcel R = fjhVar.R();
            aug.c(R, higVar);
            fjhVar.V(R, 42);
            if (eve.I.o() || pm.B(eve.u0(eve.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((qii) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                this.b0.g().j0();
                this.b0.g().k0();
                this.b0.g().i0();
                this.b0.l(new z32(this));
                t35 t35Var2 = this.b0;
                byte b = 5;
                y32 y32Var2 = new y32(this, b);
                nf3 nf3Var2 = t35Var2.a;
                ix4 ix4Var2 = new ix4((Object) y32Var2, (byte) 7);
                nf3Var2.getClass();
                try {
                    fjh fjhVar2 = (fjh) nf3Var2.b;
                    hig higVar2 = new hig(ix4Var2, (byte) 0, false);
                    Parcel R2 = fjhVar2.R();
                    aug.c(R2, higVar2);
                    fjhVar2.V(R2, 99);
                    t35 t35Var3 = this.b0;
                    e42 e42Var = new e42(this, (byte) 1);
                    nf3 nf3Var3 = t35Var3.a;
                    ix4 ix4Var3 = new ix4(e42Var, b);
                    nf3Var3.getClass();
                    try {
                        fjh fjhVar3 = (fjh) nf3Var3.b;
                        hig higVar3 = new hig(ix4Var3, (byte) 0);
                        Parcel R3 = fjhVar3.R();
                        aug.c(R3, higVar3);
                        fjhVar3.V(R3, 36);
                        this.b0.m(new nw1((byte) 10));
                        u0();
                        pm.i3(new y32(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = eve.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, eve.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.X = md6.M0(2131749189, null);
                                    alertDialog$Builder.j(md6.M0(2131751729, null), new z32(this));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        tag.k(e3);
                    }
                } catch (RemoteException e4) {
                    tag.k(e4);
                }
            }
        } catch (RemoteException e5) {
            tag.k(e5);
        }
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.h0);
        il5 il5Var = this.c0;
        arrayList.add(il5Var != null ? (ey9) ((ll2) il5Var).b : null);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(il5 il5Var) {
        if (this.c0 == null || getParentActivity() == null) {
            return;
        }
        try {
            ((ll2) il5Var).A();
            ((qii) a.j()).initializeMaps(a.b);
            ((ll2) this.c0).q(new e42(this, (byte) 0));
            this.A0 = true;
            if (this.B0) {
                ((ll2) this.c0).E();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // t02
    public final boolean k() {
        return true;
    }

    public final void k0(ku1 ku1Var, ave aveVar, int i) {
        gfc H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            f12 f12Var = this.d;
            if (b != 7) {
                f12Var.k2.y(true);
                dwb dwbVar = H.geo;
                w0(dwbVar.lat, dwbVar._long);
            } else if (this.I0 != null) {
                if (ku1Var != null && ku1Var.f8()) {
                    sk.I(getParentActivity(), ku1Var.a(), new d42(this, H, (byte) 0), aveVar);
                } else {
                    this.I0.d(H, this.J0, true, 0, 0L);
                    f12Var.V(true);
                }
            }
        }
    }

    @Override // t02
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(ave aveVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            sk.A(getParentActivity()).show();
            return;
        }
        if (this.C0 == null || this.b0 == null) {
            return;
        }
        int i = eve.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.M;
        fwe.s(imageView, i, aveVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.i0.L(null);
        this.G0 = false;
        c0(((qii) a.j()).newCameraUpdateLatLng(new ll5(this.C0.getLatitude(), this.C0.getLongitude())));
    }

    public final /* synthetic */ void m0(ku1 ku1Var, pec pecVar, ave aveVar, Long l) {
        if (ku1Var != null && ku1Var.f8()) {
            sk.I(getParentActivity(), ku1Var.a(), new eg((Object) this, (Object) pecVar, (Object) l, (byte) 23), aveVar);
            return;
        }
        this.I0.d(pecVar, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void n0(ku1 ku1Var, gfc gfcVar, ave aveVar) {
        byte b = 1;
        if (ku1Var != null && ku1Var.f8()) {
            sk.I(getParentActivity(), ku1Var.a(), new d42(this, gfcVar, b), aveVar);
        } else {
            this.I0.d(gfcVar, this.J0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void o0(ku1 ku1Var, ave aveVar, int i) {
        k42 k42Var;
        ku1 ku1Var2;
        ave aveVar2;
        gfc gfcVar;
        gfc gfcVar2;
        re6 re6Var = this.i0;
        f12 f12Var = this.d;
        byte b = 1;
        byte b2 = this.J0;
        if (b2 == 7) {
            if (i == 1 && (gfcVar2 = re6Var.Y) != null) {
                this.I0.d(gfcVar2, b2, true, 0, 0L);
                f12Var.V(true);
                return;
            } else if (i == 2 && (gfcVar = re6Var.Z) != null) {
                this.I0.d(gfcVar, b2, true, 0, 0L);
                f12Var.V(true);
                return;
            } else {
                k42Var = this;
                ku1Var2 = ku1Var;
                aveVar2 = aveVar;
            }
        } else {
            if (i == 1) {
                if (this.I0 == null || this.D0 == null) {
                    if (this.r0) {
                        sk.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    pec pecVar = new pec();
                    fwb fwbVar = new fwb();
                    pecVar.geo = fwbVar;
                    fwbVar.lat = pm.c0(this.D0.getLatitude());
                    pecVar.geo._long = pm.c0(this.D0.getLongitude());
                    sk.X(f12Var.Q2, f12Var.k0(), f12Var.e0() + 1, new mv0((Object) this, (Object) ku1Var, (Object) pecVar, (Object) aveVar, (byte) 4));
                    return;
                }
            }
            k42Var = this;
            ku1Var2 = ku1Var;
            aveVar2 = aveVar;
            if (i == 2 && b2 == 1) {
                df6 locationController = k42Var.getLocationController();
                long j = k42Var.t0;
                if (locationController.i(j)) {
                    k42Var.getLocationController().k(j);
                    f12Var.V(true);
                    return;
                } else if (k42Var.C0 == null && k42Var.r0) {
                    sk.A(k42Var.getParentActivity()).show();
                    return;
                } else {
                    if (k42Var.I0 == null || k42Var.getParentActivity() == null || k42Var.C0 == null) {
                        return;
                    }
                    sk.B(k42Var.getParentActivity(), false, pth.D(j) ? f12Var.n1.getMessagesController().b2(Long.valueOf(j)) : null, new vf1(k42Var, b), k42Var.c).show();
                    return;
                }
            }
        }
        Object I = re6Var.I(i);
        if (I instanceof gfc) {
            sk.X(f12Var.Q2, f12Var.k0(), f12Var.e0() + 1, new mv0((Object) k42Var, (Object) ku1Var2, I, (Object) aveVar2, (byte) 5));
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
        f12 f12Var = this.d;
        if (f12Var == null || f12Var.n1 == null) {
            return;
        }
        v0(location);
        re6 re6Var = this.i0;
        if (re6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
            re6Var.L(this.D0);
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

    @Override // t02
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
        re6 re6Var = this.i0;
        f12 f12Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!f12Var.S0 || f12Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.q0 = true;
            if (re6Var != null) {
                re6Var.O(this.r0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !f12Var.S0 || f12Var.B4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.q0 = true;
        if (re6Var != null) {
            re6Var.O(this.r0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, jq7.o3);
    }

    public final void s0() {
        SurfaceView surfaceView;
        il5 il5Var;
        if (this.S == null || this.c0 == null || this.U) {
            return;
        }
        TextureView textureView = this.T;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (il5Var = this.c0) != null)) {
            ey9 ey9Var = (ey9) ((ll2) il5Var).b;
            TextureView textureView2 = (TextureView) gm6.b(ey9Var, TextureView.class);
            this.T = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) gm6.b(ey9Var, SurfaceView.class) : null;
            gm6 gm6Var = this.S;
            if (gm6Var.d != surfaceView2) {
                gm6Var.d = surfaceView2;
                gm6Var.c();
            }
            TextureView textureView3 = this.T;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof j42)) {
                    this.T.setSurfaceTextureListener(new j42(this, surfaceTextureListener));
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
            if (surfaceTextureListener2 instanceof j42) {
                return;
            }
            this.T.setSurfaceTextureListener(new j42(this, surfaceTextureListener2));
        }
    }

    public void setDelegate(i42 i42Var) {
        this.I0 = i42Var;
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
        ke keVar;
        pv pvVar;
        int i;
        int M;
        t35 t35Var;
        ll5 ll5Var;
        if (this.c0 == null || (keVar = this.h0) == null || (pvVar = this.j0) == null) {
            return;
        }
        byte b = 0;
        z89 N = pvVar.N(0);
        int top = N != null ? N.a.getTop() + pvVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((ey9) ((ll2) this.c0).b).getVisibility() == 0) {
                ((ey9) ((ll2) this.c0).b).setVisibility(4);
                keVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((ey9) ((ll2) this.c0).b).getVisibility() == 4) {
            ((ey9) ((ll2) this.c0).b).setVisibility(0);
            keVar.setVisibility(0);
            z0();
        }
        float f = top;
        if (this.O0 < 1.0f) {
            int[] iArr = this.P0;
            getLocationInWindow(iArr);
            f = Math.min(top, pm.Y1(this.O0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, N.a.getTop()) + pvVar.getTop()) - max;
        int min = (Math.min(this.N0, pvVar.getMeasuredHeight()) + pvVar.getTop()) - max;
        this.Q0 = pm.M(32.0f) + max2;
        this.R0 = min;
        this.S0 = Math.max(0, this.L0 - (getMeasuredHeight() - max));
        float f2 = max;
        keVar.setTranslationY(f2);
        keVar.invalidate();
        this.N.setTranslationY(max2);
        this.M.setTranslationY(-Math.max(0, this.L0 - min));
        int top2 = pvVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((pvVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.b1) {
            this.b1 = ceil;
            pm.h3(new y32(this, b));
        }
        float A = tm6.A(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = A - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.T == null && !this.U && this.c0 != null) {
            SurfaceView surfaceView = this.a1;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.a1 = (SurfaceView) gm6.b((ey9) ((ll2) this.c0).b, SurfaceView.class);
            }
            if (this.a1 != null) {
                i = Math.max(0, (int) Math.ceil(((pm.M(12.0f) * this.O0) + f2) - f4));
                if (i != this.Z0) {
                    this.Z0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((ey9) ((ll2) this.c0).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((ey9) ((ll2) this.c0).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((ey9) ((ll2) this.c0).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (A - f2)) - pm.M(48.0f);
                if (M != this.E0) {
                    this.E0 = M;
                    this.m0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((ey9) ((ll2) this.c0).b).getMeasuredHeight() > 0 ? ((ey9) ((ll2) this.c0).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                t35Var = this.b0;
                if (t35Var == null) {
                    int i4 = this.c1;
                    if (i3 == i4 && max4 == this.d1) {
                        return;
                    }
                    if (i4 < 0) {
                        ll5Var = getMapTarget();
                    } else if (ceil2 == this.W0 || this.X0) {
                        ll5Var = null;
                    } else {
                        t35Var.d();
                        ll5Var = (ll5) this.b0.d().b;
                    }
                    this.W0 = ceil2;
                    this.c1 = i3;
                    this.d1 = max4;
                    this.b0.n(0, pm.M(6.0f) + i3, 0, pm.M(6.0f) + max4);
                    if (ll5Var != null) {
                        this.b0.h(((qii) a.j()).newCameraUpdateLatLng(ll5Var));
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
        ((ey9) ((ll2) this.c0).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (A - f2)) - pm.M(48.0f);
        if (M != this.E0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        t35Var = this.b0;
        if (t35Var == null) {
        }
    }

    public final void u0() {
        k42 k42Var;
        f12 f12Var = this.d;
        if (!f12Var.S0) {
            Location lastLocation = getLastLocation();
            this.C0 = lastLocation;
            v0(lastLocation);
            return;
        }
        byte b = 2;
        if (f12Var.C4 != null) {
            pm.h3(new y32(this, b));
            return;
        }
        if (this.r0) {
            pm.h3(new y32(this, (byte) 8));
            return;
        }
        File file = f12Var.B4;
        boolean z = f12Var.A4;
        if (file != null) {
            if (!z) {
                k42Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    pm.h3(new nx1(k42Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = k42Var.getLastLocation();
                k42Var.C0 = lastLocation2;
                k42Var.v0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        pm.h3(new rha(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        k42Var = this;
        Location lastLocation22 = k42Var.getLastLocation();
        k42Var.C0 = lastLocation22;
        k42Var.v0(lastLocation22);
    }

    @Override // xue
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        zja zjaVar = this.Q;
        if (zjaVar != null) {
            try {
                if (zjaVar.getSearchField() != null) {
                    zjaVar.getSearchField().setCursorColor(eve.u0(eve.d5, this.c));
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            t35 t35Var = this.b0;
            re6 re6Var = this.i0;
            if (t35Var == null) {
                re6Var.M(location2);
                return;
            }
            ll5 ll5Var = new ll5(location.getLatitude(), location.getLongitude());
            if (re6Var != null) {
                re6Var.M(this.C0);
            }
            if (this.G0) {
                return;
            }
            this.D0 = new Location(location);
            if (this.H0) {
                c0(((qii) a.j()).newCameraUpdateLatLng(ll5Var));
                return;
            }
            this.H0 = true;
            this.b0.h(((qii) a.j()).newCameraUpdateLatLngZoom(ll5Var, this.b0.e() - 4.0f));
        }
    }

    @Override // t02
    public final void w() {
        jq7.e().n(this, jq7.E4);
        jq7.e().n(this, jq7.F4);
        this.R = true;
        ke keVar = this.h0;
        if (keVar != null) {
            keVar.invalidate();
        }
        gm6 gm6Var = this.S;
        if (gm6Var != null) {
            gm6Var.i = true;
            gm6Var.g = false;
            gm6Var.f();
            gm6Var.d = null;
            gm6Var.e = null;
            gm6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof j42)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((j42) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            t35 t35Var = this.b0;
            if (t35Var != null) {
                t35Var.k(false);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        il5 il5Var = this.c0;
        f12 f12Var = this.d;
        if (il5Var != null) {
            ((ey9) ((ll2) il5Var).b).setTranslationY((-f12Var.b.getHeight()) * 3);
        }
        try {
            il5 il5Var2 = this.c0;
            if (il5Var2 != null) {
                ((ll2) il5Var2).D();
            }
        } catch (Exception unused) {
        }
        try {
            il5 il5Var3 = this.c0;
            if (il5Var3 != null) {
                ((ll2) il5Var3).B();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        re6 re6Var = this.i0;
        if (re6Var != null) {
            re6Var.F();
        }
        h42 h42Var = this.l0;
        if (h42Var != null) {
            h42Var.F();
        }
        f12Var.k2.y(true);
        f12Var.k2.E().removeView(this.Q);
    }

    public final void w0(double d, double d2) {
        dl5 newCameraUpdateLatLngZoom;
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
            ll5 ll5Var = new ll5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((qii) a.j()).newCameraUpdateLatLngZoom(ll5Var, this.b0.f());
            } else {
                newCameraUpdateLatLngZoom = ((qii) a.j()).newCameraUpdateLatLngZoom(ll5Var, this.b0.e() - 4.0f);
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            re6 re6Var = this.i0;
            if (d == 0.0d || d2 == 0.0d) {
                re6Var.M(this.C0);
            } else {
                re6Var.L(this.D0);
            }
            re6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.G0 = true;
        }
    }

    @Override // t02
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        ke keVar;
        if (this.c0 == null || (keVar = this.h0) == null) {
            return;
        }
        pv pvVar = this.j0;
        z89 N = pvVar.N(0);
        if (N != null) {
            N.a.getTop();
        } else {
            keVar.getMeasuredHeight();
        }
        int i = this.M0;
        if (i < 0) {
            int M = pm.M(66.0f);
            byte b = this.J0;
            i = (b == 1 || b == 7 || b == 8) ? pm.M(66.0f) + M : M;
        }
        int measuredHeight = (pvVar.getMeasuredHeight() - getBottomInset()) - i;
        this.N0 = measuredHeight;
        if (N != null) {
            int bottom = measuredHeight - N.a.getBottom();
            int childCount = pvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = pvVar.getChildAt(i2);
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
        a89 a89Var = this.k0;
        if (!z2) {
            a89Var.setEmptyView(linearLayout);
        } else {
            a89Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        il5 il5Var;
        ke keVar;
        gm6 gm6Var = this.S;
        if (gm6Var == null || (il5Var = this.c0) == null) {
            return;
        }
        ey9 ey9Var = (ey9) ((ll2) il5Var).b;
        boolean z = this.T == null && !this.U && this.V && this.B0 && !this.R && (keVar = this.h0) != null && n15.f().a && keVar.getVisibility() == 0 && ey9Var.getParent() != null && ey9Var.getVisibility() == 0;
        if (gm6Var.g != z) {
            gm6Var.g = z;
            if (z) {
                gm6Var.c();
            } else {
                gm6Var.f();
            }
        }
    }
}
