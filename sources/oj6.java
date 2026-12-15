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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class oj6 extends e implements ov7 {
    public Location A0;
    public int B0;
    public bs2 C0;
    public s65 D0;
    public boolean E;
    public boolean E0;
    public t65 F;
    public aq5 F0;
    public cq5 G;
    public wi6 G0;
    public hq5 H;
    public TLRPC.TL_channelLocation H0;
    public cq5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public bb7 J0;
    public float K;
    public boolean K0;
    public rq4 L;
    public boolean L0;
    public double M;
    public kj6 M0;
    public boolean N;
    public final byte N0;
    public h69 O;
    public int O0;
    public b6 P;
    public ij6 P0;
    public ej6 Q;
    public xi6 Q0;
    public cv R;
    public hj6 R0;
    public eg9 S;
    public vb5 S0;
    public f62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public ob6 V;
    public boolean V0;
    public jva W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public rm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public jva d;
    public TextureView d0;
    public LinearLayout e;
    public dr6 e0;
    public ImageView f;
    public final RectF f0;
    public final Paint g0;
    public TextView h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public long m0;
    public TextView n;
    public boolean n0;
    public final ArrayList o0;
    public final uo6 p0;
    public long q0;
    public jva r;
    public boolean r0;
    public vm5 s;
    public AnimatorSet s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public Location z0;

    /* JADX WARN: Multi-variable type inference failed */
    public oj6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.a0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Paint();
        this.j0 = true;
        this.k0 = false;
        this.l0 = true;
        this.n0 = true;
        this.o0 = new ArrayList();
        this.p0 = new uo6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (bm.q.x - a.getCurrentActionBarHeight()) - bm.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        bm.b0();
    }

    public static kq5 A0(kq5 kq5Var, double d, double d2) {
        double d3 = kq5Var.a;
        return new kq5(d3 + Math.toDegrees(d / 6366198.0d), kq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View m0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View m0 = m0(viewGroup.getChildAt(i), cls);
            if (m0 != null) {
                return m0;
            }
        }
        return null;
    }

    public final boolean B0() {
        GLSurfaceView gLSurfaceView;
        hq5 hq5Var = this.H;
        if (hq5Var == null || (gLSurfaceView = (GLSurfaceView) ((mo2) hq5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new a86(this, gLSurfaceView, (byte) 14));
        return true;
    }

    public final void C0(jj6 jj6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (jj6Var == null || (message = jj6Var.b) == null) {
            bb7 bb7Var = this.J0;
            if (bb7Var != null) {
                TLRPC.GeoPoint geoPoint = bb7Var.k.media.geo;
                d = geoPoint.lat;
                d2 = geoPoint._long;
            } else {
                TLRPC.GeoPoint geoPoint2 = this.H0.geo_point;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            }
        } else {
            TLRPC.GeoPoint geoPoint3 = message.media.geo;
            d = geoPoint3.lat;
            d2 = geoPoint3._long;
        }
        boolean z = o21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    public final void D0(final boolean z) {
        if (this.M0 == null || k0() || getParentActivity() == null || this.z0 == null || !h0()) {
            return;
        }
        final TLRPC.User X1 = si3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(dk.B(getParentActivity(), z, X1, new tl7() { // from class: zi6
            @Override // tl7
            public final void a(int i) {
                boolean z2 = z;
                oj6.this.x0(i, X1, z2);
            }
        }, null));
    }

    public final void E0() {
        SurfaceView surfaceView;
        if (this.e0 == null || this.H == null) {
            return;
        }
        TextureView textureView = this.d0;
        if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
            n7a n7aVar = (n7a) ((mo2) this.H).b;
            TextureView textureView2 = (TextureView) m0(n7aVar, TextureView.class);
            this.d0 = textureView2;
            dr6 dr6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) m0(n7aVar, SurfaceView.class) : null;
            if (dr6Var.d != surfaceView2) {
                dr6Var.d = surfaceView2;
                dr6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof lj6)) {
                    this.d0.setSurfaceTextureListener(new lj6(this, surfaceTextureListener));
                }
            }
            Q0();
        }
        TextureView textureView4 = this.d0;
        if (textureView4 == null) {
            this.e0.c();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof lj6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new lj6(this, surfaceTextureListener2));
    }

    public final void F0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        jj6 jj6Var = (jj6) this.p0.f(getUserConfig().e());
        bk6 h = getLocationController().h(this.m0);
        if (jj6Var != null && h != null && jj6Var.b.id == h.b) {
            kq5 kq5Var = new kq5(location.getLatitude(), location.getLongitude());
            jj6Var.e.b(kq5Var);
            s65 s65Var = jj6Var.f;
            if (s65Var != null) {
                s65Var.b(kq5Var);
            }
            if (this.q0 == jj6Var.a) {
                this.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jj6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            kq5 kq5Var2 = new kq5(location.getLatitude(), location.getLongitude());
            ej6 ej6Var = this.Q;
            if (ej6Var != null) {
                ej6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(kq5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(kq5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        h69 h69Var = this.O;
        if (h69Var != null) {
            h69Var.c(true);
        }
        rq4 rq4Var = this.L;
        if (rq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            hk2 hk2Var = (hk2) rq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            hk2Var.getClass();
            try {
                g2f g2fVar = (g2f) hk2Var.a;
                Parcel R = g2fVar.R();
                lwd.b(R, latLng);
                g2fVar.V(R, 3);
            } catch (RemoteException e) {
                zad.g(e);
                return;
            }
        }
        bs2 bs2Var = this.C0;
        if (bs2Var != null) {
            bs2Var.a(this.z0);
        }
        R0(true);
        S0();
    }

    public final void G0(View view) {
        rm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(s4e.l(getResourceProvider()));
        c.s(bm.M(23.0f));
        c.r(bm.M(6.0f));
        view.setBackground(c);
        t9f.a(view);
    }

    public final void H0(bb7 bb7Var) {
        this.J0 = bb7Var;
        this.m0 = bb7.B0(bb7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(jj6 jj6Var) {
        if (jj6Var.h == null) {
            TLRPC.User user = jj6Var.c;
            TLRPC.Chat chat = jj6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            ad0 ad0Var = new ad0((ayb) null);
            if (user != null) {
                ad0Var.q(user);
            } else {
                ad0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new v64(this, jj6Var, (byte) 20);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, ad0Var, null);
            jj6Var.h = imageReceiver;
        }
    }

    public final void J0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = bm.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = ck6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.O.M = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        h69 h69Var = this.O;
        if (h69Var != null) {
            h69Var.a();
        }
        s0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void K0(boolean z, boolean z2) {
        Boolean bool = this.W0;
        if (bool == null || bool.booleanValue() != z) {
            this.W0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(f73.h).setDuration(420L).withEndAction(new elc((byte) 24, this, z)).start();
            } else {
                textView.setVisibility(z ? 0 : 8);
                this.b.setAlpha(z ? 1.0f : 0.0f);
                this.b.setScaleX(z ? 1.0f : 0.7f);
                this.b.setScaleY(z ? 1.0f : 0.7f);
            }
        }
    }

    public final void L0() {
        if (this.F == null || !this.y0) {
            return;
        }
        bs2 bs2Var = this.C0;
        if (bs2Var == null) {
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
                bs2Var = new bs2(new wi6(this, (byte) 3));
                this.C0 = bs2Var;
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        bs2Var.a(this.z0);
        bs2 bs2Var2 = this.C0;
        if (bs2Var2.f) {
            return;
        }
        try {
            if (bs2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                bs2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                bs2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    bs2Var2.d = bs2Var2.b.getDefaultSensor(1);
                    bs2Var2.e = bs2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = bs2Var2.c;
            if (sensor != null) {
                bs2Var2.b.registerListener(bs2Var2, sensor, 1);
            } else {
                Sensor sensor2 = bs2Var2.d;
                if (sensor2 == null || bs2Var2.e == null) {
                    return;
                }
                bs2Var2.b.registerListener(bs2Var2, sensor2, 1);
                bs2Var2.b.registerListener(bs2Var2, bs2Var2.e, 1);
            }
            bs2Var2.f = true;
            bs2Var2.I = 0L;
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    public final void M0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            aq5 onCreateLocationRequest = ((lp3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((p65) onCreateLocationRequest).c();
            ((p65) this.F0).b();
            ((p65) this.F0).a();
            this.G0 = new wi6(this, (byte) 2);
        }
        try {
            ((lp3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void N0() {
        bs2 bs2Var = this.C0;
        if (bs2Var == null || !bs2Var.f) {
            return;
        }
        bs2Var.f = false;
        bs2Var.x = false;
        try {
            bs2Var.b.unregisterListener(bs2Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void O0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        fh9 M = this.R.M(0);
        if (M != null) {
            i = (int) M.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -bm.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            hq5 hq5Var = this.H;
            if (i2 <= 0) {
                if (((n7a) ((mo2) hq5Var).b).getVisibility() == 0) {
                    ((n7a) ((mo2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((n7a) ((mo2) hq5Var).b).getVisibility() == 4) {
                ((n7a) ((mo2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((n7a) ((mo2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((e37.x(53.0f, i2 - this.h0, bm.M(46.0f) + oh0.h(this.mSystemInsets.b)) - bm.M(7.0f)) / bm.M(48.0f));
                FrameLayout frameLayout2 = this.X;
                frameLayout2.setAlpha(l);
                frameLayout2.setVisibility(l > 0.0f ? 0 : 4);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setAlpha(l);
                frameLayout3.setVisibility(l > 0.0f ? 0 : 4);
                Q0();
            }
            View view = this.U;
            if (view != null) {
                int M2 = ((i2 / 2) + (i3 - bm.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M2;
                view.setTranslationY(M2);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((n7a) ((mo2) this.H).b).getLayoutParams()) == null || layoutParams.height == q0()) {
                return;
            }
            layoutParams.height = q0();
            t65 t65Var = this.F;
            if (t65Var != null) {
                t65Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
            }
            ((n7a) ((mo2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void P0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        eg9 eg9Var = this.S;
        if (!z) {
            eg9Var.setEmptyView(this.e);
            return;
        }
        eg9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void Q0() {
        hq5 hq5Var;
        b6 b6Var;
        dr6 dr6Var = this.e0;
        if (dr6Var == null || (hq5Var = this.H) == null) {
            return;
        }
        n7a n7aVar = (n7a) ((mo2) hq5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && n7aVar.getParent() != null && n7aVar.getVisibility() == 0;
        if (dr6Var.g != z) {
            dr6Var.g = z;
            if (z) {
                dr6Var.c();
            } else {
                dr6Var.f();
            }
        }
    }

    public final void R0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        bs2 bs2Var = this.C0;
        boolean z2 = bs2Var != null && bs2Var.H;
        try {
            s65 s65Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (s65Var == null) {
                yl4 yl4Var = (yl4) ((aff) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((xr6) yl4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                xr6 xr6Var = (xr6) yl4Var.b;
                xr6Var.r = true;
                xr6Var.e = 0.5f;
                xr6Var.f = 0.5f;
                xr6Var.d = h4e.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(yl4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                wr6 wr6Var = s65Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                wr6Var.getClass();
                try {
                    jxf jxfVar = (jxf) wr6Var.a;
                    Parcel R = jxfVar.R();
                    lwd.b(R, latLng);
                    jxfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new ks2(e);
                }
            }
            s65 s65Var2 = this.D0;
            if (s65Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    s65Var2.a.a(h4e.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    public final void S0() {
        TLRPC.MessageMedia messageMedia;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.r0) {
            K0(false, true);
            n0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((jj6) arrayList.get(i3)).b;
            if (message != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                i2++;
            }
        }
        boolean z = this.p0.f(getUserConfig().e()) != null;
        if (this.z0 != null && !z) {
            i2++;
        }
        K0(i2 >= 2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.h5));
        hashSet.add(Integer.valueOf(eyb.U6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.Bi));
        hashSet.add(Integer.valueOf(eyb.Xi));
        hashSet.add(Integer.valueOf(eyb.aj));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.qj));
        hashSet.add(Integer.valueOf(eyb.oj));
        hashSet.add(Integer.valueOf(eyb.pj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x083a, code lost:
    
        if (r32.H0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x083c, code lost:
    
        r0 = r32.H0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x083e, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0840, code lost:
    
        r32.Q.P = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0845, code lost:
    
        r0 = r32.J0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0847, code lost:
    
        if (r0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0849, code lost:
    
        r3 = r32.Q;
        r3.O = r0;
        r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0836, code lost:
    
        if (r0.E3() != false) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x06a9  */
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
        bb7 bb7Var;
        bb7 bb7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        ej6 ej6Var = this.Q;
        if (ej6Var != null) {
            ej6Var.F();
        }
        f62 f62Var = this.T;
        if (f62Var != null) {
            f62Var.F();
        }
        if (this.H0 != null) {
            Location location = new Location("network");
            this.A0 = location;
            location.setLatitude(this.H0.geo_point.lat);
            this.A0.setLongitude(this.H0.geo_point._long);
        } else if (this.J0 != null) {
            Location location2 = new Location("network");
            this.A0 = location2;
            location2.setLatitude(this.J0.k.media.geo.lat);
            this.A0.setLongitude(this.J0.k.media.geo._long);
        }
        final byte b2 = 1;
        this.k0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new cj6(this));
        iva D = this.simpleActionBar.D();
        jva a = D.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, ii6.M0(2131748408, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, ii6.M0(2131745588, null));
        this.d.e(4, R.drawable.msg_hybrid, ii6.M0(2131748996, null));
        this.d.setContentDescription(ii6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(ii6.M0(2131752179, null));
        } else {
            bb7 bb7Var3 = this.J0;
            if (bb7Var3 == null) {
                this.simpleActionBar.setTitle(ii6.M0(2131745090, null));
                if (b5 != 4) {
                    jva a2 = D.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new y20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(ii6.M0(2131745476, null));
                    this.r.setContentDescription(ii6.M0(2131745476, null));
                }
            } else if (bb7Var3.E3()) {
                this.simpleActionBar.setTitle(ii6.M0(2131753951, null));
                jva a3 = D.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, ii6.M0(2131750424, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(ii6.M0(2131752179, null));
                    } else {
                        this.simpleActionBar.setTitle(ii6.M0(2131745038, null));
                    }
                }
                if (b5 != 3) {
                    jva a4 = D.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, ii6.M0(2131747438, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, ii6.M0(2131745246, null));
                    }
                    this.W.setContentDescription(ii6.M0(2131754834, null));
                }
            }
        }
        FrameLayout mj6Var = new mj6(this, context);
        this.fragmentView = mj6Var;
        int i3 = eyb.b5;
        gzb.h(i3, getResourceProvider(), mj6Var);
        this.h0 = bm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new mc1(t0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, j3f.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = j3f.e(-1, -2, 83);
        e.bottomMargin = bm.M(1.0f) + bm.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            G0(textView);
            gzb.X(textView, eyb.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, j3f.e(-2, 58, 1));
            textView.setText(ii6.M0(2131747437, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: si6
                public final /* synthetic */ oj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t65 t65Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    oj6 oj6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            oj6Var.q0 = -1L;
                            oj6Var.K0 = true;
                            if (oj6Var.n0()) {
                                oj6Var.r0 = true;
                                oj6Var.K0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (oj6Var.getParentActivity() != null && oj6Var.z0 != null && oj6Var.h0() && oj6Var.F != null) {
                                vm5 vm5Var = oj6Var.s;
                                if (vm5Var != null) {
                                    vm5Var.f(true);
                                }
                                mj7.e1().edit().putInt("proximityhint", 3).commit();
                                bk6 h = oj6Var.getLocationController().h(oj6Var.m0);
                                if (oj6Var.y) {
                                    oj6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    oj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    rq4 rq4Var = oj6Var.L;
                                    if (rq4Var != null) {
                                        rq4Var.D();
                                        oj6Var.L = null;
                                    }
                                    oj6Var.y = true;
                                    oj6Var.s0().k(0L, 25, 0, null, new xi6(oj6Var, b8), new a86(oj6Var, h, (byte) 15));
                                    break;
                                } else {
                                    rq4 rq4Var2 = oj6Var.L;
                                    byte b10 = 6;
                                    if (rq4Var2 == null) {
                                        oj6Var.i0(500);
                                    } else {
                                        hk2 hk2Var = (hk2) rq4Var2.b;
                                        hk2Var.getClass();
                                        try {
                                            g2f g2fVar = (g2f) hk2Var.a;
                                            Parcel Q = g2fVar.Q(g2fVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            oj6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            zad.g(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = si3.D(oj6Var.m0) ? oj6Var.getMessagesController().X1(Long.valueOf(oj6Var.m0)) : null;
                                    Activity parentActivity = oj6Var.getParentActivity();
                                    wi6 wi6Var = new wi6(oj6Var, b10);
                                    v64 v64Var = new v64(oj6Var, X1, (byte) 21);
                                    xi6 xi6Var = new xi6(oj6Var, b7);
                                    h69 h69Var = new h69(parentActivity);
                                    h69Var.a = null;
                                    h69Var.d = -1;
                                    h69Var.e = false;
                                    h69Var.f = false;
                                    h69Var.h = null;
                                    h69Var.n = new Rect();
                                    h69Var.x = true;
                                    h69Var.G = f73.h;
                                    h69Var.setWillNotDraw(false);
                                    h69Var.R = xi6Var;
                                    h69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    gzb.x(h69Var, mutate, eyb.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    h69Var.y = i4;
                                    d69 d69Var = new d69(h69Var.getContext());
                                    h69Var.w = d69Var;
                                    d69Var.setBackgroundDrawable(mutate);
                                    d69Var.setPadding(i4, (bm.M(8.0f) + rect.top) - 1, i4, 0);
                                    d69Var.setVisibility(4);
                                    h69Var.addView(d69Var, 0, j3f.e(-1, -2, 80));
                                    ii6.l();
                                    h69Var.P = ii6.g0.booleanValue();
                                    h69Var.N = X1;
                                    h69Var.J = wi6Var;
                                    py7 py7Var = new py7(parentActivity, null);
                                    h69Var.H = py7Var;
                                    py7Var.setTextOffset(bm.M(10.0f));
                                    py7Var.setItemCount(5);
                                    py7 py7Var2 = new py7(parentActivity, null);
                                    h69Var.I = py7Var2;
                                    py7Var2.setItemCount(5);
                                    py7Var2.setTextOffset(-bm.M(10.0f));
                                    e69 e69Var = new e69(h69Var, parentActivity);
                                    h69Var.Q = e69Var;
                                    e69Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    e69Var.addView(frameLayout2, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(ii6.M0(2131748474, null));
                                    zu2.s(textView2, eyb.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new y52((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    e69Var.addView(linearLayout, j3f.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    h69Var.L = textView3;
                                    f69 f69Var = new f69(parentActivity);
                                    h69Var.K = f69Var;
                                    linearLayout.addView(py7Var, j3f.l(0.5f, 0, sv7.s4));
                                    py7Var.setFormatter(new c69(h69Var, (byte) 0));
                                    py7Var.setMinValue(0);
                                    py7Var.setMaxValue(10);
                                    py7Var.setWrapSelectorWheel(false);
                                    py7Var.setTextOffset(bm.M(20.0f));
                                    c69 c69Var = new c69(h69Var, (byte) 1);
                                    py7Var.setOnValueChangedListener(c69Var);
                                    py7Var2.setMinValue(0);
                                    py7Var2.setMaxValue(10);
                                    py7Var2.setWrapSelectorWheel(false);
                                    py7Var2.setTextOffset(-bm.M(20.0f));
                                    linearLayout.addView(py7Var2, j3f.l(0.5f, 0, sv7.s4));
                                    py7Var2.setFormatter(new c69(h69Var, (byte) 2));
                                    py7Var2.setOnValueChangedListener(c69Var);
                                    py7Var.setValue(0);
                                    py7Var2.setValue(6);
                                    e69Var.addView(frameLayout3, j3f.t(-1, 48, 83, 16, 15, 16, 16));
                                    f69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    f69Var.setGravity(17);
                                    gzb.X(f69Var, eyb.Bi, null);
                                    f69Var.setTextSize(1, 14.0f);
                                    f69Var.setMaxLines(2);
                                    f69Var.setTypeface(bm.o());
                                    f69Var.setBackgroundDrawable(wxb.f(eyb.xi, 4.0f));
                                    frameLayout3.addView(f69Var, j3f.c(48.0f, -1));
                                    f69Var.setOnClickListener(new ly8(h69Var, v64Var, (byte) 2));
                                    textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    gzb.X(textView3, eyb.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, j3f.c(48.0f, -1));
                                    d69Var.addView(e69Var, j3f.e(-1, -2, 51));
                                    oj6Var.O = h69Var;
                                    ((FrameLayout) oj6Var.fragmentView).addView(h69Var, j3f.c(-1.0f, -1));
                                    h69 h69Var2 = oj6Var.O;
                                    h69Var2.r = false;
                                    AnimatorSet animatorSet = h69Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        h69Var2.s = null;
                                    }
                                    d69 d69Var2 = h69Var2.w;
                                    Point point = bm.q;
                                    d69Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (h69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!h69Var2.r) {
                                        d69Var2.setVisibility(0);
                                        if (h69Var2.x) {
                                            h69Var2.setLayerType(2, null);
                                        }
                                        d69Var2.setTranslationY(d69Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        h69Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(d69Var2, (Property<d69, Float>) View.TRANSLATION_Y, 0.0f));
                                        h69Var2.s.setDuration(400L);
                                        h69Var2.s.setStartDelay(20L);
                                        h69Var2.s.setInterpolator(h69Var2.G);
                                        h69Var2.s.addListener(new g69(h69Var2, b9));
                                        sv7.e().k(101, 512);
                                        h69Var2.s.start();
                                    }
                                    h69Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                oj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                cg4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = oj6Var.N0;
                            Activity parentActivity2 = oj6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (oj6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oj6Var.getParentActivity());
                                    int i5 = eyb.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, oj6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, oj6Var.getResourceProvider());
                                    SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746946, null));
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = V2;
                                    alertDialog$Builder.g(ii6.M0(2131746942, null), new wi6(oj6Var, b7));
                                    alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                                    oj6Var.showDialog(deVar);
                                    break;
                                }
                            } else if (oj6Var.h0() || b11 == 3) {
                                if ((oj6Var.J0 != null && b11 != 3) || oj6Var.H0 != null) {
                                    if (oj6Var.z0 != null && (t65Var = oj6Var.F) != null) {
                                        t65Var.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude()), oj6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (oj6Var.z0 != null && oj6Var.F != null) {
                                    ImageView imageView = oj6Var.a;
                                    int i6 = eyb.ej;
                                    gzb.s(imageView, i6, oj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    oj6Var.a.setTag(Integer.valueOf(i6));
                                    oj6Var.Q.L(null);
                                    oj6Var.K0 = false;
                                    oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        wva titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            rm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(s4e.l(getResourceProvider()));
            c.s(bm.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (bm.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(bm.M(18.0f), max, bm.M(18.0f), max);
        } else {
            i = 2;
        }
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        G0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i4 = eyb.ej;
        ayb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(ii6.M0(2131754826, null));
        this.Y.addView(this.a, j3f.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: si6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t65 t65Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                oj6 oj6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        oj6Var.q0 = -1L;
                        oj6Var.K0 = true;
                        if (oj6Var.n0()) {
                            oj6Var.r0 = true;
                            oj6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (oj6Var.getParentActivity() != null && oj6Var.z0 != null && oj6Var.h0() && oj6Var.F != null) {
                            vm5 vm5Var = oj6Var.s;
                            if (vm5Var != null) {
                                vm5Var.f(true);
                            }
                            mj7.e1().edit().putInt("proximityhint", 3).commit();
                            bk6 h = oj6Var.getLocationController().h(oj6Var.m0);
                            if (oj6Var.y) {
                                oj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                oj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                rq4 rq4Var = oj6Var.L;
                                if (rq4Var != null) {
                                    rq4Var.D();
                                    oj6Var.L = null;
                                }
                                oj6Var.y = true;
                                oj6Var.s0().k(0L, 25, 0, null, new xi6(oj6Var, b8), new a86(oj6Var, h, (byte) 15));
                                break;
                            } else {
                                rq4 rq4Var2 = oj6Var.L;
                                byte b10 = 6;
                                if (rq4Var2 == null) {
                                    oj6Var.i0(500);
                                } else {
                                    hk2 hk2Var = (hk2) rq4Var2.b;
                                    hk2Var.getClass();
                                    try {
                                        g2f g2fVar = (g2f) hk2Var.a;
                                        Parcel Q = g2fVar.Q(g2fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        oj6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        zad.g(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = si3.D(oj6Var.m0) ? oj6Var.getMessagesController().X1(Long.valueOf(oj6Var.m0)) : null;
                                Activity parentActivity = oj6Var.getParentActivity();
                                wi6 wi6Var = new wi6(oj6Var, b10);
                                v64 v64Var = new v64(oj6Var, X1, (byte) 21);
                                xi6 xi6Var = new xi6(oj6Var, b7);
                                h69 h69Var = new h69(parentActivity);
                                h69Var.a = null;
                                h69Var.d = -1;
                                h69Var.e = false;
                                h69Var.f = false;
                                h69Var.h = null;
                                h69Var.n = new Rect();
                                h69Var.x = true;
                                h69Var.G = f73.h;
                                h69Var.setWillNotDraw(false);
                                h69Var.R = xi6Var;
                                h69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                gzb.x(h69Var, mutate, eyb.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                h69Var.y = i42;
                                d69 d69Var = new d69(h69Var.getContext());
                                h69Var.w = d69Var;
                                d69Var.setBackgroundDrawable(mutate);
                                d69Var.setPadding(i42, (bm.M(8.0f) + rect.top) - 1, i42, 0);
                                d69Var.setVisibility(4);
                                h69Var.addView(d69Var, 0, j3f.e(-1, -2, 80));
                                ii6.l();
                                h69Var.P = ii6.g0.booleanValue();
                                h69Var.N = X1;
                                h69Var.J = wi6Var;
                                py7 py7Var = new py7(parentActivity, null);
                                h69Var.H = py7Var;
                                py7Var.setTextOffset(bm.M(10.0f));
                                py7Var.setItemCount(5);
                                py7 py7Var2 = new py7(parentActivity, null);
                                h69Var.I = py7Var2;
                                py7Var2.setItemCount(5);
                                py7Var2.setTextOffset(-bm.M(10.0f));
                                e69 e69Var = new e69(h69Var, parentActivity);
                                h69Var.Q = e69Var;
                                e69Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                e69Var.addView(frameLayout2, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(ii6.M0(2131748474, null));
                                zu2.s(textView2, eyb.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                e69Var.addView(linearLayout, j3f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                h69Var.L = textView3;
                                f69 f69Var = new f69(parentActivity);
                                h69Var.K = f69Var;
                                linearLayout.addView(py7Var, j3f.l(0.5f, 0, sv7.s4));
                                py7Var.setFormatter(new c69(h69Var, (byte) 0));
                                py7Var.setMinValue(0);
                                py7Var.setMaxValue(10);
                                py7Var.setWrapSelectorWheel(false);
                                py7Var.setTextOffset(bm.M(20.0f));
                                c69 c69Var = new c69(h69Var, (byte) 1);
                                py7Var.setOnValueChangedListener(c69Var);
                                py7Var2.setMinValue(0);
                                py7Var2.setMaxValue(10);
                                py7Var2.setWrapSelectorWheel(false);
                                py7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(py7Var2, j3f.l(0.5f, 0, sv7.s4));
                                py7Var2.setFormatter(new c69(h69Var, (byte) 2));
                                py7Var2.setOnValueChangedListener(c69Var);
                                py7Var.setValue(0);
                                py7Var2.setValue(6);
                                e69Var.addView(frameLayout3, j3f.t(-1, 48, 83, 16, 15, 16, 16));
                                f69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                f69Var.setGravity(17);
                                gzb.X(f69Var, eyb.Bi, null);
                                f69Var.setTextSize(1, 14.0f);
                                f69Var.setMaxLines(2);
                                f69Var.setTypeface(bm.o());
                                f69Var.setBackgroundDrawable(wxb.f(eyb.xi, 4.0f));
                                frameLayout3.addView(f69Var, j3f.c(48.0f, -1));
                                f69Var.setOnClickListener(new ly8(h69Var, v64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                gzb.X(textView3, eyb.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, j3f.c(48.0f, -1));
                                d69Var.addView(e69Var, j3f.e(-1, -2, 51));
                                oj6Var.O = h69Var;
                                ((FrameLayout) oj6Var.fragmentView).addView(h69Var, j3f.c(-1.0f, -1));
                                h69 h69Var2 = oj6Var.O;
                                h69Var2.r = false;
                                AnimatorSet animatorSet = h69Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    h69Var2.s = null;
                                }
                                d69 d69Var2 = h69Var2.w;
                                Point point = bm.q;
                                d69Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (h69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!h69Var2.r) {
                                    d69Var2.setVisibility(0);
                                    if (h69Var2.x) {
                                        h69Var2.setLayerType(2, null);
                                    }
                                    d69Var2.setTranslationY(d69Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    h69Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(d69Var2, (Property<d69, Float>) View.TRANSLATION_Y, 0.0f));
                                    h69Var2.s.setDuration(400L);
                                    h69Var2.s.setStartDelay(20L);
                                    h69Var2.s.setInterpolator(h69Var2.G);
                                    h69Var2.s.addListener(new g69(h69Var2, b9));
                                    sv7.e().k(101, 512);
                                    h69Var2.s.start();
                                }
                                h69Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            oj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = oj6Var.N0;
                        Activity parentActivity2 = oj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (oj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oj6Var.getParentActivity());
                                int i5 = eyb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, oj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, oj6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746946, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(ii6.M0(2131746942, null), new wi6(oj6Var, b7));
                                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                                oj6Var.showDialog(deVar);
                                break;
                            }
                        } else if (oj6Var.h0() || b11 == 3) {
                            if ((oj6Var.J0 != null && b11 != 3) || oj6Var.H0 != null) {
                                if (oj6Var.z0 != null && (t65Var = oj6Var.F) != null) {
                                    t65Var.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude()), oj6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (oj6Var.z0 != null && oj6Var.F != null) {
                                ImageView imageView4 = oj6Var.a;
                                int i6 = eyb.ej;
                                gzb.s(imageView4, i6, oj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                oj6Var.a.setTag(Integer.valueOf(i6));
                                oj6Var.Q.L(null);
                                oj6Var.K0 = false;
                                oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        this.b = textView2;
        G0(textView2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 15.0f);
        gzb.X(this.b, eyb.xi, this.resourceProvider);
        this.b.setTypeface(bm.o());
        this.b.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.b.setText(ii6.M0(2131748462, null));
        this.Y.addView(this.b, j3f.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: si6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t65 t65Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                oj6 oj6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        oj6Var.q0 = -1L;
                        oj6Var.K0 = true;
                        if (oj6Var.n0()) {
                            oj6Var.r0 = true;
                            oj6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (oj6Var.getParentActivity() != null && oj6Var.z0 != null && oj6Var.h0() && oj6Var.F != null) {
                            vm5 vm5Var = oj6Var.s;
                            if (vm5Var != null) {
                                vm5Var.f(true);
                            }
                            mj7.e1().edit().putInt("proximityhint", 3).commit();
                            bk6 h = oj6Var.getLocationController().h(oj6Var.m0);
                            if (oj6Var.y) {
                                oj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                oj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                rq4 rq4Var = oj6Var.L;
                                if (rq4Var != null) {
                                    rq4Var.D();
                                    oj6Var.L = null;
                                }
                                oj6Var.y = true;
                                oj6Var.s0().k(0L, 25, 0, null, new xi6(oj6Var, b8), new a86(oj6Var, h, (byte) 15));
                                break;
                            } else {
                                rq4 rq4Var2 = oj6Var.L;
                                byte b10 = 6;
                                if (rq4Var2 == null) {
                                    oj6Var.i0(500);
                                } else {
                                    hk2 hk2Var = (hk2) rq4Var2.b;
                                    hk2Var.getClass();
                                    try {
                                        g2f g2fVar = (g2f) hk2Var.a;
                                        Parcel Q = g2fVar.Q(g2fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        oj6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        zad.g(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = si3.D(oj6Var.m0) ? oj6Var.getMessagesController().X1(Long.valueOf(oj6Var.m0)) : null;
                                Activity parentActivity = oj6Var.getParentActivity();
                                wi6 wi6Var = new wi6(oj6Var, b10);
                                v64 v64Var = new v64(oj6Var, X1, (byte) 21);
                                xi6 xi6Var = new xi6(oj6Var, b7);
                                h69 h69Var = new h69(parentActivity);
                                h69Var.a = null;
                                h69Var.d = -1;
                                h69Var.e = false;
                                h69Var.f = false;
                                h69Var.h = null;
                                h69Var.n = new Rect();
                                h69Var.x = true;
                                h69Var.G = f73.h;
                                h69Var.setWillNotDraw(false);
                                h69Var.R = xi6Var;
                                h69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                gzb.x(h69Var, mutate, eyb.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                h69Var.y = i42;
                                d69 d69Var = new d69(h69Var.getContext());
                                h69Var.w = d69Var;
                                d69Var.setBackgroundDrawable(mutate);
                                d69Var.setPadding(i42, (bm.M(8.0f) + rect.top) - 1, i42, 0);
                                d69Var.setVisibility(4);
                                h69Var.addView(d69Var, 0, j3f.e(-1, -2, 80));
                                ii6.l();
                                h69Var.P = ii6.g0.booleanValue();
                                h69Var.N = X1;
                                h69Var.J = wi6Var;
                                py7 py7Var = new py7(parentActivity, null);
                                h69Var.H = py7Var;
                                py7Var.setTextOffset(bm.M(10.0f));
                                py7Var.setItemCount(5);
                                py7 py7Var2 = new py7(parentActivity, null);
                                h69Var.I = py7Var2;
                                py7Var2.setItemCount(5);
                                py7Var2.setTextOffset(-bm.M(10.0f));
                                e69 e69Var = new e69(h69Var, parentActivity);
                                h69Var.Q = e69Var;
                                e69Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                e69Var.addView(frameLayout2, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ii6.M0(2131748474, null));
                                zu2.s(textView22, eyb.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                e69Var.addView(linearLayout, j3f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                h69Var.L = textView3;
                                f69 f69Var = new f69(parentActivity);
                                h69Var.K = f69Var;
                                linearLayout.addView(py7Var, j3f.l(0.5f, 0, sv7.s4));
                                py7Var.setFormatter(new c69(h69Var, (byte) 0));
                                py7Var.setMinValue(0);
                                py7Var.setMaxValue(10);
                                py7Var.setWrapSelectorWheel(false);
                                py7Var.setTextOffset(bm.M(20.0f));
                                c69 c69Var = new c69(h69Var, (byte) 1);
                                py7Var.setOnValueChangedListener(c69Var);
                                py7Var2.setMinValue(0);
                                py7Var2.setMaxValue(10);
                                py7Var2.setWrapSelectorWheel(false);
                                py7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(py7Var2, j3f.l(0.5f, 0, sv7.s4));
                                py7Var2.setFormatter(new c69(h69Var, (byte) 2));
                                py7Var2.setOnValueChangedListener(c69Var);
                                py7Var.setValue(0);
                                py7Var2.setValue(6);
                                e69Var.addView(frameLayout3, j3f.t(-1, 48, 83, 16, 15, 16, 16));
                                f69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                f69Var.setGravity(17);
                                gzb.X(f69Var, eyb.Bi, null);
                                f69Var.setTextSize(1, 14.0f);
                                f69Var.setMaxLines(2);
                                f69Var.setTypeface(bm.o());
                                f69Var.setBackgroundDrawable(wxb.f(eyb.xi, 4.0f));
                                frameLayout3.addView(f69Var, j3f.c(48.0f, -1));
                                f69Var.setOnClickListener(new ly8(h69Var, v64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                gzb.X(textView3, eyb.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, j3f.c(48.0f, -1));
                                d69Var.addView(e69Var, j3f.e(-1, -2, 51));
                                oj6Var.O = h69Var;
                                ((FrameLayout) oj6Var.fragmentView).addView(h69Var, j3f.c(-1.0f, -1));
                                h69 h69Var2 = oj6Var.O;
                                h69Var2.r = false;
                                AnimatorSet animatorSet = h69Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    h69Var2.s = null;
                                }
                                d69 d69Var2 = h69Var2.w;
                                Point point = bm.q;
                                d69Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (h69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!h69Var2.r) {
                                    d69Var2.setVisibility(0);
                                    if (h69Var2.x) {
                                        h69Var2.setLayerType(2, null);
                                    }
                                    d69Var2.setTranslationY(d69Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    h69Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(d69Var2, (Property<d69, Float>) View.TRANSLATION_Y, 0.0f));
                                    h69Var2.s.setDuration(400L);
                                    h69Var2.s.setStartDelay(20L);
                                    h69Var2.s.setInterpolator(h69Var2.G);
                                    h69Var2.s.addListener(new g69(h69Var2, b9));
                                    sv7.e().k(101, 512);
                                    h69Var2.s.start();
                                }
                                h69Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            oj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = oj6Var.N0;
                        Activity parentActivity2 = oj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (oj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oj6Var.getParentActivity());
                                int i5 = eyb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, oj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, oj6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746946, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(ii6.M0(2131746942, null), new wi6(oj6Var, b7));
                                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                                oj6Var.showDialog(deVar);
                                break;
                            }
                        } else if (oj6Var.h0() || b11 == 3) {
                            if ((oj6Var.J0 != null && b11 != 3) || oj6Var.H0 != null) {
                                if (oj6Var.z0 != null && (t65Var = oj6Var.F) != null) {
                                    t65Var.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude()), oj6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (oj6Var.z0 != null && oj6Var.F != null) {
                                ImageView imageView4 = oj6Var.a;
                                int i6 = eyb.ej;
                                gzb.s(imageView4, i6, oj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                oj6Var.a.setTag(Integer.valueOf(i6));
                                oj6Var.Q.L(null);
                                oj6Var.K0 = false;
                                oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        K0(false, false);
        ImageView imageView4 = new ImageView(context);
        this.c = imageView4;
        G0(imageView4);
        gzb.s(this.c, eyb.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(ii6.M0(2131754842, null));
        this.X.addView(this.c, j3f.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: si6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t65 t65Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                oj6 oj6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        oj6Var.q0 = -1L;
                        oj6Var.K0 = true;
                        if (oj6Var.n0()) {
                            oj6Var.r0 = true;
                            oj6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (oj6Var.getParentActivity() != null && oj6Var.z0 != null && oj6Var.h0() && oj6Var.F != null) {
                            vm5 vm5Var = oj6Var.s;
                            if (vm5Var != null) {
                                vm5Var.f(true);
                            }
                            mj7.e1().edit().putInt("proximityhint", 3).commit();
                            bk6 h = oj6Var.getLocationController().h(oj6Var.m0);
                            if (oj6Var.y) {
                                oj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                oj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                rq4 rq4Var = oj6Var.L;
                                if (rq4Var != null) {
                                    rq4Var.D();
                                    oj6Var.L = null;
                                }
                                oj6Var.y = true;
                                oj6Var.s0().k(0L, 25, 0, null, new xi6(oj6Var, b8), new a86(oj6Var, h, (byte) 15));
                                break;
                            } else {
                                rq4 rq4Var2 = oj6Var.L;
                                byte b10 = 6;
                                if (rq4Var2 == null) {
                                    oj6Var.i0(500);
                                } else {
                                    hk2 hk2Var = (hk2) rq4Var2.b;
                                    hk2Var.getClass();
                                    try {
                                        g2f g2fVar = (g2f) hk2Var.a;
                                        Parcel Q = g2fVar.Q(g2fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        oj6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        zad.g(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = si3.D(oj6Var.m0) ? oj6Var.getMessagesController().X1(Long.valueOf(oj6Var.m0)) : null;
                                Activity parentActivity = oj6Var.getParentActivity();
                                wi6 wi6Var = new wi6(oj6Var, b10);
                                v64 v64Var = new v64(oj6Var, X1, (byte) 21);
                                xi6 xi6Var = new xi6(oj6Var, b7);
                                h69 h69Var = new h69(parentActivity);
                                h69Var.a = null;
                                h69Var.d = -1;
                                h69Var.e = false;
                                h69Var.f = false;
                                h69Var.h = null;
                                h69Var.n = new Rect();
                                h69Var.x = true;
                                h69Var.G = f73.h;
                                h69Var.setWillNotDraw(false);
                                h69Var.R = xi6Var;
                                h69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                gzb.x(h69Var, mutate, eyb.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                h69Var.y = i42;
                                d69 d69Var = new d69(h69Var.getContext());
                                h69Var.w = d69Var;
                                d69Var.setBackgroundDrawable(mutate);
                                d69Var.setPadding(i42, (bm.M(8.0f) + rect.top) - 1, i42, 0);
                                d69Var.setVisibility(4);
                                h69Var.addView(d69Var, 0, j3f.e(-1, -2, 80));
                                ii6.l();
                                h69Var.P = ii6.g0.booleanValue();
                                h69Var.N = X1;
                                h69Var.J = wi6Var;
                                py7 py7Var = new py7(parentActivity, null);
                                h69Var.H = py7Var;
                                py7Var.setTextOffset(bm.M(10.0f));
                                py7Var.setItemCount(5);
                                py7 py7Var2 = new py7(parentActivity, null);
                                h69Var.I = py7Var2;
                                py7Var2.setItemCount(5);
                                py7Var2.setTextOffset(-bm.M(10.0f));
                                e69 e69Var = new e69(h69Var, parentActivity);
                                h69Var.Q = e69Var;
                                e69Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                e69Var.addView(frameLayout2, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ii6.M0(2131748474, null));
                                zu2.s(textView22, eyb.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                e69Var.addView(linearLayout, j3f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                h69Var.L = textView3;
                                f69 f69Var = new f69(parentActivity);
                                h69Var.K = f69Var;
                                linearLayout.addView(py7Var, j3f.l(0.5f, 0, sv7.s4));
                                py7Var.setFormatter(new c69(h69Var, (byte) 0));
                                py7Var.setMinValue(0);
                                py7Var.setMaxValue(10);
                                py7Var.setWrapSelectorWheel(false);
                                py7Var.setTextOffset(bm.M(20.0f));
                                c69 c69Var = new c69(h69Var, (byte) 1);
                                py7Var.setOnValueChangedListener(c69Var);
                                py7Var2.setMinValue(0);
                                py7Var2.setMaxValue(10);
                                py7Var2.setWrapSelectorWheel(false);
                                py7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(py7Var2, j3f.l(0.5f, 0, sv7.s4));
                                py7Var2.setFormatter(new c69(h69Var, (byte) 2));
                                py7Var2.setOnValueChangedListener(c69Var);
                                py7Var.setValue(0);
                                py7Var2.setValue(6);
                                e69Var.addView(frameLayout3, j3f.t(-1, 48, 83, 16, 15, 16, 16));
                                f69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                f69Var.setGravity(17);
                                gzb.X(f69Var, eyb.Bi, null);
                                f69Var.setTextSize(1, 14.0f);
                                f69Var.setMaxLines(2);
                                f69Var.setTypeface(bm.o());
                                f69Var.setBackgroundDrawable(wxb.f(eyb.xi, 4.0f));
                                frameLayout3.addView(f69Var, j3f.c(48.0f, -1));
                                f69Var.setOnClickListener(new ly8(h69Var, v64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                gzb.X(textView3, eyb.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, j3f.c(48.0f, -1));
                                d69Var.addView(e69Var, j3f.e(-1, -2, 51));
                                oj6Var.O = h69Var;
                                ((FrameLayout) oj6Var.fragmentView).addView(h69Var, j3f.c(-1.0f, -1));
                                h69 h69Var2 = oj6Var.O;
                                h69Var2.r = false;
                                AnimatorSet animatorSet = h69Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    h69Var2.s = null;
                                }
                                d69 d69Var2 = h69Var2.w;
                                Point point = bm.q;
                                d69Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (h69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!h69Var2.r) {
                                    d69Var2.setVisibility(0);
                                    if (h69Var2.x) {
                                        h69Var2.setLayerType(2, null);
                                    }
                                    d69Var2.setTranslationY(d69Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    h69Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(d69Var2, (Property<d69, Float>) View.TRANSLATION_Y, 0.0f));
                                    h69Var2.s.setDuration(400L);
                                    h69Var2.s.setStartDelay(20L);
                                    h69Var2.s.setInterpolator(h69Var2.G);
                                    h69Var2.s.addListener(new g69(h69Var2, b9));
                                    sv7.e().k(101, 512);
                                    h69Var2.s.start();
                                }
                                h69Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            oj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = oj6Var.N0;
                        Activity parentActivity2 = oj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (oj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oj6Var.getParentActivity());
                                int i5 = eyb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, oj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, oj6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746946, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(ii6.M0(2131746942, null), new wi6(oj6Var, b7));
                                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                                oj6Var.showDialog(deVar);
                                break;
                            }
                        } else if (oj6Var.h0() || b11 == 3) {
                            if ((oj6Var.J0 != null && b11 != 3) || oj6Var.H0 != null) {
                                if (oj6Var.z0 != null && (t65Var = oj6Var.F) != null) {
                                    t65Var.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude()), oj6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (oj6Var.z0 != null && oj6Var.F != null) {
                                ImageView imageView42 = oj6Var.a;
                                int i6 = eyb.ej;
                                gzb.s(imageView42, i6, oj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                oj6Var.a.setTag(Integer.valueOf(i6));
                                oj6Var.Q.L(null);
                                oj6Var.K0 = false;
                                oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new kq5(oj6Var.z0.getLatitude(), oj6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = si3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        bb7 bb7Var4 = this.J0;
        if (bb7Var4 != null && bb7Var4.E3()) {
            bb7 bb7Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = bb7Var5.k;
            if (message2.date + bb7.o1(message2).period > currentTime && (!bf2.T(M0) || M0.megagroup)) {
                bk6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (si3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                vm5 vm5Var = new vm5(context, 1);
                this.s = vm5Var;
                vm5Var.setLayerType(i, null);
                vm5 vm5Var2 = this.s;
                vm5Var2.d = 4000L;
                vm5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, bm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, j3f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, bm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                mj6Var.addView(this.e, j3f.c(-1.0f, -1));
                this.e.setOnTouchListener(new y52((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                gzb.s(this.f, eyb.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, j3f.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = eyb.R5;
                gzb.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(bm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(ii6.M0(2131747825, null));
                TextView m = dt8.m(this.e, this.h, j3f.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                gzb.X(m, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
                this.e.addView(this.n, j3f.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new cv((byte) 27, context, (Object) this);
                rm0 c2 = getBaseSimpleGlass().g.c(this.R, null, false);
                xm0 xm0Var = new xm0(getResourceProvider());
                xm0Var.e = new g10((byte) 21);
                xm0Var.d(-1, 553648127);
                xm0Var.c(0, 0);
                xm0Var.b(372454195, 0);
                float O = bm.O(8.0f);
                float f = -bm.O(0.6666667f);
                xm0Var.n = O;
                xm0Var.r = f;
                xm0Var.f = bm.O(0.55f);
                xm0Var.h = 0.0f;
                c2.q(xm0Var);
                c2.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
                c2.r(bm.M(12.0f));
                this.Z = c2;
                cv cvVar = this.R;
                ej6 ej6Var2 = new ej6(this, context, this.N0, this.m0, getResourceProvider(), this.w, b5 != 8);
                this.Q = ej6Var2;
                cvVar.setAdapter(ej6Var2);
                cv cvVar2 = this.R;
                ob6 ob6Var = new ob6(1, false);
                this.V = ob6Var;
                cvVar2.setLayoutManager(ob6Var);
                if (this.T0 == null) {
                    this.S0 = new vb5(context, this.resourceProvider);
                    hj6 hj6Var = new hj6(this, context, new jsa(this), this, new gj6(this), getResourceProvider());
                    this.R0 = hj6Var;
                    gzb.h(i3, getResourceProvider(), hj6Var);
                    i2 = -1;
                    this.R0.addView(this.S0, j3f.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    ve3 ve3Var = new ve3();
                    ve3Var.m = false;
                    ve3Var.C = false;
                    ve3Var.o(f73.h);
                    ve3Var.n(350L);
                    this.R.setItemAnimator(ve3Var);
                } else {
                    i2 = -1;
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                mj6Var.addView(this.R, j3f.e(i2, i2, 51));
                bb7Var = this.J0;
                if (bb7Var != null && (message = bb7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    ej6 ej6Var3 = this.Q;
                    ej6Var3.I = this.J0.k.media.address;
                    ej6Var3.Q();
                }
                this.R.setOnScrollListener(new bj6(this, b2));
                ((ve3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new v64(this, context, (byte) 19));
                this.R.setOnItemClickListener(new sf9(this) { // from class: vi6
                    public final /* synthetic */ oj6 b;

                    {
                        this.b = this;
                    }

                    @Override // sf9
                    public final void c(int i6, View view) {
                        bb7 bb7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        oj6 oj6Var = this.b;
                        switch (b6) {
                            case 0:
                                oj6Var.q0 = -1L;
                                byte b7 = oj6Var.N0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (bb7Var6 = oj6Var.J0) != null && (!bb7Var6.E3() || b7 == 6)) {
                                            t65 t65Var = oj6Var.F;
                                            if (t65Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                                                t65Var.b(((aff) j).newCameraUpdateLatLngZoom(new kq5(geoPoint.lat, geoPoint._long), oj6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (oj6Var.M0 != null && oj6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = bm.c0(oj6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = bm.c0(oj6Var.A0.getLongitude());
                                                oj6Var.M0.b(tL_messageMediaGeo, oj6Var.N0, true, 0, 0L);
                                                oj6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !oj6Var.getLocationController().i(oj6Var.m0) || oj6Var.Q.d(i6) != 7) {
                                            if (b7 != 2 || !oj6Var.getLocationController().i(oj6Var.m0) || oj6Var.Q.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = oj6Var.Q.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof jj6) {
                                                            jj6 jj6Var = (jj6) I;
                                                            oj6Var.q0 = jj6Var.a;
                                                            if (oj6Var.r0) {
                                                                oj6Var.r0 = false;
                                                                oj6Var.S0();
                                                            }
                                                            oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jj6Var.e.a(), oj6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        oj6Var.M0.b((TLRPC.TL_messageMediaVenue) I, oj6Var.N0, true, 0, 0L);
                                                        oj6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!oj6Var.getLocationController().i(oj6Var.m0)) {
                                                    oj6Var.D0(false);
                                                    break;
                                                } else {
                                                    oj6Var.getLocationController().k(oj6Var.m0);
                                                    oj6Var.Q.f();
                                                    oj6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                oj6Var.D0(oj6Var.getLocationController().h(oj6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            oj6Var.getLocationController().k(oj6Var.m0);
                                            oj6Var.Q.f();
                                            oj6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        t65 t65Var2 = oj6Var.F;
                                        if (t65Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = oj6Var.H0.geo_point;
                                            t65Var2.b(((aff) j2).newCameraUpdateLatLngZoom(new kq5(geoPoint2.lat, geoPoint2._long), oj6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) oj6Var.Q.I(i6)) != null) {
                                    if (oj6Var.m0 != 0) {
                                        de[] deVarArr = {new de(3, null, oj6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = oj6Var.getMessagesController().h1(-oj6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        deVarArr[0].setOnCancelListener(new pu0(oj6Var, oj6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new xc5(oj6Var, deVarArr, tL_messageMediaVenue, b9)), b8));
                                        oj6Var.showDialog(deVarArr[0]);
                                        break;
                                    } else {
                                        oj6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        oj6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                oj6Var.u0(i6);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                mj6Var.addView(this.P, mj6Var.indexOfChild(this.R), j3f.e(i2, i2, 51));
                hq5 onCreateMapView = ((aff) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((n7a) ((mo2) onCreateMapView).b).setAlpha(0.0f);
                hq5 hq5Var = this.H;
                mo2 mo2Var = (mo2) hq5Var;
                mo2Var.c = new wi6(this, b);
                mo2Var.d = new wi6(this, b2);
                mo2Var.e = new xi6(this, (byte) 7);
                new Thread(new yi6(this, hq5Var, b2)).start();
                bb7Var2 = this.J0;
                if (bb7Var2 != null) {
                    if (this.H0 == null) {
                        if (M0 != null && b5 == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, j3f.e(62, 76, 49));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(26.0f));
                            mf0Var.g(M0, new ad0(M0));
                            frameLayout2.addView(mf0Var, j3f.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = jo4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, j3f.e(28, 48, 49));
                            this.U = k;
                        }
                        eg9 eg9Var = new eg9(context, null);
                        this.S = eg9Var;
                        byte b6 = 8;
                        eg9Var.setVisibility(8);
                        this.S.setLayoutManager(new ob6(1, false));
                        f62 f62Var2 = new f62(this, context, getResourceProvider(), b5 == 8);
                        this.T = f62Var2;
                        f62Var2.n = new wi6(this, b6);
                        mj6Var.addView(this.S, j3f.e(i2, i2, 51));
                        this.S.setOnScrollListener(new bj6(this, b));
                        this.S.setOnItemClickListener(new sf9(this) { // from class: vi6
                            public final /* synthetic */ oj6 b;

                            {
                                this.b = this;
                            }

                            @Override // sf9
                            public final void c(int i6, View view) {
                                bb7 bb7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                oj6 oj6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        oj6Var.q0 = -1L;
                                        byte b7 = oj6Var.N0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (bb7Var6 = oj6Var.J0) != null && (!bb7Var6.E3() || b7 == 6)) {
                                                    t65 t65Var = oj6Var.F;
                                                    if (t65Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                                                        t65Var.b(((aff) j).newCameraUpdateLatLngZoom(new kq5(geoPoint.lat, geoPoint._long), oj6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (oj6Var.M0 != null && oj6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = bm.c0(oj6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = bm.c0(oj6Var.A0.getLongitude());
                                                        oj6Var.M0.b(tL_messageMediaGeo, oj6Var.N0, true, 0, 0L);
                                                        oj6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !oj6Var.getLocationController().i(oj6Var.m0) || oj6Var.Q.d(i6) != 7) {
                                                    if (b7 != 2 || !oj6Var.getLocationController().i(oj6Var.m0) || oj6Var.Q.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = oj6Var.Q.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof jj6) {
                                                                    jj6 jj6Var = (jj6) I;
                                                                    oj6Var.q0 = jj6Var.a;
                                                                    if (oj6Var.r0) {
                                                                        oj6Var.r0 = false;
                                                                        oj6Var.S0();
                                                                    }
                                                                    oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jj6Var.e.a(), oj6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                oj6Var.M0.b((TLRPC.TL_messageMediaVenue) I, oj6Var.N0, true, 0, 0L);
                                                                oj6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!oj6Var.getLocationController().i(oj6Var.m0)) {
                                                            oj6Var.D0(false);
                                                            break;
                                                        } else {
                                                            oj6Var.getLocationController().k(oj6Var.m0);
                                                            oj6Var.Q.f();
                                                            oj6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        oj6Var.D0(oj6Var.getLocationController().h(oj6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    oj6Var.getLocationController().k(oj6Var.m0);
                                                    oj6Var.Q.f();
                                                    oj6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                t65 t65Var2 = oj6Var.F;
                                                if (t65Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = oj6Var.H0.geo_point;
                                                    t65Var2.b(((aff) j2).newCameraUpdateLatLngZoom(new kq5(geoPoint2.lat, geoPoint2._long), oj6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) oj6Var.Q.I(i6)) != null) {
                                            if (oj6Var.m0 != 0) {
                                                de[] deVarArr = {new de(3, null, oj6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = oj6Var.getMessagesController().h1(-oj6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                deVarArr[0].setOnCancelListener(new pu0(oj6Var, oj6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new xc5(oj6Var, deVarArr, tL_messageMediaVenue, b9)), b8));
                                                oj6Var.showDialog(deVarArr[0]);
                                                break;
                                            } else {
                                                oj6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                oj6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        oj6Var.u0(i6);
                                        break;
                                }
                            }
                        });
                        bb7 bb7Var6 = this.J0;
                        if (bb7Var6 != null && b5 == 6) {
                            ej6 ej6Var4 = this.Q;
                            ej6Var4.O = bb7Var6;
                            ej6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(bm.M(10.0f));
                            undoViewArr[i6].setTranslationZ(bm.M(5.0f));
                            FrameLayout.LayoutParams d = j3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = bm.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i6], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = eyb.dj;
                            gzb.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        oh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        mj6Var.addView(this.navigationBarFadeView, j3f.e(i2, 0, 80));
                        baseSimpleGlass.k(mj6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new jc0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        eg9 eg9Var2 = this.S;
                        if (eg9Var2 != null) {
                            this.glassEngine.b(eg9Var2);
                        }
                        if (baseSimpleGlass.h != null && hoa.f()) {
                            this.e0 = new dr6(new xi6(this, (byte) 2));
                        }
                        e0();
                        P0();
                        return this.fragmentView;
                    }
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        vm5 vm5Var3 = new vm5(context, 1);
        this.s = vm5Var3;
        vm5Var3.setLayerType(i, null);
        vm5 vm5Var22 = this.s;
        vm5Var22.d = 4000L;
        vm5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, bm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, j3f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, bm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        mj6Var.addView(this.e, j3f.c(-1.0f, -1));
        this.e.setOnTouchListener(new y52((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        gzb.s(this.f, eyb.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, j3f.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = eyb.R5;
        gzb.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(bm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(ii6.M0(2131747825, null));
        TextView m2 = dt8.m(this.e, this.h, j3f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        gzb.X(m2, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        this.e.addView(this.n, j3f.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new cv((byte) 27, context, (Object) this);
        rm0 c22 = getBaseSimpleGlass().g.c(this.R, null, false);
        xm0 xm0Var2 = new xm0(getResourceProvider());
        xm0Var2.e = new g10((byte) 21);
        xm0Var2.d(-1, 553648127);
        xm0Var2.c(0, 0);
        xm0Var2.b(372454195, 0);
        float O2 = bm.O(8.0f);
        float f2 = -bm.O(0.6666667f);
        xm0Var2.n = O2;
        xm0Var2.r = f2;
        xm0Var2.f = bm.O(0.55f);
        xm0Var2.h = 0.0f;
        c22.q(xm0Var2);
        c22.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        c22.r(bm.M(12.0f));
        this.Z = c22;
        cv cvVar3 = this.R;
        ej6 ej6Var22 = new ej6(this, context, this.N0, this.m0, getResourceProvider(), this.w, b5 != 8);
        this.Q = ej6Var22;
        cvVar3.setAdapter(ej6Var22);
        cv cvVar22 = this.R;
        ob6 ob6Var2 = new ob6(1, false);
        this.V = ob6Var2;
        cvVar22.setLayoutManager(ob6Var2);
        if (this.T0 == null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        mj6Var.addView(this.R, j3f.e(i2, i2, 51));
        bb7Var = this.J0;
        if (bb7Var != null) {
            ej6 ej6Var32 = this.Q;
            ej6Var32.I = this.J0.k.media.address;
            ej6Var32.Q();
        }
        this.R.setOnScrollListener(new bj6(this, b2));
        ((ve3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new v64(this, context, (byte) 19));
        this.R.setOnItemClickListener(new sf9(this) { // from class: vi6
            public final /* synthetic */ oj6 b;

            {
                this.b = this;
            }

            @Override // sf9
            public final void c(int i62, View view2) {
                bb7 bb7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                oj6 oj6Var = this.b;
                switch (b62) {
                    case 0:
                        oj6Var.q0 = -1L;
                        byte b7 = oj6Var.N0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (bb7Var62 = oj6Var.J0) != null && (!bb7Var62.E3() || b7 == 6)) {
                                    t65 t65Var = oj6Var.F;
                                    if (t65Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                                        t65Var.b(((aff) j).newCameraUpdateLatLngZoom(new kq5(geoPoint.lat, geoPoint._long), oj6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (oj6Var.M0 != null && oj6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = bm.c0(oj6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = bm.c0(oj6Var.A0.getLongitude());
                                        oj6Var.M0.b(tL_messageMediaGeo, oj6Var.N0, true, 0, 0L);
                                        oj6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !oj6Var.getLocationController().i(oj6Var.m0) || oj6Var.Q.d(i62) != 7) {
                                    if (b7 != 2 || !oj6Var.getLocationController().i(oj6Var.m0) || oj6Var.Q.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = oj6Var.Q.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof jj6) {
                                                    jj6 jj6Var = (jj6) I;
                                                    oj6Var.q0 = jj6Var.a;
                                                    if (oj6Var.r0) {
                                                        oj6Var.r0 = false;
                                                        oj6Var.S0();
                                                    }
                                                    oj6Var.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jj6Var.e.a(), oj6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                oj6Var.M0.b((TLRPC.TL_messageMediaVenue) I, oj6Var.N0, true, 0, 0L);
                                                oj6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!oj6Var.getLocationController().i(oj6Var.m0)) {
                                            oj6Var.D0(false);
                                            break;
                                        } else {
                                            oj6Var.getLocationController().k(oj6Var.m0);
                                            oj6Var.Q.f();
                                            oj6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        oj6Var.D0(oj6Var.getLocationController().h(oj6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    oj6Var.getLocationController().k(oj6Var.m0);
                                    oj6Var.Q.f();
                                    oj6Var.finishFragment();
                                    break;
                                }
                            } else {
                                t65 t65Var2 = oj6Var.F;
                                if (t65Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = oj6Var.H0.geo_point;
                                    t65Var2.b(((aff) j2).newCameraUpdateLatLngZoom(new kq5(geoPoint2.lat, geoPoint2._long), oj6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) oj6Var.Q.I(i62)) != null) {
                            if (oj6Var.m0 != 0) {
                                de[] deVarArr = {new de(3, null, oj6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = oj6Var.getMessagesController().h1(-oj6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                deVarArr[0].setOnCancelListener(new pu0(oj6Var, oj6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new xc5(oj6Var, deVarArr, tL_messageMediaVenue, b9)), b8));
                                oj6Var.showDialog(deVarArr[0]);
                                break;
                            } else {
                                oj6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                oj6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        oj6Var.u0(i62);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        mj6Var.addView(this.P, mj6Var.indexOfChild(this.R), j3f.e(i2, i2, 51));
        hq5 onCreateMapView2 = ((aff) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((n7a) ((mo2) onCreateMapView2).b).setAlpha(0.0f);
        hq5 hq5Var2 = this.H;
        mo2 mo2Var2 = (mo2) hq5Var2;
        mo2Var2.c = new wi6(this, b);
        mo2Var2.d = new wi6(this, b2);
        mo2Var2.e = new xi6(this, (byte) 7);
        new Thread(new yi6(this, hq5Var2, b2)).start();
        bb7Var2 = this.J0;
        if (bb7Var2 != null) {
        }
    }

    public final jj6 d0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = bb7.C1(message.from_id);
        uo6 uo6Var = this.p0;
        jj6 jj6Var = (jj6) uo6Var.f(C1);
        if (jj6Var == null) {
            jj6Var = new jj6();
            jj6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                jj6Var.c = getMessagesController().X1(Long.valueOf(jj6Var.b.from_id.user_id));
                jj6Var.a = jj6Var.b.from_id.user_id;
            } else {
                long B0 = bb7.B0(message);
                if (si3.D(B0)) {
                    jj6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    jj6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                jj6Var.a = B0;
            }
            I0(jj6Var);
            try {
                yl4 yl4Var = (yl4) ((aff) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                xr6 xr6Var = (xr6) yl4Var.b;
                xr6 xr6Var2 = (xr6) yl4Var.b;
                xr6Var.a = new LatLng(d, d2);
                Bitmap j0 = j0(jj6Var);
                if (j0 != null) {
                    xr6Var2.d = h4e.a(j0);
                    xr6Var2.e = 0.5f;
                    xr6Var2.f = 0.8010882f;
                    jj6Var.e = this.F.a(yl4Var);
                    if (!tlc.D(jj6Var.c)) {
                        yl4 yl4Var2 = (yl4) ((aff) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((xr6) yl4Var2.b).a = new LatLng(d, d2);
                        xr6 xr6Var3 = (xr6) yl4Var2.b;
                        xr6Var3.r = true;
                        xr6Var3.e = 0.5f;
                        xr6Var3.f = 0.5f;
                        s65 a = this.F.a(yl4Var2);
                        jj6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            jj6Var.f.a.a(h4e.b(R.drawable.map_pin_cone2));
                            jj6Var.g = true;
                        } else {
                            a.c(0.0f);
                            jj6Var.f.a.a(h4e.b(R.drawable.map_pin_circle));
                            jj6Var.g = false;
                        }
                    }
                    this.o0.add(jj6Var);
                    uo6Var.k(jj6Var.a, jj6Var);
                    bk6 h = getLocationController().h(this.m0);
                    if (jj6Var.a == getUserConfig().e() && h != null && jj6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        wr6 wr6Var = jj6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        wr6Var.getClass();
                        try {
                            jxf jxfVar = (jxf) wr6Var.a;
                            Parcel R = jxfVar.R();
                            lwd.b(R, latLng);
                            jxfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new ks2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        } else {
            jj6Var.b = message;
            wr6 wr6Var2 = jj6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            wr6Var2.getClass();
            try {
                jxf jxfVar2 = (jxf) wr6Var2.a;
                Parcel R2 = jxfVar2.R();
                lwd.b(R2, latLng2);
                jxfVar2.V(R2, 3);
                if (this.q0 == jj6Var.a) {
                    this.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jj6Var.e.a()));
                }
            } catch (RemoteException e3) {
                zad.g(e3);
                return null;
            }
        }
        h69 h69Var = this.O;
        if (h69Var != null) {
            h69Var.c(true);
        }
        S0();
        return jj6Var;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ej6 ej6Var;
        ej6 ej6Var2;
        if (i == sv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == sv7.A4) {
            this.k0 = false;
            ej6 ej6Var3 = this.Q;
            if (ej6Var3 != null) {
                ej6Var3.O(false, false);
            }
            M0();
            return;
        }
        if (i == sv7.B4) {
            this.k0 = true;
            ej6 ej6Var4 = this.Q;
            if (ej6Var4 != null) {
                ej6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == sv7.I4) {
            ej6 ej6Var5 = this.Q;
            if (ej6Var5 != null) {
                ej6Var5.f();
            }
            S0();
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            boolean z = false;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                bb7 bb7Var = (bb7) arrayList.get(i3);
                boolean E3 = bb7Var.E3();
                TLRPC.Message message = bb7Var.k;
                if (E3) {
                    d0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && si3.D(bb7.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    rq4 rq4Var = this.L;
                    if (rq4Var != null) {
                        rq4Var.D();
                        this.L = null;
                    }
                }
            }
            if (!z || (ej6Var2 = this.Q) == null) {
                return;
            }
            ej6Var2.N(this.o0);
            return;
        }
        if (i == sv7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                bb7 bb7Var2 = (bb7) arrayList2.get(i4);
                if (bb7Var2.E3()) {
                    TLRPC.Message message2 = bb7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    jj6 jj6Var = (jj6) this.p0.f(peer != null ? bb7.C1(peer) : bb7.B0(message2));
                    if (jj6Var != null) {
                        bk6 h = getLocationController().h(longValue);
                        if (h == null || h.b != bb7Var2.f1()) {
                            TLRPC.Message message3 = bb7Var2.k;
                            jj6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            kq5 kq5Var = new kq5(geoPoint.lat, geoPoint._long);
                            jj6Var.e.b(kq5Var);
                            if (this.q0 == jj6Var.a) {
                                this.F.b(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jj6Var.e.a()));
                            }
                            s65 s65Var = jj6Var.f;
                            if (s65Var != null) {
                                s65Var.a();
                                jj6Var.f.b(kq5Var);
                                int i5 = bb7Var2.k.media.heading;
                                if (i5 != 0) {
                                    jj6Var.f.c(i5);
                                    if (!jj6Var.g) {
                                        jj6Var.f.a.a(h4e.b(R.drawable.map_pin_cone2));
                                        jj6Var.g = true;
                                    }
                                } else if (jj6Var.g) {
                                    jj6Var.f.c(0.0f);
                                    jj6Var.f.a.a(h4e.b(R.drawable.map_pin_circle));
                                    jj6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (ej6Var = this.Q) != null) {
                ej6Var.f();
                h69 h69Var = this.O;
                if (h69Var != null) {
                    h69Var.c(true);
                }
            }
            if (z2) {
                S0();
            }
        }
    }

    public final void e0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        vw5 vw5Var = this.mSystemInsets;
        int i = vw5Var.b;
        int i2 = vw5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = oh0.h(i) - bm.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        eg9 eg9Var = this.S;
        if (eg9Var != null) {
            eg9Var.setClipToPadding(false);
            oh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            o0(false);
        }
    }

    public final void f0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = eyb.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        eg9 eg9Var = this.S;
        if (eg9Var != null && eg9Var.getVisibility() == 0) {
            eg9 eg9Var2 = this.S;
            em0.a(eg9Var2, canvas, rectF, eg9Var2, viewGroup);
            return;
        }
        if (this.P.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.P.getX(), this.P.getY());
            canvas.clipRect(0.0f, 0.0f, this.P.getWidth(), viewGroup.getHeight() - this.P.getY());
            Drawable background = this.P.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            hq5 hq5Var = this.H;
            n7a n7aVar = hq5Var != null ? (n7a) ((mo2) hq5Var).b : null;
            if (n7aVar != null && n7aVar.getParent() == this.P && n7aVar.getVisibility() == 0 && n7aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && itc.c(this.d0, this.P, rectF2)) {
                    if (n7aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (n7aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(n7aVar.getX(), n7aVar.getY(), n7aVar.getX() + n7aVar.getWidth(), n7aVar.getY() + n7aVar.getHeight());
                    this.e0.a(canvas, rectF2, n7aVar.getAlpha());
                }
            }
            View view = this.U;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.R.getVisibility() == 0) {
            int M = bm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(sv7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            cv cvVar = this.R;
            em0.a(cvVar, canvas2, rectF, cvVar, viewGroup);
            canvas2.restore();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean finishFragment(boolean z) {
        if (B0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final void g0() {
        rm0 rm0Var = this.Z;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        cv cvVar = this.R;
        if (cvVar != null) {
            cvVar.invalidate();
        }
        if (this.F != null) {
            int i = bm.B(getThemedColor(eyb.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((aff) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    rq4 rq4Var = this.L;
                    if (rq4Var != null) {
                        rq4Var.G(-1);
                        this.L.E(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                rq4 rq4Var2 = this.L;
                if (rq4Var2 != null) {
                    rq4Var2.G(-16777216);
                    this.L.E(TLObject.FLAG_29);
                }
            }
            E0();
        }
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
            arrayList.add(new izb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.oj));
            i++;
        }
        arrayList.add(new izb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b5));
        jva jvaVar = this.r;
        arrayList.add(new izb(jvaVar != null ? jvaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.d5));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.bj));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.cj));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.hj));
        arrayList.add(new izb(this.R, 393216, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Wi));
        arrayList.add(new izb(this.R, 393216, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Zi));
        arrayList.add(new izb(this.R, 393248, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Vi));
        arrayList.add(new izb(this.R, 393248, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Yi));
        arrayList.add(new izb(this.R, 196608, new Class[]{dk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (hzb) null, eyb.zi));
        return arrayList;
    }

    public final boolean h0() {
        if (k0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = eyb.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = ii6.M0(2131749268, null);
                    alertDialog$Builder.j(ii6.M0(2131751765, null), new wi6(this, (byte) 5));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                cg4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void i0(int i) {
        acf g2fVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<oq5> asList = Arrays.asList(new nq5(), new mq5());
        dq5 onCreateCircleOptions = ((aff) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        jk2 jk2Var = (jk2) ((w64) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        jk2Var.getClass();
        jk2Var.a = latLng;
        double d = i;
        jk2 jk2Var2 = (jk2) ((w64) onCreateCircleOptions).a;
        jk2Var2.b = d;
        if (t0()) {
            jk2Var2.d = -1771658281;
            jk2Var2.e = 476488663;
        } else {
            jk2Var2.d = -1774024971;
            jk2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (oq5 oq5Var : asList) {
            if (oq5Var instanceof nq5) {
                arrayList.add(new t83(20.0f, (byte) 1));
            } else if (oq5Var instanceof mq5) {
                arrayList.add(new t83(20.0f, (byte) 0));
            }
        }
        jk2Var2.r = arrayList;
        jk2Var2.c = 2.0f;
        t65 t65Var = this.F;
        yt4 yt4Var = t65Var.a;
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel R = uleVar.R();
            lwd.b(R, jk2Var2);
            Parcel Q = uleVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = q7f.b;
            if (readStrongBinder == null) {
                g2fVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                g2fVar = queryLocalInterface instanceof acf ? (acf) queryLocalInterface : new g2f(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            hk2 hk2Var = new hk2(g2fVar);
            rq4 rq4Var = new rq4(t65Var, hk2Var, z, (byte) 3);
            t65Var.c.put(hk2Var, rq4Var);
            this.L = rq4Var;
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(getThemedColor(eyb.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final Bitmap j0(jj6 jj6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bm.M(62.0f), bm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, bm.M(62.0f), bm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                ad0 ad0Var = new ad0((ayb) null);
                TLRPC.User user = jj6Var.c;
                if (user != null) {
                    ad0Var.q(user);
                } else {
                    TLRPC.Chat chat = jj6Var.d;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                canvas.translate(bm.M(6.0f), bm.M(6.0f));
                ad0Var.setBounds(0, 0, bm.M(50.0f), bm.M(50.0f));
                ad0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = jj6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : jj6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = bm.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(bm.M(6.0f), bm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(bm.M(6.0f), bm.M(6.0f), bm.M(56.0f), bm.M(56.0f));
                    canvas.drawRoundRect(rectF, bm.M(25.0f), bm.M(25.0f), paint);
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
                cg4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean k0() {
        return this instanceof nv1;
    }

    public final void l0(ArrayList arrayList) {
        fq5 onCreateLatLngBoundsBuilder = this.n0 ? ((aff) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((pd3) onCreateLatLngBoundsBuilder).D(new kq5(geoPoint.lat, geoPoint._long));
                }
                d0(message);
                if (this.c.getVisibility() != 8 && bb7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new qx4((Object) this, (byte) 21)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.B0(0, bm.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.E3()) {
                try {
                    pd3 pd3Var = (pd3) onCreateLatLngBoundsBuilder;
                    kq5 a = pd3Var.r().a();
                    kq5 A0 = A0(a, 100.0d, 100.0d);
                    pd3Var.D(A0(a, -100.0d, -100.0d));
                    pd3Var.D(A0);
                    r65 r = pd3Var.r();
                    if (arrayList.size() > 1) {
                        try {
                            cq5 newCameraUpdateLatLngBounds = ((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(r, bm.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean n0() {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i;
        boolean z3 = false;
        if (this.F != null) {
            ArrayList arrayList = new ArrayList();
            int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
            ArrayList arrayList2 = this.o0;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                jj6 jj6Var = (jj6) arrayList2.get(i2);
                s65 s65Var = jj6Var.e;
                if (s65Var != null && (message = jj6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(s65Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new kq5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    fq5 onCreateLatLngBoundsBuilder = ((aff) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        kq5 kq5Var = (kq5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((pd3) onCreateLatLngBoundsBuilder).D(kq5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = kq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = kq5Var.b;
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
                                cg4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            cg4.g(e, z2);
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
                        pd3 pd3Var = (pd3) onCreateLatLngBoundsBuilder;
                        pd3Var.D(new kq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        pd3Var.D(new kq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((aff) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((pd3) onCreateLatLngBoundsBuilder).r(), bm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    public final void o0(boolean z) {
        if (this.R != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = e37.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = e37.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = e37.x(66.0f, measuredHeight, i);
                }
                hj6 hj6Var = this.R0;
                if (hj6Var != null && hj6Var.Y(8) > 0) {
                    this.O0 -= bm.M(200.0f);
                }
                this.c0 = bm.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = bm.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((n7a) ((mo2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = q0();
                    t65 t65Var = this.F;
                    if (t65Var != null) {
                        t65Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
                    }
                    ((n7a) ((mo2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    O0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -bm.M(i2));
                O0(false);
                this.R.post(new ox1(this, i2, b2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        h69 h69Var = this.O;
        if (h69Var == null) {
            hq5 hq5Var = this.H;
            if (hq5Var == null || ((GLSurfaceView) ((mo2) hq5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                B0();
            }
        } else if (z) {
            h69Var.a();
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
        getNotificationCenter().b(this, sv7.s);
        sv7.e().b(this, sv7.A4);
        sv7.e().b(this, sv7.B4);
        sv7.e().b(this, sv7.I4);
        bb7 bb7Var = this.J0;
        if (bb7Var != null && bb7Var.E3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, sv7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dr6 dr6Var = this.e0;
        if (dr6Var != null) {
            dr6Var.i = true;
            dr6Var.g = false;
            dr6Var.f();
            dr6Var.d = null;
            dr6Var.e = null;
            dr6Var.f = null;
        }
        sv7.e().n(this, sv7.A4);
        sv7.e().n(this, sv7.B4);
        sv7.e().n(this, sv7.I4);
        getNotificationCenter().n(this, sv7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, sv7.o0);
        N0();
        if (this.G0 != null) {
            try {
                ((lp3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            hq5 hq5Var = this.H;
            if (hq5Var != null) {
                ((mo2) hq5Var).y();
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        ej6 ej6Var = this.Q;
        if (ej6Var != null) {
            ej6Var.F();
        }
        f62 f62Var = this.T;
        if (f62Var != null) {
            f62Var.F();
        }
        xi6 xi6Var = this.Q0;
        if (xi6Var != null) {
            bm.r(xi6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jj6 jj6Var = (jj6) arrayList.get(i);
            ImageReceiver imageReceiver = jj6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                jj6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        cn9 cn9Var;
        super.onLowMemory();
        hq5 hq5Var = this.H;
        if (hq5Var == null || !this.x0 || (cn9Var = (cn9) ((z7c) ((n7a) ((mo2) hq5Var).b).b).b) == null) {
            return;
        }
        try {
            ccf ccfVar = (ccf) cn9Var.c;
            ccfVar.V(ccfVar.R(), 6);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hq5 hq5Var = this.H;
        if (hq5Var != null && this.x0) {
            try {
                ((mo2) hq5Var).z();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        N0();
        if (this.G0 != null) {
            try {
                ((lp3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
        Q0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
        hq5 hq5Var = this.H;
        if (hq5Var != null && this.x0) {
            try {
                ((mo2) hq5Var).B();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        this.y0 = true;
        L0();
        M0();
        E0();
        o0(true);
        if (k0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        xi6 xi6Var = this.Q0;
        if (xi6Var != null) {
            bm.r(xi6Var);
            bm.g3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            jva jvaVar = this.r;
            if (jvaVar == null || jvaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(eyb.d5));
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((n7a) ((mo2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((n7a) ((mo2) this.H).b).getParent()).removeView((n7a) ((mo2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((n7a) ((mo2) this.H).b, 0, j3f.e(-1, q0(), 51));
            O0(false);
            z0();
            E0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((n7a) ((mo2) this.H).b, 0, j3f.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return bm.M(10.0f) + this.h0 + this.c0;
    }

    public final int q0() {
        return bm.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean r0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(bb7.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            l0(arrayList);
        }
        if (si3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (bf2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = bb7.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new qx2(this, B0, (byte) 1));
        return arrayList != null;
    }

    public final UndoView s0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.P.removeView(undoViewArr[0]);
            this.P.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final boolean t0() {
        return (getResourceProvider() == null && eyb.I.o()) || bm.B(getThemedColor(eyb.X5)) < 0.721f;
    }

    public final /* synthetic */ void u0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.x(true);
        boolean equals = "pin".equals(H.icon);
        t65 t65Var = this.F;
        if (equals) {
            e = t65Var.e();
            f = 4.0f;
        } else {
            e = t65Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        t65 t65Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        t65Var2.b(((aff) j).newCameraUpdateLatLngZoom(new kq5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ void v0() {
        xi6 xi6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (xi6Var = this.Q0) == null) {
            return;
        }
        bm.g3(xi6Var, 5000L);
    }

    public final /* synthetic */ void w0() {
        this.glassEngine.g();
    }

    public final void x0(int i, TLRPC.User user, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            J0(i, 0, user);
            return;
        }
        bk6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = ck6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = bm.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = bm.c0(location.getLongitude());
            tL_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = tL_messages_editMessage.media;
            TLRPC.InputGeoPoint inputGeoPoint = inputMedia.geo_point;
            if (inputGeoPoint.accuracy_radius != 0) {
                inputGeoPoint.flags |= 1;
            }
            int i2 = h.g;
            int i3 = h.f;
            if (i2 != i3) {
                inputMedia.proximity_notification_radius = i3;
                inputMedia.flags |= 8;
            }
            inputMedia.heading = ck6.e(location);
            TLRPC.InputMedia inputMedia2 = tL_messages_editMessage.media;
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
            bb7 bb7Var = h.h;
            if (bb7Var != null && (message = bb7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().v1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            sv7.e().k(sv7.I4, new Object[0]);
        }
    }

    public final /* synthetic */ void y0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void z0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = mj7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (si3.D(this.m0)) {
            this.s.u(ii6.a0("ProximityTooltioUser", null, 2131746254, tlc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(ii6.M0(2131746255, null));
        }
        this.s.w();
    }
}
