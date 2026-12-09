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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class qi6 extends e implements zu7 {
    public Location A0;
    public int B0;
    public qr2 C0;
    public z55 D0;
    public boolean E;
    public boolean E0;
    public a65 F;
    public dp5 F0;
    public fp5 G;
    public yh6 G0;
    public kp5 H;
    public TLRPC.TL_channelLocation H0;
    public fp5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public pa7 J0;
    public float K;
    public boolean K0;
    public dq4 L;
    public boolean L0;
    public double M;
    public mi6 M0;
    public boolean N;
    public final byte N0;
    public m59 O;
    public int O0;
    public b6 P;
    public ki6 P0;
    public gi6 Q;
    public zh6 Q0;
    public cv R;
    public ji6 R0;
    public hf9 S;
    public bb5 S0;
    public i62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public ra6 V;
    public boolean V0;
    public eua W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public qm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public eua d;
    public TextureView d0;
    public LinearLayout e;
    public hq6 e0;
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
    public final wn6 p0;
    public long q0;
    public eua r;
    public boolean r0;
    public yl5 s;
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
    public qi6(int i) {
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
        this.p0 = new wn6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (bm.q.x - a.getCurrentActionBarHeight()) - bm.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        bm.b0();
    }

    public static View l0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View l0 = l0(viewGroup.getChildAt(i), cls);
            if (l0 != null) {
                return l0;
            }
        }
        return null;
    }

    public static np5 z0(np5 np5Var, double d, double d2) {
        double d3 = np5Var.a;
        return new np5(d3 + Math.toDegrees(d / 6366198.0d), np5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        kp5 kp5Var = this.H;
        if (kp5Var == null || (gLSurfaceView = (GLSurfaceView) ((ao2) kp5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new g76(this, gLSurfaceView, (byte) 14));
        return true;
    }

    public final void B0(li6 li6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (li6Var == null || (message = li6Var.b) == null) {
            pa7 pa7Var = this.J0;
            if (pa7Var != null) {
                TLRPC.GeoPoint geoPoint = pa7Var.k.media.geo;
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
                mf4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User X1 = gi3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(dk.B(getParentActivity(), z, X1, new fl7() { // from class: bi6
            @Override // fl7
            public final void a(int i) {
                boolean z2 = z;
                qi6.this.w0(i, X1, z2);
            }
        }, null));
    }

    public final void D0() {
        SurfaceView surfaceView;
        if (this.e0 == null || this.H == null) {
            return;
        }
        TextureView textureView = this.d0;
        if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
            pu puVar = (pu) ((ao2) this.H).b;
            TextureView textureView2 = (TextureView) l0(puVar, TextureView.class);
            this.d0 = textureView2;
            hq6 hq6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(puVar, SurfaceView.class) : null;
            if (hq6Var.d != surfaceView2) {
                hq6Var.d = surfaceView2;
                hq6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof ni6)) {
                    this.d0.setSurfaceTextureListener(new ni6(this, surfaceTextureListener));
                }
            }
            P0();
        }
        TextureView textureView4 = this.d0;
        if (textureView4 == null) {
            this.e0.c();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof ni6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new ni6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        li6 li6Var = (li6) this.p0.f(getUserConfig().e());
        dj6 h = getLocationController().h(this.m0);
        if (li6Var != null && h != null && li6Var.b.id == h.b) {
            np5 np5Var = new np5(location.getLatitude(), location.getLongitude());
            li6Var.e.b(np5Var);
            z55 z55Var = li6Var.f;
            if (z55Var != null) {
                z55Var.b(np5Var);
            }
            if (this.q0 == li6Var.a) {
                this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(li6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            np5 np5Var2 = new np5(location.getLatitude(), location.getLongitude());
            gi6 gi6Var = this.Q;
            if (gi6Var != null) {
                gi6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(np5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(np5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        m59 m59Var = this.O;
        if (m59Var != null) {
            m59Var.c(true);
        }
        dq4 dq4Var = this.L;
        if (dq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            vj2 vj2Var = (vj2) dq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            vj2Var.getClass();
            try {
                k0f k0fVar = (k0f) vj2Var.a;
                Parcel R = k0fVar.R();
                oud.b(R, latLng);
                k0fVar.V(R, 3);
            } catch (RemoteException e) {
                c9d.j(e);
                return;
            }
        }
        qr2 qr2Var = this.C0;
        if (qr2Var != null) {
            qr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        qm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(v2e.l(getResourceProvider()));
        c.s(bm.M(23.0f));
        c.r(bm.M(6.0f));
        view.setBackground(c);
        w7f.a(view);
    }

    public final void G0(pa7 pa7Var) {
        this.J0 = pa7Var;
        this.m0 = pa7.B0(pa7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(li6 li6Var) {
        if (li6Var.h == null) {
            TLRPC.User user = li6Var.c;
            TLRPC.Chat chat = li6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            zc0 zc0Var = new zc0((iwb) null);
            if (user != null) {
                zc0Var.q(user);
            } else {
                zc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new g64(this, li6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, zc0Var, null);
            li6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = bm.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = ej6.e(this.z0);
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
        m59 m59Var = this.O;
        if (m59Var != null) {
            m59Var.a();
        }
        r0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void J0(boolean z, boolean z2) {
        Boolean bool = this.W0;
        if (bool == null || bool.booleanValue() != z) {
            this.W0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(t63.h).setDuration(420L).withEndAction(new mjc((byte) 24, this, z)).start();
            } else {
                textView.setVisibility(z ? 0 : 8);
                this.b.setAlpha(z ? 1.0f : 0.0f);
                this.b.setScaleX(z ? 1.0f : 0.7f);
                this.b.setScaleY(z ? 1.0f : 0.7f);
            }
        }
    }

    public final void K0() {
        if (this.F == null || !this.y0) {
            return;
        }
        qr2 qr2Var = this.C0;
        if (qr2Var == null) {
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
                qr2Var = new qr2(new yh6(this, (byte) 3));
                this.C0 = qr2Var;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        qr2Var.a(this.z0);
        qr2 qr2Var2 = this.C0;
        if (qr2Var2.f) {
            return;
        }
        try {
            if (qr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                qr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                qr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    qr2Var2.d = qr2Var2.b.getDefaultSensor(1);
                    qr2Var2.e = qr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = qr2Var2.c;
            if (sensor != null) {
                qr2Var2.b.registerListener(qr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = qr2Var2.d;
                if (sensor2 == null || qr2Var2.e == null) {
                    return;
                }
                qr2Var2.b.registerListener(qr2Var2, sensor2, 1);
                qr2Var2.b.registerListener(qr2Var2, qr2Var2.e, 1);
            }
            qr2Var2.f = true;
            qr2Var2.I = 0L;
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            dp5 onCreateLocationRequest = ((xo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((w55) onCreateLocationRequest).c();
            ((w55) this.F0).b();
            ((w55) this.F0).a();
            this.G0 = new yh6(this, (byte) 2);
        }
        try {
            ((xo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void M0() {
        qr2 qr2Var = this.C0;
        if (qr2Var == null || !qr2Var.f) {
            return;
        }
        qr2Var.f = false;
        qr2Var.x = false;
        try {
            qr2Var.b.unregisterListener(qr2Var);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        ig9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -bm.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            kp5 kp5Var = this.H;
            if (i2 <= 0) {
                if (((pu) ((ao2) kp5Var).b).getVisibility() == 0) {
                    ((pu) ((ao2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((pu) ((ao2) kp5Var).b).getVisibility() == 4) {
                ((pu) ((ao2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((pu) ((ao2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((j07.x(53.0f, i2 - this.h0, bm.M(46.0f) + nh0.h(this.mSystemInsets.b)) - bm.M(7.0f)) / bm.M(48.0f));
                FrameLayout frameLayout2 = this.X;
                frameLayout2.setAlpha(l);
                frameLayout2.setVisibility(l > 0.0f ? 0 : 4);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setAlpha(l);
                frameLayout3.setVisibility(l > 0.0f ? 0 : 4);
                P0();
            }
            View view = this.U;
            if (view != null) {
                int M = ((i2 / 2) + (i3 - bm.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((pu) ((ao2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            a65 a65Var = this.F;
            if (a65Var != null) {
                a65Var.n(bm.M(70.0f), 0, bm.M(70.0f), o0());
            }
            ((pu) ((ao2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        hf9 hf9Var = this.S;
        if (!z) {
            hf9Var.setEmptyView(this.e);
            return;
        }
        hf9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        kp5 kp5Var;
        b6 b6Var;
        hq6 hq6Var = this.e0;
        if (hq6Var == null || (kp5Var = this.H) == null) {
            return;
        }
        pu puVar = (pu) ((ao2) kp5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && puVar.getParent() != null && puVar.getVisibility() == 0;
        if (hq6Var.g != z) {
            hq6Var.g = z;
            if (z) {
                hq6Var.c();
            } else {
                hq6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        qr2 qr2Var = this.C0;
        boolean z2 = qr2Var != null && qr2Var.H;
        try {
            z55 z55Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (z55Var == null) {
                so4 so4Var = (so4) ((edf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((br6) so4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                br6 br6Var = (br6) so4Var.b;
                br6Var.r = true;
                br6Var.e = 0.5f;
                br6Var.f = 0.5f;
                br6Var.d = k2e.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(so4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                ar6 ar6Var = z55Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                ar6Var.getClass();
                try {
                    nvf nvfVar = (nvf) ar6Var.a;
                    Parcel R = nvfVar.R();
                    oud.b(R, latLng);
                    nvfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new zr2(e);
                }
            }
            z55 z55Var2 = this.D0;
            if (z55Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    z55Var2.a.a(k2e.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    public final void R0() {
        TLRPC.MessageMedia messageMedia;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.r0) {
            J0(false, true);
            m0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((li6) arrayList.get(i3)).b;
            if (message != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                i2++;
            }
        }
        boolean z = this.p0.f(getUserConfig().e()) != null;
        if (this.z0 != null && !z) {
            i2++;
        }
        J0(i2 >= 2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.n5));
        hashSet.add(Integer.valueOf(nwb.a7));
        hashSet.add(Integer.valueOf(nwb.b7));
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
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.vj));
    }

    public final li6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = pa7.C1(message.from_id);
        wn6 wn6Var = this.p0;
        li6 li6Var = (li6) wn6Var.f(C1);
        if (li6Var == null) {
            li6Var = new li6();
            li6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                li6Var.c = getMessagesController().X1(Long.valueOf(li6Var.b.from_id.user_id));
                li6Var.a = li6Var.b.from_id.user_id;
            } else {
                long B0 = pa7.B0(message);
                if (gi3.D(B0)) {
                    li6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    li6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                li6Var.a = B0;
            }
            H0(li6Var);
            try {
                so4 so4Var = (so4) ((edf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                br6 br6Var = (br6) so4Var.b;
                br6 br6Var2 = (br6) so4Var.b;
                br6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(li6Var);
                if (i0 != null) {
                    br6Var2.d = k2e.a(i0);
                    br6Var2.e = 0.5f;
                    br6Var2.f = 0.8010882f;
                    li6Var.e = this.F.a(so4Var);
                    if (!bkc.D(li6Var.c)) {
                        so4 so4Var2 = (so4) ((edf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((br6) so4Var2.b).a = new LatLng(d, d2);
                        br6 br6Var3 = (br6) so4Var2.b;
                        br6Var3.r = true;
                        br6Var3.e = 0.5f;
                        br6Var3.f = 0.5f;
                        z55 a = this.F.a(so4Var2);
                        li6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            li6Var.f.a.a(k2e.b(R.drawable.map_pin_cone2));
                            li6Var.g = true;
                        } else {
                            a.c(0.0f);
                            li6Var.f.a.a(k2e.b(R.drawable.map_pin_circle));
                            li6Var.g = false;
                        }
                    }
                    this.o0.add(li6Var);
                    wn6Var.k(li6Var.a, li6Var);
                    dj6 h = getLocationController().h(this.m0);
                    if (li6Var.a == getUserConfig().e() && h != null && li6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        ar6 ar6Var = li6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        ar6Var.getClass();
                        try {
                            nvf nvfVar = (nvf) ar6Var.a;
                            Parcel R = nvfVar.R();
                            oud.b(R, latLng);
                            nvfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new zr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        } else {
            li6Var.b = message;
            ar6 ar6Var2 = li6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            ar6Var2.getClass();
            try {
                nvf nvfVar2 = (nvf) ar6Var2.a;
                Parcel R2 = nvfVar2.R();
                oud.b(R2, latLng2);
                nvfVar2.V(R2, 3);
                if (this.q0 == li6Var.a) {
                    this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(li6Var.e.a()));
                }
            } catch (RemoteException e3) {
                c9d.j(e3);
                return null;
            }
        }
        m59 m59Var = this.O;
        if (m59Var != null) {
            m59Var.c(true);
        }
        R0();
        return li6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0841, code lost:
    
        if (r33.H0 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0843, code lost:
    
        r0 = r33.H0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0845, code lost:
    
        if (r0 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0847, code lost:
    
        r33.Q.P = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x084c, code lost:
    
        r0 = r33.J0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x084e, code lost:
    
        if (r0 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0850, code lost:
    
        r4 = r33.Q;
        r4.O = r0;
        r4.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x083d, code lost:
    
        if (r0.D3() != false) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x076d  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        boolean z;
        boolean z2;
        pa7 pa7Var;
        pa7 pa7Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        gi6 gi6Var = this.Q;
        if (gi6Var != null) {
            gi6Var.F();
        }
        i62 i62Var = this.T;
        if (i62Var != null) {
            i62Var.F();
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
        final byte b3 = 1;
        this.k0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ei6(this));
        dua E = this.simpleActionBar.E();
        eua a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, kh6.M0(2131748425, null));
        this.d.e(3, R.drawable.msg_satellite, kh6.M0(2131745612, null));
        this.d.e(4, R.drawable.msg_hybrid, kh6.M0(2131749013, null));
        this.d.setContentDescription(kh6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(kh6.M0(2131752178, null));
        } else {
            pa7 pa7Var3 = this.J0;
            if (pa7Var3 == null) {
                this.simpleActionBar.setTitle(kh6.M0(2131745120, null));
                if (b5 != 4) {
                    eua a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new z20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(kh6.M0(2131745500, null));
                    this.r.setContentDescription(kh6.M0(2131745500, null));
                }
            } else if (pa7Var3.D3()) {
                this.simpleActionBar.setTitle(kh6.M0(2131753951, null));
                eua a3 = E.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, kh6.M0(2131750427, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(kh6.M0(2131752178, null));
                    } else {
                        this.simpleActionBar.setTitle(kh6.M0(2131745068, null));
                    }
                }
                if (b5 != 3) {
                    eua a4 = E.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, kh6.M0(2131747462, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, kh6.M0(2131745276, null));
                    }
                    this.W.setContentDescription(kh6.M0(2131754834, null));
                }
            }
        }
        FrameLayout oi6Var = new oi6(this, context);
        this.fragmentView = oi6Var;
        int i2 = nwb.h5;
        lxb.h(i2, getResourceProvider(), oi6Var);
        this.h0 = bm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new jc1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, k1f.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = k1f.e(-1, -2, 83);
        e.bottomMargin = bm.M(1.0f) + bm.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            lxb.X(textView, nwb.kj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, k1f.e(-2, 58, 1));
            textView.setText(kh6.M0(2131747461, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: uh6
                public final /* synthetic */ qi6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a65 a65Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    qi6 qi6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            qi6Var.q0 = -1L;
                            qi6Var.K0 = true;
                            if (qi6Var.m0()) {
                                qi6Var.r0 = true;
                                qi6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (qi6Var.getParentActivity() != null && qi6Var.z0 != null && qi6Var.g0() && qi6Var.F != null) {
                                yl5 yl5Var = qi6Var.s;
                                if (yl5Var != null) {
                                    yl5Var.f(true);
                                }
                                xi7.e1().edit().putInt("proximityhint", 3).commit();
                                dj6 h = qi6Var.getLocationController().h(qi6Var.m0);
                                if (qi6Var.y) {
                                    qi6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    qi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    dq4 dq4Var = qi6Var.L;
                                    if (dq4Var != null) {
                                        dq4Var.B();
                                        qi6Var.L = null;
                                    }
                                    qi6Var.y = true;
                                    qi6Var.r0().k(0L, 25, 0, null, new zh6(qi6Var, b8), new g76(qi6Var, h, (byte) 15));
                                    break;
                                } else {
                                    dq4 dq4Var2 = qi6Var.L;
                                    byte b10 = 6;
                                    if (dq4Var2 == null) {
                                        qi6Var.h0(500);
                                    } else {
                                        vj2 vj2Var = (vj2) dq4Var2.b;
                                        vj2Var.getClass();
                                        try {
                                            k0f k0fVar = (k0f) vj2Var.a;
                                            Parcel Q = k0fVar.Q(k0fVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            qi6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            c9d.j(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = gi3.D(qi6Var.m0) ? qi6Var.getMessagesController().X1(Long.valueOf(qi6Var.m0)) : null;
                                    Activity parentActivity = qi6Var.getParentActivity();
                                    yh6 yh6Var = new yh6(qi6Var, b10);
                                    g64 g64Var = new g64(qi6Var, X1, (byte) 20);
                                    zh6 zh6Var = new zh6(qi6Var, b7);
                                    m59 m59Var = new m59(parentActivity);
                                    m59Var.a = null;
                                    m59Var.d = -1;
                                    m59Var.e = false;
                                    m59Var.f = false;
                                    m59Var.h = null;
                                    m59Var.n = new Rect();
                                    m59Var.x = true;
                                    m59Var.G = t63.h;
                                    m59Var.setWillNotDraw(false);
                                    m59Var.R = zh6Var;
                                    m59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    lxb.x(m59Var, mutate, nwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    m59Var.y = i3;
                                    i59 i59Var = new i59(m59Var.getContext());
                                    m59Var.w = i59Var;
                                    i59Var.setBackgroundDrawable(mutate);
                                    i59Var.setPadding(i3, (bm.M(8.0f) + rect.top) - 1, i3, 0);
                                    i59Var.setVisibility(4);
                                    m59Var.addView(i59Var, 0, k1f.e(-1, -2, 80));
                                    kh6.l();
                                    m59Var.P = kh6.g0.booleanValue();
                                    m59Var.N = X1;
                                    m59Var.J = yh6Var;
                                    by7 by7Var = new by7(parentActivity, null);
                                    m59Var.H = by7Var;
                                    by7Var.setTextOffset(bm.M(10.0f));
                                    by7Var.setItemCount(5);
                                    by7 by7Var2 = new by7(parentActivity, null);
                                    m59Var.I = by7Var2;
                                    by7Var2.setItemCount(5);
                                    by7Var2.setTextOffset(-bm.M(10.0f));
                                    j59 j59Var = new j59(m59Var, parentActivity);
                                    m59Var.Q = j59Var;
                                    j59Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    j59Var.addView(frameLayout2, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(kh6.M0(2131748491, null));
                                    bh4.w(textView2, nwb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new m12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    j59Var.addView(linearLayout, k1f.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    m59Var.L = textView3;
                                    k59 k59Var = new k59(parentActivity);
                                    m59Var.K = k59Var;
                                    linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                                    by7Var.setFormatter(new h59(m59Var, (byte) 0));
                                    by7Var.setMinValue(0);
                                    by7Var.setMaxValue(10);
                                    by7Var.setWrapSelectorWheel(false);
                                    by7Var.setTextOffset(bm.M(20.0f));
                                    h59 h59Var = new h59(m59Var, (byte) 1);
                                    by7Var.setOnValueChangedListener(h59Var);
                                    by7Var2.setMinValue(0);
                                    by7Var2.setMaxValue(10);
                                    by7Var2.setWrapSelectorWheel(false);
                                    by7Var2.setTextOffset(-bm.M(20.0f));
                                    linearLayout.addView(by7Var2, k1f.l(0.5f, 0, dv7.s4));
                                    by7Var2.setFormatter(new h59(m59Var, (byte) 2));
                                    by7Var2.setOnValueChangedListener(h59Var);
                                    by7Var.setValue(0);
                                    by7Var2.setValue(6);
                                    j59Var.addView(frameLayout3, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                                    k59Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    k59Var.setGravity(17);
                                    lxb.X(k59Var, nwb.Hi, null);
                                    k59Var.setTextSize(1, 14.0f);
                                    k59Var.setMaxLines(2);
                                    k59Var.setTypeface(bm.o());
                                    k59Var.setBackgroundDrawable(ewb.f(nwb.Di, 4.0f));
                                    frameLayout3.addView(k59Var, k1f.c(48.0f, -1));
                                    k59Var.setOnClickListener(new px8(m59Var, g64Var, (byte) 2));
                                    textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    lxb.X(textView3, nwb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, k1f.c(48.0f, -1));
                                    i59Var.addView(j59Var, k1f.e(-1, -2, 51));
                                    qi6Var.O = m59Var;
                                    ((FrameLayout) qi6Var.fragmentView).addView(m59Var, k1f.c(-1.0f, -1));
                                    m59 m59Var2 = qi6Var.O;
                                    m59Var2.r = false;
                                    AnimatorSet animatorSet = m59Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        m59Var2.s = null;
                                    }
                                    i59 i59Var2 = m59Var2.w;
                                    Point point = bm.q;
                                    i59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (m59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!m59Var2.r) {
                                        i59Var2.setVisibility(0);
                                        if (m59Var2.x) {
                                            m59Var2.setLayerType(2, null);
                                        }
                                        i59Var2.setTranslationY(i59Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        m59Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(i59Var2, (Property<i59, Float>) View.TRANSLATION_Y, 0.0f));
                                        m59Var2.s.setDuration(400L);
                                        m59Var2.s.setStartDelay(20L);
                                        m59Var2.s.setInterpolator(m59Var2.G);
                                        m59Var2.s.addListener(new l59(m59Var2, b9));
                                        dv7.e().k(101, 512);
                                        m59Var2.s.start();
                                    }
                                    m59Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                qi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = qi6Var.N0;
                            Activity parentActivity2 = qi6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (qi6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qi6Var.getParentActivity());
                                    int i4 = nwb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, qi6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, qi6Var.getResourceProvider());
                                    SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746970, null));
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = V2;
                                    alertDialog$Builder.g(kh6.M0(2131746966, null), new yh6(qi6Var, b7));
                                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                    qi6Var.showDialog(deVar);
                                    break;
                                }
                            } else if (qi6Var.g0() || b11 == 3) {
                                if ((qi6Var.J0 != null && b11 != 3) || qi6Var.H0 != null) {
                                    if (qi6Var.z0 != null && (a65Var = qi6Var.F) != null) {
                                        a65Var.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude()), qi6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (qi6Var.z0 != null && qi6Var.F != null) {
                                    ImageView imageView = qi6Var.a;
                                    int i5 = nwb.kj;
                                    lxb.s(imageView, i5, qi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    qi6Var.a.setTag(Integer.valueOf(i5));
                                    qi6Var.Q.L(null);
                                    qi6Var.K0 = false;
                                    qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        qua titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            qm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(v2e.l(getResourceProvider()));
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
        F0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i3 = nwb.kj;
        iwb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(kh6.M0(2131754826, null));
        this.Y.addView(this.a, k1f.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: uh6
            public final /* synthetic */ qi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a65 a65Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                qi6 qi6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        qi6Var.q0 = -1L;
                        qi6Var.K0 = true;
                        if (qi6Var.m0()) {
                            qi6Var.r0 = true;
                            qi6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qi6Var.getParentActivity() != null && qi6Var.z0 != null && qi6Var.g0() && qi6Var.F != null) {
                            yl5 yl5Var = qi6Var.s;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            xi7.e1().edit().putInt("proximityhint", 3).commit();
                            dj6 h = qi6Var.getLocationController().h(qi6Var.m0);
                            if (qi6Var.y) {
                                qi6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                qi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dq4 dq4Var = qi6Var.L;
                                if (dq4Var != null) {
                                    dq4Var.B();
                                    qi6Var.L = null;
                                }
                                qi6Var.y = true;
                                qi6Var.r0().k(0L, 25, 0, null, new zh6(qi6Var, b8), new g76(qi6Var, h, (byte) 15));
                                break;
                            } else {
                                dq4 dq4Var2 = qi6Var.L;
                                byte b10 = 6;
                                if (dq4Var2 == null) {
                                    qi6Var.h0(500);
                                } else {
                                    vj2 vj2Var = (vj2) dq4Var2.b;
                                    vj2Var.getClass();
                                    try {
                                        k0f k0fVar = (k0f) vj2Var.a;
                                        Parcel Q = k0fVar.Q(k0fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qi6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        c9d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = gi3.D(qi6Var.m0) ? qi6Var.getMessagesController().X1(Long.valueOf(qi6Var.m0)) : null;
                                Activity parentActivity = qi6Var.getParentActivity();
                                yh6 yh6Var = new yh6(qi6Var, b10);
                                g64 g64Var = new g64(qi6Var, X1, (byte) 20);
                                zh6 zh6Var = new zh6(qi6Var, b7);
                                m59 m59Var = new m59(parentActivity);
                                m59Var.a = null;
                                m59Var.d = -1;
                                m59Var.e = false;
                                m59Var.f = false;
                                m59Var.h = null;
                                m59Var.n = new Rect();
                                m59Var.x = true;
                                m59Var.G = t63.h;
                                m59Var.setWillNotDraw(false);
                                m59Var.R = zh6Var;
                                m59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                lxb.x(m59Var, mutate, nwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                m59Var.y = i32;
                                i59 i59Var = new i59(m59Var.getContext());
                                m59Var.w = i59Var;
                                i59Var.setBackgroundDrawable(mutate);
                                i59Var.setPadding(i32, (bm.M(8.0f) + rect.top) - 1, i32, 0);
                                i59Var.setVisibility(4);
                                m59Var.addView(i59Var, 0, k1f.e(-1, -2, 80));
                                kh6.l();
                                m59Var.P = kh6.g0.booleanValue();
                                m59Var.N = X1;
                                m59Var.J = yh6Var;
                                by7 by7Var = new by7(parentActivity, null);
                                m59Var.H = by7Var;
                                by7Var.setTextOffset(bm.M(10.0f));
                                by7Var.setItemCount(5);
                                by7 by7Var2 = new by7(parentActivity, null);
                                m59Var.I = by7Var2;
                                by7Var2.setItemCount(5);
                                by7Var2.setTextOffset(-bm.M(10.0f));
                                j59 j59Var = new j59(m59Var, parentActivity);
                                m59Var.Q = j59Var;
                                j59Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                j59Var.addView(frameLayout2, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(kh6.M0(2131748491, null));
                                bh4.w(textView2, nwb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new m12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                j59Var.addView(linearLayout, k1f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                m59Var.L = textView3;
                                k59 k59Var = new k59(parentActivity);
                                m59Var.K = k59Var;
                                linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                                by7Var.setFormatter(new h59(m59Var, (byte) 0));
                                by7Var.setMinValue(0);
                                by7Var.setMaxValue(10);
                                by7Var.setWrapSelectorWheel(false);
                                by7Var.setTextOffset(bm.M(20.0f));
                                h59 h59Var = new h59(m59Var, (byte) 1);
                                by7Var.setOnValueChangedListener(h59Var);
                                by7Var2.setMinValue(0);
                                by7Var2.setMaxValue(10);
                                by7Var2.setWrapSelectorWheel(false);
                                by7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(by7Var2, k1f.l(0.5f, 0, dv7.s4));
                                by7Var2.setFormatter(new h59(m59Var, (byte) 2));
                                by7Var2.setOnValueChangedListener(h59Var);
                                by7Var.setValue(0);
                                by7Var2.setValue(6);
                                j59Var.addView(frameLayout3, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                                k59Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                k59Var.setGravity(17);
                                lxb.X(k59Var, nwb.Hi, null);
                                k59Var.setTextSize(1, 14.0f);
                                k59Var.setMaxLines(2);
                                k59Var.setTypeface(bm.o());
                                k59Var.setBackgroundDrawable(ewb.f(nwb.Di, 4.0f));
                                frameLayout3.addView(k59Var, k1f.c(48.0f, -1));
                                k59Var.setOnClickListener(new px8(m59Var, g64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                lxb.X(textView3, nwb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, k1f.c(48.0f, -1));
                                i59Var.addView(j59Var, k1f.e(-1, -2, 51));
                                qi6Var.O = m59Var;
                                ((FrameLayout) qi6Var.fragmentView).addView(m59Var, k1f.c(-1.0f, -1));
                                m59 m59Var2 = qi6Var.O;
                                m59Var2.r = false;
                                AnimatorSet animatorSet = m59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    m59Var2.s = null;
                                }
                                i59 i59Var2 = m59Var2.w;
                                Point point = bm.q;
                                i59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (m59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!m59Var2.r) {
                                    i59Var2.setVisibility(0);
                                    if (m59Var2.x) {
                                        m59Var2.setLayerType(2, null);
                                    }
                                    i59Var2.setTranslationY(i59Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    m59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(i59Var2, (Property<i59, Float>) View.TRANSLATION_Y, 0.0f));
                                    m59Var2.s.setDuration(400L);
                                    m59Var2.s.setStartDelay(20L);
                                    m59Var2.s.setInterpolator(m59Var2.G);
                                    m59Var2.s.addListener(new l59(m59Var2, b9));
                                    dv7.e().k(101, 512);
                                    m59Var2.s.start();
                                }
                                m59Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            qi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = qi6Var.N0;
                        Activity parentActivity2 = qi6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qi6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qi6Var.getParentActivity());
                                int i4 = nwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qi6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, qi6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746970, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(kh6.M0(2131746966, null), new yh6(qi6Var, b7));
                                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                qi6Var.showDialog(deVar);
                                break;
                            }
                        } else if (qi6Var.g0() || b11 == 3) {
                            if ((qi6Var.J0 != null && b11 != 3) || qi6Var.H0 != null) {
                                if (qi6Var.z0 != null && (a65Var = qi6Var.F) != null) {
                                    a65Var.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude()), qi6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (qi6Var.z0 != null && qi6Var.F != null) {
                                ImageView imageView4 = qi6Var.a;
                                int i5 = nwb.kj;
                                lxb.s(imageView4, i5, qi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qi6Var.a.setTag(Integer.valueOf(i5));
                                qi6Var.Q.L(null);
                                qi6Var.K0 = false;
                                qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        this.b = textView2;
        F0(textView2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 15.0f);
        lxb.X(this.b, nwb.Di, this.resourceProvider);
        this.b.setTypeface(bm.o());
        this.b.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.b.setText(kh6.M0(2131748479, null));
        this.Y.addView(this.b, k1f.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: uh6
            public final /* synthetic */ qi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a65 a65Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                qi6 qi6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        qi6Var.q0 = -1L;
                        qi6Var.K0 = true;
                        if (qi6Var.m0()) {
                            qi6Var.r0 = true;
                            qi6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qi6Var.getParentActivity() != null && qi6Var.z0 != null && qi6Var.g0() && qi6Var.F != null) {
                            yl5 yl5Var = qi6Var.s;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            xi7.e1().edit().putInt("proximityhint", 3).commit();
                            dj6 h = qi6Var.getLocationController().h(qi6Var.m0);
                            if (qi6Var.y) {
                                qi6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                qi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dq4 dq4Var = qi6Var.L;
                                if (dq4Var != null) {
                                    dq4Var.B();
                                    qi6Var.L = null;
                                }
                                qi6Var.y = true;
                                qi6Var.r0().k(0L, 25, 0, null, new zh6(qi6Var, b8), new g76(qi6Var, h, (byte) 15));
                                break;
                            } else {
                                dq4 dq4Var2 = qi6Var.L;
                                byte b10 = 6;
                                if (dq4Var2 == null) {
                                    qi6Var.h0(500);
                                } else {
                                    vj2 vj2Var = (vj2) dq4Var2.b;
                                    vj2Var.getClass();
                                    try {
                                        k0f k0fVar = (k0f) vj2Var.a;
                                        Parcel Q = k0fVar.Q(k0fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qi6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        c9d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = gi3.D(qi6Var.m0) ? qi6Var.getMessagesController().X1(Long.valueOf(qi6Var.m0)) : null;
                                Activity parentActivity = qi6Var.getParentActivity();
                                yh6 yh6Var = new yh6(qi6Var, b10);
                                g64 g64Var = new g64(qi6Var, X1, (byte) 20);
                                zh6 zh6Var = new zh6(qi6Var, b7);
                                m59 m59Var = new m59(parentActivity);
                                m59Var.a = null;
                                m59Var.d = -1;
                                m59Var.e = false;
                                m59Var.f = false;
                                m59Var.h = null;
                                m59Var.n = new Rect();
                                m59Var.x = true;
                                m59Var.G = t63.h;
                                m59Var.setWillNotDraw(false);
                                m59Var.R = zh6Var;
                                m59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                lxb.x(m59Var, mutate, nwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                m59Var.y = i32;
                                i59 i59Var = new i59(m59Var.getContext());
                                m59Var.w = i59Var;
                                i59Var.setBackgroundDrawable(mutate);
                                i59Var.setPadding(i32, (bm.M(8.0f) + rect.top) - 1, i32, 0);
                                i59Var.setVisibility(4);
                                m59Var.addView(i59Var, 0, k1f.e(-1, -2, 80));
                                kh6.l();
                                m59Var.P = kh6.g0.booleanValue();
                                m59Var.N = X1;
                                m59Var.J = yh6Var;
                                by7 by7Var = new by7(parentActivity, null);
                                m59Var.H = by7Var;
                                by7Var.setTextOffset(bm.M(10.0f));
                                by7Var.setItemCount(5);
                                by7 by7Var2 = new by7(parentActivity, null);
                                m59Var.I = by7Var2;
                                by7Var2.setItemCount(5);
                                by7Var2.setTextOffset(-bm.M(10.0f));
                                j59 j59Var = new j59(m59Var, parentActivity);
                                m59Var.Q = j59Var;
                                j59Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                j59Var.addView(frameLayout2, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(kh6.M0(2131748491, null));
                                bh4.w(textView22, nwb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new m12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                j59Var.addView(linearLayout, k1f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                m59Var.L = textView3;
                                k59 k59Var = new k59(parentActivity);
                                m59Var.K = k59Var;
                                linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                                by7Var.setFormatter(new h59(m59Var, (byte) 0));
                                by7Var.setMinValue(0);
                                by7Var.setMaxValue(10);
                                by7Var.setWrapSelectorWheel(false);
                                by7Var.setTextOffset(bm.M(20.0f));
                                h59 h59Var = new h59(m59Var, (byte) 1);
                                by7Var.setOnValueChangedListener(h59Var);
                                by7Var2.setMinValue(0);
                                by7Var2.setMaxValue(10);
                                by7Var2.setWrapSelectorWheel(false);
                                by7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(by7Var2, k1f.l(0.5f, 0, dv7.s4));
                                by7Var2.setFormatter(new h59(m59Var, (byte) 2));
                                by7Var2.setOnValueChangedListener(h59Var);
                                by7Var.setValue(0);
                                by7Var2.setValue(6);
                                j59Var.addView(frameLayout3, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                                k59Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                k59Var.setGravity(17);
                                lxb.X(k59Var, nwb.Hi, null);
                                k59Var.setTextSize(1, 14.0f);
                                k59Var.setMaxLines(2);
                                k59Var.setTypeface(bm.o());
                                k59Var.setBackgroundDrawable(ewb.f(nwb.Di, 4.0f));
                                frameLayout3.addView(k59Var, k1f.c(48.0f, -1));
                                k59Var.setOnClickListener(new px8(m59Var, g64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                lxb.X(textView3, nwb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, k1f.c(48.0f, -1));
                                i59Var.addView(j59Var, k1f.e(-1, -2, 51));
                                qi6Var.O = m59Var;
                                ((FrameLayout) qi6Var.fragmentView).addView(m59Var, k1f.c(-1.0f, -1));
                                m59 m59Var2 = qi6Var.O;
                                m59Var2.r = false;
                                AnimatorSet animatorSet = m59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    m59Var2.s = null;
                                }
                                i59 i59Var2 = m59Var2.w;
                                Point point = bm.q;
                                i59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (m59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!m59Var2.r) {
                                    i59Var2.setVisibility(0);
                                    if (m59Var2.x) {
                                        m59Var2.setLayerType(2, null);
                                    }
                                    i59Var2.setTranslationY(i59Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    m59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(i59Var2, (Property<i59, Float>) View.TRANSLATION_Y, 0.0f));
                                    m59Var2.s.setDuration(400L);
                                    m59Var2.s.setStartDelay(20L);
                                    m59Var2.s.setInterpolator(m59Var2.G);
                                    m59Var2.s.addListener(new l59(m59Var2, b9));
                                    dv7.e().k(101, 512);
                                    m59Var2.s.start();
                                }
                                m59Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            qi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = qi6Var.N0;
                        Activity parentActivity2 = qi6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qi6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qi6Var.getParentActivity());
                                int i4 = nwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qi6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, qi6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746970, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(kh6.M0(2131746966, null), new yh6(qi6Var, b7));
                                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                qi6Var.showDialog(deVar);
                                break;
                            }
                        } else if (qi6Var.g0() || b11 == 3) {
                            if ((qi6Var.J0 != null && b11 != 3) || qi6Var.H0 != null) {
                                if (qi6Var.z0 != null && (a65Var = qi6Var.F) != null) {
                                    a65Var.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude()), qi6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (qi6Var.z0 != null && qi6Var.F != null) {
                                ImageView imageView4 = qi6Var.a;
                                int i5 = nwb.kj;
                                lxb.s(imageView4, i5, qi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qi6Var.a.setTag(Integer.valueOf(i5));
                                qi6Var.Q.L(null);
                                qi6Var.K0 = false;
                                qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        J0(false, false);
        ImageView imageView4 = new ImageView(context);
        this.c = imageView4;
        F0(imageView4);
        lxb.s(this.c, nwb.jj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(kh6.M0(2131754842, null));
        this.X.addView(this.c, k1f.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: uh6
            public final /* synthetic */ qi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a65 a65Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                qi6 qi6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        qi6Var.q0 = -1L;
                        qi6Var.K0 = true;
                        if (qi6Var.m0()) {
                            qi6Var.r0 = true;
                            qi6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (qi6Var.getParentActivity() != null && qi6Var.z0 != null && qi6Var.g0() && qi6Var.F != null) {
                            yl5 yl5Var = qi6Var.s;
                            if (yl5Var != null) {
                                yl5Var.f(true);
                            }
                            xi7.e1().edit().putInt("proximityhint", 3).commit();
                            dj6 h = qi6Var.getLocationController().h(qi6Var.m0);
                            if (qi6Var.y) {
                                qi6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                qi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dq4 dq4Var = qi6Var.L;
                                if (dq4Var != null) {
                                    dq4Var.B();
                                    qi6Var.L = null;
                                }
                                qi6Var.y = true;
                                qi6Var.r0().k(0L, 25, 0, null, new zh6(qi6Var, b8), new g76(qi6Var, h, (byte) 15));
                                break;
                            } else {
                                dq4 dq4Var2 = qi6Var.L;
                                byte b10 = 6;
                                if (dq4Var2 == null) {
                                    qi6Var.h0(500);
                                } else {
                                    vj2 vj2Var = (vj2) dq4Var2.b;
                                    vj2Var.getClass();
                                    try {
                                        k0f k0fVar = (k0f) vj2Var.a;
                                        Parcel Q = k0fVar.Q(k0fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        qi6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        c9d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = gi3.D(qi6Var.m0) ? qi6Var.getMessagesController().X1(Long.valueOf(qi6Var.m0)) : null;
                                Activity parentActivity = qi6Var.getParentActivity();
                                yh6 yh6Var = new yh6(qi6Var, b10);
                                g64 g64Var = new g64(qi6Var, X1, (byte) 20);
                                zh6 zh6Var = new zh6(qi6Var, b7);
                                m59 m59Var = new m59(parentActivity);
                                m59Var.a = null;
                                m59Var.d = -1;
                                m59Var.e = false;
                                m59Var.f = false;
                                m59Var.h = null;
                                m59Var.n = new Rect();
                                m59Var.x = true;
                                m59Var.G = t63.h;
                                m59Var.setWillNotDraw(false);
                                m59Var.R = zh6Var;
                                m59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                lxb.x(m59Var, mutate, nwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                m59Var.y = i32;
                                i59 i59Var = new i59(m59Var.getContext());
                                m59Var.w = i59Var;
                                i59Var.setBackgroundDrawable(mutate);
                                i59Var.setPadding(i32, (bm.M(8.0f) + rect.top) - 1, i32, 0);
                                i59Var.setVisibility(4);
                                m59Var.addView(i59Var, 0, k1f.e(-1, -2, 80));
                                kh6.l();
                                m59Var.P = kh6.g0.booleanValue();
                                m59Var.N = X1;
                                m59Var.J = yh6Var;
                                by7 by7Var = new by7(parentActivity, null);
                                m59Var.H = by7Var;
                                by7Var.setTextOffset(bm.M(10.0f));
                                by7Var.setItemCount(5);
                                by7 by7Var2 = new by7(parentActivity, null);
                                m59Var.I = by7Var2;
                                by7Var2.setItemCount(5);
                                by7Var2.setTextOffset(-bm.M(10.0f));
                                j59 j59Var = new j59(m59Var, parentActivity);
                                m59Var.Q = j59Var;
                                j59Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                j59Var.addView(frameLayout2, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(kh6.M0(2131748491, null));
                                bh4.w(textView22, nwb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new m12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                j59Var.addView(linearLayout, k1f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                m59Var.L = textView3;
                                k59 k59Var = new k59(parentActivity);
                                m59Var.K = k59Var;
                                linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                                by7Var.setFormatter(new h59(m59Var, (byte) 0));
                                by7Var.setMinValue(0);
                                by7Var.setMaxValue(10);
                                by7Var.setWrapSelectorWheel(false);
                                by7Var.setTextOffset(bm.M(20.0f));
                                h59 h59Var = new h59(m59Var, (byte) 1);
                                by7Var.setOnValueChangedListener(h59Var);
                                by7Var2.setMinValue(0);
                                by7Var2.setMaxValue(10);
                                by7Var2.setWrapSelectorWheel(false);
                                by7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(by7Var2, k1f.l(0.5f, 0, dv7.s4));
                                by7Var2.setFormatter(new h59(m59Var, (byte) 2));
                                by7Var2.setOnValueChangedListener(h59Var);
                                by7Var.setValue(0);
                                by7Var2.setValue(6);
                                j59Var.addView(frameLayout3, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                                k59Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                k59Var.setGravity(17);
                                lxb.X(k59Var, nwb.Hi, null);
                                k59Var.setTextSize(1, 14.0f);
                                k59Var.setMaxLines(2);
                                k59Var.setTypeface(bm.o());
                                k59Var.setBackgroundDrawable(ewb.f(nwb.Di, 4.0f));
                                frameLayout3.addView(k59Var, k1f.c(48.0f, -1));
                                k59Var.setOnClickListener(new px8(m59Var, g64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                lxb.X(textView3, nwb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, k1f.c(48.0f, -1));
                                i59Var.addView(j59Var, k1f.e(-1, -2, 51));
                                qi6Var.O = m59Var;
                                ((FrameLayout) qi6Var.fragmentView).addView(m59Var, k1f.c(-1.0f, -1));
                                m59 m59Var2 = qi6Var.O;
                                m59Var2.r = false;
                                AnimatorSet animatorSet = m59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    m59Var2.s = null;
                                }
                                i59 i59Var2 = m59Var2.w;
                                Point point = bm.q;
                                i59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (m59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!m59Var2.r) {
                                    i59Var2.setVisibility(0);
                                    if (m59Var2.x) {
                                        m59Var2.setLayerType(2, null);
                                    }
                                    i59Var2.setTranslationY(i59Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    m59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(i59Var2, (Property<i59, Float>) View.TRANSLATION_Y, 0.0f));
                                    m59Var2.s.setDuration(400L);
                                    m59Var2.s.setStartDelay(20L);
                                    m59Var2.s.setInterpolator(m59Var2.G);
                                    m59Var2.s.addListener(new l59(m59Var2, b9));
                                    dv7.e().k(101, 512);
                                    m59Var2.s.start();
                                }
                                m59Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            qi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = qi6Var.N0;
                        Activity parentActivity2 = qi6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (qi6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qi6Var.getParentActivity());
                                int i4 = nwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, qi6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, qi6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746970, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(kh6.M0(2131746966, null), new yh6(qi6Var, b7));
                                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                qi6Var.showDialog(deVar);
                                break;
                            }
                        } else if (qi6Var.g0() || b11 == 3) {
                            if ((qi6Var.J0 != null && b11 != 3) || qi6Var.H0 != null) {
                                if (qi6Var.z0 != null && (a65Var = qi6Var.F) != null) {
                                    a65Var.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude()), qi6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (qi6Var.z0 != null && qi6Var.F != null) {
                                ImageView imageView42 = qi6Var.a;
                                int i5 = nwb.kj;
                                lxb.s(imageView42, i5, qi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                qi6Var.a.setTag(Integer.valueOf(i5));
                                qi6Var.Q.L(null);
                                qi6Var.K0 = false;
                                qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new np5(qi6Var.z0.getLatitude(), qi6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = gi3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        pa7 pa7Var4 = this.J0;
        if (pa7Var4 != null && pa7Var4.D3()) {
            pa7 pa7Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = pa7Var5.k;
            if (message2.date + pa7.o1(message2).period > currentTime && (!we2.T(M0) || M0.megagroup)) {
                dj6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (gi3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                yl5 yl5Var = new yl5(context, 1);
                this.s = yl5Var;
                yl5Var.setLayerType(i, null);
                yl5 yl5Var2 = this.s;
                yl5Var2.d = 4000L;
                yl5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, bm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, k1f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, bm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                oi6Var.addView(this.e, k1f.c(-1.0f, -1));
                this.e.setOnTouchListener(new m12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                lxb.s(this.f, nwb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, k1f.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = nwb.X5;
                lxb.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(bm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(kh6.M0(2131747849, null));
                TextView m = js8.m(this.e, this.h, k1f.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                lxb.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
                this.e.addView(this.n, k1f.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new cv((byte) 26, context, (Object) this);
                qm0 c2 = getBaseSimpleGlass().g.c(this.R, null, false);
                wm0 wm0Var = new wm0(getResourceProvider());
                wm0Var.e = new g10((byte) 21);
                wm0Var.d(-1, 553648127);
                wm0Var.c(0, 0);
                wm0Var.b(372454195, 0);
                float O = bm.O(8.0f);
                float f = -bm.O(0.6666667f);
                wm0Var.n = O;
                wm0Var.r = f;
                wm0Var.f = bm.O(0.55f);
                wm0Var.h = 0.0f;
                c2.q(wm0Var);
                c2.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
                c2.r(bm.M(12.0f));
                this.Z = c2;
                cv cvVar = this.R;
                long j = this.m0;
                iwb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                gi6 gi6Var2 = new gi6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = gi6Var2;
                cvVar.setAdapter(gi6Var2);
                cv cvVar2 = this.R;
                ra6 ra6Var = new ra6(1, false);
                this.V = ra6Var;
                cvVar2.setLayoutManager(ra6Var);
                if (this.T0 != null) {
                    this.S0 = new bb5(context, this.resourceProvider);
                    ji6 ji6Var = new ji6(this, context, new cra(this), this, new ii6(this), getResourceProvider());
                    this.R0 = ji6Var;
                    lxb.h(i2, getResourceProvider(), ji6Var);
                    this.R0.addView(this.S0, k1f.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    je3 je3Var = new je3();
                    je3Var.m = false;
                    je3Var.C = false;
                    je3Var.o(t63.h);
                    je3Var.n(350L);
                    this.R.setItemAnimator(je3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                oi6Var.addView(this.R, k1f.e(-1, -1, 51));
                pa7Var = this.J0;
                if (pa7Var != null && (message = pa7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    gi6 gi6Var3 = this.Q;
                    gi6Var3.I = this.J0.k.media.address;
                    gi6Var3.Q();
                }
                this.R.setOnScrollListener(new di6(this, b3));
                ((je3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new g64(this, context, (byte) 18));
                this.R.setOnItemClickListener(new ve9(this) { // from class: xh6
                    public final /* synthetic */ qi6 b;

                    {
                        this.b = this;
                    }

                    @Override // ve9
                    public final void d(int i5, View view) {
                        pa7 pa7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        qi6 qi6Var = this.b;
                        switch (b7) {
                            case 0:
                                qi6Var.q0 = -1L;
                                byte b8 = qi6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (pa7Var6 = qi6Var.J0) != null && (!pa7Var6.D3() || b8 == 6)) {
                                            a65 a65Var = qi6Var.F;
                                            if (a65Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                                                a65Var.b(((edf) j2).newCameraUpdateLatLngZoom(new np5(geoPoint.lat, geoPoint._long), qi6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (qi6Var.M0 != null && qi6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = bm.c0(qi6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = bm.c0(qi6Var.A0.getLongitude());
                                                qi6Var.M0.b(tL_messageMediaGeo, qi6Var.N0, true, 0, 0L);
                                                qi6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !qi6Var.getLocationController().i(qi6Var.m0) || qi6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !qi6Var.getLocationController().i(qi6Var.m0) || qi6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = qi6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof li6) {
                                                            li6 li6Var = (li6) I;
                                                            qi6Var.q0 = li6Var.a;
                                                            if (qi6Var.r0) {
                                                                qi6Var.r0 = false;
                                                                qi6Var.R0();
                                                            }
                                                            qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(li6Var.e.a(), qi6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        qi6Var.M0.b((TLRPC.TL_messageMediaVenue) I, qi6Var.N0, true, 0, 0L);
                                                        qi6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!qi6Var.getLocationController().i(qi6Var.m0)) {
                                                    qi6Var.C0(false);
                                                    break;
                                                } else {
                                                    qi6Var.getLocationController().k(qi6Var.m0);
                                                    qi6Var.Q.f();
                                                    qi6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                qi6Var.C0(qi6Var.getLocationController().h(qi6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            qi6Var.getLocationController().k(qi6Var.m0);
                                            qi6Var.Q.f();
                                            qi6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        a65 a65Var2 = qi6Var.F;
                                        if (a65Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = qi6Var.H0.geo_point;
                                            a65Var2.b(((edf) j3).newCameraUpdateLatLngZoom(new np5(geoPoint2.lat, geoPoint2._long), qi6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) qi6Var.Q.I(i5)) != null) {
                                    if (qi6Var.m0 != 0) {
                                        de[] deVarArr = {new de(3, null, qi6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = qi6Var.getMessagesController().h1(-qi6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        deVarArr[0].setOnCancelListener(new pu0(qi6Var, qi6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new zb5(qi6Var, deVarArr, tL_messageMediaVenue, b10)), b9));
                                        qi6Var.showDialog(deVarArr[0]);
                                        break;
                                    } else {
                                        qi6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        qi6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                qi6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                oi6Var.addView(this.P, oi6Var.indexOfChild(this.R), k1f.e(-1, -1, 51));
                kp5 onCreateMapView = ((edf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((pu) ((ao2) onCreateMapView).b).setAlpha(0.0f);
                kp5 kp5Var = this.H;
                ao2 ao2Var = (ao2) kp5Var;
                ao2Var.c = new yh6(this, b2);
                ao2Var.d = new yh6(this, b3);
                ao2Var.e = new zh6(this, (byte) 7);
                new Thread(new ai6(this, kp5Var, b3)).start();
                pa7Var2 = this.J0;
                if (pa7Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, k1f.e(62, 76, 49));
                            lf0 lf0Var = new lf0(context);
                            lf0Var.setRoundRadius(bm.M(26.0f));
                            lf0Var.g(M0, new zc0(M0));
                            frameLayout2.addView(lf0Var, k1f.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = bh4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, k1f.e(28, 48, 49));
                            this.U = k;
                        }
                        hf9 hf9Var = new hf9(context, null);
                        this.S = hf9Var;
                        byte b7 = 8;
                        hf9Var.setVisibility(8);
                        this.S.setLayoutManager(new ra6(1, false));
                        i62 i62Var2 = new i62(this, context, getResourceProvider(), b == 8);
                        this.T = i62Var2;
                        i62Var2.n = new yh6(this, b7);
                        oi6Var.addView(this.S, k1f.e(-1, -1, 51));
                        this.S.setOnScrollListener(new di6(this, b2));
                        this.S.setOnItemClickListener(new ve9(this) { // from class: xh6
                            public final /* synthetic */ qi6 b;

                            {
                                this.b = this;
                            }

                            @Override // ve9
                            public final void d(int i5, View view) {
                                pa7 pa7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                qi6 qi6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        qi6Var.q0 = -1L;
                                        byte b8 = qi6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (pa7Var6 = qi6Var.J0) != null && (!pa7Var6.D3() || b8 == 6)) {
                                                    a65 a65Var = qi6Var.F;
                                                    if (a65Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                                                        a65Var.b(((edf) j2).newCameraUpdateLatLngZoom(new np5(geoPoint.lat, geoPoint._long), qi6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (qi6Var.M0 != null && qi6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = bm.c0(qi6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = bm.c0(qi6Var.A0.getLongitude());
                                                        qi6Var.M0.b(tL_messageMediaGeo, qi6Var.N0, true, 0, 0L);
                                                        qi6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !qi6Var.getLocationController().i(qi6Var.m0) || qi6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !qi6Var.getLocationController().i(qi6Var.m0) || qi6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = qi6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof li6) {
                                                                    li6 li6Var = (li6) I;
                                                                    qi6Var.q0 = li6Var.a;
                                                                    if (qi6Var.r0) {
                                                                        qi6Var.r0 = false;
                                                                        qi6Var.R0();
                                                                    }
                                                                    qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(li6Var.e.a(), qi6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                qi6Var.M0.b((TLRPC.TL_messageMediaVenue) I, qi6Var.N0, true, 0, 0L);
                                                                qi6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!qi6Var.getLocationController().i(qi6Var.m0)) {
                                                            qi6Var.C0(false);
                                                            break;
                                                        } else {
                                                            qi6Var.getLocationController().k(qi6Var.m0);
                                                            qi6Var.Q.f();
                                                            qi6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        qi6Var.C0(qi6Var.getLocationController().h(qi6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    qi6Var.getLocationController().k(qi6Var.m0);
                                                    qi6Var.Q.f();
                                                    qi6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                a65 a65Var2 = qi6Var.F;
                                                if (a65Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = qi6Var.H0.geo_point;
                                                    a65Var2.b(((edf) j3).newCameraUpdateLatLngZoom(new np5(geoPoint2.lat, geoPoint2._long), qi6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) qi6Var.Q.I(i5)) != null) {
                                            if (qi6Var.m0 != 0) {
                                                de[] deVarArr = {new de(3, null, qi6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = qi6Var.getMessagesController().h1(-qi6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                deVarArr[0].setOnCancelListener(new pu0(qi6Var, qi6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new zb5(qi6Var, deVarArr, tL_messageMediaVenue, b10)), b9));
                                                qi6Var.showDialog(deVarArr[0]);
                                                break;
                                            } else {
                                                qi6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                qi6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        qi6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        pa7 pa7Var6 = this.J0;
                        if (pa7Var6 != null && b == 6) {
                            gi6 gi6Var4 = this.Q;
                            gi6Var4.O = pa7Var6;
                            gi6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(bm.M(10.0f));
                            undoViewArr[i5].setTranslationZ(bm.M(5.0f));
                            FrameLayout.LayoutParams d = k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = bm.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = nwb.jj;
                            lxb.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        nh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        oi6Var.addView(this.navigationBarFadeView, k1f.e(-1, 0, 80));
                        baseSimpleGlass.k(oi6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new us0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        hf9 hf9Var2 = this.S;
                        if (hf9Var2 != null) {
                            this.glassEngine.b(hf9Var2);
                        }
                        if (baseSimpleGlass.h != null && bna.f()) {
                            this.e0 = new hq6(new zh6(this, (byte) 2));
                        }
                        d0();
                        O0();
                        return this.fragmentView;
                    }
                    b = b5;
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        yl5 yl5Var3 = new yl5(context, 1);
        this.s = yl5Var3;
        yl5Var3.setLayerType(i, null);
        yl5 yl5Var22 = this.s;
        yl5Var22.d = 4000L;
        yl5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, bm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, k1f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, bm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        oi6Var.addView(this.e, k1f.c(-1.0f, -1));
        this.e.setOnTouchListener(new m12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        lxb.s(this.f, nwb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, k1f.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = nwb.X5;
        lxb.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(bm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(kh6.M0(2131747849, null));
        TextView m2 = js8.m(this.e, this.h, k1f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        lxb.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        this.e.addView(this.n, k1f.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new cv((byte) 26, context, (Object) this);
        qm0 c22 = getBaseSimpleGlass().g.c(this.R, null, false);
        wm0 wm0Var2 = new wm0(getResourceProvider());
        wm0Var2.e = new g10((byte) 21);
        wm0Var2.d(-1, 553648127);
        wm0Var2.c(0, 0);
        wm0Var2.b(372454195, 0);
        float O2 = bm.O(8.0f);
        float f2 = -bm.O(0.6666667f);
        wm0Var2.n = O2;
        wm0Var2.r = f2;
        wm0Var2.f = bm.O(0.55f);
        wm0Var2.h = 0.0f;
        c22.q(wm0Var2);
        c22.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        c22.r(bm.M(12.0f));
        this.Z = c22;
        cv cvVar3 = this.R;
        long j2 = this.m0;
        iwb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        gi6 gi6Var22 = new gi6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = gi6Var22;
        cvVar3.setAdapter(gi6Var22);
        cv cvVar22 = this.R;
        ra6 ra6Var2 = new ra6(1, false);
        this.V = ra6Var2;
        cvVar22.setLayoutManager(ra6Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        oi6Var.addView(this.R, k1f.e(-1, -1, 51));
        pa7Var = this.J0;
        if (pa7Var != null) {
            gi6 gi6Var32 = this.Q;
            gi6Var32.I = this.J0.k.media.address;
            gi6Var32.Q();
        }
        this.R.setOnScrollListener(new di6(this, b3));
        ((je3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new g64(this, context, (byte) 18));
        this.R.setOnItemClickListener(new ve9(this) { // from class: xh6
            public final /* synthetic */ qi6 b;

            {
                this.b = this;
            }

            @Override // ve9
            public final void d(int i52, View view2) {
                pa7 pa7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                qi6 qi6Var = this.b;
                switch (b72) {
                    case 0:
                        qi6Var.q0 = -1L;
                        byte b8 = qi6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (pa7Var62 = qi6Var.J0) != null && (!pa7Var62.D3() || b8 == 6)) {
                                    a65 a65Var = qi6Var.F;
                                    if (a65Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                                        a65Var.b(((edf) j22).newCameraUpdateLatLngZoom(new np5(geoPoint.lat, geoPoint._long), qi6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (qi6Var.M0 != null && qi6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = bm.c0(qi6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = bm.c0(qi6Var.A0.getLongitude());
                                        qi6Var.M0.b(tL_messageMediaGeo, qi6Var.N0, true, 0, 0L);
                                        qi6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !qi6Var.getLocationController().i(qi6Var.m0) || qi6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !qi6Var.getLocationController().i(qi6Var.m0) || qi6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = qi6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof li6) {
                                                    li6 li6Var = (li6) I;
                                                    qi6Var.q0 = li6Var.a;
                                                    if (qi6Var.r0) {
                                                        qi6Var.r0 = false;
                                                        qi6Var.R0();
                                                    }
                                                    qi6Var.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(li6Var.e.a(), qi6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                qi6Var.M0.b((TLRPC.TL_messageMediaVenue) I, qi6Var.N0, true, 0, 0L);
                                                qi6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!qi6Var.getLocationController().i(qi6Var.m0)) {
                                            qi6Var.C0(false);
                                            break;
                                        } else {
                                            qi6Var.getLocationController().k(qi6Var.m0);
                                            qi6Var.Q.f();
                                            qi6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        qi6Var.C0(qi6Var.getLocationController().h(qi6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    qi6Var.getLocationController().k(qi6Var.m0);
                                    qi6Var.Q.f();
                                    qi6Var.finishFragment();
                                    break;
                                }
                            } else {
                                a65 a65Var2 = qi6Var.F;
                                if (a65Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = qi6Var.H0.geo_point;
                                    a65Var2.b(((edf) j3).newCameraUpdateLatLngZoom(new np5(geoPoint2.lat, geoPoint2._long), qi6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) qi6Var.Q.I(i52)) != null) {
                            if (qi6Var.m0 != 0) {
                                de[] deVarArr = {new de(3, null, qi6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = qi6Var.getMessagesController().h1(-qi6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                deVarArr[0].setOnCancelListener(new pu0(qi6Var, qi6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new zb5(qi6Var, deVarArr, tL_messageMediaVenue, b10)), b9));
                                qi6Var.showDialog(deVarArr[0]);
                                break;
                            } else {
                                qi6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                qi6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        qi6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        oi6Var.addView(this.P, oi6Var.indexOfChild(this.R), k1f.e(-1, -1, 51));
        kp5 onCreateMapView2 = ((edf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((pu) ((ao2) onCreateMapView2).b).setAlpha(0.0f);
        kp5 kp5Var2 = this.H;
        ao2 ao2Var2 = (ao2) kp5Var2;
        ao2Var2.c = new yh6(this, b2);
        ao2Var2.d = new yh6(this, b3);
        ao2Var2.e = new zh6(this, (byte) 7);
        new Thread(new ai6(this, kp5Var2, b3)).start();
        pa7Var2 = this.J0;
        if (pa7Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        yv5 yv5Var = this.mSystemInsets;
        int i = yv5Var.b;
        int i2 = yv5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = nh0.h(i) - bm.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        hf9 hf9Var = this.S;
        if (hf9Var != null) {
            hf9Var.setClipToPadding(false);
            nh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gi6 gi6Var;
        gi6 gi6Var2;
        if (i == dv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == dv7.A4) {
            this.k0 = false;
            gi6 gi6Var3 = this.Q;
            if (gi6Var3 != null) {
                gi6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == dv7.B4) {
            this.k0 = true;
            gi6 gi6Var4 = this.Q;
            if (gi6Var4 != null) {
                gi6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == dv7.I4) {
            gi6 gi6Var5 = this.Q;
            if (gi6Var5 != null) {
                gi6Var5.f();
            }
            R0();
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            boolean z = false;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                pa7 pa7Var = (pa7) arrayList.get(i3);
                boolean D3 = pa7Var.D3();
                TLRPC.Message message = pa7Var.k;
                if (D3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && gi3.D(pa7.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    dq4 dq4Var = this.L;
                    if (dq4Var != null) {
                        dq4Var.B();
                        this.L = null;
                    }
                }
            }
            if (!z || (gi6Var2 = this.Q) == null) {
                return;
            }
            gi6Var2.N(this.o0);
            return;
        }
        if (i == dv7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                pa7 pa7Var2 = (pa7) arrayList2.get(i4);
                if (pa7Var2.D3()) {
                    TLRPC.Message message2 = pa7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    li6 li6Var = (li6) this.p0.f(peer != null ? pa7.C1(peer) : pa7.B0(message2));
                    if (li6Var != null) {
                        dj6 h = getLocationController().h(longValue);
                        if (h == null || h.b != pa7Var2.f1()) {
                            TLRPC.Message message3 = pa7Var2.k;
                            li6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            np5 np5Var = new np5(geoPoint.lat, geoPoint._long);
                            li6Var.e.b(np5Var);
                            if (this.q0 == li6Var.a) {
                                this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(li6Var.e.a()));
                            }
                            z55 z55Var = li6Var.f;
                            if (z55Var != null) {
                                z55Var.a();
                                li6Var.f.b(np5Var);
                                int i5 = pa7Var2.k.media.heading;
                                if (i5 != 0) {
                                    li6Var.f.c(i5);
                                    if (!li6Var.g) {
                                        li6Var.f.a.a(k2e.b(R.drawable.map_pin_cone2));
                                        li6Var.g = true;
                                    }
                                } else if (li6Var.g) {
                                    li6Var.f.c(0.0f);
                                    li6Var.f.a.a(k2e.b(R.drawable.map_pin_circle));
                                    li6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (gi6Var = this.Q) != null) {
                gi6Var.f();
                m59 m59Var = this.O;
                if (m59Var != null) {
                    m59Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = nwb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        hf9 hf9Var = this.S;
        if (hf9Var != null && hf9Var.getVisibility() == 0) {
            hf9 hf9Var2 = this.S;
            dm0.a(hf9Var2, canvas, rectF, hf9Var2, viewGroup);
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
            kp5 kp5Var = this.H;
            pu puVar = kp5Var != null ? (pu) ((ao2) kp5Var).b : null;
            if (puVar != null && puVar.getParent() == this.P && puVar.getVisibility() == 0 && puVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && prc.c(this.d0, this.P, rectF2)) {
                    if (puVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (puVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(puVar.getX(), puVar.getY(), puVar.getX() + puVar.getWidth(), puVar.getY() + puVar.getHeight());
                    this.e0.a(canvas, rectF2, puVar.getAlpha());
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
                paint.setAlpha(dv7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            cv cvVar = this.R;
            dm0.a(cvVar, canvas2, rectF, cvVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        qm0 qm0Var = this.Z;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        cv cvVar = this.R;
        if (cvVar != null) {
            cvVar.invalidate();
        }
        if (this.F != null) {
            int i = bm.B(getThemedColor(nwb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((edf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    dq4 dq4Var = this.L;
                    if (dq4Var != null) {
                        dq4Var.M(-1);
                        this.L.D(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                dq4 dq4Var2 = this.L;
                if (dq4Var2 != null) {
                    dq4Var2.M(-16777216);
                    this.L.D(TLObject.FLAG_29);
                }
            }
            D0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean finishFragment(boolean z) {
        if (A0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final boolean g0() {
        if (j0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = nwb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = kh6.M0(2131749285, null);
                    alertDialog$Builder.j(kh6.M0(2131751764, null), new yh6(this, (byte) 5));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                mf4.g(e, true);
                return true;
            }
        }
        return true;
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
            arrayList.add(new nxb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.uj));
            i++;
        }
        arrayList.add(new nxb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        eua euaVar = this.r;
        arrayList.add(new nxb(euaVar != null ? euaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.hj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ij));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.nj));
        arrayList.add(new nxb(this.R, 393216, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.cj));
        arrayList.add(new nxb(this.R, 393216, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.fj));
        arrayList.add(new nxb(this.R, 393248, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.bj));
        arrayList.add(new nxb(this.R, 393248, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.ej));
        arrayList.add(new nxb(this.R, 196608, new Class[]{fj6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.Fi));
        return arrayList;
    }

    public final void h0(int i) {
        eaf k0fVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<rp5> asList = Arrays.asList(new qp5(), new pp5());
        gp5 onCreateCircleOptions = ((edf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        xj2 xj2Var = (xj2) ((cv4) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        xj2Var.getClass();
        xj2Var.a = latLng;
        double d = i;
        xj2 xj2Var2 = (xj2) ((cv4) onCreateCircleOptions).a;
        xj2Var2.b = d;
        if (s0()) {
            xj2Var2.d = -1771658281;
            xj2Var2.e = 476488663;
        } else {
            xj2Var2.d = -1774024971;
            xj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (rp5 rp5Var : asList) {
            if (rp5Var instanceof qp5) {
                arrayList.add(new h83(20.0f, (byte) 1));
            } else if (rp5Var instanceof pp5) {
                arrayList.add(new h83(20.0f, (byte) 0));
            }
        }
        xj2Var2.r = arrayList;
        xj2Var2.c = 2.0f;
        a65 a65Var = this.F;
        kt4 kt4Var = a65Var.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel R = wjeVar.R();
            oud.b(R, xj2Var2);
            Parcel Q = wjeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = u5f.b;
            if (readStrongBinder == null) {
                k0fVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                k0fVar = queryLocalInterface instanceof eaf ? (eaf) queryLocalInterface : new k0f(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            vj2 vj2Var = new vj2(k0fVar);
            dq4 dq4Var = new dq4(a65Var, vj2Var, z, (byte) 3);
            a65Var.c.put(vj2Var, dq4Var);
            this.L = dq4Var;
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final Bitmap i0(li6 li6Var) {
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
                zc0 zc0Var = new zc0((iwb) null);
                TLRPC.User user = li6Var.c;
                if (user != null) {
                    zc0Var.q(user);
                } else {
                    TLRPC.Chat chat = li6Var.d;
                    if (chat != null) {
                        zc0Var.p(chat);
                    }
                }
                canvas.translate(bm.M(6.0f), bm.M(6.0f));
                zc0Var.setBounds(0, 0, bm.M(50.0f), bm.M(50.0f));
                zc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = li6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : li6Var.h.n();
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
                mf4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(getThemedColor(nwb.d6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public boolean j0() {
        return this instanceof rv1;
    }

    public final void k0(ArrayList arrayList) {
        ip5 onCreateLatLngBoundsBuilder = this.n0 ? ((edf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((tm4) onCreateLatLngBoundsBuilder).T(new np5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && pa7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new cx4((Object) this, (byte) 20)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, bm.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    tm4 tm4Var = (tm4) onCreateLatLngBoundsBuilder;
                    np5 a = tm4Var.L().a();
                    np5 z0 = z0(a, 100.0d, 100.0d);
                    tm4Var.T(z0(a, -100.0d, -100.0d));
                    tm4Var.T(z0);
                    y55 L = tm4Var.L();
                    if (arrayList.size() > 1) {
                        try {
                            fp5 newCameraUpdateLatLngBounds = ((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(L, bm.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean m0() {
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
                li6 li6Var = (li6) arrayList2.get(i2);
                z55 z55Var = li6Var.e;
                if (z55Var != null && (message = li6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(z55Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new np5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    ip5 onCreateLatLngBoundsBuilder = ((edf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        np5 np5Var = (np5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((tm4) onCreateLatLngBoundsBuilder).T(np5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = np5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = np5Var.b;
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
                                mf4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            mf4.g(e, z2);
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
                        tm4 tm4Var = (tm4) onCreateLatLngBoundsBuilder;
                        tm4Var.T(new np5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        tm4Var.T(new np5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((tm4) onCreateLatLngBoundsBuilder).L(), bm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    public final void n0(boolean z) {
        if (this.R != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = j07.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = j07.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = j07.x(66.0f, measuredHeight, i);
                }
                ji6 ji6Var = this.R0;
                if (ji6Var != null && ji6Var.Y(8) > 0) {
                    this.O0 -= bm.M(200.0f);
                }
                this.c0 = bm.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = bm.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((pu) ((ao2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    a65 a65Var = this.F;
                    if (a65Var != null) {
                        a65Var.n(bm.M(70.0f), 0, bm.M(70.0f), o0());
                    }
                    ((pu) ((ao2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -bm.M(i2));
                N0(false);
                this.R.post(new rx1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return bm.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m59 m59Var = this.O;
        if (m59Var == null) {
            kp5 kp5Var = this.H;
            if (kp5Var == null || ((GLSurfaceView) ((ao2) kp5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            m59Var.a();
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
        getNotificationCenter().b(this, dv7.s);
        dv7.e().b(this, dv7.A4);
        dv7.e().b(this, dv7.B4);
        dv7.e().b(this, dv7.I4);
        pa7 pa7Var = this.J0;
        if (pa7Var != null && pa7Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, dv7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hq6 hq6Var = this.e0;
        if (hq6Var != null) {
            hq6Var.i = true;
            hq6Var.g = false;
            hq6Var.f();
            hq6Var.d = null;
            hq6Var.e = null;
            hq6Var.f = null;
        }
        dv7.e().n(this, dv7.A4);
        dv7.e().n(this, dv7.B4);
        dv7.e().n(this, dv7.I4);
        getNotificationCenter().n(this, dv7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, dv7.o0);
        M0();
        if (this.G0 != null) {
            try {
                ((xo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            kp5 kp5Var = this.H;
            if (kp5Var != null) {
                ((ao2) kp5Var).z();
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        gi6 gi6Var = this.Q;
        if (gi6Var != null) {
            gi6Var.F();
        }
        i62 i62Var = this.T;
        if (i62Var != null) {
            i62Var.F();
        }
        zh6 zh6Var = this.Q0;
        if (zh6Var != null) {
            bm.r(zh6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            li6 li6Var = (li6) arrayList.get(i);
            ImageReceiver imageReceiver = li6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                li6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        kv9 kv9Var;
        super.onLowMemory();
        kp5 kp5Var = this.H;
        if (kp5Var == null || !this.x0 || (kv9Var = (kv9) ((d6c) ((pu) ((ao2) kp5Var).b).b).b) == null) {
            return;
        }
        try {
            gaf gafVar = (gaf) kv9Var.c;
            gafVar.V(gafVar.R(), 6);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        kp5 kp5Var = this.H;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).A();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        M0();
        if (this.G0 != null) {
            try {
                ((xo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
        kp5 kp5Var = this.H;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).B();
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        this.y0 = true;
        K0();
        L0();
        D0();
        n0(true);
        if (j0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        zh6 zh6Var = this.Q0;
        if (zh6Var != null) {
            bm.r(zh6Var);
            bm.g3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            eua euaVar = this.r;
            if (euaVar == null || euaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(nwb.j5));
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((pu) ((ao2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((pu) ((ao2) this.H).b).getParent()).removeView((pu) ((ao2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((pu) ((ao2) this.H).b, 0, k1f.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((pu) ((ao2) this.H).b, 0, k1f.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return bm.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(pa7.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (gi3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (we2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = pa7.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new fx2(this, B0, (byte) 1));
        return arrayList != null;
    }

    public final UndoView r0() {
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

    public final boolean s0() {
        return (getResourceProvider() == null && nwb.I.o()) || bm.B(getThemedColor(nwb.d6)) < 0.721f;
    }

    public final /* synthetic */ void t0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.x(true);
        boolean equals = "pin".equals(H.icon);
        a65 a65Var = this.F;
        if (equals) {
            e = a65Var.e();
            f = 4.0f;
        } else {
            e = a65Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        a65 a65Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        a65Var2.b(((edf) j).newCameraUpdateLatLngZoom(new np5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        zh6 zh6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (zh6Var = this.Q0) == null) {
            return;
        }
        bm.g3(zh6Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ void v0() {
        this.glassEngine.g();
    }

    public final void w0(int i, TLRPC.User user, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            I0(i, 0, user);
            return;
        }
        dj6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = ej6.f(this.currentAccount).s;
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
            inputMedia.heading = ej6.e(location);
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
            pa7 pa7Var = h.h;
            if (pa7Var != null && (message = pa7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().t1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            dv7.e().k(dv7.I4, new Object[0]);
        }
    }

    public final /* synthetic */ void x0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void y0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = xi7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (gi3.D(this.m0)) {
            this.s.u(kh6.a0("ProximityTooltioUser", null, 2131746278, bkc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(kh6.M0(2131746279, null));
        }
        this.s.w();
    }
}
