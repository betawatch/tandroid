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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ug6 extends e implements zr7 {
    public Location A0;
    public int B0;
    public gr2 C0;
    public f45 D0;
    public boolean E;
    public boolean E0;
    public g45 F;
    public kn5 F0;
    public mn5 G;
    public cg6 G0;
    public rn5 H;
    public TLRPC.TL_channelLocation H0;
    public mn5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public s87 J0;
    public float K;
    public boolean K0;
    public dm4 L;
    public boolean L0;
    public double M;
    public qg6 M0;
    public boolean N;
    public final byte N0;
    public k29 O;
    public int O0;
    public b6 P;
    public og6 P0;
    public kg6 Q;
    public dg6 Q0;
    public ru R;
    public ng6 R0;
    public lc9 S;
    public g95 S0;
    public z52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public u86 V;
    public boolean V0;
    public hra W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public gm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public hra d;
    public TextureView d0;
    public LinearLayout e;
    public io6 e0;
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
    public final zl6 p0;
    public long q0;
    public hra r;
    public boolean r0;
    public ek5 s;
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
    public ug6(int i) {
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
        this.p0 = new zl6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (ol.q.x - a.getCurrentActionBarHeight()) - ol.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        ol.b0();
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

    public static un5 z0(un5 un5Var, double d, double d2) {
        double d3 = un5Var.a;
        return new un5(d3 + Math.toDegrees(d / 6366198.0d), un5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        rn5 rn5Var = this.H;
        if (rn5Var == null || (gLSurfaceView = (GLSurfaceView) ((rn2) rn5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new w96(this, gLSurfaceView, (byte) 9));
        return true;
    }

    public final void B0(pg6 pg6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (pg6Var == null || (message = pg6Var.b) == null) {
            s87 s87Var = this.J0;
            if (s87Var != null) {
                TLRPC.GeoPoint geoPoint = s87Var.k.media.geo;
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
        boolean z = d21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User X1 = uh3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(qj.B(getParentActivity(), z, X1, new hj7() { // from class: fg6
            @Override // hj7
            public final void a(int i) {
                boolean z2 = z;
                ug6.this.w0(i, X1, z2);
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
            eu euVar = (eu) ((rn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(euVar, TextureView.class);
            this.d0 = textureView2;
            io6 io6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(euVar, SurfaceView.class) : null;
            if (io6Var.d != surfaceView2) {
                io6Var.d = surfaceView2;
                io6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof rg6)) {
                    this.d0.setSurfaceTextureListener(new rg6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof rg6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new rg6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        pg6 pg6Var = (pg6) this.p0.f(getUserConfig().e());
        hh6 h = getLocationController().h(this.m0);
        if (pg6Var != null && h != null && pg6Var.b.id == h.b) {
            un5 un5Var = new un5(location.getLatitude(), location.getLongitude());
            pg6Var.e.b(un5Var);
            f45 f45Var = pg6Var.f;
            if (f45Var != null) {
                f45Var.b(un5Var);
            }
            if (this.q0 == pg6Var.a) {
                this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(pg6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            un5 un5Var2 = new un5(location.getLatitude(), location.getLongitude());
            kg6 kg6Var = this.Q;
            if (kg6Var != null) {
                kg6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(un5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(un5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        k29 k29Var = this.O;
        if (k29Var != null) {
            k29Var.c(true);
        }
        dm4 dm4Var = this.L;
        if (dm4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            mj2 mj2Var = (mj2) dm4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            mj2Var.getClass();
            try {
                vxe vxeVar = (vxe) mj2Var.a;
                Parcel R = vxeVar.R();
                bsd.b(R, latLng);
                vxeVar.V(R, 3);
            } catch (RemoteException e) {
                g7d.k(e);
                return;
            }
        }
        gr2 gr2Var = this.C0;
        if (gr2Var != null) {
            gr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        gm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(h0e.l(getResourceProvider()));
        c.s(ol.M(23.0f));
        c.r(ol.M(6.0f));
        view.setBackground(c);
        d5f.a(view);
    }

    public final void G0(s87 s87Var) {
        this.J0 = s87Var;
        this.m0 = s87.B0(s87Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(pg6 pg6Var) {
        if (pg6Var.h == null) {
            TLRPC.User user = pg6Var.c;
            TLRPC.Chat chat = pg6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            oc0 oc0Var = new oc0((rtb) null);
            if (user != null) {
                oc0Var.q(user);
            } else {
                oc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new x54(this, pg6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, oc0Var, null);
            pg6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = ol.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = ol.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = ih6.e(this.z0);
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
        k29 k29Var = this.O;
        if (k29Var != null) {
            k29Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(j63.h).setDuration(420L).withEndAction(new wgc((byte) 24, this, z)).start();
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
        gr2 gr2Var = this.C0;
        if (gr2Var == null) {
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
                gr2Var = new gr2(new cg6(this, (byte) 3));
                this.C0 = gr2Var;
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        gr2Var.a(this.z0);
        gr2 gr2Var2 = this.C0;
        if (gr2Var2.f) {
            return;
        }
        try {
            if (gr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                gr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                gr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    gr2Var2.d = gr2Var2.b.getDefaultSensor(1);
                    gr2Var2.e = gr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = gr2Var2.c;
            if (sensor != null) {
                gr2Var2.b.registerListener(gr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = gr2Var2.d;
                if (sensor2 == null || gr2Var2.e == null) {
                    return;
                }
                gr2Var2.b.registerListener(gr2Var2, sensor2, 1);
                gr2Var2.b.registerListener(gr2Var2, gr2Var2.e, 1);
            }
            gr2Var2.f = true;
            gr2Var2.I = 0L;
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            kn5 onCreateLocationRequest = ((no3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((c45) onCreateLocationRequest).c();
            ((c45) this.F0).b();
            ((c45) this.F0).a();
            this.G0 = new cg6(this, (byte) 2);
        }
        try {
            ((no3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void M0() {
        gr2 gr2Var = this.C0;
        if (gr2Var == null || !gr2Var.f) {
            return;
        }
        gr2Var.f = false;
        gr2Var.x = false;
        try {
            gr2Var.b.unregisterListener(gr2Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        od9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -ol.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            rn5 rn5Var = this.H;
            if (i2 <= 0) {
                if (((eu) ((rn2) rn5Var).b).getVisibility() == 0) {
                    ((eu) ((rn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((eu) ((rn2) rn5Var).b).getVisibility() == 4) {
                ((eu) ((rn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((eu) ((rn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((my6.x(53.0f, i2 - this.h0, ol.M(46.0f) + ch0.h(this.mSystemInsets.b)) - ol.M(7.0f)) / ol.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - ol.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((eu) ((rn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            g45 g45Var = this.F;
            if (g45Var != null) {
                g45Var.n(ol.M(70.0f), 0, ol.M(70.0f), o0());
            }
            ((eu) ((rn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        lc9 lc9Var = this.S;
        if (!z) {
            lc9Var.setEmptyView(this.e);
            return;
        }
        lc9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        rn5 rn5Var;
        b6 b6Var;
        io6 io6Var = this.e0;
        if (io6Var == null || (rn5Var = this.H) == null) {
            return;
        }
        eu euVar = (eu) ((rn2) rn5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && euVar.getParent() != null && euVar.getVisibility() == 0;
        if (io6Var.g != z) {
            io6Var.g = z;
            if (z) {
                io6Var.c();
            } else {
                io6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        gr2 gr2Var = this.C0;
        boolean z2 = gr2Var != null && gr2Var.H;
        try {
            f45 f45Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (f45Var == null) {
                fj4 fj4Var = (fj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((cp6) fj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                cp6 cp6Var = (cp6) fj4Var.b;
                cp6Var.r = true;
                cp6Var.e = 0.5f;
                cp6Var.f = 0.5f;
                cp6Var.d = wzd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(fj4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                bp6 bp6Var = f45Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                bp6Var.getClass();
                try {
                    ysf ysfVar = (ysf) bp6Var.a;
                    Parcel R = ysfVar.R();
                    bsd.b(R, latLng);
                    ysfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new pr2(e);
                }
            }
            f45 f45Var2 = this.D0;
            if (f45Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    f45Var2.a.a(wzd.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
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
            TLRPC.Message message = ((pg6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.n5));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.Ji));
        hashSet.add(Integer.valueOf(wtb.fj));
        hashSet.add(Integer.valueOf(wtb.ij));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.xj));
    }

    public final pg6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = s87.B1(message.from_id);
        zl6 zl6Var = this.p0;
        pg6 pg6Var = (pg6) zl6Var.f(B1);
        if (pg6Var == null) {
            pg6Var = new pg6();
            pg6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                pg6Var.c = getMessagesController().X1(Long.valueOf(pg6Var.b.from_id.user_id));
                pg6Var.a = pg6Var.b.from_id.user_id;
            } else {
                long B0 = s87.B0(message);
                if (uh3.D(B0)) {
                    pg6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    pg6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                pg6Var.a = B0;
            }
            H0(pg6Var);
            try {
                fj4 fj4Var = (fj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                cp6 cp6Var = (cp6) fj4Var.b;
                cp6 cp6Var2 = (cp6) fj4Var.b;
                cp6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(pg6Var);
                if (i0 != null) {
                    cp6Var2.d = wzd.a(i0);
                    cp6Var2.e = 0.5f;
                    cp6Var2.f = 0.8010882f;
                    pg6Var.e = this.F.a(fj4Var);
                    if (!lhc.D(pg6Var.c)) {
                        fj4 fj4Var2 = (fj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((cp6) fj4Var2.b).a = new LatLng(d, d2);
                        cp6 cp6Var3 = (cp6) fj4Var2.b;
                        cp6Var3.r = true;
                        cp6Var3.e = 0.5f;
                        cp6Var3.f = 0.5f;
                        f45 a = this.F.a(fj4Var2);
                        pg6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            pg6Var.f.a.a(wzd.b(R.drawable.map_pin_cone2));
                            pg6Var.g = true;
                        } else {
                            a.c(0.0f);
                            pg6Var.f.a.a(wzd.b(R.drawable.map_pin_circle));
                            pg6Var.g = false;
                        }
                    }
                    this.o0.add(pg6Var);
                    zl6Var.k(pg6Var.a, pg6Var);
                    hh6 h = getLocationController().h(this.m0);
                    if (pg6Var.a == getUserConfig().e() && h != null && pg6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        bp6 bp6Var = pg6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        bp6Var.getClass();
                        try {
                            ysf ysfVar = (ysf) bp6Var.a;
                            Parcel R = ysfVar.R();
                            bsd.b(R, latLng);
                            ysfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new pr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
        } else {
            pg6Var.b = message;
            bp6 bp6Var2 = pg6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            bp6Var2.getClass();
            try {
                ysf ysfVar2 = (ysf) bp6Var2.a;
                Parcel R2 = ysfVar2.R();
                bsd.b(R2, latLng2);
                ysfVar2.V(R2, 3);
                if (this.q0 == pg6Var.a) {
                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(pg6Var.e.a()));
                }
            } catch (RemoteException e3) {
                g7d.k(e3);
                return null;
            }
        }
        k29 k29Var = this.O;
        if (k29Var != null) {
            k29Var.c(true);
        }
        R0();
        return pg6Var;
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
        s87 s87Var;
        s87 s87Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        kg6 kg6Var = this.Q;
        if (kg6Var != null) {
            kg6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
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
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ig6(this));
        gra E = this.simpleActionBar.E();
        hra a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, of6.M0(2131748433, null));
        this.d.e(3, R.drawable.msg_satellite, of6.M0(2131745663, null));
        this.d.e(4, R.drawable.msg_hybrid, of6.M0(2131749021, null));
        this.d.setContentDescription(of6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(of6.M0(2131752177, null));
        } else {
            s87 s87Var3 = this.J0;
            if (s87Var3 == null) {
                this.simpleActionBar.setTitle(of6.M0(2131745171, null));
                if (b5 != 4) {
                    hra a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new o20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(of6.M0(2131745551, null));
                    this.r.setContentDescription(of6.M0(2131745551, null));
                }
            } else if (s87Var3.C3()) {
                this.simpleActionBar.setTitle(of6.M0(2131753951, null));
                hra a3 = E.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, of6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(of6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(of6.M0(2131745119, null));
                    }
                }
                if (b5 != 3) {
                    hra a4 = E.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, of6.M0(2131747510, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, of6.M0(2131745327, null));
                    }
                    this.W.setContentDescription(of6.M0(2131754834, null));
                }
            }
        }
        FrameLayout sg6Var = new sg6(this, context);
        this.fragmentView = sg6Var;
        int i2 = wtb.h5;
        uub.h(i2, getResourceProvider(), sg6Var);
        this.h0 = ol.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new yb1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, sye.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = sye.e(-1, -2, 83);
        e.bottomMargin = ol.M(1.0f) + ol.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            uub.X(textView, wtb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(ol.o());
            textView.setGravity(17);
            textView.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
            this.simpleActionBar.addView(textView, sye.e(-2, 58, 1));
            textView.setText(of6.M0(2131747509, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: yf6
                public final /* synthetic */ ug6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g45 g45Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    ug6 ug6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            ug6Var.q0 = -1L;
                            ug6Var.K0 = true;
                            if (ug6Var.m0()) {
                                ug6Var.r0 = true;
                                ug6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (ug6Var.getParentActivity() != null && ug6Var.z0 != null && ug6Var.g0() && ug6Var.F != null) {
                                ek5 ek5Var = ug6Var.s;
                                if (ek5Var != null) {
                                    ek5Var.f(true);
                                }
                                yg7.e1().edit().putInt("proximityhint", 3).commit();
                                hh6 h = ug6Var.getLocationController().h(ug6Var.m0);
                                if (ug6Var.y) {
                                    ug6Var.x[0].d(1, true);
                                }
                                byte b10 = 10;
                                if (h != null && h.f > 0) {
                                    ug6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    dm4 dm4Var = ug6Var.L;
                                    if (dm4Var != null) {
                                        dm4Var.A();
                                        ug6Var.L = null;
                                    }
                                    ug6Var.y = true;
                                    ug6Var.r0().k(0L, 25, 0, null, new dg6(ug6Var, b8), new w96(ug6Var, h, b10));
                                    break;
                                } else {
                                    dm4 dm4Var2 = ug6Var.L;
                                    byte b11 = 6;
                                    if (dm4Var2 == null) {
                                        ug6Var.h0(500);
                                    } else {
                                        mj2 mj2Var = (mj2) dm4Var2.b;
                                        mj2Var.getClass();
                                        try {
                                            vxe vxeVar = (vxe) mj2Var.a;
                                            Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            ug6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            g7d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = uh3.D(ug6Var.m0) ? ug6Var.getMessagesController().X1(Long.valueOf(ug6Var.m0)) : null;
                                    Activity parentActivity = ug6Var.getParentActivity();
                                    cg6 cg6Var = new cg6(ug6Var, b11);
                                    x54 x54Var = new x54(ug6Var, X1, (byte) 20);
                                    dg6 dg6Var = new dg6(ug6Var, b7);
                                    k29 k29Var = new k29(parentActivity);
                                    k29Var.a = null;
                                    k29Var.d = -1;
                                    k29Var.e = false;
                                    k29Var.f = false;
                                    k29Var.h = null;
                                    k29Var.n = new Rect();
                                    k29Var.x = true;
                                    k29Var.G = j63.h;
                                    k29Var.setWillNotDraw(false);
                                    k29Var.R = dg6Var;
                                    k29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    uub.x(k29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    k29Var.y = i3;
                                    g29 g29Var = new g29(k29Var.getContext());
                                    k29Var.w = g29Var;
                                    g29Var.setBackgroundDrawable(mutate);
                                    g29Var.setPadding(i3, (ol.M(8.0f) + rect.top) - 1, i3, 0);
                                    g29Var.setVisibility(4);
                                    k29Var.addView(g29Var, 0, sye.e(-1, -2, 80));
                                    of6.l();
                                    k29Var.P = of6.g0.booleanValue();
                                    k29Var.N = X1;
                                    k29Var.J = cg6Var;
                                    ev7 ev7Var = new ev7(parentActivity, null);
                                    k29Var.H = ev7Var;
                                    ev7Var.setTextOffset(ol.M(10.0f));
                                    ev7Var.setItemCount(5);
                                    ev7 ev7Var2 = new ev7(parentActivity, null);
                                    k29Var.I = ev7Var2;
                                    ev7Var2.setItemCount(5);
                                    ev7Var2.setTextOffset(-ol.M(10.0f));
                                    h29 h29Var = new h29(k29Var, parentActivity);
                                    k29Var.Q = h29Var;
                                    h29Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    h29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(of6.M0(2131748499, null));
                                    ig4.w(textView2, wtb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new d12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    h29Var.addView(linearLayout, sye.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    k29Var.L = textView3;
                                    i29 i29Var = new i29(parentActivity);
                                    k29Var.K = i29Var;
                                    linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                                    ev7Var.setFormatter(new f29(k29Var, (byte) 0));
                                    ev7Var.setMinValue(0);
                                    ev7Var.setMaxValue(10);
                                    ev7Var.setWrapSelectorWheel(false);
                                    ev7Var.setTextOffset(ol.M(20.0f));
                                    f29 f29Var = new f29(k29Var, (byte) 1);
                                    ev7Var.setOnValueChangedListener(f29Var);
                                    ev7Var2.setMinValue(0);
                                    ev7Var2.setMaxValue(10);
                                    ev7Var2.setWrapSelectorWheel(false);
                                    ev7Var2.setTextOffset(-ol.M(20.0f));
                                    linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                    ev7Var2.setFormatter(new f29(k29Var, (byte) 2));
                                    ev7Var2.setOnValueChangedListener(f29Var);
                                    ev7Var.setValue(0);
                                    ev7Var2.setValue(6);
                                    h29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                    i29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                    i29Var.setGravity(17);
                                    uub.X(i29Var, wtb.Ji, null);
                                    i29Var.setTextSize(1, 14.0f);
                                    i29Var.setMaxLines(2);
                                    i29Var.setTypeface(ol.o());
                                    i29Var.setBackgroundDrawable(ntb.f(wtb.Fi, 4.0f));
                                    frameLayout3.addView(i29Var, sye.c(48.0f, -1));
                                    i29Var.setOnClickListener(new qz5(k29Var, x54Var, (byte) 29));
                                    textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    uub.X(textView3, wtb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                    g29Var.addView(h29Var, sye.e(-1, -2, 51));
                                    ug6Var.O = k29Var;
                                    ((FrameLayout) ug6Var.fragmentView).addView(k29Var, sye.c(-1.0f, -1));
                                    k29 k29Var2 = ug6Var.O;
                                    k29Var2.r = false;
                                    AnimatorSet animatorSet = k29Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        k29Var2.s = null;
                                    }
                                    g29 g29Var2 = k29Var2.w;
                                    Point point = ol.q;
                                    g29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (k29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!k29Var2.r) {
                                        g29Var2.setVisibility(0);
                                        if (k29Var2.x) {
                                            k29Var2.setLayerType(2, null);
                                        }
                                        g29Var2.setTranslationY(g29Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        k29Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(g29Var2, (Property<g29, Float>) View.TRANSLATION_Y, 0.0f));
                                        k29Var2.s.setDuration(400L);
                                        k29Var2.s.setStartDelay(20L);
                                        k29Var2.s.setInterpolator(k29Var2.G);
                                        k29Var2.s.addListener(new j29(k29Var2, b9));
                                        ds7.e().k(99, 512);
                                        k29Var2.s.start();
                                    }
                                    k29Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                ug6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = ug6Var.N0;
                            Activity parentActivity2 = ug6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (ug6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug6Var.getParentActivity());
                                    int i4 = wtb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, ug6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, ug6Var.getResourceProvider());
                                    SpannableStringBuilder T2 = ol.T2(of6.M0(2131747018, null));
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.U = T2;
                                    alertDialog$Builder.g(of6.M0(2131747014, null), new cg6(ug6Var, b7));
                                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                    ug6Var.showDialog(pdVar);
                                    break;
                                }
                            } else if (ug6Var.g0() || b12 == 3) {
                                if ((ug6Var.J0 != null && b12 != 3) || ug6Var.H0 != null) {
                                    if (ug6Var.z0 != null && (g45Var = ug6Var.F) != null) {
                                        g45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude()), ug6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (ug6Var.z0 != null && ug6Var.F != null) {
                                    ImageView imageView = ug6Var.a;
                                    int i5 = wtb.mj;
                                    uub.s(imageView, i5, ug6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    ug6Var.a.setTag(Integer.valueOf(i5));
                                    ug6Var.Q.L(null);
                                    ug6Var.K0 = false;
                                    ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        tra titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            gm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(h0e.l(getResourceProvider()));
            c.s(ol.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (ol.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(ol.M(18.0f), max, ol.M(18.0f), max);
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
        int i3 = wtb.mj;
        rtb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(of6.M0(2131754826, null));
        this.Y.addView(this.a, sye.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: yf6
            public final /* synthetic */ ug6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g45 g45Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                ug6 ug6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        ug6Var.q0 = -1L;
                        ug6Var.K0 = true;
                        if (ug6Var.m0()) {
                            ug6Var.r0 = true;
                            ug6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (ug6Var.getParentActivity() != null && ug6Var.z0 != null && ug6Var.g0() && ug6Var.F != null) {
                            ek5 ek5Var = ug6Var.s;
                            if (ek5Var != null) {
                                ek5Var.f(true);
                            }
                            yg7.e1().edit().putInt("proximityhint", 3).commit();
                            hh6 h = ug6Var.getLocationController().h(ug6Var.m0);
                            if (ug6Var.y) {
                                ug6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                ug6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dm4 dm4Var = ug6Var.L;
                                if (dm4Var != null) {
                                    dm4Var.A();
                                    ug6Var.L = null;
                                }
                                ug6Var.y = true;
                                ug6Var.r0().k(0L, 25, 0, null, new dg6(ug6Var, b8), new w96(ug6Var, h, b10));
                                break;
                            } else {
                                dm4 dm4Var2 = ug6Var.L;
                                byte b11 = 6;
                                if (dm4Var2 == null) {
                                    ug6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) dm4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        vxe vxeVar = (vxe) mj2Var.a;
                                        Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        ug6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        g7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(ug6Var.m0) ? ug6Var.getMessagesController().X1(Long.valueOf(ug6Var.m0)) : null;
                                Activity parentActivity = ug6Var.getParentActivity();
                                cg6 cg6Var = new cg6(ug6Var, b11);
                                x54 x54Var = new x54(ug6Var, X1, (byte) 20);
                                dg6 dg6Var = new dg6(ug6Var, b7);
                                k29 k29Var = new k29(parentActivity);
                                k29Var.a = null;
                                k29Var.d = -1;
                                k29Var.e = false;
                                k29Var.f = false;
                                k29Var.h = null;
                                k29Var.n = new Rect();
                                k29Var.x = true;
                                k29Var.G = j63.h;
                                k29Var.setWillNotDraw(false);
                                k29Var.R = dg6Var;
                                k29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                uub.x(k29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                k29Var.y = i32;
                                g29 g29Var = new g29(k29Var.getContext());
                                k29Var.w = g29Var;
                                g29Var.setBackgroundDrawable(mutate);
                                g29Var.setPadding(i32, (ol.M(8.0f) + rect.top) - 1, i32, 0);
                                g29Var.setVisibility(4);
                                k29Var.addView(g29Var, 0, sye.e(-1, -2, 80));
                                of6.l();
                                k29Var.P = of6.g0.booleanValue();
                                k29Var.N = X1;
                                k29Var.J = cg6Var;
                                ev7 ev7Var = new ev7(parentActivity, null);
                                k29Var.H = ev7Var;
                                ev7Var.setTextOffset(ol.M(10.0f));
                                ev7Var.setItemCount(5);
                                ev7 ev7Var2 = new ev7(parentActivity, null);
                                k29Var.I = ev7Var2;
                                ev7Var2.setItemCount(5);
                                ev7Var2.setTextOffset(-ol.M(10.0f));
                                h29 h29Var = new h29(k29Var, parentActivity);
                                k29Var.Q = h29Var;
                                h29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                h29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(of6.M0(2131748499, null));
                                ig4.w(textView2, wtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                h29Var.addView(linearLayout, sye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                k29Var.L = textView3;
                                i29 i29Var = new i29(parentActivity);
                                k29Var.K = i29Var;
                                linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                                ev7Var.setFormatter(new f29(k29Var, (byte) 0));
                                ev7Var.setMinValue(0);
                                ev7Var.setMaxValue(10);
                                ev7Var.setWrapSelectorWheel(false);
                                ev7Var.setTextOffset(ol.M(20.0f));
                                f29 f29Var = new f29(k29Var, (byte) 1);
                                ev7Var.setOnValueChangedListener(f29Var);
                                ev7Var2.setMinValue(0);
                                ev7Var2.setMaxValue(10);
                                ev7Var2.setWrapSelectorWheel(false);
                                ev7Var2.setTextOffset(-ol.M(20.0f));
                                linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                ev7Var2.setFormatter(new f29(k29Var, (byte) 2));
                                ev7Var2.setOnValueChangedListener(f29Var);
                                ev7Var.setValue(0);
                                ev7Var2.setValue(6);
                                h29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                i29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                i29Var.setGravity(17);
                                uub.X(i29Var, wtb.Ji, null);
                                i29Var.setTextSize(1, 14.0f);
                                i29Var.setMaxLines(2);
                                i29Var.setTypeface(ol.o());
                                i29Var.setBackgroundDrawable(ntb.f(wtb.Fi, 4.0f));
                                frameLayout3.addView(i29Var, sye.c(48.0f, -1));
                                i29Var.setOnClickListener(new qz5(k29Var, x54Var, (byte) 29));
                                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                textView3.setGravity(17);
                                uub.X(textView3, wtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                g29Var.addView(h29Var, sye.e(-1, -2, 51));
                                ug6Var.O = k29Var;
                                ((FrameLayout) ug6Var.fragmentView).addView(k29Var, sye.c(-1.0f, -1));
                                k29 k29Var2 = ug6Var.O;
                                k29Var2.r = false;
                                AnimatorSet animatorSet = k29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    k29Var2.s = null;
                                }
                                g29 g29Var2 = k29Var2.w;
                                Point point = ol.q;
                                g29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (k29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!k29Var2.r) {
                                    g29Var2.setVisibility(0);
                                    if (k29Var2.x) {
                                        k29Var2.setLayerType(2, null);
                                    }
                                    g29Var2.setTranslationY(g29Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    k29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(g29Var2, (Property<g29, Float>) View.TRANSLATION_Y, 0.0f));
                                    k29Var2.s.setDuration(400L);
                                    k29Var2.s.setStartDelay(20L);
                                    k29Var2.s.setInterpolator(k29Var2.G);
                                    k29Var2.s.addListener(new j29(k29Var2, b9));
                                    ds7.e().k(99, 512);
                                    k29Var2.s.start();
                                }
                                k29Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            ug6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ue4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = ug6Var.N0;
                        Activity parentActivity2 = ug6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (ug6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug6Var.getParentActivity());
                                int i4 = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, ug6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, ug6Var.getResourceProvider());
                                SpannableStringBuilder T2 = ol.T2(of6.M0(2131747018, null));
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = T2;
                                alertDialog$Builder.g(of6.M0(2131747014, null), new cg6(ug6Var, b7));
                                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                ug6Var.showDialog(pdVar);
                                break;
                            }
                        } else if (ug6Var.g0() || b12 == 3) {
                            if ((ug6Var.J0 != null && b12 != 3) || ug6Var.H0 != null) {
                                if (ug6Var.z0 != null && (g45Var = ug6Var.F) != null) {
                                    g45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude()), ug6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (ug6Var.z0 != null && ug6Var.F != null) {
                                ImageView imageView4 = ug6Var.a;
                                int i5 = wtb.mj;
                                uub.s(imageView4, i5, ug6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                ug6Var.a.setTag(Integer.valueOf(i5));
                                ug6Var.Q.L(null);
                                ug6Var.K0 = false;
                                ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude())));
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
        uub.X(this.b, wtb.Fi, this.resourceProvider);
        this.b.setTypeface(ol.o());
        this.b.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.b.setText(of6.M0(2131748487, null));
        this.Y.addView(this.b, sye.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: yf6
            public final /* synthetic */ ug6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g45 g45Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                ug6 ug6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        ug6Var.q0 = -1L;
                        ug6Var.K0 = true;
                        if (ug6Var.m0()) {
                            ug6Var.r0 = true;
                            ug6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (ug6Var.getParentActivity() != null && ug6Var.z0 != null && ug6Var.g0() && ug6Var.F != null) {
                            ek5 ek5Var = ug6Var.s;
                            if (ek5Var != null) {
                                ek5Var.f(true);
                            }
                            yg7.e1().edit().putInt("proximityhint", 3).commit();
                            hh6 h = ug6Var.getLocationController().h(ug6Var.m0);
                            if (ug6Var.y) {
                                ug6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                ug6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dm4 dm4Var = ug6Var.L;
                                if (dm4Var != null) {
                                    dm4Var.A();
                                    ug6Var.L = null;
                                }
                                ug6Var.y = true;
                                ug6Var.r0().k(0L, 25, 0, null, new dg6(ug6Var, b8), new w96(ug6Var, h, b10));
                                break;
                            } else {
                                dm4 dm4Var2 = ug6Var.L;
                                byte b11 = 6;
                                if (dm4Var2 == null) {
                                    ug6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) dm4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        vxe vxeVar = (vxe) mj2Var.a;
                                        Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        ug6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        g7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(ug6Var.m0) ? ug6Var.getMessagesController().X1(Long.valueOf(ug6Var.m0)) : null;
                                Activity parentActivity = ug6Var.getParentActivity();
                                cg6 cg6Var = new cg6(ug6Var, b11);
                                x54 x54Var = new x54(ug6Var, X1, (byte) 20);
                                dg6 dg6Var = new dg6(ug6Var, b7);
                                k29 k29Var = new k29(parentActivity);
                                k29Var.a = null;
                                k29Var.d = -1;
                                k29Var.e = false;
                                k29Var.f = false;
                                k29Var.h = null;
                                k29Var.n = new Rect();
                                k29Var.x = true;
                                k29Var.G = j63.h;
                                k29Var.setWillNotDraw(false);
                                k29Var.R = dg6Var;
                                k29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                uub.x(k29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                k29Var.y = i32;
                                g29 g29Var = new g29(k29Var.getContext());
                                k29Var.w = g29Var;
                                g29Var.setBackgroundDrawable(mutate);
                                g29Var.setPadding(i32, (ol.M(8.0f) + rect.top) - 1, i32, 0);
                                g29Var.setVisibility(4);
                                k29Var.addView(g29Var, 0, sye.e(-1, -2, 80));
                                of6.l();
                                k29Var.P = of6.g0.booleanValue();
                                k29Var.N = X1;
                                k29Var.J = cg6Var;
                                ev7 ev7Var = new ev7(parentActivity, null);
                                k29Var.H = ev7Var;
                                ev7Var.setTextOffset(ol.M(10.0f));
                                ev7Var.setItemCount(5);
                                ev7 ev7Var2 = new ev7(parentActivity, null);
                                k29Var.I = ev7Var2;
                                ev7Var2.setItemCount(5);
                                ev7Var2.setTextOffset(-ol.M(10.0f));
                                h29 h29Var = new h29(k29Var, parentActivity);
                                k29Var.Q = h29Var;
                                h29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                h29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(of6.M0(2131748499, null));
                                ig4.w(textView22, wtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                h29Var.addView(linearLayout, sye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                k29Var.L = textView3;
                                i29 i29Var = new i29(parentActivity);
                                k29Var.K = i29Var;
                                linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                                ev7Var.setFormatter(new f29(k29Var, (byte) 0));
                                ev7Var.setMinValue(0);
                                ev7Var.setMaxValue(10);
                                ev7Var.setWrapSelectorWheel(false);
                                ev7Var.setTextOffset(ol.M(20.0f));
                                f29 f29Var = new f29(k29Var, (byte) 1);
                                ev7Var.setOnValueChangedListener(f29Var);
                                ev7Var2.setMinValue(0);
                                ev7Var2.setMaxValue(10);
                                ev7Var2.setWrapSelectorWheel(false);
                                ev7Var2.setTextOffset(-ol.M(20.0f));
                                linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                ev7Var2.setFormatter(new f29(k29Var, (byte) 2));
                                ev7Var2.setOnValueChangedListener(f29Var);
                                ev7Var.setValue(0);
                                ev7Var2.setValue(6);
                                h29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                i29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                i29Var.setGravity(17);
                                uub.X(i29Var, wtb.Ji, null);
                                i29Var.setTextSize(1, 14.0f);
                                i29Var.setMaxLines(2);
                                i29Var.setTypeface(ol.o());
                                i29Var.setBackgroundDrawable(ntb.f(wtb.Fi, 4.0f));
                                frameLayout3.addView(i29Var, sye.c(48.0f, -1));
                                i29Var.setOnClickListener(new qz5(k29Var, x54Var, (byte) 29));
                                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                textView3.setGravity(17);
                                uub.X(textView3, wtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                g29Var.addView(h29Var, sye.e(-1, -2, 51));
                                ug6Var.O = k29Var;
                                ((FrameLayout) ug6Var.fragmentView).addView(k29Var, sye.c(-1.0f, -1));
                                k29 k29Var2 = ug6Var.O;
                                k29Var2.r = false;
                                AnimatorSet animatorSet = k29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    k29Var2.s = null;
                                }
                                g29 g29Var2 = k29Var2.w;
                                Point point = ol.q;
                                g29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (k29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!k29Var2.r) {
                                    g29Var2.setVisibility(0);
                                    if (k29Var2.x) {
                                        k29Var2.setLayerType(2, null);
                                    }
                                    g29Var2.setTranslationY(g29Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    k29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(g29Var2, (Property<g29, Float>) View.TRANSLATION_Y, 0.0f));
                                    k29Var2.s.setDuration(400L);
                                    k29Var2.s.setStartDelay(20L);
                                    k29Var2.s.setInterpolator(k29Var2.G);
                                    k29Var2.s.addListener(new j29(k29Var2, b9));
                                    ds7.e().k(99, 512);
                                    k29Var2.s.start();
                                }
                                k29Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            ug6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ue4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = ug6Var.N0;
                        Activity parentActivity2 = ug6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (ug6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug6Var.getParentActivity());
                                int i4 = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, ug6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, ug6Var.getResourceProvider());
                                SpannableStringBuilder T2 = ol.T2(of6.M0(2131747018, null));
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = T2;
                                alertDialog$Builder.g(of6.M0(2131747014, null), new cg6(ug6Var, b7));
                                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                ug6Var.showDialog(pdVar);
                                break;
                            }
                        } else if (ug6Var.g0() || b12 == 3) {
                            if ((ug6Var.J0 != null && b12 != 3) || ug6Var.H0 != null) {
                                if (ug6Var.z0 != null && (g45Var = ug6Var.F) != null) {
                                    g45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude()), ug6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (ug6Var.z0 != null && ug6Var.F != null) {
                                ImageView imageView4 = ug6Var.a;
                                int i5 = wtb.mj;
                                uub.s(imageView4, i5, ug6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                ug6Var.a.setTag(Integer.valueOf(i5));
                                ug6Var.Q.L(null);
                                ug6Var.K0 = false;
                                ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude())));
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
        uub.s(this.c, wtb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(of6.M0(2131754842, null));
        this.X.addView(this.c, sye.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: yf6
            public final /* synthetic */ ug6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g45 g45Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                ug6 ug6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        ug6Var.q0 = -1L;
                        ug6Var.K0 = true;
                        if (ug6Var.m0()) {
                            ug6Var.r0 = true;
                            ug6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (ug6Var.getParentActivity() != null && ug6Var.z0 != null && ug6Var.g0() && ug6Var.F != null) {
                            ek5 ek5Var = ug6Var.s;
                            if (ek5Var != null) {
                                ek5Var.f(true);
                            }
                            yg7.e1().edit().putInt("proximityhint", 3).commit();
                            hh6 h = ug6Var.getLocationController().h(ug6Var.m0);
                            if (ug6Var.y) {
                                ug6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                ug6Var.c.setImageResource(R.drawable.msg_location_alert);
                                dm4 dm4Var = ug6Var.L;
                                if (dm4Var != null) {
                                    dm4Var.A();
                                    ug6Var.L = null;
                                }
                                ug6Var.y = true;
                                ug6Var.r0().k(0L, 25, 0, null, new dg6(ug6Var, b8), new w96(ug6Var, h, b10));
                                break;
                            } else {
                                dm4 dm4Var2 = ug6Var.L;
                                byte b11 = 6;
                                if (dm4Var2 == null) {
                                    ug6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) dm4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        vxe vxeVar = (vxe) mj2Var.a;
                                        Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        ug6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        g7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(ug6Var.m0) ? ug6Var.getMessagesController().X1(Long.valueOf(ug6Var.m0)) : null;
                                Activity parentActivity = ug6Var.getParentActivity();
                                cg6 cg6Var = new cg6(ug6Var, b11);
                                x54 x54Var = new x54(ug6Var, X1, (byte) 20);
                                dg6 dg6Var = new dg6(ug6Var, b7);
                                k29 k29Var = new k29(parentActivity);
                                k29Var.a = null;
                                k29Var.d = -1;
                                k29Var.e = false;
                                k29Var.f = false;
                                k29Var.h = null;
                                k29Var.n = new Rect();
                                k29Var.x = true;
                                k29Var.G = j63.h;
                                k29Var.setWillNotDraw(false);
                                k29Var.R = dg6Var;
                                k29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                uub.x(k29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                k29Var.y = i32;
                                g29 g29Var = new g29(k29Var.getContext());
                                k29Var.w = g29Var;
                                g29Var.setBackgroundDrawable(mutate);
                                g29Var.setPadding(i32, (ol.M(8.0f) + rect.top) - 1, i32, 0);
                                g29Var.setVisibility(4);
                                k29Var.addView(g29Var, 0, sye.e(-1, -2, 80));
                                of6.l();
                                k29Var.P = of6.g0.booleanValue();
                                k29Var.N = X1;
                                k29Var.J = cg6Var;
                                ev7 ev7Var = new ev7(parentActivity, null);
                                k29Var.H = ev7Var;
                                ev7Var.setTextOffset(ol.M(10.0f));
                                ev7Var.setItemCount(5);
                                ev7 ev7Var2 = new ev7(parentActivity, null);
                                k29Var.I = ev7Var2;
                                ev7Var2.setItemCount(5);
                                ev7Var2.setTextOffset(-ol.M(10.0f));
                                h29 h29Var = new h29(k29Var, parentActivity);
                                k29Var.Q = h29Var;
                                h29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                h29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(of6.M0(2131748499, null));
                                ig4.w(textView22, wtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                h29Var.addView(linearLayout, sye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                k29Var.L = textView3;
                                i29 i29Var = new i29(parentActivity);
                                k29Var.K = i29Var;
                                linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                                ev7Var.setFormatter(new f29(k29Var, (byte) 0));
                                ev7Var.setMinValue(0);
                                ev7Var.setMaxValue(10);
                                ev7Var.setWrapSelectorWheel(false);
                                ev7Var.setTextOffset(ol.M(20.0f));
                                f29 f29Var = new f29(k29Var, (byte) 1);
                                ev7Var.setOnValueChangedListener(f29Var);
                                ev7Var2.setMinValue(0);
                                ev7Var2.setMaxValue(10);
                                ev7Var2.setWrapSelectorWheel(false);
                                ev7Var2.setTextOffset(-ol.M(20.0f));
                                linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                ev7Var2.setFormatter(new f29(k29Var, (byte) 2));
                                ev7Var2.setOnValueChangedListener(f29Var);
                                ev7Var.setValue(0);
                                ev7Var2.setValue(6);
                                h29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                i29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                i29Var.setGravity(17);
                                uub.X(i29Var, wtb.Ji, null);
                                i29Var.setTextSize(1, 14.0f);
                                i29Var.setMaxLines(2);
                                i29Var.setTypeface(ol.o());
                                i29Var.setBackgroundDrawable(ntb.f(wtb.Fi, 4.0f));
                                frameLayout3.addView(i29Var, sye.c(48.0f, -1));
                                i29Var.setOnClickListener(new qz5(k29Var, x54Var, (byte) 29));
                                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                textView3.setGravity(17);
                                uub.X(textView3, wtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                g29Var.addView(h29Var, sye.e(-1, -2, 51));
                                ug6Var.O = k29Var;
                                ((FrameLayout) ug6Var.fragmentView).addView(k29Var, sye.c(-1.0f, -1));
                                k29 k29Var2 = ug6Var.O;
                                k29Var2.r = false;
                                AnimatorSet animatorSet = k29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    k29Var2.s = null;
                                }
                                g29 g29Var2 = k29Var2.w;
                                Point point = ol.q;
                                g29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (k29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!k29Var2.r) {
                                    g29Var2.setVisibility(0);
                                    if (k29Var2.x) {
                                        k29Var2.setLayerType(2, null);
                                    }
                                    g29Var2.setTranslationY(g29Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    k29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(g29Var2, (Property<g29, Float>) View.TRANSLATION_Y, 0.0f));
                                    k29Var2.s.setDuration(400L);
                                    k29Var2.s.setStartDelay(20L);
                                    k29Var2.s.setInterpolator(k29Var2.G);
                                    k29Var2.s.addListener(new j29(k29Var2, b9));
                                    ds7.e().k(99, 512);
                                    k29Var2.s.start();
                                }
                                k29Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            ug6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ue4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = ug6Var.N0;
                        Activity parentActivity2 = ug6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (ug6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug6Var.getParentActivity());
                                int i4 = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, ug6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, ug6Var.getResourceProvider());
                                SpannableStringBuilder T2 = ol.T2(of6.M0(2131747018, null));
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = T2;
                                alertDialog$Builder.g(of6.M0(2131747014, null), new cg6(ug6Var, b7));
                                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                ug6Var.showDialog(pdVar);
                                break;
                            }
                        } else if (ug6Var.g0() || b12 == 3) {
                            if ((ug6Var.J0 != null && b12 != 3) || ug6Var.H0 != null) {
                                if (ug6Var.z0 != null && (g45Var = ug6Var.F) != null) {
                                    g45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude()), ug6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (ug6Var.z0 != null && ug6Var.F != null) {
                                ImageView imageView42 = ug6Var.a;
                                int i5 = wtb.mj;
                                uub.s(imageView42, i5, ug6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                ug6Var.a.setTag(Integer.valueOf(i5));
                                ug6Var.Q.L(null);
                                ug6Var.K0 = false;
                                ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new un5(ug6Var.z0.getLatitude(), ug6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = uh3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        s87 s87Var4 = this.J0;
        if (s87Var4 != null && s87Var4.C3()) {
            s87 s87Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = s87Var5.k;
            if (message2.date + s87.n1(message2).period > currentTime && (!ne2.T(M0) || M0.megagroup)) {
                hh6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (uh3.D(this.m0) && this.J0.Z0() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ek5 ek5Var = new ek5(context, 1);
                this.s = ek5Var;
                ek5Var.setLayerType(i, null);
                ek5 ek5Var2 = this.s;
                ek5Var2.d = 4000L;
                ek5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, ol.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, sye.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, ol.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                sg6Var.addView(this.e, sye.c(-1.0f, -1));
                this.e.setOnTouchListener(new d12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                uub.s(this.f, wtb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, sye.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = wtb.X5;
                uub.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(ol.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(of6.M0(2131747897, null));
                TextView m = np8.m(this.e, this.h, sye.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                uub.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
                this.e.addView(this.n, sye.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new ru((byte) 25, context, (Object) this);
                gm0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                lm0 lm0Var = new lm0(getResourceProvider());
                lm0Var.e = new v00((byte) 21);
                lm0Var.f(-1, 553648127);
                lm0Var.e(0, 0);
                lm0Var.d(372454195, 0);
                float O = ol.O(8.0f);
                float f = -ol.O(0.6666667f);
                lm0Var.n = O;
                lm0Var.r = f;
                lm0Var.f = ol.O(0.55f);
                lm0Var.h = 0.0f;
                c2.q(lm0Var);
                c2.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
                c2.r(ol.M(12.0f));
                this.Z = c2;
                ru ruVar = this.R;
                long j = this.m0;
                rtb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                kg6 kg6Var2 = new kg6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = kg6Var2;
                ruVar.setAdapter(kg6Var2);
                ru ruVar2 = this.R;
                u86 u86Var = new u86(1, false);
                this.V = u86Var;
                ruVar2.setLayoutManager(u86Var);
                if (this.T0 != null) {
                    this.S0 = new g95(context, this.resourceProvider);
                    ng6 ng6Var = new ng6(this, context, new loa(this), this, new mg6(this), getResourceProvider());
                    this.R0 = ng6Var;
                    uub.h(i2, getResourceProvider(), ng6Var);
                    this.R0.addView(this.S0, sye.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    yd3 yd3Var = new yd3();
                    yd3Var.m = false;
                    yd3Var.C = false;
                    yd3Var.o(j63.h);
                    yd3Var.n(350L);
                    this.R.setItemAnimator(yd3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                sg6Var.addView(this.R, sye.e(-1, -1, 51));
                s87Var = this.J0;
                if (s87Var != null && (message = s87Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    kg6 kg6Var3 = this.Q;
                    kg6Var3.I = this.J0.k.media.address;
                    kg6Var3.Q();
                }
                this.R.setOnScrollListener(new hg6(this, b3));
                ((yd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new x54(this, context, (byte) 18));
                this.R.setOnItemClickListener(new zb9(this) { // from class: bg6
                    public final /* synthetic */ ug6 b;

                    {
                        this.b = this;
                    }

                    @Override // zb9
                    public final void c(int i5, View view) {
                        s87 s87Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        ug6 ug6Var = this.b;
                        switch (b7) {
                            case 0:
                                ug6Var.q0 = -1L;
                                byte b8 = ug6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (s87Var6 = ug6Var.J0) != null && (!s87Var6.C3() || b8 == 6)) {
                                            g45 g45Var = ug6Var.F;
                                            if (g45Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                                                g45Var.b(((qaf) j2).newCameraUpdateLatLngZoom(new un5(geoPoint.lat, geoPoint._long), ug6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (ug6Var.M0 != null && ug6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = ol.c0(ug6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = ol.c0(ug6Var.A0.getLongitude());
                                                ug6Var.M0.b(tL_messageMediaGeo, ug6Var.N0, true, 0, 0L);
                                                ug6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !ug6Var.getLocationController().i(ug6Var.m0) || ug6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !ug6Var.getLocationController().i(ug6Var.m0) || ug6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = ug6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof pg6) {
                                                            pg6 pg6Var = (pg6) I;
                                                            ug6Var.q0 = pg6Var.a;
                                                            if (ug6Var.r0) {
                                                                ug6Var.r0 = false;
                                                                ug6Var.R0();
                                                            }
                                                            ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(pg6Var.e.a(), ug6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        ug6Var.M0.b((TLRPC.TL_messageMediaVenue) I, ug6Var.N0, true, 0, 0L);
                                                        ug6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!ug6Var.getLocationController().i(ug6Var.m0)) {
                                                    ug6Var.C0(false);
                                                    break;
                                                } else {
                                                    ug6Var.getLocationController().k(ug6Var.m0);
                                                    ug6Var.Q.f();
                                                    ug6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                ug6Var.C0(ug6Var.getLocationController().h(ug6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            ug6Var.getLocationController().k(ug6Var.m0);
                                            ug6Var.Q.f();
                                            ug6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        g45 g45Var2 = ug6Var.F;
                                        if (g45Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = ug6Var.H0.geo_point;
                                            g45Var2.b(((qaf) j3).newCameraUpdateLatLngZoom(new un5(geoPoint2.lat, geoPoint2._long), ug6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) ug6Var.Q.I(i5)) != null) {
                                    if (ug6Var.m0 != 0) {
                                        pd[] pdVarArr = {new pd(3, null, ug6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = ug6Var.getMessagesController().h1(-ug6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        pdVarArr[0].setOnCancelListener(new eu0(ug6Var, ug6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ea5(ug6Var, pdVarArr, tL_messageMediaVenue, b10)), b9));
                                        ug6Var.showDialog(pdVarArr[0]);
                                        break;
                                    } else {
                                        ug6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        ug6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                ug6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                sg6Var.addView(this.P, sg6Var.indexOfChild(this.R), sye.e(-1, -1, 51));
                rn5 onCreateMapView = ((qaf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((eu) ((rn2) onCreateMapView).b).setAlpha(0.0f);
                rn5 rn5Var = this.H;
                rn2 rn2Var = (rn2) rn5Var;
                rn2Var.c = new cg6(this, b2);
                rn2Var.d = new cg6(this, b3);
                rn2Var.e = new dg6(this, (byte) 7);
                new Thread(new eg6(this, rn5Var, b3)).start();
                s87Var2 = this.J0;
                if (s87Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, sye.e(62, 76, 49));
                            af0 af0Var = new af0(context);
                            af0Var.setRoundRadius(ol.M(26.0f));
                            af0Var.g(M0, new oc0(M0));
                            frameLayout2.addView(af0Var, sye.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = ig4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, sye.e(28, 48, 49));
                            this.U = k;
                        }
                        lc9 lc9Var = new lc9(context, null);
                        this.S = lc9Var;
                        byte b7 = 8;
                        lc9Var.setVisibility(8);
                        this.S.setLayoutManager(new u86(1, false));
                        z52 z52Var2 = new z52(this, context, getResourceProvider(), b == 8);
                        this.T = z52Var2;
                        z52Var2.n = new cg6(this, b7);
                        sg6Var.addView(this.S, sye.e(-1, -1, 51));
                        this.S.setOnScrollListener(new hg6(this, b2));
                        this.S.setOnItemClickListener(new zb9(this) { // from class: bg6
                            public final /* synthetic */ ug6 b;

                            {
                                this.b = this;
                            }

                            @Override // zb9
                            public final void c(int i5, View view) {
                                s87 s87Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                ug6 ug6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        ug6Var.q0 = -1L;
                                        byte b8 = ug6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (s87Var6 = ug6Var.J0) != null && (!s87Var6.C3() || b8 == 6)) {
                                                    g45 g45Var = ug6Var.F;
                                                    if (g45Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                                                        g45Var.b(((qaf) j2).newCameraUpdateLatLngZoom(new un5(geoPoint.lat, geoPoint._long), ug6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (ug6Var.M0 != null && ug6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = ol.c0(ug6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = ol.c0(ug6Var.A0.getLongitude());
                                                        ug6Var.M0.b(tL_messageMediaGeo, ug6Var.N0, true, 0, 0L);
                                                        ug6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !ug6Var.getLocationController().i(ug6Var.m0) || ug6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !ug6Var.getLocationController().i(ug6Var.m0) || ug6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = ug6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof pg6) {
                                                                    pg6 pg6Var = (pg6) I;
                                                                    ug6Var.q0 = pg6Var.a;
                                                                    if (ug6Var.r0) {
                                                                        ug6Var.r0 = false;
                                                                        ug6Var.R0();
                                                                    }
                                                                    ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(pg6Var.e.a(), ug6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                ug6Var.M0.b((TLRPC.TL_messageMediaVenue) I, ug6Var.N0, true, 0, 0L);
                                                                ug6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!ug6Var.getLocationController().i(ug6Var.m0)) {
                                                            ug6Var.C0(false);
                                                            break;
                                                        } else {
                                                            ug6Var.getLocationController().k(ug6Var.m0);
                                                            ug6Var.Q.f();
                                                            ug6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        ug6Var.C0(ug6Var.getLocationController().h(ug6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    ug6Var.getLocationController().k(ug6Var.m0);
                                                    ug6Var.Q.f();
                                                    ug6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                g45 g45Var2 = ug6Var.F;
                                                if (g45Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = ug6Var.H0.geo_point;
                                                    g45Var2.b(((qaf) j3).newCameraUpdateLatLngZoom(new un5(geoPoint2.lat, geoPoint2._long), ug6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) ug6Var.Q.I(i5)) != null) {
                                            if (ug6Var.m0 != 0) {
                                                pd[] pdVarArr = {new pd(3, null, ug6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = ug6Var.getMessagesController().h1(-ug6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                pdVarArr[0].setOnCancelListener(new eu0(ug6Var, ug6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ea5(ug6Var, pdVarArr, tL_messageMediaVenue, b10)), b9));
                                                ug6Var.showDialog(pdVarArr[0]);
                                                break;
                                            } else {
                                                ug6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                ug6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ug6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        s87 s87Var6 = this.J0;
                        if (s87Var6 != null && b == 6) {
                            kg6 kg6Var4 = this.Q;
                            kg6Var4.O = s87Var6;
                            kg6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(ol.M(10.0f));
                            undoViewArr[i5].setTranslationZ(ol.M(5.0f));
                            FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = ol.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = wtb.lj;
                            uub.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        ch0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        sg6Var.addView(this.navigationBarFadeView, sye.e(-1, 0, 80));
                        baseSimpleGlass.k(sg6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new js0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        lc9 lc9Var2 = this.S;
                        if (lc9Var2 != null) {
                            this.glassEngine.b(lc9Var2);
                        }
                        if (baseSimpleGlass.g != null && lka.f()) {
                            this.e0 = new io6(new dg6(this, (byte) 2));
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
        ek5 ek5Var3 = new ek5(context, 1);
        this.s = ek5Var3;
        ek5Var3.setLayerType(i, null);
        ek5 ek5Var22 = this.s;
        ek5Var22.d = 4000L;
        ek5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, ol.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, sye.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, ol.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        sg6Var.addView(this.e, sye.c(-1.0f, -1));
        this.e.setOnTouchListener(new d12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        uub.s(this.f, wtb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, sye.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = wtb.X5;
        uub.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(ol.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(of6.M0(2131747897, null));
        TextView m2 = np8.m(this.e, this.h, sye.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        uub.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        this.e.addView(this.n, sye.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new ru((byte) 25, context, (Object) this);
        gm0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        lm0 lm0Var2 = new lm0(getResourceProvider());
        lm0Var2.e = new v00((byte) 21);
        lm0Var2.f(-1, 553648127);
        lm0Var2.e(0, 0);
        lm0Var2.d(372454195, 0);
        float O2 = ol.O(8.0f);
        float f2 = -ol.O(0.6666667f);
        lm0Var2.n = O2;
        lm0Var2.r = f2;
        lm0Var2.f = ol.O(0.55f);
        lm0Var2.h = 0.0f;
        c22.q(lm0Var2);
        c22.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
        c22.r(ol.M(12.0f));
        this.Z = c22;
        ru ruVar3 = this.R;
        long j2 = this.m0;
        rtb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        kg6 kg6Var22 = new kg6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = kg6Var22;
        ruVar3.setAdapter(kg6Var22);
        ru ruVar22 = this.R;
        u86 u86Var2 = new u86(1, false);
        this.V = u86Var2;
        ruVar22.setLayoutManager(u86Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        sg6Var.addView(this.R, sye.e(-1, -1, 51));
        s87Var = this.J0;
        if (s87Var != null) {
            kg6 kg6Var32 = this.Q;
            kg6Var32.I = this.J0.k.media.address;
            kg6Var32.Q();
        }
        this.R.setOnScrollListener(new hg6(this, b3));
        ((yd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new x54(this, context, (byte) 18));
        this.R.setOnItemClickListener(new zb9(this) { // from class: bg6
            public final /* synthetic */ ug6 b;

            {
                this.b = this;
            }

            @Override // zb9
            public final void c(int i52, View view2) {
                s87 s87Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                ug6 ug6Var = this.b;
                switch (b72) {
                    case 0:
                        ug6Var.q0 = -1L;
                        byte b8 = ug6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (s87Var62 = ug6Var.J0) != null && (!s87Var62.C3() || b8 == 6)) {
                                    g45 g45Var = ug6Var.F;
                                    if (g45Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                                        g45Var.b(((qaf) j22).newCameraUpdateLatLngZoom(new un5(geoPoint.lat, geoPoint._long), ug6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (ug6Var.M0 != null && ug6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = ol.c0(ug6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = ol.c0(ug6Var.A0.getLongitude());
                                        ug6Var.M0.b(tL_messageMediaGeo, ug6Var.N0, true, 0, 0L);
                                        ug6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !ug6Var.getLocationController().i(ug6Var.m0) || ug6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !ug6Var.getLocationController().i(ug6Var.m0) || ug6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = ug6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof pg6) {
                                                    pg6 pg6Var = (pg6) I;
                                                    ug6Var.q0 = pg6Var.a;
                                                    if (ug6Var.r0) {
                                                        ug6Var.r0 = false;
                                                        ug6Var.R0();
                                                    }
                                                    ug6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(pg6Var.e.a(), ug6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                ug6Var.M0.b((TLRPC.TL_messageMediaVenue) I, ug6Var.N0, true, 0, 0L);
                                                ug6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!ug6Var.getLocationController().i(ug6Var.m0)) {
                                            ug6Var.C0(false);
                                            break;
                                        } else {
                                            ug6Var.getLocationController().k(ug6Var.m0);
                                            ug6Var.Q.f();
                                            ug6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        ug6Var.C0(ug6Var.getLocationController().h(ug6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    ug6Var.getLocationController().k(ug6Var.m0);
                                    ug6Var.Q.f();
                                    ug6Var.finishFragment();
                                    break;
                                }
                            } else {
                                g45 g45Var2 = ug6Var.F;
                                if (g45Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = ug6Var.H0.geo_point;
                                    g45Var2.b(((qaf) j3).newCameraUpdateLatLngZoom(new un5(geoPoint2.lat, geoPoint2._long), ug6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) ug6Var.Q.I(i52)) != null) {
                            if (ug6Var.m0 != 0) {
                                pd[] pdVarArr = {new pd(3, null, ug6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = ug6Var.getMessagesController().h1(-ug6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                pdVarArr[0].setOnCancelListener(new eu0(ug6Var, ug6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ea5(ug6Var, pdVarArr, tL_messageMediaVenue, b10)), b9));
                                ug6Var.showDialog(pdVarArr[0]);
                                break;
                            } else {
                                ug6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                ug6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        ug6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        sg6Var.addView(this.P, sg6Var.indexOfChild(this.R), sye.e(-1, -1, 51));
        rn5 onCreateMapView2 = ((qaf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((eu) ((rn2) onCreateMapView2).b).setAlpha(0.0f);
        rn5 rn5Var2 = this.H;
        rn2 rn2Var2 = (rn2) rn5Var2;
        rn2Var2.c = new cg6(this, b2);
        rn2Var2.d = new cg6(this, b3);
        rn2Var2.e = new dg6(this, (byte) 7);
        new Thread(new eg6(this, rn5Var2, b3)).start();
        s87Var2 = this.J0;
        if (s87Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        eu5 eu5Var = this.mSystemInsets;
        int i = eu5Var.b;
        int i2 = eu5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = ch0.h(i) - ol.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        lc9 lc9Var = this.S;
        if (lc9Var != null) {
            lc9Var.setClipToPadding(false);
            ch0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kg6 kg6Var;
        kg6 kg6Var2;
        if (i == ds7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ds7.y4) {
            this.k0 = false;
            kg6 kg6Var3 = this.Q;
            if (kg6Var3 != null) {
                kg6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == ds7.z4) {
            this.k0 = true;
            kg6 kg6Var4 = this.Q;
            if (kg6Var4 != null) {
                kg6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == ds7.G4) {
            kg6 kg6Var5 = this.Q;
            if (kg6Var5 != null) {
                kg6Var5.f();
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
                s87 s87Var = (s87) arrayList.get(i3);
                boolean C3 = s87Var.C3();
                TLRPC.Message message = s87Var.k;
                if (C3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && uh3.D(s87.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    dm4 dm4Var = this.L;
                    if (dm4Var != null) {
                        dm4Var.A();
                        this.L = null;
                    }
                }
            }
            if (!z || (kg6Var2 = this.Q) == null) {
                return;
            }
            kg6Var2.N(this.o0);
            return;
        }
        if (i == ds7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                s87 s87Var2 = (s87) arrayList2.get(i4);
                if (s87Var2.C3()) {
                    TLRPC.Message message2 = s87Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    pg6 pg6Var = (pg6) this.p0.f(peer != null ? s87.B1(peer) : s87.B0(message2));
                    if (pg6Var != null) {
                        hh6 h = getLocationController().h(longValue);
                        if (h == null || h.b != s87Var2.e1()) {
                            TLRPC.Message message3 = s87Var2.k;
                            pg6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            un5 un5Var = new un5(geoPoint.lat, geoPoint._long);
                            pg6Var.e.b(un5Var);
                            if (this.q0 == pg6Var.a) {
                                this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(pg6Var.e.a()));
                            }
                            f45 f45Var = pg6Var.f;
                            if (f45Var != null) {
                                f45Var.a();
                                pg6Var.f.b(un5Var);
                                int i5 = s87Var2.k.media.heading;
                                if (i5 != 0) {
                                    pg6Var.f.c(i5);
                                    if (!pg6Var.g) {
                                        pg6Var.f.a.a(wzd.b(R.drawable.map_pin_cone2));
                                        pg6Var.g = true;
                                    }
                                } else if (pg6Var.g) {
                                    pg6Var.f.c(0.0f);
                                    pg6Var.f.a.a(wzd.b(R.drawable.map_pin_circle));
                                    pg6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (kg6Var = this.Q) != null) {
                kg6Var.f();
                k29 k29Var = this.O;
                if (k29Var != null) {
                    k29Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = wtb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        lc9 lc9Var = this.S;
        if (lc9Var != null && lc9Var.getVisibility() == 0) {
            lc9 lc9Var2 = this.S;
            rl0.a(lc9Var2, canvas, rectF, lc9Var2, viewGroup);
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
            rn5 rn5Var = this.H;
            eu euVar = rn5Var != null ? (eu) ((rn2) rn5Var).b : null;
            if (euVar != null && euVar.getParent() == this.P && euVar.getVisibility() == 0 && euVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && yoc.c(this.d0, this.P, rectF2)) {
                    if (euVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (euVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(euVar.getX(), euVar.getY(), euVar.getX() + euVar.getWidth(), euVar.getY() + euVar.getHeight());
                    this.e0.a(canvas, rectF2, euVar.getAlpha());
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
            int M = ol.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(ds7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ru ruVar = this.R;
            rl0.a(ruVar, canvas2, rectF, ruVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        gm0 gm0Var = this.Z;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        ru ruVar = this.R;
        if (ruVar != null) {
            ruVar.invalidate();
        }
        if (this.F != null) {
            int i = ol.B(getThemedColor(wtb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((qaf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    dm4 dm4Var = this.L;
                    if (dm4Var != null) {
                        dm4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                dm4 dm4Var2 = this.L;
                if (dm4Var2 != null) {
                    dm4Var2.E(-16777216);
                    this.L.B(TLObject.FLAG_29);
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
                    int i = wtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = of6.M0(2131749293, null);
                    alertDialog$Builder.j(of6.M0(2131751763, null), new cg6(this, (byte) 5));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ue4.g(e, true);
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
            arrayList.add(new wub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.wj));
            i++;
        }
        arrayList.add(new wub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        hra hraVar = this.r;
        arrayList.add(new wub(hraVar != null ? hraVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.jj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.kj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.pj));
        arrayList.add(new wub(this.R, 393216, new Class[]{laa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.ej));
        arrayList.add(new wub(this.R, 393216, new Class[]{laa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.hj));
        arrayList.add(new wub(this.R, 393248, new Class[]{laa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.dj));
        arrayList.add(new wub(this.R, 393248, new Class[]{laa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.gj));
        arrayList.add(new wub(this.R, 196608, new Class[]{jh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        p7f vxeVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<yn5> asList = Arrays.asList(new xn5(), new wn5());
        nn5 onCreateCircleOptions = ((qaf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        oj2 oj2Var = (oj2) ((zo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        oj2Var.getClass();
        oj2Var.a = latLng;
        double d = i;
        oj2 oj2Var2 = (oj2) ((zo3) onCreateCircleOptions).b;
        oj2Var2.b = d;
        if (s0()) {
            oj2Var2.d = -1771658281;
            oj2Var2.e = 476488663;
        } else {
            oj2Var2.d = -1774024971;
            oj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (yn5 yn5Var : asList) {
            if (yn5Var instanceof xn5) {
                arrayList.add(new x73(20.0f, (byte) 1));
            } else if (yn5Var instanceof wn5) {
                arrayList.add(new x73(20.0f, (byte) 0));
            }
        }
        oj2Var2.r = arrayList;
        oj2Var2.c = 2.0f;
        g45 g45Var = this.F;
        sp4 sp4Var = g45Var.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, oj2Var2);
            Parcel Q = iheVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = f3f.b;
            if (readStrongBinder == null) {
                vxeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                vxeVar = queryLocalInterface instanceof p7f ? (p7f) queryLocalInterface : new vxe(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            mj2 mj2Var = new mj2(vxeVar);
            dm4 dm4Var = new dm4(g45Var, mj2Var, z, (byte) 4);
            g45Var.c.put(mj2Var, dm4Var);
            this.L = dm4Var;
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final Bitmap i0(pg6 pg6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ol.M(62.0f), ol.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, ol.M(62.0f), ol.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                oc0 oc0Var = new oc0((rtb) null);
                TLRPC.User user = pg6Var.c;
                if (user != null) {
                    oc0Var.q(user);
                } else {
                    TLRPC.Chat chat = pg6Var.d;
                    if (chat != null) {
                        oc0Var.p(chat);
                    }
                }
                canvas.translate(ol.M(6.0f), ol.M(6.0f));
                oc0Var.setBounds(0, 0, ol.M(50.0f), ol.M(50.0f));
                oc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = pg6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : pg6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = ol.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(ol.M(6.0f), ol.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(ol.M(6.0f), ol.M(6.0f), ol.M(56.0f), ol.M(56.0f));
                    canvas.drawRoundRect(rectF, ol.M(25.0f), ol.M(25.0f), paint);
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
                ue4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lo2.h(getThemedColor(wtb.d6)) > 0.699999988079071d;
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
        return this instanceof iv1;
    }

    public final void k0(ArrayList arrayList) {
        pn5 onCreateLatLngBoundsBuilder = this.n0 ? ((qaf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((nz3) onCreateLatLngBoundsBuilder).C(new un5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && s87.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new zd5((Object) this, (byte) 14)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, ol.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    nz3 nz3Var = (nz3) onCreateLatLngBoundsBuilder;
                    un5 a = nz3Var.z().a();
                    un5 z0 = z0(a, 100.0d, 100.0d);
                    nz3Var.C(z0(a, -100.0d, -100.0d));
                    nz3Var.C(z0);
                    e45 z = nz3Var.z();
                    if (arrayList.size() > 1) {
                        try {
                            mn5 newCameraUpdateLatLngBounds = ((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(z, ol.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ue4.g(e, true);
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
                pg6 pg6Var = (pg6) arrayList2.get(i2);
                f45 f45Var = pg6Var.e;
                if (f45Var != null && (message = pg6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(f45Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new un5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    pn5 onCreateLatLngBoundsBuilder = ((qaf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        un5 un5Var = (un5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((nz3) onCreateLatLngBoundsBuilder).C(un5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = un5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = un5Var.b;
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
                                ue4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ue4.g(e, z2);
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
                        nz3 nz3Var = (nz3) onCreateLatLngBoundsBuilder;
                        nz3Var.C(new un5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        nz3Var.C(new un5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((nz3) onCreateLatLngBoundsBuilder).z(), ol.M(60.0f)));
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
                    this.O0 = my6.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = my6.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = my6.x(66.0f, measuredHeight, i);
                }
                ng6 ng6Var = this.R0;
                if (ng6Var != null && ng6Var.W(8) > 0) {
                    this.O0 -= ol.M(200.0f);
                }
                this.c0 = ol.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = ol.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((eu) ((rn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    g45 g45Var = this.F;
                    if (g45Var != null) {
                        g45Var.n(ol.M(70.0f), 0, ol.M(70.0f), o0());
                    }
                    ((eu) ((rn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -ol.M(i2));
                N0(false);
                this.R.post(new ix1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return ol.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        k29 k29Var = this.O;
        if (k29Var == null) {
            rn5 rn5Var = this.H;
            if (rn5Var == null || ((GLSurfaceView) ((rn2) rn5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            k29Var.a();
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
        getNotificationCenter().b(this, ds7.s);
        ds7.e().b(this, ds7.y4);
        ds7.e().b(this, ds7.z4);
        ds7.e().b(this, ds7.G4);
        s87 s87Var = this.J0;
        if (s87Var != null && s87Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ds7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        io6 io6Var = this.e0;
        if (io6Var != null) {
            io6Var.i = true;
            io6Var.g = false;
            io6Var.f();
            io6Var.d = null;
            io6Var.e = null;
            io6Var.f = null;
        }
        ds7.e().n(this, ds7.y4);
        ds7.e().n(this, ds7.z4);
        ds7.e().n(this, ds7.G4);
        getNotificationCenter().n(this, ds7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ds7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((no3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            rn5 rn5Var = this.H;
            if (rn5Var != null) {
                ((rn2) rn5Var).y();
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        kg6 kg6Var = this.Q;
        if (kg6Var != null) {
            kg6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
        }
        dg6 dg6Var = this.Q0;
        if (dg6Var != null) {
            ol.r(dg6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pg6 pg6Var = (pg6) arrayList.get(i);
            ImageReceiver imageReceiver = pg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                pg6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        xs9 xs9Var;
        super.onLowMemory();
        rn5 rn5Var = this.H;
        if (rn5Var == null || !this.x0 || (xs9Var = (xs9) ((n3c) ((eu) ((rn2) rn5Var).b).b).b) == null) {
            return;
        }
        try {
            r7f r7fVar = (r7f) xs9Var.c;
            r7fVar.V(r7fVar.R(), 6);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rn5 rn5Var = this.H;
        if (rn5Var != null && this.x0) {
            try {
                ((rn2) rn5Var).z();
            } catch (Exception e) {
                ue4.g(e, true);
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
                ((no3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        ol.z2(getParentActivity(), this.classGuid);
        rn5 rn5Var = this.H;
        if (rn5Var != null && this.x0) {
            try {
                ((rn2) rn5Var).A();
            } catch (Throwable th) {
                ue4.g(th, true);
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
        dg6 dg6Var = this.Q0;
        if (dg6Var != null) {
            ol.r(dg6Var);
            ol.e3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            hra hraVar = this.r;
            if (hraVar == null || hraVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(wtb.j5));
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((eu) ((rn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((eu) ((rn2) this.H).b).getParent()).removeView((eu) ((rn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((eu) ((rn2) this.H).b, 0, sye.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((eu) ((rn2) this.H).b, 0, sye.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return ol.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(s87.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (uh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ne2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = s87.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && wtb.I.o()) || ol.B(getThemedColor(wtb.d6)) < 0.721f;
    }

    public final /* synthetic */ void t0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.w(true);
        boolean equals = "pin".equals(H.icon);
        g45 g45Var = this.F;
        if (equals) {
            e = g45Var.e();
            f = 4.0f;
        } else {
            e = g45Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        g45 g45Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        g45Var2.b(((qaf) j).newCameraUpdateLatLngZoom(new un5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        dg6 dg6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (dg6Var = this.Q0) == null) {
            return;
        }
        ol.e3(dg6Var, 5000L);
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
        hh6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = ih6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = ol.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = ol.c0(location.getLongitude());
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
            inputMedia.heading = ih6.e(location);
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
            s87 s87Var = h.h;
            if (s87Var != null && (message = s87Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().s1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            ds7.e().k(ds7.G4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = yg7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (uh3.D(this.m0)) {
            this.s.u(of6.a0("ProximityTooltioUser", null, 2131746326, lhc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(of6.M0(2131746327, null));
        }
        this.s.w();
    }
}
