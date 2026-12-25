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
import org.telegram.tlgen.TLMethod_channels_editLocation;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getRecentLocations;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class bq6 extends e implements r28 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public hu2 F0;
    public oc5 G0;
    public boolean H;
    public boolean H0;
    public pc5 I;
    public xv5 I0;
    public zv5 J;
    public jp6 J0;
    public ew5 K;
    public TLRPC.TL_channelLocation K0;
    public zv5 L;
    public TLRPC.TL_channelLocation L0;
    public boolean M;
    public qh7 M0;
    public float N;
    public boolean N0;
    public yi4 O;
    public boolean O0;
    public double P;
    public xp6 P0;
    public boolean Q;
    public final byte Q0;
    public ud9 R;
    public int R0;
    public b6 S;
    public vp6 S0;
    public rp6 T;
    public kp6 T0;
    public ew U;
    public up6 U0;
    public un9 V;
    public rh5 V0;
    public c82 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public bi6 Y;
    public boolean Y0;
    public c4b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public ho0 c0;
    public c4b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public ux6 h0;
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
    public c4b r;
    public final ArrayList r0;
    public ss5 s;
    public final jv6 s0;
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
    public bq6(int i) {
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
        this.s0 = new jv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (cn.q.x - a.getCurrentActionBarHeight()) - cn.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        cn.b0();
    }

    public static hw5 H0(hw5 hw5Var, double d, double d2) {
        double d3 = hw5Var.a;
        return new hw5(d3 + Math.toDegrees(d / 6366198.0d), hw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View s0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View s0 = s0(viewGroup.getChildAt(i), cls);
            if (s0 != null) {
                return s0;
            }
        }
        return null;
    }

    public final boolean A0() {
        return (getResourceProvider() == null && d7c.I.o()) || cn.B(getThemedColor(d7c.X5)) < 0.721f;
    }

    public final /* synthetic */ void B0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.W.H(i);
        if (H == null || H.icon == null || this.I == null) {
            return;
        }
        this.N0 = true;
        this.simpleActionBar.z(true);
        boolean equals = "pin".equals(H.icon);
        pc5 pc5Var = this.I;
        if (equals) {
            e = pc5Var.e();
            f = 4.0f;
        } else {
            e = pc5Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        pc5 pc5Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        pc5Var2.b(((jxe) j).newCameraUpdateLatLngZoom(new hw5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        kp6 kp6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (kp6Var = this.T0) == null) {
            return;
        }
        cn.h3(kp6Var, 5000L);
    }

    public final /* synthetic */ void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, TLRPC.User user, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            Q0(i, 0, user);
            return;
        }
        oq6 h = getLocationController().h(this.p0);
        if (h != null) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
            tLMethod_messages_editMessage.peer = getMessagesController().n1(h.a);
            tLMethod_messages_editMessage.id = h.b;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = pq6.f(this.currentAccount).s;
            tLMethod_messages_editMessage.media.geo_point.lat = cn.c0(location.getLatitude());
            tLMethod_messages_editMessage.media.geo_point._long = cn.c0(location.getLongitude());
            tLMethod_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = tLMethod_messages_editMessage.media;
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
            inputMedia.heading = pq6.e(location);
            TLRPC.InputMedia inputMedia2 = tLMethod_messages_editMessage.media;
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
            qh7 qh7Var = h.h;
            if (qh7Var != null && (message = qh7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().v1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_editMessage, null);
            v28.e().k(v28.M4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = cq7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (im3.D(this.p0)) {
            this.s.v(uo6.a0("ProximityTooltioUser", null, 2131746176, lvc.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(uo6.M0(2131746177, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        ew5 ew5Var = this.K;
        if (ew5Var == null || (gLSurfaceView = (GLSurfaceView) ((pq2) ew5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new mc6(this, gLSurfaceView, (byte) 23));
        return true;
    }

    public final void J0(wp6 wp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (wp6Var == null || (message = wp6Var.b) == null) {
            qh7 qh7Var = this.M0;
            if (qh7Var != null) {
                TLRPC.GeoPoint geoPoint = qh7Var.k.media.geo;
                d = geoPoint.lat;
                d2 = geoPoint._long;
            } else {
                TLRPC.GeoPoint geoPoint2 = this.K0.geo_point;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            }
        } else {
            TLRPC.GeoPoint geoPoint3 = message.media.geo;
            d = geoPoint3.lat;
            d2 = geoPoint3._long;
        }
        boolean z = e41.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || q0() || getParentActivity() == null || this.C0 == null || !n0()) {
            return;
        }
        final TLRPC.User b2 = im3.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(el.B(getParentActivity(), z, b2, new js7() { // from class: mp6
            @Override // js7
            public final void a(int i) {
                boolean z2 = z;
                bq6.this.E0(i, b2, z2);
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
            xfa xfaVar = (xfa) ((pq2) this.K).b;
            TextureView textureView2 = (TextureView) s0(xfaVar, TextureView.class);
            this.g0 = textureView2;
            ux6 ux6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) s0(xfaVar, SurfaceView.class) : null;
            if (ux6Var.d != surfaceView2) {
                ux6Var.d = surfaceView2;
                ux6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof yp6)) {
                    this.g0.setSurfaceTextureListener(new yp6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof yp6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new yp6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        wp6 wp6Var = (wp6) this.s0.f(getUserConfig().e());
        oq6 h = getLocationController().h(this.p0);
        if (wp6Var != null && h != null && wp6Var.b.id == h.b) {
            hw5 hw5Var = new hw5(location.getLatitude(), location.getLongitude());
            wp6Var.e.b(hw5Var);
            oc5 oc5Var = wp6Var.f;
            if (oc5Var != null) {
                oc5Var.b(hw5Var);
            }
            if (this.t0 == wp6Var.a) {
                this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            hw5 hw5Var2 = new hw5(location.getLatitude(), location.getLongitude());
            rp6 rp6Var = this.T;
            if (rp6Var != null) {
                rp6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(hw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(hw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        ud9 ud9Var = this.R;
        if (ud9Var != null) {
            ud9Var.c(true);
        }
        yi4 yi4Var = this.O;
        if (yi4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            lm2 lm2Var = (lm2) yi4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            lm2Var.getClass();
            try {
                tdf tdfVar = (tdf) lm2Var.a;
                Parcel R = tdfVar.R();
                a8e.b(R, latLng);
                tdfVar.V(R, 3);
            } catch (RemoteException e) {
                pod.k(e);
                return;
            }
        }
        hu2 hu2Var = this.F0;
        if (hu2Var != null) {
            hu2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        ho0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(che.m(getResourceProvider()));
        c.s(cn.M(23.0f));
        c.r(cn.M(6.0f));
        view.setBackground(c);
        slf.a(view);
    }

    public final void O0(qh7 qh7Var) {
        this.M0 = qh7Var;
        this.p0 = qh7.E0(qh7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(wp6 wp6Var) {
        if (wp6Var.h == null) {
            TLRPC.User user = wp6Var.c;
            TLRPC.Chat chat = wp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            le0 le0Var = new le0((z6c) null);
            if (user != null) {
                le0Var.q(user);
            } else {
                le0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new v44(this, wp6Var, (byte) 22);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, le0Var, null);
            wp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = cn.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = cn.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = pq6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.b(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.R.P = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        ud9 ud9Var = this.R;
        if (ud9Var != null) {
            ud9Var.a();
        }
        z0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(k93.h).setDuration(420L).withEndAction(new xuc((byte) 24, this, z)).start();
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
        hu2 hu2Var = this.F0;
        if (hu2Var == null) {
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
                hu2Var = new hu2(new jp6(this, (byte) 3));
                this.F0 = hu2Var;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        hu2Var.a(this.C0);
        hu2 hu2Var2 = this.F0;
        if (hu2Var2.f) {
            return;
        }
        try {
            if (hu2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                hu2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                hu2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    hu2Var2.d = hu2Var2.b.getDefaultSensor(1);
                    hu2Var2.e = hu2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = hu2Var2.c;
            if (sensor != null) {
                hu2Var2.b.registerListener(hu2Var2, sensor, 1);
            } else {
                Sensor sensor2 = hu2Var2.d;
                if (sensor2 == null || hu2Var2.e == null) {
                    return;
                }
                hu2Var2.b.registerListener(hu2Var2, sensor2, 1);
                hu2Var2.b.registerListener(hu2Var2, hu2Var2.e, 1);
            }
            hu2Var2.f = true;
            hu2Var2.L = 0L;
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            xv5 onCreateLocationRequest = ((z63) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((lc5) onCreateLocationRequest).c();
            ((lc5) this.I0).b();
            ((lc5) this.I0).a();
            this.J0 = new jp6(this, (byte) 2);
        }
        try {
            ((z63) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void U0() {
        hu2 hu2Var = this.F0;
        if (hu2Var == null || !hu2Var.f) {
            return;
        }
        hu2Var.f = false;
        hu2Var.x = false;
        try {
            hu2Var.b.unregisterListener(hu2Var);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        vo9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -cn.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            ew5 ew5Var = this.K;
            if (i2 <= 0) {
                if (((xfa) ((pq2) ew5Var).b).getVisibility() == 0) {
                    ((xfa) ((pq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((xfa) ((pq2) ew5Var).b).getVisibility() == 4) {
                ((xfa) ((pq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((xfa) ((pq2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((jz6.z(53.0f, i2 - this.k0, cn.M(46.0f) + zi0.h(this.mSystemInsets.b)) - cn.M(7.0f)) / cn.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - cn.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            pc5 pc5Var = this.I;
            if (pc5Var != null) {
                pc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
            }
            ((xfa) ((pq2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        un9 un9Var = this.V;
        if (!z) {
            un9Var.setEmptyView(this.e);
            return;
        }
        un9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        ew5 ew5Var;
        b6 b6Var;
        ux6 ux6Var = this.h0;
        if (ux6Var == null || (ew5Var = this.K) == null) {
            return;
        }
        xfa xfaVar = (xfa) ((pq2) ew5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && xfaVar.getParent() != null && xfaVar.getVisibility() == 0;
        if (ux6Var.g != z) {
            ux6Var.g = z;
            if (z) {
                ux6Var.c();
            } else {
                ux6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        hu2 hu2Var = this.F0;
        boolean z2 = hu2Var != null && hu2Var.K;
        try {
            oc5 oc5Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (oc5Var == null) {
                mo4 mo4Var = (mo4) ((jxe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((oy6) mo4Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                oy6 oy6Var = (oy6) mo4Var.b;
                oy6Var.r = true;
                oy6Var.e = 0.5f;
                oy6Var.f = 0.5f;
                oy6Var.d = kge.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(mo4Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                ny6 ny6Var = oc5Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                ny6Var.getClass();
                try {
                    u8g u8gVar = (u8g) ny6Var.a;
                    Parcel R = u8gVar.R();
                    a8e.b(R, latLng);
                    u8gVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new qu2(e);
                }
            }
            oc5 oc5Var2 = this.G0;
            if (oc5Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    oc5Var2.a.a(kge.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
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
            t0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((wp6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.h5));
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.Bi));
        hashSet.add(Integer.valueOf(d7c.Xi));
        hashSet.add(Integer.valueOf(d7c.aj));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.pj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x083a, code lost:
    
        if (r32.K0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x083c, code lost:
    
        r0 = r32.K0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x083e, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0840, code lost:
    
        r32.T.S = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0845, code lost:
    
        r0 = r32.M0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0847, code lost:
    
        if (r0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0849, code lost:
    
        r3 = r32.T;
        r3.R = r0;
        r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0836, code lost:
    
        if (r0.O3() != false) goto L128;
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
        qh7 qh7Var;
        qh7 qh7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        rp6 rp6Var = this.T;
        if (rp6Var != null) {
            rp6Var.F();
        }
        c82 c82Var = this.W;
        if (c82Var != null) {
            c82Var.F();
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
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pp6(this));
        b4b F = this.simpleActionBar.F();
        c4b a = F.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, uo6.M0(2131748329, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, uo6.M0(2131745510, null));
        this.d.e(4, R.drawable.msg_hybrid, uo6.M0(2131748917, null));
        this.d.setContentDescription(uo6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.K0;
        byte b5 = this.Q0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(uo6.M0(2131752144, null));
        } else {
            qh7 qh7Var3 = this.M0;
            if (qh7Var3 == null) {
                this.simpleActionBar.setTitle(uo6.M0(2131745012, null));
                if (b5 != 4) {
                    c4b a2 = F.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.H0 = new j40(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(uo6.M0(2131745398, null));
                    this.r.setContentDescription(uo6.M0(2131745398, null));
                }
            } else if (qh7Var3.O3()) {
                this.simpleActionBar.setTitle(uo6.M0(2131753919, null));
                c4b a3 = F.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, uo6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(uo6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(uo6.M0(2131744960, null));
                    }
                }
                if (b5 != 3) {
                    c4b a4 = F.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, uo6.M0(2131747361, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, uo6.M0(2131745168, null));
                    }
                    this.Z.setContentDescription(uo6.M0(2131754834, null));
                }
            }
        }
        FrameLayout zp6Var = new zp6(this, context);
        this.fragmentView = zp6Var;
        int i3 = d7c.b5;
        f8c.h(i3, getResourceProvider(), zp6Var);
        this.k0 = cn.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.S = b6Var;
        b6Var.setBackgroundDrawable(new ae1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, eff.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = eff.e(-1, -2, 83);
        e.bottomMargin = cn.M(1.0f) + cn.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            f8c.X(textView, d7c.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
            this.simpleActionBar.addView(textView, eff.e(-2, 58, 1));
            textView.setText(uo6.M0(2131747360, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
                public final /* synthetic */ bq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pc5 pc5Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    bq6 bq6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            bq6Var.t0 = -1L;
                            bq6Var.N0 = true;
                            if (bq6Var.t0()) {
                                bq6Var.u0 = true;
                                bq6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (bq6Var.getParentActivity() != null && bq6Var.C0 != null && bq6Var.n0() && bq6Var.I != null) {
                                ss5 ss5Var = bq6Var.s;
                                if (ss5Var != null) {
                                    ss5Var.f(true);
                                }
                                cq7.g1().edit().putInt("proximityhint", 3).commit();
                                oq6 h = bq6Var.getLocationController().h(bq6Var.p0);
                                if (bq6Var.y) {
                                    bq6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    bq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    yi4 yi4Var = bq6Var.O;
                                    if (yi4Var != null) {
                                        yi4Var.z();
                                        bq6Var.O = null;
                                    }
                                    bq6Var.y = true;
                                    bq6Var.z0().k(0L, 25, 0, null, new kp6(bq6Var, b8), new mc6(bq6Var, h, (byte) 24));
                                    break;
                                } else {
                                    yi4 yi4Var2 = bq6Var.O;
                                    byte b10 = 6;
                                    if (yi4Var2 == null) {
                                        bq6Var.o0(500);
                                    } else {
                                        lm2 lm2Var = (lm2) yi4Var2.b;
                                        lm2Var.getClass();
                                        try {
                                            tdf tdfVar = (tdf) lm2Var.a;
                                            Parcel Q = tdfVar.Q(tdfVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            bq6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            pod.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User b22 = im3.D(bq6Var.p0) ? bq6Var.getMessagesController().b2(Long.valueOf(bq6Var.p0)) : null;
                                    Activity parentActivity = bq6Var.getParentActivity();
                                    jp6 jp6Var = new jp6(bq6Var, b10);
                                    v44 v44Var = new v44(bq6Var, b22, (byte) 23);
                                    kp6 kp6Var = new kp6(bq6Var, b7);
                                    ud9 ud9Var = new ud9(parentActivity);
                                    ud9Var.a = null;
                                    ud9Var.d = -1;
                                    ud9Var.e = false;
                                    ud9Var.f = false;
                                    ud9Var.h = null;
                                    ud9Var.n = new Rect();
                                    ud9Var.x = true;
                                    ud9Var.J = k93.h;
                                    ud9Var.setWillNotDraw(false);
                                    ud9Var.U = kp6Var;
                                    ud9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    f8c.x(ud9Var, mutate, d7c.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    ud9Var.y = i4;
                                    qd9 qd9Var = new qd9(ud9Var.getContext());
                                    ud9Var.w = qd9Var;
                                    qd9Var.setBackgroundDrawable(mutate);
                                    qd9Var.setPadding(i4, (cn.M(8.0f) + rect.top) - 1, i4, 0);
                                    qd9Var.setVisibility(4);
                                    ud9Var.addView(qd9Var, 0, eff.e(-1, -2, 80));
                                    uo6.l();
                                    ud9Var.S = uo6.g0.booleanValue();
                                    ud9Var.Q = b22;
                                    ud9Var.M = jp6Var;
                                    t58 t58Var = new t58(parentActivity, null);
                                    ud9Var.K = t58Var;
                                    t58Var.setTextOffset(cn.M(10.0f));
                                    t58Var.setItemCount(5);
                                    t58 t58Var2 = new t58(parentActivity, null);
                                    ud9Var.L = t58Var2;
                                    t58Var2.setItemCount(5);
                                    t58Var2.setTextOffset(-cn.M(10.0f));
                                    rd9 rd9Var = new rd9(ud9Var, parentActivity);
                                    ud9Var.T = rd9Var;
                                    rd9Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    rd9Var.addView(frameLayout2, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(uo6.M0(2131748395, null));
                                    pl4.w(textView2, d7c.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new v72((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    rd9Var.addView(linearLayout, eff.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    ud9Var.O = textView3;
                                    sd9 sd9Var = new sd9(parentActivity);
                                    ud9Var.N = sd9Var;
                                    linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                                    t58Var.setFormatter(new pd9(ud9Var, (byte) 0));
                                    t58Var.setMinValue(0);
                                    t58Var.setMaxValue(10);
                                    t58Var.setWrapSelectorWheel(false);
                                    t58Var.setTextOffset(cn.M(20.0f));
                                    pd9 pd9Var = new pd9(ud9Var, (byte) 1);
                                    t58Var.setOnValueChangedListener(pd9Var);
                                    t58Var2.setMinValue(0);
                                    t58Var2.setMaxValue(10);
                                    t58Var2.setWrapSelectorWheel(false);
                                    t58Var2.setTextOffset(-cn.M(20.0f));
                                    linearLayout.addView(t58Var2, eff.l(0.5f, 0, v28.s4));
                                    t58Var2.setFormatter(new pd9(ud9Var, (byte) 2));
                                    t58Var2.setOnValueChangedListener(pd9Var);
                                    t58Var.setValue(0);
                                    t58Var2.setValue(6);
                                    rd9Var.addView(frameLayout3, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                    sd9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    sd9Var.setGravity(17);
                                    f8c.X(sd9Var, d7c.Bi, null);
                                    sd9Var.setTextSize(1, 14.0f);
                                    sd9Var.setMaxLines(2);
                                    sd9Var.setTypeface(cn.o());
                                    sd9Var.setBackgroundDrawable(v6c.f(d7c.xi, 4.0f));
                                    frameLayout3.addView(sd9Var, eff.c(48.0f, -1));
                                    sd9Var.setOnClickListener(new t59(ud9Var, v44Var, (byte) 2));
                                    textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    f8c.X(textView3, d7c.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, eff.c(48.0f, -1));
                                    qd9Var.addView(rd9Var, eff.e(-1, -2, 51));
                                    bq6Var.R = ud9Var;
                                    ((FrameLayout) bq6Var.fragmentView).addView(ud9Var, eff.c(-1.0f, -1));
                                    ud9 ud9Var2 = bq6Var.R;
                                    ud9Var2.r = false;
                                    AnimatorSet animatorSet = ud9Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        ud9Var2.s = null;
                                    }
                                    qd9 qd9Var2 = ud9Var2.w;
                                    Point point = cn.q;
                                    qd9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ud9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!ud9Var2.r) {
                                        qd9Var2.setVisibility(0);
                                        if (ud9Var2.x) {
                                            ud9Var2.setLayerType(2, null);
                                        }
                                        qd9Var2.setTranslationY(qd9Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        ud9Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qd9Var2, (Property<qd9, Float>) View.TRANSLATION_Y, 0.0f));
                                        ud9Var2.s.setDuration(400L);
                                        ud9Var2.s.setStartDelay(20L);
                                        ud9Var2.s.setInterpolator(ud9Var2.J);
                                        ud9Var2.s.addListener(new td9(ud9Var2, b9));
                                        v28.e().k(101, 512);
                                        ud9Var2.s.start();
                                    }
                                    ud9Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                bq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = bq6Var.Q0;
                            Activity parentActivity2 = bq6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (bq6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bq6Var.getParentActivity());
                                    int i5 = d7c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, bq6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, bq6Var.getResourceProvider());
                                    SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746869, null));
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.X = W2;
                                    alertDialog$Builder.g(uo6.M0(2131746865, null), new jp6(bq6Var, b7));
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    bq6Var.showDialog(efVar);
                                    break;
                                }
                            } else if (bq6Var.n0() || b11 == 3) {
                                if ((bq6Var.M0 != null && b11 != 3) || bq6Var.K0 != null) {
                                    if (bq6Var.C0 != null && (pc5Var = bq6Var.I) != null) {
                                        pc5Var.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude()), bq6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (bq6Var.C0 != null && bq6Var.I != null) {
                                    ImageView imageView = bq6Var.a;
                                    int i6 = d7c.ej;
                                    f8c.s(imageView, i6, bq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    bq6Var.a.setTag(Integer.valueOf(i6));
                                    bq6Var.T.L(null);
                                    bq6Var.N0 = false;
                                    bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        q4b titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            ho0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(che.m(getResourceProvider()));
            c.s(cn.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (cn.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(cn.M(18.0f), max, cn.M(18.0f), max);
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
        int i4 = d7c.ej;
        z6c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(uo6.M0(2131754826, null));
        this.b0.addView(this.a, eff.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
            public final /* synthetic */ bq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pc5 pc5Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                bq6 bq6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        bq6Var.t0 = -1L;
                        bq6Var.N0 = true;
                        if (bq6Var.t0()) {
                            bq6Var.u0 = true;
                            bq6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (bq6Var.getParentActivity() != null && bq6Var.C0 != null && bq6Var.n0() && bq6Var.I != null) {
                            ss5 ss5Var = bq6Var.s;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            cq7.g1().edit().putInt("proximityhint", 3).commit();
                            oq6 h = bq6Var.getLocationController().h(bq6Var.p0);
                            if (bq6Var.y) {
                                bq6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                bq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                yi4 yi4Var = bq6Var.O;
                                if (yi4Var != null) {
                                    yi4Var.z();
                                    bq6Var.O = null;
                                }
                                bq6Var.y = true;
                                bq6Var.z0().k(0L, 25, 0, null, new kp6(bq6Var, b8), new mc6(bq6Var, h, (byte) 24));
                                break;
                            } else {
                                yi4 yi4Var2 = bq6Var.O;
                                byte b10 = 6;
                                if (yi4Var2 == null) {
                                    bq6Var.o0(500);
                                } else {
                                    lm2 lm2Var = (lm2) yi4Var2.b;
                                    lm2Var.getClass();
                                    try {
                                        tdf tdfVar = (tdf) lm2Var.a;
                                        Parcel Q = tdfVar.Q(tdfVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        bq6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        pod.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = im3.D(bq6Var.p0) ? bq6Var.getMessagesController().b2(Long.valueOf(bq6Var.p0)) : null;
                                Activity parentActivity = bq6Var.getParentActivity();
                                jp6 jp6Var = new jp6(bq6Var, b10);
                                v44 v44Var = new v44(bq6Var, b22, (byte) 23);
                                kp6 kp6Var = new kp6(bq6Var, b7);
                                ud9 ud9Var = new ud9(parentActivity);
                                ud9Var.a = null;
                                ud9Var.d = -1;
                                ud9Var.e = false;
                                ud9Var.f = false;
                                ud9Var.h = null;
                                ud9Var.n = new Rect();
                                ud9Var.x = true;
                                ud9Var.J = k93.h;
                                ud9Var.setWillNotDraw(false);
                                ud9Var.U = kp6Var;
                                ud9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                f8c.x(ud9Var, mutate, d7c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                ud9Var.y = i42;
                                qd9 qd9Var = new qd9(ud9Var.getContext());
                                ud9Var.w = qd9Var;
                                qd9Var.setBackgroundDrawable(mutate);
                                qd9Var.setPadding(i42, (cn.M(8.0f) + rect.top) - 1, i42, 0);
                                qd9Var.setVisibility(4);
                                ud9Var.addView(qd9Var, 0, eff.e(-1, -2, 80));
                                uo6.l();
                                ud9Var.S = uo6.g0.booleanValue();
                                ud9Var.Q = b22;
                                ud9Var.M = jp6Var;
                                t58 t58Var = new t58(parentActivity, null);
                                ud9Var.K = t58Var;
                                t58Var.setTextOffset(cn.M(10.0f));
                                t58Var.setItemCount(5);
                                t58 t58Var2 = new t58(parentActivity, null);
                                ud9Var.L = t58Var2;
                                t58Var2.setItemCount(5);
                                t58Var2.setTextOffset(-cn.M(10.0f));
                                rd9 rd9Var = new rd9(ud9Var, parentActivity);
                                ud9Var.T = rd9Var;
                                rd9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                rd9Var.addView(frameLayout2, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(uo6.M0(2131748395, null));
                                pl4.w(textView2, d7c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new v72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                rd9Var.addView(linearLayout, eff.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                ud9Var.O = textView3;
                                sd9 sd9Var = new sd9(parentActivity);
                                ud9Var.N = sd9Var;
                                linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                                t58Var.setFormatter(new pd9(ud9Var, (byte) 0));
                                t58Var.setMinValue(0);
                                t58Var.setMaxValue(10);
                                t58Var.setWrapSelectorWheel(false);
                                t58Var.setTextOffset(cn.M(20.0f));
                                pd9 pd9Var = new pd9(ud9Var, (byte) 1);
                                t58Var.setOnValueChangedListener(pd9Var);
                                t58Var2.setMinValue(0);
                                t58Var2.setMaxValue(10);
                                t58Var2.setWrapSelectorWheel(false);
                                t58Var2.setTextOffset(-cn.M(20.0f));
                                linearLayout.addView(t58Var2, eff.l(0.5f, 0, v28.s4));
                                t58Var2.setFormatter(new pd9(ud9Var, (byte) 2));
                                t58Var2.setOnValueChangedListener(pd9Var);
                                t58Var.setValue(0);
                                t58Var2.setValue(6);
                                rd9Var.addView(frameLayout3, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                sd9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                sd9Var.setGravity(17);
                                f8c.X(sd9Var, d7c.Bi, null);
                                sd9Var.setTextSize(1, 14.0f);
                                sd9Var.setMaxLines(2);
                                sd9Var.setTypeface(cn.o());
                                sd9Var.setBackgroundDrawable(v6c.f(d7c.xi, 4.0f));
                                frameLayout3.addView(sd9Var, eff.c(48.0f, -1));
                                sd9Var.setOnClickListener(new t59(ud9Var, v44Var, (byte) 2));
                                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                textView3.setGravity(17);
                                f8c.X(textView3, d7c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, eff.c(48.0f, -1));
                                qd9Var.addView(rd9Var, eff.e(-1, -2, 51));
                                bq6Var.R = ud9Var;
                                ((FrameLayout) bq6Var.fragmentView).addView(ud9Var, eff.c(-1.0f, -1));
                                ud9 ud9Var2 = bq6Var.R;
                                ud9Var2.r = false;
                                AnimatorSet animatorSet = ud9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    ud9Var2.s = null;
                                }
                                qd9 qd9Var2 = ud9Var2.w;
                                Point point = cn.q;
                                qd9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ud9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!ud9Var2.r) {
                                    qd9Var2.setVisibility(0);
                                    if (ud9Var2.x) {
                                        ud9Var2.setLayerType(2, null);
                                    }
                                    qd9Var2.setTranslationY(qd9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ud9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(qd9Var2, (Property<qd9, Float>) View.TRANSLATION_Y, 0.0f));
                                    ud9Var2.s.setDuration(400L);
                                    ud9Var2.s.setStartDelay(20L);
                                    ud9Var2.s.setInterpolator(ud9Var2.J);
                                    ud9Var2.s.addListener(new td9(ud9Var2, b9));
                                    v28.e().k(101, 512);
                                    ud9Var2.s.start();
                                }
                                ud9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            bq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = bq6Var.Q0;
                        Activity parentActivity2 = bq6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (bq6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bq6Var.getParentActivity());
                                int i5 = d7c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, bq6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, bq6Var.getResourceProvider());
                                SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746869, null));
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = W2;
                                alertDialog$Builder.g(uo6.M0(2131746865, null), new jp6(bq6Var, b7));
                                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                bq6Var.showDialog(efVar);
                                break;
                            }
                        } else if (bq6Var.n0() || b11 == 3) {
                            if ((bq6Var.M0 != null && b11 != 3) || bq6Var.K0 != null) {
                                if (bq6Var.C0 != null && (pc5Var = bq6Var.I) != null) {
                                    pc5Var.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude()), bq6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (bq6Var.C0 != null && bq6Var.I != null) {
                                ImageView imageView4 = bq6Var.a;
                                int i6 = d7c.ej;
                                f8c.s(imageView4, i6, bq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                bq6Var.a.setTag(Integer.valueOf(i6));
                                bq6Var.T.L(null);
                                bq6Var.N0 = false;
                                bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude())));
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
        f8c.X(this.b, d7c.xi, this.resourceProvider);
        this.b.setTypeface(cn.o());
        this.b.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.b.setText(uo6.M0(2131748383, null));
        this.b0.addView(this.b, eff.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
            public final /* synthetic */ bq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pc5 pc5Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                bq6 bq6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        bq6Var.t0 = -1L;
                        bq6Var.N0 = true;
                        if (bq6Var.t0()) {
                            bq6Var.u0 = true;
                            bq6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (bq6Var.getParentActivity() != null && bq6Var.C0 != null && bq6Var.n0() && bq6Var.I != null) {
                            ss5 ss5Var = bq6Var.s;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            cq7.g1().edit().putInt("proximityhint", 3).commit();
                            oq6 h = bq6Var.getLocationController().h(bq6Var.p0);
                            if (bq6Var.y) {
                                bq6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                bq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                yi4 yi4Var = bq6Var.O;
                                if (yi4Var != null) {
                                    yi4Var.z();
                                    bq6Var.O = null;
                                }
                                bq6Var.y = true;
                                bq6Var.z0().k(0L, 25, 0, null, new kp6(bq6Var, b8), new mc6(bq6Var, h, (byte) 24));
                                break;
                            } else {
                                yi4 yi4Var2 = bq6Var.O;
                                byte b10 = 6;
                                if (yi4Var2 == null) {
                                    bq6Var.o0(500);
                                } else {
                                    lm2 lm2Var = (lm2) yi4Var2.b;
                                    lm2Var.getClass();
                                    try {
                                        tdf tdfVar = (tdf) lm2Var.a;
                                        Parcel Q = tdfVar.Q(tdfVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        bq6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        pod.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = im3.D(bq6Var.p0) ? bq6Var.getMessagesController().b2(Long.valueOf(bq6Var.p0)) : null;
                                Activity parentActivity = bq6Var.getParentActivity();
                                jp6 jp6Var = new jp6(bq6Var, b10);
                                v44 v44Var = new v44(bq6Var, b22, (byte) 23);
                                kp6 kp6Var = new kp6(bq6Var, b7);
                                ud9 ud9Var = new ud9(parentActivity);
                                ud9Var.a = null;
                                ud9Var.d = -1;
                                ud9Var.e = false;
                                ud9Var.f = false;
                                ud9Var.h = null;
                                ud9Var.n = new Rect();
                                ud9Var.x = true;
                                ud9Var.J = k93.h;
                                ud9Var.setWillNotDraw(false);
                                ud9Var.U = kp6Var;
                                ud9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                f8c.x(ud9Var, mutate, d7c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                ud9Var.y = i42;
                                qd9 qd9Var = new qd9(ud9Var.getContext());
                                ud9Var.w = qd9Var;
                                qd9Var.setBackgroundDrawable(mutate);
                                qd9Var.setPadding(i42, (cn.M(8.0f) + rect.top) - 1, i42, 0);
                                qd9Var.setVisibility(4);
                                ud9Var.addView(qd9Var, 0, eff.e(-1, -2, 80));
                                uo6.l();
                                ud9Var.S = uo6.g0.booleanValue();
                                ud9Var.Q = b22;
                                ud9Var.M = jp6Var;
                                t58 t58Var = new t58(parentActivity, null);
                                ud9Var.K = t58Var;
                                t58Var.setTextOffset(cn.M(10.0f));
                                t58Var.setItemCount(5);
                                t58 t58Var2 = new t58(parentActivity, null);
                                ud9Var.L = t58Var2;
                                t58Var2.setItemCount(5);
                                t58Var2.setTextOffset(-cn.M(10.0f));
                                rd9 rd9Var = new rd9(ud9Var, parentActivity);
                                ud9Var.T = rd9Var;
                                rd9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                rd9Var.addView(frameLayout2, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(uo6.M0(2131748395, null));
                                pl4.w(textView22, d7c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new v72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                rd9Var.addView(linearLayout, eff.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                ud9Var.O = textView3;
                                sd9 sd9Var = new sd9(parentActivity);
                                ud9Var.N = sd9Var;
                                linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                                t58Var.setFormatter(new pd9(ud9Var, (byte) 0));
                                t58Var.setMinValue(0);
                                t58Var.setMaxValue(10);
                                t58Var.setWrapSelectorWheel(false);
                                t58Var.setTextOffset(cn.M(20.0f));
                                pd9 pd9Var = new pd9(ud9Var, (byte) 1);
                                t58Var.setOnValueChangedListener(pd9Var);
                                t58Var2.setMinValue(0);
                                t58Var2.setMaxValue(10);
                                t58Var2.setWrapSelectorWheel(false);
                                t58Var2.setTextOffset(-cn.M(20.0f));
                                linearLayout.addView(t58Var2, eff.l(0.5f, 0, v28.s4));
                                t58Var2.setFormatter(new pd9(ud9Var, (byte) 2));
                                t58Var2.setOnValueChangedListener(pd9Var);
                                t58Var.setValue(0);
                                t58Var2.setValue(6);
                                rd9Var.addView(frameLayout3, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                sd9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                sd9Var.setGravity(17);
                                f8c.X(sd9Var, d7c.Bi, null);
                                sd9Var.setTextSize(1, 14.0f);
                                sd9Var.setMaxLines(2);
                                sd9Var.setTypeface(cn.o());
                                sd9Var.setBackgroundDrawable(v6c.f(d7c.xi, 4.0f));
                                frameLayout3.addView(sd9Var, eff.c(48.0f, -1));
                                sd9Var.setOnClickListener(new t59(ud9Var, v44Var, (byte) 2));
                                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                textView3.setGravity(17);
                                f8c.X(textView3, d7c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, eff.c(48.0f, -1));
                                qd9Var.addView(rd9Var, eff.e(-1, -2, 51));
                                bq6Var.R = ud9Var;
                                ((FrameLayout) bq6Var.fragmentView).addView(ud9Var, eff.c(-1.0f, -1));
                                ud9 ud9Var2 = bq6Var.R;
                                ud9Var2.r = false;
                                AnimatorSet animatorSet = ud9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    ud9Var2.s = null;
                                }
                                qd9 qd9Var2 = ud9Var2.w;
                                Point point = cn.q;
                                qd9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ud9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!ud9Var2.r) {
                                    qd9Var2.setVisibility(0);
                                    if (ud9Var2.x) {
                                        ud9Var2.setLayerType(2, null);
                                    }
                                    qd9Var2.setTranslationY(qd9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ud9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(qd9Var2, (Property<qd9, Float>) View.TRANSLATION_Y, 0.0f));
                                    ud9Var2.s.setDuration(400L);
                                    ud9Var2.s.setStartDelay(20L);
                                    ud9Var2.s.setInterpolator(ud9Var2.J);
                                    ud9Var2.s.addListener(new td9(ud9Var2, b9));
                                    v28.e().k(101, 512);
                                    ud9Var2.s.start();
                                }
                                ud9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            bq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = bq6Var.Q0;
                        Activity parentActivity2 = bq6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (bq6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bq6Var.getParentActivity());
                                int i5 = d7c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, bq6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, bq6Var.getResourceProvider());
                                SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746869, null));
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = W2;
                                alertDialog$Builder.g(uo6.M0(2131746865, null), new jp6(bq6Var, b7));
                                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                bq6Var.showDialog(efVar);
                                break;
                            }
                        } else if (bq6Var.n0() || b11 == 3) {
                            if ((bq6Var.M0 != null && b11 != 3) || bq6Var.K0 != null) {
                                if (bq6Var.C0 != null && (pc5Var = bq6Var.I) != null) {
                                    pc5Var.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude()), bq6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (bq6Var.C0 != null && bq6Var.I != null) {
                                ImageView imageView4 = bq6Var.a;
                                int i6 = d7c.ej;
                                f8c.s(imageView4, i6, bq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                bq6Var.a.setTag(Integer.valueOf(i6));
                                bq6Var.T.L(null);
                                bq6Var.N0 = false;
                                bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude())));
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
        f8c.s(this.c, d7c.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(uo6.M0(2131754842, null));
        this.a0.addView(this.c, eff.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
            public final /* synthetic */ bq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pc5 pc5Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                bq6 bq6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        bq6Var.t0 = -1L;
                        bq6Var.N0 = true;
                        if (bq6Var.t0()) {
                            bq6Var.u0 = true;
                            bq6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (bq6Var.getParentActivity() != null && bq6Var.C0 != null && bq6Var.n0() && bq6Var.I != null) {
                            ss5 ss5Var = bq6Var.s;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            cq7.g1().edit().putInt("proximityhint", 3).commit();
                            oq6 h = bq6Var.getLocationController().h(bq6Var.p0);
                            if (bq6Var.y) {
                                bq6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                bq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                yi4 yi4Var = bq6Var.O;
                                if (yi4Var != null) {
                                    yi4Var.z();
                                    bq6Var.O = null;
                                }
                                bq6Var.y = true;
                                bq6Var.z0().k(0L, 25, 0, null, new kp6(bq6Var, b8), new mc6(bq6Var, h, (byte) 24));
                                break;
                            } else {
                                yi4 yi4Var2 = bq6Var.O;
                                byte b10 = 6;
                                if (yi4Var2 == null) {
                                    bq6Var.o0(500);
                                } else {
                                    lm2 lm2Var = (lm2) yi4Var2.b;
                                    lm2Var.getClass();
                                    try {
                                        tdf tdfVar = (tdf) lm2Var.a;
                                        Parcel Q = tdfVar.Q(tdfVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        bq6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        pod.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = im3.D(bq6Var.p0) ? bq6Var.getMessagesController().b2(Long.valueOf(bq6Var.p0)) : null;
                                Activity parentActivity = bq6Var.getParentActivity();
                                jp6 jp6Var = new jp6(bq6Var, b10);
                                v44 v44Var = new v44(bq6Var, b22, (byte) 23);
                                kp6 kp6Var = new kp6(bq6Var, b7);
                                ud9 ud9Var = new ud9(parentActivity);
                                ud9Var.a = null;
                                ud9Var.d = -1;
                                ud9Var.e = false;
                                ud9Var.f = false;
                                ud9Var.h = null;
                                ud9Var.n = new Rect();
                                ud9Var.x = true;
                                ud9Var.J = k93.h;
                                ud9Var.setWillNotDraw(false);
                                ud9Var.U = kp6Var;
                                ud9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                f8c.x(ud9Var, mutate, d7c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                ud9Var.y = i42;
                                qd9 qd9Var = new qd9(ud9Var.getContext());
                                ud9Var.w = qd9Var;
                                qd9Var.setBackgroundDrawable(mutate);
                                qd9Var.setPadding(i42, (cn.M(8.0f) + rect.top) - 1, i42, 0);
                                qd9Var.setVisibility(4);
                                ud9Var.addView(qd9Var, 0, eff.e(-1, -2, 80));
                                uo6.l();
                                ud9Var.S = uo6.g0.booleanValue();
                                ud9Var.Q = b22;
                                ud9Var.M = jp6Var;
                                t58 t58Var = new t58(parentActivity, null);
                                ud9Var.K = t58Var;
                                t58Var.setTextOffset(cn.M(10.0f));
                                t58Var.setItemCount(5);
                                t58 t58Var2 = new t58(parentActivity, null);
                                ud9Var.L = t58Var2;
                                t58Var2.setItemCount(5);
                                t58Var2.setTextOffset(-cn.M(10.0f));
                                rd9 rd9Var = new rd9(ud9Var, parentActivity);
                                ud9Var.T = rd9Var;
                                rd9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                rd9Var.addView(frameLayout2, eff.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(uo6.M0(2131748395, null));
                                pl4.w(textView22, d7c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new v72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                rd9Var.addView(linearLayout, eff.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                ud9Var.O = textView3;
                                sd9 sd9Var = new sd9(parentActivity);
                                ud9Var.N = sd9Var;
                                linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                                t58Var.setFormatter(new pd9(ud9Var, (byte) 0));
                                t58Var.setMinValue(0);
                                t58Var.setMaxValue(10);
                                t58Var.setWrapSelectorWheel(false);
                                t58Var.setTextOffset(cn.M(20.0f));
                                pd9 pd9Var = new pd9(ud9Var, (byte) 1);
                                t58Var.setOnValueChangedListener(pd9Var);
                                t58Var2.setMinValue(0);
                                t58Var2.setMaxValue(10);
                                t58Var2.setWrapSelectorWheel(false);
                                t58Var2.setTextOffset(-cn.M(20.0f));
                                linearLayout.addView(t58Var2, eff.l(0.5f, 0, v28.s4));
                                t58Var2.setFormatter(new pd9(ud9Var, (byte) 2));
                                t58Var2.setOnValueChangedListener(pd9Var);
                                t58Var.setValue(0);
                                t58Var2.setValue(6);
                                rd9Var.addView(frameLayout3, eff.t(-1, 48, 83, 16, 15, 16, 16));
                                sd9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                sd9Var.setGravity(17);
                                f8c.X(sd9Var, d7c.Bi, null);
                                sd9Var.setTextSize(1, 14.0f);
                                sd9Var.setMaxLines(2);
                                sd9Var.setTypeface(cn.o());
                                sd9Var.setBackgroundDrawable(v6c.f(d7c.xi, 4.0f));
                                frameLayout3.addView(sd9Var, eff.c(48.0f, -1));
                                sd9Var.setOnClickListener(new t59(ud9Var, v44Var, (byte) 2));
                                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                textView3.setGravity(17);
                                f8c.X(textView3, d7c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, eff.c(48.0f, -1));
                                qd9Var.addView(rd9Var, eff.e(-1, -2, 51));
                                bq6Var.R = ud9Var;
                                ((FrameLayout) bq6Var.fragmentView).addView(ud9Var, eff.c(-1.0f, -1));
                                ud9 ud9Var2 = bq6Var.R;
                                ud9Var2.r = false;
                                AnimatorSet animatorSet = ud9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    ud9Var2.s = null;
                                }
                                qd9 qd9Var2 = ud9Var2.w;
                                Point point = cn.q;
                                qd9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (ud9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!ud9Var2.r) {
                                    qd9Var2.setVisibility(0);
                                    if (ud9Var2.x) {
                                        ud9Var2.setLayerType(2, null);
                                    }
                                    qd9Var2.setTranslationY(qd9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ud9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(qd9Var2, (Property<qd9, Float>) View.TRANSLATION_Y, 0.0f));
                                    ud9Var2.s.setDuration(400L);
                                    ud9Var2.s.setStartDelay(20L);
                                    ud9Var2.s.setInterpolator(ud9Var2.J);
                                    ud9Var2.s.addListener(new td9(ud9Var2, b9));
                                    v28.e().k(101, 512);
                                    ud9Var2.s.start();
                                }
                                ud9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            bq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = bq6Var.Q0;
                        Activity parentActivity2 = bq6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (bq6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bq6Var.getParentActivity());
                                int i5 = d7c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, bq6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, bq6Var.getResourceProvider());
                                SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746869, null));
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = W2;
                                alertDialog$Builder.g(uo6.M0(2131746865, null), new jp6(bq6Var, b7));
                                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                bq6Var.showDialog(efVar);
                                break;
                            }
                        } else if (bq6Var.n0() || b11 == 3) {
                            if ((bq6Var.M0 != null && b11 != 3) || bq6Var.K0 != null) {
                                if (bq6Var.C0 != null && (pc5Var = bq6Var.I) != null) {
                                    pc5Var.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude()), bq6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (bq6Var.C0 != null && bq6Var.I != null) {
                                ImageView imageView42 = bq6Var.a;
                                int i6 = d7c.ej;
                                f8c.s(imageView42, i6, bq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                bq6Var.a.setTag(Integer.valueOf(i6));
                                bq6Var.T.L(null);
                                bq6Var.N0 = false;
                                bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat O0 = im3.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        qh7 qh7Var4 = this.M0;
        if (qh7Var4 != null && qh7Var4.O3()) {
            qh7 qh7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = qh7Var5.k;
            if (message2.date + qh7.r1(message2).period > currentTime && (!fh2.T(O0) || O0.megagroup)) {
                oq6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (im3.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ss5 ss5Var = new ss5(context, 1);
                this.s = ss5Var;
                ss5Var.setLayerType(i, null);
                ss5 ss5Var2 = this.s;
                ss5Var2.d = 4000L;
                ss5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, cn.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, eff.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, cn.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                zp6Var.addView(this.e, eff.c(-1.0f, -1));
                this.e.setOnTouchListener(new v72((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                f8c.s(this.f, d7c.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, eff.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = d7c.R5;
                f8c.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(cn.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(uo6.M0(2131747748, null));
                TextView l = hd9.l(this.e, this.h, eff.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                f8c.X(l, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
                this.e.addView(this.n, eff.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new ew((byte) 26, context, (Object) this);
                ho0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                mo0 mo0Var = new mo0(getResourceProvider());
                mo0Var.e = new a00((byte) 23);
                mo0Var.f(-1, 553648127);
                mo0Var.e(0, 0);
                mo0Var.d(372454195, 0);
                float O = cn.O(8.0f);
                float f = -cn.O(0.6666667f);
                mo0Var.n = O;
                mo0Var.r = f;
                mo0Var.f = cn.O(0.55f);
                mo0Var.h = 0.0f;
                c2.q(mo0Var);
                c2.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
                c2.r(cn.M(12.0f));
                this.c0 = c2;
                ew ewVar = this.U;
                rp6 rp6Var2 = new rp6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = rp6Var2;
                ewVar.setAdapter(rp6Var2);
                ew ewVar2 = this.U;
                bi6 bi6Var = new bi6(1, false);
                this.Y = bi6Var;
                ewVar2.setLayoutManager(bi6Var);
                if (this.W0 == null) {
                    this.V0 = new rh5(context, this.resourceProvider);
                    up6 up6Var = new up6(this, context, new s0b(this), this, new tp6(this), getResourceProvider());
                    this.U0 = up6Var;
                    f8c.h(i3, getResourceProvider(), up6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, eff.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    rh3 rh3Var = new rh3();
                    rh3Var.m = false;
                    rh3Var.C = false;
                    rh3Var.o(k93.h);
                    rh3Var.n(350L);
                    this.U.setItemAnimator(rh3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                zp6Var.addView(this.U, eff.e(i2, i2, 51));
                qh7Var = this.M0;
                if (qh7Var != null && (message = qh7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    rp6 rp6Var3 = this.T;
                    rp6Var3.L = this.M0.k.media.address;
                    rp6Var3.Q();
                }
                this.U.setOnScrollListener(new op6(this, b2));
                ((rh3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new v44(this, context, (byte) 21));
                this.U.setOnItemClickListener(new in9(this) { // from class: ip6
                    public final /* synthetic */ bq6 b;

                    {
                        this.b = this;
                    }

                    @Override // in9
                    public final void d(int i6, View view) {
                        qh7 qh7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        bq6 bq6Var = this.b;
                        switch (b6) {
                            case 0:
                                bq6Var.t0 = -1L;
                                byte b7 = bq6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (qh7Var6 = bq6Var.M0) != null && (!qh7Var6.O3() || b7 == 6)) {
                                            pc5 pc5Var = bq6Var.I;
                                            if (pc5Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                                                pc5Var.b(((jxe) j).newCameraUpdateLatLngZoom(new hw5(geoPoint.lat, geoPoint._long), bq6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (bq6Var.P0 != null && bq6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = cn.c0(bq6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = cn.c0(bq6Var.D0.getLongitude());
                                                bq6Var.P0.b(tL_messageMediaGeo, bq6Var.Q0, true, 0, 0L);
                                                bq6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !bq6Var.getLocationController().i(bq6Var.p0) || bq6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !bq6Var.getLocationController().i(bq6Var.p0) || bq6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = bq6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof wp6) {
                                                            wp6 wp6Var = (wp6) I;
                                                            bq6Var.t0 = wp6Var.a;
                                                            if (bq6Var.u0) {
                                                                bq6Var.u0 = false;
                                                                bq6Var.Z0();
                                                            }
                                                            bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wp6Var.e.a(), bq6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        bq6Var.P0.b((TLRPC.TL_messageMediaVenue) I, bq6Var.Q0, true, 0, 0L);
                                                        bq6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!bq6Var.getLocationController().i(bq6Var.p0)) {
                                                    bq6Var.K0(false);
                                                    break;
                                                } else {
                                                    bq6Var.getLocationController().k(bq6Var.p0);
                                                    bq6Var.T.f();
                                                    bq6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                bq6Var.K0(bq6Var.getLocationController().h(bq6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            bq6Var.getLocationController().k(bq6Var.p0);
                                            bq6Var.T.f();
                                            bq6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        pc5 pc5Var2 = bq6Var.I;
                                        if (pc5Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = bq6Var.K0.geo_point;
                                            pc5Var2.b(((jxe) j2).newCameraUpdateLatLngZoom(new hw5(geoPoint2.lat, geoPoint2._long), bq6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) bq6Var.T.I(i6)) != null) {
                                    if (bq6Var.p0 != 0) {
                                        ef[] efVarArr = {new ef(3, null, bq6Var.getParentActivity())};
                                        TLMethod_channels_editLocation tLMethod_channels_editLocation = new TLMethod_channels_editLocation();
                                        tLMethod_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tLMethod_channels_editLocation.channel = bq6Var.getMessagesController().j1(-bq6Var.p0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tLMethod_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        efVarArr[0].setOnCancelListener(new bw0(bq6Var, bq6Var.getConnectionsManager().sendRequest(tLMethod_channels_editLocation, new vi5(bq6Var, efVarArr, tL_messageMediaVenue, b9)), b8));
                                        bq6Var.showDialog(efVarArr[0]);
                                        break;
                                    } else {
                                        bq6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        bq6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                bq6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                zp6Var.addView(this.S, zp6Var.indexOfChild(this.U), eff.e(i2, i2, 51));
                ew5 onCreateMapView = ((jxe) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((xfa) ((pq2) onCreateMapView).b).setAlpha(0.0f);
                ew5 ew5Var = this.K;
                pq2 pq2Var = (pq2) ew5Var;
                pq2Var.c = new jp6(this, b);
                pq2Var.d = new jp6(this, b2);
                pq2Var.e = new kp6(this, (byte) 7);
                new Thread(new lp6(this, ew5Var, b2)).start();
                qh7Var2 = this.M0;
                if (qh7Var2 != null) {
                    if (this.K0 == null) {
                        if (O0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, eff.e(62, 76, 49));
                            yg0 yg0Var = new yg0(context);
                            yg0Var.setRoundRadius(cn.M(26.0f));
                            yg0Var.g(O0, new le0(O0));
                            frameLayout2.addView(yg0Var, eff.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l2 = pl4.l(context, R.drawable.map_pin2);
                            this.S.addView(l2, eff.e(28, 48, 49));
                            this.X = l2;
                        }
                        un9 un9Var = new un9(context, null);
                        this.V = un9Var;
                        byte b6 = 8;
                        un9Var.setVisibility(8);
                        this.V.setLayoutManager(new bi6(1, false));
                        c82 c82Var2 = new c82(this, context, getResourceProvider(), b5 == 8);
                        this.W = c82Var2;
                        c82Var2.n = new jp6(this, b6);
                        zp6Var.addView(this.V, eff.e(i2, i2, 51));
                        this.V.setOnScrollListener(new op6(this, b));
                        this.V.setOnItemClickListener(new in9(this) { // from class: ip6
                            public final /* synthetic */ bq6 b;

                            {
                                this.b = this;
                            }

                            @Override // in9
                            public final void d(int i6, View view) {
                                qh7 qh7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                bq6 bq6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        bq6Var.t0 = -1L;
                                        byte b7 = bq6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (qh7Var6 = bq6Var.M0) != null && (!qh7Var6.O3() || b7 == 6)) {
                                                    pc5 pc5Var = bq6Var.I;
                                                    if (pc5Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                                                        pc5Var.b(((jxe) j).newCameraUpdateLatLngZoom(new hw5(geoPoint.lat, geoPoint._long), bq6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (bq6Var.P0 != null && bq6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = cn.c0(bq6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = cn.c0(bq6Var.D0.getLongitude());
                                                        bq6Var.P0.b(tL_messageMediaGeo, bq6Var.Q0, true, 0, 0L);
                                                        bq6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !bq6Var.getLocationController().i(bq6Var.p0) || bq6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !bq6Var.getLocationController().i(bq6Var.p0) || bq6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = bq6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof wp6) {
                                                                    wp6 wp6Var = (wp6) I;
                                                                    bq6Var.t0 = wp6Var.a;
                                                                    if (bq6Var.u0) {
                                                                        bq6Var.u0 = false;
                                                                        bq6Var.Z0();
                                                                    }
                                                                    bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wp6Var.e.a(), bq6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                bq6Var.P0.b((TLRPC.TL_messageMediaVenue) I, bq6Var.Q0, true, 0, 0L);
                                                                bq6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!bq6Var.getLocationController().i(bq6Var.p0)) {
                                                            bq6Var.K0(false);
                                                            break;
                                                        } else {
                                                            bq6Var.getLocationController().k(bq6Var.p0);
                                                            bq6Var.T.f();
                                                            bq6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        bq6Var.K0(bq6Var.getLocationController().h(bq6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    bq6Var.getLocationController().k(bq6Var.p0);
                                                    bq6Var.T.f();
                                                    bq6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                pc5 pc5Var2 = bq6Var.I;
                                                if (pc5Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = bq6Var.K0.geo_point;
                                                    pc5Var2.b(((jxe) j2).newCameraUpdateLatLngZoom(new hw5(geoPoint2.lat, geoPoint2._long), bq6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) bq6Var.T.I(i6)) != null) {
                                            if (bq6Var.p0 != 0) {
                                                ef[] efVarArr = {new ef(3, null, bq6Var.getParentActivity())};
                                                TLMethod_channels_editLocation tLMethod_channels_editLocation = new TLMethod_channels_editLocation();
                                                tLMethod_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tLMethod_channels_editLocation.channel = bq6Var.getMessagesController().j1(-bq6Var.p0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tLMethod_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                efVarArr[0].setOnCancelListener(new bw0(bq6Var, bq6Var.getConnectionsManager().sendRequest(tLMethod_channels_editLocation, new vi5(bq6Var, efVarArr, tL_messageMediaVenue, b9)), b8));
                                                bq6Var.showDialog(efVarArr[0]);
                                                break;
                                            } else {
                                                bq6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                bq6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        bq6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        qh7 qh7Var6 = this.M0;
                        if (qh7Var6 != null && b5 == 6) {
                            rp6 rp6Var4 = this.T;
                            rp6Var4.R = qh7Var6;
                            rp6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(cn.M(10.0f));
                            undoViewArr[i6].setTranslationZ(cn.M(5.0f));
                            FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = cn.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = d7c.dj;
                            f8c.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        zi0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        zp6Var.addView(this.navigationBarFadeView, eff.e(i2, 0, 80));
                        baseSimpleGlass.k(zp6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new ud0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        un9 un9Var2 = this.V;
                        if (un9Var2 != null) {
                            this.glassEngine.b(un9Var2);
                        }
                        if (baseSimpleGlass.h != null && xwa.f()) {
                            this.h0 = new ux6(new kp6(this, (byte) 2));
                        }
                        k0();
                        W0();
                        return this.fragmentView;
                    }
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        ss5 ss5Var3 = new ss5(context, 1);
        this.s = ss5Var3;
        ss5Var3.setLayerType(i, null);
        ss5 ss5Var22 = this.s;
        ss5Var22.d = 4000L;
        ss5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, cn.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, eff.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, cn.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        zp6Var.addView(this.e, eff.c(-1.0f, -1));
        this.e.setOnTouchListener(new v72((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        f8c.s(this.f, d7c.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, eff.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = d7c.R5;
        f8c.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(cn.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(uo6.M0(2131747748, null));
        TextView l3 = hd9.l(this.e, this.h, eff.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l3;
        f8c.X(l3, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        this.e.addView(this.n, eff.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new ew((byte) 26, context, (Object) this);
        ho0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        mo0 mo0Var2 = new mo0(getResourceProvider());
        mo0Var2.e = new a00((byte) 23);
        mo0Var2.f(-1, 553648127);
        mo0Var2.e(0, 0);
        mo0Var2.d(372454195, 0);
        float O2 = cn.O(8.0f);
        float f2 = -cn.O(0.6666667f);
        mo0Var2.n = O2;
        mo0Var2.r = f2;
        mo0Var2.f = cn.O(0.55f);
        mo0Var2.h = 0.0f;
        c22.q(mo0Var2);
        c22.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        c22.r(cn.M(12.0f));
        this.c0 = c22;
        ew ewVar3 = this.U;
        rp6 rp6Var22 = new rp6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = rp6Var22;
        ewVar3.setAdapter(rp6Var22);
        ew ewVar22 = this.U;
        bi6 bi6Var2 = new bi6(1, false);
        this.Y = bi6Var2;
        ewVar22.setLayoutManager(bi6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        zp6Var.addView(this.U, eff.e(i2, i2, 51));
        qh7Var = this.M0;
        if (qh7Var != null) {
            rp6 rp6Var32 = this.T;
            rp6Var32.L = this.M0.k.media.address;
            rp6Var32.Q();
        }
        this.U.setOnScrollListener(new op6(this, b2));
        ((rh3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new v44(this, context, (byte) 21));
        this.U.setOnItemClickListener(new in9(this) { // from class: ip6
            public final /* synthetic */ bq6 b;

            {
                this.b = this;
            }

            @Override // in9
            public final void d(int i62, View view2) {
                qh7 qh7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                bq6 bq6Var = this.b;
                switch (b62) {
                    case 0:
                        bq6Var.t0 = -1L;
                        byte b7 = bq6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (qh7Var62 = bq6Var.M0) != null && (!qh7Var62.O3() || b7 == 6)) {
                                    pc5 pc5Var = bq6Var.I;
                                    if (pc5Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                                        pc5Var.b(((jxe) j).newCameraUpdateLatLngZoom(new hw5(geoPoint.lat, geoPoint._long), bq6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (bq6Var.P0 != null && bq6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = cn.c0(bq6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = cn.c0(bq6Var.D0.getLongitude());
                                        bq6Var.P0.b(tL_messageMediaGeo, bq6Var.Q0, true, 0, 0L);
                                        bq6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !bq6Var.getLocationController().i(bq6Var.p0) || bq6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !bq6Var.getLocationController().i(bq6Var.p0) || bq6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = bq6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof wp6) {
                                                    wp6 wp6Var = (wp6) I;
                                                    bq6Var.t0 = wp6Var.a;
                                                    if (bq6Var.u0) {
                                                        bq6Var.u0 = false;
                                                        bq6Var.Z0();
                                                    }
                                                    bq6Var.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wp6Var.e.a(), bq6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                bq6Var.P0.b((TLRPC.TL_messageMediaVenue) I, bq6Var.Q0, true, 0, 0L);
                                                bq6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!bq6Var.getLocationController().i(bq6Var.p0)) {
                                            bq6Var.K0(false);
                                            break;
                                        } else {
                                            bq6Var.getLocationController().k(bq6Var.p0);
                                            bq6Var.T.f();
                                            bq6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        bq6Var.K0(bq6Var.getLocationController().h(bq6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    bq6Var.getLocationController().k(bq6Var.p0);
                                    bq6Var.T.f();
                                    bq6Var.finishFragment();
                                    break;
                                }
                            } else {
                                pc5 pc5Var2 = bq6Var.I;
                                if (pc5Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = bq6Var.K0.geo_point;
                                    pc5Var2.b(((jxe) j2).newCameraUpdateLatLngZoom(new hw5(geoPoint2.lat, geoPoint2._long), bq6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) bq6Var.T.I(i62)) != null) {
                            if (bq6Var.p0 != 0) {
                                ef[] efVarArr = {new ef(3, null, bq6Var.getParentActivity())};
                                TLMethod_channels_editLocation tLMethod_channels_editLocation = new TLMethod_channels_editLocation();
                                tLMethod_channels_editLocation.address = tL_messageMediaVenue.address;
                                tLMethod_channels_editLocation.channel = bq6Var.getMessagesController().j1(-bq6Var.p0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tLMethod_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                efVarArr[0].setOnCancelListener(new bw0(bq6Var, bq6Var.getConnectionsManager().sendRequest(tLMethod_channels_editLocation, new vi5(bq6Var, efVarArr, tL_messageMediaVenue, b9)), b8));
                                bq6Var.showDialog(efVarArr[0]);
                                break;
                            } else {
                                bq6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                bq6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        bq6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        zp6Var.addView(this.S, zp6Var.indexOfChild(this.U), eff.e(i2, i2, 51));
        ew5 onCreateMapView2 = ((jxe) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((xfa) ((pq2) onCreateMapView2).b).setAlpha(0.0f);
        ew5 ew5Var2 = this.K;
        pq2 pq2Var2 = (pq2) ew5Var2;
        pq2Var2.c = new jp6(this, b);
        pq2Var2.d = new jp6(this, b2);
        pq2Var2.e = new kp6(this, (byte) 7);
        new Thread(new lp6(this, ew5Var2, b2)).start();
        qh7Var2 = this.M0;
        if (qh7Var2 != null) {
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rp6 rp6Var;
        rp6 rp6Var2;
        if (i == v28.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == v28.E4) {
            this.n0 = false;
            rp6 rp6Var3 = this.T;
            if (rp6Var3 != null) {
                rp6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == v28.F4) {
            this.n0 = true;
            rp6 rp6Var4 = this.T;
            if (rp6Var4 != null) {
                rp6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == v28.M4) {
            rp6 rp6Var5 = this.T;
            if (rp6Var5 != null) {
                rp6Var5.f();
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
                qh7 qh7Var = (qh7) arrayList.get(i3);
                boolean O3 = qh7Var.O3();
                TLRPC.Message message = qh7Var.k;
                if (O3) {
                    j0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && im3.D(qh7.E0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    yi4 yi4Var = this.O;
                    if (yi4Var != null) {
                        yi4Var.z();
                        this.O = null;
                    }
                }
            }
            if (!z || (rp6Var2 = this.T) == null) {
                return;
            }
            rp6Var2.N(this.r0);
            return;
        }
        if (i == v28.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                qh7 qh7Var2 = (qh7) arrayList2.get(i4);
                if (qh7Var2.O3()) {
                    TLRPC.Message message2 = qh7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    wp6 wp6Var = (wp6) this.s0.f(peer != null ? qh7.F1(peer) : qh7.E0(message2));
                    if (wp6Var != null) {
                        oq6 h = getLocationController().h(longValue);
                        if (h == null || h.b != qh7Var2.i1()) {
                            TLRPC.Message message3 = qh7Var2.k;
                            wp6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            hw5 hw5Var = new hw5(geoPoint.lat, geoPoint._long);
                            wp6Var.e.b(hw5Var);
                            if (this.t0 == wp6Var.a) {
                                this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wp6Var.e.a()));
                            }
                            oc5 oc5Var = wp6Var.f;
                            if (oc5Var != null) {
                                oc5Var.a();
                                wp6Var.f.b(hw5Var);
                                int i5 = qh7Var2.k.media.heading;
                                if (i5 != 0) {
                                    wp6Var.f.c(i5);
                                    if (!wp6Var.g) {
                                        wp6Var.f.a.a(kge.b(R.drawable.map_pin_cone2));
                                        wp6Var.g = true;
                                    }
                                } else if (wp6Var.g) {
                                    wp6Var.f.c(0.0f);
                                    wp6Var.f.a.a(kge.b(R.drawable.map_pin_circle));
                                    wp6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (rp6Var = this.T) != null) {
                rp6Var.f();
                ud9 ud9Var = this.R;
                if (ud9Var != null) {
                    ud9Var.c(true);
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
            arrayList.add(new h8c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.oj));
            i++;
        }
        arrayList.add(new h8c(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        c4b c4bVar = this.r;
        arrayList.add(new h8c(c4bVar != null ? c4bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.bj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.cj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.hj));
        arrayList.add(new h8c(this.U, 393216, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Wi));
        arrayList.add(new h8c(this.U, 393216, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Zi));
        arrayList.add(new h8c(this.U, 393248, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Vi));
        arrayList.add(new h8c(this.U, 393248, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Yi));
        arrayList.add(new h8c(this.U, 196608, new Class[]{qq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mr2.h(getThemedColor(d7c.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final wp6 j0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = qh7.F1(message.from_id);
        jv6 jv6Var = this.s0;
        wp6 wp6Var = (wp6) jv6Var.f(F1);
        if (wp6Var == null) {
            wp6Var = new wp6();
            wp6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                wp6Var.c = getMessagesController().b2(Long.valueOf(wp6Var.b.from_id.user_id));
                wp6Var.a = wp6Var.b.from_id.user_id;
            } else {
                long E0 = qh7.E0(message);
                if (im3.D(E0)) {
                    wp6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    wp6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                wp6Var.a = E0;
            }
            P0(wp6Var);
            try {
                mo4 mo4Var = (mo4) ((jxe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                oy6 oy6Var = (oy6) mo4Var.b;
                oy6 oy6Var2 = (oy6) mo4Var.b;
                oy6Var.a = new LatLng(d, d2);
                Bitmap p0 = p0(wp6Var);
                if (p0 != null) {
                    oy6Var2.d = kge.a(p0);
                    oy6Var2.e = 0.5f;
                    oy6Var2.f = 0.8010882f;
                    wp6Var.e = this.I.a(mo4Var);
                    if (!lvc.D(wp6Var.c)) {
                        mo4 mo4Var2 = (mo4) ((jxe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((oy6) mo4Var2.b).a = new LatLng(d, d2);
                        oy6 oy6Var3 = (oy6) mo4Var2.b;
                        oy6Var3.r = true;
                        oy6Var3.e = 0.5f;
                        oy6Var3.f = 0.5f;
                        oc5 a = this.I.a(mo4Var2);
                        wp6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            wp6Var.f.a.a(kge.b(R.drawable.map_pin_cone2));
                            wp6Var.g = true;
                        } else {
                            a.c(0.0f);
                            wp6Var.f.a.a(kge.b(R.drawable.map_pin_circle));
                            wp6Var.g = false;
                        }
                    }
                    this.r0.add(wp6Var);
                    jv6Var.k(wp6Var.a, wp6Var);
                    oq6 h = getLocationController().h(this.p0);
                    if (wp6Var.a == getUserConfig().e() && h != null && wp6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        ny6 ny6Var = wp6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        ny6Var.getClass();
                        try {
                            u8g u8gVar = (u8g) ny6Var.a;
                            Parcel R = u8gVar.R();
                            a8e.b(R, latLng);
                            u8gVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new qu2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        } else {
            wp6Var.b = message;
            ny6 ny6Var2 = wp6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            ny6Var2.getClass();
            try {
                u8g u8gVar2 = (u8g) ny6Var2.a;
                Parcel R2 = u8gVar2.R();
                a8e.b(R2, latLng2);
                u8gVar2.V(R2, 3);
                if (this.t0 == wp6Var.a) {
                    this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wp6Var.e.a()));
                }
            } catch (RemoteException e3) {
                pod.k(e3);
                return null;
            }
        }
        ud9 ud9Var = this.R;
        if (ud9Var != null) {
            ud9Var.c(true);
        }
        Z0();
        return wp6Var;
    }

    public final void k0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        x26 x26Var = this.mSystemInsets;
        int i = x26Var.b;
        int i2 = x26Var.d;
        FrameLayout frameLayout = this.a0;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = zi0.h(i) - cn.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.a0.requestLayout();
            }
        }
        this.U.setClipToPadding(false);
        this.U.setPadding(0, 0, 0, i2);
        un9 un9Var = this.V;
        if (un9Var != null) {
            un9Var.setClipToPadding(false);
            zi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            v0(false);
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = d7c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        un9 un9Var = this.V;
        if (un9Var != null && un9Var.getVisibility() == 0) {
            un9 un9Var2 = this.V;
            un0.a(un9Var2, canvas, rectF, un9Var2, viewGroup);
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
            ew5 ew5Var = this.K;
            xfa xfaVar = ew5Var != null ? (xfa) ((pq2) ew5Var).b : null;
            if (xfaVar != null && xfaVar.getParent() == this.S && xfaVar.getVisibility() == 0 && xfaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && r4d.c(this.g0, this.S, rectF2)) {
                    if (xfaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (xfaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(xfaVar.getX(), xfaVar.getY(), xfaVar.getX() + xfaVar.getWidth(), xfaVar.getY() + xfaVar.getHeight());
                    this.h0.a(canvas, rectF2, xfaVar.getAlpha());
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
            int M = cn.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(v28.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ew ewVar = this.U;
            un0.a(ewVar, canvas2, rectF, ewVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        ho0 ho0Var = this.c0;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        ew ewVar = this.U;
        if (ewVar != null) {
            ewVar.invalidate();
        }
        if (this.I != null) {
            int i = cn.B(getThemedColor(d7c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((jxe) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    yi4 yi4Var = this.O;
                    if (yi4Var != null) {
                        yi4Var.F(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                yi4 yi4Var2 = this.O;
                if (yi4Var2 != null) {
                    yi4Var2.F(-16777216);
                    this.O.A(TLObject.FLAG_29);
                }
            }
            L0();
        }
    }

    public final boolean n0() {
        if (q0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = d7c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = uo6.M0(2131749189, null);
                    alertDialog$Builder.j(uo6.M0(2131751729, null), new jp6(this, (byte) 5));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        mnf tdfVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<lw5> asList = Arrays.asList(new kw5(), new jw5());
        aw5 onCreateCircleOptions = ((jxe) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        nm2 nm2Var = (nm2) ((ci3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        nm2Var.getClass();
        nm2Var.a = latLng;
        double d = i;
        nm2 nm2Var2 = (nm2) ((ci3) onCreateCircleOptions).a;
        nm2Var2.b = d;
        if (A0()) {
            nm2Var2.d = -1771658281;
            nm2Var2.e = 476488663;
        } else {
            nm2Var2.d = -1774024971;
            nm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (lw5 lw5Var : asList) {
            if (lw5Var instanceof kw5) {
                arrayList.add(new bb3(20.0f, (byte) 1));
            } else if (lw5Var instanceof jw5) {
                arrayList.add(new bb3(20.0f, (byte) 0));
            }
        }
        nm2Var2.r = arrayList;
        nm2Var2.c = 2.0f;
        pc5 pc5Var = this.I;
        at4 at4Var = pc5Var.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel R = hxeVar.R();
            a8e.b(R, nm2Var2);
            Parcel Q = hxeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = djf.b;
            byte b = 6;
            if (readStrongBinder == null) {
                tdfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                tdfVar = queryLocalInterface instanceof mnf ? (mnf) queryLocalInterface : new tdf(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            lm2 lm2Var = new lm2(tdfVar);
            yi4 yi4Var = new yi4(pc5Var, lm2Var, z, b);
            pc5Var.c.put(lm2Var, yi4Var);
            this.O = yi4Var;
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ud9 ud9Var = this.R;
        if (ud9Var == null) {
            ew5 ew5Var = this.K;
            if (ew5Var == null || ((GLSurfaceView) ((pq2) ew5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            ud9Var.a();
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
        getNotificationCenter().b(this, v28.s);
        v28.e().b(this, v28.E4);
        v28.e().b(this, v28.F4);
        v28.e().b(this, v28.M4);
        qh7 qh7Var = this.M0;
        if (qh7Var != null && qh7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, v28.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ux6 ux6Var = this.h0;
        if (ux6Var != null) {
            ux6Var.i = true;
            ux6Var.g = false;
            ux6Var.f();
            ux6Var.d = null;
            ux6Var.e = null;
            ux6Var.f = null;
        }
        v28.e().n(this, v28.E4);
        v28.e().n(this, v28.F4);
        v28.e().n(this, v28.M4);
        getNotificationCenter().n(this, v28.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v28.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((z63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            ew5 ew5Var = this.K;
            if (ew5Var != null) {
                ((pq2) ew5Var).y();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        rp6 rp6Var = this.T;
        if (rp6Var != null) {
            rp6Var.F();
        }
        c82 c82Var = this.W;
        if (c82Var != null) {
            c82Var.F();
        }
        kp6 kp6Var = this.T0;
        if (kp6Var != null) {
            cn.r(kp6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wp6 wp6Var = (wp6) arrayList.get(i);
            ImageReceiver imageReceiver = wp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                wp6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        xg8 xg8Var;
        super.onLowMemory();
        ew5 ew5Var = this.K;
        if (ew5Var == null || !this.A0 || (xg8Var = (xg8) ((ov2) ((xfa) ((pq2) ew5Var).b).b).a) == null) {
            return;
        }
        try {
            onf onfVar = (onf) xg8Var.c;
            onfVar.V(onfVar.R(), 6);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ew5 ew5Var = this.K;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).A();
            } catch (Exception e) {
                rk4.g(e, true);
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
                ((z63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        X0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        cn.C2(getParentActivity(), this.classGuid);
        ew5 ew5Var = this.K;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).B();
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        v0(true);
        if (q0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        kp6 kp6Var = this.T0;
        if (kp6Var != null) {
            cn.r(kp6Var);
            cn.h3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            c4b c4bVar = this.r;
            if (c4bVar == null || c4bVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(d7c.d5));
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((xfa) ((pq2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((xfa) ((pq2) this.K).b).getParent()).removeView((xfa) ((pq2) this.K).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.S;
        if (b6Var != null) {
            b6Var.addView((xfa) ((pq2) this.K).b, 0, eff.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((xfa) ((pq2) this.K).b, 0, eff.e(-1, -1, 51));
        }
    }

    public final Bitmap p0(wp6 wp6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cn.M(62.0f), cn.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, cn.M(62.0f), cn.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                le0 le0Var = new le0((z6c) null);
                TLRPC.User user = wp6Var.c;
                if (user != null) {
                    le0Var.q(user);
                } else {
                    TLRPC.Chat chat = wp6Var.d;
                    if (chat != null) {
                        le0Var.p(chat);
                    }
                }
                canvas.translate(cn.M(6.0f), cn.M(6.0f));
                le0Var.setBounds(0, 0, cn.M(50.0f), cn.M(50.0f));
                le0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = wp6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : wp6Var.h.m();
                if (m != null && !m.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(m, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = cn.M(50.0f) / m.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(cn.M(6.0f), cn.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(cn.M(6.0f), cn.M(6.0f), cn.M(56.0f), cn.M(56.0f));
                    canvas.drawRoundRect(rectF, cn.M(25.0f), cn.M(25.0f), paint);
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
                rk4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof dx1;
    }

    public final void r0(ArrayList arrayList) {
        cw5 onCreateLatLngBoundsBuilder = this.q0 ? ((jxe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((sp4) onCreateLatLngBoundsBuilder).C(new hw5(geoPoint.lat, geoPoint._long));
                }
                j0(message);
                if (this.c.getVisibility() != 8 && qh7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new qo4((Object) this, (byte) 23)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, cn.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.O3()) {
                try {
                    sp4 sp4Var = (sp4) onCreateLatLngBoundsBuilder;
                    hw5 a = sp4Var.v().a();
                    hw5 H0 = H0(a, 100.0d, 100.0d);
                    sp4Var.C(H0(a, -100.0d, -100.0d));
                    sp4Var.C(H0);
                    nc5 v = sp4Var.v();
                    if (arrayList.size() > 1) {
                        try {
                            zv5 newCameraUpdateLatLngBounds = ((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(v, cn.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean t0() {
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
                wp6 wp6Var = (wp6) arrayList2.get(i2);
                oc5 oc5Var = wp6Var.e;
                if (oc5Var != null && (message = wp6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(oc5Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new hw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    cw5 onCreateLatLngBoundsBuilder = ((jxe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        hw5 hw5Var = (hw5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((sp4) onCreateLatLngBoundsBuilder).C(hw5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = hw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = hw5Var.b;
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
                                rk4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            rk4.g(e, z2);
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
                        sp4 sp4Var = (sp4) onCreateLatLngBoundsBuilder;
                        sp4Var.C(new hw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        sp4Var.C(new hw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((sp4) onCreateLatLngBoundsBuilder).v(), cn.M(60.0f)));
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
                    this.R0 = jz6.z(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = jz6.z(73.0f, measuredHeight, i);
                } else {
                    this.R0 = jz6.z(66.0f, measuredHeight, i);
                }
                up6 up6Var = this.U0;
                if (up6Var != null && up6Var.X(8) > 0) {
                    this.R0 -= cn.M(200.0f);
                }
                this.f0 = cn.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = cn.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    pc5 pc5Var = this.I;
                    if (pc5Var != null) {
                        pc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
                    }
                    ((xfa) ((pq2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (!z) {
                    V0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.Y.g1(0, -cn.M(i2));
                V0(false);
                this.U.post(new iz1(this, i2, b2));
            }
        }
    }

    public final int w0() {
        return cn.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return cn.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(qh7.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            r0(arrayList);
        }
        if (im3.y(this.p0)) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (fh2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
        long E0 = qh7.E0(this.M0.k);
        tLMethod_messages_getRecentLocations.peer = getMessagesController().n1(E0);
        tLMethod_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new vz2(this, E0, (byte) 1));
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
