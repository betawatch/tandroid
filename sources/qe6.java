// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qe6 extends e implements fq7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public bp2 F0;
    public s35 G0;
    public boolean H;
    public boolean H0;
    public t35 I;
    public bl5 I0;
    public dl5 J;
    public be6 J0;
    public il5 K;
    public zkb K0;
    public dl5 L;
    public zkb L0;
    public boolean M;
    public n57 M0;
    public float N;
    public boolean N0;
    public cu3 O;
    public boolean O0;
    public double P;
    public me6 P0;
    public boolean Q;
    public final byte Q0;
    public ry8 R;
    public int R0;
    public c6 S;
    public ke6 S0;
    public ie6 T;
    public ce6 T0;
    public pv U;
    public je6 U0;
    public a89 V;
    public u85 V0;
    public h42 W;
    public m8c W0;
    public View X;
    public boolean X0;
    public h66 Y;
    public boolean Y0;
    public zja Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public zm0 c0;
    public zja d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public gm6 h0;
    public final RectF i0;
    public final Paint j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public TextView n;
    public boolean n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public zja r;
    public final ArrayList r0;
    public yh5 s;
    public final xj6 s0;
    public long t0;
    public boolean u0;
    public AnimatorSet v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public qe6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.d0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Paint();
        this.m0 = true;
        this.n0 = false;
        this.o0 = true;
        this.q0 = true;
        this.r0 = new ArrayList();
        this.s0 = new xj6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (pm.q.x - a.getCurrentActionBarHeight()) - pm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        pm.b0();
    }

    public static ll5 H0(ll5 ll5Var, double d, double d2) {
        double d3 = ll5Var.a;
        return new ll5(d3 + Math.toDegrees(d / 6366198.0d), ll5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View t0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View t0 = t0(viewGroup.getChildAt(i), cls);
            if (t0 != null) {
                return t0;
            }
        }
        return null;
    }

    public final boolean A0() {
        return (getResourceProvider() == null && eve.I.o()) || pm.B(getThemedColor(eve.X5)) < 0.721f;
    }

    public final /* synthetic */ void B0(int i) {
        float e;
        float f;
        gfc H = this.W.H(i);
        if (H == null || H.icon == null || this.I == null) {
            return;
        }
        this.N0 = true;
        this.simpleActionBar.y(true);
        boolean equals = "pin".equals(H.icon);
        t35 t35Var = this.I;
        if (equals) {
            e = t35Var.e();
            f = 4.0f;
        } else {
            e = t35Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        t35 t35Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        dwb dwbVar = H.geo;
        t35Var2.b(((qii) j).newCameraUpdateLatLngZoom(new ll5(dwbVar.lat, dwbVar._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        ce6 ce6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (ce6Var = this.T0) == null) {
            return;
        }
        pm.i3(ce6Var, 5000L);
    }

    public final /* synthetic */ void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, w8d w8dVar, boolean z) {
        a9c a9cVar;
        fec fecVar;
        if (!z) {
            Q0(i, 0, w8dVar);
            return;
        }
        cf6 h = getLocationController().h(this.p0);
        if (h != null) {
            d9e d9eVar = new d9e();
            d9eVar.peer = getMessagesController().n1(h.a);
            d9eVar.id = h.b;
            j1c j1cVar = new j1c();
            j1cVar.stopped = false;
            h0c h0cVar = new h0c();
            Location location = df6.f(this.currentAccount).s;
            h0cVar.lat = pm.c0(location.getLatitude());
            h0cVar._long = pm.c0(location.getLongitude());
            int accuracy = (int) location.getAccuracy();
            h0cVar.accuracy_radius = accuracy;
            if (accuracy != 0) {
                h0cVar.flags |= 1;
            }
            j1cVar.geo_point = h0cVar;
            int i2 = h.g;
            int i3 = h.f;
            if (i2 != i3) {
                j1cVar.proximity_notification_radius = i3;
                j1cVar.flags |= 8;
            }
            j1cVar.heading = df6.e(location);
            int i4 = j1cVar.flags;
            j1cVar.flags = i4 | 4;
            int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i6 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : h.d + i;
            h.d = i6;
            j1cVar.period = i6;
            if (i != Integer.MAX_VALUE) {
                i5 = h.c + i;
            }
            h.c = i5;
            j1cVar.flags = i4 | 6;
            d9eVar.media = j1cVar;
            n57 n57Var = h.h;
            if (n57Var != null && (a9cVar = n57Var.k) != null && (fecVar = a9cVar.media) != null) {
                fecVar.period = i6;
                getMessagesStorage().x1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(d9eVar, null);
            jq7.e().k(jq7.M4, new Object[0]);
        }
    }

    public final /* synthetic */ void F0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void G0() {
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = rd7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (pth.D(this.p0)) {
            this.s.v(md6.a0("ProximityTooltioUser", null, 2131746143, hif.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(md6.M0(2131746144, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        il5 il5Var = this.K;
        if (il5Var == null || (gLSurfaceView = (GLSurfaceView) ((ll2) il5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new y06(this, gLSurfaceView, (byte) 25));
        return true;
    }

    public final void J0(le6 le6Var) {
        double d;
        double d2;
        a9c a9cVar;
        if (le6Var == null || (a9cVar = le6Var.b) == null) {
            n57 n57Var = this.M0;
            if (n57Var != null) {
                dwb dwbVar = n57Var.k.media.geo;
                d = dwbVar.lat;
                d2 = dwbVar._long;
            } else {
                dwb dwbVar2 = this.K0.geo_point;
                d = dwbVar2.lat;
                d2 = dwbVar2._long;
            }
        } else {
            dwb dwbVar3 = a9cVar.media.geo;
            d = dwbVar3.lat;
            d2 = dwbVar3._long;
        }
        boolean z = i21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || r0() || getParentActivity() == null || this.C0 == null || !m0()) {
            return;
        }
        final w8d b2 = pth.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(sk.B(getParentActivity(), z, b2, new ag7() { // from class: ee6
            @Override // ag7
            public final void a(int i) {
                boolean z2 = z;
                qe6.this.E0(i, b2, z2);
            }
        }, null));
    }

    public final void L0() {
        SurfaceView surfaceView;
        if (this.h0 == null || this.K == null) {
            return;
        }
        TextureView textureView = this.g0;
        if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.h0.d) == null || !surfaceView.isAttachedToWindow())) {
            ey9 ey9Var = (ey9) ((ll2) this.K).b;
            TextureView textureView2 = (TextureView) t0(ey9Var, TextureView.class);
            this.g0 = textureView2;
            gm6 gm6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) t0(ey9Var, SurfaceView.class) : null;
            if (gm6Var.d != surfaceView2) {
                gm6Var.d = surfaceView2;
                gm6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof ne6)) {
                    this.g0.setSurfaceTextureListener(new ne6(this, surfaceTextureListener));
                }
            }
            X0();
        }
        TextureView textureView4 = this.g0;
        if (textureView4 == null) {
            this.h0.c();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof ne6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new ne6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        le6 le6Var = (le6) this.s0.f(getUserConfig().e());
        cf6 h = getLocationController().h(this.p0);
        if (le6Var != null && h != null && le6Var.b.id == h.b) {
            ll5 ll5Var = new ll5(location.getLatitude(), location.getLongitude());
            le6Var.e.b(ll5Var);
            s35 s35Var = le6Var.f;
            if (s35Var != null) {
                s35Var.b(ll5Var);
            }
            if (this.t0 == le6Var.a) {
                this.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(le6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            ll5 ll5Var2 = new ll5(location.getLatitude(), location.getLongitude());
            ie6 ie6Var = this.T;
            if (ie6Var != null) {
                ie6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ll5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ll5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        ry8 ry8Var = this.R;
        if (ry8Var != null) {
            ry8Var.c(true);
        }
        cu3 cu3Var = this.O;
        if (cu3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            kh2 kh2Var = (kh2) cu3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            kh2Var.getClass();
            try {
                qzh qzhVar = (qzh) kh2Var.a;
                Parcel R = qzhVar.R();
                aug.b(R, latLng);
                qzhVar.V(R, 3);
            } catch (RemoteException e) {
                tag.k(e);
                return;
            }
        }
        bp2 bp2Var = this.F0;
        if (bp2Var != null) {
            bp2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        zm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(n3h.m(getResourceProvider()));
        c.s(pm.M(23.0f));
        c.r(pm.M(6.0f));
        view.setBackground(c);
        bai.a(view);
    }

    public final void O0(n57 n57Var) {
        this.M0 = n57Var;
        this.p0 = n57.E0(n57Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(le6 le6Var) {
        if (le6Var.h == null) {
            w8d w8dVar = le6Var.c;
            jlb jlbVar = le6Var.d;
            if (w8dVar == null && jlbVar == 0) {
                return;
            }
            md0 md0Var = new md0((ave) null);
            if (w8dVar != null) {
                md0Var.p(w8dVar);
            } else {
                md0Var.o(jlbVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new ju3(this, le6Var, (byte) 24);
            imageReceiver.H();
            if (w8dVar == null) {
                w8dVar = jlbVar;
            }
            imageReceiver.S(w8dVar, md0Var, null);
            le6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, w8d w8dVar) {
        qec qecVar = new qec();
        fwb fwbVar = new fwb();
        qecVar.geo = fwbVar;
        fwbVar.lat = pm.c0(this.C0.getLatitude());
        qecVar.geo._long = pm.c0(this.C0.getLongitude());
        qecVar.heading = df6.e(this.C0);
        int i3 = qecVar.flags;
        qecVar.period = i;
        qecVar.proximity_notification_radius = i2;
        qecVar.flags = i3 | 9;
        this.P0.d(qecVar, this.Q0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.R.P = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        ry8 ry8Var = this.R;
        if (ry8Var != null) {
            ry8Var.a();
        }
        z0().k(0L, 24, Integer.valueOf(i2), w8dVar, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(q33.h).setDuration(420L).withEndAction(new xhf(this, z, (byte) 25)).start();
            } else {
                textView.setVisibility(z ? 0 : 8);
                this.b.setAlpha(z ? 1.0f : 0.0f);
                this.b.setScaleX(z ? 1.0f : 0.7f);
                this.b.setScaleY(z ? 1.0f : 0.7f);
            }
        }
    }

    public final void S0() {
        if (this.I == null || !this.B0) {
            return;
        }
        bp2 bp2Var = this.F0;
        if (bp2Var == null) {
            try {
                SensorManager sensorManager = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                if (sensorManager == null) {
                    return;
                }
                if (sensorManager.getDefaultSensor(11) == null) {
                    if (sensorManager.getDefaultSensor(2) == null) {
                        return;
                    }
                    if (sensorManager.getDefaultSensor(1) == null) {
                        return;
                    }
                }
                bp2Var = new bp2(new be6(this, (byte) 3));
                this.F0 = bp2Var;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        bp2Var.a(this.C0);
        bp2 bp2Var2 = this.F0;
        if (bp2Var2.f) {
            return;
        }
        try {
            if (bp2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                bp2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                bp2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    bp2Var2.d = bp2Var2.b.getDefaultSensor(1);
                    bp2Var2.e = bp2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = bp2Var2.c;
            if (sensor != null) {
                bp2Var2.b.registerListener(bp2Var2, sensor, 1);
            } else {
                Sensor sensor2 = bp2Var2.d;
                if (sensor2 == null || bp2Var2.e == null) {
                    return;
                }
                bp2Var2.b.registerListener(bp2Var2, sensor2, 1);
                bp2Var2.b.registerListener(bp2Var2, bp2Var2.e, 1);
            }
            bp2Var2.f = true;
            bp2Var2.L = 0L;
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            bl5 onCreateLocationRequest = ((qg2) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((p35) onCreateLocationRequest).c();
            ((p35) this.I0).b();
            ((p35) this.I0).a();
            this.J0 = new be6(this, (byte) 2);
        }
        try {
            ((qg2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void U0() {
        bp2 bp2Var = this.F0;
        if (bp2Var == null || !bp2Var.f) {
            return;
        }
        bp2Var.f = false;
        bp2Var.x = false;
        try {
            bp2Var.b.unregisterListener(bp2Var);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        z89 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -pm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            il5 il5Var = this.K;
            if (i2 <= 0) {
                if (((ey9) ((ll2) il5Var).b).getVisibility() == 0) {
                    ((ey9) ((ll2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((ey9) ((ll2) il5Var).b).getVisibility() == 4) {
                ((ey9) ((ll2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((ey9) ((ll2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((tm6.B(53.0f, i2 - this.k0, pm.M(46.0f) + wh0.h(this.mSystemInsets.b)) - pm.M(7.0f)) / pm.M(48.0f));
                FrameLayout frameLayout2 = this.a0;
                frameLayout2.setAlpha(l);
                frameLayout2.setVisibility(l > 0.0f ? 0 : 4);
                FrameLayout frameLayout3 = this.b0;
                frameLayout3.setAlpha(l);
                frameLayout3.setVisibility(l > 0.0f ? 0 : 4);
                X0();
            }
            View view = this.X;
            if (view != null) {
                int M = ((i2 / 2) + (i3 - pm.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((ey9) ((ll2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            t35 t35Var = this.I;
            if (t35Var != null) {
                t35Var.n(pm.M(70.0f), 0, pm.M(70.0f), w0());
            }
            ((ey9) ((ll2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        a89 a89Var = this.V;
        if (!z) {
            a89Var.setEmptyView(this.e);
            return;
        }
        a89Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        il5 il5Var;
        c6 c6Var;
        gm6 gm6Var = this.h0;
        if (gm6Var == null || (il5Var = this.K) == null) {
            return;
        }
        ey9 ey9Var = (ey9) ((ll2) il5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (c6Var = this.S) != null && c6Var.getVisibility() == 0 && ey9Var.getParent() != null && ey9Var.getVisibility() == 0;
        if (gm6Var.g != z) {
            gm6Var.g = z;
            if (z) {
                gm6Var.c();
            } else {
                gm6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        bp2 bp2Var = this.F0;
        boolean z2 = bp2Var != null && bp2Var.K;
        try {
            s35 s35Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (s35Var == null) {
                ya3 ya3Var = (ya3) ((qii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((en6) ya3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                en6 en6Var = (en6) ya3Var.b;
                en6Var.r = true;
                en6Var.e = 0.5f;
                en6Var.f = 0.5f;
                en6Var.d = g3h.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(ya3Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                dn6 dn6Var = s35Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                dn6Var.getClass();
                try {
                    pui puiVar = (pui) dn6Var.a;
                    Parcel R = puiVar.R();
                    aug.b(R, latLng);
                    puiVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new kp2(e);
                }
            }
            s35 s35Var2 = this.G0;
            if (s35Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    s35Var2.a.a(g3h.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void Z0() {
        fec fecVar;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.u0) {
            R0(false, true);
            u0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            a9c a9cVar = ((le6) arrayList.get(i3)).b;
            if (a9cVar != null && (fecVar = a9cVar.media) != null && ((i = fecVar.period) == Integer.MAX_VALUE || a9cVar.date + i > currentTime)) {
                i2++;
            }
        }
        boolean z = this.s0.f(getUserConfig().e()) != null;
        if (this.C0 != null && !z) {
            i2++;
        }
        R0(i2 >= 2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.h5));
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.V6));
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
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.pj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0838, code lost:
    
        if (r31.K0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x083a, code lost:
    
        r0 = r31.K0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x083c, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x083e, code lost:
    
        r31.T.S = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0843, code lost:
    
        r0 = r31.M0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0845, code lost:
    
        if (r0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0847, code lost:
    
        r3 = r31.T;
        r3.R = r0;
        r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0834, code lost:
    
        if (r0.Q3() != false) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x076d  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        n57 n57Var;
        n57 n57Var2;
        a9c a9cVar;
        fec fecVar;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        ie6 ie6Var = this.T;
        if (ie6Var != null) {
            ie6Var.F();
        }
        h42 h42Var = this.W;
        if (h42Var != null) {
            h42Var.F();
        }
        if (this.K0 != null) {
            Location location = new Location("network");
            this.D0 = location;
            location.setLatitude(this.K0.geo_point.lat);
            this.D0.setLongitude(this.K0.geo_point._long);
        } else if (this.M0 != null) {
            Location location2 = new Location("network");
            this.D0 = location2;
            location2.setLatitude(this.M0.k.media.geo.lat);
            this.D0.setLongitude(this.M0.k.media.geo._long);
        }
        final byte b2 = 1;
        this.n0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 6));
        yja E = this.simpleActionBar.E();
        zja a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, md6.M0(2131748296, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, md6.M0(2131745477, null));
        this.d.e(4, R.drawable.msg_hybrid, md6.M0(2131748917, null));
        this.d.setContentDescription(md6.M0(2131754834, null));
        zkb zkbVar = this.K0;
        byte b5 = this.Q0;
        if (zkbVar != null) {
            this.simpleActionBar.setTitle(md6.M0(2131752144, null));
        } else {
            n57 n57Var3 = this.M0;
            if (n57Var3 == null) {
                this.simpleActionBar.setTitle(md6.M0(2131744979, null));
                if (b5 != 4) {
                    zja a2 = E.a(0, R.drawable.outline_header_search);
                    a2.O();
                    a2.H0 = new m30(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(md6.M0(2131745365, null));
                    this.r.setContentDescription(md6.M0(2131745365, null));
                }
            } else if (n57Var3.Q3()) {
                this.simpleActionBar.setTitle(md6.M0(2131753919, null));
                zja a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, md6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(md6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(md6.M0(2131744927, null));
                    }
                }
                if (b5 != 3) {
                    zja a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, md6.M0(2131747328, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, md6.M0(2131745135, null));
                    }
                    this.Z.setContentDescription(md6.M0(2131754834, null));
                }
            }
        }
        FrameLayout oe6Var = new oe6(this, context);
        this.fragmentView = oe6Var;
        int i3 = eve.b5;
        fwe.h(i3, getResourceProvider(), oe6Var);
        this.k0 = pm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        c6 c6Var = new c6(context, (byte) 23);
        this.S = c6Var;
        c6Var.setBackgroundDrawable(new ub1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, f2i.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = f2i.e(-1, -2, 83);
        e.bottomMargin = pm.M(1.0f) + pm.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            fwe.X(textView, eve.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(17);
            textView.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, f2i.e(-2, 58, 1));
            textView.setText(md6.M0(2131747327, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
                public final /* synthetic */ qe6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z;
                    t35 t35Var;
                    byte b6 = b3;
                    byte b7 = 3;
                    byte b8 = 4;
                    qe6 qe6Var = this.b;
                    switch (b6) {
                        case 0:
                            qe6Var.t0 = -1L;
                            qe6Var.N0 = true;
                            if (qe6Var.u0()) {
                                qe6Var.u0 = true;
                                qe6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (qe6Var.getParentActivity() != null && qe6Var.C0 != null && qe6Var.m0() && qe6Var.I != null) {
                                yh5 yh5Var = qe6Var.s;
                                if (yh5Var != null) {
                                    yh5Var.f(true);
                                }
                                rd7.g1().edit().putInt("proximityhint", 3).commit();
                                cf6 h = qe6Var.getLocationController().h(qe6Var.p0);
                                if (qe6Var.y) {
                                    qe6Var.x[0].d(true, 1);
                                }
                                if (h != null && h.f > 0) {
                                    qe6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    cu3 cu3Var = qe6Var.O;
                                    if (cu3Var != null) {
                                        cu3Var.K();
                                        qe6Var.O = null;
                                    }
                                    qe6Var.y = true;
                                    qe6Var.z0().k(0L, 25, 0, null, new ce6(qe6Var, b7), new y06(qe6Var, h, (byte) 26));
                                    break;
                                } else {
                                    cu3 cu3Var2 = qe6Var.O;
                                    byte b9 = 6;
                                    if (cu3Var2 == null) {
                                        qe6Var.n0(500);
                                    } else {
                                        kh2 kh2Var = (kh2) cu3Var2.b;
                                        kh2Var.getClass();
                                        try {
                                            qzh qzhVar = (qzh) kh2Var.a;
                                            Parcel Q = qzhVar.Q(qzhVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            qe6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            tag.k(e2);
                                            return;
                                        }
                                    }
                                    w8d b22 = pth.D(qe6Var.p0) ? qe6Var.getMessagesController().b2(Long.valueOf(qe6Var.p0)) : null;
                                    Activity parentActivity = qe6Var.getParentActivity();
                                    be6 be6Var = new be6(qe6Var, b9);
                                    ju3 ju3Var = new ju3(qe6Var, b22, (byte) 25);
                                    ce6 ce6Var = new ce6(qe6Var, b8);
                                    ry8 ry8Var = new ry8(parentActivity);
                                    ry8Var.a = null;
                                    ry8Var.d = -1;
                                    ry8Var.e = false;
                                    ry8Var.f = false;
                                    ry8Var.h = null;
                                    ry8Var.n = new Rect();
                                    ry8Var.x = true;
                                    ry8Var.J = q33.h;
                                    ry8Var.setWillNotDraw(false);
                                    ry8Var.U = ce6Var;
                                    ry8Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    fwe.x(ry8Var, mutate, eve.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    ry8Var.y = i4;
                                    eg8 eg8Var = new eg8(ry8Var.getContext(), (byte) 6);
                                    ry8Var.w = eg8Var;
                                    eg8Var.setBackgroundDrawable(mutate);
                                    eg8Var.setPadding(i4, (pm.M(8.0f) + rect.top) - 1, i4, 0);
                                    eg8Var.setVisibility(4);
                                    ry8Var.addView(eg8Var, 0, f2i.e(-1, -2, 80));
                                    md6.l();
                                    ry8Var.S = md6.g0.booleanValue();
                                    ry8Var.Q = b22;
                                    ry8Var.M = be6Var;
                                    gt7 gt7Var = new gt7(parentActivity, null);
                                    ry8Var.K = gt7Var;
                                    gt7Var.setTextOffset(pm.M(10.0f));
                                    gt7Var.setItemCount(5);
                                    gt7 gt7Var2 = new gt7(parentActivity, null);
                                    ry8Var.L = gt7Var2;
                                    gt7Var2.setItemCount(5);
                                    gt7Var2.setTextOffset(-pm.M(10.0f));
                                    dk dkVar = new dk(ry8Var, parentActivity);
                                    ry8Var.T = dkVar;
                                    dkVar.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    dkVar.addView(frameLayout2, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(md6.M0(2131748362, null));
                                    vd4.x(textView2, eve.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new a42((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    dkVar.addView(linearLayout, f2i.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    ry8Var.O = textView3;
                                    k27 k27Var = new k27(parentActivity, (byte) 4);
                                    ry8Var.N = k27Var;
                                    linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                                    gt7Var.setFormatter(new py8(ry8Var, (byte) 0));
                                    gt7Var.setMinValue(0);
                                    gt7Var.setMaxValue(10);
                                    gt7Var.setWrapSelectorWheel(false);
                                    gt7Var.setTextOffset(pm.M(20.0f));
                                    py8 py8Var = new py8(ry8Var, (byte) 1);
                                    gt7Var.setOnValueChangedListener(py8Var);
                                    gt7Var2.setMinValue(0);
                                    gt7Var2.setMaxValue(10);
                                    gt7Var2.setWrapSelectorWheel(false);
                                    gt7Var2.setTextOffset(-pm.M(20.0f));
                                    linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                    gt7Var2.setFormatter(new py8(ry8Var, (byte) 2));
                                    gt7Var2.setOnValueChangedListener(py8Var);
                                    gt7Var.setValue(0);
                                    gt7Var2.setValue(6);
                                    dkVar.addView(frameLayout3, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    k27Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    k27Var.setGravity(17);
                                    fwe.X(k27Var, eve.Bi, null);
                                    k27Var.setTextSize(1, 14.0f);
                                    k27Var.setMaxLines(2);
                                    k27Var.setTypeface(pm.o());
                                    k27Var.setBackgroundDrawable(wue.f(eve.xi, 4.0f));
                                    frameLayout3.addView(k27Var, f2i.c(48.0f, -1));
                                    k27Var.setOnClickListener(new pr8(ry8Var, ju3Var, (byte) 1));
                                    textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    fwe.X(textView3, eve.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, f2i.c(48.0f, -1));
                                    eg8Var.addView(dkVar, f2i.e(-1, -2, 51));
                                    qe6Var.R = ry8Var;
                                    ((FrameLayout) qe6Var.fragmentView).addView(ry8Var, f2i.c(-1.0f, -1));
                                    ry8 ry8Var2 = qe6Var.R;
                                    ry8Var2.r = false;
                                    AnimatorSet animatorSet = ry8Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        ry8Var2.s = null;
                                    }
                                    eg8 eg8Var2 = ry8Var2.w;
                                    Point point = pm.q;
                                    eg8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ry8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (ry8Var2.r) {
                                        z = true;
                                    } else {
                                        eg8Var2.setVisibility(0);
                                        if (ry8Var2.x) {
                                            ry8Var2.setLayerType(2, null);
                                        }
                                        eg8Var2.setTranslationY(eg8Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        ry8Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eg8Var2, (Property<eg8, Float>) View.TRANSLATION_Y, 0.0f));
                                        ry8Var2.s.setDuration(400L);
                                        ry8Var2.s.setStartDelay(20L);
                                        ry8Var2.s.setInterpolator(ry8Var2.J);
                                        z = true;
                                        ry8Var2.s.addListener(new qy8(ry8Var2, 1 == true ? 1 : 0));
                                        jq7.e().k(101, 512);
                                        ry8Var2.s.start();
                                    }
                                    ry8Var2.c(z);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                dwb dwbVar = qe6Var.M0.k.media.geo;
                                double d = dwbVar.lat;
                                double d2 = dwbVar._long;
                                qe6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                                return;
                            }
                        default:
                            byte b10 = qe6Var.Q0;
                            Activity parentActivity2 = qe6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (qe6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qe6Var.getParentActivity());
                                    int i5 = eve.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, qe6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, qe6Var.getResourceProvider());
                                    SpannableStringBuilder X2 = pm.X2(md6.M0(2131746836, null));
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = X2;
                                    alertDialog$Builder.g(md6.M0(2131746832, null), new be6(qe6Var, b8));
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    qe6Var.showDialog(bfVar);
                                    break;
                                }
                            } else if (qe6Var.m0() || b10 == 3) {
                                if ((qe6Var.M0 != null && b10 != 3) || qe6Var.K0 != null) {
                                    if (qe6Var.C0 != null && (t35Var = qe6Var.I) != null) {
                                        t35Var.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude()), qe6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (qe6Var.C0 != null && qe6Var.I != null) {
                                    ImageView imageView = qe6Var.a;
                                    int i6 = eve.ej;
                                    fwe.s(imageView, i6, qe6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    qe6Var.a.setTag(Integer.valueOf(i6));
                                    qe6Var.T.L(null);
                                    qe6Var.N0 = false;
                                    qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        nka titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            zm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(n3h.m(getResourceProvider()));
            c.s(pm.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (pm.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(pm.M(18.0f), max, pm.M(18.0f), max);
        } else {
            i = 2;
        }
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        N0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i4 = eve.ej;
        ave resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(md6.M0(2131754826, null));
        this.b0.addView(this.a, f2i.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
            public final /* synthetic */ qe6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                t35 t35Var;
                byte b6 = b4;
                byte b7 = 3;
                byte b8 = 4;
                qe6 qe6Var = this.b;
                switch (b6) {
                    case 0:
                        qe6Var.t0 = -1L;
                        qe6Var.N0 = true;
                        if (qe6Var.u0()) {
                            qe6Var.u0 = true;
                            qe6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qe6Var.getParentActivity() != null && qe6Var.C0 != null && qe6Var.m0() && qe6Var.I != null) {
                            yh5 yh5Var = qe6Var.s;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            rd7.g1().edit().putInt("proximityhint", 3).commit();
                            cf6 h = qe6Var.getLocationController().h(qe6Var.p0);
                            if (qe6Var.y) {
                                qe6Var.x[0].d(true, 1);
                            }
                            if (h != null && h.f > 0) {
                                qe6Var.c.setImageResource(R.drawable.msg_location_alert);
                                cu3 cu3Var = qe6Var.O;
                                if (cu3Var != null) {
                                    cu3Var.K();
                                    qe6Var.O = null;
                                }
                                qe6Var.y = true;
                                qe6Var.z0().k(0L, 25, 0, null, new ce6(qe6Var, b7), new y06(qe6Var, h, (byte) 26));
                                break;
                            } else {
                                cu3 cu3Var2 = qe6Var.O;
                                byte b9 = 6;
                                if (cu3Var2 == null) {
                                    qe6Var.n0(500);
                                } else {
                                    kh2 kh2Var = (kh2) cu3Var2.b;
                                    kh2Var.getClass();
                                    try {
                                        qzh qzhVar = (qzh) kh2Var.a;
                                        Parcel Q = qzhVar.Q(qzhVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qe6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        tag.k(e2);
                                        return;
                                    }
                                }
                                w8d b22 = pth.D(qe6Var.p0) ? qe6Var.getMessagesController().b2(Long.valueOf(qe6Var.p0)) : null;
                                Activity parentActivity = qe6Var.getParentActivity();
                                be6 be6Var = new be6(qe6Var, b9);
                                ju3 ju3Var = new ju3(qe6Var, b22, (byte) 25);
                                ce6 ce6Var = new ce6(qe6Var, b8);
                                ry8 ry8Var = new ry8(parentActivity);
                                ry8Var.a = null;
                                ry8Var.d = -1;
                                ry8Var.e = false;
                                ry8Var.f = false;
                                ry8Var.h = null;
                                ry8Var.n = new Rect();
                                ry8Var.x = true;
                                ry8Var.J = q33.h;
                                ry8Var.setWillNotDraw(false);
                                ry8Var.U = ce6Var;
                                ry8Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                fwe.x(ry8Var, mutate, eve.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                ry8Var.y = i42;
                                eg8 eg8Var = new eg8(ry8Var.getContext(), (byte) 6);
                                ry8Var.w = eg8Var;
                                eg8Var.setBackgroundDrawable(mutate);
                                eg8Var.setPadding(i42, (pm.M(8.0f) + rect.top) - 1, i42, 0);
                                eg8Var.setVisibility(4);
                                ry8Var.addView(eg8Var, 0, f2i.e(-1, -2, 80));
                                md6.l();
                                ry8Var.S = md6.g0.booleanValue();
                                ry8Var.Q = b22;
                                ry8Var.M = be6Var;
                                gt7 gt7Var = new gt7(parentActivity, null);
                                ry8Var.K = gt7Var;
                                gt7Var.setTextOffset(pm.M(10.0f));
                                gt7Var.setItemCount(5);
                                gt7 gt7Var2 = new gt7(parentActivity, null);
                                ry8Var.L = gt7Var2;
                                gt7Var2.setItemCount(5);
                                gt7Var2.setTextOffset(-pm.M(10.0f));
                                dk dkVar = new dk(ry8Var, parentActivity);
                                ry8Var.T = dkVar;
                                dkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                dkVar.addView(frameLayout2, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(md6.M0(2131748362, null));
                                vd4.x(textView2, eve.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new a42((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                dkVar.addView(linearLayout, f2i.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                ry8Var.O = textView3;
                                k27 k27Var = new k27(parentActivity, (byte) 4);
                                ry8Var.N = k27Var;
                                linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                                gt7Var.setFormatter(new py8(ry8Var, (byte) 0));
                                gt7Var.setMinValue(0);
                                gt7Var.setMaxValue(10);
                                gt7Var.setWrapSelectorWheel(false);
                                gt7Var.setTextOffset(pm.M(20.0f));
                                py8 py8Var = new py8(ry8Var, (byte) 1);
                                gt7Var.setOnValueChangedListener(py8Var);
                                gt7Var2.setMinValue(0);
                                gt7Var2.setMaxValue(10);
                                gt7Var2.setWrapSelectorWheel(false);
                                gt7Var2.setTextOffset(-pm.M(20.0f));
                                linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                gt7Var2.setFormatter(new py8(ry8Var, (byte) 2));
                                gt7Var2.setOnValueChangedListener(py8Var);
                                gt7Var.setValue(0);
                                gt7Var2.setValue(6);
                                dkVar.addView(frameLayout3, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                k27Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                k27Var.setGravity(17);
                                fwe.X(k27Var, eve.Bi, null);
                                k27Var.setTextSize(1, 14.0f);
                                k27Var.setMaxLines(2);
                                k27Var.setTypeface(pm.o());
                                k27Var.setBackgroundDrawable(wue.f(eve.xi, 4.0f));
                                frameLayout3.addView(k27Var, f2i.c(48.0f, -1));
                                k27Var.setOnClickListener(new pr8(ry8Var, ju3Var, (byte) 1));
                                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                textView3.setGravity(17);
                                fwe.X(textView3, eve.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, f2i.c(48.0f, -1));
                                eg8Var.addView(dkVar, f2i.e(-1, -2, 51));
                                qe6Var.R = ry8Var;
                                ((FrameLayout) qe6Var.fragmentView).addView(ry8Var, f2i.c(-1.0f, -1));
                                ry8 ry8Var2 = qe6Var.R;
                                ry8Var2.r = false;
                                AnimatorSet animatorSet = ry8Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    ry8Var2.s = null;
                                }
                                eg8 eg8Var2 = ry8Var2.w;
                                Point point = pm.q;
                                eg8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ry8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (ry8Var2.r) {
                                    z = true;
                                } else {
                                    eg8Var2.setVisibility(0);
                                    if (ry8Var2.x) {
                                        ry8Var2.setLayerType(2, null);
                                    }
                                    eg8Var2.setTranslationY(eg8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ry8Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(eg8Var2, (Property<eg8, Float>) View.TRANSLATION_Y, 0.0f));
                                    ry8Var2.s.setDuration(400L);
                                    ry8Var2.s.setStartDelay(20L);
                                    ry8Var2.s.setInterpolator(ry8Var2.J);
                                    z = true;
                                    ry8Var2.s.addListener(new qy8(ry8Var2, 1 == true ? 1 : 0));
                                    jq7.e().k(101, 512);
                                    ry8Var2.s.start();
                                }
                                ry8Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            dwb dwbVar = qe6Var.M0.k.media.geo;
                            double d = dwbVar.lat;
                            double d2 = dwbVar._long;
                            qe6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = qe6Var.Q0;
                        Activity parentActivity2 = qe6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qe6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qe6Var.getParentActivity());
                                int i5 = eve.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qe6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, qe6Var.getResourceProvider());
                                SpannableStringBuilder X2 = pm.X2(md6.M0(2131746836, null));
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = X2;
                                alertDialog$Builder.g(md6.M0(2131746832, null), new be6(qe6Var, b8));
                                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                qe6Var.showDialog(bfVar);
                                break;
                            }
                        } else if (qe6Var.m0() || b10 == 3) {
                            if ((qe6Var.M0 != null && b10 != 3) || qe6Var.K0 != null) {
                                if (qe6Var.C0 != null && (t35Var = qe6Var.I) != null) {
                                    t35Var.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude()), qe6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (qe6Var.C0 != null && qe6Var.I != null) {
                                ImageView imageView4 = qe6Var.a;
                                int i6 = eve.ej;
                                fwe.s(imageView4, i6, qe6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qe6Var.a.setTag(Integer.valueOf(i6));
                                qe6Var.T.L(null);
                                qe6Var.N0 = false;
                                qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        this.b = textView2;
        N0(textView2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 15.0f);
        fwe.X(this.b, eve.xi, this.resourceProvider);
        this.b.setTypeface(pm.o());
        this.b.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.b.setText(md6.M0(2131748350, null));
        this.b0.addView(this.b, f2i.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
            public final /* synthetic */ qe6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                t35 t35Var;
                byte b6 = b;
                byte b7 = 3;
                byte b8 = 4;
                qe6 qe6Var = this.b;
                switch (b6) {
                    case 0:
                        qe6Var.t0 = -1L;
                        qe6Var.N0 = true;
                        if (qe6Var.u0()) {
                            qe6Var.u0 = true;
                            qe6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qe6Var.getParentActivity() != null && qe6Var.C0 != null && qe6Var.m0() && qe6Var.I != null) {
                            yh5 yh5Var = qe6Var.s;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            rd7.g1().edit().putInt("proximityhint", 3).commit();
                            cf6 h = qe6Var.getLocationController().h(qe6Var.p0);
                            if (qe6Var.y) {
                                qe6Var.x[0].d(true, 1);
                            }
                            if (h != null && h.f > 0) {
                                qe6Var.c.setImageResource(R.drawable.msg_location_alert);
                                cu3 cu3Var = qe6Var.O;
                                if (cu3Var != null) {
                                    cu3Var.K();
                                    qe6Var.O = null;
                                }
                                qe6Var.y = true;
                                qe6Var.z0().k(0L, 25, 0, null, new ce6(qe6Var, b7), new y06(qe6Var, h, (byte) 26));
                                break;
                            } else {
                                cu3 cu3Var2 = qe6Var.O;
                                byte b9 = 6;
                                if (cu3Var2 == null) {
                                    qe6Var.n0(500);
                                } else {
                                    kh2 kh2Var = (kh2) cu3Var2.b;
                                    kh2Var.getClass();
                                    try {
                                        qzh qzhVar = (qzh) kh2Var.a;
                                        Parcel Q = qzhVar.Q(qzhVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qe6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        tag.k(e2);
                                        return;
                                    }
                                }
                                w8d b22 = pth.D(qe6Var.p0) ? qe6Var.getMessagesController().b2(Long.valueOf(qe6Var.p0)) : null;
                                Activity parentActivity = qe6Var.getParentActivity();
                                be6 be6Var = new be6(qe6Var, b9);
                                ju3 ju3Var = new ju3(qe6Var, b22, (byte) 25);
                                ce6 ce6Var = new ce6(qe6Var, b8);
                                ry8 ry8Var = new ry8(parentActivity);
                                ry8Var.a = null;
                                ry8Var.d = -1;
                                ry8Var.e = false;
                                ry8Var.f = false;
                                ry8Var.h = null;
                                ry8Var.n = new Rect();
                                ry8Var.x = true;
                                ry8Var.J = q33.h;
                                ry8Var.setWillNotDraw(false);
                                ry8Var.U = ce6Var;
                                ry8Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                fwe.x(ry8Var, mutate, eve.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                ry8Var.y = i42;
                                eg8 eg8Var = new eg8(ry8Var.getContext(), (byte) 6);
                                ry8Var.w = eg8Var;
                                eg8Var.setBackgroundDrawable(mutate);
                                eg8Var.setPadding(i42, (pm.M(8.0f) + rect.top) - 1, i42, 0);
                                eg8Var.setVisibility(4);
                                ry8Var.addView(eg8Var, 0, f2i.e(-1, -2, 80));
                                md6.l();
                                ry8Var.S = md6.g0.booleanValue();
                                ry8Var.Q = b22;
                                ry8Var.M = be6Var;
                                gt7 gt7Var = new gt7(parentActivity, null);
                                ry8Var.K = gt7Var;
                                gt7Var.setTextOffset(pm.M(10.0f));
                                gt7Var.setItemCount(5);
                                gt7 gt7Var2 = new gt7(parentActivity, null);
                                ry8Var.L = gt7Var2;
                                gt7Var2.setItemCount(5);
                                gt7Var2.setTextOffset(-pm.M(10.0f));
                                dk dkVar = new dk(ry8Var, parentActivity);
                                ry8Var.T = dkVar;
                                dkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                dkVar.addView(frameLayout2, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(md6.M0(2131748362, null));
                                vd4.x(textView22, eve.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new a42((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                dkVar.addView(linearLayout, f2i.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                ry8Var.O = textView3;
                                k27 k27Var = new k27(parentActivity, (byte) 4);
                                ry8Var.N = k27Var;
                                linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                                gt7Var.setFormatter(new py8(ry8Var, (byte) 0));
                                gt7Var.setMinValue(0);
                                gt7Var.setMaxValue(10);
                                gt7Var.setWrapSelectorWheel(false);
                                gt7Var.setTextOffset(pm.M(20.0f));
                                py8 py8Var = new py8(ry8Var, (byte) 1);
                                gt7Var.setOnValueChangedListener(py8Var);
                                gt7Var2.setMinValue(0);
                                gt7Var2.setMaxValue(10);
                                gt7Var2.setWrapSelectorWheel(false);
                                gt7Var2.setTextOffset(-pm.M(20.0f));
                                linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                gt7Var2.setFormatter(new py8(ry8Var, (byte) 2));
                                gt7Var2.setOnValueChangedListener(py8Var);
                                gt7Var.setValue(0);
                                gt7Var2.setValue(6);
                                dkVar.addView(frameLayout3, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                k27Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                k27Var.setGravity(17);
                                fwe.X(k27Var, eve.Bi, null);
                                k27Var.setTextSize(1, 14.0f);
                                k27Var.setMaxLines(2);
                                k27Var.setTypeface(pm.o());
                                k27Var.setBackgroundDrawable(wue.f(eve.xi, 4.0f));
                                frameLayout3.addView(k27Var, f2i.c(48.0f, -1));
                                k27Var.setOnClickListener(new pr8(ry8Var, ju3Var, (byte) 1));
                                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                textView3.setGravity(17);
                                fwe.X(textView3, eve.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, f2i.c(48.0f, -1));
                                eg8Var.addView(dkVar, f2i.e(-1, -2, 51));
                                qe6Var.R = ry8Var;
                                ((FrameLayout) qe6Var.fragmentView).addView(ry8Var, f2i.c(-1.0f, -1));
                                ry8 ry8Var2 = qe6Var.R;
                                ry8Var2.r = false;
                                AnimatorSet animatorSet = ry8Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    ry8Var2.s = null;
                                }
                                eg8 eg8Var2 = ry8Var2.w;
                                Point point = pm.q;
                                eg8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ry8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (ry8Var2.r) {
                                    z = true;
                                } else {
                                    eg8Var2.setVisibility(0);
                                    if (ry8Var2.x) {
                                        ry8Var2.setLayerType(2, null);
                                    }
                                    eg8Var2.setTranslationY(eg8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ry8Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(eg8Var2, (Property<eg8, Float>) View.TRANSLATION_Y, 0.0f));
                                    ry8Var2.s.setDuration(400L);
                                    ry8Var2.s.setStartDelay(20L);
                                    ry8Var2.s.setInterpolator(ry8Var2.J);
                                    z = true;
                                    ry8Var2.s.addListener(new qy8(ry8Var2, 1 == true ? 1 : 0));
                                    jq7.e().k(101, 512);
                                    ry8Var2.s.start();
                                }
                                ry8Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            dwb dwbVar = qe6Var.M0.k.media.geo;
                            double d = dwbVar.lat;
                            double d2 = dwbVar._long;
                            qe6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = qe6Var.Q0;
                        Activity parentActivity2 = qe6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qe6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qe6Var.getParentActivity());
                                int i5 = eve.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qe6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, qe6Var.getResourceProvider());
                                SpannableStringBuilder X2 = pm.X2(md6.M0(2131746836, null));
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = X2;
                                alertDialog$Builder.g(md6.M0(2131746832, null), new be6(qe6Var, b8));
                                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                qe6Var.showDialog(bfVar);
                                break;
                            }
                        } else if (qe6Var.m0() || b10 == 3) {
                            if ((qe6Var.M0 != null && b10 != 3) || qe6Var.K0 != null) {
                                if (qe6Var.C0 != null && (t35Var = qe6Var.I) != null) {
                                    t35Var.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude()), qe6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (qe6Var.C0 != null && qe6Var.I != null) {
                                ImageView imageView4 = qe6Var.a;
                                int i6 = eve.ej;
                                fwe.s(imageView4, i6, qe6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qe6Var.a.setTag(Integer.valueOf(i6));
                                qe6Var.T.L(null);
                                qe6Var.N0 = false;
                                qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        R0(false, false);
        ImageView imageView4 = new ImageView(context);
        this.c = imageView4;
        N0(imageView4);
        fwe.s(this.c, eve.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(md6.M0(2131754842, null));
        this.a0.addView(this.c, f2i.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
            public final /* synthetic */ qe6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                t35 t35Var;
                byte b6 = b2;
                byte b7 = 3;
                byte b8 = 4;
                qe6 qe6Var = this.b;
                switch (b6) {
                    case 0:
                        qe6Var.t0 = -1L;
                        qe6Var.N0 = true;
                        if (qe6Var.u0()) {
                            qe6Var.u0 = true;
                            qe6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qe6Var.getParentActivity() != null && qe6Var.C0 != null && qe6Var.m0() && qe6Var.I != null) {
                            yh5 yh5Var = qe6Var.s;
                            if (yh5Var != null) {
                                yh5Var.f(true);
                            }
                            rd7.g1().edit().putInt("proximityhint", 3).commit();
                            cf6 h = qe6Var.getLocationController().h(qe6Var.p0);
                            if (qe6Var.y) {
                                qe6Var.x[0].d(true, 1);
                            }
                            if (h != null && h.f > 0) {
                                qe6Var.c.setImageResource(R.drawable.msg_location_alert);
                                cu3 cu3Var = qe6Var.O;
                                if (cu3Var != null) {
                                    cu3Var.K();
                                    qe6Var.O = null;
                                }
                                qe6Var.y = true;
                                qe6Var.z0().k(0L, 25, 0, null, new ce6(qe6Var, b7), new y06(qe6Var, h, (byte) 26));
                                break;
                            } else {
                                cu3 cu3Var2 = qe6Var.O;
                                byte b9 = 6;
                                if (cu3Var2 == null) {
                                    qe6Var.n0(500);
                                } else {
                                    kh2 kh2Var = (kh2) cu3Var2.b;
                                    kh2Var.getClass();
                                    try {
                                        qzh qzhVar = (qzh) kh2Var.a;
                                        Parcel Q = qzhVar.Q(qzhVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qe6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        tag.k(e2);
                                        return;
                                    }
                                }
                                w8d b22 = pth.D(qe6Var.p0) ? qe6Var.getMessagesController().b2(Long.valueOf(qe6Var.p0)) : null;
                                Activity parentActivity = qe6Var.getParentActivity();
                                be6 be6Var = new be6(qe6Var, b9);
                                ju3 ju3Var = new ju3(qe6Var, b22, (byte) 25);
                                ce6 ce6Var = new ce6(qe6Var, b8);
                                ry8 ry8Var = new ry8(parentActivity);
                                ry8Var.a = null;
                                ry8Var.d = -1;
                                ry8Var.e = false;
                                ry8Var.f = false;
                                ry8Var.h = null;
                                ry8Var.n = new Rect();
                                ry8Var.x = true;
                                ry8Var.J = q33.h;
                                ry8Var.setWillNotDraw(false);
                                ry8Var.U = ce6Var;
                                ry8Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                fwe.x(ry8Var, mutate, eve.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                ry8Var.y = i42;
                                eg8 eg8Var = new eg8(ry8Var.getContext(), (byte) 6);
                                ry8Var.w = eg8Var;
                                eg8Var.setBackgroundDrawable(mutate);
                                eg8Var.setPadding(i42, (pm.M(8.0f) + rect.top) - 1, i42, 0);
                                eg8Var.setVisibility(4);
                                ry8Var.addView(eg8Var, 0, f2i.e(-1, -2, 80));
                                md6.l();
                                ry8Var.S = md6.g0.booleanValue();
                                ry8Var.Q = b22;
                                ry8Var.M = be6Var;
                                gt7 gt7Var = new gt7(parentActivity, null);
                                ry8Var.K = gt7Var;
                                gt7Var.setTextOffset(pm.M(10.0f));
                                gt7Var.setItemCount(5);
                                gt7 gt7Var2 = new gt7(parentActivity, null);
                                ry8Var.L = gt7Var2;
                                gt7Var2.setItemCount(5);
                                gt7Var2.setTextOffset(-pm.M(10.0f));
                                dk dkVar = new dk(ry8Var, parentActivity);
                                ry8Var.T = dkVar;
                                dkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                dkVar.addView(frameLayout2, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(md6.M0(2131748362, null));
                                vd4.x(textView22, eve.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new a42((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                dkVar.addView(linearLayout, f2i.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                ry8Var.O = textView3;
                                k27 k27Var = new k27(parentActivity, (byte) 4);
                                ry8Var.N = k27Var;
                                linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                                gt7Var.setFormatter(new py8(ry8Var, (byte) 0));
                                gt7Var.setMinValue(0);
                                gt7Var.setMaxValue(10);
                                gt7Var.setWrapSelectorWheel(false);
                                gt7Var.setTextOffset(pm.M(20.0f));
                                py8 py8Var = new py8(ry8Var, (byte) 1);
                                gt7Var.setOnValueChangedListener(py8Var);
                                gt7Var2.setMinValue(0);
                                gt7Var2.setMaxValue(10);
                                gt7Var2.setWrapSelectorWheel(false);
                                gt7Var2.setTextOffset(-pm.M(20.0f));
                                linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                gt7Var2.setFormatter(new py8(ry8Var, (byte) 2));
                                gt7Var2.setOnValueChangedListener(py8Var);
                                gt7Var.setValue(0);
                                gt7Var2.setValue(6);
                                dkVar.addView(frameLayout3, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                k27Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                k27Var.setGravity(17);
                                fwe.X(k27Var, eve.Bi, null);
                                k27Var.setTextSize(1, 14.0f);
                                k27Var.setMaxLines(2);
                                k27Var.setTypeface(pm.o());
                                k27Var.setBackgroundDrawable(wue.f(eve.xi, 4.0f));
                                frameLayout3.addView(k27Var, f2i.c(48.0f, -1));
                                k27Var.setOnClickListener(new pr8(ry8Var, ju3Var, (byte) 1));
                                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                textView3.setGravity(17);
                                fwe.X(textView3, eve.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, f2i.c(48.0f, -1));
                                eg8Var.addView(dkVar, f2i.e(-1, -2, 51));
                                qe6Var.R = ry8Var;
                                ((FrameLayout) qe6Var.fragmentView).addView(ry8Var, f2i.c(-1.0f, -1));
                                ry8 ry8Var2 = qe6Var.R;
                                ry8Var2.r = false;
                                AnimatorSet animatorSet = ry8Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    ry8Var2.s = null;
                                }
                                eg8 eg8Var2 = ry8Var2.w;
                                Point point = pm.q;
                                eg8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ry8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (ry8Var2.r) {
                                    z = true;
                                } else {
                                    eg8Var2.setVisibility(0);
                                    if (ry8Var2.x) {
                                        ry8Var2.setLayerType(2, null);
                                    }
                                    eg8Var2.setTranslationY(eg8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ry8Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(eg8Var2, (Property<eg8, Float>) View.TRANSLATION_Y, 0.0f));
                                    ry8Var2.s.setDuration(400L);
                                    ry8Var2.s.setStartDelay(20L);
                                    ry8Var2.s.setInterpolator(ry8Var2.J);
                                    z = true;
                                    ry8Var2.s.addListener(new qy8(ry8Var2, 1 == true ? 1 : 0));
                                    jq7.e().k(101, 512);
                                    ry8Var2.s.start();
                                }
                                ry8Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            dwb dwbVar = qe6Var.M0.k.media.geo;
                            double d = dwbVar.lat;
                            double d2 = dwbVar._long;
                            qe6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = qe6Var.Q0;
                        Activity parentActivity2 = qe6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qe6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qe6Var.getParentActivity());
                                int i5 = eve.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qe6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, qe6Var.getResourceProvider());
                                SpannableStringBuilder X2 = pm.X2(md6.M0(2131746836, null));
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = X2;
                                alertDialog$Builder.g(md6.M0(2131746832, null), new be6(qe6Var, b8));
                                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                qe6Var.showDialog(bfVar);
                                break;
                            }
                        } else if (qe6Var.m0() || b10 == 3) {
                            if ((qe6Var.M0 != null && b10 != 3) || qe6Var.K0 != null) {
                                if (qe6Var.C0 != null && (t35Var = qe6Var.I) != null) {
                                    t35Var.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude()), qe6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (qe6Var.C0 != null && qe6Var.I != null) {
                                ImageView imageView42 = qe6Var.a;
                                int i6 = eve.ej;
                                fwe.s(imageView42, i6, qe6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qe6Var.a.setTag(Integer.valueOf(i6));
                                qe6Var.T.L(null);
                                qe6Var.N0 = false;
                                qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ll5(qe6Var.C0.getLatitude(), qe6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        jlb O0 = pth.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        n57 n57Var4 = this.M0;
        if (n57Var4 != null && n57Var4.Q3()) {
            n57 n57Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            a9c a9cVar2 = n57Var5.k;
            if (a9cVar2.date + n57.s1(a9cVar2).period > currentTime && (!lc2.T(O0) || O0.megagroup)) {
                cf6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (pth.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                yh5 yh5Var = new yh5(context, 1);
                this.s = yh5Var;
                yh5Var.setLayerType(i, null);
                yh5 yh5Var2 = this.s;
                yh5Var2.d = 4000L;
                yh5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, pm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, f2i.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, pm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                oe6Var.addView(this.e, f2i.c(-1.0f, -1));
                this.e.setOnTouchListener(new a42((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                fwe.s(this.f, eve.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, f2i.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = eve.R5;
                fwe.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(pm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(md6.M0(2131747715, null));
                TextView i6 = dja.i(this.e, this.h, f2i.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = i6;
                fwe.X(i6, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
                this.e.addView(this.n, f2i.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new pv((byte) 28, context, (Object) this);
                zm0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                en0 en0Var = new en0(getResourceProvider());
                en0Var.e = new ez((byte) 23);
                en0Var.f(-1, 553648127);
                en0Var.e(0, 0);
                en0Var.d(372454195, 0);
                float O = pm.O(8.0f);
                float f = -pm.O(0.6666667f);
                en0Var.n = O;
                en0Var.r = f;
                en0Var.f = pm.O(0.55f);
                en0Var.h = 0.0f;
                c2.q(en0Var);
                c2.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
                c2.r(pm.M(12.0f));
                this.c0 = c2;
                pv pvVar = this.U;
                ie6 ie6Var2 = new ie6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = ie6Var2;
                pvVar.setAdapter(ie6Var2);
                pv pvVar2 = this.U;
                h66 h66Var = new h66(1, false);
                this.Y = h66Var;
                pvVar2.setLayoutManager(h66Var);
                if (this.W0 == null) {
                    this.V0 = new u85(context, this.resourceProvider);
                    je6 je6Var = new je6(this, context, new sga(this), this, new ya3((Object) this, (byte) 22), getResourceProvider());
                    this.U0 = je6Var;
                    fwe.h(i3, getResourceProvider(), je6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, f2i.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    wb3 wb3Var = new wb3();
                    wb3Var.m = false;
                    wb3Var.C = false;
                    wb3Var.o(q33.h);
                    wb3Var.n(350L);
                    this.U.setItemAnimator(wb3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                oe6Var.addView(this.U, f2i.e(i2, i2, 51));
                n57Var = this.M0;
                if (n57Var != null && (a9cVar = n57Var.k) != null && (fecVar = a9cVar.media) != null && !TextUtils.isEmpty(fecVar.address)) {
                    ie6 ie6Var3 = this.T;
                    ie6Var3.L = this.M0.k.media.address;
                    ie6Var3.Q();
                }
                this.U.setOnScrollListener(new ge6(this, b2));
                ((wb3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new ju3(this, context, (byte) 23));
                this.U.setOnItemClickListener(new o79(this) { // from class: ae6
                    public final /* synthetic */ qe6 b;

                    {
                        this.b = this;
                    }

                    @Override // o79
                    public final void f(int i7, View view) {
                        n57 n57Var6;
                        gfc gfcVar;
                        byte b6 = b;
                        qe6 qe6Var = this.b;
                        switch (b6) {
                            case 0:
                                qe6Var.t0 = -1L;
                                byte b7 = qe6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i7 == 1 && (n57Var6 = qe6Var.M0) != null && (!n57Var6.Q3() || b7 == 6)) {
                                            t35 t35Var = qe6Var.I;
                                            if (t35Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                dwb dwbVar = qe6Var.M0.k.media.geo;
                                                t35Var.b(((qii) j).newCameraUpdateLatLngZoom(new ll5(dwbVar.lat, dwbVar._long), qe6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i7 == 1 && b7 != 2) {
                                            if (qe6Var.P0 != null && qe6Var.D0 != null) {
                                                pec pecVar = new pec();
                                                fwb fwbVar = new fwb();
                                                pecVar.geo = fwbVar;
                                                fwbVar.lat = pm.c0(qe6Var.D0.getLatitude());
                                                pecVar.geo._long = pm.c0(qe6Var.D0.getLongitude());
                                                qe6Var.P0.d(pecVar, qe6Var.Q0, true, 0, 0L);
                                                qe6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !qe6Var.getLocationController().i(qe6Var.p0) || qe6Var.T.d(i7) != 7) {
                                            if (b7 != 2 || !qe6Var.getLocationController().i(qe6Var.p0) || qe6Var.T.d(i7) != 6) {
                                                if ((i7 != 2 || b7 != 1) && ((i7 != 1 || b7 != 2) && (i7 != 3 || b7 != 3))) {
                                                    Object I = qe6Var.T.I(i7);
                                                    if (!(I instanceof gfc)) {
                                                        if (I instanceof le6) {
                                                            le6 le6Var = (le6) I;
                                                            qe6Var.t0 = le6Var.a;
                                                            if (qe6Var.u0) {
                                                                qe6Var.u0 = false;
                                                                qe6Var.Z0();
                                                            }
                                                            qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(le6Var.e.a(), qe6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        qe6Var.P0.d((gfc) I, qe6Var.Q0, true, 0, 0L);
                                                        qe6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!qe6Var.getLocationController().i(qe6Var.p0)) {
                                                    qe6Var.K0(false);
                                                    break;
                                                } else {
                                                    qe6Var.getLocationController().k(qe6Var.p0);
                                                    qe6Var.T.f();
                                                    qe6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                qe6Var.K0(qe6Var.getLocationController().h(qe6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            qe6Var.getLocationController().k(qe6Var.p0);
                                            qe6Var.T.f();
                                            qe6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        t35 t35Var2 = qe6Var.I;
                                        if (t35Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            dwb dwbVar2 = qe6Var.K0.geo_point;
                                            t35Var2.b(((qii) j2).newCameraUpdateLatLngZoom(new ll5(dwbVar2.lat, dwbVar2._long), qe6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i7 == 1 && (gfcVar = (gfc) qe6Var.T.I(i7)) != null) {
                                    if (qe6Var.p0 != 0) {
                                        bf[] bfVarArr = {new bf(3, null, qe6Var.getParentActivity())};
                                        p2e p2eVar = new p2e();
                                        p2eVar.address = gfcVar.address;
                                        p2eVar.channel = qe6Var.getMessagesController().j1(-qe6Var.p0);
                                        h0c h0cVar = new h0c();
                                        p2eVar.geo_point = h0cVar;
                                        dwb dwbVar3 = gfcVar.geo;
                                        h0cVar.lat = dwbVar3.lat;
                                        h0cVar._long = dwbVar3._long;
                                        bfVarArr[0].setOnCancelListener(new ju0(qe6Var, qe6Var.getConnectionsManager().sendRequest(p2eVar, new y95(qe6Var, bfVarArr, gfcVar, b9)), b8));
                                        qe6Var.showDialog(bfVarArr[0]);
                                        break;
                                    } else {
                                        qe6Var.P0.d(gfcVar, 4, true, 0, 0L);
                                        qe6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                qe6Var.B0(i7);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                oe6Var.addView(this.S, oe6Var.indexOfChild(this.U), f2i.e(i2, i2, 51));
                il5 onCreateMapView = ((qii) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((ey9) ((ll2) onCreateMapView).b).setAlpha(0.0f);
                il5 il5Var = this.K;
                ll2 ll2Var = (ll2) il5Var;
                ll2Var.c = new be6(this, b);
                ll2Var.d = new be6(this, b2);
                ll2Var.e = new ce6(this, (byte) 7);
                new Thread(new de6(this, il5Var, b2)).start();
                n57Var2 = this.M0;
                if (n57Var2 != null) {
                    if (this.K0 == null) {
                        if (O0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, f2i.e(62, 76, 49));
                            vf0 vf0Var = new vf0(context);
                            vf0Var.setRoundRadius(pm.M(26.0f));
                            vf0Var.h(O0, new md0(O0));
                            frameLayout2.addView(vf0Var, f2i.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView m = vd4.m(context, R.drawable.map_pin2);
                            this.S.addView(m, f2i.e(28, 48, 49));
                            this.X = m;
                        }
                        a89 a89Var = new a89(context, null);
                        this.V = a89Var;
                        byte b6 = 8;
                        a89Var.setVisibility(8);
                        this.V.setLayoutManager(new h66(1, false));
                        h42 h42Var2 = new h42(this, context, getResourceProvider(), b5 == 8);
                        this.W = h42Var2;
                        h42Var2.n = new be6(this, b6);
                        oe6Var.addView(this.V, f2i.e(i2, i2, 51));
                        this.V.setOnScrollListener(new ge6(this, b));
                        this.V.setOnItemClickListener(new o79(this) { // from class: ae6
                            public final /* synthetic */ qe6 b;

                            {
                                this.b = this;
                            }

                            @Override // o79
                            public final void f(int i7, View view) {
                                n57 n57Var6;
                                gfc gfcVar;
                                byte b62 = b2;
                                qe6 qe6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        qe6Var.t0 = -1L;
                                        byte b7 = qe6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i7 == 1 && (n57Var6 = qe6Var.M0) != null && (!n57Var6.Q3() || b7 == 6)) {
                                                    t35 t35Var = qe6Var.I;
                                                    if (t35Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        dwb dwbVar = qe6Var.M0.k.media.geo;
                                                        t35Var.b(((qii) j).newCameraUpdateLatLngZoom(new ll5(dwbVar.lat, dwbVar._long), qe6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i7 == 1 && b7 != 2) {
                                                    if (qe6Var.P0 != null && qe6Var.D0 != null) {
                                                        pec pecVar = new pec();
                                                        fwb fwbVar = new fwb();
                                                        pecVar.geo = fwbVar;
                                                        fwbVar.lat = pm.c0(qe6Var.D0.getLatitude());
                                                        pecVar.geo._long = pm.c0(qe6Var.D0.getLongitude());
                                                        qe6Var.P0.d(pecVar, qe6Var.Q0, true, 0, 0L);
                                                        qe6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !qe6Var.getLocationController().i(qe6Var.p0) || qe6Var.T.d(i7) != 7) {
                                                    if (b7 != 2 || !qe6Var.getLocationController().i(qe6Var.p0) || qe6Var.T.d(i7) != 6) {
                                                        if ((i7 != 2 || b7 != 1) && ((i7 != 1 || b7 != 2) && (i7 != 3 || b7 != 3))) {
                                                            Object I = qe6Var.T.I(i7);
                                                            if (!(I instanceof gfc)) {
                                                                if (I instanceof le6) {
                                                                    le6 le6Var = (le6) I;
                                                                    qe6Var.t0 = le6Var.a;
                                                                    if (qe6Var.u0) {
                                                                        qe6Var.u0 = false;
                                                                        qe6Var.Z0();
                                                                    }
                                                                    qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(le6Var.e.a(), qe6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                qe6Var.P0.d((gfc) I, qe6Var.Q0, true, 0, 0L);
                                                                qe6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!qe6Var.getLocationController().i(qe6Var.p0)) {
                                                            qe6Var.K0(false);
                                                            break;
                                                        } else {
                                                            qe6Var.getLocationController().k(qe6Var.p0);
                                                            qe6Var.T.f();
                                                            qe6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        qe6Var.K0(qe6Var.getLocationController().h(qe6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    qe6Var.getLocationController().k(qe6Var.p0);
                                                    qe6Var.T.f();
                                                    qe6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                t35 t35Var2 = qe6Var.I;
                                                if (t35Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    dwb dwbVar2 = qe6Var.K0.geo_point;
                                                    t35Var2.b(((qii) j2).newCameraUpdateLatLngZoom(new ll5(dwbVar2.lat, dwbVar2._long), qe6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i7 == 1 && (gfcVar = (gfc) qe6Var.T.I(i7)) != null) {
                                            if (qe6Var.p0 != 0) {
                                                bf[] bfVarArr = {new bf(3, null, qe6Var.getParentActivity())};
                                                p2e p2eVar = new p2e();
                                                p2eVar.address = gfcVar.address;
                                                p2eVar.channel = qe6Var.getMessagesController().j1(-qe6Var.p0);
                                                h0c h0cVar = new h0c();
                                                p2eVar.geo_point = h0cVar;
                                                dwb dwbVar3 = gfcVar.geo;
                                                h0cVar.lat = dwbVar3.lat;
                                                h0cVar._long = dwbVar3._long;
                                                bfVarArr[0].setOnCancelListener(new ju0(qe6Var, qe6Var.getConnectionsManager().sendRequest(p2eVar, new y95(qe6Var, bfVarArr, gfcVar, b9)), b8));
                                                qe6Var.showDialog(bfVarArr[0]);
                                                break;
                                            } else {
                                                qe6Var.P0.d(gfcVar, 4, true, 0, 0L);
                                                qe6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        qe6Var.B0(i7);
                                        break;
                                }
                            }
                        });
                        n57 n57Var6 = this.M0;
                        if (n57Var6 != null && b5 == 6) {
                            ie6 ie6Var4 = this.T;
                            ie6Var4.R = n57Var6;
                            ie6Var4.f();
                        }
                        for (int i7 = 0; i7 < 2; i7++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i7] = undoView;
                            undoView.setAdditionalTranslationY(pm.M(10.0f));
                            undoViewArr[i7].setTranslationZ(pm.M(5.0f));
                            FrameLayout.LayoutParams d = f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = pm.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i7], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i8 = eve.dj;
                            fwe.s(imageView6, i8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i8));
                        }
                        wh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        oe6Var.addView(this.navigationBarFadeView, f2i.e(i2, 0, 80));
                        baseSimpleGlass.k(oe6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new wc0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        a89 a89Var2 = this.V;
                        if (a89Var2 != null) {
                            this.glassEngine.b(a89Var2);
                        }
                        if (baseSimpleGlass.h != null && yda.f()) {
                            this.h0 = new gm6(new ce6(this, (byte) 2));
                        }
                        j0();
                        W0();
                        return this.fragmentView;
                    }
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        yh5 yh5Var3 = new yh5(context, 1);
        this.s = yh5Var3;
        yh5Var3.setLayerType(i, null);
        yh5 yh5Var22 = this.s;
        yh5Var22.d = 4000L;
        yh5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, pm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, f2i.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, pm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        oe6Var.addView(this.e, f2i.c(-1.0f, -1));
        this.e.setOnTouchListener(new a42((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        fwe.s(this.f, eve.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, f2i.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = eve.R5;
        fwe.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(pm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(md6.M0(2131747715, null));
        TextView i62 = dja.i(this.e, this.h, f2i.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = i62;
        fwe.X(i62, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        this.e.addView(this.n, f2i.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new pv((byte) 28, context, (Object) this);
        zm0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        en0 en0Var2 = new en0(getResourceProvider());
        en0Var2.e = new ez((byte) 23);
        en0Var2.f(-1, 553648127);
        en0Var2.e(0, 0);
        en0Var2.d(372454195, 0);
        float O2 = pm.O(8.0f);
        float f2 = -pm.O(0.6666667f);
        en0Var2.n = O2;
        en0Var2.r = f2;
        en0Var2.f = pm.O(0.55f);
        en0Var2.h = 0.0f;
        c22.q(en0Var2);
        c22.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        c22.r(pm.M(12.0f));
        this.c0 = c22;
        pv pvVar3 = this.U;
        ie6 ie6Var22 = new ie6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = ie6Var22;
        pvVar3.setAdapter(ie6Var22);
        pv pvVar22 = this.U;
        h66 h66Var2 = new h66(1, false);
        this.Y = h66Var2;
        pvVar22.setLayoutManager(h66Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        oe6Var.addView(this.U, f2i.e(i2, i2, 51));
        n57Var = this.M0;
        if (n57Var != null) {
            ie6 ie6Var32 = this.T;
            ie6Var32.L = this.M0.k.media.address;
            ie6Var32.Q();
        }
        this.U.setOnScrollListener(new ge6(this, b2));
        ((wb3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new ju3(this, context, (byte) 23));
        this.U.setOnItemClickListener(new o79(this) { // from class: ae6
            public final /* synthetic */ qe6 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i72, View view2) {
                n57 n57Var62;
                gfc gfcVar;
                byte b62 = b;
                qe6 qe6Var = this.b;
                switch (b62) {
                    case 0:
                        qe6Var.t0 = -1L;
                        byte b7 = qe6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i72 == 1 && (n57Var62 = qe6Var.M0) != null && (!n57Var62.Q3() || b7 == 6)) {
                                    t35 t35Var = qe6Var.I;
                                    if (t35Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        dwb dwbVar = qe6Var.M0.k.media.geo;
                                        t35Var.b(((qii) j).newCameraUpdateLatLngZoom(new ll5(dwbVar.lat, dwbVar._long), qe6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i72 == 1 && b7 != 2) {
                                    if (qe6Var.P0 != null && qe6Var.D0 != null) {
                                        pec pecVar = new pec();
                                        fwb fwbVar = new fwb();
                                        pecVar.geo = fwbVar;
                                        fwbVar.lat = pm.c0(qe6Var.D0.getLatitude());
                                        pecVar.geo._long = pm.c0(qe6Var.D0.getLongitude());
                                        qe6Var.P0.d(pecVar, qe6Var.Q0, true, 0, 0L);
                                        qe6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !qe6Var.getLocationController().i(qe6Var.p0) || qe6Var.T.d(i72) != 7) {
                                    if (b7 != 2 || !qe6Var.getLocationController().i(qe6Var.p0) || qe6Var.T.d(i72) != 6) {
                                        if ((i72 != 2 || b7 != 1) && ((i72 != 1 || b7 != 2) && (i72 != 3 || b7 != 3))) {
                                            Object I = qe6Var.T.I(i72);
                                            if (!(I instanceof gfc)) {
                                                if (I instanceof le6) {
                                                    le6 le6Var = (le6) I;
                                                    qe6Var.t0 = le6Var.a;
                                                    if (qe6Var.u0) {
                                                        qe6Var.u0 = false;
                                                        qe6Var.Z0();
                                                    }
                                                    qe6Var.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(le6Var.e.a(), qe6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                qe6Var.P0.d((gfc) I, qe6Var.Q0, true, 0, 0L);
                                                qe6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!qe6Var.getLocationController().i(qe6Var.p0)) {
                                            qe6Var.K0(false);
                                            break;
                                        } else {
                                            qe6Var.getLocationController().k(qe6Var.p0);
                                            qe6Var.T.f();
                                            qe6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        qe6Var.K0(qe6Var.getLocationController().h(qe6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    qe6Var.getLocationController().k(qe6Var.p0);
                                    qe6Var.T.f();
                                    qe6Var.finishFragment();
                                    break;
                                }
                            } else {
                                t35 t35Var2 = qe6Var.I;
                                if (t35Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    dwb dwbVar2 = qe6Var.K0.geo_point;
                                    t35Var2.b(((qii) j2).newCameraUpdateLatLngZoom(new ll5(dwbVar2.lat, dwbVar2._long), qe6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i72 == 1 && (gfcVar = (gfc) qe6Var.T.I(i72)) != null) {
                            if (qe6Var.p0 != 0) {
                                bf[] bfVarArr = {new bf(3, null, qe6Var.getParentActivity())};
                                p2e p2eVar = new p2e();
                                p2eVar.address = gfcVar.address;
                                p2eVar.channel = qe6Var.getMessagesController().j1(-qe6Var.p0);
                                h0c h0cVar = new h0c();
                                p2eVar.geo_point = h0cVar;
                                dwb dwbVar3 = gfcVar.geo;
                                h0cVar.lat = dwbVar3.lat;
                                h0cVar._long = dwbVar3._long;
                                bfVarArr[0].setOnCancelListener(new ju0(qe6Var, qe6Var.getConnectionsManager().sendRequest(p2eVar, new y95(qe6Var, bfVarArr, gfcVar, b9)), b8));
                                qe6Var.showDialog(bfVarArr[0]);
                                break;
                            } else {
                                qe6Var.P0.d(gfcVar, 4, true, 0, 0L);
                                qe6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        qe6Var.B0(i72);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        oe6Var.addView(this.S, oe6Var.indexOfChild(this.U), f2i.e(i2, i2, 51));
        il5 onCreateMapView2 = ((qii) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((ey9) ((ll2) onCreateMapView2).b).setAlpha(0.0f);
        il5 il5Var2 = this.K;
        ll2 ll2Var2 = (ll2) il5Var2;
        ll2Var2.c = new be6(this, b);
        ll2Var2.d = new be6(this, b2);
        ll2Var2.e = new ce6(this, (byte) 7);
        new Thread(new de6(this, il5Var2, b2)).start();
        n57Var2 = this.M0;
        if (n57Var2 != null) {
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ie6 ie6Var;
        ie6 ie6Var2;
        if (i == jq7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == jq7.E4) {
            this.n0 = false;
            ie6 ie6Var3 = this.T;
            if (ie6Var3 != null) {
                ie6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == jq7.F4) {
            this.n0 = true;
            ie6 ie6Var4 = this.T;
            if (ie6Var4 != null) {
                ie6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == jq7.M4) {
            ie6 ie6Var5 = this.T;
            if (ie6Var5 != null) {
                ie6Var5.f();
            }
            Z0();
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            boolean z = false;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                n57 n57Var = (n57) arrayList.get(i3);
                boolean Q3 = n57Var.Q3();
                a9c a9cVar = n57Var.k;
                if (Q3) {
                    i0(a9cVar);
                    z = true;
                } else if ((a9cVar.action instanceof gac) && pth.D(n57.E0(a9cVar))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    cu3 cu3Var = this.O;
                    if (cu3Var != null) {
                        cu3Var.K();
                        this.O = null;
                    }
                }
            }
            if (!z || (ie6Var2 = this.T) == null) {
                return;
            }
            ie6Var2.N(this.r0);
            return;
        }
        if (i == jq7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                n57 n57Var2 = (n57) arrayList2.get(i4);
                if (n57Var2.Q3()) {
                    a9c a9cVar2 = n57Var2.k;
                    ylc ylcVar = a9cVar2.from_id;
                    le6 le6Var = (le6) this.s0.f(ylcVar != null ? n57.G1(ylcVar) : n57.E0(a9cVar2));
                    if (le6Var != null) {
                        cf6 h = getLocationController().h(longValue);
                        if (h == null || h.b != n57Var2.j1()) {
                            a9c a9cVar3 = n57Var2.k;
                            le6Var.b = a9cVar3;
                            dwb dwbVar = a9cVar3.media.geo;
                            ll5 ll5Var = new ll5(dwbVar.lat, dwbVar._long);
                            le6Var.e.b(ll5Var);
                            if (this.t0 == le6Var.a) {
                                this.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(le6Var.e.a()));
                            }
                            s35 s35Var = le6Var.f;
                            if (s35Var != null) {
                                s35Var.a();
                                le6Var.f.b(ll5Var);
                                int i5 = n57Var2.k.media.heading;
                                if (i5 != 0) {
                                    le6Var.f.c(i5);
                                    if (!le6Var.g) {
                                        le6Var.f.a.a(g3h.b(R.drawable.map_pin_cone2));
                                        le6Var.g = true;
                                    }
                                } else if (le6Var.g) {
                                    le6Var.f.c(0.0f);
                                    le6Var.f.a.a(g3h.b(R.drawable.map_pin_circle));
                                    le6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (ie6Var = this.T) != null) {
                ie6Var.f();
                ry8 ry8Var = this.R;
                if (ry8Var != null) {
                    ry8Var.c(true);
                }
            }
            if (z2) {
                Z0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean finishFragment(boolean z) {
        if (I0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            UndoView[] undoViewArr = this.x;
            if (i >= undoViewArr.length) {
                break;
            }
            arrayList.add(new hwe(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.oj));
            i++;
        }
        arrayList.add(new hwe(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b5));
        zja zjaVar = this.r;
        arrayList.add(new hwe(zjaVar != null ? zjaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.d5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.bj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.cj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.hj));
        arrayList.add(new hwe(this.U, 393216, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Wi));
        arrayList.add(new hwe(this.U, 393216, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Zi));
        arrayList.add(new hwe(this.U, 393248, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Vi));
        arrayList.add(new hwe(this.U, 393248, new Class[]{i4a.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.Yi));
        arrayList.add(new hwe(this.U, 196608, new Class[]{ef6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (gwe) null, eve.zi));
        return arrayList;
    }

    public final le6 i0(a9c a9cVar) {
        Location location;
        dwb dwbVar = a9cVar.media.geo;
        double d = dwbVar.lat;
        double d2 = dwbVar._long;
        long G1 = n57.G1(a9cVar.from_id);
        xj6 xj6Var = this.s0;
        le6 le6Var = (le6) xj6Var.f(G1);
        if (le6Var == null) {
            le6Var = new le6();
            le6Var.b = a9cVar;
            if (a9cVar.from_id instanceof umc) {
                le6Var.c = getMessagesController().b2(Long.valueOf(le6Var.b.from_id.user_id));
                le6Var.a = le6Var.b.from_id.user_id;
            } else {
                long E0 = n57.E0(a9cVar);
                if (pth.D(E0)) {
                    le6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    le6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                le6Var.a = E0;
            }
            P0(le6Var);
            try {
                ya3 ya3Var = (ya3) ((qii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                en6 en6Var = (en6) ya3Var.b;
                en6 en6Var2 = (en6) ya3Var.b;
                en6Var.a = new LatLng(d, d2);
                Bitmap p0 = p0(le6Var);
                if (p0 != null) {
                    en6Var2.d = g3h.a(p0);
                    en6Var2.e = 0.5f;
                    en6Var2.f = 0.8010882f;
                    le6Var.e = this.I.a(ya3Var);
                    if (!hif.D(le6Var.c)) {
                        ya3 ya3Var2 = (ya3) ((qii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((en6) ya3Var2.b).a = new LatLng(d, d2);
                        en6 en6Var3 = (en6) ya3Var2.b;
                        en6Var3.r = true;
                        en6Var3.e = 0.5f;
                        en6Var3.f = 0.5f;
                        s35 a = this.I.a(ya3Var2);
                        le6Var.f = a;
                        int i = a9cVar.media.heading;
                        if (i != 0) {
                            a.c(i);
                            le6Var.f.a.a(g3h.b(R.drawable.map_pin_cone2));
                            le6Var.g = true;
                        } else {
                            a.c(0.0f);
                            le6Var.f.a.a(g3h.b(R.drawable.map_pin_circle));
                            le6Var.g = false;
                        }
                    }
                    this.r0.add(le6Var);
                    xj6Var.k(le6Var.a, le6Var);
                    cf6 h = getLocationController().h(this.p0);
                    if (le6Var.a == getUserConfig().e() && h != null && le6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        dn6 dn6Var = le6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        dn6Var.getClass();
                        try {
                            pui puiVar = (pui) dn6Var.a;
                            Parcel R = puiVar.R();
                            aug.b(R, latLng);
                            puiVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new kp2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        } else {
            le6Var.b = a9cVar;
            dn6 dn6Var2 = le6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            dn6Var2.getClass();
            try {
                pui puiVar2 = (pui) dn6Var2.a;
                Parcel R2 = puiVar2.R();
                aug.b(R2, latLng2);
                puiVar2.V(R2, 3);
                if (this.t0 == le6Var.a) {
                    this.I.b(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(le6Var.e.a()));
                }
            } catch (RemoteException e3) {
                tag.k(e3);
                return null;
            }
        }
        ry8 ry8Var = this.R;
        if (ry8Var != null) {
            ry8Var.c(true);
        }
        Z0();
        return le6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(getThemedColor(eve.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        wr5 wr5Var = this.mSystemInsets;
        int i = wr5Var.b;
        int i2 = wr5Var.d;
        FrameLayout frameLayout = this.a0;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = wh0.h(i) - pm.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.a0.requestLayout();
            }
        }
        this.U.setClipToPadding(false);
        this.U.setPadding(0, 0, 0, i2);
        a89 a89Var = this.V;
        if (a89Var != null) {
            a89Var.setClipToPadding(false);
            wh0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            v0(false);
        }
    }

    public final void k0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = eve.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        a89 a89Var = this.V;
        if (a89Var != null && a89Var.getVisibility() == 0) {
            a89 a89Var2 = this.V;
            mm0.a(a89Var2, canvas, rectF, a89Var2, viewGroup);
            return;
        }
        if (this.S.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.S.getX(), this.S.getY());
            canvas.clipRect(0.0f, 0.0f, this.S.getWidth(), viewGroup.getHeight() - this.S.getY());
            Drawable background = this.S.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            il5 il5Var = this.K;
            ey9 ey9Var = il5Var != null ? (ey9) ((ll2) il5Var).b : null;
            if (ey9Var != null && ey9Var.getParent() == this.S && ey9Var.getVisibility() == 0 && ey9Var.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && vrf.c(this.g0, this.S, rectF2)) {
                    if (ey9Var.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (ey9Var.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(ey9Var.getX(), ey9Var.getY(), ey9Var.getX() + ey9Var.getWidth(), ey9Var.getY() + ey9Var.getHeight());
                    this.h0.a(canvas, rectF2, ey9Var.getAlpha());
                }
            }
            View view = this.X;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.U.getVisibility() == 0) {
            int M = pm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(jq7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            pv pvVar = this.U;
            mm0.a(pvVar, canvas2, rectF, pvVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void l0() {
        zm0 zm0Var = this.c0;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
        pv pvVar = this.U;
        if (pvVar != null) {
            pvVar.invalidate();
        }
        if (this.I != null) {
            int i = pm.B(getThemedColor(eve.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((qii) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    cu3 cu3Var = this.O;
                    if (cu3Var != null) {
                        cu3Var.P(-1);
                        this.O.M(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                cu3 cu3Var2 = this.O;
                if (cu3Var2 != null) {
                    cu3Var2.P(-16777216);
                    this.O.M(TLObject.FLAG_29);
                }
            }
            L0();
        }
    }

    public final boolean m0() {
        if (r0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = eve.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = md6.M0(2131749189, null);
                    alertDialog$Builder.j(md6.M0(2131751729, null), new be6(this, (byte) 5));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void n0(int i) {
        l9i qzhVar;
        if (this.I == null) {
            return;
        }
        List<pl5> asList = Arrays.asList(new ol5(), new nl5());
        el5 onCreateCircleOptions = ((qii) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        mh2 mh2Var = (mh2) ((o53) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        mh2Var.getClass();
        mh2Var.a = latLng;
        double d = i;
        mh2 mh2Var2 = (mh2) ((o53) onCreateCircleOptions).b;
        mh2Var2.b = d;
        if (A0()) {
            mh2Var2.d = -1771658281;
            mh2Var2.e = 476488663;
        } else {
            mh2Var2.d = -1774024971;
            mh2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (pl5 pl5Var : asList) {
            if (pl5Var instanceof ol5) {
                arrayList.add(new f53(20.0f, (byte) 1));
            } else if (pl5Var instanceof nl5) {
                arrayList.add(new f53(20.0f, (byte) 0));
            }
        }
        mh2Var2.r = arrayList;
        mh2Var2.c = 2.0f;
        t35 t35Var = this.I;
        nf3 nf3Var = t35Var.a;
        nf3Var.getClass();
        try {
            fjh fjhVar = (fjh) nf3Var.b;
            Parcel R = fjhVar.R();
            aug.b(R, mh2Var2);
            Parcel Q = fjhVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = a5i.b;
            if (readStrongBinder == null) {
                qzhVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                qzhVar = queryLocalInterface instanceof l9i ? (l9i) queryLocalInterface : new qzh(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            kh2 kh2Var = new kh2(qzhVar);
            cu3 cu3Var = new cu3(t35Var, kh2Var, (byte) 12);
            t35Var.c.put(kh2Var, cu3Var);
            this.O = cu3Var;
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ry8 ry8Var = this.R;
        if (ry8Var == null) {
            il5 il5Var = this.K;
            if (il5Var == null || ((GLSurfaceView) ((ll2) il5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            ry8Var.a();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, jq7.s);
        jq7.e().b(this, jq7.E4);
        jq7.e().b(this, jq7.F4);
        jq7.e().b(this, jq7.M4);
        n57 n57Var = this.M0;
        if (n57Var != null && n57Var.Q3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, jq7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gm6 gm6Var = this.h0;
        if (gm6Var != null) {
            gm6Var.i = true;
            gm6Var.g = false;
            gm6Var.f();
            gm6Var.d = null;
            gm6Var.e = null;
            gm6Var.f = null;
        }
        jq7.e().n(this, jq7.E4);
        jq7.e().n(this, jq7.F4);
        jq7.e().n(this, jq7.M4);
        getNotificationCenter().n(this, jq7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, jq7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((qg2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            il5 il5Var = this.K;
            if (il5Var != null) {
                ((ll2) il5Var).B();
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        ie6 ie6Var = this.T;
        if (ie6Var != null) {
            ie6Var.F();
        }
        h42 h42Var = this.W;
        if (h42Var != null) {
            h42Var.F();
        }
        ce6 ce6Var = this.T0;
        if (ce6Var != null) {
            pm.r(ce6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            le6 le6Var = (le6) arrayList.get(i);
            ImageReceiver imageReceiver = le6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                le6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        mlf mlfVar;
        super.onLowMemory();
        il5 il5Var = this.K;
        if (il5Var == null || !this.A0 || (mlfVar = (mlf) ((iq2) ((ey9) ((ll2) il5Var).b).b).a) == null) {
            return;
        }
        try {
            n9i n9iVar = (n9i) mlfVar.c;
            n9iVar.V(n9iVar.R(), 6);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        il5 il5Var = this.K;
        if (il5Var != null && this.A0) {
            try {
                ((ll2) il5Var).D();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((qg2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        X0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        pm.C2(getParentActivity(), this.classGuid);
        il5 il5Var = this.K;
        if (il5Var != null && this.A0) {
            try {
                ((ll2) il5Var).E();
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        v0(true);
        if (r0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        ce6 ce6Var = this.T0;
        if (ce6Var != null) {
            pm.r(ce6Var);
            pm.i3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            zja zjaVar = this.r;
            if (zjaVar == null || zjaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(eve.d5));
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((ey9) ((ll2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((ey9) ((ll2) this.K).b).getParent()).removeView((ey9) ((ll2) this.K).b);
            }
        } catch (Exception unused) {
        }
        c6 c6Var = this.S;
        if (c6Var != null) {
            c6Var.addView((ey9) ((ll2) this.K).b, 0, f2i.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((ey9) ((ll2) this.K).b, 0, f2i.e(-1, -1, 51));
        }
    }

    public final Bitmap p0(le6 le6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pm.M(62.0f), pm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, pm.M(62.0f), pm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                md0 md0Var = new md0((ave) null);
                w8d w8dVar = le6Var.c;
                if (w8dVar != null) {
                    md0Var.p(w8dVar);
                } else {
                    jlb jlbVar = le6Var.d;
                    if (jlbVar != null) {
                        md0Var.o(jlbVar);
                    }
                }
                canvas.translate(pm.M(6.0f), pm.M(6.0f));
                md0Var.setBounds(0, 0, pm.M(50.0f), pm.M(50.0f));
                md0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = le6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : le6Var.h.m();
                if (m != null && !m.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(m, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = pm.M(50.0f) / m.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(pm.M(6.0f), pm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(pm.M(6.0f), pm.M(6.0f), pm.M(56.0f), pm.M(56.0f));
                    canvas.drawRoundRect(rectF, pm.M(25.0f), pm.M(25.0f), paint);
                }
                canvas.restore();
                try {
                    canvas.setBitmap(null);
                    return createBitmap;
                } catch (Exception unused) {
                    return createBitmap;
                }
            } catch (Throwable th) {
                th = th;
                bitmap = createBitmap;
                xc4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean r0() {
        return this instanceof vt1;
    }

    public final void s0(ArrayList arrayList) {
        gl5 onCreateLatLngBoundsBuilder = this.q0 ? ((qii) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            a9c a9cVar = (a9c) arrayList.get(i);
            int i2 = a9cVar.date;
            fec fecVar = a9cVar.media;
            int i3 = fecVar.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    dwb dwbVar = fecVar.geo;
                    ((se3) onCreateLatLngBoundsBuilder).i0(new ll5(dwbVar.lat, dwbVar._long));
                }
                i0(a9cVar);
                if (this.c.getVisibility() != 8 && n57.G1(a9cVar.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new xe4((Object) this, (byte) 24)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, pm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.Q3()) {
                try {
                    se3 se3Var = (se3) onCreateLatLngBoundsBuilder;
                    ll5 a = se3Var.c0().a();
                    ll5 H0 = H0(a, 100.0d, 100.0d);
                    se3Var.i0(H0(a, -100.0d, -100.0d));
                    se3Var.i0(H0);
                    r35 c0 = se3Var.c0();
                    if (arrayList.size() > 1) {
                        try {
                            dl5 newCameraUpdateLatLngBounds = ((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(c0, pm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean u0() {
        boolean z;
        boolean z2;
        a9c a9cVar;
        fec fecVar;
        int i;
        boolean z3 = false;
        if (this.I != null) {
            ArrayList arrayList = new ArrayList();
            int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
            ArrayList arrayList2 = this.r0;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                le6 le6Var = (le6) arrayList2.get(i2);
                s35 s35Var = le6Var.e;
                if (s35Var != null && (a9cVar = le6Var.b) != null && (fecVar = a9cVar.media) != null && ((i = fecVar.period) == Integer.MAX_VALUE || a9cVar.date + i > currentTime)) {
                    arrayList.add(s35Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new ll5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    gl5 onCreateLatLngBoundsBuilder = ((qii) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        ll5 ll5Var = (ll5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((se3) onCreateLatLngBoundsBuilder).i0(ll5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = ll5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = ll5Var.b;
                                if (d6 < d3) {
                                    d3 = d6;
                                }
                                if (d6 > d4) {
                                    d4 = d6;
                                }
                                i3++;
                                z3 = z;
                                size2 = i4;
                            } catch (Exception e) {
                                e = e;
                                xc4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            xc4.g(e, z2);
                            return z;
                        }
                    }
                    z = z3;
                    z2 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d - d2) * 6366198.0d;
                    double radians2 = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (radians < 30.0d || radians2 < 30.0d) {
                        se3 se3Var = (se3) onCreateLatLngBoundsBuilder;
                        se3Var.i0(new ll5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        se3Var.i0(new ll5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((qii) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((se3) onCreateLatLngBoundsBuilder).c0(), pm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        if (this.U != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = tm6.B(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = tm6.B(73.0f, measuredHeight, i);
                } else {
                    this.R0 = tm6.B(66.0f, measuredHeight, i);
                }
                je6 je6Var = this.U0;
                if (je6Var != null && je6Var.Y(8) > 0) {
                    this.R0 -= pm.M(200.0f);
                }
                this.f0 = pm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = pm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ey9) ((ll2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    t35 t35Var = this.I;
                    if (t35Var != null) {
                        t35Var.n(pm.M(70.0f), 0, pm.M(70.0f), w0());
                    }
                    ((ey9) ((ll2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (!z) {
                    V0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.Y.g1(0, -pm.M(i2));
                V0(false);
                this.U.post(new vv1(this, i2, b2));
            }
        }
    }

    public final int w0() {
        return pm.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return pm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(n57.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            s0(arrayList);
        }
        if (pth.y(this.p0)) {
            jlb O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (lc2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        tbe tbeVar = new tbe();
        long E0 = n57.E0(this.M0.k);
        tbeVar.peer = getMessagesController().n1(E0);
        tbeVar.limit = 100;
        getConnectionsManager().sendRequest(tbeVar, new ju2(this, E0, (byte) 2));
        return arrayList != null;
    }

    public final UndoView z0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }
}
