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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class df6 extends e implements hq7 {
    public Location A0;
    public int B0;
    public aq2 C0;
    public o25 D0;
    public boolean E;
    public boolean E0;
    public p25 F;
    public tl5 F0;
    public vl5 G;
    public le6 G0;
    public am5 H;
    public TLRPC.TL_channelLocation H0;
    public vl5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public a77 J0;
    public float K;
    public boolean K0;
    public ao4 L;
    public boolean L0;
    public double M;
    public ze6 M0;
    public boolean N;
    public final byte N0;
    public q09 O;
    public int O0;
    public b6 P;
    public xe6 P0;
    public te6 Q;
    public me6 Q0;
    public fu R;
    public we6 R0;
    public ra9 S;
    public p75 S0;
    public v42 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public e76 V;
    public boolean V0;
    public kpa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public jl0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public kpa d;
    public TextureView d0;
    public LinearLayout e;
    public sm6 e0;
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
    public final ik6 p0;
    public long q0;
    public kpa r;
    public boolean r0;
    public ni5 s;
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
    public df6(int i) {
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
        this.p0 = new ik6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (hl.q.x - a.getCurrentActionBarHeight()) - hl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        hl.b0();
    }

    public static View k0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View k0 = k0(viewGroup.getChildAt(i), cls);
            if (k0 != null) {
                return k0;
            }
        }
        return null;
    }

    public static dm5 y0(dm5 dm5Var, double d, double d2) {
        double d3 = dm5Var.a;
        return new dm5(d3 + Math.toDegrees(d / 6366198.0d), dm5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final void A0(ye6 ye6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (ye6Var == null || (message = ye6Var.b) == null) {
            a77 a77Var = this.J0;
            if (a77Var != null) {
                TLRPC.GeoPoint geoPoint = a77Var.k.media.geo;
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
        boolean z = g11.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    public final void B0(final boolean z) {
        if (this.M0 == null || i0() || getParentActivity() == null || this.z0 == null || !f0()) {
            return;
        }
        final TLRPC.User X1 = ig3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(jj.B(getParentActivity(), z, X1, new oh7() { // from class: oe6
            @Override // oh7
            public final void a(int i) {
                boolean z2 = z;
                df6.this.v0(i, X1, z2);
            }
        }, null));
    }

    public final void C0() {
        SurfaceView surfaceView;
        if (this.e0 == null || this.H == null) {
            return;
        }
        TextureView textureView = this.d0;
        if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
            st stVar = (st) ((km2) this.H).b;
            TextureView textureView2 = (TextureView) k0(stVar, TextureView.class);
            this.d0 = textureView2;
            sm6 sm6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) k0(stVar, SurfaceView.class) : null;
            if (sm6Var.d != surfaceView2) {
                sm6Var.d = surfaceView2;
                sm6Var.a();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof af6)) {
                    this.d0.setSurfaceTextureListener(new af6(this, surfaceTextureListener));
                }
            }
            O0();
        }
        TextureView textureView4 = this.d0;
        if (textureView4 == null) {
            this.e0.a();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof af6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new af6(this, surfaceTextureListener2));
    }

    public final void D0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        ye6 ye6Var = (ye6) this.p0.f(getUserConfig().e());
        qf6 h = getLocationController().h(this.m0);
        if (ye6Var != null && h != null && ye6Var.b.id == h.b) {
            dm5 dm5Var = new dm5(location.getLatitude(), location.getLongitude());
            ye6Var.e.b(dm5Var);
            o25 o25Var = ye6Var.f;
            if (o25Var != null) {
                o25Var.b(dm5Var);
            }
            if (this.q0 == ye6Var.a) {
                this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ye6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            dm5 dm5Var2 = new dm5(location.getLatitude(), location.getLongitude());
            te6 te6Var = this.Q;
            if (te6Var != null) {
                te6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(dm5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(dm5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        q09 q09Var = this.O;
        if (q09Var != null) {
            q09Var.c(true);
        }
        ao4 ao4Var = this.L;
        if (ao4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            gi2 gi2Var = (gi2) ao4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            gi2Var.getClass();
            try {
                vve vveVar = (vve) gi2Var.a;
                Parcel R = vveVar.R();
                ypd.b(R, latLng);
                vveVar.V(R, 3);
            } catch (RemoteException e) {
                p4d.k(e);
                return;
            }
        }
        aq2 aq2Var = this.C0;
        if (aq2Var != null) {
            aq2Var.a(this.z0);
        }
        P0(true);
        Q0();
    }

    public final void E0(View view) {
        jl0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(cyd.l(getResourceProvider()));
        c.s(hl.M(23.0f));
        c.r(hl.M(6.0f));
        view.setBackground(c);
        c3f.a(view);
    }

    public final void F0(a77 a77Var) {
        this.J0 = a77Var;
        this.m0 = a77.B0(a77Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(ye6 ye6Var) {
        if (ye6Var.h == null) {
            TLRPC.User user = ye6Var.c;
            TLRPC.Chat chat = ye6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            rb0 rb0Var = new rb0((trb) null);
            if (user != null) {
                rb0Var.q(user);
            } else {
                rb0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new g44(this, ye6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, rb0Var, null);
            ye6Var.h = imageReceiver;
        }
    }

    public final void H0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = hl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = hl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = rf6.e(this.z0);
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
        q09 q09Var = this.O;
        if (q09Var != null) {
            q09Var.a();
        }
        q0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void I0(boolean z, boolean z2) {
        Boolean bool = this.W0;
        if (bool == null || bool.booleanValue() != z) {
            this.W0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(v43.h).setDuration(420L).withEndAction(new vec((byte) 24, this, z)).start();
            } else {
                textView.setVisibility(z ? 0 : 8);
                this.b.setAlpha(z ? 1.0f : 0.0f);
                this.b.setScaleX(z ? 1.0f : 0.7f);
                this.b.setScaleY(z ? 1.0f : 0.7f);
            }
        }
    }

    public final void J0() {
        if (this.F == null || !this.y0) {
            return;
        }
        aq2 aq2Var = this.C0;
        if (aq2Var == null) {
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
                aq2Var = new aq2(new le6(this, (byte) 3));
                this.C0 = aq2Var;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        aq2Var.a(this.z0);
        aq2 aq2Var2 = this.C0;
        if (aq2Var2.f) {
            return;
        }
        try {
            if (aq2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                aq2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                aq2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    aq2Var2.d = aq2Var2.b.getDefaultSensor(1);
                    aq2Var2.e = aq2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = aq2Var2.c;
            if (sensor != null) {
                aq2Var2.b.registerListener(aq2Var2, sensor, 1);
            } else {
                Sensor sensor2 = aq2Var2.d;
                if (sensor2 == null || aq2Var2.e == null) {
                    return;
                }
                aq2Var2.b.registerListener(aq2Var2, sensor2, 1);
                aq2Var2.b.registerListener(aq2Var2, aq2Var2.e, 1);
            }
            aq2Var2.f = true;
            aq2Var2.I = 0L;
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    public final void K0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            tl5 onCreateLocationRequest = ((cn3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((k25) onCreateLocationRequest).c();
            ((k25) this.F0).b();
            ((k25) this.F0).a();
            this.G0 = new le6(this, (byte) 2);
        }
        try {
            ((cn3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void L0() {
        aq2 aq2Var = this.C0;
        if (aq2Var == null || !aq2Var.f) {
            return;
        }
        aq2Var.f = false;
        aq2Var.x = false;
        try {
            aq2Var.b.unregisterListener(aq2Var);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void M0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        ub9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -hl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            am5 am5Var = this.H;
            if (i2 <= 0) {
                if (((st) ((km2) am5Var).b).getVisibility() == 0) {
                    ((st) ((km2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((st) ((km2) am5Var).b).getVisibility() == 4) {
                ((st) ((km2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((st) ((km2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((uv6.y(53.0f, i2 - this.h0, hl.M(46.0f) + eg0.f(this.mSystemInsets.b)) - hl.M(7.0f)) / hl.M(48.0f));
                FrameLayout frameLayout2 = this.X;
                frameLayout2.setAlpha(l);
                frameLayout2.setVisibility(l > 0.0f ? 0 : 4);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setAlpha(l);
                frameLayout3.setVisibility(l > 0.0f ? 0 : 4);
                O0();
            }
            View view = this.U;
            if (view != null) {
                int M = ((i2 / 2) + (i3 - hl.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((st) ((km2) this.H).b).getLayoutParams()) == null || layoutParams.height == o0()) {
                return;
            }
            layoutParams.height = o0();
            p25 p25Var = this.F;
            if (p25Var != null) {
                p25Var.n(hl.M(70.0f), 0, hl.M(70.0f), n0());
            }
            ((st) ((km2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void N0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        ra9 ra9Var = this.S;
        if (!z) {
            ra9Var.setEmptyView(this.e);
            return;
        }
        ra9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void O0() {
        am5 am5Var;
        b6 b6Var;
        sm6 sm6Var = this.e0;
        if (sm6Var == null || (am5Var = this.H) == null) {
            return;
        }
        st stVar = (st) ((km2) am5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && stVar.getParent() != null && stVar.getVisibility() == 0;
        if (sm6Var.g != z) {
            sm6Var.g = z;
            if (z) {
                sm6Var.a();
            } else {
                sm6Var.d();
            }
        }
    }

    public final void P0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        aq2 aq2Var = this.C0;
        boolean z2 = aq2Var != null && aq2Var.H;
        try {
            o25 o25Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (o25Var == null) {
                yj3 yj3Var = (yj3) ((o8f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((mn6) yj3Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                mn6 mn6Var = (mn6) yj3Var.b;
                mn6Var.r = true;
                mn6Var.e = 0.5f;
                mn6Var.f = 0.5f;
                mn6Var.d = txd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(yj3Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                ln6 ln6Var = o25Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                ln6Var.getClass();
                try {
                    wqf wqfVar = (wqf) ln6Var.a;
                    Parcel R = wqfVar.R();
                    ypd.b(R, latLng);
                    wqfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new jq2(e);
                }
            }
            o25 o25Var2 = this.D0;
            if (o25Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    o25Var2.a.a(txd.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    public final void Q0() {
        TLRPC.MessageMedia messageMedia;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.r0) {
            I0(false, true);
            l0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((ye6) arrayList.get(i3)).b;
            if (message != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                i2++;
            }
        }
        boolean z = this.p0.f(getUserConfig().e()) != null;
        if (this.z0 != null && !z) {
            i2++;
        }
        I0(i2 >= 2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.n5));
        hashSet.add(Integer.valueOf(xrb.a7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.Ji));
        hashSet.add(Integer.valueOf(xrb.fj));
        hashSet.add(Integer.valueOf(xrb.ij));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.xj));
    }

    public final ye6 b0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = a77.B1(message.from_id);
        ik6 ik6Var = this.p0;
        ye6 ye6Var = (ye6) ik6Var.f(B1);
        if (ye6Var == null) {
            ye6Var = new ye6();
            ye6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                ye6Var.c = getMessagesController().X1(Long.valueOf(ye6Var.b.from_id.user_id));
                ye6Var.a = ye6Var.b.from_id.user_id;
            } else {
                long B0 = a77.B0(message);
                if (ig3.D(B0)) {
                    ye6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    ye6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                ye6Var.a = B0;
            }
            G0(ye6Var);
            try {
                yj3 yj3Var = (yj3) ((o8f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                mn6 mn6Var = (mn6) yj3Var.b;
                mn6 mn6Var2 = (mn6) yj3Var.b;
                mn6Var.a = new LatLng(d, d2);
                Bitmap h0 = h0(ye6Var);
                if (h0 != null) {
                    mn6Var2.d = txd.a(h0);
                    mn6Var2.e = 0.5f;
                    mn6Var2.f = 0.8010882f;
                    ye6Var.e = this.F.a(yj3Var);
                    if (!jfc.D(ye6Var.c)) {
                        yj3 yj3Var2 = (yj3) ((o8f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((mn6) yj3Var2.b).a = new LatLng(d, d2);
                        mn6 mn6Var3 = (mn6) yj3Var2.b;
                        mn6Var3.r = true;
                        mn6Var3.e = 0.5f;
                        mn6Var3.f = 0.5f;
                        o25 a = this.F.a(yj3Var2);
                        ye6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            ye6Var.f.a.a(txd.b(R.drawable.map_pin_cone2));
                            ye6Var.g = true;
                        } else {
                            a.c(0.0f);
                            ye6Var.f.a.a(txd.b(R.drawable.map_pin_circle));
                            ye6Var.g = false;
                        }
                    }
                    this.o0.add(ye6Var);
                    ik6Var.k(ye6Var.a, ye6Var);
                    qf6 h = getLocationController().h(this.m0);
                    if (ye6Var.a == getUserConfig().e() && h != null && ye6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        ln6 ln6Var = ye6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        ln6Var.getClass();
                        try {
                            wqf wqfVar = (wqf) ln6Var.a;
                            Parcel R = wqfVar.R();
                            ypd.b(R, latLng);
                            wqfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new jq2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        } else {
            ye6Var.b = message;
            ln6 ln6Var2 = ye6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            ln6Var2.getClass();
            try {
                wqf wqfVar2 = (wqf) ln6Var2.a;
                Parcel R2 = wqfVar2.R();
                ypd.b(R2, latLng2);
                wqfVar2.V(R2, 3);
                if (this.q0 == ye6Var.a) {
                    this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ye6Var.e.a()));
                }
            } catch (RemoteException e3) {
                p4d.k(e3);
                return null;
            }
        }
        q09 q09Var = this.O;
        if (q09Var != null) {
            q09Var.c(true);
        }
        Q0();
        return ye6Var;
    }

    public final void c0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        os5 os5Var = this.mSystemInsets;
        int i = os5Var.b;
        int i2 = os5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int f = eg0.f(i) - hl.M(6.0f);
            if (layoutParams.topMargin != f) {
                layoutParams.topMargin = f;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        ra9 ra9Var = this.S;
        if (ra9Var != null) {
            ra9Var.setClipToPadding(false);
            eg0.g(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            m0(false);
        }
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
    
        if (r0.C3() != false) goto L129;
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
        a77 a77Var;
        a77 a77Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        te6 te6Var = this.Q;
        if (te6Var != null) {
            te6Var.F();
        }
        v42 v42Var = this.T;
        if (v42Var != null) {
            v42Var.F();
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
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new re6(this));
        jpa u = this.simpleActionBar.u();
        kpa a = u.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, xd6.M0(2131748436, null));
        this.d.e(3, R.drawable.msg_satellite, xd6.M0(2131745668, null));
        this.d.e(4, R.drawable.msg_hybrid, xd6.M0(2131749021, null));
        this.d.setContentDescription(xd6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(xd6.M0(2131752177, null));
        } else {
            a77 a77Var3 = this.J0;
            if (a77Var3 == null) {
                this.simpleActionBar.setTitle(xd6.M0(2131745176, null));
                if (b5 != 4) {
                    kpa a2 = u.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.C0 = new q10(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(xd6.M0(2131745556, null));
                    this.r.setContentDescription(xd6.M0(2131745556, null));
                }
            } else if (a77Var3.C3()) {
                this.simpleActionBar.setTitle(xd6.M0(2131753951, null));
                kpa a3 = u.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, xd6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(xd6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(xd6.M0(2131745124, null));
                    }
                }
                if (b5 != 3) {
                    kpa a4 = u.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, xd6.M0(2131747515, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, xd6.M0(2131745332, null));
                    }
                    this.W.setContentDescription(xd6.M0(2131754834, null));
                }
            }
        }
        FrameLayout bf6Var = new bf6(this, context);
        this.fragmentView = bf6Var;
        int i2 = xrb.h5;
        vsb.h(i2, getResourceProvider(), bf6Var);
        this.h0 = hl.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new ab1(r0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, rwe.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = rwe.e(-1, -2, 83);
        e.bottomMargin = hl.M(1.0f) + hl.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            E0(textView);
            vsb.X(textView, xrb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(hl.o());
            textView.setGravity(17);
            textView.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
            this.simpleActionBar.addView(textView, rwe.e(-2, 58, 1));
            textView.setText(xd6.M0(2131747514, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: he6
                public final /* synthetic */ df6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    p25 p25Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    df6 df6Var = this.b;
                    byte b8 = 1;
                    switch (b6) {
                        case 0:
                            df6Var.q0 = -1L;
                            df6Var.K0 = true;
                            if (df6Var.l0()) {
                                df6Var.r0 = true;
                                df6Var.I0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (df6Var.getParentActivity() != null && df6Var.z0 != null && df6Var.f0() && df6Var.F != null) {
                                ni5 ni5Var = df6Var.s;
                                if (ni5Var != null) {
                                    ni5Var.f(true);
                                }
                                ef7.e1().edit().putInt("proximityhint", 3).commit();
                                qf6 h = df6Var.getLocationController().h(df6Var.m0);
                                if (df6Var.y) {
                                    df6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    df6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    ao4 ao4Var = df6Var.L;
                                    if (ao4Var != null) {
                                        ao4Var.D0();
                                        df6Var.L = null;
                                    }
                                    df6Var.y = true;
                                    df6Var.q0().k(0L, 25, 0, null, new me6(df6Var, (byte) 3), new f66(df6Var, h, (byte) 11));
                                    break;
                                } else {
                                    ao4 ao4Var2 = df6Var.L;
                                    byte b9 = 6;
                                    if (ao4Var2 == null) {
                                        df6Var.g0(500);
                                    } else {
                                        gi2 gi2Var = (gi2) ao4Var2.b;
                                        gi2Var.getClass();
                                        try {
                                            vve vveVar = (vve) gi2Var.a;
                                            Parcel Q = vveVar.Q(vveVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            df6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            p4d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = ig3.D(df6Var.m0) ? df6Var.getMessagesController().X1(Long.valueOf(df6Var.m0)) : null;
                                    Activity parentActivity = df6Var.getParentActivity();
                                    le6 le6Var = new le6(df6Var, b9);
                                    g44 g44Var = new g44(df6Var, X1, (byte) 20);
                                    me6 me6Var = new me6(df6Var, (byte) 4);
                                    q09 q09Var = new q09(parentActivity);
                                    q09Var.a = null;
                                    q09Var.d = -1;
                                    q09Var.e = false;
                                    q09Var.f = false;
                                    q09Var.h = null;
                                    q09Var.n = new Rect();
                                    q09Var.x = true;
                                    q09Var.G = v43.h;
                                    q09Var.setWillNotDraw(false);
                                    q09Var.R = me6Var;
                                    q09Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    vsb.x(q09Var, mutate, xrb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    q09Var.y = i3;
                                    m09 m09Var = new m09(q09Var.getContext());
                                    q09Var.w = m09Var;
                                    m09Var.setBackgroundDrawable(mutate);
                                    m09Var.setPadding(i3, (hl.M(8.0f) + rect.top) - 1, i3, 0);
                                    m09Var.setVisibility(4);
                                    q09Var.addView(m09Var, 0, rwe.e(-1, -2, 80));
                                    xd6.l();
                                    q09Var.P = xd6.g0.booleanValue();
                                    q09Var.N = X1;
                                    q09Var.J = le6Var;
                                    kt7 kt7Var = new kt7(parentActivity, null);
                                    q09Var.H = kt7Var;
                                    kt7Var.setTextOffset(hl.M(10.0f));
                                    kt7Var.setItemCount(5);
                                    kt7 kt7Var2 = new kt7(parentActivity, null);
                                    q09Var.I = kt7Var2;
                                    kt7Var2.setItemCount(5);
                                    kt7Var2.setTextOffset(-hl.M(10.0f));
                                    n09 n09Var = new n09(q09Var, parentActivity);
                                    q09Var.Q = n09Var;
                                    n09Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    n09Var.addView(frameLayout2, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(xd6.M0(2131748502, null));
                                    se4.x(textView2, xrb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new e02((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    n09Var.addView(linearLayout, rwe.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    q09Var.L = textView3;
                                    o09 o09Var = new o09(parentActivity);
                                    q09Var.K = o09Var;
                                    linearLayout.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
                                    kt7Var.setFormatter(new l09(q09Var, (byte) 0));
                                    kt7Var.setMinValue(0);
                                    kt7Var.setMaxValue(10);
                                    kt7Var.setWrapSelectorWheel(false);
                                    kt7Var.setTextOffset(hl.M(20.0f));
                                    l09 l09Var = new l09(q09Var, (byte) 1);
                                    kt7Var.setOnValueChangedListener(l09Var);
                                    kt7Var2.setMinValue(0);
                                    kt7Var2.setMaxValue(10);
                                    kt7Var2.setWrapSelectorWheel(false);
                                    kt7Var2.setTextOffset(-hl.M(20.0f));
                                    linearLayout.addView(kt7Var2, rwe.l(0.5f, 0, lq7.s4));
                                    kt7Var2.setFormatter(new l09(q09Var, (byte) 2));
                                    kt7Var2.setOnValueChangedListener(l09Var);
                                    kt7Var.setValue(0);
                                    kt7Var2.setValue(6);
                                    n09Var.addView(frameLayout3, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                                    o09Var.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                    o09Var.setGravity(17);
                                    vsb.X(o09Var, xrb.Ji, null);
                                    o09Var.setTextSize(1, 14.0f);
                                    o09Var.setMaxLines(2);
                                    o09Var.setTypeface(hl.o());
                                    o09Var.setBackgroundDrawable(prb.f(xrb.Fi, 4.0f));
                                    frameLayout3.addView(o09Var, rwe.c(48.0f, -1));
                                    o09Var.setOnClickListener(new yx5(q09Var, g44Var, (byte) 29));
                                    textView3.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    vsb.X(textView3, xrb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, rwe.c(48.0f, -1));
                                    m09Var.addView(n09Var, rwe.e(-1, -2, 51));
                                    df6Var.O = q09Var;
                                    ((FrameLayout) df6Var.fragmentView).addView(q09Var, rwe.c(-1.0f, -1));
                                    q09 q09Var2 = df6Var.O;
                                    q09Var2.r = false;
                                    AnimatorSet animatorSet = q09Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        q09Var2.s = null;
                                    }
                                    m09 m09Var2 = q09Var2.w;
                                    Point point = hl.q;
                                    m09Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q09Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!q09Var2.r) {
                                        m09Var2.setVisibility(0);
                                        if (q09Var2.x) {
                                            q09Var2.setLayerType(2, null);
                                        }
                                        m09Var2.setTranslationY(m09Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        q09Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) View.TRANSLATION_Y, 0.0f));
                                        q09Var2.s.setDuration(400L);
                                        q09Var2.s.setStartDelay(20L);
                                        q09Var2.s.setInterpolator(q09Var2.G);
                                        q09Var2.s.addListener(new p09(q09Var2, b8));
                                        lq7.e().k(99, 512);
                                        q09Var2.s.start();
                                    }
                                    q09Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                df6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                                return;
                            }
                        default:
                            byte b10 = df6Var.N0;
                            Activity parentActivity2 = df6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (df6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(df6Var.getParentActivity());
                                    int i4 = xrb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, df6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, df6Var.getResourceProvider());
                                    SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747023, null));
                                    id idVar = alertDialog$Builder.a;
                                    idVar.U = T2;
                                    alertDialog$Builder.g(xd6.M0(2131747019, null), new le6(df6Var, b7));
                                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                    df6Var.showDialog(idVar);
                                    break;
                                }
                            } else if (df6Var.f0() || b10 == 3) {
                                if ((df6Var.J0 != null && b10 != 3) || df6Var.H0 != null) {
                                    if (df6Var.z0 != null && (p25Var = df6Var.F) != null) {
                                        p25Var.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude()), df6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (df6Var.z0 != null && df6Var.F != null) {
                                    ImageView imageView = df6Var.a;
                                    int i5 = xrb.mj;
                                    vsb.s(imageView, i5, df6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    df6Var.a.setTag(Integer.valueOf(i5));
                                    df6Var.Q.L(null);
                                    df6Var.K0 = false;
                                    df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        xpa titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            jl0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(cyd.l(getResourceProvider()));
            c.s(hl.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (hl.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(hl.M(18.0f), max, hl.M(18.0f), max);
        } else {
            i = 2;
        }
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        E0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i3 = xrb.mj;
        trb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(xd6.M0(2131754826, null));
        this.Y.addView(this.a, rwe.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: he6
            public final /* synthetic */ df6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p25 p25Var;
                byte b62 = b6;
                byte b7 = 4;
                df6 df6Var = this.b;
                byte b8 = 1;
                switch (b62) {
                    case 0:
                        df6Var.q0 = -1L;
                        df6Var.K0 = true;
                        if (df6Var.l0()) {
                            df6Var.r0 = true;
                            df6Var.I0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (df6Var.getParentActivity() != null && df6Var.z0 != null && df6Var.f0() && df6Var.F != null) {
                            ni5 ni5Var = df6Var.s;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ef7.e1().edit().putInt("proximityhint", 3).commit();
                            qf6 h = df6Var.getLocationController().h(df6Var.m0);
                            if (df6Var.y) {
                                df6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                df6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ao4 ao4Var = df6Var.L;
                                if (ao4Var != null) {
                                    ao4Var.D0();
                                    df6Var.L = null;
                                }
                                df6Var.y = true;
                                df6Var.q0().k(0L, 25, 0, null, new me6(df6Var, (byte) 3), new f66(df6Var, h, (byte) 11));
                                break;
                            } else {
                                ao4 ao4Var2 = df6Var.L;
                                byte b9 = 6;
                                if (ao4Var2 == null) {
                                    df6Var.g0(500);
                                } else {
                                    gi2 gi2Var = (gi2) ao4Var2.b;
                                    gi2Var.getClass();
                                    try {
                                        vve vveVar = (vve) gi2Var.a;
                                        Parcel Q = vveVar.Q(vveVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        df6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        p4d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ig3.D(df6Var.m0) ? df6Var.getMessagesController().X1(Long.valueOf(df6Var.m0)) : null;
                                Activity parentActivity = df6Var.getParentActivity();
                                le6 le6Var = new le6(df6Var, b9);
                                g44 g44Var = new g44(df6Var, X1, (byte) 20);
                                me6 me6Var = new me6(df6Var, (byte) 4);
                                q09 q09Var = new q09(parentActivity);
                                q09Var.a = null;
                                q09Var.d = -1;
                                q09Var.e = false;
                                q09Var.f = false;
                                q09Var.h = null;
                                q09Var.n = new Rect();
                                q09Var.x = true;
                                q09Var.G = v43.h;
                                q09Var.setWillNotDraw(false);
                                q09Var.R = me6Var;
                                q09Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                vsb.x(q09Var, mutate, xrb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                q09Var.y = i32;
                                m09 m09Var = new m09(q09Var.getContext());
                                q09Var.w = m09Var;
                                m09Var.setBackgroundDrawable(mutate);
                                m09Var.setPadding(i32, (hl.M(8.0f) + rect.top) - 1, i32, 0);
                                m09Var.setVisibility(4);
                                q09Var.addView(m09Var, 0, rwe.e(-1, -2, 80));
                                xd6.l();
                                q09Var.P = xd6.g0.booleanValue();
                                q09Var.N = X1;
                                q09Var.J = le6Var;
                                kt7 kt7Var = new kt7(parentActivity, null);
                                q09Var.H = kt7Var;
                                kt7Var.setTextOffset(hl.M(10.0f));
                                kt7Var.setItemCount(5);
                                kt7 kt7Var2 = new kt7(parentActivity, null);
                                q09Var.I = kt7Var2;
                                kt7Var2.setItemCount(5);
                                kt7Var2.setTextOffset(-hl.M(10.0f));
                                n09 n09Var = new n09(q09Var, parentActivity);
                                q09Var.Q = n09Var;
                                n09Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                n09Var.addView(frameLayout2, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(xd6.M0(2131748502, null));
                                se4.x(textView2, xrb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new e02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                n09Var.addView(linearLayout, rwe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                q09Var.L = textView3;
                                o09 o09Var = new o09(parentActivity);
                                q09Var.K = o09Var;
                                linearLayout.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
                                kt7Var.setFormatter(new l09(q09Var, (byte) 0));
                                kt7Var.setMinValue(0);
                                kt7Var.setMaxValue(10);
                                kt7Var.setWrapSelectorWheel(false);
                                kt7Var.setTextOffset(hl.M(20.0f));
                                l09 l09Var = new l09(q09Var, (byte) 1);
                                kt7Var.setOnValueChangedListener(l09Var);
                                kt7Var2.setMinValue(0);
                                kt7Var2.setMaxValue(10);
                                kt7Var2.setWrapSelectorWheel(false);
                                kt7Var2.setTextOffset(-hl.M(20.0f));
                                linearLayout.addView(kt7Var2, rwe.l(0.5f, 0, lq7.s4));
                                kt7Var2.setFormatter(new l09(q09Var, (byte) 2));
                                kt7Var2.setOnValueChangedListener(l09Var);
                                kt7Var.setValue(0);
                                kt7Var2.setValue(6);
                                n09Var.addView(frameLayout3, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                                o09Var.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                o09Var.setGravity(17);
                                vsb.X(o09Var, xrb.Ji, null);
                                o09Var.setTextSize(1, 14.0f);
                                o09Var.setMaxLines(2);
                                o09Var.setTypeface(hl.o());
                                o09Var.setBackgroundDrawable(prb.f(xrb.Fi, 4.0f));
                                frameLayout3.addView(o09Var, rwe.c(48.0f, -1));
                                o09Var.setOnClickListener(new yx5(q09Var, g44Var, (byte) 29));
                                textView3.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                textView3.setGravity(17);
                                vsb.X(textView3, xrb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, rwe.c(48.0f, -1));
                                m09Var.addView(n09Var, rwe.e(-1, -2, 51));
                                df6Var.O = q09Var;
                                ((FrameLayout) df6Var.fragmentView).addView(q09Var, rwe.c(-1.0f, -1));
                                q09 q09Var2 = df6Var.O;
                                q09Var2.r = false;
                                AnimatorSet animatorSet = q09Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    q09Var2.s = null;
                                }
                                m09 m09Var2 = q09Var2.w;
                                Point point = hl.q;
                                m09Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q09Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!q09Var2.r) {
                                    m09Var2.setVisibility(0);
                                    if (q09Var2.x) {
                                        q09Var2.setLayerType(2, null);
                                    }
                                    m09Var2.setTranslationY(m09Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q09Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) View.TRANSLATION_Y, 0.0f));
                                    q09Var2.s.setDuration(400L);
                                    q09Var2.s.setStartDelay(20L);
                                    q09Var2.s.setInterpolator(q09Var2.G);
                                    q09Var2.s.addListener(new p09(q09Var2, b8));
                                    lq7.e().k(99, 512);
                                    q09Var2.s.start();
                                }
                                q09Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            df6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ed4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = df6Var.N0;
                        Activity parentActivity2 = df6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (df6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(df6Var.getParentActivity());
                                int i4 = xrb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, df6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, df6Var.getResourceProvider());
                                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747023, null));
                                id idVar = alertDialog$Builder.a;
                                idVar.U = T2;
                                alertDialog$Builder.g(xd6.M0(2131747019, null), new le6(df6Var, b7));
                                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                df6Var.showDialog(idVar);
                                break;
                            }
                        } else if (df6Var.f0() || b10 == 3) {
                            if ((df6Var.J0 != null && b10 != 3) || df6Var.H0 != null) {
                                if (df6Var.z0 != null && (p25Var = df6Var.F) != null) {
                                    p25Var.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude()), df6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (df6Var.z0 != null && df6Var.F != null) {
                                ImageView imageView4 = df6Var.a;
                                int i5 = xrb.mj;
                                vsb.s(imageView4, i5, df6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                df6Var.a.setTag(Integer.valueOf(i5));
                                df6Var.Q.L(null);
                                df6Var.K0 = false;
                                df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        this.b = textView2;
        E0(textView2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 15.0f);
        vsb.X(this.b, xrb.Fi, this.resourceProvider);
        this.b.setTypeface(hl.o());
        this.b.setPadding(hl.M(22.0f), 0, hl.M(22.0f), 0);
        this.b.setText(xd6.M0(2131748490, null));
        this.Y.addView(this.b, rwe.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: he6
            public final /* synthetic */ df6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p25 p25Var;
                byte b62 = b2;
                byte b7 = 4;
                df6 df6Var = this.b;
                byte b8 = 1;
                switch (b62) {
                    case 0:
                        df6Var.q0 = -1L;
                        df6Var.K0 = true;
                        if (df6Var.l0()) {
                            df6Var.r0 = true;
                            df6Var.I0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (df6Var.getParentActivity() != null && df6Var.z0 != null && df6Var.f0() && df6Var.F != null) {
                            ni5 ni5Var = df6Var.s;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ef7.e1().edit().putInt("proximityhint", 3).commit();
                            qf6 h = df6Var.getLocationController().h(df6Var.m0);
                            if (df6Var.y) {
                                df6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                df6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ao4 ao4Var = df6Var.L;
                                if (ao4Var != null) {
                                    ao4Var.D0();
                                    df6Var.L = null;
                                }
                                df6Var.y = true;
                                df6Var.q0().k(0L, 25, 0, null, new me6(df6Var, (byte) 3), new f66(df6Var, h, (byte) 11));
                                break;
                            } else {
                                ao4 ao4Var2 = df6Var.L;
                                byte b9 = 6;
                                if (ao4Var2 == null) {
                                    df6Var.g0(500);
                                } else {
                                    gi2 gi2Var = (gi2) ao4Var2.b;
                                    gi2Var.getClass();
                                    try {
                                        vve vveVar = (vve) gi2Var.a;
                                        Parcel Q = vveVar.Q(vveVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        df6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        p4d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ig3.D(df6Var.m0) ? df6Var.getMessagesController().X1(Long.valueOf(df6Var.m0)) : null;
                                Activity parentActivity = df6Var.getParentActivity();
                                le6 le6Var = new le6(df6Var, b9);
                                g44 g44Var = new g44(df6Var, X1, (byte) 20);
                                me6 me6Var = new me6(df6Var, (byte) 4);
                                q09 q09Var = new q09(parentActivity);
                                q09Var.a = null;
                                q09Var.d = -1;
                                q09Var.e = false;
                                q09Var.f = false;
                                q09Var.h = null;
                                q09Var.n = new Rect();
                                q09Var.x = true;
                                q09Var.G = v43.h;
                                q09Var.setWillNotDraw(false);
                                q09Var.R = me6Var;
                                q09Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                vsb.x(q09Var, mutate, xrb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                q09Var.y = i32;
                                m09 m09Var = new m09(q09Var.getContext());
                                q09Var.w = m09Var;
                                m09Var.setBackgroundDrawable(mutate);
                                m09Var.setPadding(i32, (hl.M(8.0f) + rect.top) - 1, i32, 0);
                                m09Var.setVisibility(4);
                                q09Var.addView(m09Var, 0, rwe.e(-1, -2, 80));
                                xd6.l();
                                q09Var.P = xd6.g0.booleanValue();
                                q09Var.N = X1;
                                q09Var.J = le6Var;
                                kt7 kt7Var = new kt7(parentActivity, null);
                                q09Var.H = kt7Var;
                                kt7Var.setTextOffset(hl.M(10.0f));
                                kt7Var.setItemCount(5);
                                kt7 kt7Var2 = new kt7(parentActivity, null);
                                q09Var.I = kt7Var2;
                                kt7Var2.setItemCount(5);
                                kt7Var2.setTextOffset(-hl.M(10.0f));
                                n09 n09Var = new n09(q09Var, parentActivity);
                                q09Var.Q = n09Var;
                                n09Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                n09Var.addView(frameLayout2, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(xd6.M0(2131748502, null));
                                se4.x(textView22, xrb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new e02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                n09Var.addView(linearLayout, rwe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                q09Var.L = textView3;
                                o09 o09Var = new o09(parentActivity);
                                q09Var.K = o09Var;
                                linearLayout.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
                                kt7Var.setFormatter(new l09(q09Var, (byte) 0));
                                kt7Var.setMinValue(0);
                                kt7Var.setMaxValue(10);
                                kt7Var.setWrapSelectorWheel(false);
                                kt7Var.setTextOffset(hl.M(20.0f));
                                l09 l09Var = new l09(q09Var, (byte) 1);
                                kt7Var.setOnValueChangedListener(l09Var);
                                kt7Var2.setMinValue(0);
                                kt7Var2.setMaxValue(10);
                                kt7Var2.setWrapSelectorWheel(false);
                                kt7Var2.setTextOffset(-hl.M(20.0f));
                                linearLayout.addView(kt7Var2, rwe.l(0.5f, 0, lq7.s4));
                                kt7Var2.setFormatter(new l09(q09Var, (byte) 2));
                                kt7Var2.setOnValueChangedListener(l09Var);
                                kt7Var.setValue(0);
                                kt7Var2.setValue(6);
                                n09Var.addView(frameLayout3, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                                o09Var.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                o09Var.setGravity(17);
                                vsb.X(o09Var, xrb.Ji, null);
                                o09Var.setTextSize(1, 14.0f);
                                o09Var.setMaxLines(2);
                                o09Var.setTypeface(hl.o());
                                o09Var.setBackgroundDrawable(prb.f(xrb.Fi, 4.0f));
                                frameLayout3.addView(o09Var, rwe.c(48.0f, -1));
                                o09Var.setOnClickListener(new yx5(q09Var, g44Var, (byte) 29));
                                textView3.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                textView3.setGravity(17);
                                vsb.X(textView3, xrb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, rwe.c(48.0f, -1));
                                m09Var.addView(n09Var, rwe.e(-1, -2, 51));
                                df6Var.O = q09Var;
                                ((FrameLayout) df6Var.fragmentView).addView(q09Var, rwe.c(-1.0f, -1));
                                q09 q09Var2 = df6Var.O;
                                q09Var2.r = false;
                                AnimatorSet animatorSet = q09Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    q09Var2.s = null;
                                }
                                m09 m09Var2 = q09Var2.w;
                                Point point = hl.q;
                                m09Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q09Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!q09Var2.r) {
                                    m09Var2.setVisibility(0);
                                    if (q09Var2.x) {
                                        q09Var2.setLayerType(2, null);
                                    }
                                    m09Var2.setTranslationY(m09Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q09Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) View.TRANSLATION_Y, 0.0f));
                                    q09Var2.s.setDuration(400L);
                                    q09Var2.s.setStartDelay(20L);
                                    q09Var2.s.setInterpolator(q09Var2.G);
                                    q09Var2.s.addListener(new p09(q09Var2, b8));
                                    lq7.e().k(99, 512);
                                    q09Var2.s.start();
                                }
                                q09Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            df6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ed4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = df6Var.N0;
                        Activity parentActivity2 = df6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (df6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(df6Var.getParentActivity());
                                int i4 = xrb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, df6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, df6Var.getResourceProvider());
                                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747023, null));
                                id idVar = alertDialog$Builder.a;
                                idVar.U = T2;
                                alertDialog$Builder.g(xd6.M0(2131747019, null), new le6(df6Var, b7));
                                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                df6Var.showDialog(idVar);
                                break;
                            }
                        } else if (df6Var.f0() || b10 == 3) {
                            if ((df6Var.J0 != null && b10 != 3) || df6Var.H0 != null) {
                                if (df6Var.z0 != null && (p25Var = df6Var.F) != null) {
                                    p25Var.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude()), df6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (df6Var.z0 != null && df6Var.F != null) {
                                ImageView imageView4 = df6Var.a;
                                int i5 = xrb.mj;
                                vsb.s(imageView4, i5, df6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                df6Var.a.setTag(Integer.valueOf(i5));
                                df6Var.Q.L(null);
                                df6Var.K0 = false;
                                df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        I0(false, false);
        ImageView imageView4 = new ImageView(context);
        this.c = imageView4;
        E0(imageView4);
        vsb.s(this.c, xrb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(xd6.M0(2131754842, null));
        this.X.addView(this.c, rwe.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: he6
            public final /* synthetic */ df6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p25 p25Var;
                byte b62 = b3;
                byte b7 = 4;
                df6 df6Var = this.b;
                byte b8 = 1;
                switch (b62) {
                    case 0:
                        df6Var.q0 = -1L;
                        df6Var.K0 = true;
                        if (df6Var.l0()) {
                            df6Var.r0 = true;
                            df6Var.I0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (df6Var.getParentActivity() != null && df6Var.z0 != null && df6Var.f0() && df6Var.F != null) {
                            ni5 ni5Var = df6Var.s;
                            if (ni5Var != null) {
                                ni5Var.f(true);
                            }
                            ef7.e1().edit().putInt("proximityhint", 3).commit();
                            qf6 h = df6Var.getLocationController().h(df6Var.m0);
                            if (df6Var.y) {
                                df6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                df6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ao4 ao4Var = df6Var.L;
                                if (ao4Var != null) {
                                    ao4Var.D0();
                                    df6Var.L = null;
                                }
                                df6Var.y = true;
                                df6Var.q0().k(0L, 25, 0, null, new me6(df6Var, (byte) 3), new f66(df6Var, h, (byte) 11));
                                break;
                            } else {
                                ao4 ao4Var2 = df6Var.L;
                                byte b9 = 6;
                                if (ao4Var2 == null) {
                                    df6Var.g0(500);
                                } else {
                                    gi2 gi2Var = (gi2) ao4Var2.b;
                                    gi2Var.getClass();
                                    try {
                                        vve vveVar = (vve) gi2Var.a;
                                        Parcel Q = vveVar.Q(vveVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        df6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        p4d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ig3.D(df6Var.m0) ? df6Var.getMessagesController().X1(Long.valueOf(df6Var.m0)) : null;
                                Activity parentActivity = df6Var.getParentActivity();
                                le6 le6Var = new le6(df6Var, b9);
                                g44 g44Var = new g44(df6Var, X1, (byte) 20);
                                me6 me6Var = new me6(df6Var, (byte) 4);
                                q09 q09Var = new q09(parentActivity);
                                q09Var.a = null;
                                q09Var.d = -1;
                                q09Var.e = false;
                                q09Var.f = false;
                                q09Var.h = null;
                                q09Var.n = new Rect();
                                q09Var.x = true;
                                q09Var.G = v43.h;
                                q09Var.setWillNotDraw(false);
                                q09Var.R = me6Var;
                                q09Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                vsb.x(q09Var, mutate, xrb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                q09Var.y = i32;
                                m09 m09Var = new m09(q09Var.getContext());
                                q09Var.w = m09Var;
                                m09Var.setBackgroundDrawable(mutate);
                                m09Var.setPadding(i32, (hl.M(8.0f) + rect.top) - 1, i32, 0);
                                m09Var.setVisibility(4);
                                q09Var.addView(m09Var, 0, rwe.e(-1, -2, 80));
                                xd6.l();
                                q09Var.P = xd6.g0.booleanValue();
                                q09Var.N = X1;
                                q09Var.J = le6Var;
                                kt7 kt7Var = new kt7(parentActivity, null);
                                q09Var.H = kt7Var;
                                kt7Var.setTextOffset(hl.M(10.0f));
                                kt7Var.setItemCount(5);
                                kt7 kt7Var2 = new kt7(parentActivity, null);
                                q09Var.I = kt7Var2;
                                kt7Var2.setItemCount(5);
                                kt7Var2.setTextOffset(-hl.M(10.0f));
                                n09 n09Var = new n09(q09Var, parentActivity);
                                q09Var.Q = n09Var;
                                n09Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                n09Var.addView(frameLayout2, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(xd6.M0(2131748502, null));
                                se4.x(textView22, xrb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new e02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                n09Var.addView(linearLayout, rwe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                q09Var.L = textView3;
                                o09 o09Var = new o09(parentActivity);
                                q09Var.K = o09Var;
                                linearLayout.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
                                kt7Var.setFormatter(new l09(q09Var, (byte) 0));
                                kt7Var.setMinValue(0);
                                kt7Var.setMaxValue(10);
                                kt7Var.setWrapSelectorWheel(false);
                                kt7Var.setTextOffset(hl.M(20.0f));
                                l09 l09Var = new l09(q09Var, (byte) 1);
                                kt7Var.setOnValueChangedListener(l09Var);
                                kt7Var2.setMinValue(0);
                                kt7Var2.setMaxValue(10);
                                kt7Var2.setWrapSelectorWheel(false);
                                kt7Var2.setTextOffset(-hl.M(20.0f));
                                linearLayout.addView(kt7Var2, rwe.l(0.5f, 0, lq7.s4));
                                kt7Var2.setFormatter(new l09(q09Var, (byte) 2));
                                kt7Var2.setOnValueChangedListener(l09Var);
                                kt7Var.setValue(0);
                                kt7Var2.setValue(6);
                                n09Var.addView(frameLayout3, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                                o09Var.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                o09Var.setGravity(17);
                                vsb.X(o09Var, xrb.Ji, null);
                                o09Var.setTextSize(1, 14.0f);
                                o09Var.setMaxLines(2);
                                o09Var.setTypeface(hl.o());
                                o09Var.setBackgroundDrawable(prb.f(xrb.Fi, 4.0f));
                                frameLayout3.addView(o09Var, rwe.c(48.0f, -1));
                                o09Var.setOnClickListener(new yx5(q09Var, g44Var, (byte) 29));
                                textView3.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                                textView3.setGravity(17);
                                vsb.X(textView3, xrb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, rwe.c(48.0f, -1));
                                m09Var.addView(n09Var, rwe.e(-1, -2, 51));
                                df6Var.O = q09Var;
                                ((FrameLayout) df6Var.fragmentView).addView(q09Var, rwe.c(-1.0f, -1));
                                q09 q09Var2 = df6Var.O;
                                q09Var2.r = false;
                                AnimatorSet animatorSet = q09Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    q09Var2.s = null;
                                }
                                m09 m09Var2 = q09Var2.w;
                                Point point = hl.q;
                                m09Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (q09Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!q09Var2.r) {
                                    m09Var2.setVisibility(0);
                                    if (q09Var2.x) {
                                        q09Var2.setLayerType(2, null);
                                    }
                                    m09Var2.setTranslationY(m09Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q09Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) View.TRANSLATION_Y, 0.0f));
                                    q09Var2.s.setDuration(400L);
                                    q09Var2.s.setStartDelay(20L);
                                    q09Var2.s.setInterpolator(q09Var2.G);
                                    q09Var2.s.addListener(new p09(q09Var2, b8));
                                    lq7.e().k(99, 512);
                                    q09Var2.s.start();
                                }
                                q09Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            df6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ed4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = df6Var.N0;
                        Activity parentActivity2 = df6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (df6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(df6Var.getParentActivity());
                                int i4 = xrb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, df6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, df6Var.getResourceProvider());
                                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747023, null));
                                id idVar = alertDialog$Builder.a;
                                idVar.U = T2;
                                alertDialog$Builder.g(xd6.M0(2131747019, null), new le6(df6Var, b7));
                                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                df6Var.showDialog(idVar);
                                break;
                            }
                        } else if (df6Var.f0() || b10 == 3) {
                            if ((df6Var.J0 != null && b10 != 3) || df6Var.H0 != null) {
                                if (df6Var.z0 != null && (p25Var = df6Var.F) != null) {
                                    p25Var.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude()), df6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (df6Var.z0 != null && df6Var.F != null) {
                                ImageView imageView42 = df6Var.a;
                                int i5 = xrb.mj;
                                vsb.s(imageView42, i5, df6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                df6Var.a.setTag(Integer.valueOf(i5));
                                df6Var.Q.L(null);
                                df6Var.K0 = false;
                                df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new dm5(df6Var.z0.getLatitude(), df6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = ig3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        a77 a77Var4 = this.J0;
        if (a77Var4 != null && a77Var4.C3()) {
            a77 a77Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = a77Var5.k;
            if (message2.date + a77.n1(message2).period > currentTime && (!gd2.T(M0) || M0.megagroup)) {
                qf6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (ig3.D(this.m0) && this.J0.Z0() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ni5 ni5Var = new ni5(context, 1);
                this.s = ni5Var;
                ni5Var.setLayerType(i, null);
                ni5 ni5Var2 = this.s;
                ni5Var2.d = 4000L;
                ni5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, hl.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, rwe.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, hl.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                bf6Var.addView(this.e, rwe.c(-1.0f, -1));
                this.e.setOnTouchListener(new e02((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                vsb.s(this.f, xrb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, rwe.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = xrb.X5;
                vsb.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(hl.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(xd6.M0(2131747902, null));
                TextView m = tn8.m(this.e, this.h, rwe.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                vsb.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
                this.e.addView(this.n, rwe.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new fu((byte) 25, context, (Object) this);
                jl0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                ol0 ol0Var = new ol0(getResourceProvider());
                ol0Var.e = new wz((byte) 21);
                ol0Var.f(-1, 553648127);
                ol0Var.e(0, 0);
                ol0Var.d(372454195, 0);
                float O = hl.O(8.0f);
                float f = -hl.O(0.6666667f);
                ol0Var.n = O;
                ol0Var.r = f;
                ol0Var.f = hl.O(0.55f);
                ol0Var.h = 0.0f;
                c2.q(ol0Var);
                c2.t(hl.M(29.0f), hl.M(29.0f), 0.0f, 0.0f);
                c2.r(hl.M(12.0f));
                this.Z = c2;
                fu fuVar = this.R;
                long j = this.m0;
                trb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                te6 te6Var2 = new te6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = te6Var2;
                fuVar.setAdapter(te6Var2);
                fu fuVar2 = this.R;
                e76 e76Var = new e76(1, false);
                this.V = e76Var;
                fuVar2.setLayoutManager(e76Var);
                if (this.T0 != null) {
                    this.S0 = new p75(context, this.resourceProvider);
                    we6 we6Var = new we6(this, context, new qma(this), this, new ve6(this), getResourceProvider());
                    this.R0 = we6Var;
                    vsb.h(i2, getResourceProvider(), we6Var);
                    this.R0.addView(this.S0, rwe.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    lc3 lc3Var = new lc3();
                    lc3Var.m = false;
                    lc3Var.C = false;
                    lc3Var.o(v43.h);
                    lc3Var.n(350L);
                    this.R.setItemAnimator(lc3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                bf6Var.addView(this.R, rwe.e(-1, -1, 51));
                a77Var = this.J0;
                if (a77Var != null && (message = a77Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    te6 te6Var3 = this.Q;
                    te6Var3.I = this.J0.k.media.address;
                    te6Var3.Q();
                }
                this.R.setOnScrollListener(new qe6(this, b3));
                ((lc3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new g44(this, context, (byte) 18));
                this.R.setOnItemClickListener(new fa9(this) { // from class: ke6
                    public final /* synthetic */ df6 b;

                    {
                        this.b = this;
                    }

                    @Override // fa9
                    public final void d(int i5, View view) {
                        a77 a77Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        df6 df6Var = this.b;
                        switch (b7) {
                            case 0:
                                df6Var.q0 = -1L;
                                byte b8 = df6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (a77Var6 = df6Var.J0) != null && (!a77Var6.C3() || b8 == 6)) {
                                            p25 p25Var = df6Var.F;
                                            if (p25Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                                                p25Var.b(((o8f) j2).newCameraUpdateLatLngZoom(new dm5(geoPoint.lat, geoPoint._long), df6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (df6Var.M0 != null && df6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = hl.c0(df6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = hl.c0(df6Var.A0.getLongitude());
                                                df6Var.M0.b(tL_messageMediaGeo, df6Var.N0, true, 0, 0L);
                                                df6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !df6Var.getLocationController().i(df6Var.m0) || df6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !df6Var.getLocationController().i(df6Var.m0) || df6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = df6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof ye6) {
                                                            ye6 ye6Var = (ye6) I;
                                                            df6Var.q0 = ye6Var.a;
                                                            if (df6Var.r0) {
                                                                df6Var.r0 = false;
                                                                df6Var.Q0();
                                                            }
                                                            df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ye6Var.e.a(), df6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        df6Var.M0.b((TLRPC.TL_messageMediaVenue) I, df6Var.N0, true, 0, 0L);
                                                        df6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!df6Var.getLocationController().i(df6Var.m0)) {
                                                    df6Var.B0(false);
                                                    break;
                                                } else {
                                                    df6Var.getLocationController().k(df6Var.m0);
                                                    df6Var.Q.f();
                                                    df6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                df6Var.B0(df6Var.getLocationController().h(df6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            df6Var.getLocationController().k(df6Var.m0);
                                            df6Var.Q.f();
                                            df6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        p25 p25Var2 = df6Var.F;
                                        if (p25Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = df6Var.H0.geo_point;
                                            p25Var2.b(((o8f) j3).newCameraUpdateLatLngZoom(new dm5(geoPoint2.lat, geoPoint2._long), df6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) df6Var.Q.I(i5)) != null) {
                                    if (df6Var.m0 != 0) {
                                        id[] idVarArr = {new id(3, null, df6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = df6Var.getMessagesController().h1(-df6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        idVarArr[0].setOnCancelListener(new gt0(df6Var, df6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new n85(df6Var, idVarArr, tL_messageMediaVenue, b10)), b9));
                                        df6Var.showDialog(idVarArr[0]);
                                        break;
                                    } else {
                                        df6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        df6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                df6Var.s0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                bf6Var.addView(this.P, bf6Var.indexOfChild(this.R), rwe.e(-1, -1, 51));
                am5 onCreateMapView = ((o8f) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((st) ((km2) onCreateMapView).b).setAlpha(0.0f);
                am5 am5Var = this.H;
                km2 km2Var = (km2) am5Var;
                km2Var.c = new le6(this, b2);
                km2Var.d = new le6(this, b3);
                km2Var.e = new me6(this, (byte) 7);
                new Thread(new ne6(this, am5Var, b3)).start();
                a77Var2 = this.J0;
                if (a77Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, rwe.e(62, 76, 49));
                            de0 de0Var = new de0(context);
                            de0Var.setRoundRadius(hl.M(26.0f));
                            de0Var.g(M0, new rb0(M0));
                            frameLayout2.addView(de0Var, rwe.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = se4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, rwe.e(28, 48, 49));
                            this.U = k;
                        }
                        ra9 ra9Var = new ra9(context, null);
                        this.S = ra9Var;
                        byte b7 = 8;
                        ra9Var.setVisibility(8);
                        this.S.setLayoutManager(new e76(1, false));
                        v42 v42Var2 = new v42(this, context, getResourceProvider(), b == 8);
                        this.T = v42Var2;
                        v42Var2.n = new le6(this, b7);
                        bf6Var.addView(this.S, rwe.e(-1, -1, 51));
                        this.S.setOnScrollListener(new qe6(this, b2));
                        this.S.setOnItemClickListener(new fa9(this) { // from class: ke6
                            public final /* synthetic */ df6 b;

                            {
                                this.b = this;
                            }

                            @Override // fa9
                            public final void d(int i5, View view) {
                                a77 a77Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                df6 df6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        df6Var.q0 = -1L;
                                        byte b8 = df6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (a77Var6 = df6Var.J0) != null && (!a77Var6.C3() || b8 == 6)) {
                                                    p25 p25Var = df6Var.F;
                                                    if (p25Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                                                        p25Var.b(((o8f) j2).newCameraUpdateLatLngZoom(new dm5(geoPoint.lat, geoPoint._long), df6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (df6Var.M0 != null && df6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = hl.c0(df6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = hl.c0(df6Var.A0.getLongitude());
                                                        df6Var.M0.b(tL_messageMediaGeo, df6Var.N0, true, 0, 0L);
                                                        df6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !df6Var.getLocationController().i(df6Var.m0) || df6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !df6Var.getLocationController().i(df6Var.m0) || df6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = df6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof ye6) {
                                                                    ye6 ye6Var = (ye6) I;
                                                                    df6Var.q0 = ye6Var.a;
                                                                    if (df6Var.r0) {
                                                                        df6Var.r0 = false;
                                                                        df6Var.Q0();
                                                                    }
                                                                    df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ye6Var.e.a(), df6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                df6Var.M0.b((TLRPC.TL_messageMediaVenue) I, df6Var.N0, true, 0, 0L);
                                                                df6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!df6Var.getLocationController().i(df6Var.m0)) {
                                                            df6Var.B0(false);
                                                            break;
                                                        } else {
                                                            df6Var.getLocationController().k(df6Var.m0);
                                                            df6Var.Q.f();
                                                            df6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        df6Var.B0(df6Var.getLocationController().h(df6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    df6Var.getLocationController().k(df6Var.m0);
                                                    df6Var.Q.f();
                                                    df6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                p25 p25Var2 = df6Var.F;
                                                if (p25Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = df6Var.H0.geo_point;
                                                    p25Var2.b(((o8f) j3).newCameraUpdateLatLngZoom(new dm5(geoPoint2.lat, geoPoint2._long), df6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) df6Var.Q.I(i5)) != null) {
                                            if (df6Var.m0 != 0) {
                                                id[] idVarArr = {new id(3, null, df6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = df6Var.getMessagesController().h1(-df6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                idVarArr[0].setOnCancelListener(new gt0(df6Var, df6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new n85(df6Var, idVarArr, tL_messageMediaVenue, b10)), b9));
                                                df6Var.showDialog(idVarArr[0]);
                                                break;
                                            } else {
                                                df6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                df6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        df6Var.s0(i5);
                                        break;
                                }
                            }
                        });
                        a77 a77Var6 = this.J0;
                        if (a77Var6 != null && b == 6) {
                            te6 te6Var4 = this.Q;
                            te6Var4.O = a77Var6;
                            te6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(hl.M(10.0f));
                            undoViewArr[i5].setTranslationZ(hl.M(5.0f));
                            FrameLayout.LayoutParams d = rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = hl.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = xrb.lj;
                            vsb.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        eg0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.b(view));
                        bf6Var.addView(this.navigationBarFadeView, rwe.e(-1, 0, 80));
                        baseSimpleGlass.i(bf6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new mr0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        ra9 ra9Var2 = this.S;
                        if (ra9Var2 != null) {
                            this.glassEngine.b(ra9Var2);
                        }
                        if (baseSimpleGlass.g != null && qia.f()) {
                            this.e0 = new sm6(new me6(this, (byte) 2));
                        }
                        c0();
                        N0();
                        return this.fragmentView;
                    }
                    b = b5;
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        ni5 ni5Var3 = new ni5(context, 1);
        this.s = ni5Var3;
        ni5Var3.setLayerType(i, null);
        ni5 ni5Var22 = this.s;
        ni5Var22.d = 4000L;
        ni5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, hl.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, rwe.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, hl.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        bf6Var.addView(this.e, rwe.c(-1.0f, -1));
        this.e.setOnTouchListener(new e02((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        vsb.s(this.f, xrb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, rwe.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = xrb.X5;
        vsb.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(hl.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(xd6.M0(2131747902, null));
        TextView m2 = tn8.m(this.e, this.h, rwe.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        vsb.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
        this.e.addView(this.n, rwe.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new fu((byte) 25, context, (Object) this);
        jl0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        ol0 ol0Var2 = new ol0(getResourceProvider());
        ol0Var2.e = new wz((byte) 21);
        ol0Var2.f(-1, 553648127);
        ol0Var2.e(0, 0);
        ol0Var2.d(372454195, 0);
        float O2 = hl.O(8.0f);
        float f2 = -hl.O(0.6666667f);
        ol0Var2.n = O2;
        ol0Var2.r = f2;
        ol0Var2.f = hl.O(0.55f);
        ol0Var2.h = 0.0f;
        c22.q(ol0Var2);
        c22.t(hl.M(29.0f), hl.M(29.0f), 0.0f, 0.0f);
        c22.r(hl.M(12.0f));
        this.Z = c22;
        fu fuVar3 = this.R;
        long j2 = this.m0;
        trb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        te6 te6Var22 = new te6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = te6Var22;
        fuVar3.setAdapter(te6Var22);
        fu fuVar22 = this.R;
        e76 e76Var2 = new e76(1, false);
        this.V = e76Var2;
        fuVar22.setLayoutManager(e76Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        bf6Var.addView(this.R, rwe.e(-1, -1, 51));
        a77Var = this.J0;
        if (a77Var != null) {
            te6 te6Var32 = this.Q;
            te6Var32.I = this.J0.k.media.address;
            te6Var32.Q();
        }
        this.R.setOnScrollListener(new qe6(this, b3));
        ((lc3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new g44(this, context, (byte) 18));
        this.R.setOnItemClickListener(new fa9(this) { // from class: ke6
            public final /* synthetic */ df6 b;

            {
                this.b = this;
            }

            @Override // fa9
            public final void d(int i52, View view2) {
                a77 a77Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                df6 df6Var = this.b;
                switch (b72) {
                    case 0:
                        df6Var.q0 = -1L;
                        byte b8 = df6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (a77Var62 = df6Var.J0) != null && (!a77Var62.C3() || b8 == 6)) {
                                    p25 p25Var = df6Var.F;
                                    if (p25Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                                        p25Var.b(((o8f) j22).newCameraUpdateLatLngZoom(new dm5(geoPoint.lat, geoPoint._long), df6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (df6Var.M0 != null && df6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = hl.c0(df6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = hl.c0(df6Var.A0.getLongitude());
                                        df6Var.M0.b(tL_messageMediaGeo, df6Var.N0, true, 0, 0L);
                                        df6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !df6Var.getLocationController().i(df6Var.m0) || df6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !df6Var.getLocationController().i(df6Var.m0) || df6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = df6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof ye6) {
                                                    ye6 ye6Var = (ye6) I;
                                                    df6Var.q0 = ye6Var.a;
                                                    if (df6Var.r0) {
                                                        df6Var.r0 = false;
                                                        df6Var.Q0();
                                                    }
                                                    df6Var.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ye6Var.e.a(), df6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                df6Var.M0.b((TLRPC.TL_messageMediaVenue) I, df6Var.N0, true, 0, 0L);
                                                df6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!df6Var.getLocationController().i(df6Var.m0)) {
                                            df6Var.B0(false);
                                            break;
                                        } else {
                                            df6Var.getLocationController().k(df6Var.m0);
                                            df6Var.Q.f();
                                            df6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        df6Var.B0(df6Var.getLocationController().h(df6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    df6Var.getLocationController().k(df6Var.m0);
                                    df6Var.Q.f();
                                    df6Var.finishFragment();
                                    break;
                                }
                            } else {
                                p25 p25Var2 = df6Var.F;
                                if (p25Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = df6Var.H0.geo_point;
                                    p25Var2.b(((o8f) j3).newCameraUpdateLatLngZoom(new dm5(geoPoint2.lat, geoPoint2._long), df6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) df6Var.Q.I(i52)) != null) {
                            if (df6Var.m0 != 0) {
                                id[] idVarArr = {new id(3, null, df6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = df6Var.getMessagesController().h1(-df6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                idVarArr[0].setOnCancelListener(new gt0(df6Var, df6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new n85(df6Var, idVarArr, tL_messageMediaVenue, b10)), b9));
                                df6Var.showDialog(idVarArr[0]);
                                break;
                            } else {
                                df6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                df6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        df6Var.s0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        bf6Var.addView(this.P, bf6Var.indexOfChild(this.R), rwe.e(-1, -1, 51));
        am5 onCreateMapView2 = ((o8f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((st) ((km2) onCreateMapView2).b).setAlpha(0.0f);
        am5 am5Var2 = this.H;
        km2 km2Var2 = (km2) am5Var2;
        km2Var2.c = new le6(this, b2);
        km2Var2.d = new le6(this, b3);
        km2Var2.e = new me6(this, (byte) 7);
        new Thread(new ne6(this, am5Var2, b3)).start();
        a77Var2 = this.J0;
        if (a77Var2 == null) {
        }
    }

    public final void d0(Canvas canvas, RectF rectF) {
        int i = xrb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ra9 ra9Var = this.S;
        if (ra9Var != null && ra9Var.getVisibility() == 0) {
            ra9 ra9Var2 = this.S;
            uk0.a(ra9Var2, canvas, rectF, ra9Var2, viewGroup);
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
            am5 am5Var = this.H;
            st stVar = am5Var != null ? (st) ((km2) am5Var).b : null;
            if (stVar != null && stVar.getParent() == this.P && stVar.getVisibility() == 0 && stVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && xmc.c(this.d0, this.P, rectF2)) {
                    if (stVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (stVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(stVar.getX(), stVar.getY(), stVar.getX() + stVar.getWidth(), stVar.getY() + stVar.getHeight());
                    sm6 sm6Var = this.e0;
                    float alpha = stVar.getAlpha();
                    Paint paint2 = sm6Var.c;
                    Bitmap bitmap = sm6Var.e;
                    if (bitmap != null && !bitmap.isRecycled() && alpha > 0.0f) {
                        paint2.setAlpha((int) (Math.min(1.0f, alpha) * 255.0f));
                        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint2);
                    }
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
            int M = hl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(lq7.i3);
                canvas.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            }
            fu fuVar = this.R;
            uk0.a(fuVar, canvas, rectF, fuVar, viewGroup);
            canvas.restore();
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        te6 te6Var;
        te6 te6Var2;
        if (i == lq7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == lq7.y4) {
            this.k0 = false;
            te6 te6Var3 = this.Q;
            if (te6Var3 != null) {
                te6Var3.O(false, false);
            }
            K0();
            return;
        }
        if (i == lq7.z4) {
            this.k0 = true;
            te6 te6Var4 = this.Q;
            if (te6Var4 != null) {
                te6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == lq7.G4) {
            te6 te6Var5 = this.Q;
            if (te6Var5 != null) {
                te6Var5.f();
            }
            Q0();
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            boolean z = false;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                a77 a77Var = (a77) arrayList.get(i3);
                boolean C3 = a77Var.C3();
                TLRPC.Message message = a77Var.k;
                if (C3) {
                    b0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && ig3.D(a77.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    ao4 ao4Var = this.L;
                    if (ao4Var != null) {
                        ao4Var.D0();
                        this.L = null;
                    }
                }
            }
            if (!z || (te6Var2 = this.Q) == null) {
                return;
            }
            te6Var2.N(this.o0);
            return;
        }
        if (i == lq7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                a77 a77Var2 = (a77) arrayList2.get(i4);
                if (a77Var2.C3()) {
                    TLRPC.Message message2 = a77Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    ye6 ye6Var = (ye6) this.p0.f(peer != null ? a77.B1(peer) : a77.B0(message2));
                    if (ye6Var != null) {
                        qf6 h = getLocationController().h(longValue);
                        if (h == null || h.b != a77Var2.e1()) {
                            TLRPC.Message message3 = a77Var2.k;
                            ye6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            dm5 dm5Var = new dm5(geoPoint.lat, geoPoint._long);
                            ye6Var.e.b(dm5Var);
                            if (this.q0 == ye6Var.a) {
                                this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ye6Var.e.a()));
                            }
                            o25 o25Var = ye6Var.f;
                            if (o25Var != null) {
                                o25Var.a();
                                ye6Var.f.b(dm5Var);
                                int i5 = a77Var2.k.media.heading;
                                if (i5 != 0) {
                                    ye6Var.f.c(i5);
                                    if (!ye6Var.g) {
                                        ye6Var.f.a.a(txd.b(R.drawable.map_pin_cone2));
                                        ye6Var.g = true;
                                    }
                                } else if (ye6Var.g) {
                                    ye6Var.f.c(0.0f);
                                    ye6Var.f.a.a(txd.b(R.drawable.map_pin_circle));
                                    ye6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (te6Var = this.Q) != null) {
                te6Var.f();
                q09 q09Var = this.O;
                if (q09Var != null) {
                    q09Var.c(true);
                }
            }
            if (z2) {
                Q0();
            }
        }
    }

    public final void e0() {
        jl0 jl0Var = this.Z;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        fu fuVar = this.R;
        if (fuVar != null) {
            fuVar.invalidate();
        }
        if (this.F != null) {
            int i = hl.B(getThemedColor(xrb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((o8f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    ao4 ao4Var = this.L;
                    if (ao4Var != null) {
                        ao4Var.R0(-1);
                        this.L.F0(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                ao4 ao4Var2 = this.L;
                if (ao4Var2 != null) {
                    ao4Var2.R0(-16777216);
                    this.L.F0(TLObject.FLAG_29);
                }
            }
            C0();
        }
    }

    public final boolean f0() {
        if (i0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = xrb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = xd6.M0(2131749293, null);
                    alertDialog$Builder.j(xd6.M0(2131751763, null), new le6(this, (byte) 5));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean finishFragment(boolean z) {
        if (z0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final void g0(int i) {
        o5f vveVar;
        if (this.F == null) {
            return;
        }
        byte b = 2;
        boolean z = false;
        List<hm5> asList = Arrays.asList(new gm5(), new fm5());
        wl5 onCreateCircleOptions = ((o8f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        ii2 ii2Var = (ii2) ((zh4) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        ii2Var.getClass();
        ii2Var.a = latLng;
        double d = i;
        ii2 ii2Var2 = (ii2) ((zh4) onCreateCircleOptions).b;
        ii2Var2.b = d;
        if (r0()) {
            ii2Var2.d = -1771658281;
            ii2Var2.e = 476488663;
        } else {
            ii2Var2.d = -1774024971;
            ii2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (hm5 hm5Var : asList) {
            if (hm5Var instanceof gm5) {
                arrayList.add(new k63(20.0f, (byte) 1));
            } else if (hm5Var instanceof fm5) {
                arrayList.add(new k63(20.0f, (byte) 0));
            }
        }
        ii2Var2.r = arrayList;
        ii2Var2.c = 2.0f;
        p25 p25Var = this.F;
        wn4 wn4Var = p25Var.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.b(R, ii2Var2);
            Parcel Q = hfeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = f1f.b;
            if (readStrongBinder == null) {
                vveVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                vveVar = queryLocalInterface instanceof o5f ? (o5f) queryLocalInterface : new vve(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            gi2 gi2Var = new gi2(vveVar);
            ao4 ao4Var = new ao4(p25Var, gi2Var, z, b);
            p25Var.c.put(gi2Var, ao4Var);
            this.L = ao4Var;
        } catch (RemoteException e) {
            p4d.k(e);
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
            arrayList.add(new xsb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wj));
            i++;
        }
        arrayList.add(new xsb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        kpa kpaVar = this.r;
        arrayList.add(new xsb(kpaVar != null ? kpaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.j5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.jj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.kj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pj));
        arrayList.add(new xsb(this.R, 393216, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.ej));
        arrayList.add(new xsb(this.R, 393216, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.hj));
        arrayList.add(new xsb(this.R, 393248, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.dj));
        arrayList.add(new xsb(this.R, 393248, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.gj));
        arrayList.add(new xsb(this.R, 196608, new Class[]{sf6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.Hi));
        return arrayList;
    }

    public final Bitmap h0(ye6 ye6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(hl.M(62.0f), hl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, hl.M(62.0f), hl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                rb0 rb0Var = new rb0((trb) null);
                TLRPC.User user = ye6Var.c;
                if (user != null) {
                    rb0Var.q(user);
                } else {
                    TLRPC.Chat chat = ye6Var.d;
                    if (chat != null) {
                        rb0Var.p(chat);
                    }
                }
                canvas.translate(hl.M(6.0f), hl.M(6.0f));
                rb0Var.setBounds(0, 0, hl.M(50.0f), hl.M(50.0f));
                rb0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = ye6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : ye6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = hl.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(hl.M(6.0f), hl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(hl.M(6.0f), hl.M(6.0f), hl.M(56.0f), hl.M(56.0f));
                    canvas.drawRoundRect(rectF, hl.M(25.0f), hl.M(25.0f), paint);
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
                ed4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean i0() {
        return this instanceof ju1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(getThemedColor(xrb.d6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0(ArrayList arrayList) {
        yl5 onCreateLatLngBoundsBuilder = this.n0 ? ((o8f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((bj4) onCreateLatLngBoundsBuilder).T(new dm5(geoPoint.lat, geoPoint._long));
                }
                b0(message);
                if (this.c.getVisibility() != 8 && a77.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new cf5((Object) this, (byte) 12)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.z0(0, hl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    bj4 bj4Var = (bj4) onCreateLatLngBoundsBuilder;
                    dm5 a = bj4Var.G().a();
                    dm5 y0 = y0(a, 100.0d, 100.0d);
                    bj4Var.T(y0(a, -100.0d, -100.0d));
                    bj4Var.T(y0);
                    m25 G = bj4Var.G();
                    if (arrayList.size() > 1) {
                        try {
                            vl5 newCameraUpdateLatLngBounds = ((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(G, hl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean l0() {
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
                ye6 ye6Var = (ye6) arrayList2.get(i2);
                o25 o25Var = ye6Var.e;
                if (o25Var != null && (message = ye6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(o25Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new dm5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    yl5 onCreateLatLngBoundsBuilder = ((o8f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        dm5 dm5Var = (dm5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((bj4) onCreateLatLngBoundsBuilder).T(dm5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = dm5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = dm5Var.b;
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
                                ed4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ed4.g(e, z2);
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
                        bj4 bj4Var = (bj4) onCreateLatLngBoundsBuilder;
                        bj4Var.T(new dm5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        bj4Var.T(new dm5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((bj4) onCreateLatLngBoundsBuilder).G(), hl.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    public final void m0(boolean z) {
        if (this.R != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = uv6.y(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = uv6.y(73.0f, measuredHeight, i);
                } else {
                    this.O0 = uv6.y(66.0f, measuredHeight, i);
                }
                we6 we6Var = this.R0;
                if (we6Var != null && we6Var.W(8) > 0) {
                    this.O0 -= hl.M(200.0f);
                }
                this.c0 = hl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = hl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((st) ((km2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = o0();
                    p25 p25Var = this.F;
                    if (p25Var != null) {
                        p25Var.n(hl.M(70.0f), 0, hl.M(70.0f), n0());
                    }
                    ((st) ((km2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    M0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -hl.M(i2));
                M0(false);
                this.R.post(new jw1(this, i2, b2));
            }
        }
    }

    public final int n0() {
        return hl.M(10.0f) + this.h0 + this.c0;
    }

    public final int o0() {
        return hl.M(10.0f) + this.O0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        q09 q09Var = this.O;
        if (q09Var == null) {
            am5 am5Var = this.H;
            if (am5Var == null || ((GLSurfaceView) ((km2) am5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                z0();
            }
        } else if (z) {
            q09Var.a();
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
        getNotificationCenter().b(this, lq7.s);
        lq7.e().b(this, lq7.y4);
        lq7.e().b(this, lq7.z4);
        lq7.e().b(this, lq7.G4);
        a77 a77Var = this.J0;
        if (a77Var != null && a77Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, lq7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sm6 sm6Var = this.e0;
        if (sm6Var != null) {
            sm6Var.i = true;
            sm6Var.g = false;
            sm6Var.d();
            sm6Var.d = null;
            sm6Var.e = null;
            sm6Var.f = null;
        }
        lq7.e().n(this, lq7.y4);
        lq7.e().n(this, lq7.z4);
        lq7.e().n(this, lq7.G4);
        getNotificationCenter().n(this, lq7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, lq7.m0);
        L0();
        if (this.G0 != null) {
            try {
                ((cn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            am5 am5Var = this.H;
            if (am5Var != null) {
                ((km2) am5Var).y();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        te6 te6Var = this.Q;
        if (te6Var != null) {
            te6Var.F();
        }
        v42 v42Var = this.T;
        if (v42Var != null) {
            v42Var.F();
        }
        me6 me6Var = this.Q0;
        if (me6Var != null) {
            hl.r(me6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ye6 ye6Var = (ye6) arrayList.get(i);
            ImageReceiver imageReceiver = ye6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                ye6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        er9 er9Var;
        super.onLowMemory();
        am5 am5Var = this.H;
        if (am5Var == null || !this.x0 || (er9Var = (er9) ((m1c) ((st) ((km2) am5Var).b).b).b) == null) {
            return;
        }
        try {
            q5f q5fVar = (q5f) er9Var.c;
            q5fVar.V(q5fVar.R(), 6);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        am5 am5Var = this.H;
        if (am5Var != null && this.x0) {
            try {
                ((km2) am5Var).z();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        L0();
        if (this.G0 != null) {
            try {
                ((cn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
        O0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
        hl.z2(getParentActivity(), this.classGuid);
        am5 am5Var = this.H;
        if (am5Var != null && this.x0) {
            try {
                ((km2) am5Var).A();
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        }
        this.y0 = true;
        J0();
        K0();
        C0();
        m0(true);
        if (i0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        me6 me6Var = this.Q0;
        if (me6Var != null) {
            hl.r(me6Var);
            hl.e3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            kpa kpaVar = this.r;
            if (kpaVar == null || kpaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(xrb.j5));
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((st) ((km2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((st) ((km2) this.H).b).getParent()).removeView((st) ((km2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((st) ((km2) this.H).b, 0, rwe.e(-1, o0(), 51));
            M0(false);
            x0();
            C0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((st) ((km2) this.H).b, 0, rwe.e(-1, -1, 51));
        }
    }

    public final boolean p0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(a77.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            j0(arrayList);
        }
        if (ig3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (gd2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = a77.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new jv2(this, B0, (byte) 1));
        return arrayList != null;
    }

    public final UndoView q0() {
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

    public final boolean r0() {
        return (getResourceProvider() == null && xrb.I.o()) || hl.B(getThemedColor(xrb.d6)) < 0.721f;
    }

    public final /* synthetic */ void s0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.o(true);
        boolean equals = "pin".equals(H.icon);
        p25 p25Var = this.F;
        if (equals) {
            e = p25Var.e();
            f = 4.0f;
        } else {
            e = p25Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        p25 p25Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        p25Var2.b(((o8f) j).newCameraUpdateLatLngZoom(new dm5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void t0() {
        me6 me6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (me6Var = this.Q0) == null) {
            return;
        }
        hl.e3(me6Var, 5000L);
    }

    public final /* synthetic */ void u0() {
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, TLRPC.User user, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            H0(i, 0, user);
            return;
        }
        qf6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = rf6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = hl.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = hl.c0(location.getLongitude());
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
            inputMedia.heading = rf6.e(location);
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
            a77 a77Var = h.h;
            if (a77Var != null && (message = a77Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().s1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            lq7.e().k(lq7.G4, new Object[0]);
        }
    }

    public final /* synthetic */ void w0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void x0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = ef7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (ig3.D(this.m0)) {
            this.s.u(xd6.a0("ProximityTooltioUser", null, 2131746331, jfc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(xd6.M0(2131746332, null));
        }
        this.s.w();
    }

    public final boolean z0() {
        GLSurfaceView gLSurfaceView;
        am5 am5Var = this.H;
        if (am5Var == null || (gLSurfaceView = (GLSurfaceView) ((km2) am5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new f66(this, gLSurfaceView, (byte) 10));
        return true;
    }
}
