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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class pi6 extends e implements nu7 {
    public Location A0;
    public int B0;
    public pr2 C0;
    public z55 D0;
    public boolean E;
    public boolean E0;
    public a65 F;
    public cp5 F0;
    public ep5 G;
    public xh6 G0;
    public jp5 H;
    public TLRPC.TL_channelLocation H0;
    public ep5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public ca7 J0;
    public float K;
    public boolean K0;
    public bq4 L;
    public boolean L0;
    public double M;
    public li6 M0;
    public boolean N;
    public final byte N0;
    public c59 O;
    public int O0;
    public b6 P;
    public ji6 P0;
    public fi6 Q;
    public yh6 Q0;
    public bv R;
    public ii6 R0;
    public ye9 S;
    public ab5 S0;
    public f62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public pa6 V;
    public boolean V0;
    public xta W;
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
    public xta d;
    public TextureView d0;
    public LinearLayout e;
    public gq6 e0;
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
    public final vn6 p0;
    public long q0;
    public xta r;
    public boolean r0;
    public xl5 s;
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
    public pi6(int i) {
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
        this.p0 = new vn6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (am.q.x - a.getCurrentActionBarHeight()) - am.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        am.b0();
    }

    public static mp5 A0(mp5 mp5Var, double d, double d2) {
        double d3 = mp5Var.a;
        return new mp5(d3 + Math.toDegrees(d / 6366198.0d), mp5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        jp5 jp5Var = this.H;
        if (jp5Var == null || (gLSurfaceView = (GLSurfaceView) ((ao2) jp5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new b76(this, gLSurfaceView, (byte) 15));
        return true;
    }

    public final void C0(ki6 ki6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (ki6Var == null || (message = ki6Var.b) == null) {
            ca7 ca7Var = this.J0;
            if (ca7Var != null) {
                TLRPC.GeoPoint geoPoint = ca7Var.k.media.geo;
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
                lf4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void D0(final boolean z) {
        if (this.M0 == null || k0() || getParentActivity() == null || this.z0 == null || !h0()) {
            return;
        }
        final TLRPC.User X1 = fi3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(ck.B(getParentActivity(), z, X1, new sk7() { // from class: ai6
            @Override // sk7
            public final void a(int i) {
                boolean z2 = z;
                pi6.this.x0(i, X1, z2);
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
            f6a f6aVar = (f6a) ((ao2) this.H).b;
            TextureView textureView2 = (TextureView) m0(f6aVar, TextureView.class);
            this.d0 = textureView2;
            gq6 gq6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) m0(f6aVar, SurfaceView.class) : null;
            if (gq6Var.d != surfaceView2) {
                gq6Var.d = surfaceView2;
                gq6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof mi6)) {
                    this.d0.setSurfaceTextureListener(new mi6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof mi6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new mi6(this, surfaceTextureListener2));
    }

    public final void F0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        ki6 ki6Var = (ki6) this.p0.f(getUserConfig().e());
        cj6 h = getLocationController().h(this.m0);
        if (ki6Var != null && h != null && ki6Var.b.id == h.b) {
            mp5 mp5Var = new mp5(location.getLatitude(), location.getLongitude());
            ki6Var.e.b(mp5Var);
            z55 z55Var = ki6Var.f;
            if (z55Var != null) {
                z55Var.b(mp5Var);
            }
            if (this.q0 == ki6Var.a) {
                this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ki6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            mp5 mp5Var2 = new mp5(location.getLatitude(), location.getLongitude());
            fi6 fi6Var = this.Q;
            if (fi6Var != null) {
                fi6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(mp5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(mp5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        c59 c59Var = this.O;
        if (c59Var != null) {
            c59Var.c(true);
        }
        bq4 bq4Var = this.L;
        if (bq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            vj2 vj2Var = (vj2) bq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            vj2Var.getClass();
            try {
                b0f b0fVar = (b0f) vj2Var.a;
                Parcel R = b0fVar.R();
                iud.b(R, latLng);
                b0fVar.V(R, 3);
            } catch (RemoteException e) {
                t8d.j(e);
                return;
            }
        }
        pr2 pr2Var = this.C0;
        if (pr2Var != null) {
            pr2Var.a(this.z0);
        }
        R0(true);
        S0();
    }

    public final void G0(View view) {
        rm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(o2e.l(getResourceProvider()));
        c.s(am.M(23.0f));
        c.r(am.M(6.0f));
        view.setBackground(c);
        n7f.a(view);
    }

    public final void H0(ca7 ca7Var) {
        this.J0 = ca7Var;
        this.m0 = ca7.B0(ca7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(ki6 ki6Var) {
        if (ki6Var.h == null) {
            TLRPC.User user = ki6Var.c;
            TLRPC.Chat chat = ki6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            zc0 zc0Var = new zc0((ewb) null);
            if (user != null) {
                zc0Var.q(user);
            } else {
                zc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new e64(this, ki6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, zc0Var, null);
            ki6Var.h = imageReceiver;
        }
    }

    public final void J0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = am.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = am.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = dj6.e(this.z0);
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
        c59 c59Var = this.O;
        if (c59Var != null) {
            c59Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(r63.h).setDuration(420L).withEndAction(new cjc((byte) 24, this, z)).start();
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
        pr2 pr2Var = this.C0;
        if (pr2Var == null) {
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
                pr2Var = new pr2(new xh6(this, (byte) 3));
                this.C0 = pr2Var;
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        pr2Var.a(this.z0);
        pr2 pr2Var2 = this.C0;
        if (pr2Var2.f) {
            return;
        }
        try {
            if (pr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                pr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                pr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    pr2Var2.d = pr2Var2.b.getDefaultSensor(1);
                    pr2Var2.e = pr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = pr2Var2.c;
            if (sensor != null) {
                pr2Var2.b.registerListener(pr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = pr2Var2.d;
                if (sensor2 == null || pr2Var2.e == null) {
                    return;
                }
                pr2Var2.b.registerListener(pr2Var2, sensor2, 1);
                pr2Var2.b.registerListener(pr2Var2, pr2Var2.e, 1);
            }
            pr2Var2.f = true;
            pr2Var2.I = 0L;
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void M0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            cp5 onCreateLocationRequest = ((wo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((w55) onCreateLocationRequest).c();
            ((w55) this.F0).b();
            ((w55) this.F0).a();
            this.G0 = new xh6(this, (byte) 2);
        }
        try {
            ((wo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void N0() {
        pr2 pr2Var = this.C0;
        if (pr2Var == null || !pr2Var.f) {
            return;
        }
        pr2Var.f = false;
        pr2Var.x = false;
        try {
            pr2Var.b.unregisterListener(pr2Var);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void O0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        zf9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -am.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            jp5 jp5Var = this.H;
            if (i2 <= 0) {
                if (((f6a) ((ao2) jp5Var).b).getVisibility() == 0) {
                    ((f6a) ((ao2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((f6a) ((ao2) jp5Var).b).getVisibility() == 4) {
                ((f6a) ((ao2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((f6a) ((ao2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((xz6.x(53.0f, i2 - this.h0, am.M(46.0f) + oh0.h(this.mSystemInsets.b)) - am.M(7.0f)) / am.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - am.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((f6a) ((ao2) this.H).b).getLayoutParams()) == null || layoutParams.height == q0()) {
                return;
            }
            layoutParams.height = q0();
            a65 a65Var = this.F;
            if (a65Var != null) {
                a65Var.n(am.M(70.0f), 0, am.M(70.0f), p0());
            }
            ((f6a) ((ao2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void P0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        ye9 ye9Var = this.S;
        if (!z) {
            ye9Var.setEmptyView(this.e);
            return;
        }
        ye9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void Q0() {
        jp5 jp5Var;
        b6 b6Var;
        gq6 gq6Var = this.e0;
        if (gq6Var == null || (jp5Var = this.H) == null) {
            return;
        }
        f6a f6aVar = (f6a) ((ao2) jp5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && f6aVar.getParent() != null && f6aVar.getVisibility() == 0;
        if (gq6Var.g != z) {
            gq6Var.g = z;
            if (z) {
                gq6Var.c();
            } else {
                gq6Var.f();
            }
        }
    }

    public final void R0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        pr2 pr2Var = this.C0;
        boolean z2 = pr2Var != null && pr2Var.H;
        try {
            z55 z55Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (z55Var == null) {
                fj4 fj4Var = (fj4) ((wcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((ar6) fj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                ar6 ar6Var = (ar6) fj4Var.b;
                ar6Var.r = true;
                ar6Var.e = 0.5f;
                ar6Var.f = 0.5f;
                ar6Var.d = d2e.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(fj4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                zq6 zq6Var = z55Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                zq6Var.getClass();
                try {
                    fvf fvfVar = (fvf) zq6Var.a;
                    Parcel R = fvfVar.R();
                    iud.b(R, latLng);
                    fvfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new yr2(e);
                }
            }
            z55 z55Var2 = this.D0;
            if (z55Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    z55Var2.a.a(d2e.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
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
            TLRPC.Message message = ((ki6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.n5));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.Hi));
        hashSet.add(Integer.valueOf(jwb.dj));
        hashSet.add(Integer.valueOf(jwb.gj));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.vj));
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
    
        if (r0.D3() != false) goto L128;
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
        ca7 ca7Var;
        ca7 ca7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        fi6 fi6Var = this.Q;
        if (fi6Var != null) {
            fi6Var.F();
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
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new di6(this));
        wta D = this.simpleActionBar.D();
        xta a = D.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, jh6.M0(2131748417, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, jh6.M0(2131745604, null));
        this.d.e(4, R.drawable.msg_hybrid, jh6.M0(2131749005, null));
        this.d.setContentDescription(jh6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(jh6.M0(2131752179, null));
        } else {
            ca7 ca7Var3 = this.J0;
            if (ca7Var3 == null) {
                this.simpleActionBar.setTitle(jh6.M0(2131745106, null));
                if (b5 != 4) {
                    xta a2 = D.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new y20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(jh6.M0(2131745492, null));
                    this.r.setContentDescription(jh6.M0(2131745492, null));
                }
            } else if (ca7Var3.D3()) {
                this.simpleActionBar.setTitle(jh6.M0(2131753951, null));
                xta a3 = D.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, jh6.M0(2131750428, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(jh6.M0(2131752179, null));
                    } else {
                        this.simpleActionBar.setTitle(jh6.M0(2131745054, null));
                    }
                }
                if (b5 != 3) {
                    xta a4 = D.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, jh6.M0(2131747454, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, jh6.M0(2131745262, null));
                    }
                    this.W.setContentDescription(jh6.M0(2131754834, null));
                }
            }
        }
        FrameLayout ni6Var = new ni6(this, context);
        this.fragmentView = ni6Var;
        int i3 = jwb.h5;
        hxb.h(i3, getResourceProvider(), ni6Var);
        this.h0 = am.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new jc1(t0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, b1f.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = b1f.e(-1, -2, 83);
        e.bottomMargin = am.M(1.0f) + am.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            G0(textView);
            hxb.X(textView, jwb.kj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(am.o());
            textView.setGravity(17);
            textView.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
            this.simpleActionBar.addView(textView, b1f.e(-2, 58, 1));
            textView.setText(jh6.M0(2131747453, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: th6
                public final /* synthetic */ pi6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a65 a65Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    pi6 pi6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            pi6Var.q0 = -1L;
                            pi6Var.K0 = true;
                            if (pi6Var.n0()) {
                                pi6Var.r0 = true;
                                pi6Var.K0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (pi6Var.getParentActivity() != null && pi6Var.z0 != null && pi6Var.h0() && pi6Var.F != null) {
                                xl5 xl5Var = pi6Var.s;
                                if (xl5Var != null) {
                                    xl5Var.f(true);
                                }
                                li7.e1().edit().putInt("proximityhint", 3).commit();
                                cj6 h = pi6Var.getLocationController().h(pi6Var.m0);
                                if (pi6Var.y) {
                                    pi6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    pi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    bq4 bq4Var = pi6Var.L;
                                    if (bq4Var != null) {
                                        bq4Var.E();
                                        pi6Var.L = null;
                                    }
                                    pi6Var.y = true;
                                    pi6Var.s0().k(0L, 25, 0, null, new yh6(pi6Var, b8), new b76(pi6Var, h, (byte) 16));
                                    break;
                                } else {
                                    bq4 bq4Var2 = pi6Var.L;
                                    byte b10 = 6;
                                    if (bq4Var2 == null) {
                                        pi6Var.i0(500);
                                    } else {
                                        vj2 vj2Var = (vj2) bq4Var2.b;
                                        vj2Var.getClass();
                                        try {
                                            b0f b0fVar = (b0f) vj2Var.a;
                                            Parcel Q = b0fVar.Q(b0fVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            pi6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            t8d.j(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = fi3.D(pi6Var.m0) ? pi6Var.getMessagesController().X1(Long.valueOf(pi6Var.m0)) : null;
                                    Activity parentActivity = pi6Var.getParentActivity();
                                    xh6 xh6Var = new xh6(pi6Var, b10);
                                    e64 e64Var = new e64(pi6Var, X1, (byte) 20);
                                    yh6 yh6Var = new yh6(pi6Var, b7);
                                    c59 c59Var = new c59(parentActivity);
                                    c59Var.a = null;
                                    c59Var.d = -1;
                                    c59Var.e = false;
                                    c59Var.f = false;
                                    c59Var.h = null;
                                    c59Var.n = new Rect();
                                    c59Var.x = true;
                                    c59Var.G = r63.h;
                                    c59Var.setWillNotDraw(false);
                                    c59Var.R = yh6Var;
                                    c59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    hxb.x(c59Var, mutate, jwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    c59Var.y = i4;
                                    x49 x49Var = new x49(c59Var.getContext());
                                    c59Var.w = x49Var;
                                    x49Var.setBackgroundDrawable(mutate);
                                    x49Var.setPadding(i4, (am.M(8.0f) + rect.top) - 1, i4, 0);
                                    x49Var.setVisibility(4);
                                    c59Var.addView(x49Var, 0, b1f.e(-1, -2, 80));
                                    jh6.l();
                                    c59Var.P = jh6.g0.booleanValue();
                                    c59Var.N = X1;
                                    c59Var.J = xh6Var;
                                    ox7 ox7Var = new ox7(parentActivity, null);
                                    c59Var.H = ox7Var;
                                    ox7Var.setTextOffset(am.M(10.0f));
                                    ox7Var.setItemCount(5);
                                    ox7 ox7Var2 = new ox7(parentActivity, null);
                                    c59Var.I = ox7Var2;
                                    ox7Var2.setItemCount(5);
                                    ox7Var2.setTextOffset(-am.M(10.0f));
                                    y49 y49Var = new y49(c59Var, parentActivity);
                                    c59Var.Q = y49Var;
                                    y49Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    y49Var.addView(frameLayout2, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(jh6.M0(2131748483, null));
                                    ah4.w(textView2, jwb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new y52((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    y49Var.addView(linearLayout, b1f.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    c59Var.L = textView3;
                                    z49 z49Var = new z49(parentActivity);
                                    c59Var.K = z49Var;
                                    linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                                    ox7Var.setFormatter(new w49(c59Var, (byte) 0));
                                    ox7Var.setMinValue(0);
                                    ox7Var.setMaxValue(10);
                                    ox7Var.setWrapSelectorWheel(false);
                                    ox7Var.setTextOffset(am.M(20.0f));
                                    w49 w49Var = new w49(c59Var, (byte) 1);
                                    ox7Var.setOnValueChangedListener(w49Var);
                                    ox7Var2.setMinValue(0);
                                    ox7Var2.setMaxValue(10);
                                    ox7Var2.setWrapSelectorWheel(false);
                                    ox7Var2.setTextOffset(-am.M(20.0f));
                                    linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                    ox7Var2.setFormatter(new w49(c59Var, (byte) 2));
                                    ox7Var2.setOnValueChangedListener(w49Var);
                                    ox7Var.setValue(0);
                                    ox7Var2.setValue(6);
                                    y49Var.addView(frameLayout3, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                    z49Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                    z49Var.setGravity(17);
                                    hxb.X(z49Var, jwb.Hi, null);
                                    z49Var.setTextSize(1, 14.0f);
                                    z49Var.setMaxLines(2);
                                    z49Var.setTypeface(am.o());
                                    z49Var.setBackgroundDrawable(awb.f(jwb.Di, 4.0f));
                                    frameLayout3.addView(z49Var, b1f.c(48.0f, -1));
                                    z49Var.setOnClickListener(new gx8(c59Var, e64Var, (byte) 2));
                                    textView3.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    hxb.X(textView3, jwb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, b1f.c(48.0f, -1));
                                    x49Var.addView(y49Var, b1f.e(-1, -2, 51));
                                    pi6Var.O = c59Var;
                                    ((FrameLayout) pi6Var.fragmentView).addView(c59Var, b1f.c(-1.0f, -1));
                                    c59 c59Var2 = pi6Var.O;
                                    c59Var2.r = false;
                                    AnimatorSet animatorSet = c59Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        c59Var2.s = null;
                                    }
                                    x49 x49Var2 = c59Var2.w;
                                    Point point = am.q;
                                    x49Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!c59Var2.r) {
                                        x49Var2.setVisibility(0);
                                        if (c59Var2.x) {
                                            c59Var2.setLayerType(2, null);
                                        }
                                        x49Var2.setTranslationY(x49Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        c59Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(x49Var2, (Property<x49, Float>) View.TRANSLATION_Y, 0.0f));
                                        c59Var2.s.setDuration(400L);
                                        c59Var2.s.setStartDelay(20L);
                                        c59Var2.s.setInterpolator(c59Var2.G);
                                        c59Var2.s.addListener(new a59(c59Var2, b9));
                                        ru7.e().k(101, 512);
                                        c59Var2.s.start();
                                    }
                                    c59Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                pi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = pi6Var.N0;
                            Activity parentActivity2 = pi6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (pi6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi6Var.getParentActivity());
                                    int i5 = jwb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, pi6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, pi6Var.getResourceProvider());
                                    SpannableStringBuilder V2 = am.V2(jh6.M0(2131746962, null));
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.U = V2;
                                    alertDialog$Builder.g(jh6.M0(2131746958, null), new xh6(pi6Var, b7));
                                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                    pi6Var.showDialog(ceVar);
                                    break;
                                }
                            } else if (pi6Var.h0() || b11 == 3) {
                                if ((pi6Var.J0 != null && b11 != 3) || pi6Var.H0 != null) {
                                    if (pi6Var.z0 != null && (a65Var = pi6Var.F) != null) {
                                        a65Var.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude()), pi6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (pi6Var.z0 != null && pi6Var.F != null) {
                                    ImageView imageView = pi6Var.a;
                                    int i6 = jwb.kj;
                                    hxb.s(imageView, i6, pi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    pi6Var.a.setTag(Integer.valueOf(i6));
                                    pi6Var.Q.L(null);
                                    pi6Var.K0 = false;
                                    pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        kua titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            rm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(o2e.l(getResourceProvider()));
            c.s(am.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (am.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(am.M(18.0f), max, am.M(18.0f), max);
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
        int i4 = jwb.kj;
        ewb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(jh6.M0(2131754826, null));
        this.Y.addView(this.a, b1f.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: th6
            public final /* synthetic */ pi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a65 a65Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                pi6 pi6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        pi6Var.q0 = -1L;
                        pi6Var.K0 = true;
                        if (pi6Var.n0()) {
                            pi6Var.r0 = true;
                            pi6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (pi6Var.getParentActivity() != null && pi6Var.z0 != null && pi6Var.h0() && pi6Var.F != null) {
                            xl5 xl5Var = pi6Var.s;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            li7.e1().edit().putInt("proximityhint", 3).commit();
                            cj6 h = pi6Var.getLocationController().h(pi6Var.m0);
                            if (pi6Var.y) {
                                pi6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                pi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                bq4 bq4Var = pi6Var.L;
                                if (bq4Var != null) {
                                    bq4Var.E();
                                    pi6Var.L = null;
                                }
                                pi6Var.y = true;
                                pi6Var.s0().k(0L, 25, 0, null, new yh6(pi6Var, b8), new b76(pi6Var, h, (byte) 16));
                                break;
                            } else {
                                bq4 bq4Var2 = pi6Var.L;
                                byte b10 = 6;
                                if (bq4Var2 == null) {
                                    pi6Var.i0(500);
                                } else {
                                    vj2 vj2Var = (vj2) bq4Var2.b;
                                    vj2Var.getClass();
                                    try {
                                        b0f b0fVar = (b0f) vj2Var.a;
                                        Parcel Q = b0fVar.Q(b0fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        pi6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        t8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = fi3.D(pi6Var.m0) ? pi6Var.getMessagesController().X1(Long.valueOf(pi6Var.m0)) : null;
                                Activity parentActivity = pi6Var.getParentActivity();
                                xh6 xh6Var = new xh6(pi6Var, b10);
                                e64 e64Var = new e64(pi6Var, X1, (byte) 20);
                                yh6 yh6Var = new yh6(pi6Var, b7);
                                c59 c59Var = new c59(parentActivity);
                                c59Var.a = null;
                                c59Var.d = -1;
                                c59Var.e = false;
                                c59Var.f = false;
                                c59Var.h = null;
                                c59Var.n = new Rect();
                                c59Var.x = true;
                                c59Var.G = r63.h;
                                c59Var.setWillNotDraw(false);
                                c59Var.R = yh6Var;
                                c59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                hxb.x(c59Var, mutate, jwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                c59Var.y = i42;
                                x49 x49Var = new x49(c59Var.getContext());
                                c59Var.w = x49Var;
                                x49Var.setBackgroundDrawable(mutate);
                                x49Var.setPadding(i42, (am.M(8.0f) + rect.top) - 1, i42, 0);
                                x49Var.setVisibility(4);
                                c59Var.addView(x49Var, 0, b1f.e(-1, -2, 80));
                                jh6.l();
                                c59Var.P = jh6.g0.booleanValue();
                                c59Var.N = X1;
                                c59Var.J = xh6Var;
                                ox7 ox7Var = new ox7(parentActivity, null);
                                c59Var.H = ox7Var;
                                ox7Var.setTextOffset(am.M(10.0f));
                                ox7Var.setItemCount(5);
                                ox7 ox7Var2 = new ox7(parentActivity, null);
                                c59Var.I = ox7Var2;
                                ox7Var2.setItemCount(5);
                                ox7Var2.setTextOffset(-am.M(10.0f));
                                y49 y49Var = new y49(c59Var, parentActivity);
                                c59Var.Q = y49Var;
                                y49Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                y49Var.addView(frameLayout2, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(jh6.M0(2131748483, null));
                                ah4.w(textView2, jwb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                y49Var.addView(linearLayout, b1f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                c59Var.L = textView3;
                                z49 z49Var = new z49(parentActivity);
                                c59Var.K = z49Var;
                                linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var.setFormatter(new w49(c59Var, (byte) 0));
                                ox7Var.setMinValue(0);
                                ox7Var.setMaxValue(10);
                                ox7Var.setWrapSelectorWheel(false);
                                ox7Var.setTextOffset(am.M(20.0f));
                                w49 w49Var = new w49(c59Var, (byte) 1);
                                ox7Var.setOnValueChangedListener(w49Var);
                                ox7Var2.setMinValue(0);
                                ox7Var2.setMaxValue(10);
                                ox7Var2.setWrapSelectorWheel(false);
                                ox7Var2.setTextOffset(-am.M(20.0f));
                                linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var2.setFormatter(new w49(c59Var, (byte) 2));
                                ox7Var2.setOnValueChangedListener(w49Var);
                                ox7Var.setValue(0);
                                ox7Var2.setValue(6);
                                y49Var.addView(frameLayout3, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                z49Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                z49Var.setGravity(17);
                                hxb.X(z49Var, jwb.Hi, null);
                                z49Var.setTextSize(1, 14.0f);
                                z49Var.setMaxLines(2);
                                z49Var.setTypeface(am.o());
                                z49Var.setBackgroundDrawable(awb.f(jwb.Di, 4.0f));
                                frameLayout3.addView(z49Var, b1f.c(48.0f, -1));
                                z49Var.setOnClickListener(new gx8(c59Var, e64Var, (byte) 2));
                                textView3.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                textView3.setGravity(17);
                                hxb.X(textView3, jwb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, b1f.c(48.0f, -1));
                                x49Var.addView(y49Var, b1f.e(-1, -2, 51));
                                pi6Var.O = c59Var;
                                ((FrameLayout) pi6Var.fragmentView).addView(c59Var, b1f.c(-1.0f, -1));
                                c59 c59Var2 = pi6Var.O;
                                c59Var2.r = false;
                                AnimatorSet animatorSet = c59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c59Var2.s = null;
                                }
                                x49 x49Var2 = c59Var2.w;
                                Point point = am.q;
                                x49Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!c59Var2.r) {
                                    x49Var2.setVisibility(0);
                                    if (c59Var2.x) {
                                        c59Var2.setLayerType(2, null);
                                    }
                                    x49Var2.setTranslationY(x49Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(x49Var2, (Property<x49, Float>) View.TRANSLATION_Y, 0.0f));
                                    c59Var2.s.setDuration(400L);
                                    c59Var2.s.setStartDelay(20L);
                                    c59Var2.s.setInterpolator(c59Var2.G);
                                    c59Var2.s.addListener(new a59(c59Var2, b9));
                                    ru7.e().k(101, 512);
                                    c59Var2.s.start();
                                }
                                c59Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            pi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = pi6Var.N0;
                        Activity parentActivity2 = pi6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (pi6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi6Var.getParentActivity());
                                int i5 = jwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, pi6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, pi6Var.getResourceProvider());
                                SpannableStringBuilder V2 = am.V2(jh6.M0(2131746962, null));
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.U = V2;
                                alertDialog$Builder.g(jh6.M0(2131746958, null), new xh6(pi6Var, b7));
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                pi6Var.showDialog(ceVar);
                                break;
                            }
                        } else if (pi6Var.h0() || b11 == 3) {
                            if ((pi6Var.J0 != null && b11 != 3) || pi6Var.H0 != null) {
                                if (pi6Var.z0 != null && (a65Var = pi6Var.F) != null) {
                                    a65Var.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude()), pi6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (pi6Var.z0 != null && pi6Var.F != null) {
                                ImageView imageView4 = pi6Var.a;
                                int i6 = jwb.kj;
                                hxb.s(imageView4, i6, pi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                pi6Var.a.setTag(Integer.valueOf(i6));
                                pi6Var.Q.L(null);
                                pi6Var.K0 = false;
                                pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude())));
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
        hxb.X(this.b, jwb.Di, this.resourceProvider);
        this.b.setTypeface(am.o());
        this.b.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
        this.b.setText(jh6.M0(2131748471, null));
        this.Y.addView(this.b, b1f.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: th6
            public final /* synthetic */ pi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a65 a65Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                pi6 pi6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        pi6Var.q0 = -1L;
                        pi6Var.K0 = true;
                        if (pi6Var.n0()) {
                            pi6Var.r0 = true;
                            pi6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (pi6Var.getParentActivity() != null && pi6Var.z0 != null && pi6Var.h0() && pi6Var.F != null) {
                            xl5 xl5Var = pi6Var.s;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            li7.e1().edit().putInt("proximityhint", 3).commit();
                            cj6 h = pi6Var.getLocationController().h(pi6Var.m0);
                            if (pi6Var.y) {
                                pi6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                pi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                bq4 bq4Var = pi6Var.L;
                                if (bq4Var != null) {
                                    bq4Var.E();
                                    pi6Var.L = null;
                                }
                                pi6Var.y = true;
                                pi6Var.s0().k(0L, 25, 0, null, new yh6(pi6Var, b8), new b76(pi6Var, h, (byte) 16));
                                break;
                            } else {
                                bq4 bq4Var2 = pi6Var.L;
                                byte b10 = 6;
                                if (bq4Var2 == null) {
                                    pi6Var.i0(500);
                                } else {
                                    vj2 vj2Var = (vj2) bq4Var2.b;
                                    vj2Var.getClass();
                                    try {
                                        b0f b0fVar = (b0f) vj2Var.a;
                                        Parcel Q = b0fVar.Q(b0fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        pi6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        t8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = fi3.D(pi6Var.m0) ? pi6Var.getMessagesController().X1(Long.valueOf(pi6Var.m0)) : null;
                                Activity parentActivity = pi6Var.getParentActivity();
                                xh6 xh6Var = new xh6(pi6Var, b10);
                                e64 e64Var = new e64(pi6Var, X1, (byte) 20);
                                yh6 yh6Var = new yh6(pi6Var, b7);
                                c59 c59Var = new c59(parentActivity);
                                c59Var.a = null;
                                c59Var.d = -1;
                                c59Var.e = false;
                                c59Var.f = false;
                                c59Var.h = null;
                                c59Var.n = new Rect();
                                c59Var.x = true;
                                c59Var.G = r63.h;
                                c59Var.setWillNotDraw(false);
                                c59Var.R = yh6Var;
                                c59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                hxb.x(c59Var, mutate, jwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                c59Var.y = i42;
                                x49 x49Var = new x49(c59Var.getContext());
                                c59Var.w = x49Var;
                                x49Var.setBackgroundDrawable(mutate);
                                x49Var.setPadding(i42, (am.M(8.0f) + rect.top) - 1, i42, 0);
                                x49Var.setVisibility(4);
                                c59Var.addView(x49Var, 0, b1f.e(-1, -2, 80));
                                jh6.l();
                                c59Var.P = jh6.g0.booleanValue();
                                c59Var.N = X1;
                                c59Var.J = xh6Var;
                                ox7 ox7Var = new ox7(parentActivity, null);
                                c59Var.H = ox7Var;
                                ox7Var.setTextOffset(am.M(10.0f));
                                ox7Var.setItemCount(5);
                                ox7 ox7Var2 = new ox7(parentActivity, null);
                                c59Var.I = ox7Var2;
                                ox7Var2.setItemCount(5);
                                ox7Var2.setTextOffset(-am.M(10.0f));
                                y49 y49Var = new y49(c59Var, parentActivity);
                                c59Var.Q = y49Var;
                                y49Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                y49Var.addView(frameLayout2, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(jh6.M0(2131748483, null));
                                ah4.w(textView22, jwb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                y49Var.addView(linearLayout, b1f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                c59Var.L = textView3;
                                z49 z49Var = new z49(parentActivity);
                                c59Var.K = z49Var;
                                linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var.setFormatter(new w49(c59Var, (byte) 0));
                                ox7Var.setMinValue(0);
                                ox7Var.setMaxValue(10);
                                ox7Var.setWrapSelectorWheel(false);
                                ox7Var.setTextOffset(am.M(20.0f));
                                w49 w49Var = new w49(c59Var, (byte) 1);
                                ox7Var.setOnValueChangedListener(w49Var);
                                ox7Var2.setMinValue(0);
                                ox7Var2.setMaxValue(10);
                                ox7Var2.setWrapSelectorWheel(false);
                                ox7Var2.setTextOffset(-am.M(20.0f));
                                linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var2.setFormatter(new w49(c59Var, (byte) 2));
                                ox7Var2.setOnValueChangedListener(w49Var);
                                ox7Var.setValue(0);
                                ox7Var2.setValue(6);
                                y49Var.addView(frameLayout3, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                z49Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                z49Var.setGravity(17);
                                hxb.X(z49Var, jwb.Hi, null);
                                z49Var.setTextSize(1, 14.0f);
                                z49Var.setMaxLines(2);
                                z49Var.setTypeface(am.o());
                                z49Var.setBackgroundDrawable(awb.f(jwb.Di, 4.0f));
                                frameLayout3.addView(z49Var, b1f.c(48.0f, -1));
                                z49Var.setOnClickListener(new gx8(c59Var, e64Var, (byte) 2));
                                textView3.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                textView3.setGravity(17);
                                hxb.X(textView3, jwb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, b1f.c(48.0f, -1));
                                x49Var.addView(y49Var, b1f.e(-1, -2, 51));
                                pi6Var.O = c59Var;
                                ((FrameLayout) pi6Var.fragmentView).addView(c59Var, b1f.c(-1.0f, -1));
                                c59 c59Var2 = pi6Var.O;
                                c59Var2.r = false;
                                AnimatorSet animatorSet = c59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c59Var2.s = null;
                                }
                                x49 x49Var2 = c59Var2.w;
                                Point point = am.q;
                                x49Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!c59Var2.r) {
                                    x49Var2.setVisibility(0);
                                    if (c59Var2.x) {
                                        c59Var2.setLayerType(2, null);
                                    }
                                    x49Var2.setTranslationY(x49Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(x49Var2, (Property<x49, Float>) View.TRANSLATION_Y, 0.0f));
                                    c59Var2.s.setDuration(400L);
                                    c59Var2.s.setStartDelay(20L);
                                    c59Var2.s.setInterpolator(c59Var2.G);
                                    c59Var2.s.addListener(new a59(c59Var2, b9));
                                    ru7.e().k(101, 512);
                                    c59Var2.s.start();
                                }
                                c59Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            pi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = pi6Var.N0;
                        Activity parentActivity2 = pi6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (pi6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi6Var.getParentActivity());
                                int i5 = jwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, pi6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, pi6Var.getResourceProvider());
                                SpannableStringBuilder V2 = am.V2(jh6.M0(2131746962, null));
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.U = V2;
                                alertDialog$Builder.g(jh6.M0(2131746958, null), new xh6(pi6Var, b7));
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                pi6Var.showDialog(ceVar);
                                break;
                            }
                        } else if (pi6Var.h0() || b11 == 3) {
                            if ((pi6Var.J0 != null && b11 != 3) || pi6Var.H0 != null) {
                                if (pi6Var.z0 != null && (a65Var = pi6Var.F) != null) {
                                    a65Var.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude()), pi6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (pi6Var.z0 != null && pi6Var.F != null) {
                                ImageView imageView4 = pi6Var.a;
                                int i6 = jwb.kj;
                                hxb.s(imageView4, i6, pi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                pi6Var.a.setTag(Integer.valueOf(i6));
                                pi6Var.Q.L(null);
                                pi6Var.K0 = false;
                                pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude())));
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
        hxb.s(this.c, jwb.jj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(jh6.M0(2131754842, null));
        this.X.addView(this.c, b1f.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: th6
            public final /* synthetic */ pi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a65 a65Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                pi6 pi6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        pi6Var.q0 = -1L;
                        pi6Var.K0 = true;
                        if (pi6Var.n0()) {
                            pi6Var.r0 = true;
                            pi6Var.K0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (pi6Var.getParentActivity() != null && pi6Var.z0 != null && pi6Var.h0() && pi6Var.F != null) {
                            xl5 xl5Var = pi6Var.s;
                            if (xl5Var != null) {
                                xl5Var.f(true);
                            }
                            li7.e1().edit().putInt("proximityhint", 3).commit();
                            cj6 h = pi6Var.getLocationController().h(pi6Var.m0);
                            if (pi6Var.y) {
                                pi6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                pi6Var.c.setImageResource(R.drawable.msg_location_alert);
                                bq4 bq4Var = pi6Var.L;
                                if (bq4Var != null) {
                                    bq4Var.E();
                                    pi6Var.L = null;
                                }
                                pi6Var.y = true;
                                pi6Var.s0().k(0L, 25, 0, null, new yh6(pi6Var, b8), new b76(pi6Var, h, (byte) 16));
                                break;
                            } else {
                                bq4 bq4Var2 = pi6Var.L;
                                byte b10 = 6;
                                if (bq4Var2 == null) {
                                    pi6Var.i0(500);
                                } else {
                                    vj2 vj2Var = (vj2) bq4Var2.b;
                                    vj2Var.getClass();
                                    try {
                                        b0f b0fVar = (b0f) vj2Var.a;
                                        Parcel Q = b0fVar.Q(b0fVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        pi6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        t8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = fi3.D(pi6Var.m0) ? pi6Var.getMessagesController().X1(Long.valueOf(pi6Var.m0)) : null;
                                Activity parentActivity = pi6Var.getParentActivity();
                                xh6 xh6Var = new xh6(pi6Var, b10);
                                e64 e64Var = new e64(pi6Var, X1, (byte) 20);
                                yh6 yh6Var = new yh6(pi6Var, b7);
                                c59 c59Var = new c59(parentActivity);
                                c59Var.a = null;
                                c59Var.d = -1;
                                c59Var.e = false;
                                c59Var.f = false;
                                c59Var.h = null;
                                c59Var.n = new Rect();
                                c59Var.x = true;
                                c59Var.G = r63.h;
                                c59Var.setWillNotDraw(false);
                                c59Var.R = yh6Var;
                                c59Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                hxb.x(c59Var, mutate, jwb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                c59Var.y = i42;
                                x49 x49Var = new x49(c59Var.getContext());
                                c59Var.w = x49Var;
                                x49Var.setBackgroundDrawable(mutate);
                                x49Var.setPadding(i42, (am.M(8.0f) + rect.top) - 1, i42, 0);
                                x49Var.setVisibility(4);
                                c59Var.addView(x49Var, 0, b1f.e(-1, -2, 80));
                                jh6.l();
                                c59Var.P = jh6.g0.booleanValue();
                                c59Var.N = X1;
                                c59Var.J = xh6Var;
                                ox7 ox7Var = new ox7(parentActivity, null);
                                c59Var.H = ox7Var;
                                ox7Var.setTextOffset(am.M(10.0f));
                                ox7Var.setItemCount(5);
                                ox7 ox7Var2 = new ox7(parentActivity, null);
                                c59Var.I = ox7Var2;
                                ox7Var2.setItemCount(5);
                                ox7Var2.setTextOffset(-am.M(10.0f));
                                y49 y49Var = new y49(c59Var, parentActivity);
                                c59Var.Q = y49Var;
                                y49Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                y49Var.addView(frameLayout2, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(jh6.M0(2131748483, null));
                                ah4.w(textView22, jwb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new y52((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                y49Var.addView(linearLayout, b1f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                c59Var.L = textView3;
                                z49 z49Var = new z49(parentActivity);
                                c59Var.K = z49Var;
                                linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var.setFormatter(new w49(c59Var, (byte) 0));
                                ox7Var.setMinValue(0);
                                ox7Var.setMaxValue(10);
                                ox7Var.setWrapSelectorWheel(false);
                                ox7Var.setTextOffset(am.M(20.0f));
                                w49 w49Var = new w49(c59Var, (byte) 1);
                                ox7Var.setOnValueChangedListener(w49Var);
                                ox7Var2.setMinValue(0);
                                ox7Var2.setMaxValue(10);
                                ox7Var2.setWrapSelectorWheel(false);
                                ox7Var2.setTextOffset(-am.M(20.0f));
                                linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var2.setFormatter(new w49(c59Var, (byte) 2));
                                ox7Var2.setOnValueChangedListener(w49Var);
                                ox7Var.setValue(0);
                                ox7Var2.setValue(6);
                                y49Var.addView(frameLayout3, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                z49Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                z49Var.setGravity(17);
                                hxb.X(z49Var, jwb.Hi, null);
                                z49Var.setTextSize(1, 14.0f);
                                z49Var.setMaxLines(2);
                                z49Var.setTypeface(am.o());
                                z49Var.setBackgroundDrawable(awb.f(jwb.Di, 4.0f));
                                frameLayout3.addView(z49Var, b1f.c(48.0f, -1));
                                z49Var.setOnClickListener(new gx8(c59Var, e64Var, (byte) 2));
                                textView3.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                textView3.setGravity(17);
                                hxb.X(textView3, jwb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, b1f.c(48.0f, -1));
                                x49Var.addView(y49Var, b1f.e(-1, -2, 51));
                                pi6Var.O = c59Var;
                                ((FrameLayout) pi6Var.fragmentView).addView(c59Var, b1f.c(-1.0f, -1));
                                c59 c59Var2 = pi6Var.O;
                                c59Var2.r = false;
                                AnimatorSet animatorSet = c59Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c59Var2.s = null;
                                }
                                x49 x49Var2 = c59Var2.w;
                                Point point = am.q;
                                x49Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c59Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!c59Var2.r) {
                                    x49Var2.setVisibility(0);
                                    if (c59Var2.x) {
                                        c59Var2.setLayerType(2, null);
                                    }
                                    x49Var2.setTranslationY(x49Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c59Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(x49Var2, (Property<x49, Float>) View.TRANSLATION_Y, 0.0f));
                                    c59Var2.s.setDuration(400L);
                                    c59Var2.s.setStartDelay(20L);
                                    c59Var2.s.setInterpolator(c59Var2.G);
                                    c59Var2.s.addListener(new a59(c59Var2, b9));
                                    ru7.e().k(101, 512);
                                    c59Var2.s.start();
                                }
                                c59Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            pi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = pi6Var.N0;
                        Activity parentActivity2 = pi6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (pi6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi6Var.getParentActivity());
                                int i5 = jwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, pi6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, pi6Var.getResourceProvider());
                                SpannableStringBuilder V2 = am.V2(jh6.M0(2131746962, null));
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.U = V2;
                                alertDialog$Builder.g(jh6.M0(2131746958, null), new xh6(pi6Var, b7));
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                pi6Var.showDialog(ceVar);
                                break;
                            }
                        } else if (pi6Var.h0() || b11 == 3) {
                            if ((pi6Var.J0 != null && b11 != 3) || pi6Var.H0 != null) {
                                if (pi6Var.z0 != null && (a65Var = pi6Var.F) != null) {
                                    a65Var.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude()), pi6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (pi6Var.z0 != null && pi6Var.F != null) {
                                ImageView imageView42 = pi6Var.a;
                                int i6 = jwb.kj;
                                hxb.s(imageView42, i6, pi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                pi6Var.a.setTag(Integer.valueOf(i6));
                                pi6Var.Q.L(null);
                                pi6Var.K0 = false;
                                pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new mp5(pi6Var.z0.getLatitude(), pi6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = fi3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        ca7 ca7Var4 = this.J0;
        if (ca7Var4 != null && ca7Var4.D3()) {
            ca7 ca7Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = ca7Var5.k;
            if (message2.date + ca7.o1(message2).period > currentTime && (!ve2.T(M0) || M0.megagroup)) {
                cj6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (fi3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                xl5 xl5Var = new xl5(context, 1);
                this.s = xl5Var;
                xl5Var.setLayerType(i, null);
                xl5 xl5Var2 = this.s;
                xl5Var2.d = 4000L;
                xl5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, am.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, b1f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, am.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                ni6Var.addView(this.e, b1f.c(-1.0f, -1));
                this.e.setOnTouchListener(new y52((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                hxb.s(this.f, jwb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, b1f.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = jwb.X5;
                hxb.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(am.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(jh6.M0(2131747841, null));
                TextView m = zr8.m(this.e, this.h, b1f.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                hxb.X(m, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(am.M(40.0f), 0, am.M(40.0f), 0);
                this.e.addView(this.n, b1f.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new bv((byte) 26, context, (Object) this);
                rm0 c2 = getBaseSimpleGlass().g.c(this.R, null, false);
                xm0 xm0Var = new xm0(getResourceProvider());
                xm0Var.e = new f10((byte) 21);
                xm0Var.d(-1, 553648127);
                xm0Var.c(0, 0);
                xm0Var.b(372454195, 0);
                float O = am.O(8.0f);
                float f = -am.O(0.6666667f);
                xm0Var.n = O;
                xm0Var.r = f;
                xm0Var.f = am.O(0.55f);
                xm0Var.h = 0.0f;
                c2.q(xm0Var);
                c2.t(am.M(29.0f), am.M(29.0f), 0.0f, 0.0f);
                c2.r(am.M(12.0f));
                this.Z = c2;
                bv bvVar = this.R;
                fi6 fi6Var2 = new fi6(this, context, this.N0, this.m0, getResourceProvider(), this.w, b5 != 8);
                this.Q = fi6Var2;
                bvVar.setAdapter(fi6Var2);
                bv bvVar2 = this.R;
                pa6 pa6Var = new pa6(1, false);
                this.V = pa6Var;
                bvVar2.setLayoutManager(pa6Var);
                if (this.T0 == null) {
                    this.S0 = new ab5(context, this.resourceProvider);
                    ii6 ii6Var = new ii6(this, context, new wqa(this), this, new hi6(this), getResourceProvider());
                    this.R0 = ii6Var;
                    hxb.h(i3, getResourceProvider(), ii6Var);
                    i2 = -1;
                    this.R0.addView(this.S0, b1f.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    he3 he3Var = new he3();
                    he3Var.m = false;
                    he3Var.C = false;
                    he3Var.o(r63.h);
                    he3Var.n(350L);
                    this.R.setItemAnimator(he3Var);
                } else {
                    i2 = -1;
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                ni6Var.addView(this.R, b1f.e(i2, i2, 51));
                ca7Var = this.J0;
                if (ca7Var != null && (message = ca7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    fi6 fi6Var3 = this.Q;
                    fi6Var3.I = this.J0.k.media.address;
                    fi6Var3.Q();
                }
                this.R.setOnScrollListener(new ci6(this, b2));
                ((he3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new e64(this, context, (byte) 18));
                this.R.setOnItemClickListener(new me9(this) { // from class: wh6
                    public final /* synthetic */ pi6 b;

                    {
                        this.b = this;
                    }

                    @Override // me9
                    public final void d(int i6, View view) {
                        ca7 ca7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        pi6 pi6Var = this.b;
                        switch (b6) {
                            case 0:
                                pi6Var.q0 = -1L;
                                byte b7 = pi6Var.N0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (ca7Var6 = pi6Var.J0) != null && (!ca7Var6.D3() || b7 == 6)) {
                                            a65 a65Var = pi6Var.F;
                                            if (a65Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                                                a65Var.b(((wcf) j).newCameraUpdateLatLngZoom(new mp5(geoPoint.lat, geoPoint._long), pi6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (pi6Var.M0 != null && pi6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = am.c0(pi6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = am.c0(pi6Var.A0.getLongitude());
                                                pi6Var.M0.b(tL_messageMediaGeo, pi6Var.N0, true, 0, 0L);
                                                pi6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !pi6Var.getLocationController().i(pi6Var.m0) || pi6Var.Q.d(i6) != 7) {
                                            if (b7 != 2 || !pi6Var.getLocationController().i(pi6Var.m0) || pi6Var.Q.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = pi6Var.Q.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof ki6) {
                                                            ki6 ki6Var = (ki6) I;
                                                            pi6Var.q0 = ki6Var.a;
                                                            if (pi6Var.r0) {
                                                                pi6Var.r0 = false;
                                                                pi6Var.S0();
                                                            }
                                                            pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ki6Var.e.a(), pi6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        pi6Var.M0.b((TLRPC.TL_messageMediaVenue) I, pi6Var.N0, true, 0, 0L);
                                                        pi6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!pi6Var.getLocationController().i(pi6Var.m0)) {
                                                    pi6Var.D0(false);
                                                    break;
                                                } else {
                                                    pi6Var.getLocationController().k(pi6Var.m0);
                                                    pi6Var.Q.f();
                                                    pi6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                pi6Var.D0(pi6Var.getLocationController().h(pi6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            pi6Var.getLocationController().k(pi6Var.m0);
                                            pi6Var.Q.f();
                                            pi6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        a65 a65Var2 = pi6Var.F;
                                        if (a65Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = pi6Var.H0.geo_point;
                                            a65Var2.b(((wcf) j2).newCameraUpdateLatLngZoom(new mp5(geoPoint2.lat, geoPoint2._long), pi6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) pi6Var.Q.I(i6)) != null) {
                                    if (pi6Var.m0 != 0) {
                                        ce[] ceVarArr = {new ce(3, null, pi6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = pi6Var.getMessagesController().h1(-pi6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        ceVarArr[0].setOnCancelListener(new pu0(pi6Var, pi6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new zb5(pi6Var, ceVarArr, tL_messageMediaVenue, b9)), b8));
                                        pi6Var.showDialog(ceVarArr[0]);
                                        break;
                                    } else {
                                        pi6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        pi6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                pi6Var.u0(i6);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                ni6Var.addView(this.P, ni6Var.indexOfChild(this.R), b1f.e(i2, i2, 51));
                jp5 onCreateMapView = ((wcf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((f6a) ((ao2) onCreateMapView).b).setAlpha(0.0f);
                jp5 jp5Var = this.H;
                ao2 ao2Var = (ao2) jp5Var;
                ao2Var.c = new xh6(this, b);
                ao2Var.d = new xh6(this, b2);
                ao2Var.e = new yh6(this, (byte) 7);
                new Thread(new zh6(this, jp5Var, b2)).start();
                ca7Var2 = this.J0;
                if (ca7Var2 != null) {
                    if (this.H0 == null) {
                        if (M0 != null && b5 == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, b1f.e(62, 76, 49));
                            lf0 lf0Var = new lf0(context);
                            lf0Var.setRoundRadius(am.M(26.0f));
                            lf0Var.g(M0, new zc0(M0));
                            frameLayout2.addView(lf0Var, b1f.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = ah4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, b1f.e(28, 48, 49));
                            this.U = k;
                        }
                        ye9 ye9Var = new ye9(context, null);
                        this.S = ye9Var;
                        byte b6 = 8;
                        ye9Var.setVisibility(8);
                        this.S.setLayoutManager(new pa6(1, false));
                        f62 f62Var2 = new f62(this, context, getResourceProvider(), b5 == 8);
                        this.T = f62Var2;
                        f62Var2.n = new xh6(this, b6);
                        ni6Var.addView(this.S, b1f.e(i2, i2, 51));
                        this.S.setOnScrollListener(new ci6(this, b));
                        this.S.setOnItemClickListener(new me9(this) { // from class: wh6
                            public final /* synthetic */ pi6 b;

                            {
                                this.b = this;
                            }

                            @Override // me9
                            public final void d(int i6, View view) {
                                ca7 ca7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                pi6 pi6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        pi6Var.q0 = -1L;
                                        byte b7 = pi6Var.N0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (ca7Var6 = pi6Var.J0) != null && (!ca7Var6.D3() || b7 == 6)) {
                                                    a65 a65Var = pi6Var.F;
                                                    if (a65Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                                                        a65Var.b(((wcf) j).newCameraUpdateLatLngZoom(new mp5(geoPoint.lat, geoPoint._long), pi6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (pi6Var.M0 != null && pi6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = am.c0(pi6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = am.c0(pi6Var.A0.getLongitude());
                                                        pi6Var.M0.b(tL_messageMediaGeo, pi6Var.N0, true, 0, 0L);
                                                        pi6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !pi6Var.getLocationController().i(pi6Var.m0) || pi6Var.Q.d(i6) != 7) {
                                                    if (b7 != 2 || !pi6Var.getLocationController().i(pi6Var.m0) || pi6Var.Q.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = pi6Var.Q.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof ki6) {
                                                                    ki6 ki6Var = (ki6) I;
                                                                    pi6Var.q0 = ki6Var.a;
                                                                    if (pi6Var.r0) {
                                                                        pi6Var.r0 = false;
                                                                        pi6Var.S0();
                                                                    }
                                                                    pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ki6Var.e.a(), pi6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                pi6Var.M0.b((TLRPC.TL_messageMediaVenue) I, pi6Var.N0, true, 0, 0L);
                                                                pi6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!pi6Var.getLocationController().i(pi6Var.m0)) {
                                                            pi6Var.D0(false);
                                                            break;
                                                        } else {
                                                            pi6Var.getLocationController().k(pi6Var.m0);
                                                            pi6Var.Q.f();
                                                            pi6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        pi6Var.D0(pi6Var.getLocationController().h(pi6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    pi6Var.getLocationController().k(pi6Var.m0);
                                                    pi6Var.Q.f();
                                                    pi6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                a65 a65Var2 = pi6Var.F;
                                                if (a65Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = pi6Var.H0.geo_point;
                                                    a65Var2.b(((wcf) j2).newCameraUpdateLatLngZoom(new mp5(geoPoint2.lat, geoPoint2._long), pi6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) pi6Var.Q.I(i6)) != null) {
                                            if (pi6Var.m0 != 0) {
                                                ce[] ceVarArr = {new ce(3, null, pi6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = pi6Var.getMessagesController().h1(-pi6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                ceVarArr[0].setOnCancelListener(new pu0(pi6Var, pi6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new zb5(pi6Var, ceVarArr, tL_messageMediaVenue, b9)), b8));
                                                pi6Var.showDialog(ceVarArr[0]);
                                                break;
                                            } else {
                                                pi6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                pi6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        pi6Var.u0(i6);
                                        break;
                                }
                            }
                        });
                        ca7 ca7Var6 = this.J0;
                        if (ca7Var6 != null && b5 == 6) {
                            fi6 fi6Var4 = this.Q;
                            fi6Var4.O = ca7Var6;
                            fi6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(am.M(10.0f));
                            undoViewArr[i6].setTranslationZ(am.M(5.0f));
                            FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = am.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i6], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = jwb.jj;
                            hxb.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        oh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        ni6Var.addView(this.navigationBarFadeView, b1f.e(i2, 0, 80));
                        baseSimpleGlass.k(ni6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new ic0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        ye9 ye9Var2 = this.S;
                        if (ye9Var2 != null) {
                            this.glassEngine.b(ye9Var2);
                        }
                        if (baseSimpleGlass.h != null && uma.f()) {
                            this.e0 = new gq6(new yh6(this, (byte) 2));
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
        xl5 xl5Var3 = new xl5(context, 1);
        this.s = xl5Var3;
        xl5Var3.setLayerType(i, null);
        xl5 xl5Var22 = this.s;
        xl5Var22.d = 4000L;
        xl5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, am.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, b1f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, am.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        ni6Var.addView(this.e, b1f.c(-1.0f, -1));
        this.e.setOnTouchListener(new y52((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        hxb.s(this.f, jwb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, b1f.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = jwb.X5;
        hxb.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(am.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(jh6.M0(2131747841, null));
        TextView m2 = zr8.m(this.e, this.h, b1f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        hxb.X(m2, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(am.M(40.0f), 0, am.M(40.0f), 0);
        this.e.addView(this.n, b1f.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new bv((byte) 26, context, (Object) this);
        rm0 c22 = getBaseSimpleGlass().g.c(this.R, null, false);
        xm0 xm0Var2 = new xm0(getResourceProvider());
        xm0Var2.e = new f10((byte) 21);
        xm0Var2.d(-1, 553648127);
        xm0Var2.c(0, 0);
        xm0Var2.b(372454195, 0);
        float O2 = am.O(8.0f);
        float f2 = -am.O(0.6666667f);
        xm0Var2.n = O2;
        xm0Var2.r = f2;
        xm0Var2.f = am.O(0.55f);
        xm0Var2.h = 0.0f;
        c22.q(xm0Var2);
        c22.t(am.M(29.0f), am.M(29.0f), 0.0f, 0.0f);
        c22.r(am.M(12.0f));
        this.Z = c22;
        bv bvVar3 = this.R;
        fi6 fi6Var22 = new fi6(this, context, this.N0, this.m0, getResourceProvider(), this.w, b5 != 8);
        this.Q = fi6Var22;
        bvVar3.setAdapter(fi6Var22);
        bv bvVar22 = this.R;
        pa6 pa6Var2 = new pa6(1, false);
        this.V = pa6Var2;
        bvVar22.setLayoutManager(pa6Var2);
        if (this.T0 == null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        ni6Var.addView(this.R, b1f.e(i2, i2, 51));
        ca7Var = this.J0;
        if (ca7Var != null) {
            fi6 fi6Var32 = this.Q;
            fi6Var32.I = this.J0.k.media.address;
            fi6Var32.Q();
        }
        this.R.setOnScrollListener(new ci6(this, b2));
        ((he3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new e64(this, context, (byte) 18));
        this.R.setOnItemClickListener(new me9(this) { // from class: wh6
            public final /* synthetic */ pi6 b;

            {
                this.b = this;
            }

            @Override // me9
            public final void d(int i62, View view2) {
                ca7 ca7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                pi6 pi6Var = this.b;
                switch (b62) {
                    case 0:
                        pi6Var.q0 = -1L;
                        byte b7 = pi6Var.N0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (ca7Var62 = pi6Var.J0) != null && (!ca7Var62.D3() || b7 == 6)) {
                                    a65 a65Var = pi6Var.F;
                                    if (a65Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                                        a65Var.b(((wcf) j).newCameraUpdateLatLngZoom(new mp5(geoPoint.lat, geoPoint._long), pi6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (pi6Var.M0 != null && pi6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = am.c0(pi6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = am.c0(pi6Var.A0.getLongitude());
                                        pi6Var.M0.b(tL_messageMediaGeo, pi6Var.N0, true, 0, 0L);
                                        pi6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !pi6Var.getLocationController().i(pi6Var.m0) || pi6Var.Q.d(i62) != 7) {
                                    if (b7 != 2 || !pi6Var.getLocationController().i(pi6Var.m0) || pi6Var.Q.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = pi6Var.Q.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof ki6) {
                                                    ki6 ki6Var = (ki6) I;
                                                    pi6Var.q0 = ki6Var.a;
                                                    if (pi6Var.r0) {
                                                        pi6Var.r0 = false;
                                                        pi6Var.S0();
                                                    }
                                                    pi6Var.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ki6Var.e.a(), pi6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                pi6Var.M0.b((TLRPC.TL_messageMediaVenue) I, pi6Var.N0, true, 0, 0L);
                                                pi6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!pi6Var.getLocationController().i(pi6Var.m0)) {
                                            pi6Var.D0(false);
                                            break;
                                        } else {
                                            pi6Var.getLocationController().k(pi6Var.m0);
                                            pi6Var.Q.f();
                                            pi6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        pi6Var.D0(pi6Var.getLocationController().h(pi6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    pi6Var.getLocationController().k(pi6Var.m0);
                                    pi6Var.Q.f();
                                    pi6Var.finishFragment();
                                    break;
                                }
                            } else {
                                a65 a65Var2 = pi6Var.F;
                                if (a65Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = pi6Var.H0.geo_point;
                                    a65Var2.b(((wcf) j2).newCameraUpdateLatLngZoom(new mp5(geoPoint2.lat, geoPoint2._long), pi6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) pi6Var.Q.I(i62)) != null) {
                            if (pi6Var.m0 != 0) {
                                ce[] ceVarArr = {new ce(3, null, pi6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = pi6Var.getMessagesController().h1(-pi6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                ceVarArr[0].setOnCancelListener(new pu0(pi6Var, pi6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new zb5(pi6Var, ceVarArr, tL_messageMediaVenue, b9)), b8));
                                pi6Var.showDialog(ceVarArr[0]);
                                break;
                            } else {
                                pi6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                pi6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        pi6Var.u0(i62);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        ni6Var.addView(this.P, ni6Var.indexOfChild(this.R), b1f.e(i2, i2, 51));
        jp5 onCreateMapView2 = ((wcf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((f6a) ((ao2) onCreateMapView2).b).setAlpha(0.0f);
        jp5 jp5Var2 = this.H;
        ao2 ao2Var2 = (ao2) jp5Var2;
        ao2Var2.c = new xh6(this, b);
        ao2Var2.d = new xh6(this, b2);
        ao2Var2.e = new yh6(this, (byte) 7);
        new Thread(new zh6(this, jp5Var2, b2)).start();
        ca7Var2 = this.J0;
        if (ca7Var2 != null) {
        }
    }

    public final ki6 d0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = ca7.C1(message.from_id);
        vn6 vn6Var = this.p0;
        ki6 ki6Var = (ki6) vn6Var.f(C1);
        if (ki6Var == null) {
            ki6Var = new ki6();
            ki6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                ki6Var.c = getMessagesController().X1(Long.valueOf(ki6Var.b.from_id.user_id));
                ki6Var.a = ki6Var.b.from_id.user_id;
            } else {
                long B0 = ca7.B0(message);
                if (fi3.D(B0)) {
                    ki6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    ki6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                ki6Var.a = B0;
            }
            I0(ki6Var);
            try {
                fj4 fj4Var = (fj4) ((wcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ar6 ar6Var = (ar6) fj4Var.b;
                ar6 ar6Var2 = (ar6) fj4Var.b;
                ar6Var.a = new LatLng(d, d2);
                Bitmap j0 = j0(ki6Var);
                if (j0 != null) {
                    ar6Var2.d = d2e.a(j0);
                    ar6Var2.e = 0.5f;
                    ar6Var2.f = 0.8010882f;
                    ki6Var.e = this.F.a(fj4Var);
                    if (!rjc.D(ki6Var.c)) {
                        fj4 fj4Var2 = (fj4) ((wcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ar6) fj4Var2.b).a = new LatLng(d, d2);
                        ar6 ar6Var3 = (ar6) fj4Var2.b;
                        ar6Var3.r = true;
                        ar6Var3.e = 0.5f;
                        ar6Var3.f = 0.5f;
                        z55 a = this.F.a(fj4Var2);
                        ki6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            ki6Var.f.a.a(d2e.b(R.drawable.map_pin_cone2));
                            ki6Var.g = true;
                        } else {
                            a.c(0.0f);
                            ki6Var.f.a.a(d2e.b(R.drawable.map_pin_circle));
                            ki6Var.g = false;
                        }
                    }
                    this.o0.add(ki6Var);
                    vn6Var.k(ki6Var.a, ki6Var);
                    cj6 h = getLocationController().h(this.m0);
                    if (ki6Var.a == getUserConfig().e() && h != null && ki6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        zq6 zq6Var = ki6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        zq6Var.getClass();
                        try {
                            fvf fvfVar = (fvf) zq6Var.a;
                            Parcel R = fvfVar.R();
                            iud.b(R, latLng);
                            fvfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new yr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        } else {
            ki6Var.b = message;
            zq6 zq6Var2 = ki6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            zq6Var2.getClass();
            try {
                fvf fvfVar2 = (fvf) zq6Var2.a;
                Parcel R2 = fvfVar2.R();
                iud.b(R2, latLng2);
                fvfVar2.V(R2, 3);
                if (this.q0 == ki6Var.a) {
                    this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ki6Var.e.a()));
                }
            } catch (RemoteException e3) {
                t8d.j(e3);
                return null;
            }
        }
        c59 c59Var = this.O;
        if (c59Var != null) {
            c59Var.c(true);
        }
        S0();
        return ki6Var;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi6 fi6Var;
        fi6 fi6Var2;
        if (i == ru7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ru7.A4) {
            this.k0 = false;
            fi6 fi6Var3 = this.Q;
            if (fi6Var3 != null) {
                fi6Var3.O(false, false);
            }
            M0();
            return;
        }
        if (i == ru7.B4) {
            this.k0 = true;
            fi6 fi6Var4 = this.Q;
            if (fi6Var4 != null) {
                fi6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == ru7.I4) {
            fi6 fi6Var5 = this.Q;
            if (fi6Var5 != null) {
                fi6Var5.f();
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
                ca7 ca7Var = (ca7) arrayList.get(i3);
                boolean D3 = ca7Var.D3();
                TLRPC.Message message = ca7Var.k;
                if (D3) {
                    d0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && fi3.D(ca7.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    bq4 bq4Var = this.L;
                    if (bq4Var != null) {
                        bq4Var.E();
                        this.L = null;
                    }
                }
            }
            if (!z || (fi6Var2 = this.Q) == null) {
                return;
            }
            fi6Var2.N(this.o0);
            return;
        }
        if (i == ru7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ca7 ca7Var2 = (ca7) arrayList2.get(i4);
                if (ca7Var2.D3()) {
                    TLRPC.Message message2 = ca7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    ki6 ki6Var = (ki6) this.p0.f(peer != null ? ca7.C1(peer) : ca7.B0(message2));
                    if (ki6Var != null) {
                        cj6 h = getLocationController().h(longValue);
                        if (h == null || h.b != ca7Var2.f1()) {
                            TLRPC.Message message3 = ca7Var2.k;
                            ki6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            mp5 mp5Var = new mp5(geoPoint.lat, geoPoint._long);
                            ki6Var.e.b(mp5Var);
                            if (this.q0 == ki6Var.a) {
                                this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ki6Var.e.a()));
                            }
                            z55 z55Var = ki6Var.f;
                            if (z55Var != null) {
                                z55Var.a();
                                ki6Var.f.b(mp5Var);
                                int i5 = ca7Var2.k.media.heading;
                                if (i5 != 0) {
                                    ki6Var.f.c(i5);
                                    if (!ki6Var.g) {
                                        ki6Var.f.a.a(d2e.b(R.drawable.map_pin_cone2));
                                        ki6Var.g = true;
                                    }
                                } else if (ki6Var.g) {
                                    ki6Var.f.c(0.0f);
                                    ki6Var.f.a.a(d2e.b(R.drawable.map_pin_circle));
                                    ki6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (fi6Var = this.Q) != null) {
                fi6Var.f();
                c59 c59Var = this.O;
                if (c59Var != null) {
                    c59Var.c(true);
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
        xv5 xv5Var = this.mSystemInsets;
        int i = xv5Var.b;
        int i2 = xv5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = oh0.h(i) - am.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        ye9 ye9Var = this.S;
        if (ye9Var != null) {
            ye9Var.setClipToPadding(false);
            oh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            o0(false);
        }
    }

    public final void f0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = jwb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ye9 ye9Var = this.S;
        if (ye9Var != null && ye9Var.getVisibility() == 0) {
            ye9 ye9Var2 = this.S;
            em0.a(ye9Var2, canvas, rectF, ye9Var2, viewGroup);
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
            jp5 jp5Var = this.H;
            f6a f6aVar = jp5Var != null ? (f6a) ((ao2) jp5Var).b : null;
            if (f6aVar != null && f6aVar.getParent() == this.P && f6aVar.getVisibility() == 0 && f6aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && frc.c(this.d0, this.P, rectF2)) {
                    if (f6aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (f6aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(f6aVar.getX(), f6aVar.getY(), f6aVar.getX() + f6aVar.getWidth(), f6aVar.getY() + f6aVar.getHeight());
                    this.e0.a(canvas, rectF2, f6aVar.getAlpha());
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
            int M = am.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(ru7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            bv bvVar = this.R;
            em0.a(bvVar, canvas2, rectF, bvVar, viewGroup);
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
        bv bvVar = this.R;
        if (bvVar != null) {
            bvVar.invalidate();
        }
        if (this.F != null) {
            int i = am.B(getThemedColor(jwb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((wcf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    bq4 bq4Var = this.L;
                    if (bq4Var != null) {
                        bq4Var.K(-1);
                        this.L.H(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                bq4 bq4Var2 = this.L;
                if (bq4Var2 != null) {
                    bq4Var2.K(-16777216);
                    this.L.H(TLObject.FLAG_29);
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
            arrayList.add(new jxb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.uj));
            i++;
        }
        arrayList.add(new jxb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        xta xtaVar = this.r;
        arrayList.add(new jxb(xtaVar != null ? xtaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.hj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ij));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.nj));
        arrayList.add(new jxb(this.R, 393216, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.cj));
        arrayList.add(new jxb(this.R, 393216, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.fj));
        arrayList.add(new jxb(this.R, 393248, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.bj));
        arrayList.add(new jxb(this.R, 393248, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.ej));
        arrayList.add(new jxb(this.R, 196608, new Class[]{ej6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.Fi));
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
                    int i = jwb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = jh6.M0(2131749277, null);
                    alertDialog$Builder.j(jh6.M0(2131751765, null), new xh6(this, (byte) 5));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void i0(int i) {
        v9f b0fVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<qp5> asList = Arrays.asList(new pp5(), new op5());
        fp5 onCreateCircleOptions = ((wcf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        xj2 xj2Var = (xj2) ((av4) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        xj2Var.getClass();
        xj2Var.a = latLng;
        double d = i;
        xj2 xj2Var2 = (xj2) ((av4) onCreateCircleOptions).a;
        xj2Var2.b = d;
        if (t0()) {
            xj2Var2.d = -1771658281;
            xj2Var2.e = 476488663;
        } else {
            xj2Var2.d = -1774024971;
            xj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (qp5 qp5Var : asList) {
            if (qp5Var instanceof pp5) {
                arrayList.add(new f83(20.0f, (byte) 1));
            } else if (qp5Var instanceof op5) {
                arrayList.add(new f83(20.0f, (byte) 0));
            }
        }
        xj2Var2.r = arrayList;
        xj2Var2.c = 2.0f;
        a65 a65Var = this.F;
        it4 it4Var = a65Var.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel R = pjeVar.R();
            iud.b(R, xj2Var2);
            Parcel Q = pjeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = l5f.b;
            if (readStrongBinder == null) {
                b0fVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                b0fVar = queryLocalInterface instanceof v9f ? (v9f) queryLocalInterface : new b0f(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            vj2 vj2Var = new vj2(b0fVar);
            bq4 bq4Var = new bq4(a65Var, vj2Var, z, (byte) 3);
            a65Var.c.put(vj2Var, bq4Var);
            this.L = bq4Var;
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(getThemedColor(jwb.d6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final Bitmap j0(ki6 ki6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(am.M(62.0f), am.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, am.M(62.0f), am.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                zc0 zc0Var = new zc0((ewb) null);
                TLRPC.User user = ki6Var.c;
                if (user != null) {
                    zc0Var.q(user);
                } else {
                    TLRPC.Chat chat = ki6Var.d;
                    if (chat != null) {
                        zc0Var.p(chat);
                    }
                }
                canvas.translate(am.M(6.0f), am.M(6.0f));
                zc0Var.setBounds(0, 0, am.M(50.0f), am.M(50.0f));
                zc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = ki6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : ki6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = am.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(am.M(6.0f), am.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(am.M(6.0f), am.M(6.0f), am.M(56.0f), am.M(56.0f));
                    canvas.drawRoundRect(rectF, am.M(25.0f), am.M(25.0f), paint);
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
                lf4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean k0() {
        return this instanceof ov1;
    }

    public final void l0(ArrayList arrayList) {
        hp5 onCreateLatLngBoundsBuilder = this.n0 ? ((wcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((w64) onCreateLatLngBoundsBuilder).P(new mp5(geoPoint.lat, geoPoint._long));
                }
                d0(message);
                if (this.c.getVisibility() != 8 && ca7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ax4((Object) this, (byte) 20)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, am.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    w64 w64Var = (w64) onCreateLatLngBoundsBuilder;
                    mp5 a = w64Var.I().a();
                    mp5 A0 = A0(a, 100.0d, 100.0d);
                    w64Var.P(A0(a, -100.0d, -100.0d));
                    w64Var.P(A0);
                    y55 I = w64Var.I();
                    if (arrayList.size() > 1) {
                        try {
                            ep5 newCameraUpdateLatLngBounds = ((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(I, am.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            lf4.g(e, true);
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
                ki6 ki6Var = (ki6) arrayList2.get(i2);
                z55 z55Var = ki6Var.e;
                if (z55Var != null && (message = ki6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(z55Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new mp5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    hp5 onCreateLatLngBoundsBuilder = ((wcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        mp5 mp5Var = (mp5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((w64) onCreateLatLngBoundsBuilder).P(mp5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = mp5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = mp5Var.b;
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
                                lf4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            lf4.g(e, z2);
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
                        w64 w64Var = (w64) onCreateLatLngBoundsBuilder;
                        w64Var.P(new mp5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        w64Var.P(new mp5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((w64) onCreateLatLngBoundsBuilder).I(), am.M(60.0f)));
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
                    this.O0 = xz6.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = xz6.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = xz6.x(66.0f, measuredHeight, i);
                }
                ii6 ii6Var = this.R0;
                if (ii6Var != null && ii6Var.Y(8) > 0) {
                    this.O0 -= am.M(200.0f);
                }
                this.c0 = am.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = am.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((f6a) ((ao2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = q0();
                    a65 a65Var = this.F;
                    if (a65Var != null) {
                        a65Var.n(am.M(70.0f), 0, am.M(70.0f), p0());
                    }
                    ((f6a) ((ao2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    O0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -am.M(i2));
                O0(false);
                this.R.post(new nx1(this, i2, b2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        c59 c59Var = this.O;
        if (c59Var == null) {
            jp5 jp5Var = this.H;
            if (jp5Var == null || ((GLSurfaceView) ((ao2) jp5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                B0();
            }
        } else if (z) {
            c59Var.a();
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
        getNotificationCenter().b(this, ru7.s);
        ru7.e().b(this, ru7.A4);
        ru7.e().b(this, ru7.B4);
        ru7.e().b(this, ru7.I4);
        ca7 ca7Var = this.J0;
        if (ca7Var != null && ca7Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ru7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gq6 gq6Var = this.e0;
        if (gq6Var != null) {
            gq6Var.i = true;
            gq6Var.g = false;
            gq6Var.f();
            gq6Var.d = null;
            gq6Var.e = null;
            gq6Var.f = null;
        }
        ru7.e().n(this, ru7.A4);
        ru7.e().n(this, ru7.B4);
        ru7.e().n(this, ru7.I4);
        getNotificationCenter().n(this, ru7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ru7.o0);
        N0();
        if (this.G0 != null) {
            try {
                ((wo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            jp5 jp5Var = this.H;
            if (jp5Var != null) {
                ((ao2) jp5Var).z();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        fi6 fi6Var = this.Q;
        if (fi6Var != null) {
            fi6Var.F();
        }
        f62 f62Var = this.T;
        if (f62Var != null) {
            f62Var.F();
        }
        yh6 yh6Var = this.Q0;
        if (yh6Var != null) {
            am.r(yh6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ki6 ki6Var = (ki6) arrayList.get(i);
            ImageReceiver imageReceiver = ki6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                ki6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        op9 op9Var;
        super.onLowMemory();
        jp5 jp5Var = this.H;
        if (jp5Var == null || !this.x0 || (op9Var = (op9) ((x5c) ((f6a) ((ao2) jp5Var).b).b).b) == null) {
            return;
        }
        try {
            x9f x9fVar = (x9f) op9Var.c;
            x9fVar.V(x9fVar.R(), 6);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jp5 jp5Var = this.H;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).A();
            } catch (Exception e) {
                lf4.g(e, true);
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
                ((wo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        Q0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        am.Y2(getParentActivity(), this.classGuid);
        am.B2(getParentActivity(), this.classGuid);
        jp5 jp5Var = this.H;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).B();
            } catch (Throwable th) {
                lf4.g(th, true);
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
        yh6 yh6Var = this.Q0;
        if (yh6Var != null) {
            am.r(yh6Var);
            am.g3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            xta xtaVar = this.r;
            if (xtaVar == null || xtaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(jwb.j5));
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((f6a) ((ao2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((f6a) ((ao2) this.H).b).getParent()).removeView((f6a) ((ao2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((f6a) ((ao2) this.H).b, 0, b1f.e(-1, q0(), 51));
            O0(false);
            z0();
            E0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((f6a) ((ao2) this.H).b, 0, b1f.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return am.M(10.0f) + this.h0 + this.c0;
    }

    public final int q0() {
        return am.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean r0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(ca7.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            l0(arrayList);
        }
        if (fi3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ve2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = ca7.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new dx2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && jwb.I.o()) || am.B(getThemedColor(jwb.d6)) < 0.721f;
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
        a65Var2.b(((wcf) j).newCameraUpdateLatLngZoom(new mp5(geoPoint.lat, geoPoint._long), f2));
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
        yh6 yh6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (yh6Var = this.Q0) == null) {
            return;
        }
        am.g3(yh6Var, 5000L);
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
        cj6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = dj6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = am.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = am.c0(location.getLongitude());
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
            inputMedia.heading = dj6.e(location);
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
            ca7 ca7Var = h.h;
            if (ca7Var != null && (message = ca7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().t1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            ru7.e().k(ru7.I4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = li7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (fi3.D(this.m0)) {
            this.s.u(jh6.a0("ProximityTooltioUser", null, 2131746270, rjc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(jh6.M0(2131746271, null));
        }
        this.s.w();
    }
}
