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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class qj6 extends e implements uv7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public mr2 F0;
    public i85 G0;
    public boolean H;
    public boolean H0;
    public j85 I;
    public dq5 I0;
    public fq5 J;
    public zi6 J0;
    public kq5 K;
    public jub K0;
    public fq5 L;
    public jub L0;
    public boolean M;
    public xa7 M0;
    public float N;
    public boolean N0;
    public dy3 O;
    public boolean O0;
    public double P;
    public mj6 P0;
    public boolean Q;
    public final byte Q0;
    public q59 R;
    public int R0;
    public a6 S;
    public kj6 S0;
    public hj6 T;
    public aj6 T0;
    public ov U;
    public jj6 U0;
    public kf9 V;
    public id5 V0;
    public x52 W;
    public uac W0;
    public View X;
    public boolean X0;
    public tb6 Y;
    public boolean Y0;
    public tta Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public in0 c0;
    public tta d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public er6 h0;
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
    public tta r;
    public final ArrayList r0;
    public ym5 s;
    public final xo6 s0;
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
    public qj6(int i) {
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
        this.s0 = new xo6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (nm.q.x - a.getCurrentActionBarHeight()) - nm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        nm.b0();
    }

    public static nq5 H0(nq5 nq5Var, double d, double d2) {
        double d3 = nq5Var.a;
        return new nq5(d3 + Math.toDegrees(d / 6366198.0d), nq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        return (getResourceProvider() == null && aje.I.o()) || nm.B(getThemedColor(aje.X5)) < 0.721f;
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
        j85 j85Var = this.I;
        if (equals) {
            e = j85Var.e();
            f = 4.0f;
        } else {
            e = j85Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        j85 j85Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        t0c t0cVar = H.geo;
        j85Var2.b(((q7i) j).newCameraUpdateLatLngZoom(new nq5(t0cVar.lat, t0cVar._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        aj6 aj6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (aj6Var = this.T0) == null) {
            return;
        }
        nm.i3(aj6Var, 5000L);
    }

    public final /* synthetic */ void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, qzc qzcVar, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            Q0(i, 0, qzcVar);
            return;
        }
        dk6 h = getLocationController().h(this.p0);
        if (h != null) {
            cxd cxdVar = new cxd();
            cxdVar.peer = getMessagesController().n1(h.a);
            cxdVar.id = h.b;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            cxdVar.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new g4c((byte) 0);
            Location location = ek6.f(this.currentAccount).s;
            cxdVar.media.geo_point.lat = nm.c0(location.getLatitude());
            cxdVar.media.geo_point._long = nm.c0(location.getLongitude());
            cxdVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = cxdVar.media;
            f4c f4cVar = inputMedia.geo_point;
            if (f4cVar.accuracy_radius != 0) {
                f4cVar.flags |= 1;
            }
            int i2 = h.g;
            int i3 = h.f;
            if (i2 != i3) {
                inputMedia.proximity_notification_radius = i3;
                inputMedia.flags |= 8;
            }
            inputMedia.heading = ek6.e(location);
            TLRPC.InputMedia inputMedia2 = cxdVar.media;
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
            xa7 xa7Var = h.h;
            if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().w1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(cxdVar, null);
            yv7.e().k(yv7.M4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = gj7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (fj3.D(this.p0)) {
            this.s.v(ki6.a0("ProximityTooltioUser", null, 2131746176, n6f.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(ki6.M0(2131746177, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        kq5 kq5Var = this.K;
        if (kq5Var == null || (gLSurfaceView = (GLSurfaceView) ((un2) kq5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new j66(this, gLSurfaceView, (byte) 23));
        return true;
    }

    public final void J0(lj6 lj6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (lj6Var == null || (message = lj6Var.b) == null) {
            xa7 xa7Var = this.M0;
            if (xa7Var != null) {
                t0c t0cVar = xa7Var.k.media.geo;
                d = t0cVar.lat;
                d2 = t0cVar._long;
            } else {
                t0c t0cVar2 = this.K0.geo_point;
                d = t0cVar2.lat;
                d2 = t0cVar2._long;
            }
        } else {
            t0c t0cVar3 = message.media.geo;
            d = t0cVar3.lat;
            d2 = t0cVar3._long;
        }
        boolean z = y21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || r0() || getParentActivity() == null || this.C0 == null || !o0()) {
            return;
        }
        final qzc b2 = fj3.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(qk.B(getParentActivity(), z, b2, new ql7() { // from class: cj6
            @Override // ql7
            public final void a(int i) {
                boolean z2 = z;
                qj6.this.E0(i, b2, z2);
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
            u6a u6aVar = (u6a) ((un2) this.K).b;
            TextureView textureView2 = (TextureView) t0(u6aVar, TextureView.class);
            this.g0 = textureView2;
            er6 er6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) t0(u6aVar, SurfaceView.class) : null;
            if (er6Var.d != surfaceView2) {
                er6Var.d = surfaceView2;
                er6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof nj6)) {
                    this.g0.setSurfaceTextureListener(new nj6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof nj6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new nj6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        lj6 lj6Var = (lj6) this.s0.f(getUserConfig().e());
        dk6 h = getLocationController().h(this.p0);
        if (lj6Var != null && h != null && lj6Var.b.id == h.b) {
            nq5 nq5Var = new nq5(location.getLatitude(), location.getLongitude());
            lj6Var.e.b(nq5Var);
            i85 i85Var = lj6Var.f;
            if (i85Var != null) {
                i85Var.b(nq5Var);
            }
            if (this.t0 == lj6Var.a) {
                this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lj6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            nq5 nq5Var2 = new nq5(location.getLatitude(), location.getLongitude());
            hj6 hj6Var = this.T;
            if (hj6Var != null) {
                hj6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(nq5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(nq5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        q59 q59Var = this.R;
        if (q59Var != null) {
            q59Var.c(true);
        }
        dy3 dy3Var = this.O;
        if (dy3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            rj2 rj2Var = (rj2) dy3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            rj2Var.getClass();
            try {
                poh pohVar = (poh) rj2Var.a;
                Parcel R = pohVar.R();
                yig.b(R, latLng);
                pohVar.V(R, 3);
            } catch (RemoteException e) {
                i1g.i(e);
                return;
            }
        }
        mr2 mr2Var = this.F0;
        if (mr2Var != null) {
            mr2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        in0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(ksg.m(getResourceProvider()));
        c.s(nm.M(23.0f));
        c.r(nm.M(6.0f));
        view.setBackground(c);
        cxh.a(view);
    }

    public final void O0(xa7 xa7Var) {
        this.M0 = xa7Var;
        this.p0 = xa7.E0(xa7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(lj6 lj6Var) {
        if (lj6Var.h == null) {
            qzc qzcVar = lj6Var.c;
            tub tubVar = lj6Var.d;
            if (qzcVar == null && tubVar == 0) {
                return;
            }
            sd0 sd0Var = new sd0((wie) null);
            if (qzcVar != null) {
                sd0Var.p(qzcVar);
            } else {
                sd0Var.o(tubVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new ix3(this, lj6Var, (byte) 23);
            imageReceiver.H();
            if (qzcVar == null) {
                qzcVar = tubVar;
            }
            imageReceiver.S(qzcVar, sd0Var, null);
            lj6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, qzc qzcVar) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        u0c u0cVar = new u0c();
        tL_messageMediaGeoLive.geo = u0cVar;
        u0cVar.lat = nm.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = nm.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = ek6.e(this.C0);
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
        q59 q59Var = this.R;
        if (q59Var != null) {
            q59Var.a();
        }
        z0().k(0L, 24, Integer.valueOf(i2), qzcVar, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(h63.h).setDuration(420L).withEndAction(new a6f(this, z, (byte) 24)).start();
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
        mr2 mr2Var = this.F0;
        if (mr2Var == null) {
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
                mr2Var = new mr2(new zi6(this, (byte) 3));
                this.F0 = mr2Var;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        mr2Var.a(this.C0);
        mr2 mr2Var2 = this.F0;
        if (mr2Var2.f) {
            return;
        }
        try {
            if (mr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                mr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                mr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    mr2Var2.d = mr2Var2.b.getDefaultSensor(1);
                    mr2Var2.e = mr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = mr2Var2.c;
            if (sensor != null) {
                mr2Var2.b.registerListener(mr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = mr2Var2.d;
                if (sensor2 == null || mr2Var2.e == null) {
                    return;
                }
                mr2Var2.b.registerListener(mr2Var2, sensor2, 1);
                mr2Var2.b.registerListener(mr2Var2, mr2Var2.e, 1);
            }
            mr2Var2.f = true;
            mr2Var2.L = 0L;
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            dq5 onCreateLocationRequest = ((bl2) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((f85) onCreateLocationRequest).c();
            ((f85) this.I0).b();
            ((f85) this.I0).a();
            this.J0 = new zi6(this, (byte) 2);
        }
        try {
            ((bl2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void U0() {
        mr2 mr2Var = this.F0;
        if (mr2Var == null || !mr2Var.f) {
            return;
        }
        mr2Var.f = false;
        mr2Var.x = false;
        try {
            mr2Var.b.unregisterListener(mr2Var);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        kg9 N = this.U.N(0);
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
            kq5 kq5Var = this.K;
            if (i2 <= 0) {
                if (((u6a) ((un2) kq5Var).b).getVisibility() == 0) {
                    ((u6a) ((un2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((u6a) ((un2) kq5Var).b).getVisibility() == 4) {
                ((u6a) ((un2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((u6a) ((un2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ss6.A(53.0f, i2 - this.k0, nm.M(46.0f) + di0.h(this.mSystemInsets.b)) - nm.M(7.0f)) / nm.M(48.0f));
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
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((u6a) ((un2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            j85 j85Var = this.I;
            if (j85Var != null) {
                j85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
            }
            ((u6a) ((un2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        kf9 kf9Var = this.V;
        if (!z) {
            kf9Var.setEmptyView(this.e);
            return;
        }
        kf9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        kq5 kq5Var;
        a6 a6Var;
        er6 er6Var = this.h0;
        if (er6Var == null || (kq5Var = this.K) == null) {
            return;
        }
        u6a u6aVar = (u6a) ((un2) kq5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (a6Var = this.S) != null && a6Var.getVisibility() == 0 && u6aVar.getParent() != null && u6aVar.getVisibility() == 0;
        if (er6Var.g != z) {
            er6Var.g = z;
            if (z) {
                er6Var.c();
            } else {
                er6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        mr2 mr2Var = this.F0;
        boolean z2 = mr2Var != null && mr2Var.K;
        try {
            i85 i85Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (i85Var == null) {
                bf3 bf3Var = (bf3) ((q7i) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((yr6) bf3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                yr6 yr6Var = (yr6) bf3Var.b;
                yr6Var.r = true;
                yr6Var.e = 0.5f;
                yr6Var.f = 0.5f;
                yr6Var.d = zrg.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(bf3Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                xr6 xr6Var = i85Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                xr6Var.getClass();
                try {
                    rji rjiVar = (rji) xr6Var.a;
                    Parcel R = rjiVar.R();
                    yig.b(R, latLng);
                    rjiVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new vr2(e);
                }
            }
            i85 i85Var2 = this.G0;
            if (i85Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    i85Var2.a.a(zrg.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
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
            TLRPC.Message message = ((lj6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.h5));
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.V6));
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
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.pj));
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
    
        if (r0.P3() != false) goto L128;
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
        xa7 xa7Var;
        xa7 xa7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        hj6 hj6Var = this.T;
        if (hj6Var != null) {
            hj6Var.F();
        }
        x52 x52Var = this.W;
        if (x52Var != null) {
            x52Var.F();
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
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fj6(this));
        sta E = this.simpleActionBar.E();
        tta a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, ki6.M0(2131748329, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, ki6.M0(2131745510, null));
        this.d.e(4, R.drawable.msg_hybrid, ki6.M0(2131748917, null));
        this.d.setContentDescription(ki6.M0(2131754834, null));
        jub jubVar = this.K0;
        byte b5 = this.Q0;
        if (jubVar != null) {
            this.simpleActionBar.setTitle(ki6.M0(2131752144, null));
        } else {
            xa7 xa7Var3 = this.M0;
            if (xa7Var3 == null) {
                this.simpleActionBar.setTitle(ki6.M0(2131745012, null));
                if (b5 != 4) {
                    tta a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.H0 = new s30(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(ki6.M0(2131745398, null));
                    this.r.setContentDescription(ki6.M0(2131745398, null));
                }
            } else if (xa7Var3.P3()) {
                this.simpleActionBar.setTitle(ki6.M0(2131753919, null));
                tta a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, ki6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(ki6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(ki6.M0(2131744960, null));
                    }
                }
                if (b5 != 3) {
                    tta a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, ki6.M0(2131747361, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, ki6.M0(2131745168, null));
                    }
                    this.Z.setContentDescription(ki6.M0(2131754834, null));
                }
            }
        }
        FrameLayout oj6Var = new oj6(this, context);
        this.fragmentView = oj6Var;
        int i3 = aje.b5;
        cke.h(i3, getResourceProvider(), oj6Var);
        this.k0 = nm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        a6 a6Var = new a6(context, (byte) 23);
        this.S = a6Var;
        a6Var.setBackgroundDrawable(new oc1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, nqh.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = nqh.e(-1, -2, 83);
        e.bottomMargin = nm.M(1.0f) + nm.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            cke.X(textView, aje.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(nm.o());
            textView.setGravity(17);
            textView.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, nqh.e(-2, 58, 1));
            textView.setText(ki6.M0(2131747360, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: vi6
                public final /* synthetic */ qj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z;
                    j85 j85Var;
                    byte b6 = b3;
                    byte b7 = 3;
                    byte b8 = 4;
                    qj6 qj6Var = this.b;
                    switch (b6) {
                        case 0:
                            qj6Var.t0 = -1L;
                            qj6Var.N0 = true;
                            if (qj6Var.u0()) {
                                qj6Var.u0 = true;
                                qj6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (qj6Var.getParentActivity() != null && qj6Var.C0 != null && qj6Var.o0() && qj6Var.I != null) {
                                ym5 ym5Var = qj6Var.s;
                                if (ym5Var != null) {
                                    ym5Var.f(true);
                                }
                                gj7.g1().edit().putInt("proximityhint", 3).commit();
                                dk6 h = qj6Var.getLocationController().h(qj6Var.p0);
                                if (qj6Var.y) {
                                    qj6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    qj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    dy3 dy3Var = qj6Var.O;
                                    if (dy3Var != null) {
                                        dy3Var.B();
                                        qj6Var.O = null;
                                    }
                                    qj6Var.y = true;
                                    qj6Var.z0().k(0L, 25, 0, null, new aj6(qj6Var, b7), new j66(qj6Var, h, (byte) 24));
                                    break;
                                } else {
                                    dy3 dy3Var2 = qj6Var.O;
                                    byte b9 = 6;
                                    if (dy3Var2 == null) {
                                        qj6Var.p0(500);
                                    } else {
                                        rj2 rj2Var = (rj2) dy3Var2.b;
                                        rj2Var.getClass();
                                        try {
                                            poh pohVar = (poh) rj2Var.a;
                                            Parcel Q = pohVar.Q(pohVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            qj6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            i1g.i(e2);
                                            return;
                                        }
                                    }
                                    qzc b22 = fj3.D(qj6Var.p0) ? qj6Var.getMessagesController().b2(Long.valueOf(qj6Var.p0)) : null;
                                    Activity parentActivity = qj6Var.getParentActivity();
                                    zi6 zi6Var = new zi6(qj6Var, b9);
                                    ix3 ix3Var = new ix3(qj6Var, b22, (byte) 24);
                                    aj6 aj6Var = new aj6(qj6Var, b8);
                                    q59 q59Var = new q59(parentActivity);
                                    q59Var.a = null;
                                    q59Var.d = -1;
                                    q59Var.e = false;
                                    q59Var.f = false;
                                    q59Var.h = null;
                                    q59Var.n = new Rect();
                                    q59Var.x = true;
                                    q59Var.J = h63.h;
                                    q59Var.setWillNotDraw(false);
                                    q59Var.U = aj6Var;
                                    q59Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    cke.x(q59Var, mutate, aje.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    q59Var.y = i4;
                                    am8 am8Var = new am8(q59Var.getContext(), (byte) 6);
                                    q59Var.w = am8Var;
                                    am8Var.setBackgroundDrawable(mutate);
                                    am8Var.setPadding(i4, (nm.M(8.0f) + rect.top) - 1, i4, 0);
                                    am8Var.setVisibility(4);
                                    q59Var.addView(am8Var, 0, nqh.e(-1, -2, 80));
                                    ki6.l();
                                    q59Var.S = ki6.g0.booleanValue();
                                    q59Var.Q = b22;
                                    q59Var.M = zi6Var;
                                    wy7 wy7Var = new wy7(parentActivity, null);
                                    q59Var.K = wy7Var;
                                    wy7Var.setTextOffset(nm.M(10.0f));
                                    wy7Var.setItemCount(5);
                                    wy7 wy7Var2 = new wy7(parentActivity, null);
                                    q59Var.L = wy7Var2;
                                    wy7Var2.setItemCount(5);
                                    wy7Var2.setTextOffset(-nm.M(10.0f));
                                    bk bkVar = new bk(q59Var, parentActivity);
                                    q59Var.T = bkVar;
                                    bkVar.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    bkVar.addView(frameLayout2, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(ki6.M0(2131748395, null));
                                    rh4.w(textView2, aje.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new q52((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    bkVar.addView(linearLayout, nqh.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    q59Var.O = textView3;
                                    l77 l77Var = new l77(parentActivity, (byte) 4);
                                    q59Var.N = l77Var;
                                    linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                                    wy7Var.setFormatter(new o59(q59Var, (byte) 0));
                                    wy7Var.setMinValue(0);
                                    wy7Var.setMaxValue(10);
                                    wy7Var.setWrapSelectorWheel(false);
                                    wy7Var.setTextOffset(nm.M(20.0f));
                                    o59 o59Var = new o59(q59Var, (byte) 1);
                                    wy7Var.setOnValueChangedListener(o59Var);
                                    wy7Var2.setMinValue(0);
                                    wy7Var2.setMaxValue(10);
                                    wy7Var2.setWrapSelectorWheel(false);
                                    wy7Var2.setTextOffset(-nm.M(20.0f));
                                    linearLayout.addView(wy7Var2, nqh.l(0.5f, 0, yv7.s4));
                                    wy7Var2.setFormatter(new o59(q59Var, (byte) 2));
                                    wy7Var2.setOnValueChangedListener(o59Var);
                                    wy7Var.setValue(0);
                                    wy7Var2.setValue(6);
                                    bkVar.addView(frameLayout3, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                                    l77Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    l77Var.setGravity(17);
                                    cke.X(l77Var, aje.Bi, null);
                                    l77Var.setTextSize(1, 14.0f);
                                    l77Var.setMaxLines(2);
                                    l77Var.setTypeface(nm.o());
                                    l77Var.setBackgroundDrawable(sie.f(aje.xi, 4.0f));
                                    frameLayout3.addView(l77Var, nqh.c(48.0f, -1));
                                    l77Var.setOnClickListener(new zx8(q59Var, ix3Var, (byte) 2));
                                    textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    cke.X(textView3, aje.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, nqh.c(48.0f, -1));
                                    am8Var.addView(bkVar, nqh.e(-1, -2, 51));
                                    qj6Var.R = q59Var;
                                    ((FrameLayout) qj6Var.fragmentView).addView(q59Var, nqh.c(-1.0f, -1));
                                    q59 q59Var2 = qj6Var.R;
                                    q59Var2.r = false;
                                    AnimatorSet animatorSet = q59Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        q59Var2.s = null;
                                    }
                                    am8 am8Var2 = q59Var2.w;
                                    Point point = nm.q;
                                    am8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (q59Var2.r) {
                                        z = true;
                                    } else {
                                        am8Var2.setVisibility(0);
                                        if (q59Var2.x) {
                                            q59Var2.setLayerType(2, null);
                                        }
                                        am8Var2.setTranslationY(am8Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        q59Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(am8Var2, (Property<am8, Float>) View.TRANSLATION_Y, 0.0f));
                                        q59Var2.s.setDuration(400L);
                                        q59Var2.s.setStartDelay(20L);
                                        q59Var2.s.setInterpolator(q59Var2.J);
                                        z = true;
                                        q59Var2.s.addListener(new p59(q59Var2, 1 == true ? 1 : 0));
                                        yv7.e().k(101, 512);
                                        q59Var2.s.start();
                                    }
                                    q59Var2.c(z);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                t0c t0cVar = qj6Var.M0.k.media.geo;
                                double d = t0cVar.lat;
                                double d2 = t0cVar._long;
                                qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                                return;
                            }
                        default:
                            byte b10 = qj6Var.Q0;
                            Activity parentActivity2 = qj6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (qj6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                                    int i5 = aje.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, qj6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, qj6Var.getResourceProvider());
                                    SpannableStringBuilder X2 = nm.X2(ki6.M0(2131746869, null));
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = X2;
                                    alertDialog$Builder.g(ki6.M0(2131746865, null), new zi6(qj6Var, b8));
                                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                    qj6Var.showDialog(zeVar);
                                    break;
                                }
                            } else if (qj6Var.o0() || b10 == 3) {
                                if ((qj6Var.M0 != null && b10 != 3) || qj6Var.K0 != null) {
                                    if (qj6Var.C0 != null && (j85Var = qj6Var.I) != null) {
                                        j85Var.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude()), qj6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (qj6Var.C0 != null && qj6Var.I != null) {
                                    ImageView imageView = qj6Var.a;
                                    int i6 = aje.ej;
                                    cke.s(imageView, i6, qj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    qj6Var.a.setTag(Integer.valueOf(i6));
                                    qj6Var.T.L(null);
                                    qj6Var.N0 = false;
                                    qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        hua titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            in0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(ksg.m(getResourceProvider()));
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
        int i4 = aje.ej;
        wie resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(ki6.M0(2131754826, null));
        this.b0.addView(this.a, nqh.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: vi6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                j85 j85Var;
                byte b6 = b4;
                byte b7 = 3;
                byte b8 = 4;
                qj6 qj6Var = this.b;
                switch (b6) {
                    case 0:
                        qj6Var.t0 = -1L;
                        qj6Var.N0 = true;
                        if (qj6Var.u0()) {
                            qj6Var.u0 = true;
                            qj6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qj6Var.getParentActivity() != null && qj6Var.C0 != null && qj6Var.o0() && qj6Var.I != null) {
                            ym5 ym5Var = qj6Var.s;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            gj7.g1().edit().putInt("proximityhint", 3).commit();
                            dk6 h = qj6Var.getLocationController().h(qj6Var.p0);
                            if (qj6Var.y) {
                                qj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                qj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dy3 dy3Var = qj6Var.O;
                                if (dy3Var != null) {
                                    dy3Var.B();
                                    qj6Var.O = null;
                                }
                                qj6Var.y = true;
                                qj6Var.z0().k(0L, 25, 0, null, new aj6(qj6Var, b7), new j66(qj6Var, h, (byte) 24));
                                break;
                            } else {
                                dy3 dy3Var2 = qj6Var.O;
                                byte b9 = 6;
                                if (dy3Var2 == null) {
                                    qj6Var.p0(500);
                                } else {
                                    rj2 rj2Var = (rj2) dy3Var2.b;
                                    rj2Var.getClass();
                                    try {
                                        poh pohVar = (poh) rj2Var.a;
                                        Parcel Q = pohVar.Q(pohVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qj6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        i1g.i(e2);
                                        return;
                                    }
                                }
                                qzc b22 = fj3.D(qj6Var.p0) ? qj6Var.getMessagesController().b2(Long.valueOf(qj6Var.p0)) : null;
                                Activity parentActivity = qj6Var.getParentActivity();
                                zi6 zi6Var = new zi6(qj6Var, b9);
                                ix3 ix3Var = new ix3(qj6Var, b22, (byte) 24);
                                aj6 aj6Var = new aj6(qj6Var, b8);
                                q59 q59Var = new q59(parentActivity);
                                q59Var.a = null;
                                q59Var.d = -1;
                                q59Var.e = false;
                                q59Var.f = false;
                                q59Var.h = null;
                                q59Var.n = new Rect();
                                q59Var.x = true;
                                q59Var.J = h63.h;
                                q59Var.setWillNotDraw(false);
                                q59Var.U = aj6Var;
                                q59Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                cke.x(q59Var, mutate, aje.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                q59Var.y = i42;
                                am8 am8Var = new am8(q59Var.getContext(), (byte) 6);
                                q59Var.w = am8Var;
                                am8Var.setBackgroundDrawable(mutate);
                                am8Var.setPadding(i42, (nm.M(8.0f) + rect.top) - 1, i42, 0);
                                am8Var.setVisibility(4);
                                q59Var.addView(am8Var, 0, nqh.e(-1, -2, 80));
                                ki6.l();
                                q59Var.S = ki6.g0.booleanValue();
                                q59Var.Q = b22;
                                q59Var.M = zi6Var;
                                wy7 wy7Var = new wy7(parentActivity, null);
                                q59Var.K = wy7Var;
                                wy7Var.setTextOffset(nm.M(10.0f));
                                wy7Var.setItemCount(5);
                                wy7 wy7Var2 = new wy7(parentActivity, null);
                                q59Var.L = wy7Var2;
                                wy7Var2.setItemCount(5);
                                wy7Var2.setTextOffset(-nm.M(10.0f));
                                bk bkVar = new bk(q59Var, parentActivity);
                                q59Var.T = bkVar;
                                bkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                bkVar.addView(frameLayout2, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(ki6.M0(2131748395, null));
                                rh4.w(textView2, aje.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new q52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bkVar.addView(linearLayout, nqh.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                q59Var.O = textView3;
                                l77 l77Var = new l77(parentActivity, (byte) 4);
                                q59Var.N = l77Var;
                                linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                                wy7Var.setFormatter(new o59(q59Var, (byte) 0));
                                wy7Var.setMinValue(0);
                                wy7Var.setMaxValue(10);
                                wy7Var.setWrapSelectorWheel(false);
                                wy7Var.setTextOffset(nm.M(20.0f));
                                o59 o59Var = new o59(q59Var, (byte) 1);
                                wy7Var.setOnValueChangedListener(o59Var);
                                wy7Var2.setMinValue(0);
                                wy7Var2.setMaxValue(10);
                                wy7Var2.setWrapSelectorWheel(false);
                                wy7Var2.setTextOffset(-nm.M(20.0f));
                                linearLayout.addView(wy7Var2, nqh.l(0.5f, 0, yv7.s4));
                                wy7Var2.setFormatter(new o59(q59Var, (byte) 2));
                                wy7Var2.setOnValueChangedListener(o59Var);
                                wy7Var.setValue(0);
                                wy7Var2.setValue(6);
                                bkVar.addView(frameLayout3, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                                l77Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                l77Var.setGravity(17);
                                cke.X(l77Var, aje.Bi, null);
                                l77Var.setTextSize(1, 14.0f);
                                l77Var.setMaxLines(2);
                                l77Var.setTypeface(nm.o());
                                l77Var.setBackgroundDrawable(sie.f(aje.xi, 4.0f));
                                frameLayout3.addView(l77Var, nqh.c(48.0f, -1));
                                l77Var.setOnClickListener(new zx8(q59Var, ix3Var, (byte) 2));
                                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                textView3.setGravity(17);
                                cke.X(textView3, aje.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, nqh.c(48.0f, -1));
                                am8Var.addView(bkVar, nqh.e(-1, -2, 51));
                                qj6Var.R = q59Var;
                                ((FrameLayout) qj6Var.fragmentView).addView(q59Var, nqh.c(-1.0f, -1));
                                q59 q59Var2 = qj6Var.R;
                                q59Var2.r = false;
                                AnimatorSet animatorSet = q59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    q59Var2.s = null;
                                }
                                am8 am8Var2 = q59Var2.w;
                                Point point = nm.q;
                                am8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (q59Var2.r) {
                                    z = true;
                                } else {
                                    am8Var2.setVisibility(0);
                                    if (q59Var2.x) {
                                        q59Var2.setLayerType(2, null);
                                    }
                                    am8Var2.setTranslationY(am8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(am8Var2, (Property<am8, Float>) View.TRANSLATION_Y, 0.0f));
                                    q59Var2.s.setDuration(400L);
                                    q59Var2.s.setStartDelay(20L);
                                    q59Var2.s.setInterpolator(q59Var2.J);
                                    z = true;
                                    q59Var2.s.addListener(new p59(q59Var2, 1 == true ? 1 : 0));
                                    yv7.e().k(101, 512);
                                    q59Var2.s.start();
                                }
                                q59Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            t0c t0cVar = qj6Var.M0.k.media.geo;
                            double d = t0cVar.lat;
                            double d2 = t0cVar._long;
                            qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = qj6Var.Q0;
                        Activity parentActivity2 = qj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                                int i5 = aje.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, qj6Var.getResourceProvider());
                                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131746869, null));
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = X2;
                                alertDialog$Builder.g(ki6.M0(2131746865, null), new zi6(qj6Var, b8));
                                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                qj6Var.showDialog(zeVar);
                                break;
                            }
                        } else if (qj6Var.o0() || b10 == 3) {
                            if ((qj6Var.M0 != null && b10 != 3) || qj6Var.K0 != null) {
                                if (qj6Var.C0 != null && (j85Var = qj6Var.I) != null) {
                                    j85Var.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude()), qj6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (qj6Var.C0 != null && qj6Var.I != null) {
                                ImageView imageView4 = qj6Var.a;
                                int i6 = aje.ej;
                                cke.s(imageView4, i6, qj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qj6Var.a.setTag(Integer.valueOf(i6));
                                qj6Var.T.L(null);
                                qj6Var.N0 = false;
                                qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude())));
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
        cke.X(this.b, aje.xi, this.resourceProvider);
        this.b.setTypeface(nm.o());
        this.b.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.b.setText(ki6.M0(2131748383, null));
        this.b0.addView(this.b, nqh.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: vi6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                j85 j85Var;
                byte b6 = b;
                byte b7 = 3;
                byte b8 = 4;
                qj6 qj6Var = this.b;
                switch (b6) {
                    case 0:
                        qj6Var.t0 = -1L;
                        qj6Var.N0 = true;
                        if (qj6Var.u0()) {
                            qj6Var.u0 = true;
                            qj6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qj6Var.getParentActivity() != null && qj6Var.C0 != null && qj6Var.o0() && qj6Var.I != null) {
                            ym5 ym5Var = qj6Var.s;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            gj7.g1().edit().putInt("proximityhint", 3).commit();
                            dk6 h = qj6Var.getLocationController().h(qj6Var.p0);
                            if (qj6Var.y) {
                                qj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                qj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dy3 dy3Var = qj6Var.O;
                                if (dy3Var != null) {
                                    dy3Var.B();
                                    qj6Var.O = null;
                                }
                                qj6Var.y = true;
                                qj6Var.z0().k(0L, 25, 0, null, new aj6(qj6Var, b7), new j66(qj6Var, h, (byte) 24));
                                break;
                            } else {
                                dy3 dy3Var2 = qj6Var.O;
                                byte b9 = 6;
                                if (dy3Var2 == null) {
                                    qj6Var.p0(500);
                                } else {
                                    rj2 rj2Var = (rj2) dy3Var2.b;
                                    rj2Var.getClass();
                                    try {
                                        poh pohVar = (poh) rj2Var.a;
                                        Parcel Q = pohVar.Q(pohVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qj6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        i1g.i(e2);
                                        return;
                                    }
                                }
                                qzc b22 = fj3.D(qj6Var.p0) ? qj6Var.getMessagesController().b2(Long.valueOf(qj6Var.p0)) : null;
                                Activity parentActivity = qj6Var.getParentActivity();
                                zi6 zi6Var = new zi6(qj6Var, b9);
                                ix3 ix3Var = new ix3(qj6Var, b22, (byte) 24);
                                aj6 aj6Var = new aj6(qj6Var, b8);
                                q59 q59Var = new q59(parentActivity);
                                q59Var.a = null;
                                q59Var.d = -1;
                                q59Var.e = false;
                                q59Var.f = false;
                                q59Var.h = null;
                                q59Var.n = new Rect();
                                q59Var.x = true;
                                q59Var.J = h63.h;
                                q59Var.setWillNotDraw(false);
                                q59Var.U = aj6Var;
                                q59Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                cke.x(q59Var, mutate, aje.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                q59Var.y = i42;
                                am8 am8Var = new am8(q59Var.getContext(), (byte) 6);
                                q59Var.w = am8Var;
                                am8Var.setBackgroundDrawable(mutate);
                                am8Var.setPadding(i42, (nm.M(8.0f) + rect.top) - 1, i42, 0);
                                am8Var.setVisibility(4);
                                q59Var.addView(am8Var, 0, nqh.e(-1, -2, 80));
                                ki6.l();
                                q59Var.S = ki6.g0.booleanValue();
                                q59Var.Q = b22;
                                q59Var.M = zi6Var;
                                wy7 wy7Var = new wy7(parentActivity, null);
                                q59Var.K = wy7Var;
                                wy7Var.setTextOffset(nm.M(10.0f));
                                wy7Var.setItemCount(5);
                                wy7 wy7Var2 = new wy7(parentActivity, null);
                                q59Var.L = wy7Var2;
                                wy7Var2.setItemCount(5);
                                wy7Var2.setTextOffset(-nm.M(10.0f));
                                bk bkVar = new bk(q59Var, parentActivity);
                                q59Var.T = bkVar;
                                bkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                bkVar.addView(frameLayout2, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ki6.M0(2131748395, null));
                                rh4.w(textView22, aje.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bkVar.addView(linearLayout, nqh.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                q59Var.O = textView3;
                                l77 l77Var = new l77(parentActivity, (byte) 4);
                                q59Var.N = l77Var;
                                linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                                wy7Var.setFormatter(new o59(q59Var, (byte) 0));
                                wy7Var.setMinValue(0);
                                wy7Var.setMaxValue(10);
                                wy7Var.setWrapSelectorWheel(false);
                                wy7Var.setTextOffset(nm.M(20.0f));
                                o59 o59Var = new o59(q59Var, (byte) 1);
                                wy7Var.setOnValueChangedListener(o59Var);
                                wy7Var2.setMinValue(0);
                                wy7Var2.setMaxValue(10);
                                wy7Var2.setWrapSelectorWheel(false);
                                wy7Var2.setTextOffset(-nm.M(20.0f));
                                linearLayout.addView(wy7Var2, nqh.l(0.5f, 0, yv7.s4));
                                wy7Var2.setFormatter(new o59(q59Var, (byte) 2));
                                wy7Var2.setOnValueChangedListener(o59Var);
                                wy7Var.setValue(0);
                                wy7Var2.setValue(6);
                                bkVar.addView(frameLayout3, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                                l77Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                l77Var.setGravity(17);
                                cke.X(l77Var, aje.Bi, null);
                                l77Var.setTextSize(1, 14.0f);
                                l77Var.setMaxLines(2);
                                l77Var.setTypeface(nm.o());
                                l77Var.setBackgroundDrawable(sie.f(aje.xi, 4.0f));
                                frameLayout3.addView(l77Var, nqh.c(48.0f, -1));
                                l77Var.setOnClickListener(new zx8(q59Var, ix3Var, (byte) 2));
                                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                textView3.setGravity(17);
                                cke.X(textView3, aje.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, nqh.c(48.0f, -1));
                                am8Var.addView(bkVar, nqh.e(-1, -2, 51));
                                qj6Var.R = q59Var;
                                ((FrameLayout) qj6Var.fragmentView).addView(q59Var, nqh.c(-1.0f, -1));
                                q59 q59Var2 = qj6Var.R;
                                q59Var2.r = false;
                                AnimatorSet animatorSet = q59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    q59Var2.s = null;
                                }
                                am8 am8Var2 = q59Var2.w;
                                Point point = nm.q;
                                am8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (q59Var2.r) {
                                    z = true;
                                } else {
                                    am8Var2.setVisibility(0);
                                    if (q59Var2.x) {
                                        q59Var2.setLayerType(2, null);
                                    }
                                    am8Var2.setTranslationY(am8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(am8Var2, (Property<am8, Float>) View.TRANSLATION_Y, 0.0f));
                                    q59Var2.s.setDuration(400L);
                                    q59Var2.s.setStartDelay(20L);
                                    q59Var2.s.setInterpolator(q59Var2.J);
                                    z = true;
                                    q59Var2.s.addListener(new p59(q59Var2, 1 == true ? 1 : 0));
                                    yv7.e().k(101, 512);
                                    q59Var2.s.start();
                                }
                                q59Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            t0c t0cVar = qj6Var.M0.k.media.geo;
                            double d = t0cVar.lat;
                            double d2 = t0cVar._long;
                            qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = qj6Var.Q0;
                        Activity parentActivity2 = qj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                                int i5 = aje.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, qj6Var.getResourceProvider());
                                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131746869, null));
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = X2;
                                alertDialog$Builder.g(ki6.M0(2131746865, null), new zi6(qj6Var, b8));
                                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                qj6Var.showDialog(zeVar);
                                break;
                            }
                        } else if (qj6Var.o0() || b10 == 3) {
                            if ((qj6Var.M0 != null && b10 != 3) || qj6Var.K0 != null) {
                                if (qj6Var.C0 != null && (j85Var = qj6Var.I) != null) {
                                    j85Var.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude()), qj6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (qj6Var.C0 != null && qj6Var.I != null) {
                                ImageView imageView4 = qj6Var.a;
                                int i6 = aje.ej;
                                cke.s(imageView4, i6, qj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qj6Var.a.setTag(Integer.valueOf(i6));
                                qj6Var.T.L(null);
                                qj6Var.N0 = false;
                                qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude())));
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
        cke.s(this.c, aje.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(ki6.M0(2131754842, null));
        this.a0.addView(this.c, nqh.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: vi6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                j85 j85Var;
                byte b6 = b2;
                byte b7 = 3;
                byte b8 = 4;
                qj6 qj6Var = this.b;
                switch (b6) {
                    case 0:
                        qj6Var.t0 = -1L;
                        qj6Var.N0 = true;
                        if (qj6Var.u0()) {
                            qj6Var.u0 = true;
                            qj6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qj6Var.getParentActivity() != null && qj6Var.C0 != null && qj6Var.o0() && qj6Var.I != null) {
                            ym5 ym5Var = qj6Var.s;
                            if (ym5Var != null) {
                                ym5Var.f(true);
                            }
                            gj7.g1().edit().putInt("proximityhint", 3).commit();
                            dk6 h = qj6Var.getLocationController().h(qj6Var.p0);
                            if (qj6Var.y) {
                                qj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                qj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dy3 dy3Var = qj6Var.O;
                                if (dy3Var != null) {
                                    dy3Var.B();
                                    qj6Var.O = null;
                                }
                                qj6Var.y = true;
                                qj6Var.z0().k(0L, 25, 0, null, new aj6(qj6Var, b7), new j66(qj6Var, h, (byte) 24));
                                break;
                            } else {
                                dy3 dy3Var2 = qj6Var.O;
                                byte b9 = 6;
                                if (dy3Var2 == null) {
                                    qj6Var.p0(500);
                                } else {
                                    rj2 rj2Var = (rj2) dy3Var2.b;
                                    rj2Var.getClass();
                                    try {
                                        poh pohVar = (poh) rj2Var.a;
                                        Parcel Q = pohVar.Q(pohVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qj6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        i1g.i(e2);
                                        return;
                                    }
                                }
                                qzc b22 = fj3.D(qj6Var.p0) ? qj6Var.getMessagesController().b2(Long.valueOf(qj6Var.p0)) : null;
                                Activity parentActivity = qj6Var.getParentActivity();
                                zi6 zi6Var = new zi6(qj6Var, b9);
                                ix3 ix3Var = new ix3(qj6Var, b22, (byte) 24);
                                aj6 aj6Var = new aj6(qj6Var, b8);
                                q59 q59Var = new q59(parentActivity);
                                q59Var.a = null;
                                q59Var.d = -1;
                                q59Var.e = false;
                                q59Var.f = false;
                                q59Var.h = null;
                                q59Var.n = new Rect();
                                q59Var.x = true;
                                q59Var.J = h63.h;
                                q59Var.setWillNotDraw(false);
                                q59Var.U = aj6Var;
                                q59Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                cke.x(q59Var, mutate, aje.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                q59Var.y = i42;
                                am8 am8Var = new am8(q59Var.getContext(), (byte) 6);
                                q59Var.w = am8Var;
                                am8Var.setBackgroundDrawable(mutate);
                                am8Var.setPadding(i42, (nm.M(8.0f) + rect.top) - 1, i42, 0);
                                am8Var.setVisibility(4);
                                q59Var.addView(am8Var, 0, nqh.e(-1, -2, 80));
                                ki6.l();
                                q59Var.S = ki6.g0.booleanValue();
                                q59Var.Q = b22;
                                q59Var.M = zi6Var;
                                wy7 wy7Var = new wy7(parentActivity, null);
                                q59Var.K = wy7Var;
                                wy7Var.setTextOffset(nm.M(10.0f));
                                wy7Var.setItemCount(5);
                                wy7 wy7Var2 = new wy7(parentActivity, null);
                                q59Var.L = wy7Var2;
                                wy7Var2.setItemCount(5);
                                wy7Var2.setTextOffset(-nm.M(10.0f));
                                bk bkVar = new bk(q59Var, parentActivity);
                                q59Var.T = bkVar;
                                bkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                bkVar.addView(frameLayout2, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ki6.M0(2131748395, null));
                                rh4.w(textView22, aje.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bkVar.addView(linearLayout, nqh.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                q59Var.O = textView3;
                                l77 l77Var = new l77(parentActivity, (byte) 4);
                                q59Var.N = l77Var;
                                linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                                wy7Var.setFormatter(new o59(q59Var, (byte) 0));
                                wy7Var.setMinValue(0);
                                wy7Var.setMaxValue(10);
                                wy7Var.setWrapSelectorWheel(false);
                                wy7Var.setTextOffset(nm.M(20.0f));
                                o59 o59Var = new o59(q59Var, (byte) 1);
                                wy7Var.setOnValueChangedListener(o59Var);
                                wy7Var2.setMinValue(0);
                                wy7Var2.setMaxValue(10);
                                wy7Var2.setWrapSelectorWheel(false);
                                wy7Var2.setTextOffset(-nm.M(20.0f));
                                linearLayout.addView(wy7Var2, nqh.l(0.5f, 0, yv7.s4));
                                wy7Var2.setFormatter(new o59(q59Var, (byte) 2));
                                wy7Var2.setOnValueChangedListener(o59Var);
                                wy7Var.setValue(0);
                                wy7Var2.setValue(6);
                                bkVar.addView(frameLayout3, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                                l77Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                l77Var.setGravity(17);
                                cke.X(l77Var, aje.Bi, null);
                                l77Var.setTextSize(1, 14.0f);
                                l77Var.setMaxLines(2);
                                l77Var.setTypeface(nm.o());
                                l77Var.setBackgroundDrawable(sie.f(aje.xi, 4.0f));
                                frameLayout3.addView(l77Var, nqh.c(48.0f, -1));
                                l77Var.setOnClickListener(new zx8(q59Var, ix3Var, (byte) 2));
                                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                                textView3.setGravity(17);
                                cke.X(textView3, aje.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, nqh.c(48.0f, -1));
                                am8Var.addView(bkVar, nqh.e(-1, -2, 51));
                                qj6Var.R = q59Var;
                                ((FrameLayout) qj6Var.fragmentView).addView(q59Var, nqh.c(-1.0f, -1));
                                q59 q59Var2 = qj6Var.R;
                                q59Var2.r = false;
                                AnimatorSet animatorSet = q59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    q59Var2.s = null;
                                }
                                am8 am8Var2 = q59Var2.w;
                                Point point = nm.q;
                                am8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (q59Var2.r) {
                                    z = true;
                                } else {
                                    am8Var2.setVisibility(0);
                                    if (q59Var2.x) {
                                        q59Var2.setLayerType(2, null);
                                    }
                                    am8Var2.setTranslationY(am8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(am8Var2, (Property<am8, Float>) View.TRANSLATION_Y, 0.0f));
                                    q59Var2.s.setDuration(400L);
                                    q59Var2.s.setStartDelay(20L);
                                    q59Var2.s.setInterpolator(q59Var2.J);
                                    z = true;
                                    q59Var2.s.addListener(new p59(q59Var2, 1 == true ? 1 : 0));
                                    yv7.e().k(101, 512);
                                    q59Var2.s.start();
                                }
                                q59Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            t0c t0cVar = qj6Var.M0.k.media.geo;
                            double d = t0cVar.lat;
                            double d2 = t0cVar._long;
                            qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = qj6Var.Q0;
                        Activity parentActivity2 = qj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                                int i5 = aje.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, qj6Var.getResourceProvider());
                                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131746869, null));
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = X2;
                                alertDialog$Builder.g(ki6.M0(2131746865, null), new zi6(qj6Var, b8));
                                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                qj6Var.showDialog(zeVar);
                                break;
                            }
                        } else if (qj6Var.o0() || b10 == 3) {
                            if ((qj6Var.M0 != null && b10 != 3) || qj6Var.K0 != null) {
                                if (qj6Var.C0 != null && (j85Var = qj6Var.I) != null) {
                                    j85Var.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude()), qj6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (qj6Var.C0 != null && qj6Var.I != null) {
                                ImageView imageView42 = qj6Var.a;
                                int i6 = aje.ej;
                                cke.s(imageView42, i6, qj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qj6Var.a.setTag(Integer.valueOf(i6));
                                qj6Var.T.L(null);
                                qj6Var.N0 = false;
                                qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new nq5(qj6Var.C0.getLatitude(), qj6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        tub O0 = fj3.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        xa7 xa7Var4 = this.M0;
        if (xa7Var4 != null && xa7Var4.P3()) {
            xa7 xa7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = xa7Var5.k;
            if (message2.date + xa7.s1(message2).period > currentTime && (!pe2.T(O0) || O0.megagroup)) {
                dk6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (fj3.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ym5 ym5Var = new ym5(context, 1);
                this.s = ym5Var;
                ym5Var.setLayerType(i, null);
                ym5 ym5Var2 = this.s;
                ym5Var2.d = 4000L;
                ym5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, nm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, nqh.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, nm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                oj6Var.addView(this.e, nqh.c(-1.0f, -1));
                this.e.setOnTouchListener(new q52((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                cke.s(this.f, aje.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, nqh.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = aje.R5;
                cke.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(nm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(ki6.M0(2131747748, null));
                TextView l = g59.l(this.e, this.h, nqh.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                cke.X(l, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
                this.e.addView(this.n, nqh.t(-2, -2, 17, 0, 6, 0, 0));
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
                hj6 hj6Var2 = new hj6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = hj6Var2;
                ovVar.setAdapter(hj6Var2);
                ov ovVar2 = this.U;
                tb6 tb6Var = new tb6(1, false);
                this.Y = tb6Var;
                ovVar2.setLayoutManager(tb6Var);
                if (this.W0 == null) {
                    this.V0 = new id5(context, this.resourceProvider);
                    jj6 jj6Var = new jj6(this, context, new nqa(this), this, new ij6(this), getResourceProvider());
                    this.U0 = jj6Var;
                    cke.h(i3, getResourceProvider(), jj6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, nqh.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    qe3 qe3Var = new qe3();
                    qe3Var.m = false;
                    qe3Var.C = false;
                    qe3Var.o(h63.h);
                    qe3Var.n(350L);
                    this.U.setItemAnimator(qe3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                oj6Var.addView(this.U, nqh.e(i2, i2, 51));
                xa7Var = this.M0;
                if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    hj6 hj6Var3 = this.T;
                    hj6Var3.L = this.M0.k.media.address;
                    hj6Var3.Q();
                }
                this.U.setOnScrollListener(new ej6(this, b2));
                ((qe3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new ix3(this, context, (byte) 22));
                this.U.setOnItemClickListener(new ye9(this) { // from class: yi6
                    public final /* synthetic */ qj6 b;

                    {
                        this.b = this;
                    }

                    @Override // ye9
                    public final void f(int i6, View view) {
                        xa7 xa7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        qj6 qj6Var = this.b;
                        switch (b6) {
                            case 0:
                                qj6Var.t0 = -1L;
                                byte b7 = qj6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (xa7Var6 = qj6Var.M0) != null && (!xa7Var6.P3() || b7 == 6)) {
                                            j85 j85Var = qj6Var.I;
                                            if (j85Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                t0c t0cVar = qj6Var.M0.k.media.geo;
                                                j85Var.b(((q7i) j).newCameraUpdateLatLngZoom(new nq5(t0cVar.lat, t0cVar._long), qj6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (qj6Var.P0 != null && qj6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                u0c u0cVar = new u0c();
                                                tL_messageMediaGeo.geo = u0cVar;
                                                u0cVar.lat = nm.c0(qj6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = nm.c0(qj6Var.D0.getLongitude());
                                                qj6Var.P0.c(tL_messageMediaGeo, qj6Var.Q0, true, 0, 0L);
                                                qj6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !qj6Var.getLocationController().i(qj6Var.p0) || qj6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !qj6Var.getLocationController().i(qj6Var.p0) || qj6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = qj6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof lj6) {
                                                            lj6 lj6Var = (lj6) I;
                                                            qj6Var.t0 = lj6Var.a;
                                                            if (qj6Var.u0) {
                                                                qj6Var.u0 = false;
                                                                qj6Var.Z0();
                                                            }
                                                            qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(lj6Var.e.a(), qj6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        qj6Var.P0.c((TLRPC.TL_messageMediaVenue) I, qj6Var.Q0, true, 0, 0L);
                                                        qj6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!qj6Var.getLocationController().i(qj6Var.p0)) {
                                                    qj6Var.K0(false);
                                                    break;
                                                } else {
                                                    qj6Var.getLocationController().k(qj6Var.p0);
                                                    qj6Var.T.f();
                                                    qj6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                qj6Var.K0(qj6Var.getLocationController().h(qj6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            qj6Var.getLocationController().k(qj6Var.p0);
                                            qj6Var.T.f();
                                            qj6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        j85 j85Var2 = qj6Var.I;
                                        if (j85Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            t0c t0cVar2 = qj6Var.K0.geo_point;
                                            j85Var2.b(((q7i) j2).newCameraUpdateLatLngZoom(new nq5(t0cVar2.lat, t0cVar2._long), qj6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) qj6Var.T.I(i6)) != null) {
                                    if (qj6Var.p0 != 0) {
                                        ze[] zeVarArr = {new ze(3, null, qj6Var.getParentActivity())};
                                        nqd nqdVar = new nqd();
                                        nqdVar.address = tL_messageMediaVenue.address;
                                        nqdVar.channel = qj6Var.getMessagesController().j1(-qj6Var.p0);
                                        g4c g4cVar = new g4c((byte) 0);
                                        nqdVar.geo_point = g4cVar;
                                        t0c t0cVar3 = tL_messageMediaVenue.geo;
                                        g4cVar.lat = t0cVar3.lat;
                                        g4cVar._long = t0cVar3._long;
                                        zeVarArr[0].setOnCancelListener(new xu0(qj6Var, qj6Var.getConnectionsManager().sendRequest(nqdVar, new me5(qj6Var, zeVarArr, tL_messageMediaVenue, b9)), b8));
                                        qj6Var.showDialog(zeVarArr[0]);
                                        break;
                                    } else {
                                        qj6Var.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                                        qj6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                qj6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                oj6Var.addView(this.S, oj6Var.indexOfChild(this.U), nqh.e(i2, i2, 51));
                kq5 onCreateMapView = ((q7i) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((u6a) ((un2) onCreateMapView).b).setAlpha(0.0f);
                kq5 kq5Var = this.K;
                un2 un2Var = (un2) kq5Var;
                un2Var.c = new zi6(this, b);
                un2Var.d = new zi6(this, b2);
                un2Var.e = new aj6(this, (byte) 7);
                new Thread(new bj6(this, kq5Var, b2)).start();
                xa7Var2 = this.M0;
                if (xa7Var2 != null) {
                    if (this.K0 == null) {
                        if (O0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, nqh.e(62, 76, 49));
                            cg0 cg0Var = new cg0(context);
                            cg0Var.setRoundRadius(nm.M(26.0f));
                            cg0Var.g(O0, new sd0(O0));
                            frameLayout2.addView(cg0Var, nqh.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l2 = rh4.l(context, R.drawable.map_pin2);
                            this.S.addView(l2, nqh.e(28, 48, 49));
                            this.X = l2;
                        }
                        kf9 kf9Var = new kf9(context, null);
                        this.V = kf9Var;
                        byte b6 = 8;
                        kf9Var.setVisibility(8);
                        this.V.setLayoutManager(new tb6(1, false));
                        x52 x52Var2 = new x52(this, context, getResourceProvider(), b5 == 8);
                        this.W = x52Var2;
                        x52Var2.n = new zi6(this, b6);
                        oj6Var.addView(this.V, nqh.e(i2, i2, 51));
                        this.V.setOnScrollListener(new ej6(this, b));
                        this.V.setOnItemClickListener(new ye9(this) { // from class: yi6
                            public final /* synthetic */ qj6 b;

                            {
                                this.b = this;
                            }

                            @Override // ye9
                            public final void f(int i6, View view) {
                                xa7 xa7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                qj6 qj6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        qj6Var.t0 = -1L;
                                        byte b7 = qj6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (xa7Var6 = qj6Var.M0) != null && (!xa7Var6.P3() || b7 == 6)) {
                                                    j85 j85Var = qj6Var.I;
                                                    if (j85Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        t0c t0cVar = qj6Var.M0.k.media.geo;
                                                        j85Var.b(((q7i) j).newCameraUpdateLatLngZoom(new nq5(t0cVar.lat, t0cVar._long), qj6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (qj6Var.P0 != null && qj6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        u0c u0cVar = new u0c();
                                                        tL_messageMediaGeo.geo = u0cVar;
                                                        u0cVar.lat = nm.c0(qj6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = nm.c0(qj6Var.D0.getLongitude());
                                                        qj6Var.P0.c(tL_messageMediaGeo, qj6Var.Q0, true, 0, 0L);
                                                        qj6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !qj6Var.getLocationController().i(qj6Var.p0) || qj6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !qj6Var.getLocationController().i(qj6Var.p0) || qj6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = qj6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof lj6) {
                                                                    lj6 lj6Var = (lj6) I;
                                                                    qj6Var.t0 = lj6Var.a;
                                                                    if (qj6Var.u0) {
                                                                        qj6Var.u0 = false;
                                                                        qj6Var.Z0();
                                                                    }
                                                                    qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(lj6Var.e.a(), qj6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                qj6Var.P0.c((TLRPC.TL_messageMediaVenue) I, qj6Var.Q0, true, 0, 0L);
                                                                qj6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!qj6Var.getLocationController().i(qj6Var.p0)) {
                                                            qj6Var.K0(false);
                                                            break;
                                                        } else {
                                                            qj6Var.getLocationController().k(qj6Var.p0);
                                                            qj6Var.T.f();
                                                            qj6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        qj6Var.K0(qj6Var.getLocationController().h(qj6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    qj6Var.getLocationController().k(qj6Var.p0);
                                                    qj6Var.T.f();
                                                    qj6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                j85 j85Var2 = qj6Var.I;
                                                if (j85Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    t0c t0cVar2 = qj6Var.K0.geo_point;
                                                    j85Var2.b(((q7i) j2).newCameraUpdateLatLngZoom(new nq5(t0cVar2.lat, t0cVar2._long), qj6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) qj6Var.T.I(i6)) != null) {
                                            if (qj6Var.p0 != 0) {
                                                ze[] zeVarArr = {new ze(3, null, qj6Var.getParentActivity())};
                                                nqd nqdVar = new nqd();
                                                nqdVar.address = tL_messageMediaVenue.address;
                                                nqdVar.channel = qj6Var.getMessagesController().j1(-qj6Var.p0);
                                                g4c g4cVar = new g4c((byte) 0);
                                                nqdVar.geo_point = g4cVar;
                                                t0c t0cVar3 = tL_messageMediaVenue.geo;
                                                g4cVar.lat = t0cVar3.lat;
                                                g4cVar._long = t0cVar3._long;
                                                zeVarArr[0].setOnCancelListener(new xu0(qj6Var, qj6Var.getConnectionsManager().sendRequest(nqdVar, new me5(qj6Var, zeVarArr, tL_messageMediaVenue, b9)), b8));
                                                qj6Var.showDialog(zeVarArr[0]);
                                                break;
                                            } else {
                                                qj6Var.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                                                qj6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        qj6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        xa7 xa7Var6 = this.M0;
                        if (xa7Var6 != null && b5 == 6) {
                            hj6 hj6Var4 = this.T;
                            hj6Var4.R = xa7Var6;
                            hj6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(nm.M(10.0f));
                            undoViewArr[i6].setTranslationZ(nm.M(5.0f));
                            FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = nm.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = aje.dj;
                            cke.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        di0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        oj6Var.addView(this.navigationBarFadeView, nqh.e(i2, 0, 80));
                        baseSimpleGlass.k(oj6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new cd0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        kf9 kf9Var2 = this.V;
                        if (kf9Var2 != null) {
                            this.glassEngine.b(kf9Var2);
                        }
                        if (baseSimpleGlass.h != null && fna.f()) {
                            this.h0 = new er6(new aj6(this, (byte) 2));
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
        ym5 ym5Var3 = new ym5(context, 1);
        this.s = ym5Var3;
        ym5Var3.setLayerType(i, null);
        ym5 ym5Var22 = this.s;
        ym5Var22.d = 4000L;
        ym5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, nm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, nqh.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, nm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        oj6Var.addView(this.e, nqh.c(-1.0f, -1));
        this.e.setOnTouchListener(new q52((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        cke.s(this.f, aje.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, nqh.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = aje.R5;
        cke.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(nm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(ki6.M0(2131747748, null));
        TextView l3 = g59.l(this.e, this.h, nqh.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l3;
        cke.X(l3, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        this.e.addView(this.n, nqh.t(-2, -2, 17, 0, 6, 0, 0));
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
        hj6 hj6Var22 = new hj6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = hj6Var22;
        ovVar3.setAdapter(hj6Var22);
        ov ovVar22 = this.U;
        tb6 tb6Var2 = new tb6(1, false);
        this.Y = tb6Var2;
        ovVar22.setLayoutManager(tb6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        oj6Var.addView(this.U, nqh.e(i2, i2, 51));
        xa7Var = this.M0;
        if (xa7Var != null) {
            hj6 hj6Var32 = this.T;
            hj6Var32.L = this.M0.k.media.address;
            hj6Var32.Q();
        }
        this.U.setOnScrollListener(new ej6(this, b2));
        ((qe3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new ix3(this, context, (byte) 22));
        this.U.setOnItemClickListener(new ye9(this) { // from class: yi6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // ye9
            public final void f(int i62, View view2) {
                xa7 xa7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                qj6 qj6Var = this.b;
                switch (b62) {
                    case 0:
                        qj6Var.t0 = -1L;
                        byte b7 = qj6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (xa7Var62 = qj6Var.M0) != null && (!xa7Var62.P3() || b7 == 6)) {
                                    j85 j85Var = qj6Var.I;
                                    if (j85Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        t0c t0cVar = qj6Var.M0.k.media.geo;
                                        j85Var.b(((q7i) j).newCameraUpdateLatLngZoom(new nq5(t0cVar.lat, t0cVar._long), qj6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (qj6Var.P0 != null && qj6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        u0c u0cVar = new u0c();
                                        tL_messageMediaGeo.geo = u0cVar;
                                        u0cVar.lat = nm.c0(qj6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = nm.c0(qj6Var.D0.getLongitude());
                                        qj6Var.P0.c(tL_messageMediaGeo, qj6Var.Q0, true, 0, 0L);
                                        qj6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !qj6Var.getLocationController().i(qj6Var.p0) || qj6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !qj6Var.getLocationController().i(qj6Var.p0) || qj6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = qj6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof lj6) {
                                                    lj6 lj6Var = (lj6) I;
                                                    qj6Var.t0 = lj6Var.a;
                                                    if (qj6Var.u0) {
                                                        qj6Var.u0 = false;
                                                        qj6Var.Z0();
                                                    }
                                                    qj6Var.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(lj6Var.e.a(), qj6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                qj6Var.P0.c((TLRPC.TL_messageMediaVenue) I, qj6Var.Q0, true, 0, 0L);
                                                qj6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!qj6Var.getLocationController().i(qj6Var.p0)) {
                                            qj6Var.K0(false);
                                            break;
                                        } else {
                                            qj6Var.getLocationController().k(qj6Var.p0);
                                            qj6Var.T.f();
                                            qj6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        qj6Var.K0(qj6Var.getLocationController().h(qj6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    qj6Var.getLocationController().k(qj6Var.p0);
                                    qj6Var.T.f();
                                    qj6Var.finishFragment();
                                    break;
                                }
                            } else {
                                j85 j85Var2 = qj6Var.I;
                                if (j85Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    t0c t0cVar2 = qj6Var.K0.geo_point;
                                    j85Var2.b(((q7i) j2).newCameraUpdateLatLngZoom(new nq5(t0cVar2.lat, t0cVar2._long), qj6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) qj6Var.T.I(i62)) != null) {
                            if (qj6Var.p0 != 0) {
                                ze[] zeVarArr = {new ze(3, null, qj6Var.getParentActivity())};
                                nqd nqdVar = new nqd();
                                nqdVar.address = tL_messageMediaVenue.address;
                                nqdVar.channel = qj6Var.getMessagesController().j1(-qj6Var.p0);
                                g4c g4cVar = new g4c((byte) 0);
                                nqdVar.geo_point = g4cVar;
                                t0c t0cVar3 = tL_messageMediaVenue.geo;
                                g4cVar.lat = t0cVar3.lat;
                                g4cVar._long = t0cVar3._long;
                                zeVarArr[0].setOnCancelListener(new xu0(qj6Var, qj6Var.getConnectionsManager().sendRequest(nqdVar, new me5(qj6Var, zeVarArr, tL_messageMediaVenue, b9)), b8));
                                qj6Var.showDialog(zeVarArr[0]);
                                break;
                            } else {
                                qj6Var.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                                qj6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        qj6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        oj6Var.addView(this.S, oj6Var.indexOfChild(this.U), nqh.e(i2, i2, 51));
        kq5 onCreateMapView2 = ((q7i) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((u6a) ((un2) onCreateMapView2).b).setAlpha(0.0f);
        kq5 kq5Var2 = this.K;
        un2 un2Var2 = (un2) kq5Var2;
        un2Var2.c = new zi6(this, b);
        un2Var2.d = new zi6(this, b2);
        un2Var2.e = new aj6(this, (byte) 7);
        new Thread(new bj6(this, kq5Var2, b2)).start();
        xa7Var2 = this.M0;
        if (xa7Var2 != null) {
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hj6 hj6Var;
        hj6 hj6Var2;
        if (i == yv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == yv7.E4) {
            this.n0 = false;
            hj6 hj6Var3 = this.T;
            if (hj6Var3 != null) {
                hj6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == yv7.F4) {
            this.n0 = true;
            hj6 hj6Var4 = this.T;
            if (hj6Var4 != null) {
                hj6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == yv7.M4) {
            hj6 hj6Var5 = this.T;
            if (hj6Var5 != null) {
                hj6Var5.f();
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
                xa7 xa7Var = (xa7) arrayList.get(i3);
                boolean P3 = xa7Var.P3();
                TLRPC.Message message = xa7Var.k;
                if (P3) {
                    k0(message);
                    z = true;
                } else if ((message.action instanceof lcc) && fj3.D(xa7.E0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    dy3 dy3Var = this.O;
                    if (dy3Var != null) {
                        dy3Var.B();
                        this.O = null;
                    }
                }
            }
            if (!z || (hj6Var2 = this.T) == null) {
                return;
            }
            hj6Var2.N(this.r0);
            return;
        }
        if (i == yv7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                xa7 xa7Var2 = (xa7) arrayList2.get(i4);
                if (xa7Var2.P3()) {
                    TLRPC.Message message2 = xa7Var2.k;
                    cic cicVar = message2.from_id;
                    lj6 lj6Var = (lj6) this.s0.f(cicVar != null ? xa7.G1(cicVar) : xa7.E0(message2));
                    if (lj6Var != null) {
                        dk6 h = getLocationController().h(longValue);
                        if (h == null || h.b != xa7Var2.j1()) {
                            TLRPC.Message message3 = xa7Var2.k;
                            lj6Var.b = message3;
                            t0c t0cVar = message3.media.geo;
                            nq5 nq5Var = new nq5(t0cVar.lat, t0cVar._long);
                            lj6Var.e.b(nq5Var);
                            if (this.t0 == lj6Var.a) {
                                this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lj6Var.e.a()));
                            }
                            i85 i85Var = lj6Var.f;
                            if (i85Var != null) {
                                i85Var.a();
                                lj6Var.f.b(nq5Var);
                                int i5 = xa7Var2.k.media.heading;
                                if (i5 != 0) {
                                    lj6Var.f.c(i5);
                                    if (!lj6Var.g) {
                                        lj6Var.f.a.a(zrg.b(R.drawable.map_pin_cone2));
                                        lj6Var.g = true;
                                    }
                                } else if (lj6Var.g) {
                                    lj6Var.f.c(0.0f);
                                    lj6Var.f.a.a(zrg.b(R.drawable.map_pin_circle));
                                    lj6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (hj6Var = this.T) != null) {
                hj6Var.f();
                q59 q59Var = this.R;
                if (q59Var != null) {
                    q59Var.c(true);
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
            arrayList.add(new eke(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.oj));
            i++;
        }
        arrayList.add(new eke(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        tta ttaVar = this.r;
        arrayList.add(new eke(ttaVar != null ? ttaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.bj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.cj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.hj));
        arrayList.add(new eke(this.U, 393216, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Wi));
        arrayList.add(new eke(this.U, 393216, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Zi));
        arrayList.add(new eke(this.U, 393248, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Vi));
        arrayList.add(new eke(this.U, 393248, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Yi));
        arrayList.add(new eke(this.U, 196608, new Class[]{fk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ro2.h(getThemedColor(aje.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final lj6 k0(TLRPC.Message message) {
        Location location;
        t0c t0cVar = message.media.geo;
        double d = t0cVar.lat;
        double d2 = t0cVar._long;
        long G1 = xa7.G1(message.from_id);
        xo6 xo6Var = this.s0;
        lj6 lj6Var = (lj6) xo6Var.f(G1);
        if (lj6Var == null) {
            lj6Var = new lj6();
            lj6Var.b = message;
            if (message.from_id instanceof tic) {
                lj6Var.c = getMessagesController().b2(Long.valueOf(lj6Var.b.from_id.user_id));
                lj6Var.a = lj6Var.b.from_id.user_id;
            } else {
                long E0 = xa7.E0(message);
                if (fj3.D(E0)) {
                    lj6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    lj6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                lj6Var.a = E0;
            }
            P0(lj6Var);
            try {
                bf3 bf3Var = (bf3) ((q7i) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                yr6 yr6Var = (yr6) bf3Var.b;
                yr6 yr6Var2 = (yr6) bf3Var.b;
                yr6Var.a = new LatLng(d, d2);
                Bitmap q0 = q0(lj6Var);
                if (q0 != null) {
                    yr6Var2.d = zrg.a(q0);
                    yr6Var2.e = 0.5f;
                    yr6Var2.f = 0.8010882f;
                    lj6Var.e = this.I.a(bf3Var);
                    if (!n6f.D(lj6Var.c)) {
                        bf3 bf3Var2 = (bf3) ((q7i) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((yr6) bf3Var2.b).a = new LatLng(d, d2);
                        yr6 yr6Var3 = (yr6) bf3Var2.b;
                        yr6Var3.r = true;
                        yr6Var3.e = 0.5f;
                        yr6Var3.f = 0.5f;
                        i85 a = this.I.a(bf3Var2);
                        lj6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            lj6Var.f.a.a(zrg.b(R.drawable.map_pin_cone2));
                            lj6Var.g = true;
                        } else {
                            a.c(0.0f);
                            lj6Var.f.a.a(zrg.b(R.drawable.map_pin_circle));
                            lj6Var.g = false;
                        }
                    }
                    this.r0.add(lj6Var);
                    xo6Var.k(lj6Var.a, lj6Var);
                    dk6 h = getLocationController().h(this.p0);
                    if (lj6Var.a == getUserConfig().e() && h != null && lj6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        xr6 xr6Var = lj6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        xr6Var.getClass();
                        try {
                            rji rjiVar = (rji) xr6Var.a;
                            Parcel R = rjiVar.R();
                            yig.b(R, latLng);
                            rjiVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new vr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        } else {
            lj6Var.b = message;
            xr6 xr6Var2 = lj6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            xr6Var2.getClass();
            try {
                rji rjiVar2 = (rji) xr6Var2.a;
                Parcel R2 = rjiVar2.R();
                yig.b(R2, latLng2);
                rjiVar2.V(R2, 3);
                if (this.t0 == lj6Var.a) {
                    this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lj6Var.e.a()));
                }
            } catch (RemoteException e3) {
                i1g.i(e3);
                return null;
            }
        }
        q59 q59Var = this.R;
        if (q59Var != null) {
            q59Var.c(true);
        }
        Z0();
        return lj6Var;
    }

    public final void l0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        dx5 dx5Var = this.mSystemInsets;
        int i = dx5Var.b;
        int i2 = dx5Var.d;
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
        kf9 kf9Var = this.V;
        if (kf9Var != null) {
            kf9Var.setClipToPadding(false);
            di0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            v0(false);
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = aje.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        kf9 kf9Var = this.V;
        if (kf9Var != null && kf9Var.getVisibility() == 0) {
            kf9 kf9Var2 = this.V;
            vm0.a(kf9Var2, canvas, rectF, kf9Var2, viewGroup);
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
            kq5 kq5Var = this.K;
            u6a u6aVar = kq5Var != null ? (u6a) ((un2) kq5Var).b : null;
            if (u6aVar != null && u6aVar.getParent() == this.S && u6aVar.getVisibility() == 0 && u6aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && wff.c(this.g0, this.S, rectF2)) {
                    if (u6aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (u6aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(u6aVar.getX(), u6aVar.getY(), u6aVar.getX() + u6aVar.getWidth(), u6aVar.getY() + u6aVar.getHeight());
                    this.h0.a(canvas, rectF2, u6aVar.getAlpha());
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
                paint.setAlpha(yv7.i3);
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
            int i = nm.B(getThemedColor(aje.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((q7i) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    dy3 dy3Var = this.O;
                    if (dy3Var != null) {
                        dy3Var.J(-1);
                        this.O.E(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                dy3 dy3Var2 = this.O;
                if (dy3Var2 != null) {
                    dy3Var2.J(-16777216);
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
                    int i = aje.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = ki6.M0(2131749189, null);
                    alertDialog$Builder.j(ki6.M0(2131751729, null), new zi6(this, (byte) 5));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        q59 q59Var = this.R;
        if (q59Var == null) {
            kq5 kq5Var = this.K;
            if (kq5Var == null || ((GLSurfaceView) ((un2) kq5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            q59Var.a();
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
        getNotificationCenter().b(this, yv7.s);
        yv7.e().b(this, yv7.E4);
        yv7.e().b(this, yv7.F4);
        yv7.e().b(this, yv7.M4);
        xa7 xa7Var = this.M0;
        if (xa7Var != null && xa7Var.P3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, yv7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        er6 er6Var = this.h0;
        if (er6Var != null) {
            er6Var.i = true;
            er6Var.g = false;
            er6Var.f();
            er6Var.d = null;
            er6Var.e = null;
            er6Var.f = null;
        }
        yv7.e().n(this, yv7.E4);
        yv7.e().n(this, yv7.F4);
        yv7.e().n(this, yv7.M4);
        getNotificationCenter().n(this, yv7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yv7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((bl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            kq5 kq5Var = this.K;
            if (kq5Var != null) {
                ((un2) kq5Var).A();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        hj6 hj6Var = this.T;
        if (hj6Var != null) {
            hj6Var.F();
        }
        x52 x52Var = this.W;
        if (x52Var != null) {
            x52Var.F();
        }
        aj6 aj6Var = this.T0;
        if (aj6Var != null) {
            nm.r(aj6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lj6 lj6Var = (lj6) arrayList.get(i);
            ImageReceiver imageReceiver = lj6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                lj6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        y7g y7gVar;
        super.onLowMemory();
        kq5 kq5Var = this.K;
        if (kq5Var == null || !this.A0 || (y7gVar = (y7g) ((ts2) ((u6a) ((un2) kq5Var).b).b).a) == null) {
            return;
        }
        try {
            lyh lyhVar = (lyh) y7gVar.c;
            lyhVar.V(lyhVar.R(), 6);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        kq5 kq5Var = this.K;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).C();
            } catch (Exception e) {
                tg4.g(e, true);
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
                ((bl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                tg4.g(e2, true);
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
        kq5 kq5Var = this.K;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).D();
            } catch (Throwable th) {
                tg4.g(th, true);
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
        aj6 aj6Var = this.T0;
        if (aj6Var != null) {
            nm.r(aj6Var);
            nm.i3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            tta ttaVar = this.r;
            if (ttaVar == null || ttaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(aje.d5));
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((u6a) ((un2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((u6a) ((un2) this.K).b).getParent()).removeView((u6a) ((un2) this.K).b);
            }
        } catch (Exception unused) {
        }
        a6 a6Var = this.S;
        if (a6Var != null) {
            a6Var.addView((u6a) ((un2) this.K).b, 0, nqh.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((u6a) ((un2) this.K).b, 0, nqh.e(-1, -1, 51));
        }
    }

    public final void p0(int i) {
        jyh pohVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<rq5> asList = Arrays.asList(new qq5(), new pq5());
        gq5 onCreateCircleOptions = ((q7i) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        tj2 tj2Var = (tj2) ((yd3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        tj2Var.getClass();
        tj2Var.a = latLng;
        double d = i;
        tj2 tj2Var2 = (tj2) ((yd3) onCreateCircleOptions).b;
        tj2Var2.b = d;
        if (A0()) {
            tj2Var2.d = -1771658281;
            tj2Var2.e = 476488663;
        } else {
            tj2Var2.d = -1774024971;
            tj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (rq5 rq5Var : asList) {
            if (rq5Var instanceof qq5) {
                arrayList.add(new y73(20.0f, (byte) 1));
            } else if (rq5Var instanceof pq5) {
                arrayList.add(new y73(20.0f, (byte) 0));
            }
        }
        tj2Var2.r = arrayList;
        tj2Var2.c = 2.0f;
        j85 j85Var = this.I;
        jf4 jf4Var = j85Var.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.b(R, tj2Var2);
            Parcel Q = e8hVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = zth.b;
            if (readStrongBinder == null) {
                pohVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                pohVar = queryLocalInterface instanceof jyh ? (jyh) queryLocalInterface : new poh(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            rj2 rj2Var = new rj2(pohVar);
            dy3 dy3Var = new dy3(j85Var, rj2Var, z, (byte) 10);
            j85Var.c.put(rj2Var, dy3Var);
            this.O = dy3Var;
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final Bitmap q0(lj6 lj6Var) {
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
                sd0 sd0Var = new sd0((wie) null);
                qzc qzcVar = lj6Var.c;
                if (qzcVar != null) {
                    sd0Var.p(qzcVar);
                } else {
                    tub tubVar = lj6Var.d;
                    if (tubVar != null) {
                        sd0Var.o(tubVar);
                    }
                }
                canvas.translate(nm.M(6.0f), nm.M(6.0f));
                sd0Var.setBounds(0, 0, nm.M(50.0f), nm.M(50.0f));
                sd0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = lj6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : lj6Var.h.m();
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
                tg4.g(th, true);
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
        iq5 onCreateLatLngBoundsBuilder = this.q0 ? ((q7i) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    t0c t0cVar = messageMedia.geo;
                    ((ae3) onCreateLatLngBoundsBuilder).w(new nq5(t0cVar.lat, t0cVar._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && xa7.G1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ti4((Object) this, (byte) 24)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, nm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.P3()) {
                try {
                    ae3 ae3Var = (ae3) onCreateLatLngBoundsBuilder;
                    nq5 a = ae3Var.s().a();
                    nq5 H0 = H0(a, 100.0d, 100.0d);
                    ae3Var.w(H0(a, -100.0d, -100.0d));
                    ae3Var.w(H0);
                    h85 s = ae3Var.s();
                    if (arrayList.size() > 1) {
                        try {
                            fq5 newCameraUpdateLatLngBounds = ((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(s, nm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            tg4.g(e, true);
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
                lj6 lj6Var = (lj6) arrayList2.get(i2);
                i85 i85Var = lj6Var.e;
                if (i85Var != null && (message = lj6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(i85Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new nq5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    iq5 onCreateLatLngBoundsBuilder = ((q7i) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        nq5 nq5Var = (nq5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((ae3) onCreateLatLngBoundsBuilder).w(nq5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = nq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = nq5Var.b;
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
                                tg4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            tg4.g(e, z2);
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
                        ae3 ae3Var = (ae3) onCreateLatLngBoundsBuilder;
                        ae3Var.w(new nq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        ae3Var.w(new nq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((ae3) onCreateLatLngBoundsBuilder).s(), nm.M(60.0f)));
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
                    this.R0 = ss6.A(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = ss6.A(73.0f, measuredHeight, i);
                } else {
                    this.R0 = ss6.A(66.0f, measuredHeight, i);
                }
                jj6 jj6Var = this.U0;
                if (jj6Var != null && jj6Var.Y(8) > 0) {
                    this.R0 -= nm.M(200.0f);
                }
                this.f0 = nm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = nm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((u6a) ((un2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    j85 j85Var = this.I;
                    if (j85Var != null) {
                        j85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
                    }
                    ((u6a) ((un2) this.K).b).setLayoutParams(layoutParams2);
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
        ArrayList arrayList = (ArrayList) getLocationController().c.f(xa7.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            s0(arrayList);
        }
        if (fj3.y(this.p0)) {
            tub O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (pe2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        qzd qzdVar = new qzd();
        long E0 = xa7.E0(this.M0.k);
        qzdVar.peer = getMessagesController().n1(E0);
        qzdVar.limit = 100;
        getConnectionsManager().sendRequest(qzdVar, new vw2(this, E0, (byte) 2));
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
