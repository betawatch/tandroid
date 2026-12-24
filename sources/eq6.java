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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class eq6 extends e implements f38 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public ju2 F0;
    public rc5 G0;
    public boolean H;
    public boolean H0;
    public sc5 I;
    public bw5 I0;
    public dw5 J;
    public mp6 J0;
    public iw5 K;
    public TLRPC.TL_channelLocation K0;
    public dw5 L;
    public TLRPC.TL_channelLocation L0;
    public boolean M;
    public fi7 M0;
    public float N;
    public boolean N0;
    public aj4 O;
    public boolean O0;
    public double P;
    public aq6 P0;
    public boolean Q;
    public final byte Q0;
    public te9 R;
    public int R0;
    public b6 S;
    public yp6 S0;
    public up6 T;
    public np6 T0;
    public ew U;
    public xp6 U0;
    public uo9 V;
    public vh5 V0;
    public e82 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public di6 Y;
    public boolean Y0;
    public c5b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public io0 c0;
    public c5b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public cy6 h0;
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
    public c5b r;
    public final ArrayList r0;
    public ws5 s;
    public final mv6 s0;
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
    public eq6(int i) {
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
        this.s0 = new mv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (cn.q.x - a.getCurrentActionBarHeight()) - cn.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        cn.b0();
    }

    public static lw5 H0(lw5 lw5Var, double d, double d2) {
        double d3 = lw5Var.a;
        return new lw5(d3 + Math.toDegrees(d / 6366198.0d), lw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        return (getResourceProvider() == null && l8c.I.o()) || cn.B(getThemedColor(l8c.X5)) < 0.721f;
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
        sc5 sc5Var = this.I;
        if (equals) {
            e = sc5Var.e();
            f = 4.0f;
        } else {
            e = sc5Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        sc5 sc5Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        sc5Var2.b(((sye) j).newCameraUpdateLatLngZoom(new lw5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        np6 np6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (np6Var = this.T0) == null) {
            return;
        }
        cn.h3(np6Var, 5000L);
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
        rq6 h = getLocationController().h(this.p0);
        if (h != null) {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
            tLMethod_messages_editMessage.peer = getMessagesController().m1(h.a);
            tLMethod_messages_editMessage.id = h.b;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = sq6.f(this.currentAccount).s;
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
            inputMedia.heading = sq6.e(location);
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
            fi7 fi7Var = h.h;
            if (fi7Var != null && (message = fi7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().v1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_editMessage, null);
            j38.e().k(j38.M4, new Object[0]);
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
        SharedPreferences f1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (f1 = pq7.f1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        f1.edit().putInt("proximityhint", i + 1).commit();
        if (km3.D(this.p0)) {
            this.s.v(xo6.a0("ProximityTooltioUser", null, 2131746173, uwc.k(getMessagesController().a2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(xo6.M0(2131746174, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        iw5 iw5Var = this.K;
        if (iw5Var == null || (gLSurfaceView = (GLSurfaceView) ((rq2) iw5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new pc6(this, gLSurfaceView, (byte) 23));
        return true;
    }

    public final void J0(zp6 zp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (zp6Var == null || (message = zp6Var.b) == null) {
            fi7 fi7Var = this.M0;
            if (fi7Var != null) {
                TLRPC.GeoPoint geoPoint = fi7Var.k.media.geo;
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
        boolean z = g41.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || q0() || getParentActivity() == null || this.C0 == null || !n0()) {
            return;
        }
        final TLRPC.User a2 = km3.D(this.p0) ? getMessagesController().a2(Long.valueOf(this.p0)) : null;
        showDialog(el.B(getParentActivity(), z, a2, new xs7() { // from class: pp6
            @Override // xs7
            public final void a(int i) {
                boolean z2 = z;
                eq6.this.E0(i, a2, z2);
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
            wga wgaVar = (wga) ((rq2) this.K).b;
            TextureView textureView2 = (TextureView) s0(wgaVar, TextureView.class);
            this.g0 = textureView2;
            cy6 cy6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) s0(wgaVar, SurfaceView.class) : null;
            if (cy6Var.d != surfaceView2) {
                cy6Var.d = surfaceView2;
                cy6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof bq6)) {
                    this.g0.setSurfaceTextureListener(new bq6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof bq6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new bq6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        zp6 zp6Var = (zp6) this.s0.f(getUserConfig().e());
        rq6 h = getLocationController().h(this.p0);
        if (zp6Var != null && h != null && zp6Var.b.id == h.b) {
            lw5 lw5Var = new lw5(location.getLatitude(), location.getLongitude());
            zp6Var.e.b(lw5Var);
            rc5 rc5Var = zp6Var.f;
            if (rc5Var != null) {
                rc5Var.b(lw5Var);
            }
            if (this.t0 == zp6Var.a) {
                this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            lw5 lw5Var2 = new lw5(location.getLatitude(), location.getLongitude());
            up6 up6Var = this.T;
            if (up6Var != null) {
                up6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(lw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        te9 te9Var = this.R;
        if (te9Var != null) {
            te9Var.c(true);
        }
        aj4 aj4Var = this.O;
        if (aj4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            nm2 nm2Var = (nm2) aj4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            nm2Var.getClass();
            try {
                cff cffVar = (cff) nm2Var.a;
                Parcel R = cffVar.R();
                j9e.b(R, latLng);
                cffVar.V(R, 3);
            } catch (RemoteException e) {
                uod.k(e);
                return;
            }
        }
        ju2 ju2Var = this.F0;
        if (ju2Var != null) {
            ju2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        io0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(fie.m(getResourceProvider()));
        c.s(cn.M(23.0f));
        c.r(cn.M(6.0f));
        view.setBackground(c);
        anf.a(view);
    }

    public final void O0(fi7 fi7Var) {
        this.M0 = fi7Var;
        this.p0 = fi7.E0(fi7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(zp6 zp6Var) {
        if (zp6Var.h == null) {
            TLRPC.User user = zp6Var.c;
            TLRPC.Chat chat = zp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            le0 le0Var = new le0((h8c) null);
            if (user != null) {
                le0Var.q(user);
            } else {
                le0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new x44(this, zp6Var, (byte) 22);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, le0Var, null);
            zp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = cn.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = cn.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = sq6.e(this.C0);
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
        te9 te9Var = this.R;
        if (te9Var != null) {
            te9Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(m93.h).setDuration(420L).withEndAction(new gwc((byte) 24, this, z)).start();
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
        ju2 ju2Var = this.F0;
        if (ju2Var == null) {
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
                ju2Var = new ju2(new mp6(this, (byte) 3));
                this.F0 = ju2Var;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        ju2Var.a(this.C0);
        ju2 ju2Var2 = this.F0;
        if (ju2Var2.f) {
            return;
        }
        try {
            if (ju2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                ju2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                ju2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    ju2Var2.d = ju2Var2.b.getDefaultSensor(1);
                    ju2Var2.e = ju2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = ju2Var2.c;
            if (sensor != null) {
                ju2Var2.b.registerListener(ju2Var2, sensor, 1);
            } else {
                Sensor sensor2 = ju2Var2.d;
                if (sensor2 == null || ju2Var2.e == null) {
                    return;
                }
                ju2Var2.b.registerListener(ju2Var2, sensor2, 1);
                ju2Var2.b.registerListener(ju2Var2, ju2Var2.e, 1);
            }
            ju2Var2.f = true;
            ju2Var2.L = 0L;
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            bw5 onCreateLocationRequest = ((b73) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((oc5) onCreateLocationRequest).c();
            ((oc5) this.I0).b();
            ((oc5) this.I0).a();
            this.J0 = new mp6(this, (byte) 2);
        }
        try {
            ((b73) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void U0() {
        ju2 ju2Var = this.F0;
        if (ju2Var == null || !ju2Var.f) {
            return;
        }
        ju2Var.f = false;
        ju2Var.x = false;
        try {
            ju2Var.b.unregisterListener(ju2Var);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        vp9 N = this.U.N(0);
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
            iw5 iw5Var = this.K;
            if (i2 <= 0) {
                if (((wga) ((rq2) iw5Var).b).getVisibility() == 0) {
                    ((wga) ((rq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((wga) ((rq2) iw5Var).b).getVisibility() == 4) {
                ((wga) ((rq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((wga) ((rq2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((yz6.y(53.0f, i2 - this.k0, cn.M(46.0f) + zi0.h(this.mSystemInsets.b)) - cn.M(7.0f)) / cn.M(48.0f));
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
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((wga) ((rq2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            sc5 sc5Var = this.I;
            if (sc5Var != null) {
                sc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
            }
            ((wga) ((rq2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        uo9 uo9Var = this.V;
        if (!z) {
            uo9Var.setEmptyView(this.e);
            return;
        }
        uo9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        iw5 iw5Var;
        b6 b6Var;
        cy6 cy6Var = this.h0;
        if (cy6Var == null || (iw5Var = this.K) == null) {
            return;
        }
        wga wgaVar = (wga) ((rq2) iw5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && wgaVar.getParent() != null && wgaVar.getVisibility() == 0;
        if (cy6Var.g != z) {
            cy6Var.g = z;
            if (z) {
                cy6Var.c();
            } else {
                cy6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        ju2 ju2Var = this.F0;
        boolean z2 = ju2Var != null && ju2Var.K;
        try {
            rc5 rc5Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (rc5Var == null) {
                oo4 oo4Var = (oo4) ((sye) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((dz6) oo4Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                dz6 dz6Var = (dz6) oo4Var.b;
                dz6Var.r = true;
                dz6Var.e = 0.5f;
                dz6Var.f = 0.5f;
                dz6Var.d = phe.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(oo4Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                cz6 cz6Var = rc5Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                cz6Var.getClass();
                try {
                    dag dagVar = (dag) cz6Var.a;
                    Parcel R = dagVar.R();
                    j9e.b(R, latLng);
                    dagVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new su2(e);
                }
            }
            rc5 rc5Var2 = this.G0;
            if (rc5Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    rc5Var2.a.a(phe.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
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
            TLRPC.Message message = ((zp6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.h5));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.Bi));
        hashSet.add(Integer.valueOf(l8c.Xi));
        hashSet.add(Integer.valueOf(l8c.aj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.pj));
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
        fi7 fi7Var;
        fi7 fi7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        up6 up6Var = this.T;
        if (up6Var != null) {
            up6Var.F();
        }
        e82 e82Var = this.W;
        if (e82Var != null) {
            e82Var.F();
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
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sp6(this));
        b5b E = this.simpleActionBar.E();
        c5b a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, xo6.M0(2131748326, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, xo6.M0(2131745507, null));
        this.d.e(4, R.drawable.msg_hybrid, xo6.M0(2131748914, null));
        this.d.setContentDescription(xo6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.K0;
        byte b5 = this.Q0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(xo6.M0(2131752144, null));
        } else {
            fi7 fi7Var3 = this.M0;
            if (fi7Var3 == null) {
                this.simpleActionBar.setTitle(xo6.M0(2131745009, null));
                if (b5 != 4) {
                    c5b a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.H0 = new j40(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(xo6.M0(2131745395, null));
                    this.r.setContentDescription(xo6.M0(2131745395, null));
                }
            } else if (fi7Var3.O3()) {
                this.simpleActionBar.setTitle(xo6.M0(2131753919, null));
                c5b a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, xo6.M0(2131750354, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(xo6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(xo6.M0(2131744957, null));
                    }
                }
                if (b5 != 3) {
                    c5b a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, xo6.M0(2131747358, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, xo6.M0(2131745165, null));
                    }
                    this.Z.setContentDescription(xo6.M0(2131754834, null));
                }
            }
        }
        FrameLayout cq6Var = new cq6(this, context);
        this.fragmentView = cq6Var;
        int i3 = l8c.b5;
        n9c.h(i3, getResourceProvider(), cq6Var);
        this.k0 = cn.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.S = b6Var;
        b6Var.setBackgroundDrawable(new ce1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, mgf.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = mgf.e(-1, -2, 83);
        e.bottomMargin = cn.M(1.0f) + cn.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            n9c.X(textView, l8c.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
            this.simpleActionBar.addView(textView, mgf.e(-2, 58, 1));
            textView.setText(xo6.M0(2131747357, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ip6
                public final /* synthetic */ eq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sc5 sc5Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    eq6 eq6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            eq6Var.t0 = -1L;
                            eq6Var.N0 = true;
                            if (eq6Var.t0()) {
                                eq6Var.u0 = true;
                                eq6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (eq6Var.getParentActivity() != null && eq6Var.C0 != null && eq6Var.n0() && eq6Var.I != null) {
                                ws5 ws5Var = eq6Var.s;
                                if (ws5Var != null) {
                                    ws5Var.f(true);
                                }
                                pq7.f1().edit().putInt("proximityhint", 3).commit();
                                rq6 h = eq6Var.getLocationController().h(eq6Var.p0);
                                if (eq6Var.y) {
                                    eq6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    eq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    aj4 aj4Var = eq6Var.O;
                                    if (aj4Var != null) {
                                        aj4Var.z();
                                        eq6Var.O = null;
                                    }
                                    eq6Var.y = true;
                                    eq6Var.z0().k(0L, 25, 0, null, new np6(eq6Var, b8), new pc6(eq6Var, h, (byte) 24));
                                    break;
                                } else {
                                    aj4 aj4Var2 = eq6Var.O;
                                    byte b10 = 6;
                                    if (aj4Var2 == null) {
                                        eq6Var.o0(500);
                                    } else {
                                        nm2 nm2Var = (nm2) aj4Var2.b;
                                        nm2Var.getClass();
                                        try {
                                            cff cffVar = (cff) nm2Var.a;
                                            Parcel Q = cffVar.Q(cffVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            eq6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            uod.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User a22 = km3.D(eq6Var.p0) ? eq6Var.getMessagesController().a2(Long.valueOf(eq6Var.p0)) : null;
                                    Activity parentActivity = eq6Var.getParentActivity();
                                    mp6 mp6Var = new mp6(eq6Var, b10);
                                    x44 x44Var = new x44(eq6Var, a22, (byte) 23);
                                    np6 np6Var = new np6(eq6Var, b7);
                                    te9 te9Var = new te9(parentActivity);
                                    te9Var.a = null;
                                    te9Var.d = -1;
                                    te9Var.e = false;
                                    te9Var.f = false;
                                    te9Var.h = null;
                                    te9Var.n = new Rect();
                                    te9Var.x = true;
                                    te9Var.J = m93.h;
                                    te9Var.setWillNotDraw(false);
                                    te9Var.U = np6Var;
                                    te9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    n9c.x(te9Var, mutate, l8c.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    te9Var.y = i4;
                                    pe9 pe9Var = new pe9(te9Var.getContext());
                                    te9Var.w = pe9Var;
                                    pe9Var.setBackgroundDrawable(mutate);
                                    pe9Var.setPadding(i4, (cn.M(8.0f) + rect.top) - 1, i4, 0);
                                    pe9Var.setVisibility(4);
                                    te9Var.addView(pe9Var, 0, mgf.e(-1, -2, 80));
                                    xo6.l();
                                    te9Var.S = xo6.g0.booleanValue();
                                    te9Var.Q = a22;
                                    te9Var.M = mp6Var;
                                    h68 h68Var = new h68(parentActivity, null);
                                    te9Var.K = h68Var;
                                    h68Var.setTextOffset(cn.M(10.0f));
                                    h68Var.setItemCount(5);
                                    h68 h68Var2 = new h68(parentActivity, null);
                                    te9Var.L = h68Var2;
                                    h68Var2.setItemCount(5);
                                    h68Var2.setTextOffset(-cn.M(10.0f));
                                    qe9 qe9Var = new qe9(te9Var, parentActivity);
                                    te9Var.T = qe9Var;
                                    qe9Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    qe9Var.addView(frameLayout2, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(xo6.M0(2131748392, null));
                                    rl4.w(textView2, l8c.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new x72((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    qe9Var.addView(linearLayout, mgf.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    te9Var.O = textView3;
                                    re9 re9Var = new re9(parentActivity);
                                    te9Var.N = re9Var;
                                    linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                                    h68Var.setFormatter(new oe9(te9Var, (byte) 0));
                                    h68Var.setMinValue(0);
                                    h68Var.setMaxValue(10);
                                    h68Var.setWrapSelectorWheel(false);
                                    h68Var.setTextOffset(cn.M(20.0f));
                                    oe9 oe9Var = new oe9(te9Var, (byte) 1);
                                    h68Var.setOnValueChangedListener(oe9Var);
                                    h68Var2.setMinValue(0);
                                    h68Var2.setMaxValue(10);
                                    h68Var2.setWrapSelectorWheel(false);
                                    h68Var2.setTextOffset(-cn.M(20.0f));
                                    linearLayout.addView(h68Var2, mgf.l(0.5f, 0, j38.s4));
                                    h68Var2.setFormatter(new oe9(te9Var, (byte) 2));
                                    h68Var2.setOnValueChangedListener(oe9Var);
                                    h68Var.setValue(0);
                                    h68Var2.setValue(6);
                                    qe9Var.addView(frameLayout3, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                    re9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    re9Var.setGravity(17);
                                    n9c.X(re9Var, l8c.Bi, null);
                                    re9Var.setTextSize(1, 14.0f);
                                    re9Var.setMaxLines(2);
                                    re9Var.setTypeface(cn.o());
                                    re9Var.setBackgroundDrawable(d8c.f(l8c.xi, 4.0f));
                                    frameLayout3.addView(re9Var, mgf.c(48.0f, -1));
                                    re9Var.setOnClickListener(new s69(te9Var, x44Var, (byte) 2));
                                    textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    n9c.X(textView3, l8c.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, mgf.c(48.0f, -1));
                                    pe9Var.addView(qe9Var, mgf.e(-1, -2, 51));
                                    eq6Var.R = te9Var;
                                    ((FrameLayout) eq6Var.fragmentView).addView(te9Var, mgf.c(-1.0f, -1));
                                    te9 te9Var2 = eq6Var.R;
                                    te9Var2.r = false;
                                    AnimatorSet animatorSet = te9Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        te9Var2.s = null;
                                    }
                                    pe9 pe9Var2 = te9Var2.w;
                                    Point point = cn.q;
                                    pe9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (te9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!te9Var2.r) {
                                        pe9Var2.setVisibility(0);
                                        if (te9Var2.x) {
                                            te9Var2.setLayerType(2, null);
                                        }
                                        pe9Var2.setTranslationY(pe9Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        te9Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pe9Var2, (Property<pe9, Float>) View.TRANSLATION_Y, 0.0f));
                                        te9Var2.s.setDuration(400L);
                                        te9Var2.s.setStartDelay(20L);
                                        te9Var2.s.setInterpolator(te9Var2.J);
                                        te9Var2.s.addListener(new se9(te9Var2, b9));
                                        j38.e().k(101, 512);
                                        te9Var2.s.start();
                                    }
                                    te9Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                eq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                tk4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = eq6Var.Q0;
                            Activity parentActivity2 = eq6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (eq6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq6Var.getParentActivity());
                                    int i5 = l8c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, eq6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, eq6Var.getResourceProvider());
                                    SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746866, null));
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.X = W2;
                                    alertDialog$Builder.g(xo6.M0(2131746862, null), new mp6(eq6Var, b7));
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    eq6Var.showDialog(efVar);
                                    break;
                                }
                            } else if (eq6Var.n0() || b11 == 3) {
                                if ((eq6Var.M0 != null && b11 != 3) || eq6Var.K0 != null) {
                                    if (eq6Var.C0 != null && (sc5Var = eq6Var.I) != null) {
                                        sc5Var.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude()), eq6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (eq6Var.C0 != null && eq6Var.I != null) {
                                    ImageView imageView = eq6Var.a;
                                    int i6 = l8c.ej;
                                    n9c.s(imageView, i6, eq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    eq6Var.a.setTag(Integer.valueOf(i6));
                                    eq6Var.T.L(null);
                                    eq6Var.N0 = false;
                                    eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        p5b titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            io0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(fie.m(getResourceProvider()));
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
        int i4 = l8c.ej;
        h8c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(xo6.M0(2131754826, null));
        this.b0.addView(this.a, mgf.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: ip6
            public final /* synthetic */ eq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sc5 sc5Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                eq6 eq6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        eq6Var.t0 = -1L;
                        eq6Var.N0 = true;
                        if (eq6Var.t0()) {
                            eq6Var.u0 = true;
                            eq6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (eq6Var.getParentActivity() != null && eq6Var.C0 != null && eq6Var.n0() && eq6Var.I != null) {
                            ws5 ws5Var = eq6Var.s;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            pq7.f1().edit().putInt("proximityhint", 3).commit();
                            rq6 h = eq6Var.getLocationController().h(eq6Var.p0);
                            if (eq6Var.y) {
                                eq6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                eq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                aj4 aj4Var = eq6Var.O;
                                if (aj4Var != null) {
                                    aj4Var.z();
                                    eq6Var.O = null;
                                }
                                eq6Var.y = true;
                                eq6Var.z0().k(0L, 25, 0, null, new np6(eq6Var, b8), new pc6(eq6Var, h, (byte) 24));
                                break;
                            } else {
                                aj4 aj4Var2 = eq6Var.O;
                                byte b10 = 6;
                                if (aj4Var2 == null) {
                                    eq6Var.o0(500);
                                } else {
                                    nm2 nm2Var = (nm2) aj4Var2.b;
                                    nm2Var.getClass();
                                    try {
                                        cff cffVar = (cff) nm2Var.a;
                                        Parcel Q = cffVar.Q(cffVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        eq6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        uod.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User a22 = km3.D(eq6Var.p0) ? eq6Var.getMessagesController().a2(Long.valueOf(eq6Var.p0)) : null;
                                Activity parentActivity = eq6Var.getParentActivity();
                                mp6 mp6Var = new mp6(eq6Var, b10);
                                x44 x44Var = new x44(eq6Var, a22, (byte) 23);
                                np6 np6Var = new np6(eq6Var, b7);
                                te9 te9Var = new te9(parentActivity);
                                te9Var.a = null;
                                te9Var.d = -1;
                                te9Var.e = false;
                                te9Var.f = false;
                                te9Var.h = null;
                                te9Var.n = new Rect();
                                te9Var.x = true;
                                te9Var.J = m93.h;
                                te9Var.setWillNotDraw(false);
                                te9Var.U = np6Var;
                                te9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                n9c.x(te9Var, mutate, l8c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                te9Var.y = i42;
                                pe9 pe9Var = new pe9(te9Var.getContext());
                                te9Var.w = pe9Var;
                                pe9Var.setBackgroundDrawable(mutate);
                                pe9Var.setPadding(i42, (cn.M(8.0f) + rect.top) - 1, i42, 0);
                                pe9Var.setVisibility(4);
                                te9Var.addView(pe9Var, 0, mgf.e(-1, -2, 80));
                                xo6.l();
                                te9Var.S = xo6.g0.booleanValue();
                                te9Var.Q = a22;
                                te9Var.M = mp6Var;
                                h68 h68Var = new h68(parentActivity, null);
                                te9Var.K = h68Var;
                                h68Var.setTextOffset(cn.M(10.0f));
                                h68Var.setItemCount(5);
                                h68 h68Var2 = new h68(parentActivity, null);
                                te9Var.L = h68Var2;
                                h68Var2.setItemCount(5);
                                h68Var2.setTextOffset(-cn.M(10.0f));
                                qe9 qe9Var = new qe9(te9Var, parentActivity);
                                te9Var.T = qe9Var;
                                qe9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                qe9Var.addView(frameLayout2, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(xo6.M0(2131748392, null));
                                rl4.w(textView2, l8c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new x72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                qe9Var.addView(linearLayout, mgf.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                te9Var.O = textView3;
                                re9 re9Var = new re9(parentActivity);
                                te9Var.N = re9Var;
                                linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                                h68Var.setFormatter(new oe9(te9Var, (byte) 0));
                                h68Var.setMinValue(0);
                                h68Var.setMaxValue(10);
                                h68Var.setWrapSelectorWheel(false);
                                h68Var.setTextOffset(cn.M(20.0f));
                                oe9 oe9Var = new oe9(te9Var, (byte) 1);
                                h68Var.setOnValueChangedListener(oe9Var);
                                h68Var2.setMinValue(0);
                                h68Var2.setMaxValue(10);
                                h68Var2.setWrapSelectorWheel(false);
                                h68Var2.setTextOffset(-cn.M(20.0f));
                                linearLayout.addView(h68Var2, mgf.l(0.5f, 0, j38.s4));
                                h68Var2.setFormatter(new oe9(te9Var, (byte) 2));
                                h68Var2.setOnValueChangedListener(oe9Var);
                                h68Var.setValue(0);
                                h68Var2.setValue(6);
                                qe9Var.addView(frameLayout3, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                re9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                re9Var.setGravity(17);
                                n9c.X(re9Var, l8c.Bi, null);
                                re9Var.setTextSize(1, 14.0f);
                                re9Var.setMaxLines(2);
                                re9Var.setTypeface(cn.o());
                                re9Var.setBackgroundDrawable(d8c.f(l8c.xi, 4.0f));
                                frameLayout3.addView(re9Var, mgf.c(48.0f, -1));
                                re9Var.setOnClickListener(new s69(te9Var, x44Var, (byte) 2));
                                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                textView3.setGravity(17);
                                n9c.X(textView3, l8c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, mgf.c(48.0f, -1));
                                pe9Var.addView(qe9Var, mgf.e(-1, -2, 51));
                                eq6Var.R = te9Var;
                                ((FrameLayout) eq6Var.fragmentView).addView(te9Var, mgf.c(-1.0f, -1));
                                te9 te9Var2 = eq6Var.R;
                                te9Var2.r = false;
                                AnimatorSet animatorSet = te9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    te9Var2.s = null;
                                }
                                pe9 pe9Var2 = te9Var2.w;
                                Point point = cn.q;
                                pe9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (te9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!te9Var2.r) {
                                    pe9Var2.setVisibility(0);
                                    if (te9Var2.x) {
                                        te9Var2.setLayerType(2, null);
                                    }
                                    pe9Var2.setTranslationY(pe9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    te9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(pe9Var2, (Property<pe9, Float>) View.TRANSLATION_Y, 0.0f));
                                    te9Var2.s.setDuration(400L);
                                    te9Var2.s.setStartDelay(20L);
                                    te9Var2.s.setInterpolator(te9Var2.J);
                                    te9Var2.s.addListener(new se9(te9Var2, b9));
                                    j38.e().k(101, 512);
                                    te9Var2.s.start();
                                }
                                te9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            eq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = eq6Var.Q0;
                        Activity parentActivity2 = eq6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (eq6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq6Var.getParentActivity());
                                int i5 = l8c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, eq6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, eq6Var.getResourceProvider());
                                SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746866, null));
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = W2;
                                alertDialog$Builder.g(xo6.M0(2131746862, null), new mp6(eq6Var, b7));
                                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                eq6Var.showDialog(efVar);
                                break;
                            }
                        } else if (eq6Var.n0() || b11 == 3) {
                            if ((eq6Var.M0 != null && b11 != 3) || eq6Var.K0 != null) {
                                if (eq6Var.C0 != null && (sc5Var = eq6Var.I) != null) {
                                    sc5Var.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude()), eq6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (eq6Var.C0 != null && eq6Var.I != null) {
                                ImageView imageView4 = eq6Var.a;
                                int i6 = l8c.ej;
                                n9c.s(imageView4, i6, eq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                eq6Var.a.setTag(Integer.valueOf(i6));
                                eq6Var.T.L(null);
                                eq6Var.N0 = false;
                                eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude())));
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
        n9c.X(this.b, l8c.xi, this.resourceProvider);
        this.b.setTypeface(cn.o());
        this.b.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.b.setText(xo6.M0(2131748380, null));
        this.b0.addView(this.b, mgf.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ip6
            public final /* synthetic */ eq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sc5 sc5Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                eq6 eq6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        eq6Var.t0 = -1L;
                        eq6Var.N0 = true;
                        if (eq6Var.t0()) {
                            eq6Var.u0 = true;
                            eq6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (eq6Var.getParentActivity() != null && eq6Var.C0 != null && eq6Var.n0() && eq6Var.I != null) {
                            ws5 ws5Var = eq6Var.s;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            pq7.f1().edit().putInt("proximityhint", 3).commit();
                            rq6 h = eq6Var.getLocationController().h(eq6Var.p0);
                            if (eq6Var.y) {
                                eq6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                eq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                aj4 aj4Var = eq6Var.O;
                                if (aj4Var != null) {
                                    aj4Var.z();
                                    eq6Var.O = null;
                                }
                                eq6Var.y = true;
                                eq6Var.z0().k(0L, 25, 0, null, new np6(eq6Var, b8), new pc6(eq6Var, h, (byte) 24));
                                break;
                            } else {
                                aj4 aj4Var2 = eq6Var.O;
                                byte b10 = 6;
                                if (aj4Var2 == null) {
                                    eq6Var.o0(500);
                                } else {
                                    nm2 nm2Var = (nm2) aj4Var2.b;
                                    nm2Var.getClass();
                                    try {
                                        cff cffVar = (cff) nm2Var.a;
                                        Parcel Q = cffVar.Q(cffVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        eq6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        uod.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User a22 = km3.D(eq6Var.p0) ? eq6Var.getMessagesController().a2(Long.valueOf(eq6Var.p0)) : null;
                                Activity parentActivity = eq6Var.getParentActivity();
                                mp6 mp6Var = new mp6(eq6Var, b10);
                                x44 x44Var = new x44(eq6Var, a22, (byte) 23);
                                np6 np6Var = new np6(eq6Var, b7);
                                te9 te9Var = new te9(parentActivity);
                                te9Var.a = null;
                                te9Var.d = -1;
                                te9Var.e = false;
                                te9Var.f = false;
                                te9Var.h = null;
                                te9Var.n = new Rect();
                                te9Var.x = true;
                                te9Var.J = m93.h;
                                te9Var.setWillNotDraw(false);
                                te9Var.U = np6Var;
                                te9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                n9c.x(te9Var, mutate, l8c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                te9Var.y = i42;
                                pe9 pe9Var = new pe9(te9Var.getContext());
                                te9Var.w = pe9Var;
                                pe9Var.setBackgroundDrawable(mutate);
                                pe9Var.setPadding(i42, (cn.M(8.0f) + rect.top) - 1, i42, 0);
                                pe9Var.setVisibility(4);
                                te9Var.addView(pe9Var, 0, mgf.e(-1, -2, 80));
                                xo6.l();
                                te9Var.S = xo6.g0.booleanValue();
                                te9Var.Q = a22;
                                te9Var.M = mp6Var;
                                h68 h68Var = new h68(parentActivity, null);
                                te9Var.K = h68Var;
                                h68Var.setTextOffset(cn.M(10.0f));
                                h68Var.setItemCount(5);
                                h68 h68Var2 = new h68(parentActivity, null);
                                te9Var.L = h68Var2;
                                h68Var2.setItemCount(5);
                                h68Var2.setTextOffset(-cn.M(10.0f));
                                qe9 qe9Var = new qe9(te9Var, parentActivity);
                                te9Var.T = qe9Var;
                                qe9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                qe9Var.addView(frameLayout2, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(xo6.M0(2131748392, null));
                                rl4.w(textView22, l8c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new x72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                qe9Var.addView(linearLayout, mgf.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                te9Var.O = textView3;
                                re9 re9Var = new re9(parentActivity);
                                te9Var.N = re9Var;
                                linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                                h68Var.setFormatter(new oe9(te9Var, (byte) 0));
                                h68Var.setMinValue(0);
                                h68Var.setMaxValue(10);
                                h68Var.setWrapSelectorWheel(false);
                                h68Var.setTextOffset(cn.M(20.0f));
                                oe9 oe9Var = new oe9(te9Var, (byte) 1);
                                h68Var.setOnValueChangedListener(oe9Var);
                                h68Var2.setMinValue(0);
                                h68Var2.setMaxValue(10);
                                h68Var2.setWrapSelectorWheel(false);
                                h68Var2.setTextOffset(-cn.M(20.0f));
                                linearLayout.addView(h68Var2, mgf.l(0.5f, 0, j38.s4));
                                h68Var2.setFormatter(new oe9(te9Var, (byte) 2));
                                h68Var2.setOnValueChangedListener(oe9Var);
                                h68Var.setValue(0);
                                h68Var2.setValue(6);
                                qe9Var.addView(frameLayout3, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                re9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                re9Var.setGravity(17);
                                n9c.X(re9Var, l8c.Bi, null);
                                re9Var.setTextSize(1, 14.0f);
                                re9Var.setMaxLines(2);
                                re9Var.setTypeface(cn.o());
                                re9Var.setBackgroundDrawable(d8c.f(l8c.xi, 4.0f));
                                frameLayout3.addView(re9Var, mgf.c(48.0f, -1));
                                re9Var.setOnClickListener(new s69(te9Var, x44Var, (byte) 2));
                                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                textView3.setGravity(17);
                                n9c.X(textView3, l8c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, mgf.c(48.0f, -1));
                                pe9Var.addView(qe9Var, mgf.e(-1, -2, 51));
                                eq6Var.R = te9Var;
                                ((FrameLayout) eq6Var.fragmentView).addView(te9Var, mgf.c(-1.0f, -1));
                                te9 te9Var2 = eq6Var.R;
                                te9Var2.r = false;
                                AnimatorSet animatorSet = te9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    te9Var2.s = null;
                                }
                                pe9 pe9Var2 = te9Var2.w;
                                Point point = cn.q;
                                pe9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (te9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!te9Var2.r) {
                                    pe9Var2.setVisibility(0);
                                    if (te9Var2.x) {
                                        te9Var2.setLayerType(2, null);
                                    }
                                    pe9Var2.setTranslationY(pe9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    te9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(pe9Var2, (Property<pe9, Float>) View.TRANSLATION_Y, 0.0f));
                                    te9Var2.s.setDuration(400L);
                                    te9Var2.s.setStartDelay(20L);
                                    te9Var2.s.setInterpolator(te9Var2.J);
                                    te9Var2.s.addListener(new se9(te9Var2, b9));
                                    j38.e().k(101, 512);
                                    te9Var2.s.start();
                                }
                                te9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            eq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = eq6Var.Q0;
                        Activity parentActivity2 = eq6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (eq6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq6Var.getParentActivity());
                                int i5 = l8c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, eq6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, eq6Var.getResourceProvider());
                                SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746866, null));
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = W2;
                                alertDialog$Builder.g(xo6.M0(2131746862, null), new mp6(eq6Var, b7));
                                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                eq6Var.showDialog(efVar);
                                break;
                            }
                        } else if (eq6Var.n0() || b11 == 3) {
                            if ((eq6Var.M0 != null && b11 != 3) || eq6Var.K0 != null) {
                                if (eq6Var.C0 != null && (sc5Var = eq6Var.I) != null) {
                                    sc5Var.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude()), eq6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (eq6Var.C0 != null && eq6Var.I != null) {
                                ImageView imageView4 = eq6Var.a;
                                int i6 = l8c.ej;
                                n9c.s(imageView4, i6, eq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                eq6Var.a.setTag(Integer.valueOf(i6));
                                eq6Var.T.L(null);
                                eq6Var.N0 = false;
                                eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude())));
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
        n9c.s(this.c, l8c.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(xo6.M0(2131754842, null));
        this.a0.addView(this.c, mgf.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: ip6
            public final /* synthetic */ eq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sc5 sc5Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                eq6 eq6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        eq6Var.t0 = -1L;
                        eq6Var.N0 = true;
                        if (eq6Var.t0()) {
                            eq6Var.u0 = true;
                            eq6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (eq6Var.getParentActivity() != null && eq6Var.C0 != null && eq6Var.n0() && eq6Var.I != null) {
                            ws5 ws5Var = eq6Var.s;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            pq7.f1().edit().putInt("proximityhint", 3).commit();
                            rq6 h = eq6Var.getLocationController().h(eq6Var.p0);
                            if (eq6Var.y) {
                                eq6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                eq6Var.c.setImageResource(R.drawable.msg_location_alert);
                                aj4 aj4Var = eq6Var.O;
                                if (aj4Var != null) {
                                    aj4Var.z();
                                    eq6Var.O = null;
                                }
                                eq6Var.y = true;
                                eq6Var.z0().k(0L, 25, 0, null, new np6(eq6Var, b8), new pc6(eq6Var, h, (byte) 24));
                                break;
                            } else {
                                aj4 aj4Var2 = eq6Var.O;
                                byte b10 = 6;
                                if (aj4Var2 == null) {
                                    eq6Var.o0(500);
                                } else {
                                    nm2 nm2Var = (nm2) aj4Var2.b;
                                    nm2Var.getClass();
                                    try {
                                        cff cffVar = (cff) nm2Var.a;
                                        Parcel Q = cffVar.Q(cffVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        eq6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        uod.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User a22 = km3.D(eq6Var.p0) ? eq6Var.getMessagesController().a2(Long.valueOf(eq6Var.p0)) : null;
                                Activity parentActivity = eq6Var.getParentActivity();
                                mp6 mp6Var = new mp6(eq6Var, b10);
                                x44 x44Var = new x44(eq6Var, a22, (byte) 23);
                                np6 np6Var = new np6(eq6Var, b7);
                                te9 te9Var = new te9(parentActivity);
                                te9Var.a = null;
                                te9Var.d = -1;
                                te9Var.e = false;
                                te9Var.f = false;
                                te9Var.h = null;
                                te9Var.n = new Rect();
                                te9Var.x = true;
                                te9Var.J = m93.h;
                                te9Var.setWillNotDraw(false);
                                te9Var.U = np6Var;
                                te9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                n9c.x(te9Var, mutate, l8c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                te9Var.y = i42;
                                pe9 pe9Var = new pe9(te9Var.getContext());
                                te9Var.w = pe9Var;
                                pe9Var.setBackgroundDrawable(mutate);
                                pe9Var.setPadding(i42, (cn.M(8.0f) + rect.top) - 1, i42, 0);
                                pe9Var.setVisibility(4);
                                te9Var.addView(pe9Var, 0, mgf.e(-1, -2, 80));
                                xo6.l();
                                te9Var.S = xo6.g0.booleanValue();
                                te9Var.Q = a22;
                                te9Var.M = mp6Var;
                                h68 h68Var = new h68(parentActivity, null);
                                te9Var.K = h68Var;
                                h68Var.setTextOffset(cn.M(10.0f));
                                h68Var.setItemCount(5);
                                h68 h68Var2 = new h68(parentActivity, null);
                                te9Var.L = h68Var2;
                                h68Var2.setItemCount(5);
                                h68Var2.setTextOffset(-cn.M(10.0f));
                                qe9 qe9Var = new qe9(te9Var, parentActivity);
                                te9Var.T = qe9Var;
                                qe9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                qe9Var.addView(frameLayout2, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(xo6.M0(2131748392, null));
                                rl4.w(textView22, l8c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new x72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                qe9Var.addView(linearLayout, mgf.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                te9Var.O = textView3;
                                re9 re9Var = new re9(parentActivity);
                                te9Var.N = re9Var;
                                linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                                h68Var.setFormatter(new oe9(te9Var, (byte) 0));
                                h68Var.setMinValue(0);
                                h68Var.setMaxValue(10);
                                h68Var.setWrapSelectorWheel(false);
                                h68Var.setTextOffset(cn.M(20.0f));
                                oe9 oe9Var = new oe9(te9Var, (byte) 1);
                                h68Var.setOnValueChangedListener(oe9Var);
                                h68Var2.setMinValue(0);
                                h68Var2.setMaxValue(10);
                                h68Var2.setWrapSelectorWheel(false);
                                h68Var2.setTextOffset(-cn.M(20.0f));
                                linearLayout.addView(h68Var2, mgf.l(0.5f, 0, j38.s4));
                                h68Var2.setFormatter(new oe9(te9Var, (byte) 2));
                                h68Var2.setOnValueChangedListener(oe9Var);
                                h68Var.setValue(0);
                                h68Var2.setValue(6);
                                qe9Var.addView(frameLayout3, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                                re9Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                re9Var.setGravity(17);
                                n9c.X(re9Var, l8c.Bi, null);
                                re9Var.setTextSize(1, 14.0f);
                                re9Var.setMaxLines(2);
                                re9Var.setTypeface(cn.o());
                                re9Var.setBackgroundDrawable(d8c.f(l8c.xi, 4.0f));
                                frameLayout3.addView(re9Var, mgf.c(48.0f, -1));
                                re9Var.setOnClickListener(new s69(te9Var, x44Var, (byte) 2));
                                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                                textView3.setGravity(17);
                                n9c.X(textView3, l8c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, mgf.c(48.0f, -1));
                                pe9Var.addView(qe9Var, mgf.e(-1, -2, 51));
                                eq6Var.R = te9Var;
                                ((FrameLayout) eq6Var.fragmentView).addView(te9Var, mgf.c(-1.0f, -1));
                                te9 te9Var2 = eq6Var.R;
                                te9Var2.r = false;
                                AnimatorSet animatorSet = te9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    te9Var2.s = null;
                                }
                                pe9 pe9Var2 = te9Var2.w;
                                Point point = cn.q;
                                pe9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (te9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!te9Var2.r) {
                                    pe9Var2.setVisibility(0);
                                    if (te9Var2.x) {
                                        te9Var2.setLayerType(2, null);
                                    }
                                    pe9Var2.setTranslationY(pe9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    te9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(pe9Var2, (Property<pe9, Float>) View.TRANSLATION_Y, 0.0f));
                                    te9Var2.s.setDuration(400L);
                                    te9Var2.s.setStartDelay(20L);
                                    te9Var2.s.setInterpolator(te9Var2.J);
                                    te9Var2.s.addListener(new se9(te9Var2, b9));
                                    j38.e().k(101, 512);
                                    te9Var2.s.start();
                                }
                                te9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            eq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = eq6Var.Q0;
                        Activity parentActivity2 = eq6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (eq6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq6Var.getParentActivity());
                                int i5 = l8c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, eq6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, eq6Var.getResourceProvider());
                                SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746866, null));
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = W2;
                                alertDialog$Builder.g(xo6.M0(2131746862, null), new mp6(eq6Var, b7));
                                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                eq6Var.showDialog(efVar);
                                break;
                            }
                        } else if (eq6Var.n0() || b11 == 3) {
                            if ((eq6Var.M0 != null && b11 != 3) || eq6Var.K0 != null) {
                                if (eq6Var.C0 != null && (sc5Var = eq6Var.I) != null) {
                                    sc5Var.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude()), eq6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (eq6Var.C0 != null && eq6Var.I != null) {
                                ImageView imageView42 = eq6Var.a;
                                int i6 = l8c.ej;
                                n9c.s(imageView42, i6, eq6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                eq6Var.a.setTag(Integer.valueOf(i6));
                                eq6Var.T.L(null);
                                eq6Var.N0 = false;
                                eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new lw5(eq6Var.C0.getLatitude(), eq6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat N0 = km3.y(this.p0) ? getMessagesController().N0(Long.valueOf(-this.p0)) : null;
        fi7 fi7Var4 = this.M0;
        if (fi7Var4 != null && fi7Var4.O3()) {
            fi7 fi7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = fi7Var5.k;
            if (message2.date + fi7.r1(message2).period > currentTime && (!hh2.T(N0) || N0.megagroup)) {
                rq6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (km3.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ws5 ws5Var = new ws5(context, 1);
                this.s = ws5Var;
                ws5Var.setLayerType(i, null);
                ws5 ws5Var2 = this.s;
                ws5Var2.d = 4000L;
                ws5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, cn.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, mgf.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, cn.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                cq6Var.addView(this.e, mgf.c(-1.0f, -1));
                this.e.setOnTouchListener(new x72((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                n9c.s(this.f, l8c.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, mgf.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = l8c.R5;
                n9c.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(cn.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(xo6.M0(2131747745, null));
                TextView l = dg9.l(this.e, this.h, mgf.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                n9c.X(l, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
                this.e.addView(this.n, mgf.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new ew((byte) 26, context, (Object) this);
                io0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                no0 no0Var = new no0(getResourceProvider());
                no0Var.e = new a00((byte) 23);
                no0Var.f(-1, 553648127);
                no0Var.e(0, 0);
                no0Var.d(372454195, 0);
                float O = cn.O(8.0f);
                float f = -cn.O(0.6666667f);
                no0Var.n = O;
                no0Var.r = f;
                no0Var.f = cn.O(0.55f);
                no0Var.h = 0.0f;
                c2.q(no0Var);
                c2.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
                c2.r(cn.M(12.0f));
                this.c0 = c2;
                ew ewVar = this.U;
                up6 up6Var2 = new up6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = up6Var2;
                ewVar.setAdapter(up6Var2);
                ew ewVar2 = this.U;
                di6 di6Var = new di6(1, false);
                this.Y = di6Var;
                ewVar2.setLayoutManager(di6Var);
                if (this.W0 == null) {
                    this.V0 = new vh5(context, this.resourceProvider);
                    xp6 xp6Var = new xp6(this, context, new s1b(this), this, new wp6(this), getResourceProvider());
                    this.U0 = xp6Var;
                    n9c.h(i3, getResourceProvider(), xp6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, mgf.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    th3 th3Var = new th3();
                    th3Var.m = false;
                    th3Var.C = false;
                    th3Var.o(m93.h);
                    th3Var.n(350L);
                    this.U.setItemAnimator(th3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                cq6Var.addView(this.U, mgf.e(i2, i2, 51));
                fi7Var = this.M0;
                if (fi7Var != null && (message = fi7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    up6 up6Var3 = this.T;
                    up6Var3.L = this.M0.k.media.address;
                    up6Var3.Q();
                }
                this.U.setOnScrollListener(new rp6(this, b2));
                ((th3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new x44(this, context, (byte) 21));
                this.U.setOnItemClickListener(new io9(this) { // from class: lp6
                    public final /* synthetic */ eq6 b;

                    {
                        this.b = this;
                    }

                    @Override // io9
                    public final void d(int i6, View view) {
                        fi7 fi7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        eq6 eq6Var = this.b;
                        switch (b6) {
                            case 0:
                                eq6Var.t0 = -1L;
                                byte b7 = eq6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (fi7Var6 = eq6Var.M0) != null && (!fi7Var6.O3() || b7 == 6)) {
                                            sc5 sc5Var = eq6Var.I;
                                            if (sc5Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                                                sc5Var.b(((sye) j).newCameraUpdateLatLngZoom(new lw5(geoPoint.lat, geoPoint._long), eq6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (eq6Var.P0 != null && eq6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = cn.c0(eq6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = cn.c0(eq6Var.D0.getLongitude());
                                                eq6Var.P0.b(tL_messageMediaGeo, eq6Var.Q0, true, 0, 0L);
                                                eq6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !eq6Var.getLocationController().i(eq6Var.p0) || eq6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !eq6Var.getLocationController().i(eq6Var.p0) || eq6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = eq6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof zp6) {
                                                            zp6 zp6Var = (zp6) I;
                                                            eq6Var.t0 = zp6Var.a;
                                                            if (eq6Var.u0) {
                                                                eq6Var.u0 = false;
                                                                eq6Var.Z0();
                                                            }
                                                            eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zp6Var.e.a(), eq6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        eq6Var.P0.b((TLRPC.TL_messageMediaVenue) I, eq6Var.Q0, true, 0, 0L);
                                                        eq6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!eq6Var.getLocationController().i(eq6Var.p0)) {
                                                    eq6Var.K0(false);
                                                    break;
                                                } else {
                                                    eq6Var.getLocationController().k(eq6Var.p0);
                                                    eq6Var.T.f();
                                                    eq6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                eq6Var.K0(eq6Var.getLocationController().h(eq6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            eq6Var.getLocationController().k(eq6Var.p0);
                                            eq6Var.T.f();
                                            eq6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        sc5 sc5Var2 = eq6Var.I;
                                        if (sc5Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = eq6Var.K0.geo_point;
                                            sc5Var2.b(((sye) j2).newCameraUpdateLatLngZoom(new lw5(geoPoint2.lat, geoPoint2._long), eq6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) eq6Var.T.I(i6)) != null) {
                                    if (eq6Var.p0 != 0) {
                                        ef[] efVarArr = {new ef(3, null, eq6Var.getParentActivity())};
                                        TLMethod_channels_editLocation tLMethod_channels_editLocation = new TLMethod_channels_editLocation();
                                        tLMethod_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tLMethod_channels_editLocation.channel = eq6Var.getMessagesController().i1(-eq6Var.p0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tLMethod_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        efVarArr[0].setOnCancelListener(new cw0(eq6Var, eq6Var.getConnectionsManager().sendRequest(tLMethod_channels_editLocation, new zi5(eq6Var, efVarArr, tL_messageMediaVenue, b9)), b8));
                                        eq6Var.showDialog(efVarArr[0]);
                                        break;
                                    } else {
                                        eq6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        eq6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                eq6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                cq6Var.addView(this.S, cq6Var.indexOfChild(this.U), mgf.e(i2, i2, 51));
                iw5 onCreateMapView = ((sye) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((wga) ((rq2) onCreateMapView).b).setAlpha(0.0f);
                iw5 iw5Var = this.K;
                rq2 rq2Var = (rq2) iw5Var;
                rq2Var.c = new mp6(this, b);
                rq2Var.d = new mp6(this, b2);
                rq2Var.e = new np6(this, (byte) 7);
                new Thread(new op6(this, iw5Var, b2)).start();
                fi7Var2 = this.M0;
                if (fi7Var2 != null) {
                    if (this.K0 == null) {
                        if (N0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, mgf.e(62, 76, 49));
                            yg0 yg0Var = new yg0(context);
                            yg0Var.setRoundRadius(cn.M(26.0f));
                            yg0Var.g(N0, new le0(N0));
                            frameLayout2.addView(yg0Var, mgf.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l2 = rl4.l(context, R.drawable.map_pin2);
                            this.S.addView(l2, mgf.e(28, 48, 49));
                            this.X = l2;
                        }
                        uo9 uo9Var = new uo9(context, null);
                        this.V = uo9Var;
                        byte b6 = 8;
                        uo9Var.setVisibility(8);
                        this.V.setLayoutManager(new di6(1, false));
                        e82 e82Var2 = new e82(this, context, getResourceProvider(), b5 == 8);
                        this.W = e82Var2;
                        e82Var2.n = new mp6(this, b6);
                        cq6Var.addView(this.V, mgf.e(i2, i2, 51));
                        this.V.setOnScrollListener(new rp6(this, b));
                        this.V.setOnItemClickListener(new io9(this) { // from class: lp6
                            public final /* synthetic */ eq6 b;

                            {
                                this.b = this;
                            }

                            @Override // io9
                            public final void d(int i6, View view) {
                                fi7 fi7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                eq6 eq6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        eq6Var.t0 = -1L;
                                        byte b7 = eq6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (fi7Var6 = eq6Var.M0) != null && (!fi7Var6.O3() || b7 == 6)) {
                                                    sc5 sc5Var = eq6Var.I;
                                                    if (sc5Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                                                        sc5Var.b(((sye) j).newCameraUpdateLatLngZoom(new lw5(geoPoint.lat, geoPoint._long), eq6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (eq6Var.P0 != null && eq6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = cn.c0(eq6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = cn.c0(eq6Var.D0.getLongitude());
                                                        eq6Var.P0.b(tL_messageMediaGeo, eq6Var.Q0, true, 0, 0L);
                                                        eq6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !eq6Var.getLocationController().i(eq6Var.p0) || eq6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !eq6Var.getLocationController().i(eq6Var.p0) || eq6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = eq6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof zp6) {
                                                                    zp6 zp6Var = (zp6) I;
                                                                    eq6Var.t0 = zp6Var.a;
                                                                    if (eq6Var.u0) {
                                                                        eq6Var.u0 = false;
                                                                        eq6Var.Z0();
                                                                    }
                                                                    eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zp6Var.e.a(), eq6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                eq6Var.P0.b((TLRPC.TL_messageMediaVenue) I, eq6Var.Q0, true, 0, 0L);
                                                                eq6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!eq6Var.getLocationController().i(eq6Var.p0)) {
                                                            eq6Var.K0(false);
                                                            break;
                                                        } else {
                                                            eq6Var.getLocationController().k(eq6Var.p0);
                                                            eq6Var.T.f();
                                                            eq6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        eq6Var.K0(eq6Var.getLocationController().h(eq6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    eq6Var.getLocationController().k(eq6Var.p0);
                                                    eq6Var.T.f();
                                                    eq6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                sc5 sc5Var2 = eq6Var.I;
                                                if (sc5Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = eq6Var.K0.geo_point;
                                                    sc5Var2.b(((sye) j2).newCameraUpdateLatLngZoom(new lw5(geoPoint2.lat, geoPoint2._long), eq6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) eq6Var.T.I(i6)) != null) {
                                            if (eq6Var.p0 != 0) {
                                                ef[] efVarArr = {new ef(3, null, eq6Var.getParentActivity())};
                                                TLMethod_channels_editLocation tLMethod_channels_editLocation = new TLMethod_channels_editLocation();
                                                tLMethod_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tLMethod_channels_editLocation.channel = eq6Var.getMessagesController().i1(-eq6Var.p0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tLMethod_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                efVarArr[0].setOnCancelListener(new cw0(eq6Var, eq6Var.getConnectionsManager().sendRequest(tLMethod_channels_editLocation, new zi5(eq6Var, efVarArr, tL_messageMediaVenue, b9)), b8));
                                                eq6Var.showDialog(efVarArr[0]);
                                                break;
                                            } else {
                                                eq6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                eq6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        eq6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        fi7 fi7Var6 = this.M0;
                        if (fi7Var6 != null && b5 == 6) {
                            up6 up6Var4 = this.T;
                            up6Var4.R = fi7Var6;
                            up6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(cn.M(10.0f));
                            undoViewArr[i6].setTranslationZ(cn.M(5.0f));
                            FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = cn.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = l8c.dj;
                            n9c.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        zi0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        cq6Var.addView(this.navigationBarFadeView, mgf.e(i2, 0, 80));
                        baseSimpleGlass.k(cq6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new ud0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        uo9 uo9Var2 = this.V;
                        if (uo9Var2 != null) {
                            this.glassEngine.b(uo9Var2);
                        }
                        if (baseSimpleGlass.h != null && yxa.f()) {
                            this.h0 = new cy6(new np6(this, (byte) 2));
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
        ws5 ws5Var3 = new ws5(context, 1);
        this.s = ws5Var3;
        ws5Var3.setLayerType(i, null);
        ws5 ws5Var22 = this.s;
        ws5Var22.d = 4000L;
        ws5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, cn.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, mgf.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, cn.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        cq6Var.addView(this.e, mgf.c(-1.0f, -1));
        this.e.setOnTouchListener(new x72((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        n9c.s(this.f, l8c.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, mgf.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = l8c.R5;
        n9c.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(cn.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(xo6.M0(2131747745, null));
        TextView l3 = dg9.l(this.e, this.h, mgf.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l3;
        n9c.X(l3, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        this.e.addView(this.n, mgf.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new ew((byte) 26, context, (Object) this);
        io0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        no0 no0Var2 = new no0(getResourceProvider());
        no0Var2.e = new a00((byte) 23);
        no0Var2.f(-1, 553648127);
        no0Var2.e(0, 0);
        no0Var2.d(372454195, 0);
        float O2 = cn.O(8.0f);
        float f2 = -cn.O(0.6666667f);
        no0Var2.n = O2;
        no0Var2.r = f2;
        no0Var2.f = cn.O(0.55f);
        no0Var2.h = 0.0f;
        c22.q(no0Var2);
        c22.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        c22.r(cn.M(12.0f));
        this.c0 = c22;
        ew ewVar3 = this.U;
        up6 up6Var22 = new up6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = up6Var22;
        ewVar3.setAdapter(up6Var22);
        ew ewVar22 = this.U;
        di6 di6Var2 = new di6(1, false);
        this.Y = di6Var2;
        ewVar22.setLayoutManager(di6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        cq6Var.addView(this.U, mgf.e(i2, i2, 51));
        fi7Var = this.M0;
        if (fi7Var != null) {
            up6 up6Var32 = this.T;
            up6Var32.L = this.M0.k.media.address;
            up6Var32.Q();
        }
        this.U.setOnScrollListener(new rp6(this, b2));
        ((th3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new x44(this, context, (byte) 21));
        this.U.setOnItemClickListener(new io9(this) { // from class: lp6
            public final /* synthetic */ eq6 b;

            {
                this.b = this;
            }

            @Override // io9
            public final void d(int i62, View view2) {
                fi7 fi7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                eq6 eq6Var = this.b;
                switch (b62) {
                    case 0:
                        eq6Var.t0 = -1L;
                        byte b7 = eq6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (fi7Var62 = eq6Var.M0) != null && (!fi7Var62.O3() || b7 == 6)) {
                                    sc5 sc5Var = eq6Var.I;
                                    if (sc5Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                                        sc5Var.b(((sye) j).newCameraUpdateLatLngZoom(new lw5(geoPoint.lat, geoPoint._long), eq6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (eq6Var.P0 != null && eq6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = cn.c0(eq6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = cn.c0(eq6Var.D0.getLongitude());
                                        eq6Var.P0.b(tL_messageMediaGeo, eq6Var.Q0, true, 0, 0L);
                                        eq6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !eq6Var.getLocationController().i(eq6Var.p0) || eq6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !eq6Var.getLocationController().i(eq6Var.p0) || eq6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = eq6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof zp6) {
                                                    zp6 zp6Var = (zp6) I;
                                                    eq6Var.t0 = zp6Var.a;
                                                    if (eq6Var.u0) {
                                                        eq6Var.u0 = false;
                                                        eq6Var.Z0();
                                                    }
                                                    eq6Var.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zp6Var.e.a(), eq6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                eq6Var.P0.b((TLRPC.TL_messageMediaVenue) I, eq6Var.Q0, true, 0, 0L);
                                                eq6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!eq6Var.getLocationController().i(eq6Var.p0)) {
                                            eq6Var.K0(false);
                                            break;
                                        } else {
                                            eq6Var.getLocationController().k(eq6Var.p0);
                                            eq6Var.T.f();
                                            eq6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        eq6Var.K0(eq6Var.getLocationController().h(eq6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    eq6Var.getLocationController().k(eq6Var.p0);
                                    eq6Var.T.f();
                                    eq6Var.finishFragment();
                                    break;
                                }
                            } else {
                                sc5 sc5Var2 = eq6Var.I;
                                if (sc5Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = eq6Var.K0.geo_point;
                                    sc5Var2.b(((sye) j2).newCameraUpdateLatLngZoom(new lw5(geoPoint2.lat, geoPoint2._long), eq6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) eq6Var.T.I(i62)) != null) {
                            if (eq6Var.p0 != 0) {
                                ef[] efVarArr = {new ef(3, null, eq6Var.getParentActivity())};
                                TLMethod_channels_editLocation tLMethod_channels_editLocation = new TLMethod_channels_editLocation();
                                tLMethod_channels_editLocation.address = tL_messageMediaVenue.address;
                                tLMethod_channels_editLocation.channel = eq6Var.getMessagesController().i1(-eq6Var.p0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tLMethod_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                efVarArr[0].setOnCancelListener(new cw0(eq6Var, eq6Var.getConnectionsManager().sendRequest(tLMethod_channels_editLocation, new zi5(eq6Var, efVarArr, tL_messageMediaVenue, b9)), b8));
                                eq6Var.showDialog(efVarArr[0]);
                                break;
                            } else {
                                eq6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                eq6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        eq6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        cq6Var.addView(this.S, cq6Var.indexOfChild(this.U), mgf.e(i2, i2, 51));
        iw5 onCreateMapView2 = ((sye) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((wga) ((rq2) onCreateMapView2).b).setAlpha(0.0f);
        iw5 iw5Var2 = this.K;
        rq2 rq2Var2 = (rq2) iw5Var2;
        rq2Var2.c = new mp6(this, b);
        rq2Var2.d = new mp6(this, b2);
        rq2Var2.e = new np6(this, (byte) 7);
        new Thread(new op6(this, iw5Var2, b2)).start();
        fi7Var2 = this.M0;
        if (fi7Var2 != null) {
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        up6 up6Var;
        up6 up6Var2;
        if (i == j38.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == j38.E4) {
            this.n0 = false;
            up6 up6Var3 = this.T;
            if (up6Var3 != null) {
                up6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == j38.F4) {
            this.n0 = true;
            up6 up6Var4 = this.T;
            if (up6Var4 != null) {
                up6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == j38.M4) {
            up6 up6Var5 = this.T;
            if (up6Var5 != null) {
                up6Var5.f();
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
                fi7 fi7Var = (fi7) arrayList.get(i3);
                boolean O3 = fi7Var.O3();
                TLRPC.Message message = fi7Var.k;
                if (O3) {
                    j0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && km3.D(fi7.E0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    aj4 aj4Var = this.O;
                    if (aj4Var != null) {
                        aj4Var.z();
                        this.O = null;
                    }
                }
            }
            if (!z || (up6Var2 = this.T) == null) {
                return;
            }
            up6Var2.N(this.r0);
            return;
        }
        if (i == j38.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                fi7 fi7Var2 = (fi7) arrayList2.get(i4);
                if (fi7Var2.O3()) {
                    TLRPC.Message message2 = fi7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    zp6 zp6Var = (zp6) this.s0.f(peer != null ? fi7.F1(peer) : fi7.E0(message2));
                    if (zp6Var != null) {
                        rq6 h = getLocationController().h(longValue);
                        if (h == null || h.b != fi7Var2.i1()) {
                            TLRPC.Message message3 = fi7Var2.k;
                            zp6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            lw5 lw5Var = new lw5(geoPoint.lat, geoPoint._long);
                            zp6Var.e.b(lw5Var);
                            if (this.t0 == zp6Var.a) {
                                this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zp6Var.e.a()));
                            }
                            rc5 rc5Var = zp6Var.f;
                            if (rc5Var != null) {
                                rc5Var.a();
                                zp6Var.f.b(lw5Var);
                                int i5 = fi7Var2.k.media.heading;
                                if (i5 != 0) {
                                    zp6Var.f.c(i5);
                                    if (!zp6Var.g) {
                                        zp6Var.f.a.a(phe.b(R.drawable.map_pin_cone2));
                                        zp6Var.g = true;
                                    }
                                } else if (zp6Var.g) {
                                    zp6Var.f.c(0.0f);
                                    zp6Var.f.a.a(phe.b(R.drawable.map_pin_circle));
                                    zp6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (up6Var = this.T) != null) {
                up6Var.f();
                te9 te9Var = this.R;
                if (te9Var != null) {
                    te9Var.c(true);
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
            arrayList.add(new p9c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oj));
            i++;
        }
        arrayList.add(new p9c(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        c5b c5bVar = this.r;
        arrayList.add(new p9c(c5bVar != null ? c5bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.bj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.cj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hj));
        arrayList.add(new p9c(this.U, 393216, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Wi));
        arrayList.add(new p9c(this.U, 393216, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Zi));
        arrayList.add(new p9c(this.U, 393248, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Vi));
        arrayList.add(new p9c(this.U, 393248, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Yi));
        arrayList.add(new p9c(this.U, 196608, new Class[]{tq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return or2.h(getThemedColor(l8c.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final zp6 j0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = fi7.F1(message.from_id);
        mv6 mv6Var = this.s0;
        zp6 zp6Var = (zp6) mv6Var.f(F1);
        if (zp6Var == null) {
            zp6Var = new zp6();
            zp6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                zp6Var.c = getMessagesController().a2(Long.valueOf(zp6Var.b.from_id.user_id));
                zp6Var.a = zp6Var.b.from_id.user_id;
            } else {
                long E0 = fi7.E0(message);
                if (km3.D(E0)) {
                    zp6Var.c = getMessagesController().a2(Long.valueOf(E0));
                } else {
                    zp6Var.d = getMessagesController().N0(Long.valueOf(-E0));
                }
                zp6Var.a = E0;
            }
            P0(zp6Var);
            try {
                oo4 oo4Var = (oo4) ((sye) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                dz6 dz6Var = (dz6) oo4Var.b;
                dz6 dz6Var2 = (dz6) oo4Var.b;
                dz6Var.a = new LatLng(d, d2);
                Bitmap p0 = p0(zp6Var);
                if (p0 != null) {
                    dz6Var2.d = phe.a(p0);
                    dz6Var2.e = 0.5f;
                    dz6Var2.f = 0.8010882f;
                    zp6Var.e = this.I.a(oo4Var);
                    if (!uwc.D(zp6Var.c)) {
                        oo4 oo4Var2 = (oo4) ((sye) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((dz6) oo4Var2.b).a = new LatLng(d, d2);
                        dz6 dz6Var3 = (dz6) oo4Var2.b;
                        dz6Var3.r = true;
                        dz6Var3.e = 0.5f;
                        dz6Var3.f = 0.5f;
                        rc5 a = this.I.a(oo4Var2);
                        zp6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            zp6Var.f.a.a(phe.b(R.drawable.map_pin_cone2));
                            zp6Var.g = true;
                        } else {
                            a.c(0.0f);
                            zp6Var.f.a.a(phe.b(R.drawable.map_pin_circle));
                            zp6Var.g = false;
                        }
                    }
                    this.r0.add(zp6Var);
                    mv6Var.k(zp6Var.a, zp6Var);
                    rq6 h = getLocationController().h(this.p0);
                    if (zp6Var.a == getUserConfig().e() && h != null && zp6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        cz6 cz6Var = zp6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        cz6Var.getClass();
                        try {
                            dag dagVar = (dag) cz6Var.a;
                            Parcel R = dagVar.R();
                            j9e.b(R, latLng);
                            dagVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new su2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        } else {
            zp6Var.b = message;
            cz6 cz6Var2 = zp6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            cz6Var2.getClass();
            try {
                dag dagVar2 = (dag) cz6Var2.a;
                Parcel R2 = dagVar2.R();
                j9e.b(R2, latLng2);
                dagVar2.V(R2, 3);
                if (this.t0 == zp6Var.a) {
                    this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zp6Var.e.a()));
                }
            } catch (RemoteException e3) {
                uod.k(e3);
                return null;
            }
        }
        te9 te9Var = this.R;
        if (te9Var != null) {
            te9Var.c(true);
        }
        Z0();
        return zp6Var;
    }

    public final void k0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        b36 b36Var = this.mSystemInsets;
        int i = b36Var.b;
        int i2 = b36Var.d;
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
        uo9 uo9Var = this.V;
        if (uo9Var != null) {
            uo9Var.setClipToPadding(false);
            zi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            u0(false);
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = l8c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        uo9 uo9Var = this.V;
        if (uo9Var != null && uo9Var.getVisibility() == 0) {
            uo9 uo9Var2 = this.V;
            vn0.a(uo9Var2, canvas, rectF, uo9Var2, viewGroup);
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
            iw5 iw5Var = this.K;
            wga wgaVar = iw5Var != null ? (wga) ((rq2) iw5Var).b : null;
            if (wgaVar != null && wgaVar.getParent() == this.S && wgaVar.getVisibility() == 0 && wgaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && c6d.c(this.g0, this.S, rectF2)) {
                    if (wgaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (wgaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(wgaVar.getX(), wgaVar.getY(), wgaVar.getX() + wgaVar.getWidth(), wgaVar.getY() + wgaVar.getHeight());
                    this.h0.a(canvas, rectF2, wgaVar.getAlpha());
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
                paint.setAlpha(j38.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ew ewVar = this.U;
            vn0.a(ewVar, canvas2, rectF, ewVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        io0 io0Var = this.c0;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        ew ewVar = this.U;
        if (ewVar != null) {
            ewVar.invalidate();
        }
        if (this.I != null) {
            int i = cn.B(getThemedColor(l8c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((sye) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    aj4 aj4Var = this.O;
                    if (aj4Var != null) {
                        aj4Var.F(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                aj4 aj4Var2 = this.O;
                if (aj4Var2 != null) {
                    aj4Var2.F(-16777216);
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
                    int i = l8c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = xo6.M0(2131749186, null);
                    alertDialog$Builder.j(xo6.M0(2131751729, null), new mp6(this, (byte) 5));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        vof cffVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<pw5> asList = Arrays.asList(new ow5(), new nw5());
        ew5 onCreateCircleOptions = ((sye) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        pm2 pm2Var = (pm2) ((ei3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        pm2Var.getClass();
        pm2Var.a = latLng;
        double d = i;
        pm2 pm2Var2 = (pm2) ((ei3) onCreateCircleOptions).a;
        pm2Var2.b = d;
        if (A0()) {
            pm2Var2.d = -1771658281;
            pm2Var2.e = 476488663;
        } else {
            pm2Var2.d = -1774024971;
            pm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (pw5 pw5Var : asList) {
            if (pw5Var instanceof ow5) {
                arrayList.add(new db3(20.0f, (byte) 1));
            } else if (pw5Var instanceof nw5) {
                arrayList.add(new db3(20.0f, (byte) 0));
            }
        }
        pm2Var2.r = arrayList;
        pm2Var2.c = 2.0f;
        sc5 sc5Var = this.I;
        ct4 ct4Var = sc5Var.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            j9e.b(R, pm2Var2);
            Parcel Q = qyeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = mkf.b;
            byte b = 6;
            if (readStrongBinder == null) {
                cffVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                cffVar = queryLocalInterface instanceof vof ? (vof) queryLocalInterface : new cff(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            nm2 nm2Var = new nm2(cffVar);
            aj4 aj4Var = new aj4(sc5Var, nm2Var, z, b);
            sc5Var.c.put(nm2Var, aj4Var);
            this.O = aj4Var;
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        te9 te9Var = this.R;
        if (te9Var == null) {
            iw5 iw5Var = this.K;
            if (iw5Var == null || ((GLSurfaceView) ((rq2) iw5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            te9Var.a();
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
        getNotificationCenter().b(this, j38.s);
        j38.e().b(this, j38.E4);
        j38.e().b(this, j38.F4);
        j38.e().b(this, j38.M4);
        fi7 fi7Var = this.M0;
        if (fi7Var != null && fi7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, j38.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cy6 cy6Var = this.h0;
        if (cy6Var != null) {
            cy6Var.i = true;
            cy6Var.g = false;
            cy6Var.f();
            cy6Var.d = null;
            cy6Var.e = null;
            cy6Var.f = null;
        }
        j38.e().n(this, j38.E4);
        j38.e().n(this, j38.F4);
        j38.e().n(this, j38.M4);
        getNotificationCenter().n(this, j38.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, j38.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((b73) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            iw5 iw5Var = this.K;
            if (iw5Var != null) {
                ((rq2) iw5Var).y();
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        up6 up6Var = this.T;
        if (up6Var != null) {
            up6Var.F();
        }
        e82 e82Var = this.W;
        if (e82Var != null) {
            e82Var.F();
        }
        np6 np6Var = this.T0;
        if (np6Var != null) {
            cn.r(np6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zp6 zp6Var = (zp6) arrayList.get(i);
            ImageReceiver imageReceiver = zp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                zp6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        xh8 xh8Var;
        super.onLowMemory();
        iw5 iw5Var = this.K;
        if (iw5Var == null || !this.A0 || (xh8Var = (xh8) ((qv2) ((wga) ((rq2) iw5Var).b).b).a) == null) {
            return;
        }
        try {
            xof xofVar = (xof) xh8Var.c;
            xofVar.V(xofVar.R(), 6);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        iw5 iw5Var = this.K;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).A();
            } catch (Exception e) {
                tk4.g(e, true);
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
                ((b73) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                tk4.g(e2, true);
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
        iw5 iw5Var = this.K;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).B();
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        u0(true);
        if (q0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        np6 np6Var = this.T0;
        if (np6Var != null) {
            cn.r(np6Var);
            cn.h3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            c5b c5bVar = this.r;
            if (c5bVar == null || c5bVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(l8c.d5));
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((wga) ((rq2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((wga) ((rq2) this.K).b).getParent()).removeView((wga) ((rq2) this.K).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.S;
        if (b6Var != null) {
            b6Var.addView((wga) ((rq2) this.K).b, 0, mgf.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((wga) ((rq2) this.K).b, 0, mgf.e(-1, -1, 51));
        }
    }

    public final Bitmap p0(zp6 zp6Var) {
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
                le0 le0Var = new le0((h8c) null);
                TLRPC.User user = zp6Var.c;
                if (user != null) {
                    le0Var.q(user);
                } else {
                    TLRPC.Chat chat = zp6Var.d;
                    if (chat != null) {
                        le0Var.p(chat);
                    }
                }
                canvas.translate(cn.M(6.0f), cn.M(6.0f));
                le0Var.setBounds(0, 0, cn.M(50.0f), cn.M(50.0f));
                le0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = zp6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : zp6Var.h.m();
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
                tk4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof fx1;
    }

    public final void r0(ArrayList arrayList) {
        gw5 onCreateLatLngBoundsBuilder = this.q0 ? ((sye) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((up4) onCreateLatLngBoundsBuilder).C(new lw5(geoPoint.lat, geoPoint._long));
                }
                j0(message);
                if (this.c.getVisibility() != 8 && fi7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new so4((Object) this, (byte) 23)).start();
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
                    up4 up4Var = (up4) onCreateLatLngBoundsBuilder;
                    lw5 a = up4Var.v().a();
                    lw5 H0 = H0(a, 100.0d, 100.0d);
                    up4Var.C(H0(a, -100.0d, -100.0d));
                    up4Var.C(H0);
                    qc5 v = up4Var.v();
                    if (arrayList.size() > 1) {
                        try {
                            dw5 newCameraUpdateLatLngBounds = ((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(v, cn.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            tk4.g(e, true);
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
                zp6 zp6Var = (zp6) arrayList2.get(i2);
                rc5 rc5Var = zp6Var.e;
                if (rc5Var != null && (message = zp6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(rc5Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new lw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    gw5 onCreateLatLngBoundsBuilder = ((sye) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        lw5 lw5Var = (lw5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((up4) onCreateLatLngBoundsBuilder).C(lw5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = lw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = lw5Var.b;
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
                                tk4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            tk4.g(e, z2);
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
                        up4 up4Var = (up4) onCreateLatLngBoundsBuilder;
                        up4Var.C(new lw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        up4Var.C(new lw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((up4) onCreateLatLngBoundsBuilder).v(), cn.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    public final void u0(boolean z) {
        if (this.U != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = yz6.y(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = yz6.y(73.0f, measuredHeight, i);
                } else {
                    this.R0 = yz6.y(66.0f, measuredHeight, i);
                }
                xp6 xp6Var = this.U0;
                if (xp6Var != null && xp6Var.X(8) > 0) {
                    this.R0 -= cn.M(200.0f);
                }
                this.f0 = cn.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = cn.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((wga) ((rq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    sc5 sc5Var = this.I;
                    if (sc5Var != null) {
                        sc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
                    }
                    ((wga) ((rq2) this.K).b).setLayoutParams(layoutParams2);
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
                this.U.post(new kz1(this, i2, b2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final int w0() {
        return cn.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return cn.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(fi7.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            r0(arrayList);
        }
        if (km3.y(this.p0)) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.p0));
            if (hh2.T(N0) && !N0.megagroup) {
                return false;
            }
        }
        TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
        long E0 = fi7.E0(this.M0.k);
        tLMethod_messages_getRecentLocations.peer = getMessagesController().m1(E0);
        tLMethod_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new xz2(this, E0, (byte) 1));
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
