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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class lk6 extends e implements ax7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public nr2 F0;
    public j85 G0;
    public boolean H;
    public boolean H0;
    public k85 I;
    public fq5 I0;
    public hq5 J;
    public uj6 J0;
    public mq5 K;
    public rwb K0;
    public hq5 L;
    public rwb L0;
    public boolean M;
    public dc7 M0;
    public float N;
    public boolean N0;
    public ey3 O;
    public boolean O0;
    public double P;
    public hk6 P0;
    public boolean Q;
    public final byte Q0;
    public i79 R;
    public int R0;
    public a6 S;
    public fk6 S0;
    public ck6 T;
    public vj6 T0;
    public ov U;
    public ek6 U0;
    public ch9 V;
    public kd5 V0;
    public y52 W;
    public mdc W0;
    public View X;
    public boolean X0;
    public xb6 Y;
    public boolean Y0;
    public nva Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public in0 c0;
    public nva d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public es6 h0;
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
    public nva r;
    public final ArrayList r0;
    public an5 s;
    public final sp6 s0;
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
    public lk6(int i) {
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
        this.s0 = new sp6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (nm.q.x - a.getCurrentActionBarHeight()) - nm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        nm.b0();
    }

    public static pq5 H0(pq5 pq5Var, double d, double d2) {
        double d3 = pq5Var.a;
        return new pq5(d3 + Math.toDegrees(d / 6366198.0d), pq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        return (getResourceProvider() == null && yle.I.o()) || nm.B(getThemedColor(yle.X5)) < 0.721f;
    }

    public final /* synthetic */ void B0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.W.H(i);
        if (H == null || H.icon == null || this.I == null) {
            return;
        }
        this.N0 = true;
        this.simpleActionBar.y(true);
        boolean equals = "pin".equals(H.icon);
        k85 k85Var = this.I;
        if (equals) {
            e = k85Var.e();
            f = 4.0f;
        } else {
            e = k85Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        k85 k85Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        k3c k3cVar = H.geo;
        k85Var2.b(((jbi) j).newCameraUpdateLatLngZoom(new pq5(k3cVar.lat, k3cVar._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        vj6 vj6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (vj6Var = this.T0) == null) {
            return;
        }
        nm.i3(vj6Var, 5000L);
    }

    public final /* synthetic */ void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, k2d k2dVar, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            Q0(i, 0, k2dVar);
            return;
        }
        yk6 h = getLocationController().h(this.p0);
        if (h != null) {
            xzd xzdVar = new xzd();
            xzdVar.peer = getMessagesController().n1(h.a);
            xzdVar.id = h.b;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            xzdVar.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new x6c((byte) 0);
            Location location = zk6.f(this.currentAccount).s;
            xzdVar.media.geo_point.lat = nm.c0(location.getLatitude());
            xzdVar.media.geo_point._long = nm.c0(location.getLongitude());
            xzdVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = xzdVar.media;
            w6c w6cVar = inputMedia.geo_point;
            if (w6cVar.accuracy_radius != 0) {
                w6cVar.flags |= 1;
            }
            int i2 = h.g;
            int i3 = h.f;
            if (i2 != i3) {
                inputMedia.proximity_notification_radius = i3;
                inputMedia.flags |= 8;
            }
            inputMedia.heading = zk6.e(location);
            TLRPC.InputMedia inputMedia2 = xzdVar.media;
            int i4 = inputMedia2.flags;
            inputMedia2.flags = i4 | 4;
            int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i6 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : h.d + i;
            h.d = i6;
            inputMedia2.period = i6;
            if (i != Integer.MAX_VALUE) {
                i5 = h.c + i;
            }
            h.c = i5;
            inputMedia2.flags = i4 | 6;
            dc7 dc7Var = h.h;
            if (dc7Var != null && (message = dc7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().x1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(xzdVar, null);
            ex7.e().k(ex7.M4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = mk7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (gj3.D(this.p0)) {
            this.s.v(fj6.a0("ProximityTooltioUser", null, 2131746143, faf.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(fj6.M0(2131746144, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        mq5 mq5Var = this.K;
        if (mq5Var == null || (gLSurfaceView = (GLSurfaceView) ((vn2) mq5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new m66(this, gLSurfaceView, (byte) 25));
        return true;
    }

    public final void J0(gk6 gk6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (gk6Var == null || (message = gk6Var.b) == null) {
            dc7 dc7Var = this.M0;
            if (dc7Var != null) {
                k3c k3cVar = dc7Var.k.media.geo;
                d = k3cVar.lat;
                d2 = k3cVar._long;
            } else {
                k3c k3cVar2 = this.K0.geo_point;
                d = k3cVar2.lat;
                d2 = k3cVar2._long;
            }
        } else {
            k3c k3cVar3 = message.media.geo;
            d = k3cVar3.lat;
            d2 = k3cVar3._long;
        }
        boolean z = z21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || r0() || getParentActivity() == null || this.C0 == null || !o0()) {
            return;
        }
        final k2d b2 = gj3.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(qk.B(getParentActivity(), z, b2, new vm7() { // from class: xj6
            @Override // vm7
            public final void a(int i) {
                boolean z2 = z;
                lk6.this.E0(i, b2, z2);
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
            p8a p8aVar = (p8a) ((vn2) this.K).b;
            TextureView textureView2 = (TextureView) t0(p8aVar, TextureView.class);
            this.g0 = textureView2;
            es6 es6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) t0(p8aVar, SurfaceView.class) : null;
            if (es6Var.d != surfaceView2) {
                es6Var.d = surfaceView2;
                es6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof ik6)) {
                    this.g0.setSurfaceTextureListener(new ik6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof ik6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new ik6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        gk6 gk6Var = (gk6) this.s0.f(getUserConfig().e());
        yk6 h = getLocationController().h(this.p0);
        if (gk6Var != null && h != null && gk6Var.b.id == h.b) {
            pq5 pq5Var = new pq5(location.getLatitude(), location.getLongitude());
            gk6Var.e.b(pq5Var);
            j85 j85Var = gk6Var.f;
            if (j85Var != null) {
                j85Var.b(pq5Var);
            }
            if (this.t0 == gk6Var.a) {
                this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gk6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            pq5 pq5Var2 = new pq5(location.getLatitude(), location.getLongitude());
            ck6 ck6Var = this.T;
            if (ck6Var != null) {
                ck6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(pq5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(pq5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        i79 i79Var = this.R;
        if (i79Var != null) {
            i79Var.c(true);
        }
        ey3 ey3Var = this.O;
        if (ey3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            sj2 sj2Var = (sj2) ey3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            sj2Var.getClass();
            try {
                jsh jshVar = (jsh) sj2Var.a;
                Parcel R = jshVar.R();
                smg.b(R, latLng);
                jshVar.V(R, 3);
            } catch (RemoteException e) {
                i3g.k(e);
                return;
            }
        }
        nr2 nr2Var = this.F0;
        if (nr2Var != null) {
            nr2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        in0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(awg.m(getResourceProvider()));
        c.s(nm.M(23.0f));
        c.r(nm.M(6.0f));
        view.setBackground(c);
        u0i.a(view);
    }

    public final void O0(dc7 dc7Var) {
        this.M0 = dc7Var;
        this.p0 = dc7.E0(dc7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(gk6 gk6Var) {
        if (gk6Var.h == null) {
            k2d k2dVar = gk6Var.c;
            bxb bxbVar = gk6Var.d;
            if (k2dVar == null && bxbVar == 0) {
                return;
            }
            sd0 sd0Var = new sd0((ule) null);
            if (k2dVar != null) {
                sd0Var.p(k2dVar);
            } else {
                sd0Var.o(bxbVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new jx3(this, gk6Var, (byte) 24);
            imageReceiver.H();
            if (k2dVar == null) {
                k2dVar = bxbVar;
            }
            imageReceiver.S(k2dVar, sd0Var, null);
            gk6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, k2d k2dVar) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        l3c l3cVar = new l3c();
        tL_messageMediaGeoLive.geo = l3cVar;
        l3cVar.lat = nm.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = nm.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = zk6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.c(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.R.P = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        i79 i79Var = this.R;
        if (i79Var != null) {
            i79Var.a();
        }
        z0().k(0L, 24, Integer.valueOf(i2), k2dVar, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(i63.h).setDuration(420L).withEndAction(new s9f(this, z, (byte) 25)).start();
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
        nr2 nr2Var = this.F0;
        if (nr2Var == null) {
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
                nr2Var = new nr2(new uj6(this, (byte) 3));
                this.F0 = nr2Var;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        nr2Var.a(this.C0);
        nr2 nr2Var2 = this.F0;
        if (nr2Var2.f) {
            return;
        }
        try {
            if (nr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                nr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                nr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    nr2Var2.d = nr2Var2.b.getDefaultSensor(1);
                    nr2Var2.e = nr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = nr2Var2.c;
            if (sensor != null) {
                nr2Var2.b.registerListener(nr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = nr2Var2.d;
                if (sensor2 == null || nr2Var2.e == null) {
                    return;
                }
                nr2Var2.b.registerListener(nr2Var2, sensor2, 1);
                nr2Var2.b.registerListener(nr2Var2, nr2Var2.e, 1);
            }
            nr2Var2.f = true;
            nr2Var2.L = 0L;
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            fq5 onCreateLocationRequest = ((cl2) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((g85) onCreateLocationRequest).c();
            ((g85) this.I0).b();
            ((g85) this.I0).a();
            this.J0 = new uj6(this, (byte) 2);
        }
        try {
            ((cl2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void U0() {
        nr2 nr2Var = this.F0;
        if (nr2Var == null || !nr2Var.f) {
            return;
        }
        nr2Var.f = false;
        nr2Var.x = false;
        try {
            nr2Var.b.unregisterListener(nr2Var);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        ci9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -nm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            mq5 mq5Var = this.K;
            if (i2 <= 0) {
                if (((p8a) ((vn2) mq5Var).b).getVisibility() == 0) {
                    ((p8a) ((vn2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((p8a) ((vn2) mq5Var).b).getVisibility() == 4) {
                ((p8a) ((vn2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((p8a) ((vn2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((zt6.A(53.0f, i2 - this.k0, nm.M(46.0f) + di0.h(this.mSystemInsets.b)) - nm.M(7.0f)) / nm.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - nm.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((p8a) ((vn2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            k85 k85Var = this.I;
            if (k85Var != null) {
                k85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
            }
            ((p8a) ((vn2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        ch9 ch9Var = this.V;
        if (!z) {
            ch9Var.setEmptyView(this.e);
            return;
        }
        ch9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        mq5 mq5Var;
        a6 a6Var;
        es6 es6Var = this.h0;
        if (es6Var == null || (mq5Var = this.K) == null) {
            return;
        }
        p8a p8aVar = (p8a) ((vn2) mq5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (a6Var = this.S) != null && a6Var.getVisibility() == 0 && p8aVar.getParent() != null && p8aVar.getVisibility() == 0;
        if (es6Var.g != z) {
            es6Var.g = z;
            if (z) {
                es6Var.c();
            } else {
                es6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        nr2 nr2Var = this.F0;
        boolean z2 = nr2Var != null && nr2Var.K;
        try {
            j85 j85Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (j85Var == null) {
                cf3 cf3Var = (cf3) ((jbi) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((ft6) cf3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                ft6 ft6Var = (ft6) cf3Var.b;
                ft6Var.r = true;
                ft6Var.e = 0.5f;
                ft6Var.f = 0.5f;
                ft6Var.d = tvg.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(cf3Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                et6 et6Var = j85Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                et6Var.getClass();
                try {
                    lni lniVar = (lni) et6Var.a;
                    Parcel R = lniVar.R();
                    smg.b(R, latLng);
                    lniVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new wr2(e);
                }
            }
            j85 j85Var2 = this.G0;
            if (j85Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    j85Var2.a.a(tvg.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void Z0() {
        TLRPC.MessageMedia messageMedia;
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
            TLRPC.Message message = ((gk6) arrayList.get(i3)).b;
            if (message != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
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
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.h5));
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.Bi));
        hashSet.add(Integer.valueOf(yle.Xi));
        hashSet.add(Integer.valueOf(yle.aj));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.pj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0836, code lost:
    
        if (r32.K0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0838, code lost:
    
        r0 = r32.K0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x083a, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x083c, code lost:
    
        r32.T.S = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0841, code lost:
    
        r0 = r32.M0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0843, code lost:
    
        if (r0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0845, code lost:
    
        r3 = r32.T;
        r3.R = r0;
        r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0832, code lost:
    
        if (r0.Q3() != false) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x076b  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        dc7 dc7Var;
        dc7 dc7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        ck6 ck6Var = this.T;
        if (ck6Var != null) {
            ck6Var.F();
        }
        y52 y52Var = this.W;
        if (y52Var != null) {
            y52Var.F();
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
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ak6(this));
        mva E = this.simpleActionBar.E();
        nva a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, fj6.M0(2131748296, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, fj6.M0(2131745477, null));
        this.d.e(4, R.drawable.msg_hybrid, fj6.M0(2131748917, null));
        this.d.setContentDescription(fj6.M0(2131754834, null));
        rwb rwbVar = this.K0;
        byte b5 = this.Q0;
        if (rwbVar != null) {
            this.simpleActionBar.setTitle(fj6.M0(2131752144, null));
        } else {
            dc7 dc7Var3 = this.M0;
            if (dc7Var3 == null) {
                this.simpleActionBar.setTitle(fj6.M0(2131744979, null));
                if (b5 != 4) {
                    nva a2 = E.a(0, R.drawable.outline_header_search);
                    a2.O();
                    a2.H0 = new s30(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(fj6.M0(2131745365, null));
                    this.r.setContentDescription(fj6.M0(2131745365, null));
                }
            } else if (dc7Var3.Q3()) {
                this.simpleActionBar.setTitle(fj6.M0(2131753919, null));
                nva a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, fj6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(fj6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(fj6.M0(2131744927, null));
                    }
                }
                if (b5 != 3) {
                    nva a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, fj6.M0(2131747328, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, fj6.M0(2131745135, null));
                    }
                    this.Z.setContentDescription(fj6.M0(2131754834, null));
                }
            }
        }
        FrameLayout jk6Var = new jk6(this, context);
        this.fragmentView = jk6Var;
        int i3 = yle.b5;
        ane.h(i3, getResourceProvider(), jk6Var);
        this.k0 = nm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        a6 a6Var = new a6(context, (byte) 23);
        this.S = a6Var;
        a6Var.setBackgroundDrawable(new pc1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, euh.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = euh.e(-1, -2, 83);
        e.bottomMargin = nm.M(1.0f) + nm.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            ane.X(textView, yle.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(nm.o());
            textView.setGravity(17);
            textView.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, euh.e(-2, 58, 1));
            textView.setText(fj6.M0(2131747327, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: qj6
                public final /* synthetic */ lk6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z;
                    k85 k85Var;
                    byte b6 = b3;
                    byte b7 = 3;
                    byte b8 = 4;
                    lk6 lk6Var = this.b;
                    switch (b6) {
                        case 0:
                            lk6Var.t0 = -1L;
                            lk6Var.N0 = true;
                            if (lk6Var.u0()) {
                                lk6Var.u0 = true;
                                lk6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (lk6Var.getParentActivity() != null && lk6Var.C0 != null && lk6Var.o0() && lk6Var.I != null) {
                                an5 an5Var = lk6Var.s;
                                if (an5Var != null) {
                                    an5Var.f(true);
                                }
                                mk7.g1().edit().putInt("proximityhint", 3).commit();
                                yk6 h = lk6Var.getLocationController().h(lk6Var.p0);
                                if (lk6Var.y) {
                                    lk6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    lk6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    ey3 ey3Var = lk6Var.O;
                                    if (ey3Var != null) {
                                        ey3Var.B();
                                        lk6Var.O = null;
                                    }
                                    lk6Var.y = true;
                                    lk6Var.z0().k(0L, 25, 0, null, new vj6(lk6Var, b7), new m66(lk6Var, h, (byte) 26));
                                    break;
                                } else {
                                    ey3 ey3Var2 = lk6Var.O;
                                    byte b9 = 6;
                                    if (ey3Var2 == null) {
                                        lk6Var.p0(500);
                                    } else {
                                        sj2 sj2Var = (sj2) ey3Var2.b;
                                        sj2Var.getClass();
                                        try {
                                            jsh jshVar = (jsh) sj2Var.a;
                                            Parcel Q = jshVar.Q(jshVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            lk6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            i3g.k(e2);
                                            return;
                                        }
                                    }
                                    k2d b22 = gj3.D(lk6Var.p0) ? lk6Var.getMessagesController().b2(Long.valueOf(lk6Var.p0)) : null;
                                    Activity parentActivity = lk6Var.getParentActivity();
                                    uj6 uj6Var = new uj6(lk6Var, b9);
                                    jx3 jx3Var = new jx3(lk6Var, b22, (byte) 25);
                                    vj6 vj6Var = new vj6(lk6Var, b8);
                                    i79 i79Var = new i79(parentActivity);
                                    i79Var.a = null;
                                    i79Var.d = -1;
                                    i79Var.e = false;
                                    i79Var.f = false;
                                    i79Var.h = null;
                                    i79Var.n = new Rect();
                                    i79Var.x = true;
                                    i79Var.J = i63.h;
                                    i79Var.setWillNotDraw(false);
                                    i79Var.U = vj6Var;
                                    i79Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    ane.x(i79Var, mutate, yle.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    i79Var.y = i4;
                                    sn8 sn8Var = new sn8(i79Var.getContext(), (byte) 6);
                                    i79Var.w = sn8Var;
                                    sn8Var.setBackgroundDrawable(mutate);
                                    sn8Var.setPadding(i4, (nm.M(8.0f) + rect.top) - 1, i4, 0);
                                    sn8Var.setVisibility(4);
                                    i79Var.addView(sn8Var, 0, euh.e(-1, -2, 80));
                                    fj6.l();
                                    i79Var.S = fj6.g0.booleanValue();
                                    i79Var.Q = b22;
                                    i79Var.M = uj6Var;
                                    c08 c08Var = new c08(parentActivity, null);
                                    i79Var.K = c08Var;
                                    c08Var.setTextOffset(nm.M(10.0f));
                                    c08Var.setItemCount(5);
                                    c08 c08Var2 = new c08(parentActivity, null);
                                    i79Var.L = c08Var2;
                                    c08Var2.setItemCount(5);
                                    c08Var2.setTextOffset(-nm.M(10.0f));
                                    bk bkVar = new bk(i79Var, parentActivity);
                                    i79Var.T = bkVar;
                                    bkVar.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    bkVar.addView(frameLayout2, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(fj6.M0(2131748362, null));
                                    sh4.w(textView2, yle.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new r52((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    bkVar.addView(linearLayout, euh.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    i79Var.O = textView3;
                                    r87 r87Var = new r87(parentActivity, (byte) 4);
                                    i79Var.N = r87Var;
                                    linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
                                    c08Var.setFormatter(new g79(i79Var, (byte) 0));
                                    c08Var.setMinValue(0);
                                    c08Var.setMaxValue(10);
                                    c08Var.setWrapSelectorWheel(false);
                                    c08Var.setTextOffset(nm.M(20.0f));
                                    g79 g79Var = new g79(i79Var, (byte) 1);
                                    c08Var.setOnValueChangedListener(g79Var);
                                    c08Var2.setMinValue(0);
                                    c08Var2.setMaxValue(10);
                                    c08Var2.setWrapSelectorWheel(false);
                                    c08Var2.setTextOffset(-nm.M(20.0f));
                                    linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                    c08Var2.setFormatter(new g79(i79Var, (byte) 2));
                                    c08Var2.setOnValueChangedListener(g79Var);
                                    c08Var.setValue(0);
                                    c08Var2.setValue(6);
                                    bkVar.addView(frameLayout3, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                    r87Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    r87Var.setGravity(17);
                                    ane.X(r87Var, yle.Bi, null);
                                    r87Var.setTextSize(1, 14.0f);
                                    r87Var.setMaxLines(2);
                                    r87Var.setTypeface(nm.o());
                                    r87Var.setBackgroundDrawable(qle.f(yle.xi, 4.0f));
                                    frameLayout3.addView(r87Var, euh.c(48.0f, -1));
                                    r87Var.setOnClickListener(new rz8(i79Var, jx3Var, (byte) 2));
                                    textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    ane.X(textView3, yle.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, euh.c(48.0f, -1));
                                    sn8Var.addView(bkVar, euh.e(-1, -2, 51));
                                    lk6Var.R = i79Var;
                                    ((FrameLayout) lk6Var.fragmentView).addView(i79Var, euh.c(-1.0f, -1));
                                    i79 i79Var2 = lk6Var.R;
                                    i79Var2.r = false;
                                    AnimatorSet animatorSet = i79Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        i79Var2.s = null;
                                    }
                                    sn8 sn8Var2 = i79Var2.w;
                                    Point point = nm.q;
                                    sn8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (i79Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (i79Var2.r) {
                                        z = true;
                                    } else {
                                        sn8Var2.setVisibility(0);
                                        if (i79Var2.x) {
                                            i79Var2.setLayerType(2, null);
                                        }
                                        sn8Var2.setTranslationY(sn8Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        i79Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(sn8Var2, (Property<sn8, Float>) View.TRANSLATION_Y, 0.0f));
                                        i79Var2.s.setDuration(400L);
                                        i79Var2.s.setStartDelay(20L);
                                        i79Var2.s.setInterpolator(i79Var2.J);
                                        z = true;
                                        i79Var2.s.addListener(new h79(i79Var2, 1 == true ? 1 : 0));
                                        ex7.e().k(101, 512);
                                        i79Var2.s.start();
                                    }
                                    i79Var2.c(z);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                k3c k3cVar = lk6Var.M0.k.media.geo;
                                double d = k3cVar.lat;
                                double d2 = k3cVar._long;
                                lk6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                                return;
                            }
                        default:
                            byte b10 = lk6Var.Q0;
                            Activity parentActivity2 = lk6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (lk6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lk6Var.getParentActivity());
                                    int i5 = yle.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, lk6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, lk6Var.getResourceProvider());
                                    SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746836, null));
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = X2;
                                    alertDialog$Builder.g(fj6.M0(2131746832, null), new uj6(lk6Var, b8));
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    lk6Var.showDialog(zeVar);
                                    break;
                                }
                            } else if (lk6Var.o0() || b10 == 3) {
                                if ((lk6Var.M0 != null && b10 != 3) || lk6Var.K0 != null) {
                                    if (lk6Var.C0 != null && (k85Var = lk6Var.I) != null) {
                                        k85Var.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude()), lk6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (lk6Var.C0 != null && lk6Var.I != null) {
                                    ImageView imageView = lk6Var.a;
                                    int i6 = yle.ej;
                                    ane.s(imageView, i6, lk6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    lk6Var.a.setTag(Integer.valueOf(i6));
                                    lk6Var.T.L(null);
                                    lk6Var.N0 = false;
                                    lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        bwa titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            in0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(awg.m(getResourceProvider()));
            c.s(nm.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (nm.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(nm.M(18.0f), max, nm.M(18.0f), max);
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
        int i4 = yle.ej;
        ule resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(fj6.M0(2131754826, null));
        this.b0.addView(this.a, euh.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: qj6
            public final /* synthetic */ lk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                k85 k85Var;
                byte b6 = b4;
                byte b7 = 3;
                byte b8 = 4;
                lk6 lk6Var = this.b;
                switch (b6) {
                    case 0:
                        lk6Var.t0 = -1L;
                        lk6Var.N0 = true;
                        if (lk6Var.u0()) {
                            lk6Var.u0 = true;
                            lk6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lk6Var.getParentActivity() != null && lk6Var.C0 != null && lk6Var.o0() && lk6Var.I != null) {
                            an5 an5Var = lk6Var.s;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            mk7.g1().edit().putInt("proximityhint", 3).commit();
                            yk6 h = lk6Var.getLocationController().h(lk6Var.p0);
                            if (lk6Var.y) {
                                lk6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lk6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ey3 ey3Var = lk6Var.O;
                                if (ey3Var != null) {
                                    ey3Var.B();
                                    lk6Var.O = null;
                                }
                                lk6Var.y = true;
                                lk6Var.z0().k(0L, 25, 0, null, new vj6(lk6Var, b7), new m66(lk6Var, h, (byte) 26));
                                break;
                            } else {
                                ey3 ey3Var2 = lk6Var.O;
                                byte b9 = 6;
                                if (ey3Var2 == null) {
                                    lk6Var.p0(500);
                                } else {
                                    sj2 sj2Var = (sj2) ey3Var2.b;
                                    sj2Var.getClass();
                                    try {
                                        jsh jshVar = (jsh) sj2Var.a;
                                        Parcel Q = jshVar.Q(jshVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lk6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        i3g.k(e2);
                                        return;
                                    }
                                }
                                k2d b22 = gj3.D(lk6Var.p0) ? lk6Var.getMessagesController().b2(Long.valueOf(lk6Var.p0)) : null;
                                Activity parentActivity = lk6Var.getParentActivity();
                                uj6 uj6Var = new uj6(lk6Var, b9);
                                jx3 jx3Var = new jx3(lk6Var, b22, (byte) 25);
                                vj6 vj6Var = new vj6(lk6Var, b8);
                                i79 i79Var = new i79(parentActivity);
                                i79Var.a = null;
                                i79Var.d = -1;
                                i79Var.e = false;
                                i79Var.f = false;
                                i79Var.h = null;
                                i79Var.n = new Rect();
                                i79Var.x = true;
                                i79Var.J = i63.h;
                                i79Var.setWillNotDraw(false);
                                i79Var.U = vj6Var;
                                i79Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                ane.x(i79Var, mutate, yle.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                i79Var.y = i42;
                                sn8 sn8Var = new sn8(i79Var.getContext(), (byte) 6);
                                i79Var.w = sn8Var;
                                sn8Var.setBackgroundDrawable(mutate);
                                sn8Var.setPadding(i42, (nm.M(8.0f) + rect.top) - 1, i42, 0);
                                sn8Var.setVisibility(4);
                                i79Var.addView(sn8Var, 0, euh.e(-1, -2, 80));
                                fj6.l();
                                i79Var.S = fj6.g0.booleanValue();
                                i79Var.Q = b22;
                                i79Var.M = uj6Var;
                                c08 c08Var = new c08(parentActivity, null);
                                i79Var.K = c08Var;
                                c08Var.setTextOffset(nm.M(10.0f));
                                c08Var.setItemCount(5);
                                c08 c08Var2 = new c08(parentActivity, null);
                                i79Var.L = c08Var2;
                                c08Var2.setItemCount(5);
                                c08Var2.setTextOffset(-nm.M(10.0f));
                                bk bkVar = new bk(i79Var, parentActivity);
                                i79Var.T = bkVar;
                                bkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                bkVar.addView(frameLayout2, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(fj6.M0(2131748362, null));
                                sh4.w(textView2, yle.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new r52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bkVar.addView(linearLayout, euh.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                i79Var.O = textView3;
                                r87 r87Var = new r87(parentActivity, (byte) 4);
                                i79Var.N = r87Var;
                                linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
                                c08Var.setFormatter(new g79(i79Var, (byte) 0));
                                c08Var.setMinValue(0);
                                c08Var.setMaxValue(10);
                                c08Var.setWrapSelectorWheel(false);
                                c08Var.setTextOffset(nm.M(20.0f));
                                g79 g79Var = new g79(i79Var, (byte) 1);
                                c08Var.setOnValueChangedListener(g79Var);
                                c08Var2.setMinValue(0);
                                c08Var2.setMaxValue(10);
                                c08Var2.setWrapSelectorWheel(false);
                                c08Var2.setTextOffset(-nm.M(20.0f));
                                linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                c08Var2.setFormatter(new g79(i79Var, (byte) 2));
                                c08Var2.setOnValueChangedListener(g79Var);
                                c08Var.setValue(0);
                                c08Var2.setValue(6);
                                bkVar.addView(frameLayout3, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                r87Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                r87Var.setGravity(17);
                                ane.X(r87Var, yle.Bi, null);
                                r87Var.setTextSize(1, 14.0f);
                                r87Var.setMaxLines(2);
                                r87Var.setTypeface(nm.o());
                                r87Var.setBackgroundDrawable(qle.f(yle.xi, 4.0f));
                                frameLayout3.addView(r87Var, euh.c(48.0f, -1));
                                r87Var.setOnClickListener(new rz8(i79Var, jx3Var, (byte) 2));
                                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                textView3.setGravity(17);
                                ane.X(textView3, yle.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, euh.c(48.0f, -1));
                                sn8Var.addView(bkVar, euh.e(-1, -2, 51));
                                lk6Var.R = i79Var;
                                ((FrameLayout) lk6Var.fragmentView).addView(i79Var, euh.c(-1.0f, -1));
                                i79 i79Var2 = lk6Var.R;
                                i79Var2.r = false;
                                AnimatorSet animatorSet = i79Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    i79Var2.s = null;
                                }
                                sn8 sn8Var2 = i79Var2.w;
                                Point point = nm.q;
                                sn8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (i79Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (i79Var2.r) {
                                    z = true;
                                } else {
                                    sn8Var2.setVisibility(0);
                                    if (i79Var2.x) {
                                        i79Var2.setLayerType(2, null);
                                    }
                                    sn8Var2.setTranslationY(sn8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    i79Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(sn8Var2, (Property<sn8, Float>) View.TRANSLATION_Y, 0.0f));
                                    i79Var2.s.setDuration(400L);
                                    i79Var2.s.setStartDelay(20L);
                                    i79Var2.s.setInterpolator(i79Var2.J);
                                    z = true;
                                    i79Var2.s.addListener(new h79(i79Var2, 1 == true ? 1 : 0));
                                    ex7.e().k(101, 512);
                                    i79Var2.s.start();
                                }
                                i79Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            k3c k3cVar = lk6Var.M0.k.media.geo;
                            double d = k3cVar.lat;
                            double d2 = k3cVar._long;
                            lk6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = lk6Var.Q0;
                        Activity parentActivity2 = lk6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lk6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lk6Var.getParentActivity());
                                int i5 = yle.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lk6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, lk6Var.getResourceProvider());
                                SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746836, null));
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = X2;
                                alertDialog$Builder.g(fj6.M0(2131746832, null), new uj6(lk6Var, b8));
                                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                lk6Var.showDialog(zeVar);
                                break;
                            }
                        } else if (lk6Var.o0() || b10 == 3) {
                            if ((lk6Var.M0 != null && b10 != 3) || lk6Var.K0 != null) {
                                if (lk6Var.C0 != null && (k85Var = lk6Var.I) != null) {
                                    k85Var.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude()), lk6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (lk6Var.C0 != null && lk6Var.I != null) {
                                ImageView imageView4 = lk6Var.a;
                                int i6 = yle.ej;
                                ane.s(imageView4, i6, lk6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lk6Var.a.setTag(Integer.valueOf(i6));
                                lk6Var.T.L(null);
                                lk6Var.N0 = false;
                                lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude())));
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
        ane.X(this.b, yle.xi, this.resourceProvider);
        this.b.setTypeface(nm.o());
        this.b.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.b.setText(fj6.M0(2131748350, null));
        this.b0.addView(this.b, euh.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: qj6
            public final /* synthetic */ lk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                k85 k85Var;
                byte b6 = b;
                byte b7 = 3;
                byte b8 = 4;
                lk6 lk6Var = this.b;
                switch (b6) {
                    case 0:
                        lk6Var.t0 = -1L;
                        lk6Var.N0 = true;
                        if (lk6Var.u0()) {
                            lk6Var.u0 = true;
                            lk6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lk6Var.getParentActivity() != null && lk6Var.C0 != null && lk6Var.o0() && lk6Var.I != null) {
                            an5 an5Var = lk6Var.s;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            mk7.g1().edit().putInt("proximityhint", 3).commit();
                            yk6 h = lk6Var.getLocationController().h(lk6Var.p0);
                            if (lk6Var.y) {
                                lk6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lk6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ey3 ey3Var = lk6Var.O;
                                if (ey3Var != null) {
                                    ey3Var.B();
                                    lk6Var.O = null;
                                }
                                lk6Var.y = true;
                                lk6Var.z0().k(0L, 25, 0, null, new vj6(lk6Var, b7), new m66(lk6Var, h, (byte) 26));
                                break;
                            } else {
                                ey3 ey3Var2 = lk6Var.O;
                                byte b9 = 6;
                                if (ey3Var2 == null) {
                                    lk6Var.p0(500);
                                } else {
                                    sj2 sj2Var = (sj2) ey3Var2.b;
                                    sj2Var.getClass();
                                    try {
                                        jsh jshVar = (jsh) sj2Var.a;
                                        Parcel Q = jshVar.Q(jshVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lk6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        i3g.k(e2);
                                        return;
                                    }
                                }
                                k2d b22 = gj3.D(lk6Var.p0) ? lk6Var.getMessagesController().b2(Long.valueOf(lk6Var.p0)) : null;
                                Activity parentActivity = lk6Var.getParentActivity();
                                uj6 uj6Var = new uj6(lk6Var, b9);
                                jx3 jx3Var = new jx3(lk6Var, b22, (byte) 25);
                                vj6 vj6Var = new vj6(lk6Var, b8);
                                i79 i79Var = new i79(parentActivity);
                                i79Var.a = null;
                                i79Var.d = -1;
                                i79Var.e = false;
                                i79Var.f = false;
                                i79Var.h = null;
                                i79Var.n = new Rect();
                                i79Var.x = true;
                                i79Var.J = i63.h;
                                i79Var.setWillNotDraw(false);
                                i79Var.U = vj6Var;
                                i79Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                ane.x(i79Var, mutate, yle.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                i79Var.y = i42;
                                sn8 sn8Var = new sn8(i79Var.getContext(), (byte) 6);
                                i79Var.w = sn8Var;
                                sn8Var.setBackgroundDrawable(mutate);
                                sn8Var.setPadding(i42, (nm.M(8.0f) + rect.top) - 1, i42, 0);
                                sn8Var.setVisibility(4);
                                i79Var.addView(sn8Var, 0, euh.e(-1, -2, 80));
                                fj6.l();
                                i79Var.S = fj6.g0.booleanValue();
                                i79Var.Q = b22;
                                i79Var.M = uj6Var;
                                c08 c08Var = new c08(parentActivity, null);
                                i79Var.K = c08Var;
                                c08Var.setTextOffset(nm.M(10.0f));
                                c08Var.setItemCount(5);
                                c08 c08Var2 = new c08(parentActivity, null);
                                i79Var.L = c08Var2;
                                c08Var2.setItemCount(5);
                                c08Var2.setTextOffset(-nm.M(10.0f));
                                bk bkVar = new bk(i79Var, parentActivity);
                                i79Var.T = bkVar;
                                bkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                bkVar.addView(frameLayout2, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(fj6.M0(2131748362, null));
                                sh4.w(textView22, yle.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new r52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bkVar.addView(linearLayout, euh.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                i79Var.O = textView3;
                                r87 r87Var = new r87(parentActivity, (byte) 4);
                                i79Var.N = r87Var;
                                linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
                                c08Var.setFormatter(new g79(i79Var, (byte) 0));
                                c08Var.setMinValue(0);
                                c08Var.setMaxValue(10);
                                c08Var.setWrapSelectorWheel(false);
                                c08Var.setTextOffset(nm.M(20.0f));
                                g79 g79Var = new g79(i79Var, (byte) 1);
                                c08Var.setOnValueChangedListener(g79Var);
                                c08Var2.setMinValue(0);
                                c08Var2.setMaxValue(10);
                                c08Var2.setWrapSelectorWheel(false);
                                c08Var2.setTextOffset(-nm.M(20.0f));
                                linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                c08Var2.setFormatter(new g79(i79Var, (byte) 2));
                                c08Var2.setOnValueChangedListener(g79Var);
                                c08Var.setValue(0);
                                c08Var2.setValue(6);
                                bkVar.addView(frameLayout3, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                r87Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                r87Var.setGravity(17);
                                ane.X(r87Var, yle.Bi, null);
                                r87Var.setTextSize(1, 14.0f);
                                r87Var.setMaxLines(2);
                                r87Var.setTypeface(nm.o());
                                r87Var.setBackgroundDrawable(qle.f(yle.xi, 4.0f));
                                frameLayout3.addView(r87Var, euh.c(48.0f, -1));
                                r87Var.setOnClickListener(new rz8(i79Var, jx3Var, (byte) 2));
                                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                textView3.setGravity(17);
                                ane.X(textView3, yle.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, euh.c(48.0f, -1));
                                sn8Var.addView(bkVar, euh.e(-1, -2, 51));
                                lk6Var.R = i79Var;
                                ((FrameLayout) lk6Var.fragmentView).addView(i79Var, euh.c(-1.0f, -1));
                                i79 i79Var2 = lk6Var.R;
                                i79Var2.r = false;
                                AnimatorSet animatorSet = i79Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    i79Var2.s = null;
                                }
                                sn8 sn8Var2 = i79Var2.w;
                                Point point = nm.q;
                                sn8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (i79Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (i79Var2.r) {
                                    z = true;
                                } else {
                                    sn8Var2.setVisibility(0);
                                    if (i79Var2.x) {
                                        i79Var2.setLayerType(2, null);
                                    }
                                    sn8Var2.setTranslationY(sn8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    i79Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(sn8Var2, (Property<sn8, Float>) View.TRANSLATION_Y, 0.0f));
                                    i79Var2.s.setDuration(400L);
                                    i79Var2.s.setStartDelay(20L);
                                    i79Var2.s.setInterpolator(i79Var2.J);
                                    z = true;
                                    i79Var2.s.addListener(new h79(i79Var2, 1 == true ? 1 : 0));
                                    ex7.e().k(101, 512);
                                    i79Var2.s.start();
                                }
                                i79Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            k3c k3cVar = lk6Var.M0.k.media.geo;
                            double d = k3cVar.lat;
                            double d2 = k3cVar._long;
                            lk6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = lk6Var.Q0;
                        Activity parentActivity2 = lk6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lk6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lk6Var.getParentActivity());
                                int i5 = yle.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lk6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, lk6Var.getResourceProvider());
                                SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746836, null));
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = X2;
                                alertDialog$Builder.g(fj6.M0(2131746832, null), new uj6(lk6Var, b8));
                                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                lk6Var.showDialog(zeVar);
                                break;
                            }
                        } else if (lk6Var.o0() || b10 == 3) {
                            if ((lk6Var.M0 != null && b10 != 3) || lk6Var.K0 != null) {
                                if (lk6Var.C0 != null && (k85Var = lk6Var.I) != null) {
                                    k85Var.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude()), lk6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (lk6Var.C0 != null && lk6Var.I != null) {
                                ImageView imageView4 = lk6Var.a;
                                int i6 = yle.ej;
                                ane.s(imageView4, i6, lk6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lk6Var.a.setTag(Integer.valueOf(i6));
                                lk6Var.T.L(null);
                                lk6Var.N0 = false;
                                lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude())));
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
        ane.s(this.c, yle.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(fj6.M0(2131754842, null));
        this.a0.addView(this.c, euh.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: qj6
            public final /* synthetic */ lk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                k85 k85Var;
                byte b6 = b2;
                byte b7 = 3;
                byte b8 = 4;
                lk6 lk6Var = this.b;
                switch (b6) {
                    case 0:
                        lk6Var.t0 = -1L;
                        lk6Var.N0 = true;
                        if (lk6Var.u0()) {
                            lk6Var.u0 = true;
                            lk6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lk6Var.getParentActivity() != null && lk6Var.C0 != null && lk6Var.o0() && lk6Var.I != null) {
                            an5 an5Var = lk6Var.s;
                            if (an5Var != null) {
                                an5Var.f(true);
                            }
                            mk7.g1().edit().putInt("proximityhint", 3).commit();
                            yk6 h = lk6Var.getLocationController().h(lk6Var.p0);
                            if (lk6Var.y) {
                                lk6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lk6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ey3 ey3Var = lk6Var.O;
                                if (ey3Var != null) {
                                    ey3Var.B();
                                    lk6Var.O = null;
                                }
                                lk6Var.y = true;
                                lk6Var.z0().k(0L, 25, 0, null, new vj6(lk6Var, b7), new m66(lk6Var, h, (byte) 26));
                                break;
                            } else {
                                ey3 ey3Var2 = lk6Var.O;
                                byte b9 = 6;
                                if (ey3Var2 == null) {
                                    lk6Var.p0(500);
                                } else {
                                    sj2 sj2Var = (sj2) ey3Var2.b;
                                    sj2Var.getClass();
                                    try {
                                        jsh jshVar = (jsh) sj2Var.a;
                                        Parcel Q = jshVar.Q(jshVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lk6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        i3g.k(e2);
                                        return;
                                    }
                                }
                                k2d b22 = gj3.D(lk6Var.p0) ? lk6Var.getMessagesController().b2(Long.valueOf(lk6Var.p0)) : null;
                                Activity parentActivity = lk6Var.getParentActivity();
                                uj6 uj6Var = new uj6(lk6Var, b9);
                                jx3 jx3Var = new jx3(lk6Var, b22, (byte) 25);
                                vj6 vj6Var = new vj6(lk6Var, b8);
                                i79 i79Var = new i79(parentActivity);
                                i79Var.a = null;
                                i79Var.d = -1;
                                i79Var.e = false;
                                i79Var.f = false;
                                i79Var.h = null;
                                i79Var.n = new Rect();
                                i79Var.x = true;
                                i79Var.J = i63.h;
                                i79Var.setWillNotDraw(false);
                                i79Var.U = vj6Var;
                                i79Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                ane.x(i79Var, mutate, yle.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                i79Var.y = i42;
                                sn8 sn8Var = new sn8(i79Var.getContext(), (byte) 6);
                                i79Var.w = sn8Var;
                                sn8Var.setBackgroundDrawable(mutate);
                                sn8Var.setPadding(i42, (nm.M(8.0f) + rect.top) - 1, i42, 0);
                                sn8Var.setVisibility(4);
                                i79Var.addView(sn8Var, 0, euh.e(-1, -2, 80));
                                fj6.l();
                                i79Var.S = fj6.g0.booleanValue();
                                i79Var.Q = b22;
                                i79Var.M = uj6Var;
                                c08 c08Var = new c08(parentActivity, null);
                                i79Var.K = c08Var;
                                c08Var.setTextOffset(nm.M(10.0f));
                                c08Var.setItemCount(5);
                                c08 c08Var2 = new c08(parentActivity, null);
                                i79Var.L = c08Var2;
                                c08Var2.setItemCount(5);
                                c08Var2.setTextOffset(-nm.M(10.0f));
                                bk bkVar = new bk(i79Var, parentActivity);
                                i79Var.T = bkVar;
                                bkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                bkVar.addView(frameLayout2, euh.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(fj6.M0(2131748362, null));
                                sh4.w(textView22, yle.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new r52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bkVar.addView(linearLayout, euh.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                i79Var.O = textView3;
                                r87 r87Var = new r87(parentActivity, (byte) 4);
                                i79Var.N = r87Var;
                                linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
                                c08Var.setFormatter(new g79(i79Var, (byte) 0));
                                c08Var.setMinValue(0);
                                c08Var.setMaxValue(10);
                                c08Var.setWrapSelectorWheel(false);
                                c08Var.setTextOffset(nm.M(20.0f));
                                g79 g79Var = new g79(i79Var, (byte) 1);
                                c08Var.setOnValueChangedListener(g79Var);
                                c08Var2.setMinValue(0);
                                c08Var2.setMaxValue(10);
                                c08Var2.setWrapSelectorWheel(false);
                                c08Var2.setTextOffset(-nm.M(20.0f));
                                linearLayout.addView(c08Var2, euh.l(0.5f, 0, ex7.s4));
                                c08Var2.setFormatter(new g79(i79Var, (byte) 2));
                                c08Var2.setOnValueChangedListener(g79Var);
                                c08Var.setValue(0);
                                c08Var2.setValue(6);
                                bkVar.addView(frameLayout3, euh.t(-1, 48, 83, 16, 15, 16, 16));
                                r87Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                r87Var.setGravity(17);
                                ane.X(r87Var, yle.Bi, null);
                                r87Var.setTextSize(1, 14.0f);
                                r87Var.setMaxLines(2);
                                r87Var.setTypeface(nm.o());
                                r87Var.setBackgroundDrawable(qle.f(yle.xi, 4.0f));
                                frameLayout3.addView(r87Var, euh.c(48.0f, -1));
                                r87Var.setOnClickListener(new rz8(i79Var, jx3Var, (byte) 2));
                                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                textView3.setGravity(17);
                                ane.X(textView3, yle.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, euh.c(48.0f, -1));
                                sn8Var.addView(bkVar, euh.e(-1, -2, 51));
                                lk6Var.R = i79Var;
                                ((FrameLayout) lk6Var.fragmentView).addView(i79Var, euh.c(-1.0f, -1));
                                i79 i79Var2 = lk6Var.R;
                                i79Var2.r = false;
                                AnimatorSet animatorSet = i79Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    i79Var2.s = null;
                                }
                                sn8 sn8Var2 = i79Var2.w;
                                Point point = nm.q;
                                sn8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (i79Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (i79Var2.r) {
                                    z = true;
                                } else {
                                    sn8Var2.setVisibility(0);
                                    if (i79Var2.x) {
                                        i79Var2.setLayerType(2, null);
                                    }
                                    sn8Var2.setTranslationY(sn8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    i79Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(sn8Var2, (Property<sn8, Float>) View.TRANSLATION_Y, 0.0f));
                                    i79Var2.s.setDuration(400L);
                                    i79Var2.s.setStartDelay(20L);
                                    i79Var2.s.setInterpolator(i79Var2.J);
                                    z = true;
                                    i79Var2.s.addListener(new h79(i79Var2, 1 == true ? 1 : 0));
                                    ex7.e().k(101, 512);
                                    i79Var2.s.start();
                                }
                                i79Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            k3c k3cVar = lk6Var.M0.k.media.geo;
                            double d = k3cVar.lat;
                            double d2 = k3cVar._long;
                            lk6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = lk6Var.Q0;
                        Activity parentActivity2 = lk6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lk6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lk6Var.getParentActivity());
                                int i5 = yle.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lk6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, lk6Var.getResourceProvider());
                                SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746836, null));
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = X2;
                                alertDialog$Builder.g(fj6.M0(2131746832, null), new uj6(lk6Var, b8));
                                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                lk6Var.showDialog(zeVar);
                                break;
                            }
                        } else if (lk6Var.o0() || b10 == 3) {
                            if ((lk6Var.M0 != null && b10 != 3) || lk6Var.K0 != null) {
                                if (lk6Var.C0 != null && (k85Var = lk6Var.I) != null) {
                                    k85Var.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude()), lk6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (lk6Var.C0 != null && lk6Var.I != null) {
                                ImageView imageView42 = lk6Var.a;
                                int i6 = yle.ej;
                                ane.s(imageView42, i6, lk6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lk6Var.a.setTag(Integer.valueOf(i6));
                                lk6Var.T.L(null);
                                lk6Var.N0 = false;
                                lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        bxb O0 = gj3.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        dc7 dc7Var4 = this.M0;
        if (dc7Var4 != null && dc7Var4.Q3()) {
            dc7 dc7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = dc7Var5.k;
            if (message2.date + dc7.s1(message2).period > currentTime && (!qe2.T(O0) || O0.megagroup)) {
                yk6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (gj3.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                an5 an5Var = new an5(context, 1);
                this.s = an5Var;
                an5Var.setLayerType(i, null);
                an5 an5Var2 = this.s;
                an5Var2.d = 4000L;
                an5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, nm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, euh.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, nm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                jk6Var.addView(this.e, euh.c(-1.0f, -1));
                this.e.setOnTouchListener(new r52((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                ane.s(this.f, yle.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, euh.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = yle.R5;
                ane.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(nm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(fj6.M0(2131747715, null));
                TextView l = y69.l(this.e, this.h, euh.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                ane.X(l, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
                this.e.addView(this.n, euh.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new ov((byte) 28, context, (Object) this);
                in0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                nn0 nn0Var = new nn0(getResourceProvider());
                nn0Var.e = new jz((byte) 23);
                nn0Var.f(-1, 553648127);
                nn0Var.e(0, 0);
                nn0Var.d(372454195, 0);
                float O = nm.O(8.0f);
                float f = -nm.O(0.6666667f);
                nn0Var.n = O;
                nn0Var.r = f;
                nn0Var.f = nm.O(0.55f);
                nn0Var.h = 0.0f;
                c2.q(nn0Var);
                c2.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
                c2.r(nm.M(12.0f));
                this.c0 = c2;
                ov ovVar = this.U;
                ck6 ck6Var2 = new ck6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = ck6Var2;
                ovVar.setAdapter(ck6Var2);
                ov ovVar2 = this.U;
                xb6 xb6Var = new xb6(1, false);
                this.Y = xb6Var;
                ovVar2.setLayoutManager(xb6Var);
                if (this.W0 == null) {
                    this.V0 = new kd5(context, this.resourceProvider);
                    ek6 ek6Var = new ek6(this, context, new gsa(this), this, new dk6(this), getResourceProvider());
                    this.U0 = ek6Var;
                    ane.h(i3, getResourceProvider(), ek6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, euh.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    re3 re3Var = new re3();
                    re3Var.m = false;
                    re3Var.C = false;
                    re3Var.o(i63.h);
                    re3Var.n(350L);
                    this.U.setItemAnimator(re3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                jk6Var.addView(this.U, euh.e(i2, i2, 51));
                dc7Var = this.M0;
                if (dc7Var != null && (message = dc7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    ck6 ck6Var3 = this.T;
                    ck6Var3.L = this.M0.k.media.address;
                    ck6Var3.Q();
                }
                this.U.setOnScrollListener(new zj6(this, b2));
                ((re3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new jx3(this, context, (byte) 23));
                this.U.setOnItemClickListener(new qg9(this) { // from class: tj6
                    public final /* synthetic */ lk6 b;

                    {
                        this.b = this;
                    }

                    @Override // qg9
                    public final void f(int i6, View view) {
                        dc7 dc7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        lk6 lk6Var = this.b;
                        switch (b6) {
                            case 0:
                                lk6Var.t0 = -1L;
                                byte b7 = lk6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (dc7Var6 = lk6Var.M0) != null && (!dc7Var6.Q3() || b7 == 6)) {
                                            k85 k85Var = lk6Var.I;
                                            if (k85Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                k3c k3cVar = lk6Var.M0.k.media.geo;
                                                k85Var.b(((jbi) j).newCameraUpdateLatLngZoom(new pq5(k3cVar.lat, k3cVar._long), lk6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (lk6Var.P0 != null && lk6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                l3c l3cVar = new l3c();
                                                tL_messageMediaGeo.geo = l3cVar;
                                                l3cVar.lat = nm.c0(lk6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = nm.c0(lk6Var.D0.getLongitude());
                                                lk6Var.P0.c(tL_messageMediaGeo, lk6Var.Q0, true, 0, 0L);
                                                lk6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !lk6Var.getLocationController().i(lk6Var.p0) || lk6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !lk6Var.getLocationController().i(lk6Var.p0) || lk6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = lk6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof gk6) {
                                                            gk6 gk6Var = (gk6) I;
                                                            lk6Var.t0 = gk6Var.a;
                                                            if (lk6Var.u0) {
                                                                lk6Var.u0 = false;
                                                                lk6Var.Z0();
                                                            }
                                                            lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gk6Var.e.a(), lk6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        lk6Var.P0.c((TLRPC.TL_messageMediaVenue) I, lk6Var.Q0, true, 0, 0L);
                                                        lk6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!lk6Var.getLocationController().i(lk6Var.p0)) {
                                                    lk6Var.K0(false);
                                                    break;
                                                } else {
                                                    lk6Var.getLocationController().k(lk6Var.p0);
                                                    lk6Var.T.f();
                                                    lk6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                lk6Var.K0(lk6Var.getLocationController().h(lk6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            lk6Var.getLocationController().k(lk6Var.p0);
                                            lk6Var.T.f();
                                            lk6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        k85 k85Var2 = lk6Var.I;
                                        if (k85Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            k3c k3cVar2 = lk6Var.K0.geo_point;
                                            k85Var2.b(((jbi) j2).newCameraUpdateLatLngZoom(new pq5(k3cVar2.lat, k3cVar2._long), lk6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lk6Var.T.I(i6)) != null) {
                                    if (lk6Var.p0 != 0) {
                                        ze[] zeVarArr = {new ze(3, null, lk6Var.getParentActivity())};
                                        itd itdVar = new itd();
                                        itdVar.address = tL_messageMediaVenue.address;
                                        itdVar.channel = lk6Var.getMessagesController().j1(-lk6Var.p0);
                                        x6c x6cVar = new x6c((byte) 0);
                                        itdVar.geo_point = x6cVar;
                                        k3c k3cVar3 = tL_messageMediaVenue.geo;
                                        x6cVar.lat = k3cVar3.lat;
                                        x6cVar._long = k3cVar3._long;
                                        zeVarArr[0].setOnCancelListener(new xu0(lk6Var, lk6Var.getConnectionsManager().sendRequest(itdVar, new oe5(lk6Var, zeVarArr, tL_messageMediaVenue, b9)), b8));
                                        lk6Var.showDialog(zeVarArr[0]);
                                        break;
                                    } else {
                                        lk6Var.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                                        lk6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                lk6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                jk6Var.addView(this.S, jk6Var.indexOfChild(this.U), euh.e(i2, i2, 51));
                mq5 onCreateMapView = ((jbi) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((p8a) ((vn2) onCreateMapView).b).setAlpha(0.0f);
                mq5 mq5Var = this.K;
                vn2 vn2Var = (vn2) mq5Var;
                vn2Var.c = new uj6(this, b);
                vn2Var.d = new uj6(this, b2);
                vn2Var.e = new vj6(this, (byte) 7);
                new Thread(new wj6(this, mq5Var, b2)).start();
                dc7Var2 = this.M0;
                if (dc7Var2 != null) {
                    if (this.K0 == null) {
                        if (O0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, euh.e(62, 76, 49));
                            cg0 cg0Var = new cg0(context);
                            cg0Var.setRoundRadius(nm.M(26.0f));
                            cg0Var.g(O0, new sd0(O0));
                            frameLayout2.addView(cg0Var, euh.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l2 = sh4.l(context, R.drawable.map_pin2);
                            this.S.addView(l2, euh.e(28, 48, 49));
                            this.X = l2;
                        }
                        ch9 ch9Var = new ch9(context, null);
                        this.V = ch9Var;
                        byte b6 = 8;
                        ch9Var.setVisibility(8);
                        this.V.setLayoutManager(new xb6(1, false));
                        y52 y52Var2 = new y52(this, context, getResourceProvider(), b5 == 8);
                        this.W = y52Var2;
                        y52Var2.n = new uj6(this, b6);
                        jk6Var.addView(this.V, euh.e(i2, i2, 51));
                        this.V.setOnScrollListener(new zj6(this, b));
                        this.V.setOnItemClickListener(new qg9(this) { // from class: tj6
                            public final /* synthetic */ lk6 b;

                            {
                                this.b = this;
                            }

                            @Override // qg9
                            public final void f(int i6, View view) {
                                dc7 dc7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                lk6 lk6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        lk6Var.t0 = -1L;
                                        byte b7 = lk6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (dc7Var6 = lk6Var.M0) != null && (!dc7Var6.Q3() || b7 == 6)) {
                                                    k85 k85Var = lk6Var.I;
                                                    if (k85Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        k3c k3cVar = lk6Var.M0.k.media.geo;
                                                        k85Var.b(((jbi) j).newCameraUpdateLatLngZoom(new pq5(k3cVar.lat, k3cVar._long), lk6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (lk6Var.P0 != null && lk6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        l3c l3cVar = new l3c();
                                                        tL_messageMediaGeo.geo = l3cVar;
                                                        l3cVar.lat = nm.c0(lk6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = nm.c0(lk6Var.D0.getLongitude());
                                                        lk6Var.P0.c(tL_messageMediaGeo, lk6Var.Q0, true, 0, 0L);
                                                        lk6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !lk6Var.getLocationController().i(lk6Var.p0) || lk6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !lk6Var.getLocationController().i(lk6Var.p0) || lk6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = lk6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof gk6) {
                                                                    gk6 gk6Var = (gk6) I;
                                                                    lk6Var.t0 = gk6Var.a;
                                                                    if (lk6Var.u0) {
                                                                        lk6Var.u0 = false;
                                                                        lk6Var.Z0();
                                                                    }
                                                                    lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gk6Var.e.a(), lk6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                lk6Var.P0.c((TLRPC.TL_messageMediaVenue) I, lk6Var.Q0, true, 0, 0L);
                                                                lk6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!lk6Var.getLocationController().i(lk6Var.p0)) {
                                                            lk6Var.K0(false);
                                                            break;
                                                        } else {
                                                            lk6Var.getLocationController().k(lk6Var.p0);
                                                            lk6Var.T.f();
                                                            lk6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        lk6Var.K0(lk6Var.getLocationController().h(lk6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    lk6Var.getLocationController().k(lk6Var.p0);
                                                    lk6Var.T.f();
                                                    lk6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                k85 k85Var2 = lk6Var.I;
                                                if (k85Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    k3c k3cVar2 = lk6Var.K0.geo_point;
                                                    k85Var2.b(((jbi) j2).newCameraUpdateLatLngZoom(new pq5(k3cVar2.lat, k3cVar2._long), lk6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lk6Var.T.I(i6)) != null) {
                                            if (lk6Var.p0 != 0) {
                                                ze[] zeVarArr = {new ze(3, null, lk6Var.getParentActivity())};
                                                itd itdVar = new itd();
                                                itdVar.address = tL_messageMediaVenue.address;
                                                itdVar.channel = lk6Var.getMessagesController().j1(-lk6Var.p0);
                                                x6c x6cVar = new x6c((byte) 0);
                                                itdVar.geo_point = x6cVar;
                                                k3c k3cVar3 = tL_messageMediaVenue.geo;
                                                x6cVar.lat = k3cVar3.lat;
                                                x6cVar._long = k3cVar3._long;
                                                zeVarArr[0].setOnCancelListener(new xu0(lk6Var, lk6Var.getConnectionsManager().sendRequest(itdVar, new oe5(lk6Var, zeVarArr, tL_messageMediaVenue, b9)), b8));
                                                lk6Var.showDialog(zeVarArr[0]);
                                                break;
                                            } else {
                                                lk6Var.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                                                lk6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        lk6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        dc7 dc7Var6 = this.M0;
                        if (dc7Var6 != null && b5 == 6) {
                            ck6 ck6Var4 = this.T;
                            ck6Var4.R = dc7Var6;
                            ck6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(nm.M(10.0f));
                            undoViewArr[i6].setTranslationZ(nm.M(5.0f));
                            FrameLayout.LayoutParams d = euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = nm.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = yle.dj;
                            ane.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        di0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        jk6Var.addView(this.navigationBarFadeView, euh.e(i2, 0, 80));
                        baseSimpleGlass.k(jk6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new cd0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        ch9 ch9Var2 = this.V;
                        if (ch9Var2 != null) {
                            this.glassEngine.b(ch9Var2);
                        }
                        if (baseSimpleGlass.h != null && apa.f()) {
                            this.h0 = new es6(new vj6(this, (byte) 2));
                        }
                        l0();
                        W0();
                        return this.fragmentView;
                    }
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        an5 an5Var3 = new an5(context, 1);
        this.s = an5Var3;
        an5Var3.setLayerType(i, null);
        an5 an5Var22 = this.s;
        an5Var22.d = 4000L;
        an5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, nm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, euh.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, nm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        jk6Var.addView(this.e, euh.c(-1.0f, -1));
        this.e.setOnTouchListener(new r52((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        ane.s(this.f, yle.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, euh.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = yle.R5;
        ane.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(nm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(fj6.M0(2131747715, null));
        TextView l3 = y69.l(this.e, this.h, euh.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l3;
        ane.X(l3, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        this.e.addView(this.n, euh.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new ov((byte) 28, context, (Object) this);
        in0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        nn0 nn0Var2 = new nn0(getResourceProvider());
        nn0Var2.e = new jz((byte) 23);
        nn0Var2.f(-1, 553648127);
        nn0Var2.e(0, 0);
        nn0Var2.d(372454195, 0);
        float O2 = nm.O(8.0f);
        float f2 = -nm.O(0.6666667f);
        nn0Var2.n = O2;
        nn0Var2.r = f2;
        nn0Var2.f = nm.O(0.55f);
        nn0Var2.h = 0.0f;
        c22.q(nn0Var2);
        c22.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        c22.r(nm.M(12.0f));
        this.c0 = c22;
        ov ovVar3 = this.U;
        ck6 ck6Var22 = new ck6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = ck6Var22;
        ovVar3.setAdapter(ck6Var22);
        ov ovVar22 = this.U;
        xb6 xb6Var2 = new xb6(1, false);
        this.Y = xb6Var2;
        ovVar22.setLayoutManager(xb6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        jk6Var.addView(this.U, euh.e(i2, i2, 51));
        dc7Var = this.M0;
        if (dc7Var != null) {
            ck6 ck6Var32 = this.T;
            ck6Var32.L = this.M0.k.media.address;
            ck6Var32.Q();
        }
        this.U.setOnScrollListener(new zj6(this, b2));
        ((re3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new jx3(this, context, (byte) 23));
        this.U.setOnItemClickListener(new qg9(this) { // from class: tj6
            public final /* synthetic */ lk6 b;

            {
                this.b = this;
            }

            @Override // qg9
            public final void f(int i62, View view2) {
                dc7 dc7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                lk6 lk6Var = this.b;
                switch (b62) {
                    case 0:
                        lk6Var.t0 = -1L;
                        byte b7 = lk6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (dc7Var62 = lk6Var.M0) != null && (!dc7Var62.Q3() || b7 == 6)) {
                                    k85 k85Var = lk6Var.I;
                                    if (k85Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        k3c k3cVar = lk6Var.M0.k.media.geo;
                                        k85Var.b(((jbi) j).newCameraUpdateLatLngZoom(new pq5(k3cVar.lat, k3cVar._long), lk6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (lk6Var.P0 != null && lk6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        l3c l3cVar = new l3c();
                                        tL_messageMediaGeo.geo = l3cVar;
                                        l3cVar.lat = nm.c0(lk6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = nm.c0(lk6Var.D0.getLongitude());
                                        lk6Var.P0.c(tL_messageMediaGeo, lk6Var.Q0, true, 0, 0L);
                                        lk6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !lk6Var.getLocationController().i(lk6Var.p0) || lk6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !lk6Var.getLocationController().i(lk6Var.p0) || lk6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = lk6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof gk6) {
                                                    gk6 gk6Var = (gk6) I;
                                                    lk6Var.t0 = gk6Var.a;
                                                    if (lk6Var.u0) {
                                                        lk6Var.u0 = false;
                                                        lk6Var.Z0();
                                                    }
                                                    lk6Var.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gk6Var.e.a(), lk6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                lk6Var.P0.c((TLRPC.TL_messageMediaVenue) I, lk6Var.Q0, true, 0, 0L);
                                                lk6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!lk6Var.getLocationController().i(lk6Var.p0)) {
                                            lk6Var.K0(false);
                                            break;
                                        } else {
                                            lk6Var.getLocationController().k(lk6Var.p0);
                                            lk6Var.T.f();
                                            lk6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        lk6Var.K0(lk6Var.getLocationController().h(lk6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    lk6Var.getLocationController().k(lk6Var.p0);
                                    lk6Var.T.f();
                                    lk6Var.finishFragment();
                                    break;
                                }
                            } else {
                                k85 k85Var2 = lk6Var.I;
                                if (k85Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    k3c k3cVar2 = lk6Var.K0.geo_point;
                                    k85Var2.b(((jbi) j2).newCameraUpdateLatLngZoom(new pq5(k3cVar2.lat, k3cVar2._long), lk6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lk6Var.T.I(i62)) != null) {
                            if (lk6Var.p0 != 0) {
                                ze[] zeVarArr = {new ze(3, null, lk6Var.getParentActivity())};
                                itd itdVar = new itd();
                                itdVar.address = tL_messageMediaVenue.address;
                                itdVar.channel = lk6Var.getMessagesController().j1(-lk6Var.p0);
                                x6c x6cVar = new x6c((byte) 0);
                                itdVar.geo_point = x6cVar;
                                k3c k3cVar3 = tL_messageMediaVenue.geo;
                                x6cVar.lat = k3cVar3.lat;
                                x6cVar._long = k3cVar3._long;
                                zeVarArr[0].setOnCancelListener(new xu0(lk6Var, lk6Var.getConnectionsManager().sendRequest(itdVar, new oe5(lk6Var, zeVarArr, tL_messageMediaVenue, b9)), b8));
                                lk6Var.showDialog(zeVarArr[0]);
                                break;
                            } else {
                                lk6Var.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                                lk6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        lk6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        jk6Var.addView(this.S, jk6Var.indexOfChild(this.U), euh.e(i2, i2, 51));
        mq5 onCreateMapView2 = ((jbi) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((p8a) ((vn2) onCreateMapView2).b).setAlpha(0.0f);
        mq5 mq5Var2 = this.K;
        vn2 vn2Var2 = (vn2) mq5Var2;
        vn2Var2.c = new uj6(this, b);
        vn2Var2.d = new uj6(this, b2);
        vn2Var2.e = new vj6(this, (byte) 7);
        new Thread(new wj6(this, mq5Var2, b2)).start();
        dc7Var2 = this.M0;
        if (dc7Var2 != null) {
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ck6 ck6Var;
        ck6 ck6Var2;
        if (i == ex7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ex7.E4) {
            this.n0 = false;
            ck6 ck6Var3 = this.T;
            if (ck6Var3 != null) {
                ck6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == ex7.F4) {
            this.n0 = true;
            ck6 ck6Var4 = this.T;
            if (ck6Var4 != null) {
                ck6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == ex7.M4) {
            ck6 ck6Var5 = this.T;
            if (ck6Var5 != null) {
                ck6Var5.f();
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
                dc7 dc7Var = (dc7) arrayList.get(i3);
                boolean Q3 = dc7Var.Q3();
                TLRPC.Message message = dc7Var.k;
                if (Q3) {
                    k0(message);
                    z = true;
                } else if ((message.action instanceof dfc) && gj3.D(dc7.E0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    ey3 ey3Var = this.O;
                    if (ey3Var != null) {
                        ey3Var.B();
                        this.O = null;
                    }
                }
            }
            if (!z || (ck6Var2 = this.T) == null) {
                return;
            }
            ck6Var2.N(this.r0);
            return;
        }
        if (i == ex7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                dc7 dc7Var2 = (dc7) arrayList2.get(i4);
                if (dc7Var2.Q3()) {
                    TLRPC.Message message2 = dc7Var2.k;
                    ukc ukcVar = message2.from_id;
                    gk6 gk6Var = (gk6) this.s0.f(ukcVar != null ? dc7.G1(ukcVar) : dc7.E0(message2));
                    if (gk6Var != null) {
                        yk6 h = getLocationController().h(longValue);
                        if (h == null || h.b != dc7Var2.j1()) {
                            TLRPC.Message message3 = dc7Var2.k;
                            gk6Var.b = message3;
                            k3c k3cVar = message3.media.geo;
                            pq5 pq5Var = new pq5(k3cVar.lat, k3cVar._long);
                            gk6Var.e.b(pq5Var);
                            if (this.t0 == gk6Var.a) {
                                this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gk6Var.e.a()));
                            }
                            j85 j85Var = gk6Var.f;
                            if (j85Var != null) {
                                j85Var.a();
                                gk6Var.f.b(pq5Var);
                                int i5 = dc7Var2.k.media.heading;
                                if (i5 != 0) {
                                    gk6Var.f.c(i5);
                                    if (!gk6Var.g) {
                                        gk6Var.f.a.a(tvg.b(R.drawable.map_pin_cone2));
                                        gk6Var.g = true;
                                    }
                                } else if (gk6Var.g) {
                                    gk6Var.f.c(0.0f);
                                    gk6Var.f.a.a(tvg.b(R.drawable.map_pin_circle));
                                    gk6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (ck6Var = this.T) != null) {
                ck6Var.f();
                i79 i79Var = this.R;
                if (i79Var != null) {
                    i79Var.c(true);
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
            arrayList.add(new cne(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.oj));
            i++;
        }
        arrayList.add(new cne(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        nva nvaVar = this.r;
        arrayList.add(new cne(nvaVar != null ? nvaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.bj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.cj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.hj));
        arrayList.add(new cne(this.U, 393216, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Wi));
        arrayList.add(new cne(this.U, 393216, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Zi));
        arrayList.add(new cne(this.U, 393248, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Vi));
        arrayList.add(new cne(this.U, 393248, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Yi));
        arrayList.add(new cne(this.U, 196608, new Class[]{al6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return so2.h(getThemedColor(yle.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final gk6 k0(TLRPC.Message message) {
        Location location;
        k3c k3cVar = message.media.geo;
        double d = k3cVar.lat;
        double d2 = k3cVar._long;
        long G1 = dc7.G1(message.from_id);
        sp6 sp6Var = this.s0;
        gk6 gk6Var = (gk6) sp6Var.f(G1);
        if (gk6Var == null) {
            gk6Var = new gk6();
            gk6Var.b = message;
            if (message.from_id instanceof llc) {
                gk6Var.c = getMessagesController().b2(Long.valueOf(gk6Var.b.from_id.user_id));
                gk6Var.a = gk6Var.b.from_id.user_id;
            } else {
                long E0 = dc7.E0(message);
                if (gj3.D(E0)) {
                    gk6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    gk6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                gk6Var.a = E0;
            }
            P0(gk6Var);
            try {
                cf3 cf3Var = (cf3) ((jbi) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ft6 ft6Var = (ft6) cf3Var.b;
                ft6 ft6Var2 = (ft6) cf3Var.b;
                ft6Var.a = new LatLng(d, d2);
                Bitmap q0 = q0(gk6Var);
                if (q0 != null) {
                    ft6Var2.d = tvg.a(q0);
                    ft6Var2.e = 0.5f;
                    ft6Var2.f = 0.8010882f;
                    gk6Var.e = this.I.a(cf3Var);
                    if (!faf.D(gk6Var.c)) {
                        cf3 cf3Var2 = (cf3) ((jbi) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ft6) cf3Var2.b).a = new LatLng(d, d2);
                        ft6 ft6Var3 = (ft6) cf3Var2.b;
                        ft6Var3.r = true;
                        ft6Var3.e = 0.5f;
                        ft6Var3.f = 0.5f;
                        j85 a = this.I.a(cf3Var2);
                        gk6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            gk6Var.f.a.a(tvg.b(R.drawable.map_pin_cone2));
                            gk6Var.g = true;
                        } else {
                            a.c(0.0f);
                            gk6Var.f.a.a(tvg.b(R.drawable.map_pin_circle));
                            gk6Var.g = false;
                        }
                    }
                    this.r0.add(gk6Var);
                    sp6Var.k(gk6Var.a, gk6Var);
                    yk6 h = getLocationController().h(this.p0);
                    if (gk6Var.a == getUserConfig().e() && h != null && gk6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        et6 et6Var = gk6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        et6Var.getClass();
                        try {
                            lni lniVar = (lni) et6Var.a;
                            Parcel R = lniVar.R();
                            smg.b(R, latLng);
                            lniVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new wr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        } else {
            gk6Var.b = message;
            et6 et6Var2 = gk6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            et6Var2.getClass();
            try {
                lni lniVar2 = (lni) et6Var2.a;
                Parcel R2 = lniVar2.R();
                smg.b(R2, latLng2);
                lniVar2.V(R2, 3);
                if (this.t0 == gk6Var.a) {
                    this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gk6Var.e.a()));
                }
            } catch (RemoteException e3) {
                i3g.k(e3);
                return null;
            }
        }
        i79 i79Var = this.R;
        if (i79Var != null) {
            i79Var.c(true);
        }
        Z0();
        return gk6Var;
    }

    public final void l0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        ex5 ex5Var = this.mSystemInsets;
        int i = ex5Var.b;
        int i2 = ex5Var.d;
        FrameLayout frameLayout = this.a0;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = di0.h(i) - nm.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.a0.requestLayout();
            }
        }
        this.U.setClipToPadding(false);
        this.U.setPadding(0, 0, 0, i2);
        ch9 ch9Var = this.V;
        if (ch9Var != null) {
            ch9Var.setClipToPadding(false);
            di0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            v0(false);
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = yle.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ch9 ch9Var = this.V;
        if (ch9Var != null && ch9Var.getVisibility() == 0) {
            ch9 ch9Var2 = this.V;
            vm0.a(ch9Var2, canvas, rectF, ch9Var2, viewGroup);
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
            mq5 mq5Var = this.K;
            p8a p8aVar = mq5Var != null ? (p8a) ((vn2) mq5Var).b : null;
            if (p8aVar != null && p8aVar.getParent() == this.S && p8aVar.getVisibility() == 0 && p8aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && tjf.c(this.g0, this.S, rectF2)) {
                    if (p8aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (p8aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(p8aVar.getX(), p8aVar.getY(), p8aVar.getX() + p8aVar.getWidth(), p8aVar.getY() + p8aVar.getHeight());
                    this.h0.a(canvas, rectF2, p8aVar.getAlpha());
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
            int M = nm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(ex7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ov ovVar = this.U;
            vm0.a(ovVar, canvas2, rectF, ovVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void n0() {
        in0 in0Var = this.c0;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        ov ovVar = this.U;
        if (ovVar != null) {
            ovVar.invalidate();
        }
        if (this.I != null) {
            int i = nm.B(getThemedColor(yle.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((jbi) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    ey3 ey3Var = this.O;
                    if (ey3Var != null) {
                        ey3Var.J(-1);
                        this.O.E(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                ey3 ey3Var2 = this.O;
                if (ey3Var2 != null) {
                    ey3Var2.J(-16777216);
                    this.O.E(TLObject.FLAG_29);
                }
            }
            L0();
        }
    }

    public final boolean o0() {
        if (r0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = yle.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = fj6.M0(2131749189, null);
                    alertDialog$Builder.j(fj6.M0(2131751729, null), new uj6(this, (byte) 5));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        i79 i79Var = this.R;
        if (i79Var == null) {
            mq5 mq5Var = this.K;
            if (mq5Var == null || ((GLSurfaceView) ((vn2) mq5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            i79Var.a();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ex7.s);
        ex7.e().b(this, ex7.E4);
        ex7.e().b(this, ex7.F4);
        ex7.e().b(this, ex7.M4);
        dc7 dc7Var = this.M0;
        if (dc7Var != null && dc7Var.Q3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ex7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es6 es6Var = this.h0;
        if (es6Var != null) {
            es6Var.i = true;
            es6Var.g = false;
            es6Var.f();
            es6Var.d = null;
            es6Var.e = null;
            es6Var.f = null;
        }
        ex7.e().n(this, ex7.E4);
        ex7.e().n(this, ex7.F4);
        ex7.e().n(this, ex7.M4);
        getNotificationCenter().n(this, ex7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ex7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((cl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            mq5 mq5Var = this.K;
            if (mq5Var != null) {
                ((vn2) mq5Var).A();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        ck6 ck6Var = this.T;
        if (ck6Var != null) {
            ck6Var.F();
        }
        y52 y52Var = this.W;
        if (y52Var != null) {
            y52Var.F();
        }
        vj6 vj6Var = this.T0;
        if (vj6Var != null) {
            nm.r(vj6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gk6 gk6Var = (gk6) arrayList.get(i);
            ImageReceiver imageReceiver = gk6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                gk6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        sbg sbgVar;
        super.onLowMemory();
        mq5 mq5Var = this.K;
        if (mq5Var == null || !this.A0 || (sbgVar = (sbg) ((us2) ((p8a) ((vn2) mq5Var).b).b).a) == null) {
            return;
        }
        try {
            e2i e2iVar = (e2i) sbgVar.c;
            e2iVar.V(e2iVar.R(), 6);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        mq5 mq5Var = this.K;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).C();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((cl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        X0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        nm.C2(getParentActivity(), this.classGuid);
        mq5 mq5Var = this.K;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).D();
            } catch (Throwable th) {
                ug4.g(th, true);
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
        vj6 vj6Var = this.T0;
        if (vj6Var != null) {
            nm.r(vj6Var);
            nm.i3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            nva nvaVar = this.r;
            if (nvaVar == null || nvaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(yle.d5));
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((p8a) ((vn2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((p8a) ((vn2) this.K).b).getParent()).removeView((p8a) ((vn2) this.K).b);
            }
        } catch (Exception unused) {
        }
        a6 a6Var = this.S;
        if (a6Var != null) {
            a6Var.addView((p8a) ((vn2) this.K).b, 0, euh.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((p8a) ((vn2) this.K).b, 0, euh.e(-1, -1, 51));
        }
    }

    public final void p0(int i) {
        c2i jshVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<tq5> asList = Arrays.asList(new sq5(), new rq5());
        iq5 onCreateCircleOptions = ((jbi) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        uj2 uj2Var = (uj2) ((zd3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        uj2Var.getClass();
        uj2Var.a = latLng;
        double d = i;
        uj2 uj2Var2 = (uj2) ((zd3) onCreateCircleOptions).b;
        uj2Var2.b = d;
        if (A0()) {
            uj2Var2.d = -1771658281;
            uj2Var2.e = 476488663;
        } else {
            uj2Var2.d = -1774024971;
            uj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (tq5 tq5Var : asList) {
            if (tq5Var instanceof sq5) {
                arrayList.add(new z73(20.0f, (byte) 1));
            } else if (tq5Var instanceof rq5) {
                arrayList.add(new z73(20.0f, (byte) 0));
            }
        }
        uj2Var2.r = arrayList;
        uj2Var2.c = 2.0f;
        k85 k85Var = this.I;
        kf4 kf4Var = k85Var.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.b(R, uj2Var2);
            Parcel Q = ybhVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = txh.b;
            if (readStrongBinder == null) {
                jshVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                jshVar = queryLocalInterface instanceof c2i ? (c2i) queryLocalInterface : new jsh(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            sj2 sj2Var = new sj2(jshVar);
            ey3 ey3Var = new ey3(k85Var, sj2Var, z, (byte) 10);
            k85Var.c.put(sj2Var, ey3Var);
            this.O = ey3Var;
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final Bitmap q0(gk6 gk6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(nm.M(62.0f), nm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, nm.M(62.0f), nm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                sd0 sd0Var = new sd0((ule) null);
                k2d k2dVar = gk6Var.c;
                if (k2dVar != null) {
                    sd0Var.p(k2dVar);
                } else {
                    bxb bxbVar = gk6Var.d;
                    if (bxbVar != null) {
                        sd0Var.o(bxbVar);
                    }
                }
                canvas.translate(nm.M(6.0f), nm.M(6.0f));
                sd0Var.setBounds(0, 0, nm.M(50.0f), nm.M(50.0f));
                sd0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = gk6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : gk6Var.h.m();
                if (m != null && !m.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(m, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = nm.M(50.0f) / m.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(nm.M(6.0f), nm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(nm.M(6.0f), nm.M(6.0f), nm.M(56.0f), nm.M(56.0f));
                    canvas.drawRoundRect(rectF, nm.M(25.0f), nm.M(25.0f), paint);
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
                ug4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean r0() {
        return this instanceof hv1;
    }

    public final void s0(ArrayList arrayList) {
        kq5 onCreateLatLngBoundsBuilder = this.q0 ? ((jbi) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    k3c k3cVar = messageMedia.geo;
                    ((be3) onCreateLatLngBoundsBuilder).w(new pq5(k3cVar.lat, k3cVar._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && dc7.G1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ui4((Object) this, (byte) 24)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, nm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.Q3()) {
                try {
                    be3 be3Var = (be3) onCreateLatLngBoundsBuilder;
                    pq5 a = be3Var.s().a();
                    pq5 H0 = H0(a, 100.0d, 100.0d);
                    be3Var.w(H0(a, -100.0d, -100.0d));
                    be3Var.w(H0);
                    i85 s = be3Var.s();
                    if (arrayList.size() > 1) {
                        try {
                            hq5 newCameraUpdateLatLngBounds = ((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(s, nm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i;
        boolean z3 = false;
        if (this.I != null) {
            ArrayList arrayList = new ArrayList();
            int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
            ArrayList arrayList2 = this.r0;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                gk6 gk6Var = (gk6) arrayList2.get(i2);
                j85 j85Var = gk6Var.e;
                if (j85Var != null && (message = gk6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(j85Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new pq5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    kq5 onCreateLatLngBoundsBuilder = ((jbi) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        pq5 pq5Var = (pq5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((be3) onCreateLatLngBoundsBuilder).w(pq5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = pq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = pq5Var.b;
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
                                ug4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ug4.g(e, z2);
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
                        be3 be3Var = (be3) onCreateLatLngBoundsBuilder;
                        be3Var.w(new pq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        be3Var.w(new pq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((be3) onCreateLatLngBoundsBuilder).s(), nm.M(60.0f)));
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
                    this.R0 = zt6.A(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = zt6.A(73.0f, measuredHeight, i);
                } else {
                    this.R0 = zt6.A(66.0f, measuredHeight, i);
                }
                ek6 ek6Var = this.U0;
                if (ek6Var != null && ek6Var.Y(8) > 0) {
                    this.R0 -= nm.M(200.0f);
                }
                this.f0 = nm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = nm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((p8a) ((vn2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    k85 k85Var = this.I;
                    if (k85Var != null) {
                        k85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
                    }
                    ((p8a) ((vn2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (!z) {
                    V0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.Y.g1(0, -nm.M(i2));
                V0(false);
                this.U.post(new jx1(this, i2, b2));
            }
        }
    }

    public final int w0() {
        return nm.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return nm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(dc7.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            s0(arrayList);
        }
        if (gj3.y(this.p0)) {
            bxb O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (qe2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        n2e n2eVar = new n2e();
        long E0 = dc7.E0(this.M0.k);
        n2eVar.peer = getMessagesController().n1(E0);
        n2eVar.limit = 100;
        getConnectionsManager().sendRequest(n2eVar, new ww2(this, E0, (byte) 2));
        return arrayList != null;
    }

    public final UndoView z0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }
}
