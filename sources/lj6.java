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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class lj6 extends e implements kv7 {
    public Location A0;
    public int B0;
    public bs2 C0;
    public p65 D0;
    public boolean E;
    public boolean E0;
    public q65 F;
    public xp5 F0;
    public zp5 G;
    public ti6 G0;
    public eq5 H;
    public TLRPC.TL_channelLocation H0;
    public zp5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public xa7 J0;
    public float K;
    public boolean K0;
    public oq4 L;
    public boolean L0;
    public double M;
    public hj6 M0;
    public boolean N;
    public final byte N0;
    public d69 O;
    public int O0;
    public b6 P;
    public fj6 P0;
    public bj6 Q;
    public ui6 Q0;
    public cv R;
    public ej6 R0;
    public ag9 S;
    public sb5 S0;
    public f62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public lb6 V;
    public boolean V0;
    public fva W;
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
    public fva d;
    public TextureView d0;
    public LinearLayout e;
    public ar6 e0;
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
    public final ro6 p0;
    public long q0;
    public fva r;
    public boolean r0;
    public sm5 s;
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
    public lj6(int i) {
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
        this.p0 = new ro6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (bm.q.x - a.getCurrentActionBarHeight()) - bm.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        bm.b0();
    }

    public static hq5 A0(hq5 hq5Var, double d, double d2) {
        double d3 = hq5Var.a;
        return new hq5(d3 + Math.toDegrees(d / 6366198.0d), hq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        eq5 eq5Var = this.H;
        if (eq5Var == null || (gLSurfaceView = (GLSurfaceView) ((mo2) eq5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new x76(this, gLSurfaceView, (byte) 14));
        return true;
    }

    public final void C0(gj6 gj6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (gj6Var == null || (message = gj6Var.b) == null) {
            xa7 xa7Var = this.J0;
            if (xa7Var != null) {
                TLRPC.GeoPoint geoPoint = xa7Var.k.media.geo;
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
                zf4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void D0(final boolean z) {
        if (this.M0 == null || k0() || getParentActivity() == null || this.z0 == null || !h0()) {
            return;
        }
        final TLRPC.User X1 = ri3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(dk.B(getParentActivity(), z, X1, new pl7() { // from class: wi6
            @Override // pl7
            public final void a(int i) {
                boolean z2 = z;
                lj6.this.x0(i, X1, z2);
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
            j7a j7aVar = (j7a) ((mo2) this.H).b;
            TextureView textureView2 = (TextureView) m0(j7aVar, TextureView.class);
            this.d0 = textureView2;
            ar6 ar6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) m0(j7aVar, SurfaceView.class) : null;
            if (ar6Var.d != surfaceView2) {
                ar6Var.d = surfaceView2;
                ar6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof ij6)) {
                    this.d0.setSurfaceTextureListener(new ij6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof ij6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new ij6(this, surfaceTextureListener2));
    }

    public final void F0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        gj6 gj6Var = (gj6) this.p0.f(getUserConfig().e());
        yj6 h = getLocationController().h(this.m0);
        if (gj6Var != null && h != null && gj6Var.b.id == h.b) {
            hq5 hq5Var = new hq5(location.getLatitude(), location.getLongitude());
            gj6Var.e.b(hq5Var);
            p65 p65Var = gj6Var.f;
            if (p65Var != null) {
                p65Var.b(hq5Var);
            }
            if (this.q0 == gj6Var.a) {
                this.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gj6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            hq5 hq5Var2 = new hq5(location.getLatitude(), location.getLongitude());
            bj6 bj6Var = this.Q;
            if (bj6Var != null) {
                bj6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(hq5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(hq5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        d69 d69Var = this.O;
        if (d69Var != null) {
            d69Var.c(true);
        }
        oq4 oq4Var = this.L;
        if (oq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            hk2 hk2Var = (hk2) oq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            hk2Var.getClass();
            try {
                u1f u1fVar = (u1f) hk2Var.a;
                Parcel R = u1fVar.R();
                zvd.b(R, latLng);
                u1fVar.V(R, 3);
            } catch (RemoteException e) {
                oad.g(e);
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
        c.q(g4e.l(getResourceProvider()));
        c.s(bm.M(23.0f));
        c.r(bm.M(6.0f));
        view.setBackground(c);
        h9f.a(view);
    }

    public final void H0(xa7 xa7Var) {
        this.J0 = xa7Var;
        this.m0 = xa7.B0(xa7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(gj6 gj6Var) {
        if (gj6Var.h == null) {
            TLRPC.User user = gj6Var.c;
            TLRPC.Chat chat = gj6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            ad0 ad0Var = new ad0((rxb) null);
            if (user != null) {
                ad0Var.q(user);
            } else {
                ad0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new s64(this, gj6Var, (byte) 20);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, ad0Var, null);
            gj6Var.h = imageReceiver;
        }
    }

    public final void J0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = bm.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = zj6.e(this.z0);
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
        d69 d69Var = this.O;
        if (d69Var != null) {
            d69Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(f73.h).setDuration(420L).withEndAction(new vkc((byte) 24, this, z)).start();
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
                bs2Var = new bs2(new ti6(this, (byte) 3));
                this.C0 = bs2Var;
            } catch (Exception e) {
                zf4.g(e, true);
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
            zf4.g(e2, true);
        }
    }

    public final void M0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            xp5 onCreateLocationRequest = ((jp3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((m65) onCreateLocationRequest).c();
            ((m65) this.F0).b();
            ((m65) this.F0).a();
            this.G0 = new ti6(this, (byte) 2);
        }
        try {
            ((jp3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            zf4.g(e, true);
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
            zf4.g(e, true);
        }
    }

    public final void O0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        bh9 M = this.R.M(0);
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
            eq5 eq5Var = this.H;
            if (i2 <= 0) {
                if (((j7a) ((mo2) eq5Var).b).getVisibility() == 0) {
                    ((j7a) ((mo2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((j7a) ((mo2) eq5Var).b).getVisibility() == 4) {
                ((j7a) ((mo2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((j7a) ((mo2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((a37.x(53.0f, i2 - this.h0, bm.M(46.0f) + oh0.h(this.mSystemInsets.b)) - bm.M(7.0f)) / bm.M(48.0f));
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
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((j7a) ((mo2) this.H).b).getLayoutParams()) == null || layoutParams.height == q0()) {
                return;
            }
            layoutParams.height = q0();
            q65 q65Var = this.F;
            if (q65Var != null) {
                q65Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
            }
            ((j7a) ((mo2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void P0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        ag9 ag9Var = this.S;
        if (!z) {
            ag9Var.setEmptyView(this.e);
            return;
        }
        ag9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void Q0() {
        eq5 eq5Var;
        b6 b6Var;
        ar6 ar6Var = this.e0;
        if (ar6Var == null || (eq5Var = this.H) == null) {
            return;
        }
        j7a j7aVar = (j7a) ((mo2) eq5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && j7aVar.getParent() != null && j7aVar.getVisibility() == 0;
        if (ar6Var.g != z) {
            ar6Var.g = z;
            if (z) {
                ar6Var.c();
            } else {
                ar6Var.f();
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
            p65 p65Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (p65Var == null) {
                vl4 vl4Var = (vl4) ((oef) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((ur6) vl4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                ur6 ur6Var = (ur6) vl4Var.b;
                ur6Var.r = true;
                ur6Var.e = 0.5f;
                ur6Var.f = 0.5f;
                ur6Var.d = v3e.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(vl4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                tr6 tr6Var = p65Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                tr6Var.getClass();
                try {
                    xwf xwfVar = (xwf) tr6Var.a;
                    Parcel R = xwfVar.R();
                    zvd.b(R, latLng);
                    xwfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new ks2(e);
                }
            }
            p65 p65Var2 = this.D0;
            if (p65Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    p65Var2.a.a(v3e.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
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
            TLRPC.Message message = ((gj6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.h5));
        hashSet.add(Integer.valueOf(vxb.U6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.Bi));
        hashSet.add(Integer.valueOf(vxb.Xi));
        hashSet.add(Integer.valueOf(vxb.aj));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.qj));
        hashSet.add(Integer.valueOf(vxb.oj));
        hashSet.add(Integer.valueOf(vxb.pj));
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
        xa7 xa7Var;
        xa7 xa7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        bj6 bj6Var = this.Q;
        if (bj6Var != null) {
            bj6Var.F();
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
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zi6(this));
        eva D = this.simpleActionBar.D();
        fva a = D.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, fi6.M0(2131748408, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, fi6.M0(2131745588, null));
        this.d.e(4, R.drawable.msg_hybrid, fi6.M0(2131748996, null));
        this.d.setContentDescription(fi6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(fi6.M0(2131752179, null));
        } else {
            xa7 xa7Var3 = this.J0;
            if (xa7Var3 == null) {
                this.simpleActionBar.setTitle(fi6.M0(2131745090, null));
                if (b5 != 4) {
                    fva a2 = D.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new y20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(fi6.M0(2131745476, null));
                    this.r.setContentDescription(fi6.M0(2131745476, null));
                }
            } else if (xa7Var3.E3()) {
                this.simpleActionBar.setTitle(fi6.M0(2131753951, null));
                fva a3 = D.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, fi6.M0(2131750424, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(fi6.M0(2131752179, null));
                    } else {
                        this.simpleActionBar.setTitle(fi6.M0(2131745038, null));
                    }
                }
                if (b5 != 3) {
                    fva a4 = D.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, fi6.M0(2131747438, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, fi6.M0(2131745246, null));
                    }
                    this.W.setContentDescription(fi6.M0(2131754834, null));
                }
            }
        }
        FrameLayout jj6Var = new jj6(this, context);
        this.fragmentView = jj6Var;
        int i3 = vxb.b5;
        xyb.h(i3, getResourceProvider(), jj6Var);
        this.h0 = bm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new mc1(t0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, x2f.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = x2f.e(-1, -2, 83);
        e.bottomMargin = bm.M(1.0f) + bm.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            G0(textView);
            xyb.X(textView, vxb.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, x2f.e(-2, 58, 1));
            textView.setText(fi6.M0(2131747437, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: pi6
                public final /* synthetic */ lj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q65 q65Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    lj6 lj6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            lj6Var.q0 = -1L;
                            lj6Var.K0 = true;
                            if (lj6Var.n0()) {
                                lj6Var.r0 = true;
                                lj6Var.K0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (lj6Var.getParentActivity() != null && lj6Var.z0 != null && lj6Var.h0() && lj6Var.F != null) {
                                sm5 sm5Var = lj6Var.s;
                                if (sm5Var != null) {
                                    sm5Var.f(true);
                                }
                                ij7.e1().edit().putInt("proximityhint", 3).commit();
                                yj6 h = lj6Var.getLocationController().h(lj6Var.m0);
                                if (lj6Var.y) {
                                    lj6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    lj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    oq4 oq4Var = lj6Var.L;
                                    if (oq4Var != null) {
                                        oq4Var.B();
                                        lj6Var.L = null;
                                    }
                                    lj6Var.y = true;
                                    lj6Var.s0().k(0L, 25, 0, null, new ui6(lj6Var, b8), new x76(lj6Var, h, (byte) 15));
                                    break;
                                } else {
                                    oq4 oq4Var2 = lj6Var.L;
                                    byte b10 = 6;
                                    if (oq4Var2 == null) {
                                        lj6Var.i0(500);
                                    } else {
                                        hk2 hk2Var = (hk2) oq4Var2.b;
                                        hk2Var.getClass();
                                        try {
                                            u1f u1fVar = (u1f) hk2Var.a;
                                            Parcel Q = u1fVar.Q(u1fVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            lj6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            oad.g(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = ri3.D(lj6Var.m0) ? lj6Var.getMessagesController().X1(Long.valueOf(lj6Var.m0)) : null;
                                    Activity parentActivity = lj6Var.getParentActivity();
                                    ti6 ti6Var = new ti6(lj6Var, b10);
                                    s64 s64Var = new s64(lj6Var, X1, (byte) 21);
                                    ui6 ui6Var = new ui6(lj6Var, b7);
                                    d69 d69Var = new d69(parentActivity);
                                    d69Var.a = null;
                                    d69Var.d = -1;
                                    d69Var.e = false;
                                    d69Var.f = false;
                                    d69Var.h = null;
                                    d69Var.n = new Rect();
                                    d69Var.x = true;
                                    d69Var.G = f73.h;
                                    d69Var.setWillNotDraw(false);
                                    d69Var.R = ui6Var;
                                    d69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    xyb.x(d69Var, mutate, vxb.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    d69Var.y = i4;
                                    z59 z59Var = new z59(d69Var.getContext());
                                    d69Var.w = z59Var;
                                    z59Var.setBackgroundDrawable(mutate);
                                    z59Var.setPadding(i4, (bm.M(8.0f) + rect.top) - 1, i4, 0);
                                    z59Var.setVisibility(4);
                                    d69Var.addView(z59Var, 0, x2f.e(-1, -2, 80));
                                    fi6.l();
                                    d69Var.P = fi6.g0.booleanValue();
                                    d69Var.N = X1;
                                    d69Var.J = ti6Var;
                                    ly7 ly7Var = new ly7(parentActivity, null);
                                    d69Var.H = ly7Var;
                                    ly7Var.setTextOffset(bm.M(10.0f));
                                    ly7Var.setItemCount(5);
                                    ly7 ly7Var2 = new ly7(parentActivity, null);
                                    d69Var.I = ly7Var2;
                                    ly7Var2.setItemCount(5);
                                    ly7Var2.setTextOffset(-bm.M(10.0f));
                                    a69 a69Var = new a69(d69Var, parentActivity);
                                    d69Var.Q = a69Var;
                                    a69Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    a69Var.addView(frameLayout2, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(fi6.M0(2131748474, null));
                                    zu2.s(textView2, vxb.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new y52((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    a69Var.addView(linearLayout, x2f.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    d69Var.L = textView3;
                                    b69 b69Var = new b69(parentActivity);
                                    d69Var.K = b69Var;
                                    linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
                                    ly7Var.setFormatter(new y59(d69Var, (byte) 0));
                                    ly7Var.setMinValue(0);
                                    ly7Var.setMaxValue(10);
                                    ly7Var.setWrapSelectorWheel(false);
                                    ly7Var.setTextOffset(bm.M(20.0f));
                                    y59 y59Var = new y59(d69Var, (byte) 1);
                                    ly7Var.setOnValueChangedListener(y59Var);
                                    ly7Var2.setMinValue(0);
                                    ly7Var2.setMaxValue(10);
                                    ly7Var2.setWrapSelectorWheel(false);
                                    ly7Var2.setTextOffset(-bm.M(20.0f));
                                    linearLayout.addView(ly7Var2, x2f.l(0.5f, 0, ov7.s4));
                                    ly7Var2.setFormatter(new y59(d69Var, (byte) 2));
                                    ly7Var2.setOnValueChangedListener(y59Var);
                                    ly7Var.setValue(0);
                                    ly7Var2.setValue(6);
                                    a69Var.addView(frameLayout3, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                    b69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    b69Var.setGravity(17);
                                    xyb.X(b69Var, vxb.Bi, null);
                                    b69Var.setTextSize(1, 14.0f);
                                    b69Var.setMaxLines(2);
                                    b69Var.setTypeface(bm.o());
                                    b69Var.setBackgroundDrawable(nxb.f(vxb.xi, 4.0f));
                                    frameLayout3.addView(b69Var, x2f.c(48.0f, -1));
                                    b69Var.setOnClickListener(new gy8(d69Var, s64Var, (byte) 2));
                                    textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    xyb.X(textView3, vxb.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, x2f.c(48.0f, -1));
                                    z59Var.addView(a69Var, x2f.e(-1, -2, 51));
                                    lj6Var.O = d69Var;
                                    ((FrameLayout) lj6Var.fragmentView).addView(d69Var, x2f.c(-1.0f, -1));
                                    d69 d69Var2 = lj6Var.O;
                                    d69Var2.r = false;
                                    AnimatorSet animatorSet = d69Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        d69Var2.s = null;
                                    }
                                    z59 z59Var2 = d69Var2.w;
                                    Point point = bm.q;
                                    z59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (d69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!d69Var2.r) {
                                        z59Var2.setVisibility(0);
                                        if (d69Var2.x) {
                                            d69Var2.setLayerType(2, null);
                                        }
                                        z59Var2.setTranslationY(z59Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        d69Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(z59Var2, (Property<z59, Float>) View.TRANSLATION_Y, 0.0f));
                                        d69Var2.s.setDuration(400L);
                                        d69Var2.s.setStartDelay(20L);
                                        d69Var2.s.setInterpolator(d69Var2.G);
                                        d69Var2.s.addListener(new c69(d69Var2, b9));
                                        ov7.e().k(101, 512);
                                        d69Var2.s.start();
                                    }
                                    d69Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                lj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = lj6Var.N0;
                            Activity parentActivity2 = lj6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (lj6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lj6Var.getParentActivity());
                                    int i5 = vxb.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, lj6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, lj6Var.getResourceProvider());
                                    SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746946, null));
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = V2;
                                    alertDialog$Builder.g(fi6.M0(2131746942, null), new ti6(lj6Var, b7));
                                    alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                    lj6Var.showDialog(deVar);
                                    break;
                                }
                            } else if (lj6Var.h0() || b11 == 3) {
                                if ((lj6Var.J0 != null && b11 != 3) || lj6Var.H0 != null) {
                                    if (lj6Var.z0 != null && (q65Var = lj6Var.F) != null) {
                                        q65Var.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude()), lj6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (lj6Var.z0 != null && lj6Var.F != null) {
                                    ImageView imageView = lj6Var.a;
                                    int i6 = vxb.ej;
                                    xyb.s(imageView, i6, lj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    lj6Var.a.setTag(Integer.valueOf(i6));
                                    lj6Var.Q.L(null);
                                    lj6Var.K0 = false;
                                    lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        sva titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            rm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(g4e.l(getResourceProvider()));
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
        int i4 = vxb.ej;
        rxb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(fi6.M0(2131754826, null));
        this.Y.addView(this.a, x2f.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: pi6
            public final /* synthetic */ lj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q65 q65Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                lj6 lj6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        lj6Var.q0 = -1L;
                        lj6Var.K0 = true;
                        if (lj6Var.n0()) {
                            lj6Var.r0 = true;
                            lj6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lj6Var.getParentActivity() != null && lj6Var.z0 != null && lj6Var.h0() && lj6Var.F != null) {
                            sm5 sm5Var = lj6Var.s;
                            if (sm5Var != null) {
                                sm5Var.f(true);
                            }
                            ij7.e1().edit().putInt("proximityhint", 3).commit();
                            yj6 h = lj6Var.getLocationController().h(lj6Var.m0);
                            if (lj6Var.y) {
                                lj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                oq4 oq4Var = lj6Var.L;
                                if (oq4Var != null) {
                                    oq4Var.B();
                                    lj6Var.L = null;
                                }
                                lj6Var.y = true;
                                lj6Var.s0().k(0L, 25, 0, null, new ui6(lj6Var, b8), new x76(lj6Var, h, (byte) 15));
                                break;
                            } else {
                                oq4 oq4Var2 = lj6Var.L;
                                byte b10 = 6;
                                if (oq4Var2 == null) {
                                    lj6Var.i0(500);
                                } else {
                                    hk2 hk2Var = (hk2) oq4Var2.b;
                                    hk2Var.getClass();
                                    try {
                                        u1f u1fVar = (u1f) hk2Var.a;
                                        Parcel Q = u1fVar.Q(u1fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lj6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        oad.g(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ri3.D(lj6Var.m0) ? lj6Var.getMessagesController().X1(Long.valueOf(lj6Var.m0)) : null;
                                Activity parentActivity = lj6Var.getParentActivity();
                                ti6 ti6Var = new ti6(lj6Var, b10);
                                s64 s64Var = new s64(lj6Var, X1, (byte) 21);
                                ui6 ui6Var = new ui6(lj6Var, b7);
                                d69 d69Var = new d69(parentActivity);
                                d69Var.a = null;
                                d69Var.d = -1;
                                d69Var.e = false;
                                d69Var.f = false;
                                d69Var.h = null;
                                d69Var.n = new Rect();
                                d69Var.x = true;
                                d69Var.G = f73.h;
                                d69Var.setWillNotDraw(false);
                                d69Var.R = ui6Var;
                                d69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                xyb.x(d69Var, mutate, vxb.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                d69Var.y = i42;
                                z59 z59Var = new z59(d69Var.getContext());
                                d69Var.w = z59Var;
                                z59Var.setBackgroundDrawable(mutate);
                                z59Var.setPadding(i42, (bm.M(8.0f) + rect.top) - 1, i42, 0);
                                z59Var.setVisibility(4);
                                d69Var.addView(z59Var, 0, x2f.e(-1, -2, 80));
                                fi6.l();
                                d69Var.P = fi6.g0.booleanValue();
                                d69Var.N = X1;
                                d69Var.J = ti6Var;
                                ly7 ly7Var = new ly7(parentActivity, null);
                                d69Var.H = ly7Var;
                                ly7Var.setTextOffset(bm.M(10.0f));
                                ly7Var.setItemCount(5);
                                ly7 ly7Var2 = new ly7(parentActivity, null);
                                d69Var.I = ly7Var2;
                                ly7Var2.setItemCount(5);
                                ly7Var2.setTextOffset(-bm.M(10.0f));
                                a69 a69Var = new a69(d69Var, parentActivity);
                                d69Var.Q = a69Var;
                                a69Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                a69Var.addView(frameLayout2, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(fi6.M0(2131748474, null));
                                zu2.s(textView2, vxb.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                a69Var.addView(linearLayout, x2f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                d69Var.L = textView3;
                                b69 b69Var = new b69(parentActivity);
                                d69Var.K = b69Var;
                                linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var.setFormatter(new y59(d69Var, (byte) 0));
                                ly7Var.setMinValue(0);
                                ly7Var.setMaxValue(10);
                                ly7Var.setWrapSelectorWheel(false);
                                ly7Var.setTextOffset(bm.M(20.0f));
                                y59 y59Var = new y59(d69Var, (byte) 1);
                                ly7Var.setOnValueChangedListener(y59Var);
                                ly7Var2.setMinValue(0);
                                ly7Var2.setMaxValue(10);
                                ly7Var2.setWrapSelectorWheel(false);
                                ly7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(ly7Var2, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var2.setFormatter(new y59(d69Var, (byte) 2));
                                ly7Var2.setOnValueChangedListener(y59Var);
                                ly7Var.setValue(0);
                                ly7Var2.setValue(6);
                                a69Var.addView(frameLayout3, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                b69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                b69Var.setGravity(17);
                                xyb.X(b69Var, vxb.Bi, null);
                                b69Var.setTextSize(1, 14.0f);
                                b69Var.setMaxLines(2);
                                b69Var.setTypeface(bm.o());
                                b69Var.setBackgroundDrawable(nxb.f(vxb.xi, 4.0f));
                                frameLayout3.addView(b69Var, x2f.c(48.0f, -1));
                                b69Var.setOnClickListener(new gy8(d69Var, s64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                xyb.X(textView3, vxb.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, x2f.c(48.0f, -1));
                                z59Var.addView(a69Var, x2f.e(-1, -2, 51));
                                lj6Var.O = d69Var;
                                ((FrameLayout) lj6Var.fragmentView).addView(d69Var, x2f.c(-1.0f, -1));
                                d69 d69Var2 = lj6Var.O;
                                d69Var2.r = false;
                                AnimatorSet animatorSet = d69Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    d69Var2.s = null;
                                }
                                z59 z59Var2 = d69Var2.w;
                                Point point = bm.q;
                                z59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (d69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!d69Var2.r) {
                                    z59Var2.setVisibility(0);
                                    if (d69Var2.x) {
                                        d69Var2.setLayerType(2, null);
                                    }
                                    z59Var2.setTranslationY(z59Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    d69Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(z59Var2, (Property<z59, Float>) View.TRANSLATION_Y, 0.0f));
                                    d69Var2.s.setDuration(400L);
                                    d69Var2.s.setStartDelay(20L);
                                    d69Var2.s.setInterpolator(d69Var2.G);
                                    d69Var2.s.addListener(new c69(d69Var2, b9));
                                    ov7.e().k(101, 512);
                                    d69Var2.s.start();
                                }
                                d69Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            lj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = lj6Var.N0;
                        Activity parentActivity2 = lj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lj6Var.getParentActivity());
                                int i5 = vxb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, lj6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746946, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(fi6.M0(2131746942, null), new ti6(lj6Var, b7));
                                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                lj6Var.showDialog(deVar);
                                break;
                            }
                        } else if (lj6Var.h0() || b11 == 3) {
                            if ((lj6Var.J0 != null && b11 != 3) || lj6Var.H0 != null) {
                                if (lj6Var.z0 != null && (q65Var = lj6Var.F) != null) {
                                    q65Var.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude()), lj6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (lj6Var.z0 != null && lj6Var.F != null) {
                                ImageView imageView4 = lj6Var.a;
                                int i6 = vxb.ej;
                                xyb.s(imageView4, i6, lj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lj6Var.a.setTag(Integer.valueOf(i6));
                                lj6Var.Q.L(null);
                                lj6Var.K0 = false;
                                lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude())));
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
        xyb.X(this.b, vxb.xi, this.resourceProvider);
        this.b.setTypeface(bm.o());
        this.b.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.b.setText(fi6.M0(2131748462, null));
        this.Y.addView(this.b, x2f.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: pi6
            public final /* synthetic */ lj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q65 q65Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                lj6 lj6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        lj6Var.q0 = -1L;
                        lj6Var.K0 = true;
                        if (lj6Var.n0()) {
                            lj6Var.r0 = true;
                            lj6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lj6Var.getParentActivity() != null && lj6Var.z0 != null && lj6Var.h0() && lj6Var.F != null) {
                            sm5 sm5Var = lj6Var.s;
                            if (sm5Var != null) {
                                sm5Var.f(true);
                            }
                            ij7.e1().edit().putInt("proximityhint", 3).commit();
                            yj6 h = lj6Var.getLocationController().h(lj6Var.m0);
                            if (lj6Var.y) {
                                lj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                oq4 oq4Var = lj6Var.L;
                                if (oq4Var != null) {
                                    oq4Var.B();
                                    lj6Var.L = null;
                                }
                                lj6Var.y = true;
                                lj6Var.s0().k(0L, 25, 0, null, new ui6(lj6Var, b8), new x76(lj6Var, h, (byte) 15));
                                break;
                            } else {
                                oq4 oq4Var2 = lj6Var.L;
                                byte b10 = 6;
                                if (oq4Var2 == null) {
                                    lj6Var.i0(500);
                                } else {
                                    hk2 hk2Var = (hk2) oq4Var2.b;
                                    hk2Var.getClass();
                                    try {
                                        u1f u1fVar = (u1f) hk2Var.a;
                                        Parcel Q = u1fVar.Q(u1fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lj6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        oad.g(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ri3.D(lj6Var.m0) ? lj6Var.getMessagesController().X1(Long.valueOf(lj6Var.m0)) : null;
                                Activity parentActivity = lj6Var.getParentActivity();
                                ti6 ti6Var = new ti6(lj6Var, b10);
                                s64 s64Var = new s64(lj6Var, X1, (byte) 21);
                                ui6 ui6Var = new ui6(lj6Var, b7);
                                d69 d69Var = new d69(parentActivity);
                                d69Var.a = null;
                                d69Var.d = -1;
                                d69Var.e = false;
                                d69Var.f = false;
                                d69Var.h = null;
                                d69Var.n = new Rect();
                                d69Var.x = true;
                                d69Var.G = f73.h;
                                d69Var.setWillNotDraw(false);
                                d69Var.R = ui6Var;
                                d69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                xyb.x(d69Var, mutate, vxb.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                d69Var.y = i42;
                                z59 z59Var = new z59(d69Var.getContext());
                                d69Var.w = z59Var;
                                z59Var.setBackgroundDrawable(mutate);
                                z59Var.setPadding(i42, (bm.M(8.0f) + rect.top) - 1, i42, 0);
                                z59Var.setVisibility(4);
                                d69Var.addView(z59Var, 0, x2f.e(-1, -2, 80));
                                fi6.l();
                                d69Var.P = fi6.g0.booleanValue();
                                d69Var.N = X1;
                                d69Var.J = ti6Var;
                                ly7 ly7Var = new ly7(parentActivity, null);
                                d69Var.H = ly7Var;
                                ly7Var.setTextOffset(bm.M(10.0f));
                                ly7Var.setItemCount(5);
                                ly7 ly7Var2 = new ly7(parentActivity, null);
                                d69Var.I = ly7Var2;
                                ly7Var2.setItemCount(5);
                                ly7Var2.setTextOffset(-bm.M(10.0f));
                                a69 a69Var = new a69(d69Var, parentActivity);
                                d69Var.Q = a69Var;
                                a69Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                a69Var.addView(frameLayout2, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(fi6.M0(2131748474, null));
                                zu2.s(textView22, vxb.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                a69Var.addView(linearLayout, x2f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                d69Var.L = textView3;
                                b69 b69Var = new b69(parentActivity);
                                d69Var.K = b69Var;
                                linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var.setFormatter(new y59(d69Var, (byte) 0));
                                ly7Var.setMinValue(0);
                                ly7Var.setMaxValue(10);
                                ly7Var.setWrapSelectorWheel(false);
                                ly7Var.setTextOffset(bm.M(20.0f));
                                y59 y59Var = new y59(d69Var, (byte) 1);
                                ly7Var.setOnValueChangedListener(y59Var);
                                ly7Var2.setMinValue(0);
                                ly7Var2.setMaxValue(10);
                                ly7Var2.setWrapSelectorWheel(false);
                                ly7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(ly7Var2, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var2.setFormatter(new y59(d69Var, (byte) 2));
                                ly7Var2.setOnValueChangedListener(y59Var);
                                ly7Var.setValue(0);
                                ly7Var2.setValue(6);
                                a69Var.addView(frameLayout3, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                b69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                b69Var.setGravity(17);
                                xyb.X(b69Var, vxb.Bi, null);
                                b69Var.setTextSize(1, 14.0f);
                                b69Var.setMaxLines(2);
                                b69Var.setTypeface(bm.o());
                                b69Var.setBackgroundDrawable(nxb.f(vxb.xi, 4.0f));
                                frameLayout3.addView(b69Var, x2f.c(48.0f, -1));
                                b69Var.setOnClickListener(new gy8(d69Var, s64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                xyb.X(textView3, vxb.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, x2f.c(48.0f, -1));
                                z59Var.addView(a69Var, x2f.e(-1, -2, 51));
                                lj6Var.O = d69Var;
                                ((FrameLayout) lj6Var.fragmentView).addView(d69Var, x2f.c(-1.0f, -1));
                                d69 d69Var2 = lj6Var.O;
                                d69Var2.r = false;
                                AnimatorSet animatorSet = d69Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    d69Var2.s = null;
                                }
                                z59 z59Var2 = d69Var2.w;
                                Point point = bm.q;
                                z59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (d69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!d69Var2.r) {
                                    z59Var2.setVisibility(0);
                                    if (d69Var2.x) {
                                        d69Var2.setLayerType(2, null);
                                    }
                                    z59Var2.setTranslationY(z59Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    d69Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(z59Var2, (Property<z59, Float>) View.TRANSLATION_Y, 0.0f));
                                    d69Var2.s.setDuration(400L);
                                    d69Var2.s.setStartDelay(20L);
                                    d69Var2.s.setInterpolator(d69Var2.G);
                                    d69Var2.s.addListener(new c69(d69Var2, b9));
                                    ov7.e().k(101, 512);
                                    d69Var2.s.start();
                                }
                                d69Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            lj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = lj6Var.N0;
                        Activity parentActivity2 = lj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lj6Var.getParentActivity());
                                int i5 = vxb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, lj6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746946, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(fi6.M0(2131746942, null), new ti6(lj6Var, b7));
                                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                lj6Var.showDialog(deVar);
                                break;
                            }
                        } else if (lj6Var.h0() || b11 == 3) {
                            if ((lj6Var.J0 != null && b11 != 3) || lj6Var.H0 != null) {
                                if (lj6Var.z0 != null && (q65Var = lj6Var.F) != null) {
                                    q65Var.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude()), lj6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (lj6Var.z0 != null && lj6Var.F != null) {
                                ImageView imageView4 = lj6Var.a;
                                int i6 = vxb.ej;
                                xyb.s(imageView4, i6, lj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lj6Var.a.setTag(Integer.valueOf(i6));
                                lj6Var.Q.L(null);
                                lj6Var.K0 = false;
                                lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude())));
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
        xyb.s(this.c, vxb.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(fi6.M0(2131754842, null));
        this.X.addView(this.c, x2f.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: pi6
            public final /* synthetic */ lj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q65 q65Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                lj6 lj6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        lj6Var.q0 = -1L;
                        lj6Var.K0 = true;
                        if (lj6Var.n0()) {
                            lj6Var.r0 = true;
                            lj6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lj6Var.getParentActivity() != null && lj6Var.z0 != null && lj6Var.h0() && lj6Var.F != null) {
                            sm5 sm5Var = lj6Var.s;
                            if (sm5Var != null) {
                                sm5Var.f(true);
                            }
                            ij7.e1().edit().putInt("proximityhint", 3).commit();
                            yj6 h = lj6Var.getLocationController().h(lj6Var.m0);
                            if (lj6Var.y) {
                                lj6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lj6Var.c.setImageResource(R.drawable.msg_location_alert);
                                oq4 oq4Var = lj6Var.L;
                                if (oq4Var != null) {
                                    oq4Var.B();
                                    lj6Var.L = null;
                                }
                                lj6Var.y = true;
                                lj6Var.s0().k(0L, 25, 0, null, new ui6(lj6Var, b8), new x76(lj6Var, h, (byte) 15));
                                break;
                            } else {
                                oq4 oq4Var2 = lj6Var.L;
                                byte b10 = 6;
                                if (oq4Var2 == null) {
                                    lj6Var.i0(500);
                                } else {
                                    hk2 hk2Var = (hk2) oq4Var2.b;
                                    hk2Var.getClass();
                                    try {
                                        u1f u1fVar = (u1f) hk2Var.a;
                                        Parcel Q = u1fVar.Q(u1fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lj6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        oad.g(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ri3.D(lj6Var.m0) ? lj6Var.getMessagesController().X1(Long.valueOf(lj6Var.m0)) : null;
                                Activity parentActivity = lj6Var.getParentActivity();
                                ti6 ti6Var = new ti6(lj6Var, b10);
                                s64 s64Var = new s64(lj6Var, X1, (byte) 21);
                                ui6 ui6Var = new ui6(lj6Var, b7);
                                d69 d69Var = new d69(parentActivity);
                                d69Var.a = null;
                                d69Var.d = -1;
                                d69Var.e = false;
                                d69Var.f = false;
                                d69Var.h = null;
                                d69Var.n = new Rect();
                                d69Var.x = true;
                                d69Var.G = f73.h;
                                d69Var.setWillNotDraw(false);
                                d69Var.R = ui6Var;
                                d69Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                xyb.x(d69Var, mutate, vxb.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                d69Var.y = i42;
                                z59 z59Var = new z59(d69Var.getContext());
                                d69Var.w = z59Var;
                                z59Var.setBackgroundDrawable(mutate);
                                z59Var.setPadding(i42, (bm.M(8.0f) + rect.top) - 1, i42, 0);
                                z59Var.setVisibility(4);
                                d69Var.addView(z59Var, 0, x2f.e(-1, -2, 80));
                                fi6.l();
                                d69Var.P = fi6.g0.booleanValue();
                                d69Var.N = X1;
                                d69Var.J = ti6Var;
                                ly7 ly7Var = new ly7(parentActivity, null);
                                d69Var.H = ly7Var;
                                ly7Var.setTextOffset(bm.M(10.0f));
                                ly7Var.setItemCount(5);
                                ly7 ly7Var2 = new ly7(parentActivity, null);
                                d69Var.I = ly7Var2;
                                ly7Var2.setItemCount(5);
                                ly7Var2.setTextOffset(-bm.M(10.0f));
                                a69 a69Var = new a69(d69Var, parentActivity);
                                d69Var.Q = a69Var;
                                a69Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                a69Var.addView(frameLayout2, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(fi6.M0(2131748474, null));
                                zu2.s(textView22, vxb.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                a69Var.addView(linearLayout, x2f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                d69Var.L = textView3;
                                b69 b69Var = new b69(parentActivity);
                                d69Var.K = b69Var;
                                linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var.setFormatter(new y59(d69Var, (byte) 0));
                                ly7Var.setMinValue(0);
                                ly7Var.setMaxValue(10);
                                ly7Var.setWrapSelectorWheel(false);
                                ly7Var.setTextOffset(bm.M(20.0f));
                                y59 y59Var = new y59(d69Var, (byte) 1);
                                ly7Var.setOnValueChangedListener(y59Var);
                                ly7Var2.setMinValue(0);
                                ly7Var2.setMaxValue(10);
                                ly7Var2.setWrapSelectorWheel(false);
                                ly7Var2.setTextOffset(-bm.M(20.0f));
                                linearLayout.addView(ly7Var2, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var2.setFormatter(new y59(d69Var, (byte) 2));
                                ly7Var2.setOnValueChangedListener(y59Var);
                                ly7Var.setValue(0);
                                ly7Var2.setValue(6);
                                a69Var.addView(frameLayout3, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                b69Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                b69Var.setGravity(17);
                                xyb.X(b69Var, vxb.Bi, null);
                                b69Var.setTextSize(1, 14.0f);
                                b69Var.setMaxLines(2);
                                b69Var.setTypeface(bm.o());
                                b69Var.setBackgroundDrawable(nxb.f(vxb.xi, 4.0f));
                                frameLayout3.addView(b69Var, x2f.c(48.0f, -1));
                                b69Var.setOnClickListener(new gy8(d69Var, s64Var, (byte) 2));
                                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                textView3.setGravity(17);
                                xyb.X(textView3, vxb.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, x2f.c(48.0f, -1));
                                z59Var.addView(a69Var, x2f.e(-1, -2, 51));
                                lj6Var.O = d69Var;
                                ((FrameLayout) lj6Var.fragmentView).addView(d69Var, x2f.c(-1.0f, -1));
                                d69 d69Var2 = lj6Var.O;
                                d69Var2.r = false;
                                AnimatorSet animatorSet = d69Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    d69Var2.s = null;
                                }
                                z59 z59Var2 = d69Var2.w;
                                Point point = bm.q;
                                z59Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (d69Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!d69Var2.r) {
                                    z59Var2.setVisibility(0);
                                    if (d69Var2.x) {
                                        d69Var2.setLayerType(2, null);
                                    }
                                    z59Var2.setTranslationY(z59Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    d69Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(z59Var2, (Property<z59, Float>) View.TRANSLATION_Y, 0.0f));
                                    d69Var2.s.setDuration(400L);
                                    d69Var2.s.setStartDelay(20L);
                                    d69Var2.s.setInterpolator(d69Var2.G);
                                    d69Var2.s.addListener(new c69(d69Var2, b9));
                                    ov7.e().k(101, 512);
                                    d69Var2.s.start();
                                }
                                d69Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            lj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = lj6Var.N0;
                        Activity parentActivity2 = lj6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lj6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lj6Var.getParentActivity());
                                int i5 = vxb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lj6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, lj6Var.getResourceProvider());
                                SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746946, null));
                                de deVar = alertDialog$Builder.a;
                                deVar.U = V2;
                                alertDialog$Builder.g(fi6.M0(2131746942, null), new ti6(lj6Var, b7));
                                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                lj6Var.showDialog(deVar);
                                break;
                            }
                        } else if (lj6Var.h0() || b11 == 3) {
                            if ((lj6Var.J0 != null && b11 != 3) || lj6Var.H0 != null) {
                                if (lj6Var.z0 != null && (q65Var = lj6Var.F) != null) {
                                    q65Var.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude()), lj6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (lj6Var.z0 != null && lj6Var.F != null) {
                                ImageView imageView42 = lj6Var.a;
                                int i6 = vxb.ej;
                                xyb.s(imageView42, i6, lj6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lj6Var.a.setTag(Integer.valueOf(i6));
                                lj6Var.Q.L(null);
                                lj6Var.K0 = false;
                                lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new hq5(lj6Var.z0.getLatitude(), lj6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = ri3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        xa7 xa7Var4 = this.J0;
        if (xa7Var4 != null && xa7Var4.E3()) {
            xa7 xa7Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = xa7Var5.k;
            if (message2.date + xa7.o1(message2).period > currentTime && (!bf2.T(M0) || M0.megagroup)) {
                yj6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (ri3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                sm5 sm5Var = new sm5(context, 1);
                this.s = sm5Var;
                sm5Var.setLayerType(i, null);
                sm5 sm5Var2 = this.s;
                sm5Var2.d = 4000L;
                sm5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, bm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, x2f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, bm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                jj6Var.addView(this.e, x2f.c(-1.0f, -1));
                this.e.setOnTouchListener(new y52((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                xyb.s(this.f, vxb.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, x2f.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = vxb.R5;
                xyb.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(bm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(fi6.M0(2131747825, null));
                TextView m = zs8.m(this.e, this.h, x2f.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                xyb.X(m, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
                this.e.addView(this.n, x2f.t(-2, -2, 17, 0, 6, 0, 0));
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
                bj6 bj6Var2 = new bj6(this, context, this.N0, this.m0, getResourceProvider(), this.w, b5 != 8);
                this.Q = bj6Var2;
                cvVar.setAdapter(bj6Var2);
                cv cvVar2 = this.R;
                lb6 lb6Var = new lb6(1, false);
                this.V = lb6Var;
                cvVar2.setLayoutManager(lb6Var);
                if (this.T0 == null) {
                    this.S0 = new sb5(context, this.resourceProvider);
                    ej6 ej6Var = new ej6(this, context, new fsa(this), this, new dj6(this), getResourceProvider());
                    this.R0 = ej6Var;
                    xyb.h(i3, getResourceProvider(), ej6Var);
                    i2 = -1;
                    this.R0.addView(this.S0, x2f.e(-1, 32, 55));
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
                jj6Var.addView(this.R, x2f.e(i2, i2, 51));
                xa7Var = this.J0;
                if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    bj6 bj6Var3 = this.Q;
                    bj6Var3.I = this.J0.k.media.address;
                    bj6Var3.Q();
                }
                this.R.setOnScrollListener(new yi6(this, b2));
                ((ve3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new s64(this, context, (byte) 19));
                this.R.setOnItemClickListener(new of9(this) { // from class: si6
                    public final /* synthetic */ lj6 b;

                    {
                        this.b = this;
                    }

                    @Override // of9
                    public final void c(int i6, View view) {
                        xa7 xa7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        lj6 lj6Var = this.b;
                        switch (b6) {
                            case 0:
                                lj6Var.q0 = -1L;
                                byte b7 = lj6Var.N0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (xa7Var6 = lj6Var.J0) != null && (!xa7Var6.E3() || b7 == 6)) {
                                            q65 q65Var = lj6Var.F;
                                            if (q65Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                                                q65Var.b(((oef) j).newCameraUpdateLatLngZoom(new hq5(geoPoint.lat, geoPoint._long), lj6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (lj6Var.M0 != null && lj6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = bm.c0(lj6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = bm.c0(lj6Var.A0.getLongitude());
                                                lj6Var.M0.b(tL_messageMediaGeo, lj6Var.N0, true, 0, 0L);
                                                lj6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !lj6Var.getLocationController().i(lj6Var.m0) || lj6Var.Q.d(i6) != 7) {
                                            if (b7 != 2 || !lj6Var.getLocationController().i(lj6Var.m0) || lj6Var.Q.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = lj6Var.Q.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof gj6) {
                                                            gj6 gj6Var = (gj6) I;
                                                            lj6Var.q0 = gj6Var.a;
                                                            if (lj6Var.r0) {
                                                                lj6Var.r0 = false;
                                                                lj6Var.S0();
                                                            }
                                                            lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gj6Var.e.a(), lj6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        lj6Var.M0.b((TLRPC.TL_messageMediaVenue) I, lj6Var.N0, true, 0, 0L);
                                                        lj6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!lj6Var.getLocationController().i(lj6Var.m0)) {
                                                    lj6Var.D0(false);
                                                    break;
                                                } else {
                                                    lj6Var.getLocationController().k(lj6Var.m0);
                                                    lj6Var.Q.f();
                                                    lj6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                lj6Var.D0(lj6Var.getLocationController().h(lj6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            lj6Var.getLocationController().k(lj6Var.m0);
                                            lj6Var.Q.f();
                                            lj6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        q65 q65Var2 = lj6Var.F;
                                        if (q65Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = lj6Var.H0.geo_point;
                                            q65Var2.b(((oef) j2).newCameraUpdateLatLngZoom(new hq5(geoPoint2.lat, geoPoint2._long), lj6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lj6Var.Q.I(i6)) != null) {
                                    if (lj6Var.m0 != 0) {
                                        de[] deVarArr = {new de(3, null, lj6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = lj6Var.getMessagesController().h1(-lj6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        deVarArr[0].setOnCancelListener(new pu0(lj6Var, lj6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new uc5(lj6Var, deVarArr, tL_messageMediaVenue, b9)), b8));
                                        lj6Var.showDialog(deVarArr[0]);
                                        break;
                                    } else {
                                        lj6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        lj6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                lj6Var.u0(i6);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                jj6Var.addView(this.P, jj6Var.indexOfChild(this.R), x2f.e(i2, i2, 51));
                eq5 onCreateMapView = ((oef) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((j7a) ((mo2) onCreateMapView).b).setAlpha(0.0f);
                eq5 eq5Var = this.H;
                mo2 mo2Var = (mo2) eq5Var;
                mo2Var.c = new ti6(this, b);
                mo2Var.d = new ti6(this, b2);
                mo2Var.e = new ui6(this, (byte) 7);
                new Thread(new vi6(this, eq5Var, b2)).start();
                xa7Var2 = this.J0;
                if (xa7Var2 != null) {
                    if (this.H0 == null) {
                        if (M0 != null && b5 == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, x2f.e(62, 76, 49));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(26.0f));
                            mf0Var.g(M0, new ad0(M0));
                            frameLayout2.addView(mf0Var, x2f.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = go4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, x2f.e(28, 48, 49));
                            this.U = k;
                        }
                        ag9 ag9Var = new ag9(context, null);
                        this.S = ag9Var;
                        byte b6 = 8;
                        ag9Var.setVisibility(8);
                        this.S.setLayoutManager(new lb6(1, false));
                        f62 f62Var2 = new f62(this, context, getResourceProvider(), b5 == 8);
                        this.T = f62Var2;
                        f62Var2.n = new ti6(this, b6);
                        jj6Var.addView(this.S, x2f.e(i2, i2, 51));
                        this.S.setOnScrollListener(new yi6(this, b));
                        this.S.setOnItemClickListener(new of9(this) { // from class: si6
                            public final /* synthetic */ lj6 b;

                            {
                                this.b = this;
                            }

                            @Override // of9
                            public final void c(int i6, View view) {
                                xa7 xa7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                lj6 lj6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        lj6Var.q0 = -1L;
                                        byte b7 = lj6Var.N0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (xa7Var6 = lj6Var.J0) != null && (!xa7Var6.E3() || b7 == 6)) {
                                                    q65 q65Var = lj6Var.F;
                                                    if (q65Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                                                        q65Var.b(((oef) j).newCameraUpdateLatLngZoom(new hq5(geoPoint.lat, geoPoint._long), lj6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (lj6Var.M0 != null && lj6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = bm.c0(lj6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = bm.c0(lj6Var.A0.getLongitude());
                                                        lj6Var.M0.b(tL_messageMediaGeo, lj6Var.N0, true, 0, 0L);
                                                        lj6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !lj6Var.getLocationController().i(lj6Var.m0) || lj6Var.Q.d(i6) != 7) {
                                                    if (b7 != 2 || !lj6Var.getLocationController().i(lj6Var.m0) || lj6Var.Q.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = lj6Var.Q.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof gj6) {
                                                                    gj6 gj6Var = (gj6) I;
                                                                    lj6Var.q0 = gj6Var.a;
                                                                    if (lj6Var.r0) {
                                                                        lj6Var.r0 = false;
                                                                        lj6Var.S0();
                                                                    }
                                                                    lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gj6Var.e.a(), lj6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                lj6Var.M0.b((TLRPC.TL_messageMediaVenue) I, lj6Var.N0, true, 0, 0L);
                                                                lj6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!lj6Var.getLocationController().i(lj6Var.m0)) {
                                                            lj6Var.D0(false);
                                                            break;
                                                        } else {
                                                            lj6Var.getLocationController().k(lj6Var.m0);
                                                            lj6Var.Q.f();
                                                            lj6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        lj6Var.D0(lj6Var.getLocationController().h(lj6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    lj6Var.getLocationController().k(lj6Var.m0);
                                                    lj6Var.Q.f();
                                                    lj6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                q65 q65Var2 = lj6Var.F;
                                                if (q65Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = lj6Var.H0.geo_point;
                                                    q65Var2.b(((oef) j2).newCameraUpdateLatLngZoom(new hq5(geoPoint2.lat, geoPoint2._long), lj6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lj6Var.Q.I(i6)) != null) {
                                            if (lj6Var.m0 != 0) {
                                                de[] deVarArr = {new de(3, null, lj6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = lj6Var.getMessagesController().h1(-lj6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                deVarArr[0].setOnCancelListener(new pu0(lj6Var, lj6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new uc5(lj6Var, deVarArr, tL_messageMediaVenue, b9)), b8));
                                                lj6Var.showDialog(deVarArr[0]);
                                                break;
                                            } else {
                                                lj6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                lj6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        lj6Var.u0(i6);
                                        break;
                                }
                            }
                        });
                        xa7 xa7Var6 = this.J0;
                        if (xa7Var6 != null && b5 == 6) {
                            bj6 bj6Var4 = this.Q;
                            bj6Var4.O = xa7Var6;
                            bj6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(bm.M(10.0f));
                            undoViewArr[i6].setTranslationZ(bm.M(5.0f));
                            FrameLayout.LayoutParams d = x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = bm.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i6], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = vxb.dj;
                            xyb.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        oh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        jj6Var.addView(this.navigationBarFadeView, x2f.e(i2, 0, 80));
                        baseSimpleGlass.k(jj6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new jc0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        ag9 ag9Var2 = this.S;
                        if (ag9Var2 != null) {
                            this.glassEngine.b(ag9Var2);
                        }
                        if (baseSimpleGlass.h != null && doa.f()) {
                            this.e0 = new ar6(new ui6(this, (byte) 2));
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
        sm5 sm5Var3 = new sm5(context, 1);
        this.s = sm5Var3;
        sm5Var3.setLayerType(i, null);
        sm5 sm5Var22 = this.s;
        sm5Var22.d = 4000L;
        sm5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, bm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, x2f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, bm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        jj6Var.addView(this.e, x2f.c(-1.0f, -1));
        this.e.setOnTouchListener(new y52((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        xyb.s(this.f, vxb.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, x2f.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = vxb.R5;
        xyb.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(bm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(fi6.M0(2131747825, null));
        TextView m2 = zs8.m(this.e, this.h, x2f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        xyb.X(m2, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        this.e.addView(this.n, x2f.t(-2, -2, 17, 0, 6, 0, 0));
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
        bj6 bj6Var22 = new bj6(this, context, this.N0, this.m0, getResourceProvider(), this.w, b5 != 8);
        this.Q = bj6Var22;
        cvVar3.setAdapter(bj6Var22);
        cv cvVar22 = this.R;
        lb6 lb6Var2 = new lb6(1, false);
        this.V = lb6Var2;
        cvVar22.setLayoutManager(lb6Var2);
        if (this.T0 == null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        jj6Var.addView(this.R, x2f.e(i2, i2, 51));
        xa7Var = this.J0;
        if (xa7Var != null) {
            bj6 bj6Var32 = this.Q;
            bj6Var32.I = this.J0.k.media.address;
            bj6Var32.Q();
        }
        this.R.setOnScrollListener(new yi6(this, b2));
        ((ve3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new s64(this, context, (byte) 19));
        this.R.setOnItemClickListener(new of9(this) { // from class: si6
            public final /* synthetic */ lj6 b;

            {
                this.b = this;
            }

            @Override // of9
            public final void c(int i62, View view2) {
                xa7 xa7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                lj6 lj6Var = this.b;
                switch (b62) {
                    case 0:
                        lj6Var.q0 = -1L;
                        byte b7 = lj6Var.N0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (xa7Var62 = lj6Var.J0) != null && (!xa7Var62.E3() || b7 == 6)) {
                                    q65 q65Var = lj6Var.F;
                                    if (q65Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = lj6Var.J0.k.media.geo;
                                        q65Var.b(((oef) j).newCameraUpdateLatLngZoom(new hq5(geoPoint.lat, geoPoint._long), lj6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (lj6Var.M0 != null && lj6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = bm.c0(lj6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = bm.c0(lj6Var.A0.getLongitude());
                                        lj6Var.M0.b(tL_messageMediaGeo, lj6Var.N0, true, 0, 0L);
                                        lj6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !lj6Var.getLocationController().i(lj6Var.m0) || lj6Var.Q.d(i62) != 7) {
                                    if (b7 != 2 || !lj6Var.getLocationController().i(lj6Var.m0) || lj6Var.Q.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = lj6Var.Q.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof gj6) {
                                                    gj6 gj6Var = (gj6) I;
                                                    lj6Var.q0 = gj6Var.a;
                                                    if (lj6Var.r0) {
                                                        lj6Var.r0 = false;
                                                        lj6Var.S0();
                                                    }
                                                    lj6Var.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gj6Var.e.a(), lj6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                lj6Var.M0.b((TLRPC.TL_messageMediaVenue) I, lj6Var.N0, true, 0, 0L);
                                                lj6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!lj6Var.getLocationController().i(lj6Var.m0)) {
                                            lj6Var.D0(false);
                                            break;
                                        } else {
                                            lj6Var.getLocationController().k(lj6Var.m0);
                                            lj6Var.Q.f();
                                            lj6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        lj6Var.D0(lj6Var.getLocationController().h(lj6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    lj6Var.getLocationController().k(lj6Var.m0);
                                    lj6Var.Q.f();
                                    lj6Var.finishFragment();
                                    break;
                                }
                            } else {
                                q65 q65Var2 = lj6Var.F;
                                if (q65Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = lj6Var.H0.geo_point;
                                    q65Var2.b(((oef) j2).newCameraUpdateLatLngZoom(new hq5(geoPoint2.lat, geoPoint2._long), lj6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lj6Var.Q.I(i62)) != null) {
                            if (lj6Var.m0 != 0) {
                                de[] deVarArr = {new de(3, null, lj6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = lj6Var.getMessagesController().h1(-lj6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                deVarArr[0].setOnCancelListener(new pu0(lj6Var, lj6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new uc5(lj6Var, deVarArr, tL_messageMediaVenue, b9)), b8));
                                lj6Var.showDialog(deVarArr[0]);
                                break;
                            } else {
                                lj6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                lj6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        lj6Var.u0(i62);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        jj6Var.addView(this.P, jj6Var.indexOfChild(this.R), x2f.e(i2, i2, 51));
        eq5 onCreateMapView2 = ((oef) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((j7a) ((mo2) onCreateMapView2).b).setAlpha(0.0f);
        eq5 eq5Var2 = this.H;
        mo2 mo2Var2 = (mo2) eq5Var2;
        mo2Var2.c = new ti6(this, b);
        mo2Var2.d = new ti6(this, b2);
        mo2Var2.e = new ui6(this, (byte) 7);
        new Thread(new vi6(this, eq5Var2, b2)).start();
        xa7Var2 = this.J0;
        if (xa7Var2 != null) {
        }
    }

    public final gj6 d0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = xa7.C1(message.from_id);
        ro6 ro6Var = this.p0;
        gj6 gj6Var = (gj6) ro6Var.f(C1);
        if (gj6Var == null) {
            gj6Var = new gj6();
            gj6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                gj6Var.c = getMessagesController().X1(Long.valueOf(gj6Var.b.from_id.user_id));
                gj6Var.a = gj6Var.b.from_id.user_id;
            } else {
                long B0 = xa7.B0(message);
                if (ri3.D(B0)) {
                    gj6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    gj6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                gj6Var.a = B0;
            }
            I0(gj6Var);
            try {
                vl4 vl4Var = (vl4) ((oef) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ur6 ur6Var = (ur6) vl4Var.b;
                ur6 ur6Var2 = (ur6) vl4Var.b;
                ur6Var.a = new LatLng(d, d2);
                Bitmap j0 = j0(gj6Var);
                if (j0 != null) {
                    ur6Var2.d = v3e.a(j0);
                    ur6Var2.e = 0.5f;
                    ur6Var2.f = 0.8010882f;
                    gj6Var.e = this.F.a(vl4Var);
                    if (!klc.D(gj6Var.c)) {
                        vl4 vl4Var2 = (vl4) ((oef) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ur6) vl4Var2.b).a = new LatLng(d, d2);
                        ur6 ur6Var3 = (ur6) vl4Var2.b;
                        ur6Var3.r = true;
                        ur6Var3.e = 0.5f;
                        ur6Var3.f = 0.5f;
                        p65 a = this.F.a(vl4Var2);
                        gj6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            gj6Var.f.a.a(v3e.b(R.drawable.map_pin_cone2));
                            gj6Var.g = true;
                        } else {
                            a.c(0.0f);
                            gj6Var.f.a.a(v3e.b(R.drawable.map_pin_circle));
                            gj6Var.g = false;
                        }
                    }
                    this.o0.add(gj6Var);
                    ro6Var.k(gj6Var.a, gj6Var);
                    yj6 h = getLocationController().h(this.m0);
                    if (gj6Var.a == getUserConfig().e() && h != null && gj6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        tr6 tr6Var = gj6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        tr6Var.getClass();
                        try {
                            xwf xwfVar = (xwf) tr6Var.a;
                            Parcel R = xwfVar.R();
                            zvd.b(R, latLng);
                            xwfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new ks2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        } else {
            gj6Var.b = message;
            tr6 tr6Var2 = gj6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            tr6Var2.getClass();
            try {
                xwf xwfVar2 = (xwf) tr6Var2.a;
                Parcel R2 = xwfVar2.R();
                zvd.b(R2, latLng2);
                xwfVar2.V(R2, 3);
                if (this.q0 == gj6Var.a) {
                    this.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gj6Var.e.a()));
                }
            } catch (RemoteException e3) {
                oad.g(e3);
                return null;
            }
        }
        d69 d69Var = this.O;
        if (d69Var != null) {
            d69Var.c(true);
        }
        S0();
        return gj6Var;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bj6 bj6Var;
        bj6 bj6Var2;
        if (i == ov7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ov7.A4) {
            this.k0 = false;
            bj6 bj6Var3 = this.Q;
            if (bj6Var3 != null) {
                bj6Var3.O(false, false);
            }
            M0();
            return;
        }
        if (i == ov7.B4) {
            this.k0 = true;
            bj6 bj6Var4 = this.Q;
            if (bj6Var4 != null) {
                bj6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == ov7.I4) {
            bj6 bj6Var5 = this.Q;
            if (bj6Var5 != null) {
                bj6Var5.f();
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
                xa7 xa7Var = (xa7) arrayList.get(i3);
                boolean E3 = xa7Var.E3();
                TLRPC.Message message = xa7Var.k;
                if (E3) {
                    d0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && ri3.D(xa7.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    oq4 oq4Var = this.L;
                    if (oq4Var != null) {
                        oq4Var.B();
                        this.L = null;
                    }
                }
            }
            if (!z || (bj6Var2 = this.Q) == null) {
                return;
            }
            bj6Var2.N(this.o0);
            return;
        }
        if (i == ov7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                xa7 xa7Var2 = (xa7) arrayList2.get(i4);
                if (xa7Var2.E3()) {
                    TLRPC.Message message2 = xa7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    gj6 gj6Var = (gj6) this.p0.f(peer != null ? xa7.C1(peer) : xa7.B0(message2));
                    if (gj6Var != null) {
                        yj6 h = getLocationController().h(longValue);
                        if (h == null || h.b != xa7Var2.f1()) {
                            TLRPC.Message message3 = xa7Var2.k;
                            gj6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            hq5 hq5Var = new hq5(geoPoint.lat, geoPoint._long);
                            gj6Var.e.b(hq5Var);
                            if (this.q0 == gj6Var.a) {
                                this.F.b(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gj6Var.e.a()));
                            }
                            p65 p65Var = gj6Var.f;
                            if (p65Var != null) {
                                p65Var.a();
                                gj6Var.f.b(hq5Var);
                                int i5 = xa7Var2.k.media.heading;
                                if (i5 != 0) {
                                    gj6Var.f.c(i5);
                                    if (!gj6Var.g) {
                                        gj6Var.f.a.a(v3e.b(R.drawable.map_pin_cone2));
                                        gj6Var.g = true;
                                    }
                                } else if (gj6Var.g) {
                                    gj6Var.f.c(0.0f);
                                    gj6Var.f.a.a(v3e.b(R.drawable.map_pin_circle));
                                    gj6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (bj6Var = this.Q) != null) {
                bj6Var.f();
                d69 d69Var = this.O;
                if (d69Var != null) {
                    d69Var.c(true);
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
        sw5 sw5Var = this.mSystemInsets;
        int i = sw5Var.b;
        int i2 = sw5Var.d;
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
        ag9 ag9Var = this.S;
        if (ag9Var != null) {
            ag9Var.setClipToPadding(false);
            oh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            o0(false);
        }
    }

    public final void f0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = vxb.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ag9 ag9Var = this.S;
        if (ag9Var != null && ag9Var.getVisibility() == 0) {
            ag9 ag9Var2 = this.S;
            em0.a(ag9Var2, canvas, rectF, ag9Var2, viewGroup);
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
            eq5 eq5Var = this.H;
            j7a j7aVar = eq5Var != null ? (j7a) ((mo2) eq5Var).b : null;
            if (j7aVar != null && j7aVar.getParent() == this.P && j7aVar.getVisibility() == 0 && j7aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && ysc.c(this.d0, this.P, rectF2)) {
                    if (j7aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (j7aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(j7aVar.getX(), j7aVar.getY(), j7aVar.getX() + j7aVar.getWidth(), j7aVar.getY() + j7aVar.getHeight());
                    this.e0.a(canvas, rectF2, j7aVar.getAlpha());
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
                paint.setAlpha(ov7.i3);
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
            int i = bm.B(getThemedColor(vxb.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((oef) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    oq4 oq4Var = this.L;
                    if (oq4Var != null) {
                        oq4Var.F(-1);
                        this.L.D(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                oq4 oq4Var2 = this.L;
                if (oq4Var2 != null) {
                    oq4Var2.F(-16777216);
                    this.L.D(TLObject.FLAG_29);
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
            arrayList.add(new zyb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.oj));
            i++;
        }
        arrayList.add(new zyb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b5));
        fva fvaVar = this.r;
        arrayList.add(new zyb(fvaVar != null ? fvaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.d5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.bj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.cj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.hj));
        arrayList.add(new zyb(this.R, 393216, new Class[]{wda.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.Wi));
        arrayList.add(new zyb(this.R, 393216, new Class[]{wda.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.Zi));
        arrayList.add(new zyb(this.R, 393248, new Class[]{wda.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.Vi));
        arrayList.add(new zyb(this.R, 393248, new Class[]{wda.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.Yi));
        arrayList.add(new zyb(this.R, 196608, new Class[]{ak6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (yyb) null, vxb.zi));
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
                    int i = vxb.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = fi6.M0(2131749268, null);
                    alertDialog$Builder.j(fi6.M0(2131751765, null), new ti6(this, (byte) 5));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void i0(int i) {
        obf u1fVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<lq5> asList = Arrays.asList(new kq5(), new jq5());
        aq5 onCreateCircleOptions = ((oef) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        jk2 jk2Var = (jk2) ((t64) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        jk2Var.getClass();
        jk2Var.a = latLng;
        double d = i;
        jk2 jk2Var2 = (jk2) ((t64) onCreateCircleOptions).a;
        jk2Var2.b = d;
        if (t0()) {
            jk2Var2.d = -1771658281;
            jk2Var2.e = 476488663;
        } else {
            jk2Var2.d = -1774024971;
            jk2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (lq5 lq5Var : asList) {
            if (lq5Var instanceof kq5) {
                arrayList.add(new t83(20.0f, (byte) 1));
            } else if (lq5Var instanceof jq5) {
                arrayList.add(new t83(20.0f, (byte) 0));
            }
        }
        jk2Var2.r = arrayList;
        jk2Var2.c = 2.0f;
        q65 q65Var = this.F;
        vt4 vt4Var = q65Var.a;
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel R = ileVar.R();
            zvd.b(R, jk2Var2);
            Parcel Q = ileVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = e7f.b;
            if (readStrongBinder == null) {
                u1fVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                u1fVar = queryLocalInterface instanceof obf ? (obf) queryLocalInterface : new u1f(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            hk2 hk2Var = new hk2(u1fVar);
            oq4 oq4Var = new oq4(q65Var, hk2Var, z, (byte) 3);
            q65Var.c.put(hk2Var, oq4Var);
            this.L = oq4Var;
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(getThemedColor(vxb.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final Bitmap j0(gj6 gj6Var) {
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
                ad0 ad0Var = new ad0((rxb) null);
                TLRPC.User user = gj6Var.c;
                if (user != null) {
                    ad0Var.q(user);
                } else {
                    TLRPC.Chat chat = gj6Var.d;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                canvas.translate(bm.M(6.0f), bm.M(6.0f));
                ad0Var.setBounds(0, 0, bm.M(50.0f), bm.M(50.0f));
                ad0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = gj6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : gj6Var.h.n();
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
                zf4.g(th, true);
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
        cq5 onCreateLatLngBoundsBuilder = this.n0 ? ((oef) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((pd3) onCreateLatLngBoundsBuilder).D(new hq5(geoPoint.lat, geoPoint._long));
                }
                d0(message);
                if (this.c.getVisibility() != 8 && xa7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new nx4((Object) this, (byte) 21)).start();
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
                    hq5 a = pd3Var.r().a();
                    hq5 A0 = A0(a, 100.0d, 100.0d);
                    pd3Var.D(A0(a, -100.0d, -100.0d));
                    pd3Var.D(A0);
                    o65 r = pd3Var.r();
                    if (arrayList.size() > 1) {
                        try {
                            zp5 newCameraUpdateLatLngBounds = ((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(r, bm.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            zf4.g(e, true);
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
                gj6 gj6Var = (gj6) arrayList2.get(i2);
                p65 p65Var = gj6Var.e;
                if (p65Var != null && (message = gj6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(p65Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new hq5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    cq5 onCreateLatLngBoundsBuilder = ((oef) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        hq5 hq5Var = (hq5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((pd3) onCreateLatLngBoundsBuilder).D(hq5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = hq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = hq5Var.b;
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
                                zf4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            zf4.g(e, z2);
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
                        pd3Var.D(new hq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        pd3Var.D(new hq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((oef) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((pd3) onCreateLatLngBoundsBuilder).r(), bm.M(60.0f)));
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
                    this.O0 = a37.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = a37.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = a37.x(66.0f, measuredHeight, i);
                }
                ej6 ej6Var = this.R0;
                if (ej6Var != null && ej6Var.Y(8) > 0) {
                    this.O0 -= bm.M(200.0f);
                }
                this.c0 = bm.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = bm.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((j7a) ((mo2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = q0();
                    q65 q65Var = this.F;
                    if (q65Var != null) {
                        q65Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
                    }
                    ((j7a) ((mo2) this.H).b).setLayoutParams(layoutParams2);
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
                this.R.post(new nx1(this, i2, b2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        d69 d69Var = this.O;
        if (d69Var == null) {
            eq5 eq5Var = this.H;
            if (eq5Var == null || ((GLSurfaceView) ((mo2) eq5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                B0();
            }
        } else if (z) {
            d69Var.a();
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
        getNotificationCenter().b(this, ov7.s);
        ov7.e().b(this, ov7.A4);
        ov7.e().b(this, ov7.B4);
        ov7.e().b(this, ov7.I4);
        xa7 xa7Var = this.J0;
        if (xa7Var != null && xa7Var.E3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ov7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ar6 ar6Var = this.e0;
        if (ar6Var != null) {
            ar6Var.i = true;
            ar6Var.g = false;
            ar6Var.f();
            ar6Var.d = null;
            ar6Var.e = null;
            ar6Var.f = null;
        }
        ov7.e().n(this, ov7.A4);
        ov7.e().n(this, ov7.B4);
        ov7.e().n(this, ov7.I4);
        getNotificationCenter().n(this, ov7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ov7.o0);
        N0();
        if (this.G0 != null) {
            try {
                ((jp3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            eq5 eq5Var = this.H;
            if (eq5Var != null) {
                ((mo2) eq5Var).y();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        bj6 bj6Var = this.Q;
        if (bj6Var != null) {
            bj6Var.F();
        }
        f62 f62Var = this.T;
        if (f62Var != null) {
            f62Var.F();
        }
        ui6 ui6Var = this.Q0;
        if (ui6Var != null) {
            bm.r(ui6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gj6 gj6Var = (gj6) arrayList.get(i);
            ImageReceiver imageReceiver = gj6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                gj6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        ym9 ym9Var;
        super.onLowMemory();
        eq5 eq5Var = this.H;
        if (eq5Var == null || !this.x0 || (ym9Var = (ym9) ((q7c) ((j7a) ((mo2) eq5Var).b).b).b) == null) {
            return;
        }
        try {
            qbf qbfVar = (qbf) ym9Var.c;
            qbfVar.V(qbfVar.R(), 6);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        eq5 eq5Var = this.H;
        if (eq5Var != null && this.x0) {
            try {
                ((mo2) eq5Var).z();
            } catch (Exception e) {
                zf4.g(e, true);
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
                ((jp3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                zf4.g(e2, true);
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
        eq5 eq5Var = this.H;
        if (eq5Var != null && this.x0) {
            try {
                ((mo2) eq5Var).B();
            } catch (Throwable th) {
                zf4.g(th, true);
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
        ui6 ui6Var = this.Q0;
        if (ui6Var != null) {
            bm.r(ui6Var);
            bm.g3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            fva fvaVar = this.r;
            if (fvaVar == null || fvaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(vxb.d5));
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((j7a) ((mo2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((j7a) ((mo2) this.H).b).getParent()).removeView((j7a) ((mo2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((j7a) ((mo2) this.H).b, 0, x2f.e(-1, q0(), 51));
            O0(false);
            z0();
            E0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((j7a) ((mo2) this.H).b, 0, x2f.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return bm.M(10.0f) + this.h0 + this.c0;
    }

    public final int q0() {
        return bm.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean r0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(xa7.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            l0(arrayList);
        }
        if (ri3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (bf2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = xa7.B0(this.J0.k);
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
        return (getResourceProvider() == null && vxb.I.o()) || bm.B(getThemedColor(vxb.X5)) < 0.721f;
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
        q65 q65Var = this.F;
        if (equals) {
            e = q65Var.e();
            f = 4.0f;
        } else {
            e = q65Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        q65 q65Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        q65Var2.b(((oef) j).newCameraUpdateLatLngZoom(new hq5(geoPoint.lat, geoPoint._long), f2));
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
        ui6 ui6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (ui6Var = this.Q0) == null) {
            return;
        }
        bm.g3(ui6Var, 5000L);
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
        yj6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = zj6.f(this.currentAccount).s;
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
            inputMedia.heading = zj6.e(location);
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
            xa7 xa7Var = h.h;
            if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().u1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            ov7.e().k(ov7.I4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = ij7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (ri3.D(this.m0)) {
            this.s.u(fi6.a0("ProximityTooltioUser", null, 2131746254, klc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(fi6.M0(2131746255, null));
        }
        this.s.w();
    }
}
