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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class bg6 extends e implements jr7 {
    public Location A0;
    public int B0;
    public tq2 C0;
    public m35 D0;
    public boolean E;
    public boolean E0;
    public n35 F;
    public rm5 F0;
    public tm5 G;
    public jf6 G0;
    public ym5 H;
    public TLRPC.TL_channelLocation H0;
    public tm5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public a87 J0;
    public float K;
    public boolean K0;
    public jl4 L;
    public boolean L0;
    public double M;
    public xf6 M0;
    public boolean N;
    public final byte N0;
    public t19 O;
    public int O0;
    public b6 P;
    public vf6 P0;
    public rf6 Q;
    public kf6 Q0;
    public eu R;
    public uf6 R0;
    public tb9 S;
    public n85 S0;
    public m52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public b86 V;
    public boolean V0;
    public rqa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public ul0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public rqa d;
    public TextureView d0;
    public LinearLayout e;
    public qn6 e0;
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
    public final gl6 p0;
    public long q0;
    public rqa r;
    public boolean r0;
    public lj5 s;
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
    public bg6(int i) {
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
        this.p0 = new gl6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (gl.q.x - a.getCurrentActionBarHeight()) - gl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        gl.b0();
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

    public static bn5 y0(bn5 bn5Var, double d, double d2) {
        double d3 = bn5Var.a;
        return new bn5(d3 + Math.toDegrees(d / 6366198.0d), bn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final void A0(wf6 wf6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (wf6Var == null || (message = wf6Var.b) == null) {
            a87 a87Var = this.J0;
            if (a87Var != null) {
                TLRPC.GeoPoint geoPoint = a87Var.k.media.geo;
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
        boolean z = r11.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ae4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    public final void B0(final boolean z) {
        if (this.M0 == null || i0() || getParentActivity() == null || this.z0 == null || !f0()) {
            return;
        }
        final TLRPC.User X1 = bh3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(ij.B(getParentActivity(), z, X1, new pi7() { // from class: mf6
            @Override // pi7
            public final void a(int i) {
                boolean z2 = z;
                bg6.this.v0(i, X1, z2);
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
            rt rtVar = (rt) ((dn2) this.H).b;
            TextureView textureView2 = (TextureView) k0(rtVar, TextureView.class);
            this.d0 = textureView2;
            qn6 qn6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) k0(rtVar, SurfaceView.class) : null;
            if (qn6Var.d != surfaceView2) {
                qn6Var.d = surfaceView2;
                qn6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof yf6)) {
                    this.d0.setSurfaceTextureListener(new yf6(this, surfaceTextureListener));
                }
            }
            O0();
        }
        TextureView textureView4 = this.d0;
        if (textureView4 == null) {
            this.e0.c();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof yf6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new yf6(this, surfaceTextureListener2));
    }

    public final void D0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        wf6 wf6Var = (wf6) this.p0.f(getUserConfig().e());
        og6 h = getLocationController().h(this.m0);
        if (wf6Var != null && h != null && wf6Var.b.id == h.b) {
            bn5 bn5Var = new bn5(location.getLatitude(), location.getLongitude());
            wf6Var.e.b(bn5Var);
            m35 m35Var = wf6Var.f;
            if (m35Var != null) {
                m35Var.b(bn5Var);
            }
            if (this.q0 == wf6Var.a) {
                this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wf6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            bn5 bn5Var2 = new bn5(location.getLatitude(), location.getLongitude());
            rf6 rf6Var = this.Q;
            if (rf6Var != null) {
                rf6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(bn5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(bn5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        t19 t19Var = this.O;
        if (t19Var != null) {
            t19Var.c(true);
        }
        jl4 jl4Var = this.L;
        if (jl4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            zi2 zi2Var = (zi2) jl4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            zi2Var.getClass();
            try {
                xwe xweVar = (xwe) zi2Var.a;
                Parcel R = xweVar.R();
                brd.b(R, latLng);
                xweVar.V(R, 3);
            } catch (RemoteException e) {
                s5d.k(e);
                return;
            }
        }
        tq2 tq2Var = this.C0;
        if (tq2Var != null) {
            tq2Var.a(this.z0);
        }
        P0(true);
        Q0();
    }

    public final void E0(View view) {
        ul0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(hzd.l(getResourceProvider()));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        view.setBackground(c);
        f4f.a(view);
    }

    public final void F0(a87 a87Var) {
        this.J0 = a87Var;
        this.m0 = a87.B0(a87Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(wf6 wf6Var) {
        if (wf6Var.h == null) {
            TLRPC.User user = wf6Var.c;
            TLRPC.Chat chat = wf6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            bc0 bc0Var = new bc0((ysb) null);
            if (user != null) {
                bc0Var.q(user);
            } else {
                bc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new d54(this, wf6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, bc0Var, null);
            wf6Var.h = imageReceiver;
        }
    }

    public final void H0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = gl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = pg6.e(this.z0);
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
        t19 t19Var = this.O;
        if (t19Var != null) {
            t19Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(q53.h).setDuration(420L).withEndAction(new agc((byte) 24, this, z)).start();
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
        tq2 tq2Var = this.C0;
        if (tq2Var == null) {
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
                tq2Var = new tq2(new jf6(this, (byte) 3));
                this.C0 = tq2Var;
            } catch (Exception e) {
                ae4.g(e, true);
                return;
            }
        }
        tq2Var.a(this.z0);
        tq2 tq2Var2 = this.C0;
        if (tq2Var2.f) {
            return;
        }
        try {
            if (tq2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                tq2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                tq2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    tq2Var2.d = tq2Var2.b.getDefaultSensor(1);
                    tq2Var2.e = tq2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = tq2Var2.c;
            if (sensor != null) {
                tq2Var2.b.registerListener(tq2Var2, sensor, 1);
            } else {
                Sensor sensor2 = tq2Var2.d;
                if (sensor2 == null || tq2Var2.e == null) {
                    return;
                }
                tq2Var2.b.registerListener(tq2Var2, sensor2, 1);
                tq2Var2.b.registerListener(tq2Var2, tq2Var2.e, 1);
            }
            tq2Var2.f = true;
            tq2Var2.I = 0L;
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    public final void K0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            rm5 onCreateLocationRequest = ((vn3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((j35) onCreateLocationRequest).c();
            ((j35) this.F0).b();
            ((j35) this.F0).a();
            this.G0 = new jf6(this, (byte) 2);
        }
        try {
            ((vn3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void L0() {
        tq2 tq2Var = this.C0;
        if (tq2Var == null || !tq2Var.f) {
            return;
        }
        tq2Var.f = false;
        tq2Var.x = false;
        try {
            tq2Var.b.unregisterListener(tq2Var);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void M0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        yc9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -gl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            ym5 ym5Var = this.H;
            if (i2 <= 0) {
                if (((rt) ((dn2) ym5Var).b).getVisibility() == 0) {
                    ((rt) ((dn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((rt) ((dn2) ym5Var).b).getVisibility() == 4) {
                ((rt) ((dn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((rt) ((dn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((sw6.y(53.0f, i2 - this.h0, gl.M(46.0f) + pg0.h(this.mSystemInsets.b)) - gl.M(7.0f)) / gl.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - gl.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((rt) ((dn2) this.H).b).getLayoutParams()) == null || layoutParams.height == o0()) {
                return;
            }
            layoutParams.height = o0();
            n35 n35Var = this.F;
            if (n35Var != null) {
                n35Var.n(gl.M(70.0f), 0, gl.M(70.0f), n0());
            }
            ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void N0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        tb9 tb9Var = this.S;
        if (!z) {
            tb9Var.setEmptyView(this.e);
            return;
        }
        tb9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void O0() {
        ym5 ym5Var;
        b6 b6Var;
        qn6 qn6Var = this.e0;
        if (qn6Var == null || (ym5Var = this.H) == null) {
            return;
        }
        rt rtVar = (rt) ((dn2) ym5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && rtVar.getParent() != null && rtVar.getVisibility() == 0;
        if (qn6Var.g != z) {
            qn6Var.g = z;
            if (z) {
                qn6Var.c();
            } else {
                qn6Var.f();
            }
        }
    }

    public final void P0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        tq2 tq2Var = this.C0;
        boolean z2 = tq2Var != null && tq2Var.H;
        try {
            m35 m35Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (m35Var == null) {
                mi4 mi4Var = (mi4) ((q9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((ko6) mi4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                ko6 ko6Var = (ko6) mi4Var.b;
                ko6Var.r = true;
                ko6Var.e = 0.5f;
                ko6Var.f = 0.5f;
                ko6Var.d = wyd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(mi4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                jo6 jo6Var = m35Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                jo6Var.getClass();
                try {
                    yrf yrfVar = (yrf) jo6Var.a;
                    Parcel R = yrfVar.R();
                    brd.b(R, latLng);
                    yrfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new cr2(e);
                }
            }
            m35 m35Var2 = this.D0;
            if (m35Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    m35Var2.a.a(wyd.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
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
            TLRPC.Message message = ((wf6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.n5));
        hashSet.add(Integer.valueOf(ctb.a7));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.Ji));
        hashSet.add(Integer.valueOf(ctb.fj));
        hashSet.add(Integer.valueOf(ctb.ij));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.yj));
        hashSet.add(Integer.valueOf(ctb.wj));
        hashSet.add(Integer.valueOf(ctb.xj));
    }

    public final wf6 b0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = a87.B1(message.from_id);
        gl6 gl6Var = this.p0;
        wf6 wf6Var = (wf6) gl6Var.f(B1);
        if (wf6Var == null) {
            wf6Var = new wf6();
            wf6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                wf6Var.c = getMessagesController().X1(Long.valueOf(wf6Var.b.from_id.user_id));
                wf6Var.a = wf6Var.b.from_id.user_id;
            } else {
                long B0 = a87.B0(message);
                if (bh3.D(B0)) {
                    wf6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    wf6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                wf6Var.a = B0;
            }
            G0(wf6Var);
            try {
                mi4 mi4Var = (mi4) ((q9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ko6 ko6Var = (ko6) mi4Var.b;
                ko6 ko6Var2 = (ko6) mi4Var.b;
                ko6Var.a = new LatLng(d, d2);
                Bitmap h0 = h0(wf6Var);
                if (h0 != null) {
                    ko6Var2.d = wyd.a(h0);
                    ko6Var2.e = 0.5f;
                    ko6Var2.f = 0.8010882f;
                    wf6Var.e = this.F.a(mi4Var);
                    if (!ogc.D(wf6Var.c)) {
                        mi4 mi4Var2 = (mi4) ((q9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ko6) mi4Var2.b).a = new LatLng(d, d2);
                        ko6 ko6Var3 = (ko6) mi4Var2.b;
                        ko6Var3.r = true;
                        ko6Var3.e = 0.5f;
                        ko6Var3.f = 0.5f;
                        m35 a = this.F.a(mi4Var2);
                        wf6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            wf6Var.f.a.a(wyd.b(R.drawable.map_pin_cone2));
                            wf6Var.g = true;
                        } else {
                            a.c(0.0f);
                            wf6Var.f.a.a(wyd.b(R.drawable.map_pin_circle));
                            wf6Var.g = false;
                        }
                    }
                    this.o0.add(wf6Var);
                    gl6Var.k(wf6Var.a, wf6Var);
                    og6 h = getLocationController().h(this.m0);
                    if (wf6Var.a == getUserConfig().e() && h != null && wf6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        jo6 jo6Var = wf6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        jo6Var.getClass();
                        try {
                            yrf yrfVar = (yrf) jo6Var.a;
                            Parcel R = yrfVar.R();
                            brd.b(R, latLng);
                            yrfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new cr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
            }
        } else {
            wf6Var.b = message;
            jo6 jo6Var2 = wf6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            jo6Var2.getClass();
            try {
                yrf yrfVar2 = (yrf) jo6Var2.a;
                Parcel R2 = yrfVar2.R();
                brd.b(R2, latLng2);
                yrfVar2.V(R2, 3);
                if (this.q0 == wf6Var.a) {
                    this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wf6Var.e.a()));
                }
            } catch (RemoteException e3) {
                s5d.k(e3);
                return null;
            }
        }
        t19 t19Var = this.O;
        if (t19Var != null) {
            t19Var.c(true);
        }
        Q0();
        return wf6Var;
    }

    public final void c0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        lt5 lt5Var = this.mSystemInsets;
        int i = lt5Var.b;
        int i2 = lt5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = pg0.h(i) - gl.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        tb9 tb9Var = this.S;
        if (tb9Var != null) {
            tb9Var.setClipToPadding(false);
            pg0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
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
        a87 a87Var;
        a87 a87Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        rf6 rf6Var = this.Q;
        if (rf6Var != null) {
            rf6Var.F();
        }
        m52 m52Var = this.T;
        if (m52Var != null) {
            m52Var.F();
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
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pf6(this));
        qqa F = this.simpleActionBar.F();
        rqa a = F.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, ve6.M0(2131748436, null));
        this.d.e(3, R.drawable.msg_satellite, ve6.M0(2131745668, null));
        this.d.e(4, R.drawable.msg_hybrid, ve6.M0(2131749021, null));
        this.d.setContentDescription(ve6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(ve6.M0(2131752177, null));
        } else {
            a87 a87Var3 = this.J0;
            if (a87Var3 == null) {
                this.simpleActionBar.setTitle(ve6.M0(2131745176, null));
                if (b5 != 4) {
                    rqa a2 = F.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new b20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(ve6.M0(2131745556, null));
                    this.r.setContentDescription(ve6.M0(2131745556, null));
                }
            } else if (a87Var3.C3()) {
                this.simpleActionBar.setTitle(ve6.M0(2131753951, null));
                rqa a3 = F.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, ve6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(ve6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(ve6.M0(2131745124, null));
                    }
                }
                if (b5 != 3) {
                    rqa a4 = F.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, ve6.M0(2131747515, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, ve6.M0(2131745332, null));
                    }
                    this.W.setContentDescription(ve6.M0(2131754834, null));
                }
            }
        }
        FrameLayout zf6Var = new zf6(this, context);
        this.fragmentView = zf6Var;
        int i2 = ctb.h5;
        aub.h(i2, getResourceProvider(), zf6Var);
        this.h0 = gl.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new mb1(r0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, uxe.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = uxe.e(-1, -2, 83);
        e.bottomMargin = gl.M(1.0f) + gl.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            E0(textView);
            aub.X(textView, ctb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(gl.o());
            textView.setGravity(17);
            textView.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
            this.simpleActionBar.addView(textView, uxe.e(-2, 58, 1));
            textView.setText(ve6.M0(2131747514, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ff6
                public final /* synthetic */ bg6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n35 n35Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    bg6 bg6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            bg6Var.q0 = -1L;
                            bg6Var.K0 = true;
                            if (bg6Var.l0()) {
                                bg6Var.r0 = true;
                                bg6Var.I0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (bg6Var.getParentActivity() != null && bg6Var.z0 != null && bg6Var.f0() && bg6Var.F != null) {
                                lj5 lj5Var = bg6Var.s;
                                if (lj5Var != null) {
                                    lj5Var.f(true);
                                }
                                fg7.e1().edit().putInt("proximityhint", 3).commit();
                                og6 h = bg6Var.getLocationController().h(bg6Var.m0);
                                if (bg6Var.y) {
                                    bg6Var.x[0].d(1, true);
                                }
                                byte b10 = 10;
                                if (h != null && h.f > 0) {
                                    bg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    jl4 jl4Var = bg6Var.L;
                                    if (jl4Var != null) {
                                        jl4Var.z();
                                        bg6Var.L = null;
                                    }
                                    bg6Var.y = true;
                                    bg6Var.q0().k(0L, 25, 0, null, new kf6(bg6Var, b8), new d96(bg6Var, h, b10));
                                    break;
                                } else {
                                    jl4 jl4Var2 = bg6Var.L;
                                    byte b11 = 6;
                                    if (jl4Var2 == null) {
                                        bg6Var.g0(500);
                                    } else {
                                        zi2 zi2Var = (zi2) jl4Var2.b;
                                        zi2Var.getClass();
                                        try {
                                            xwe xweVar = (xwe) zi2Var.a;
                                            Parcel Q = xweVar.Q(xweVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            bg6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            s5d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = bh3.D(bg6Var.m0) ? bg6Var.getMessagesController().X1(Long.valueOf(bg6Var.m0)) : null;
                                    Activity parentActivity = bg6Var.getParentActivity();
                                    jf6 jf6Var = new jf6(bg6Var, b11);
                                    d54 d54Var = new d54(bg6Var, X1, (byte) 20);
                                    kf6 kf6Var = new kf6(bg6Var, b7);
                                    t19 t19Var = new t19(parentActivity);
                                    t19Var.a = null;
                                    t19Var.d = -1;
                                    t19Var.e = false;
                                    t19Var.f = false;
                                    t19Var.h = null;
                                    t19Var.n = new Rect();
                                    t19Var.x = true;
                                    t19Var.G = q53.h;
                                    t19Var.setWillNotDraw(false);
                                    t19Var.R = kf6Var;
                                    t19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    aub.x(t19Var, mutate, ctb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    t19Var.y = i3;
                                    p19 p19Var = new p19(t19Var.getContext());
                                    t19Var.w = p19Var;
                                    p19Var.setBackgroundDrawable(mutate);
                                    p19Var.setPadding(i3, (gl.M(8.0f) + rect.top) - 1, i3, 0);
                                    p19Var.setVisibility(4);
                                    t19Var.addView(p19Var, 0, uxe.e(-1, -2, 80));
                                    ve6.l();
                                    t19Var.P = ve6.g0.booleanValue();
                                    t19Var.N = X1;
                                    t19Var.J = jf6Var;
                                    ou7 ou7Var = new ou7(parentActivity, null);
                                    t19Var.H = ou7Var;
                                    ou7Var.setTextOffset(gl.M(10.0f));
                                    ou7Var.setItemCount(5);
                                    ou7 ou7Var2 = new ou7(parentActivity, null);
                                    t19Var.I = ou7Var2;
                                    ou7Var2.setItemCount(5);
                                    ou7Var2.setTextOffset(-gl.M(10.0f));
                                    q19 q19Var = new q19(t19Var, parentActivity);
                                    t19Var.Q = q19Var;
                                    q19Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    q19Var.addView(frameLayout2, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(ve6.M0(2131748502, null));
                                    of4.x(textView2, ctb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new q02((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    q19Var.addView(linearLayout, uxe.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    t19Var.L = textView3;
                                    r19 r19Var = new r19(parentActivity);
                                    t19Var.K = r19Var;
                                    linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                                    ou7Var.setFormatter(new o19(t19Var, (byte) 0));
                                    ou7Var.setMinValue(0);
                                    ou7Var.setMaxValue(10);
                                    ou7Var.setWrapSelectorWheel(false);
                                    ou7Var.setTextOffset(gl.M(20.0f));
                                    o19 o19Var = new o19(t19Var, (byte) 1);
                                    ou7Var.setOnValueChangedListener(o19Var);
                                    ou7Var2.setMinValue(0);
                                    ou7Var2.setMaxValue(10);
                                    ou7Var2.setWrapSelectorWheel(false);
                                    ou7Var2.setTextOffset(-gl.M(20.0f));
                                    linearLayout.addView(ou7Var2, uxe.l(0.5f, 0, nr7.s4));
                                    ou7Var2.setFormatter(new o19(t19Var, (byte) 2));
                                    ou7Var2.setOnValueChangedListener(o19Var);
                                    ou7Var.setValue(0);
                                    ou7Var2.setValue(6);
                                    q19Var.addView(frameLayout3, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                                    r19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                    r19Var.setGravity(17);
                                    aub.X(r19Var, ctb.Ji, null);
                                    r19Var.setTextSize(1, 14.0f);
                                    r19Var.setMaxLines(2);
                                    r19Var.setTypeface(gl.o());
                                    r19Var.setBackgroundDrawable(usb.f(ctb.Fi, 4.0f));
                                    frameLayout3.addView(r19Var, uxe.c(48.0f, -1));
                                    r19Var.setOnClickListener(new xy5(t19Var, d54Var, (byte) 29));
                                    textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    aub.X(textView3, ctb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, uxe.c(48.0f, -1));
                                    p19Var.addView(q19Var, uxe.e(-1, -2, 51));
                                    bg6Var.O = t19Var;
                                    ((FrameLayout) bg6Var.fragmentView).addView(t19Var, uxe.c(-1.0f, -1));
                                    t19 t19Var2 = bg6Var.O;
                                    t19Var2.r = false;
                                    AnimatorSet animatorSet = t19Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        t19Var2.s = null;
                                    }
                                    p19 p19Var2 = t19Var2.w;
                                    Point point = gl.q;
                                    p19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!t19Var2.r) {
                                        p19Var2.setVisibility(0);
                                        if (t19Var2.x) {
                                            t19Var2.setLayerType(2, null);
                                        }
                                        p19Var2.setTranslationY(p19Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        t19Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(p19Var2, (Property<p19, Float>) View.TRANSLATION_Y, 0.0f));
                                        t19Var2.s.setDuration(400L);
                                        t19Var2.s.setStartDelay(20L);
                                        t19Var2.s.setInterpolator(t19Var2.G);
                                        t19Var2.s.addListener(new s19(t19Var2, b9));
                                        nr7.e().k(99, 512);
                                        t19Var2.s.start();
                                    }
                                    t19Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                bg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ae4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = bg6Var.N0;
                            Activity parentActivity2 = bg6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (bg6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bg6Var.getParentActivity());
                                    int i4 = ctb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, bg6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, bg6Var.getResourceProvider());
                                    SpannableStringBuilder T2 = gl.T2(ve6.M0(2131747023, null));
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.U = T2;
                                    alertDialog$Builder.g(ve6.M0(2131747019, null), new jf6(bg6Var, b7));
                                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                    bg6Var.showDialog(hdVar);
                                    break;
                                }
                            } else if (bg6Var.f0() || b12 == 3) {
                                if ((bg6Var.J0 != null && b12 != 3) || bg6Var.H0 != null) {
                                    if (bg6Var.z0 != null && (n35Var = bg6Var.F) != null) {
                                        n35Var.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude()), bg6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (bg6Var.z0 != null && bg6Var.F != null) {
                                    ImageView imageView = bg6Var.a;
                                    int i5 = ctb.mj;
                                    aub.s(imageView, i5, bg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    bg6Var.a.setTag(Integer.valueOf(i5));
                                    bg6Var.Q.L(null);
                                    bg6Var.K0 = false;
                                    bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        dra titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            ul0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(hzd.l(getResourceProvider()));
            c.s(gl.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (gl.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(gl.M(18.0f), max, gl.M(18.0f), max);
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
        int i3 = ctb.mj;
        ysb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(ve6.M0(2131754826, null));
        this.Y.addView(this.a, uxe.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: ff6
            public final /* synthetic */ bg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n35 n35Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                bg6 bg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        bg6Var.q0 = -1L;
                        bg6Var.K0 = true;
                        if (bg6Var.l0()) {
                            bg6Var.r0 = true;
                            bg6Var.I0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (bg6Var.getParentActivity() != null && bg6Var.z0 != null && bg6Var.f0() && bg6Var.F != null) {
                            lj5 lj5Var = bg6Var.s;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            fg7.e1().edit().putInt("proximityhint", 3).commit();
                            og6 h = bg6Var.getLocationController().h(bg6Var.m0);
                            if (bg6Var.y) {
                                bg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                bg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                jl4 jl4Var = bg6Var.L;
                                if (jl4Var != null) {
                                    jl4Var.z();
                                    bg6Var.L = null;
                                }
                                bg6Var.y = true;
                                bg6Var.q0().k(0L, 25, 0, null, new kf6(bg6Var, b8), new d96(bg6Var, h, b10));
                                break;
                            } else {
                                jl4 jl4Var2 = bg6Var.L;
                                byte b11 = 6;
                                if (jl4Var2 == null) {
                                    bg6Var.g0(500);
                                } else {
                                    zi2 zi2Var = (zi2) jl4Var2.b;
                                    zi2Var.getClass();
                                    try {
                                        xwe xweVar = (xwe) zi2Var.a;
                                        Parcel Q = xweVar.Q(xweVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        bg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        s5d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = bh3.D(bg6Var.m0) ? bg6Var.getMessagesController().X1(Long.valueOf(bg6Var.m0)) : null;
                                Activity parentActivity = bg6Var.getParentActivity();
                                jf6 jf6Var = new jf6(bg6Var, b11);
                                d54 d54Var = new d54(bg6Var, X1, (byte) 20);
                                kf6 kf6Var = new kf6(bg6Var, b7);
                                t19 t19Var = new t19(parentActivity);
                                t19Var.a = null;
                                t19Var.d = -1;
                                t19Var.e = false;
                                t19Var.f = false;
                                t19Var.h = null;
                                t19Var.n = new Rect();
                                t19Var.x = true;
                                t19Var.G = q53.h;
                                t19Var.setWillNotDraw(false);
                                t19Var.R = kf6Var;
                                t19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                aub.x(t19Var, mutate, ctb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                t19Var.y = i32;
                                p19 p19Var = new p19(t19Var.getContext());
                                t19Var.w = p19Var;
                                p19Var.setBackgroundDrawable(mutate);
                                p19Var.setPadding(i32, (gl.M(8.0f) + rect.top) - 1, i32, 0);
                                p19Var.setVisibility(4);
                                t19Var.addView(p19Var, 0, uxe.e(-1, -2, 80));
                                ve6.l();
                                t19Var.P = ve6.g0.booleanValue();
                                t19Var.N = X1;
                                t19Var.J = jf6Var;
                                ou7 ou7Var = new ou7(parentActivity, null);
                                t19Var.H = ou7Var;
                                ou7Var.setTextOffset(gl.M(10.0f));
                                ou7Var.setItemCount(5);
                                ou7 ou7Var2 = new ou7(parentActivity, null);
                                t19Var.I = ou7Var2;
                                ou7Var2.setItemCount(5);
                                ou7Var2.setTextOffset(-gl.M(10.0f));
                                q19 q19Var = new q19(t19Var, parentActivity);
                                t19Var.Q = q19Var;
                                q19Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                q19Var.addView(frameLayout2, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(ve6.M0(2131748502, null));
                                of4.x(textView2, ctb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new q02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                q19Var.addView(linearLayout, uxe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                t19Var.L = textView3;
                                r19 r19Var = new r19(parentActivity);
                                t19Var.K = r19Var;
                                linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                                ou7Var.setFormatter(new o19(t19Var, (byte) 0));
                                ou7Var.setMinValue(0);
                                ou7Var.setMaxValue(10);
                                ou7Var.setWrapSelectorWheel(false);
                                ou7Var.setTextOffset(gl.M(20.0f));
                                o19 o19Var = new o19(t19Var, (byte) 1);
                                ou7Var.setOnValueChangedListener(o19Var);
                                ou7Var2.setMinValue(0);
                                ou7Var2.setMaxValue(10);
                                ou7Var2.setWrapSelectorWheel(false);
                                ou7Var2.setTextOffset(-gl.M(20.0f));
                                linearLayout.addView(ou7Var2, uxe.l(0.5f, 0, nr7.s4));
                                ou7Var2.setFormatter(new o19(t19Var, (byte) 2));
                                ou7Var2.setOnValueChangedListener(o19Var);
                                ou7Var.setValue(0);
                                ou7Var2.setValue(6);
                                q19Var.addView(frameLayout3, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                                r19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                r19Var.setGravity(17);
                                aub.X(r19Var, ctb.Ji, null);
                                r19Var.setTextSize(1, 14.0f);
                                r19Var.setMaxLines(2);
                                r19Var.setTypeface(gl.o());
                                r19Var.setBackgroundDrawable(usb.f(ctb.Fi, 4.0f));
                                frameLayout3.addView(r19Var, uxe.c(48.0f, -1));
                                r19Var.setOnClickListener(new xy5(t19Var, d54Var, (byte) 29));
                                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                textView3.setGravity(17);
                                aub.X(textView3, ctb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, uxe.c(48.0f, -1));
                                p19Var.addView(q19Var, uxe.e(-1, -2, 51));
                                bg6Var.O = t19Var;
                                ((FrameLayout) bg6Var.fragmentView).addView(t19Var, uxe.c(-1.0f, -1));
                                t19 t19Var2 = bg6Var.O;
                                t19Var2.r = false;
                                AnimatorSet animatorSet = t19Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    t19Var2.s = null;
                                }
                                p19 p19Var2 = t19Var2.w;
                                Point point = gl.q;
                                p19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!t19Var2.r) {
                                    p19Var2.setVisibility(0);
                                    if (t19Var2.x) {
                                        t19Var2.setLayerType(2, null);
                                    }
                                    p19Var2.setTranslationY(p19Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    t19Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p19Var2, (Property<p19, Float>) View.TRANSLATION_Y, 0.0f));
                                    t19Var2.s.setDuration(400L);
                                    t19Var2.s.setStartDelay(20L);
                                    t19Var2.s.setInterpolator(t19Var2.G);
                                    t19Var2.s.addListener(new s19(t19Var2, b9));
                                    nr7.e().k(99, 512);
                                    t19Var2.s.start();
                                }
                                t19Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            bg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = bg6Var.N0;
                        Activity parentActivity2 = bg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (bg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bg6Var.getParentActivity());
                                int i4 = ctb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, bg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, bg6Var.getResourceProvider());
                                SpannableStringBuilder T2 = gl.T2(ve6.M0(2131747023, null));
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = T2;
                                alertDialog$Builder.g(ve6.M0(2131747019, null), new jf6(bg6Var, b7));
                                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                bg6Var.showDialog(hdVar);
                                break;
                            }
                        } else if (bg6Var.f0() || b12 == 3) {
                            if ((bg6Var.J0 != null && b12 != 3) || bg6Var.H0 != null) {
                                if (bg6Var.z0 != null && (n35Var = bg6Var.F) != null) {
                                    n35Var.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude()), bg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (bg6Var.z0 != null && bg6Var.F != null) {
                                ImageView imageView4 = bg6Var.a;
                                int i5 = ctb.mj;
                                aub.s(imageView4, i5, bg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                bg6Var.a.setTag(Integer.valueOf(i5));
                                bg6Var.Q.L(null);
                                bg6Var.K0 = false;
                                bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude())));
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
        aub.X(this.b, ctb.Fi, this.resourceProvider);
        this.b.setTypeface(gl.o());
        this.b.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.b.setText(ve6.M0(2131748490, null));
        this.Y.addView(this.b, uxe.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ff6
            public final /* synthetic */ bg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n35 n35Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                bg6 bg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        bg6Var.q0 = -1L;
                        bg6Var.K0 = true;
                        if (bg6Var.l0()) {
                            bg6Var.r0 = true;
                            bg6Var.I0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (bg6Var.getParentActivity() != null && bg6Var.z0 != null && bg6Var.f0() && bg6Var.F != null) {
                            lj5 lj5Var = bg6Var.s;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            fg7.e1().edit().putInt("proximityhint", 3).commit();
                            og6 h = bg6Var.getLocationController().h(bg6Var.m0);
                            if (bg6Var.y) {
                                bg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                bg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                jl4 jl4Var = bg6Var.L;
                                if (jl4Var != null) {
                                    jl4Var.z();
                                    bg6Var.L = null;
                                }
                                bg6Var.y = true;
                                bg6Var.q0().k(0L, 25, 0, null, new kf6(bg6Var, b8), new d96(bg6Var, h, b10));
                                break;
                            } else {
                                jl4 jl4Var2 = bg6Var.L;
                                byte b11 = 6;
                                if (jl4Var2 == null) {
                                    bg6Var.g0(500);
                                } else {
                                    zi2 zi2Var = (zi2) jl4Var2.b;
                                    zi2Var.getClass();
                                    try {
                                        xwe xweVar = (xwe) zi2Var.a;
                                        Parcel Q = xweVar.Q(xweVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        bg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        s5d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = bh3.D(bg6Var.m0) ? bg6Var.getMessagesController().X1(Long.valueOf(bg6Var.m0)) : null;
                                Activity parentActivity = bg6Var.getParentActivity();
                                jf6 jf6Var = new jf6(bg6Var, b11);
                                d54 d54Var = new d54(bg6Var, X1, (byte) 20);
                                kf6 kf6Var = new kf6(bg6Var, b7);
                                t19 t19Var = new t19(parentActivity);
                                t19Var.a = null;
                                t19Var.d = -1;
                                t19Var.e = false;
                                t19Var.f = false;
                                t19Var.h = null;
                                t19Var.n = new Rect();
                                t19Var.x = true;
                                t19Var.G = q53.h;
                                t19Var.setWillNotDraw(false);
                                t19Var.R = kf6Var;
                                t19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                aub.x(t19Var, mutate, ctb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                t19Var.y = i32;
                                p19 p19Var = new p19(t19Var.getContext());
                                t19Var.w = p19Var;
                                p19Var.setBackgroundDrawable(mutate);
                                p19Var.setPadding(i32, (gl.M(8.0f) + rect.top) - 1, i32, 0);
                                p19Var.setVisibility(4);
                                t19Var.addView(p19Var, 0, uxe.e(-1, -2, 80));
                                ve6.l();
                                t19Var.P = ve6.g0.booleanValue();
                                t19Var.N = X1;
                                t19Var.J = jf6Var;
                                ou7 ou7Var = new ou7(parentActivity, null);
                                t19Var.H = ou7Var;
                                ou7Var.setTextOffset(gl.M(10.0f));
                                ou7Var.setItemCount(5);
                                ou7 ou7Var2 = new ou7(parentActivity, null);
                                t19Var.I = ou7Var2;
                                ou7Var2.setItemCount(5);
                                ou7Var2.setTextOffset(-gl.M(10.0f));
                                q19 q19Var = new q19(t19Var, parentActivity);
                                t19Var.Q = q19Var;
                                q19Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                q19Var.addView(frameLayout2, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ve6.M0(2131748502, null));
                                of4.x(textView22, ctb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                q19Var.addView(linearLayout, uxe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                t19Var.L = textView3;
                                r19 r19Var = new r19(parentActivity);
                                t19Var.K = r19Var;
                                linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                                ou7Var.setFormatter(new o19(t19Var, (byte) 0));
                                ou7Var.setMinValue(0);
                                ou7Var.setMaxValue(10);
                                ou7Var.setWrapSelectorWheel(false);
                                ou7Var.setTextOffset(gl.M(20.0f));
                                o19 o19Var = new o19(t19Var, (byte) 1);
                                ou7Var.setOnValueChangedListener(o19Var);
                                ou7Var2.setMinValue(0);
                                ou7Var2.setMaxValue(10);
                                ou7Var2.setWrapSelectorWheel(false);
                                ou7Var2.setTextOffset(-gl.M(20.0f));
                                linearLayout.addView(ou7Var2, uxe.l(0.5f, 0, nr7.s4));
                                ou7Var2.setFormatter(new o19(t19Var, (byte) 2));
                                ou7Var2.setOnValueChangedListener(o19Var);
                                ou7Var.setValue(0);
                                ou7Var2.setValue(6);
                                q19Var.addView(frameLayout3, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                                r19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                r19Var.setGravity(17);
                                aub.X(r19Var, ctb.Ji, null);
                                r19Var.setTextSize(1, 14.0f);
                                r19Var.setMaxLines(2);
                                r19Var.setTypeface(gl.o());
                                r19Var.setBackgroundDrawable(usb.f(ctb.Fi, 4.0f));
                                frameLayout3.addView(r19Var, uxe.c(48.0f, -1));
                                r19Var.setOnClickListener(new xy5(t19Var, d54Var, (byte) 29));
                                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                textView3.setGravity(17);
                                aub.X(textView3, ctb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, uxe.c(48.0f, -1));
                                p19Var.addView(q19Var, uxe.e(-1, -2, 51));
                                bg6Var.O = t19Var;
                                ((FrameLayout) bg6Var.fragmentView).addView(t19Var, uxe.c(-1.0f, -1));
                                t19 t19Var2 = bg6Var.O;
                                t19Var2.r = false;
                                AnimatorSet animatorSet = t19Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    t19Var2.s = null;
                                }
                                p19 p19Var2 = t19Var2.w;
                                Point point = gl.q;
                                p19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!t19Var2.r) {
                                    p19Var2.setVisibility(0);
                                    if (t19Var2.x) {
                                        t19Var2.setLayerType(2, null);
                                    }
                                    p19Var2.setTranslationY(p19Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    t19Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p19Var2, (Property<p19, Float>) View.TRANSLATION_Y, 0.0f));
                                    t19Var2.s.setDuration(400L);
                                    t19Var2.s.setStartDelay(20L);
                                    t19Var2.s.setInterpolator(t19Var2.G);
                                    t19Var2.s.addListener(new s19(t19Var2, b9));
                                    nr7.e().k(99, 512);
                                    t19Var2.s.start();
                                }
                                t19Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            bg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = bg6Var.N0;
                        Activity parentActivity2 = bg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (bg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bg6Var.getParentActivity());
                                int i4 = ctb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, bg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, bg6Var.getResourceProvider());
                                SpannableStringBuilder T2 = gl.T2(ve6.M0(2131747023, null));
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = T2;
                                alertDialog$Builder.g(ve6.M0(2131747019, null), new jf6(bg6Var, b7));
                                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                bg6Var.showDialog(hdVar);
                                break;
                            }
                        } else if (bg6Var.f0() || b12 == 3) {
                            if ((bg6Var.J0 != null && b12 != 3) || bg6Var.H0 != null) {
                                if (bg6Var.z0 != null && (n35Var = bg6Var.F) != null) {
                                    n35Var.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude()), bg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (bg6Var.z0 != null && bg6Var.F != null) {
                                ImageView imageView4 = bg6Var.a;
                                int i5 = ctb.mj;
                                aub.s(imageView4, i5, bg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                bg6Var.a.setTag(Integer.valueOf(i5));
                                bg6Var.Q.L(null);
                                bg6Var.K0 = false;
                                bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude())));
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
        aub.s(this.c, ctb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(ve6.M0(2131754842, null));
        this.X.addView(this.c, uxe.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: ff6
            public final /* synthetic */ bg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n35 n35Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                bg6 bg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        bg6Var.q0 = -1L;
                        bg6Var.K0 = true;
                        if (bg6Var.l0()) {
                            bg6Var.r0 = true;
                            bg6Var.I0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (bg6Var.getParentActivity() != null && bg6Var.z0 != null && bg6Var.f0() && bg6Var.F != null) {
                            lj5 lj5Var = bg6Var.s;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                            }
                            fg7.e1().edit().putInt("proximityhint", 3).commit();
                            og6 h = bg6Var.getLocationController().h(bg6Var.m0);
                            if (bg6Var.y) {
                                bg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                bg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                jl4 jl4Var = bg6Var.L;
                                if (jl4Var != null) {
                                    jl4Var.z();
                                    bg6Var.L = null;
                                }
                                bg6Var.y = true;
                                bg6Var.q0().k(0L, 25, 0, null, new kf6(bg6Var, b8), new d96(bg6Var, h, b10));
                                break;
                            } else {
                                jl4 jl4Var2 = bg6Var.L;
                                byte b11 = 6;
                                if (jl4Var2 == null) {
                                    bg6Var.g0(500);
                                } else {
                                    zi2 zi2Var = (zi2) jl4Var2.b;
                                    zi2Var.getClass();
                                    try {
                                        xwe xweVar = (xwe) zi2Var.a;
                                        Parcel Q = xweVar.Q(xweVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        bg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        s5d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = bh3.D(bg6Var.m0) ? bg6Var.getMessagesController().X1(Long.valueOf(bg6Var.m0)) : null;
                                Activity parentActivity = bg6Var.getParentActivity();
                                jf6 jf6Var = new jf6(bg6Var, b11);
                                d54 d54Var = new d54(bg6Var, X1, (byte) 20);
                                kf6 kf6Var = new kf6(bg6Var, b7);
                                t19 t19Var = new t19(parentActivity);
                                t19Var.a = null;
                                t19Var.d = -1;
                                t19Var.e = false;
                                t19Var.f = false;
                                t19Var.h = null;
                                t19Var.n = new Rect();
                                t19Var.x = true;
                                t19Var.G = q53.h;
                                t19Var.setWillNotDraw(false);
                                t19Var.R = kf6Var;
                                t19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                aub.x(t19Var, mutate, ctb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                t19Var.y = i32;
                                p19 p19Var = new p19(t19Var.getContext());
                                t19Var.w = p19Var;
                                p19Var.setBackgroundDrawable(mutate);
                                p19Var.setPadding(i32, (gl.M(8.0f) + rect.top) - 1, i32, 0);
                                p19Var.setVisibility(4);
                                t19Var.addView(p19Var, 0, uxe.e(-1, -2, 80));
                                ve6.l();
                                t19Var.P = ve6.g0.booleanValue();
                                t19Var.N = X1;
                                t19Var.J = jf6Var;
                                ou7 ou7Var = new ou7(parentActivity, null);
                                t19Var.H = ou7Var;
                                ou7Var.setTextOffset(gl.M(10.0f));
                                ou7Var.setItemCount(5);
                                ou7 ou7Var2 = new ou7(parentActivity, null);
                                t19Var.I = ou7Var2;
                                ou7Var2.setItemCount(5);
                                ou7Var2.setTextOffset(-gl.M(10.0f));
                                q19 q19Var = new q19(t19Var, parentActivity);
                                t19Var.Q = q19Var;
                                q19Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                q19Var.addView(frameLayout2, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ve6.M0(2131748502, null));
                                of4.x(textView22, ctb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                q19Var.addView(linearLayout, uxe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                t19Var.L = textView3;
                                r19 r19Var = new r19(parentActivity);
                                t19Var.K = r19Var;
                                linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                                ou7Var.setFormatter(new o19(t19Var, (byte) 0));
                                ou7Var.setMinValue(0);
                                ou7Var.setMaxValue(10);
                                ou7Var.setWrapSelectorWheel(false);
                                ou7Var.setTextOffset(gl.M(20.0f));
                                o19 o19Var = new o19(t19Var, (byte) 1);
                                ou7Var.setOnValueChangedListener(o19Var);
                                ou7Var2.setMinValue(0);
                                ou7Var2.setMaxValue(10);
                                ou7Var2.setWrapSelectorWheel(false);
                                ou7Var2.setTextOffset(-gl.M(20.0f));
                                linearLayout.addView(ou7Var2, uxe.l(0.5f, 0, nr7.s4));
                                ou7Var2.setFormatter(new o19(t19Var, (byte) 2));
                                ou7Var2.setOnValueChangedListener(o19Var);
                                ou7Var.setValue(0);
                                ou7Var2.setValue(6);
                                q19Var.addView(frameLayout3, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                                r19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                r19Var.setGravity(17);
                                aub.X(r19Var, ctb.Ji, null);
                                r19Var.setTextSize(1, 14.0f);
                                r19Var.setMaxLines(2);
                                r19Var.setTypeface(gl.o());
                                r19Var.setBackgroundDrawable(usb.f(ctb.Fi, 4.0f));
                                frameLayout3.addView(r19Var, uxe.c(48.0f, -1));
                                r19Var.setOnClickListener(new xy5(t19Var, d54Var, (byte) 29));
                                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                textView3.setGravity(17);
                                aub.X(textView3, ctb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, uxe.c(48.0f, -1));
                                p19Var.addView(q19Var, uxe.e(-1, -2, 51));
                                bg6Var.O = t19Var;
                                ((FrameLayout) bg6Var.fragmentView).addView(t19Var, uxe.c(-1.0f, -1));
                                t19 t19Var2 = bg6Var.O;
                                t19Var2.r = false;
                                AnimatorSet animatorSet = t19Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    t19Var2.s = null;
                                }
                                p19 p19Var2 = t19Var2.w;
                                Point point = gl.q;
                                p19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!t19Var2.r) {
                                    p19Var2.setVisibility(0);
                                    if (t19Var2.x) {
                                        t19Var2.setLayerType(2, null);
                                    }
                                    p19Var2.setTranslationY(p19Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    t19Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p19Var2, (Property<p19, Float>) View.TRANSLATION_Y, 0.0f));
                                    t19Var2.s.setDuration(400L);
                                    t19Var2.s.setStartDelay(20L);
                                    t19Var2.s.setInterpolator(t19Var2.G);
                                    t19Var2.s.addListener(new s19(t19Var2, b9));
                                    nr7.e().k(99, 512);
                                    t19Var2.s.start();
                                }
                                t19Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            bg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = bg6Var.N0;
                        Activity parentActivity2 = bg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (bg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bg6Var.getParentActivity());
                                int i4 = ctb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, bg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, bg6Var.getResourceProvider());
                                SpannableStringBuilder T2 = gl.T2(ve6.M0(2131747023, null));
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = T2;
                                alertDialog$Builder.g(ve6.M0(2131747019, null), new jf6(bg6Var, b7));
                                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                bg6Var.showDialog(hdVar);
                                break;
                            }
                        } else if (bg6Var.f0() || b12 == 3) {
                            if ((bg6Var.J0 != null && b12 != 3) || bg6Var.H0 != null) {
                                if (bg6Var.z0 != null && (n35Var = bg6Var.F) != null) {
                                    n35Var.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude()), bg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (bg6Var.z0 != null && bg6Var.F != null) {
                                ImageView imageView42 = bg6Var.a;
                                int i5 = ctb.mj;
                                aub.s(imageView42, i5, bg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                bg6Var.a.setTag(Integer.valueOf(i5));
                                bg6Var.Q.L(null);
                                bg6Var.K0 = false;
                                bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new bn5(bg6Var.z0.getLatitude(), bg6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = bh3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        a87 a87Var4 = this.J0;
        if (a87Var4 != null && a87Var4.C3()) {
            a87 a87Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = a87Var5.k;
            if (message2.date + a87.n1(message2).period > currentTime && (!ae2.T(M0) || M0.megagroup)) {
                og6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (bh3.D(this.m0) && this.J0.Z0() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                lj5 lj5Var = new lj5(context, 1);
                this.s = lj5Var;
                lj5Var.setLayerType(i, null);
                lj5 lj5Var2 = this.s;
                lj5Var2.d = 4000L;
                lj5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, gl.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, uxe.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, gl.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                zf6Var.addView(this.e, uxe.c(-1.0f, -1));
                this.e.setOnTouchListener(new q02((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                aub.s(this.f, ctb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, uxe.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = ctb.X5;
                aub.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(gl.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(ve6.M0(2131747902, null));
                TextView m = yo8.m(this.e, this.h, uxe.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                aub.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
                this.e.addView(this.n, uxe.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new eu((byte) 25, context, (Object) this);
                ul0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                zl0 zl0Var = new zl0(getResourceProvider());
                zl0Var.e = new i00((byte) 21);
                zl0Var.f(-1, 553648127);
                zl0Var.e(0, 0);
                zl0Var.d(372454195, 0);
                float O = gl.O(8.0f);
                float f = -gl.O(0.6666667f);
                zl0Var.n = O;
                zl0Var.r = f;
                zl0Var.f = gl.O(0.55f);
                zl0Var.h = 0.0f;
                c2.q(zl0Var);
                c2.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
                c2.r(gl.M(12.0f));
                this.Z = c2;
                eu euVar = this.R;
                long j = this.m0;
                ysb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                rf6 rf6Var2 = new rf6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = rf6Var2;
                euVar.setAdapter(rf6Var2);
                eu euVar2 = this.R;
                b86 b86Var = new b86(1, false);
                this.V = b86Var;
                euVar2.setLayoutManager(b86Var);
                if (this.T0 != null) {
                    this.S0 = new n85(context, this.resourceProvider);
                    uf6 uf6Var = new uf6(this, context, new wna(this), this, new tf6(this), getResourceProvider());
                    this.R0 = uf6Var;
                    aub.h(i2, getResourceProvider(), uf6Var);
                    this.R0.addView(this.S0, uxe.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    fd3 fd3Var = new fd3();
                    fd3Var.m = false;
                    fd3Var.C = false;
                    fd3Var.o(q53.h);
                    fd3Var.n(350L);
                    this.R.setItemAnimator(fd3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                zf6Var.addView(this.R, uxe.e(-1, -1, 51));
                a87Var = this.J0;
                if (a87Var != null && (message = a87Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    rf6 rf6Var3 = this.Q;
                    rf6Var3.I = this.J0.k.media.address;
                    rf6Var3.Q();
                }
                this.R.setOnScrollListener(new of6(this, b3));
                ((fd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new d54(this, context, (byte) 18));
                this.R.setOnItemClickListener(new hb9(this) { // from class: if6
                    public final /* synthetic */ bg6 b;

                    {
                        this.b = this;
                    }

                    @Override // hb9
                    public final void c(int i5, View view) {
                        a87 a87Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        bg6 bg6Var = this.b;
                        switch (b7) {
                            case 0:
                                bg6Var.q0 = -1L;
                                byte b8 = bg6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (a87Var6 = bg6Var.J0) != null && (!a87Var6.C3() || b8 == 6)) {
                                            n35 n35Var = bg6Var.F;
                                            if (n35Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                                                n35Var.b(((q9f) j2).newCameraUpdateLatLngZoom(new bn5(geoPoint.lat, geoPoint._long), bg6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (bg6Var.M0 != null && bg6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = gl.c0(bg6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = gl.c0(bg6Var.A0.getLongitude());
                                                bg6Var.M0.b(tL_messageMediaGeo, bg6Var.N0, true, 0, 0L);
                                                bg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !bg6Var.getLocationController().i(bg6Var.m0) || bg6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !bg6Var.getLocationController().i(bg6Var.m0) || bg6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = bg6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof wf6) {
                                                            wf6 wf6Var = (wf6) I;
                                                            bg6Var.q0 = wf6Var.a;
                                                            if (bg6Var.r0) {
                                                                bg6Var.r0 = false;
                                                                bg6Var.Q0();
                                                            }
                                                            bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wf6Var.e.a(), bg6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        bg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, bg6Var.N0, true, 0, 0L);
                                                        bg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!bg6Var.getLocationController().i(bg6Var.m0)) {
                                                    bg6Var.B0(false);
                                                    break;
                                                } else {
                                                    bg6Var.getLocationController().k(bg6Var.m0);
                                                    bg6Var.Q.f();
                                                    bg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                bg6Var.B0(bg6Var.getLocationController().h(bg6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            bg6Var.getLocationController().k(bg6Var.m0);
                                            bg6Var.Q.f();
                                            bg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        n35 n35Var2 = bg6Var.F;
                                        if (n35Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = bg6Var.H0.geo_point;
                                            n35Var2.b(((q9f) j3).newCameraUpdateLatLngZoom(new bn5(geoPoint2.lat, geoPoint2._long), bg6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) bg6Var.Q.I(i5)) != null) {
                                    if (bg6Var.m0 != 0) {
                                        hd[] hdVarArr = {new hd(3, null, bg6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = bg6Var.getMessagesController().h1(-bg6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        hdVarArr[0].setOnCancelListener(new st0(bg6Var, bg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new l95(bg6Var, hdVarArr, tL_messageMediaVenue, b10)), b9));
                                        bg6Var.showDialog(hdVarArr[0]);
                                        break;
                                    } else {
                                        bg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        bg6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                bg6Var.s0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                zf6Var.addView(this.P, zf6Var.indexOfChild(this.R), uxe.e(-1, -1, 51));
                ym5 onCreateMapView = ((q9f) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((rt) ((dn2) onCreateMapView).b).setAlpha(0.0f);
                ym5 ym5Var = this.H;
                dn2 dn2Var = (dn2) ym5Var;
                dn2Var.c = new jf6(this, b2);
                dn2Var.d = new jf6(this, b3);
                dn2Var.e = new kf6(this, (byte) 7);
                new Thread(new lf6(this, ym5Var, b3)).start();
                a87Var2 = this.J0;
                if (a87Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, uxe.e(62, 76, 49));
                            ne0 ne0Var = new ne0(context);
                            ne0Var.setRoundRadius(gl.M(26.0f));
                            ne0Var.g(M0, new bc0(M0));
                            frameLayout2.addView(ne0Var, uxe.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = of4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, uxe.e(28, 48, 49));
                            this.U = k;
                        }
                        tb9 tb9Var = new tb9(context, null);
                        this.S = tb9Var;
                        byte b7 = 8;
                        tb9Var.setVisibility(8);
                        this.S.setLayoutManager(new b86(1, false));
                        m52 m52Var2 = new m52(this, context, getResourceProvider(), b == 8);
                        this.T = m52Var2;
                        m52Var2.n = new jf6(this, b7);
                        zf6Var.addView(this.S, uxe.e(-1, -1, 51));
                        this.S.setOnScrollListener(new of6(this, b2));
                        this.S.setOnItemClickListener(new hb9(this) { // from class: if6
                            public final /* synthetic */ bg6 b;

                            {
                                this.b = this;
                            }

                            @Override // hb9
                            public final void c(int i5, View view) {
                                a87 a87Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                bg6 bg6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        bg6Var.q0 = -1L;
                                        byte b8 = bg6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (a87Var6 = bg6Var.J0) != null && (!a87Var6.C3() || b8 == 6)) {
                                                    n35 n35Var = bg6Var.F;
                                                    if (n35Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                                                        n35Var.b(((q9f) j2).newCameraUpdateLatLngZoom(new bn5(geoPoint.lat, geoPoint._long), bg6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (bg6Var.M0 != null && bg6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = gl.c0(bg6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = gl.c0(bg6Var.A0.getLongitude());
                                                        bg6Var.M0.b(tL_messageMediaGeo, bg6Var.N0, true, 0, 0L);
                                                        bg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !bg6Var.getLocationController().i(bg6Var.m0) || bg6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !bg6Var.getLocationController().i(bg6Var.m0) || bg6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = bg6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof wf6) {
                                                                    wf6 wf6Var = (wf6) I;
                                                                    bg6Var.q0 = wf6Var.a;
                                                                    if (bg6Var.r0) {
                                                                        bg6Var.r0 = false;
                                                                        bg6Var.Q0();
                                                                    }
                                                                    bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wf6Var.e.a(), bg6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                bg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, bg6Var.N0, true, 0, 0L);
                                                                bg6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!bg6Var.getLocationController().i(bg6Var.m0)) {
                                                            bg6Var.B0(false);
                                                            break;
                                                        } else {
                                                            bg6Var.getLocationController().k(bg6Var.m0);
                                                            bg6Var.Q.f();
                                                            bg6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        bg6Var.B0(bg6Var.getLocationController().h(bg6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    bg6Var.getLocationController().k(bg6Var.m0);
                                                    bg6Var.Q.f();
                                                    bg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                n35 n35Var2 = bg6Var.F;
                                                if (n35Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = bg6Var.H0.geo_point;
                                                    n35Var2.b(((q9f) j3).newCameraUpdateLatLngZoom(new bn5(geoPoint2.lat, geoPoint2._long), bg6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) bg6Var.Q.I(i5)) != null) {
                                            if (bg6Var.m0 != 0) {
                                                hd[] hdVarArr = {new hd(3, null, bg6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = bg6Var.getMessagesController().h1(-bg6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                hdVarArr[0].setOnCancelListener(new st0(bg6Var, bg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new l95(bg6Var, hdVarArr, tL_messageMediaVenue, b10)), b9));
                                                bg6Var.showDialog(hdVarArr[0]);
                                                break;
                                            } else {
                                                bg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                bg6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        bg6Var.s0(i5);
                                        break;
                                }
                            }
                        });
                        a87 a87Var6 = this.J0;
                        if (a87Var6 != null && b == 6) {
                            rf6 rf6Var4 = this.Q;
                            rf6Var4.O = a87Var6;
                            rf6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(gl.M(10.0f));
                            undoViewArr[i5].setTranslationZ(gl.M(5.0f));
                            FrameLayout.LayoutParams d = uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = gl.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = ctb.lj;
                            aub.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        pg0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        zf6Var.addView(this.navigationBarFadeView, uxe.e(-1, 0, 80));
                        baseSimpleGlass.k(zf6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new xr0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        tb9 tb9Var2 = this.S;
                        if (tb9Var2 != null) {
                            this.glassEngine.b(tb9Var2);
                        }
                        if (baseSimpleGlass.g != null && vja.f()) {
                            this.e0 = new qn6(new kf6(this, (byte) 2));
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
        lj5 lj5Var3 = new lj5(context, 1);
        this.s = lj5Var3;
        lj5Var3.setLayerType(i, null);
        lj5 lj5Var22 = this.s;
        lj5Var22.d = 4000L;
        lj5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, gl.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, uxe.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, gl.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        zf6Var.addView(this.e, uxe.c(-1.0f, -1));
        this.e.setOnTouchListener(new q02((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        aub.s(this.f, ctb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, uxe.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = ctb.X5;
        aub.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(gl.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(ve6.M0(2131747902, null));
        TextView m2 = yo8.m(this.e, this.h, uxe.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        aub.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        this.e.addView(this.n, uxe.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new eu((byte) 25, context, (Object) this);
        ul0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        zl0 zl0Var2 = new zl0(getResourceProvider());
        zl0Var2.e = new i00((byte) 21);
        zl0Var2.f(-1, 553648127);
        zl0Var2.e(0, 0);
        zl0Var2.d(372454195, 0);
        float O2 = gl.O(8.0f);
        float f2 = -gl.O(0.6666667f);
        zl0Var2.n = O2;
        zl0Var2.r = f2;
        zl0Var2.f = gl.O(0.55f);
        zl0Var2.h = 0.0f;
        c22.q(zl0Var2);
        c22.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        c22.r(gl.M(12.0f));
        this.Z = c22;
        eu euVar3 = this.R;
        long j2 = this.m0;
        ysb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        rf6 rf6Var22 = new rf6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = rf6Var22;
        euVar3.setAdapter(rf6Var22);
        eu euVar22 = this.R;
        b86 b86Var2 = new b86(1, false);
        this.V = b86Var2;
        euVar22.setLayoutManager(b86Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        zf6Var.addView(this.R, uxe.e(-1, -1, 51));
        a87Var = this.J0;
        if (a87Var != null) {
            rf6 rf6Var32 = this.Q;
            rf6Var32.I = this.J0.k.media.address;
            rf6Var32.Q();
        }
        this.R.setOnScrollListener(new of6(this, b3));
        ((fd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new d54(this, context, (byte) 18));
        this.R.setOnItemClickListener(new hb9(this) { // from class: if6
            public final /* synthetic */ bg6 b;

            {
                this.b = this;
            }

            @Override // hb9
            public final void c(int i52, View view2) {
                a87 a87Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                bg6 bg6Var = this.b;
                switch (b72) {
                    case 0:
                        bg6Var.q0 = -1L;
                        byte b8 = bg6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (a87Var62 = bg6Var.J0) != null && (!a87Var62.C3() || b8 == 6)) {
                                    n35 n35Var = bg6Var.F;
                                    if (n35Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                                        n35Var.b(((q9f) j22).newCameraUpdateLatLngZoom(new bn5(geoPoint.lat, geoPoint._long), bg6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (bg6Var.M0 != null && bg6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = gl.c0(bg6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = gl.c0(bg6Var.A0.getLongitude());
                                        bg6Var.M0.b(tL_messageMediaGeo, bg6Var.N0, true, 0, 0L);
                                        bg6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !bg6Var.getLocationController().i(bg6Var.m0) || bg6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !bg6Var.getLocationController().i(bg6Var.m0) || bg6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = bg6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof wf6) {
                                                    wf6 wf6Var = (wf6) I;
                                                    bg6Var.q0 = wf6Var.a;
                                                    if (bg6Var.r0) {
                                                        bg6Var.r0 = false;
                                                        bg6Var.Q0();
                                                    }
                                                    bg6Var.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wf6Var.e.a(), bg6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                bg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, bg6Var.N0, true, 0, 0L);
                                                bg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!bg6Var.getLocationController().i(bg6Var.m0)) {
                                            bg6Var.B0(false);
                                            break;
                                        } else {
                                            bg6Var.getLocationController().k(bg6Var.m0);
                                            bg6Var.Q.f();
                                            bg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        bg6Var.B0(bg6Var.getLocationController().h(bg6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    bg6Var.getLocationController().k(bg6Var.m0);
                                    bg6Var.Q.f();
                                    bg6Var.finishFragment();
                                    break;
                                }
                            } else {
                                n35 n35Var2 = bg6Var.F;
                                if (n35Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = bg6Var.H0.geo_point;
                                    n35Var2.b(((q9f) j3).newCameraUpdateLatLngZoom(new bn5(geoPoint2.lat, geoPoint2._long), bg6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) bg6Var.Q.I(i52)) != null) {
                            if (bg6Var.m0 != 0) {
                                hd[] hdVarArr = {new hd(3, null, bg6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = bg6Var.getMessagesController().h1(-bg6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                hdVarArr[0].setOnCancelListener(new st0(bg6Var, bg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new l95(bg6Var, hdVarArr, tL_messageMediaVenue, b10)), b9));
                                bg6Var.showDialog(hdVarArr[0]);
                                break;
                            } else {
                                bg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                bg6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        bg6Var.s0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        zf6Var.addView(this.P, zf6Var.indexOfChild(this.R), uxe.e(-1, -1, 51));
        ym5 onCreateMapView2 = ((q9f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((rt) ((dn2) onCreateMapView2).b).setAlpha(0.0f);
        ym5 ym5Var2 = this.H;
        dn2 dn2Var2 = (dn2) ym5Var2;
        dn2Var2.c = new jf6(this, b2);
        dn2Var2.d = new jf6(this, b3);
        dn2Var2.e = new kf6(this, (byte) 7);
        new Thread(new lf6(this, ym5Var2, b3)).start();
        a87Var2 = this.J0;
        if (a87Var2 == null) {
        }
    }

    public final void d0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = ctb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        tb9 tb9Var = this.S;
        if (tb9Var != null && tb9Var.getVisibility() == 0) {
            tb9 tb9Var2 = this.S;
            fl0.a(tb9Var2, canvas, rectF, tb9Var2, viewGroup);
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
            ym5 ym5Var = this.H;
            rt rtVar = ym5Var != null ? (rt) ((dn2) ym5Var).b : null;
            if (rtVar != null && rtVar.getParent() == this.P && rtVar.getVisibility() == 0 && rtVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && aoc.c(this.d0, this.P, rectF2)) {
                    if (rtVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (rtVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(rtVar.getX(), rtVar.getY(), rtVar.getX() + rtVar.getWidth(), rtVar.getY() + rtVar.getHeight());
                    this.e0.a(canvas, rectF2, rtVar.getAlpha());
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
            int M = gl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(nr7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            eu euVar = this.R;
            fl0.a(euVar, canvas2, rectF, euVar, viewGroup);
            canvas2.restore();
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rf6 rf6Var;
        rf6 rf6Var2;
        if (i == nr7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == nr7.y4) {
            this.k0 = false;
            rf6 rf6Var3 = this.Q;
            if (rf6Var3 != null) {
                rf6Var3.O(false, false);
            }
            K0();
            return;
        }
        if (i == nr7.z4) {
            this.k0 = true;
            rf6 rf6Var4 = this.Q;
            if (rf6Var4 != null) {
                rf6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == nr7.G4) {
            rf6 rf6Var5 = this.Q;
            if (rf6Var5 != null) {
                rf6Var5.f();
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
                a87 a87Var = (a87) arrayList.get(i3);
                boolean C3 = a87Var.C3();
                TLRPC.Message message = a87Var.k;
                if (C3) {
                    b0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && bh3.D(a87.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    jl4 jl4Var = this.L;
                    if (jl4Var != null) {
                        jl4Var.z();
                        this.L = null;
                    }
                }
            }
            if (!z || (rf6Var2 = this.Q) == null) {
                return;
            }
            rf6Var2.N(this.o0);
            return;
        }
        if (i == nr7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                a87 a87Var2 = (a87) arrayList2.get(i4);
                if (a87Var2.C3()) {
                    TLRPC.Message message2 = a87Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    wf6 wf6Var = (wf6) this.p0.f(peer != null ? a87.B1(peer) : a87.B0(message2));
                    if (wf6Var != null) {
                        og6 h = getLocationController().h(longValue);
                        if (h == null || h.b != a87Var2.e1()) {
                            TLRPC.Message message3 = a87Var2.k;
                            wf6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            bn5 bn5Var = new bn5(geoPoint.lat, geoPoint._long);
                            wf6Var.e.b(bn5Var);
                            if (this.q0 == wf6Var.a) {
                                this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wf6Var.e.a()));
                            }
                            m35 m35Var = wf6Var.f;
                            if (m35Var != null) {
                                m35Var.a();
                                wf6Var.f.b(bn5Var);
                                int i5 = a87Var2.k.media.heading;
                                if (i5 != 0) {
                                    wf6Var.f.c(i5);
                                    if (!wf6Var.g) {
                                        wf6Var.f.a.a(wyd.b(R.drawable.map_pin_cone2));
                                        wf6Var.g = true;
                                    }
                                } else if (wf6Var.g) {
                                    wf6Var.f.c(0.0f);
                                    wf6Var.f.a.a(wyd.b(R.drawable.map_pin_circle));
                                    wf6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (rf6Var = this.Q) != null) {
                rf6Var.f();
                t19 t19Var = this.O;
                if (t19Var != null) {
                    t19Var.c(true);
                }
            }
            if (z2) {
                Q0();
            }
        }
    }

    public final void e0() {
        ul0 ul0Var = this.Z;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        eu euVar = this.R;
        if (euVar != null) {
            euVar.invalidate();
        }
        if (this.F != null) {
            int i = gl.B(getThemedColor(ctb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((q9f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    jl4 jl4Var = this.L;
                    if (jl4Var != null) {
                        jl4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                jl4 jl4Var2 = this.L;
                if (jl4Var2 != null) {
                    jl4Var2.E(-16777216);
                    this.L.B(TLObject.FLAG_29);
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
                    int i = ctb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = ve6.M0(2131749293, null);
                    alertDialog$Builder.j(ve6.M0(2131751763, null), new jf6(this, (byte) 5));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ae4.g(e, true);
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
        q6f xweVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<fn5> asList = Arrays.asList(new en5(), new dn5());
        um5 onCreateCircleOptions = ((q9f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        bj2 bj2Var = (bj2) ((fo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        bj2Var.getClass();
        bj2Var.a = latLng;
        double d = i;
        bj2 bj2Var2 = (bj2) ((fo3) onCreateCircleOptions).b;
        bj2Var2.b = d;
        if (r0()) {
            bj2Var2.d = -1771658281;
            bj2Var2.e = 476488663;
        } else {
            bj2Var2.d = -1774024971;
            bj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (fn5 fn5Var : asList) {
            if (fn5Var instanceof en5) {
                arrayList.add(new e73(20.0f, (byte) 1));
            } else if (fn5Var instanceof dn5) {
                arrayList.add(new e73(20.0f, (byte) 0));
            }
        }
        bj2Var2.r = arrayList;
        bj2Var2.c = 2.0f;
        n35 n35Var = this.F;
        ap4 ap4Var = n35Var.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.b(R, bj2Var2);
            Parcel Q = kgeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = h2f.b;
            if (readStrongBinder == null) {
                xweVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                xweVar = queryLocalInterface instanceof q6f ? (q6f) queryLocalInterface : new xwe(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            zi2 zi2Var = new zi2(xweVar);
            jl4 jl4Var = new jl4(n35Var, zi2Var, z, (byte) 4);
            n35Var.c.put(zi2Var, jl4Var);
            this.L = jl4Var;
        } catch (RemoteException e) {
            s5d.k(e);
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
            arrayList.add(new cub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.wj));
            i++;
        }
        arrayList.add(new cub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h5));
        rqa rqaVar = this.r;
        arrayList.add(new cub(rqaVar != null ? rqaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.j5));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.jj));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.kj));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.pj));
        arrayList.add(new cub(this.R, 393216, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.ej));
        arrayList.add(new cub(this.R, 393216, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.hj));
        arrayList.add(new cub(this.R, 393248, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.dj));
        arrayList.add(new cub(this.R, 393248, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.gj));
        arrayList.add(new cub(this.R, 196608, new Class[]{qg6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bub) null, ctb.Hi));
        return arrayList;
    }

    public final Bitmap h0(wf6 wf6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(gl.M(62.0f), gl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, gl.M(62.0f), gl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                bc0 bc0Var = new bc0((ysb) null);
                TLRPC.User user = wf6Var.c;
                if (user != null) {
                    bc0Var.q(user);
                } else {
                    TLRPC.Chat chat = wf6Var.d;
                    if (chat != null) {
                        bc0Var.p(chat);
                    }
                }
                canvas.translate(gl.M(6.0f), gl.M(6.0f));
                bc0Var.setBounds(0, 0, gl.M(50.0f), gl.M(50.0f));
                bc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = wf6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : wf6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = gl.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(gl.M(6.0f), gl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(gl.M(6.0f), gl.M(6.0f), gl.M(56.0f), gl.M(56.0f));
                    canvas.drawRoundRect(rectF, gl.M(25.0f), gl.M(25.0f), paint);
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
                ae4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean i0() {
        return this instanceof vu1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(getThemedColor(ctb.d6)) > 0.699999988079071d;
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
        wm5 onCreateLatLngBoundsBuilder = this.n0 ? ((q9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((tq3) onCreateLatLngBoundsBuilder).L(new bn5(geoPoint.lat, geoPoint._long));
                }
                b0(message);
                if (this.c.getVisibility() != 8 && a87.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new gd5((Object) this, (byte) 14)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, gl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    tq3 tq3Var = (tq3) onCreateLatLngBoundsBuilder;
                    bn5 a = tq3Var.J().a();
                    bn5 y0 = y0(a, 100.0d, 100.0d);
                    tq3Var.L(y0(a, -100.0d, -100.0d));
                    tq3Var.L(y0);
                    l35 J = tq3Var.J();
                    if (arrayList.size() > 1) {
                        try {
                            tm5 newCameraUpdateLatLngBounds = ((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(J, gl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ae4.g(e, true);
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
                wf6 wf6Var = (wf6) arrayList2.get(i2);
                m35 m35Var = wf6Var.e;
                if (m35Var != null && (message = wf6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(m35Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new bn5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    wm5 onCreateLatLngBoundsBuilder = ((q9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        bn5 bn5Var = (bn5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((tq3) onCreateLatLngBoundsBuilder).L(bn5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = bn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = bn5Var.b;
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
                                ae4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ae4.g(e, z2);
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
                        tq3 tq3Var = (tq3) onCreateLatLngBoundsBuilder;
                        tq3Var.L(new bn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        tq3Var.L(new bn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((tq3) onCreateLatLngBoundsBuilder).J(), gl.M(60.0f)));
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
                    this.O0 = sw6.y(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = sw6.y(73.0f, measuredHeight, i);
                } else {
                    this.O0 = sw6.y(66.0f, measuredHeight, i);
                }
                uf6 uf6Var = this.R0;
                if (uf6Var != null && uf6Var.W(8) > 0) {
                    this.O0 -= gl.M(200.0f);
                }
                this.c0 = gl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = gl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((rt) ((dn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = o0();
                    n35 n35Var = this.F;
                    if (n35Var != null) {
                        n35Var.n(gl.M(70.0f), 0, gl.M(70.0f), n0());
                    }
                    ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    M0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -gl.M(i2));
                M0(false);
                this.R.post(new vw1(this, i2, b2));
            }
        }
    }

    public final int n0() {
        return gl.M(10.0f) + this.h0 + this.c0;
    }

    public final int o0() {
        return gl.M(10.0f) + this.O0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        t19 t19Var = this.O;
        if (t19Var == null) {
            ym5 ym5Var = this.H;
            if (ym5Var == null || ((GLSurfaceView) ((dn2) ym5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                z0();
            }
        } else if (z) {
            t19Var.a();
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
        getNotificationCenter().b(this, nr7.s);
        nr7.e().b(this, nr7.y4);
        nr7.e().b(this, nr7.z4);
        nr7.e().b(this, nr7.G4);
        a87 a87Var = this.J0;
        if (a87Var != null && a87Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, nr7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qn6 qn6Var = this.e0;
        if (qn6Var != null) {
            qn6Var.i = true;
            qn6Var.g = false;
            qn6Var.f();
            qn6Var.d = null;
            qn6Var.e = null;
            qn6Var.f = null;
        }
        nr7.e().n(this, nr7.y4);
        nr7.e().n(this, nr7.z4);
        nr7.e().n(this, nr7.G4);
        getNotificationCenter().n(this, nr7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, nr7.m0);
        L0();
        if (this.G0 != null) {
            try {
                ((vn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                ((dn2) ym5Var).z();
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        rf6 rf6Var = this.Q;
        if (rf6Var != null) {
            rf6Var.F();
        }
        m52 m52Var = this.T;
        if (m52Var != null) {
            m52Var.F();
        }
        kf6 kf6Var = this.Q0;
        if (kf6Var != null) {
            gl.r(kf6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wf6 wf6Var = (wf6) arrayList.get(i);
            ImageReceiver imageReceiver = wf6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                wf6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        gs9 gs9Var;
        super.onLowMemory();
        ym5 ym5Var = this.H;
        if (ym5Var == null || !this.x0 || (gs9Var = (gs9) ((t2c) ((rt) ((dn2) ym5Var).b).b).b) == null) {
            return;
        }
        try {
            s6f s6fVar = (s6f) gs9Var.c;
            s6fVar.V(s6fVar.R(), 6);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ym5 ym5Var = this.H;
        if (ym5Var != null && this.x0) {
            try {
                ((dn2) ym5Var).A();
            } catch (Exception e) {
                ae4.g(e, true);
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
                ((vn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ae4.g(e2, true);
            }
        }
        O0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        gl.z2(getParentActivity(), this.classGuid);
        ym5 ym5Var = this.H;
        if (ym5Var != null && this.x0) {
            try {
                ((dn2) ym5Var).B();
            } catch (Throwable th) {
                ae4.g(th, true);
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
        kf6 kf6Var = this.Q0;
        if (kf6Var != null) {
            gl.r(kf6Var);
            gl.e3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            rqa rqaVar = this.r;
            if (rqaVar == null || rqaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(ctb.j5));
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((rt) ((dn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((rt) ((dn2) this.H).b).getParent()).removeView((rt) ((dn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((rt) ((dn2) this.H).b, 0, uxe.e(-1, o0(), 51));
            M0(false);
            x0();
            C0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((rt) ((dn2) this.H).b, 0, uxe.e(-1, -1, 51));
        }
    }

    public final boolean p0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(a87.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            j0(arrayList);
        }
        if (bh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ae2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = a87.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new cw2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && ctb.I.o()) || gl.B(getThemedColor(ctb.d6)) < 0.721f;
    }

    public final /* synthetic */ void s0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.x(true);
        boolean equals = "pin".equals(H.icon);
        n35 n35Var = this.F;
        if (equals) {
            e = n35Var.e();
            f = 4.0f;
        } else {
            e = n35Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        n35 n35Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        n35Var2.b(((q9f) j).newCameraUpdateLatLngZoom(new bn5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void t0() {
        kf6 kf6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (kf6Var = this.Q0) == null) {
            return;
        }
        gl.e3(kf6Var, 5000L);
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
        og6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = pg6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = gl.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = gl.c0(location.getLongitude());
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
            inputMedia.heading = pg6.e(location);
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
            a87 a87Var = h.h;
            if (a87Var != null && (message = a87Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().s1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            nr7.e().k(nr7.G4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = fg7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (bh3.D(this.m0)) {
            this.s.u(ve6.a0("ProximityTooltioUser", null, 2131746331, ogc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(ve6.M0(2131746332, null));
        }
        this.s.w();
    }

    public final boolean z0() {
        GLSurfaceView gLSurfaceView;
        ym5 ym5Var = this.H;
        if (ym5Var == null || (gLSurfaceView = (GLSurfaceView) ((dn2) ym5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new d96(this, gLSurfaceView, (byte) 9));
        return true;
    }
}
