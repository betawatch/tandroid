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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class ag6 extends e implements kr7 {
    public Location A0;
    public int B0;
    public tq2 C0;
    public l35 D0;
    public boolean E;
    public boolean E0;
    public m35 F;
    public qm5 F0;
    public sm5 G;
    public if6 G0;
    public xm5 H;
    public TLRPC.TL_channelLocation H0;
    public sm5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public z77 J0;
    public float K;
    public boolean K0;
    public jl4 L;
    public boolean L0;
    public double M;
    public wf6 M0;
    public boolean N;
    public final byte N0;
    public u19 O;
    public int O0;
    public b6 P;
    public uf6 P0;
    public qf6 Q;
    public jf6 Q0;
    public eu R;
    public tf6 R0;
    public ub9 S;
    public m85 S0;
    public m52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public a86 V;
    public boolean V0;
    public sqa W;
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
    public sqa d;
    public TextureView d0;
    public LinearLayout e;
    public pn6 e0;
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
    public final fl6 p0;
    public long q0;
    public sqa r;
    public boolean r0;
    public kj5 s;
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
    public ag6(int i) {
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
        this.p0 = new fl6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (gl.q.x - a.getCurrentActionBarHeight()) - gl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        gl.b0();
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

    public static an5 z0(an5 an5Var, double d, double d2) {
        double d3 = an5Var.a;
        return new an5(d3 + Math.toDegrees(d / 6366198.0d), an5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        xm5 xm5Var = this.H;
        if (xm5Var == null || (gLSurfaceView = (GLSurfaceView) ((dn2) xm5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new c96(this, gLSurfaceView, (byte) 9));
        return true;
    }

    public final void B0(vf6 vf6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (vf6Var == null || (message = vf6Var.b) == null) {
            z77 z77Var = this.J0;
            if (z77Var != null) {
                TLRPC.GeoPoint geoPoint = z77Var.k.media.geo;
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
                zd4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User X1 = bh3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(ij.B(getParentActivity(), z, X1, new oi7() { // from class: lf6
            @Override // oi7
            public final void a(int i) {
                boolean z2 = z;
                ag6.this.w0(i, X1, z2);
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
            rt rtVar = (rt) ((dn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(rtVar, TextureView.class);
            this.d0 = textureView2;
            pn6 pn6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(rtVar, SurfaceView.class) : null;
            if (pn6Var.d != surfaceView2) {
                pn6Var.d = surfaceView2;
                pn6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof xf6)) {
                    this.d0.setSurfaceTextureListener(new xf6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof xf6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new xf6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        vf6 vf6Var = (vf6) this.p0.f(getUserConfig().e());
        ng6 h = getLocationController().h(this.m0);
        if (vf6Var != null && h != null && vf6Var.b.id == h.b) {
            an5 an5Var = new an5(location.getLatitude(), location.getLongitude());
            vf6Var.e.b(an5Var);
            l35 l35Var = vf6Var.f;
            if (l35Var != null) {
                l35Var.b(an5Var);
            }
            if (this.q0 == vf6Var.a) {
                this.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vf6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            an5 an5Var2 = new an5(location.getLatitude(), location.getLongitude());
            qf6 qf6Var = this.Q;
            if (qf6Var != null) {
                qf6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(an5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(an5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        u19 u19Var = this.O;
        if (u19Var != null) {
            u19Var.c(true);
        }
        jl4 jl4Var = this.L;
        if (jl4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            zi2 zi2Var = (zi2) jl4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            zi2Var.getClass();
            try {
                ywe yweVar = (ywe) zi2Var.a;
                Parcel R = yweVar.R();
                crd.b(R, latLng);
                yweVar.V(R, 3);
            } catch (RemoteException e) {
                u5d.k(e);
                return;
            }
        }
        tq2 tq2Var = this.C0;
        if (tq2Var != null) {
            tq2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        ul0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(izd.l(getResourceProvider()));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        view.setBackground(c);
        g4f.a(view);
    }

    public final void G0(z77 z77Var) {
        this.J0 = z77Var;
        this.m0 = z77.B0(z77Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(vf6 vf6Var) {
        if (vf6Var.h == null) {
            TLRPC.User user = vf6Var.c;
            TLRPC.Chat chat = vf6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            bc0 bc0Var = new bc0((atb) null);
            if (user != null) {
                bc0Var.q(user);
            } else {
                bc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new c54(this, vf6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, bc0Var, null);
            vf6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = gl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = og6.e(this.z0);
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
        u19 u19Var = this.O;
        if (u19Var != null) {
            u19Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(q53.h).setDuration(420L).withEndAction(new cgc((byte) 24, this, z)).start();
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
                tq2Var = new tq2(new if6(this, (byte) 3));
                this.C0 = tq2Var;
            } catch (Exception e) {
                zd4.g(e, true);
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
            zd4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            qm5 onCreateLocationRequest = ((un3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((i35) onCreateLocationRequest).c();
            ((i35) this.F0).b();
            ((i35) this.F0).a();
            this.G0 = new if6(this, (byte) 2);
        }
        try {
            ((un3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void M0() {
        tq2 tq2Var = this.C0;
        if (tq2Var == null || !tq2Var.f) {
            return;
        }
        tq2Var.f = false;
        tq2Var.x = false;
        try {
            tq2Var.b.unregisterListener(tq2Var);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        zc9 L = this.R.L(0);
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
            xm5 xm5Var = this.H;
            if (i2 <= 0) {
                if (((rt) ((dn2) xm5Var).b).getVisibility() == 0) {
                    ((rt) ((dn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((rt) ((dn2) xm5Var).b).getVisibility() == 4) {
                ((rt) ((dn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((rt) ((dn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((rw6.y(53.0f, i2 - this.h0, gl.M(46.0f) + pg0.h(this.mSystemInsets.b)) - gl.M(7.0f)) / gl.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - gl.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((rt) ((dn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            m35 m35Var = this.F;
            if (m35Var != null) {
                m35Var.n(gl.M(70.0f), 0, gl.M(70.0f), o0());
            }
            ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        ub9 ub9Var = this.S;
        if (!z) {
            ub9Var.setEmptyView(this.e);
            return;
        }
        ub9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        xm5 xm5Var;
        b6 b6Var;
        pn6 pn6Var = this.e0;
        if (pn6Var == null || (xm5Var = this.H) == null) {
            return;
        }
        rt rtVar = (rt) ((dn2) xm5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && rtVar.getParent() != null && rtVar.getVisibility() == 0;
        if (pn6Var.g != z) {
            pn6Var.g = z;
            if (z) {
                pn6Var.c();
            } else {
                pn6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        tq2 tq2Var = this.C0;
        boolean z2 = tq2Var != null && tq2Var.H;
        try {
            l35 l35Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (l35Var == null) {
                li4 li4Var = (li4) ((r9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((jo6) li4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                jo6 jo6Var = (jo6) li4Var.b;
                jo6Var.r = true;
                jo6Var.e = 0.5f;
                jo6Var.f = 0.5f;
                jo6Var.d = xyd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(li4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                io6 io6Var = l35Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                io6Var.getClass();
                try {
                    zrf zrfVar = (zrf) io6Var.a;
                    Parcel R = zrfVar.R();
                    crd.b(R, latLng);
                    zrfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new cr2(e);
                }
            }
            l35 l35Var2 = this.D0;
            if (l35Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    l35Var2.a.a(xyd.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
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
            TLRPC.Message message = ((vf6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.n5));
        hashSet.add(Integer.valueOf(etb.a7));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.Ji));
        hashSet.add(Integer.valueOf(etb.fj));
        hashSet.add(Integer.valueOf(etb.ij));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.xj));
    }

    public final vf6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = z77.B1(message.from_id);
        fl6 fl6Var = this.p0;
        vf6 vf6Var = (vf6) fl6Var.f(B1);
        if (vf6Var == null) {
            vf6Var = new vf6();
            vf6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                vf6Var.c = getMessagesController().X1(Long.valueOf(vf6Var.b.from_id.user_id));
                vf6Var.a = vf6Var.b.from_id.user_id;
            } else {
                long B0 = z77.B0(message);
                if (bh3.D(B0)) {
                    vf6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    vf6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                vf6Var.a = B0;
            }
            H0(vf6Var);
            try {
                li4 li4Var = (li4) ((r9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                jo6 jo6Var = (jo6) li4Var.b;
                jo6 jo6Var2 = (jo6) li4Var.b;
                jo6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(vf6Var);
                if (i0 != null) {
                    jo6Var2.d = xyd.a(i0);
                    jo6Var2.e = 0.5f;
                    jo6Var2.f = 0.8010882f;
                    vf6Var.e = this.F.a(li4Var);
                    if (!rgc.D(vf6Var.c)) {
                        li4 li4Var2 = (li4) ((r9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((jo6) li4Var2.b).a = new LatLng(d, d2);
                        jo6 jo6Var3 = (jo6) li4Var2.b;
                        jo6Var3.r = true;
                        jo6Var3.e = 0.5f;
                        jo6Var3.f = 0.5f;
                        l35 a = this.F.a(li4Var2);
                        vf6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            vf6Var.f.a.a(xyd.b(R.drawable.map_pin_cone2));
                            vf6Var.g = true;
                        } else {
                            a.c(0.0f);
                            vf6Var.f.a.a(xyd.b(R.drawable.map_pin_circle));
                            vf6Var.g = false;
                        }
                    }
                    this.o0.add(vf6Var);
                    fl6Var.k(vf6Var.a, vf6Var);
                    ng6 h = getLocationController().h(this.m0);
                    if (vf6Var.a == getUserConfig().e() && h != null && vf6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        io6 io6Var = vf6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        io6Var.getClass();
                        try {
                            zrf zrfVar = (zrf) io6Var.a;
                            Parcel R = zrfVar.R();
                            crd.b(R, latLng);
                            zrfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new cr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        } else {
            vf6Var.b = message;
            io6 io6Var2 = vf6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            io6Var2.getClass();
            try {
                zrf zrfVar2 = (zrf) io6Var2.a;
                Parcel R2 = zrfVar2.R();
                crd.b(R2, latLng2);
                zrfVar2.V(R2, 3);
                if (this.q0 == vf6Var.a) {
                    this.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vf6Var.e.a()));
                }
            } catch (RemoteException e3) {
                u5d.k(e3);
                return null;
            }
        }
        u19 u19Var = this.O;
        if (u19Var != null) {
            u19Var.c(true);
        }
        R0();
        return vf6Var;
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
        z77 z77Var;
        z77 z77Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        qf6 qf6Var = this.Q;
        if (qf6Var != null) {
            qf6Var.F();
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
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new of6(this));
        rqa F = this.simpleActionBar.F();
        sqa a = F.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, ue6.M0(2131748433, null));
        this.d.e(3, R.drawable.msg_satellite, ue6.M0(2131745663, null));
        this.d.e(4, R.drawable.msg_hybrid, ue6.M0(2131749021, null));
        this.d.setContentDescription(ue6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(ue6.M0(2131752177, null));
        } else {
            z77 z77Var3 = this.J0;
            if (z77Var3 == null) {
                this.simpleActionBar.setTitle(ue6.M0(2131745171, null));
                if (b5 != 4) {
                    sqa a2 = F.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new b20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(ue6.M0(2131745551, null));
                    this.r.setContentDescription(ue6.M0(2131745551, null));
                }
            } else if (z77Var3.C3()) {
                this.simpleActionBar.setTitle(ue6.M0(2131753951, null));
                sqa a3 = F.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, ue6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(ue6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(ue6.M0(2131745119, null));
                    }
                }
                if (b5 != 3) {
                    sqa a4 = F.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, ue6.M0(2131747510, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, ue6.M0(2131745327, null));
                    }
                    this.W.setContentDescription(ue6.M0(2131754834, null));
                }
            }
        }
        FrameLayout yf6Var = new yf6(this, context);
        this.fragmentView = yf6Var;
        int i2 = etb.h5;
        cub.h(i2, getResourceProvider(), yf6Var);
        this.h0 = gl.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new mb1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, vxe.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = vxe.e(-1, -2, 83);
        e.bottomMargin = gl.M(1.0f) + gl.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            cub.X(textView, etb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(gl.o());
            textView.setGravity(17);
            textView.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
            this.simpleActionBar.addView(textView, vxe.e(-2, 58, 1));
            textView.setText(ue6.M0(2131747509, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ef6
                public final /* synthetic */ ag6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m35 m35Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    ag6 ag6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            ag6Var.q0 = -1L;
                            ag6Var.K0 = true;
                            if (ag6Var.m0()) {
                                ag6Var.r0 = true;
                                ag6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (ag6Var.getParentActivity() != null && ag6Var.z0 != null && ag6Var.g0() && ag6Var.F != null) {
                                kj5 kj5Var = ag6Var.s;
                                if (kj5Var != null) {
                                    kj5Var.f(true);
                                }
                                fg7.e1().edit().putInt("proximityhint", 3).commit();
                                ng6 h = ag6Var.getLocationController().h(ag6Var.m0);
                                if (ag6Var.y) {
                                    ag6Var.x[0].d(1, true);
                                }
                                byte b10 = 10;
                                if (h != null && h.f > 0) {
                                    ag6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    jl4 jl4Var = ag6Var.L;
                                    if (jl4Var != null) {
                                        jl4Var.z();
                                        ag6Var.L = null;
                                    }
                                    ag6Var.y = true;
                                    ag6Var.r0().k(0L, 25, 0, null, new jf6(ag6Var, b8), new c96(ag6Var, h, b10));
                                    break;
                                } else {
                                    jl4 jl4Var2 = ag6Var.L;
                                    byte b11 = 6;
                                    if (jl4Var2 == null) {
                                        ag6Var.h0(500);
                                    } else {
                                        zi2 zi2Var = (zi2) jl4Var2.b;
                                        zi2Var.getClass();
                                        try {
                                            ywe yweVar = (ywe) zi2Var.a;
                                            Parcel Q = yweVar.Q(yweVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            ag6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            u5d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = bh3.D(ag6Var.m0) ? ag6Var.getMessagesController().X1(Long.valueOf(ag6Var.m0)) : null;
                                    Activity parentActivity = ag6Var.getParentActivity();
                                    if6 if6Var = new if6(ag6Var, b11);
                                    c54 c54Var = new c54(ag6Var, X1, (byte) 20);
                                    jf6 jf6Var = new jf6(ag6Var, b7);
                                    u19 u19Var = new u19(parentActivity);
                                    u19Var.a = null;
                                    u19Var.d = -1;
                                    u19Var.e = false;
                                    u19Var.f = false;
                                    u19Var.h = null;
                                    u19Var.n = new Rect();
                                    u19Var.x = true;
                                    u19Var.G = q53.h;
                                    u19Var.setWillNotDraw(false);
                                    u19Var.R = jf6Var;
                                    u19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    cub.x(u19Var, mutate, etb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    u19Var.y = i3;
                                    q19 q19Var = new q19(u19Var.getContext());
                                    u19Var.w = q19Var;
                                    q19Var.setBackgroundDrawable(mutate);
                                    q19Var.setPadding(i3, (gl.M(8.0f) + rect.top) - 1, i3, 0);
                                    q19Var.setVisibility(4);
                                    u19Var.addView(q19Var, 0, vxe.e(-1, -2, 80));
                                    ue6.l();
                                    u19Var.P = ue6.g0.booleanValue();
                                    u19Var.N = X1;
                                    u19Var.J = if6Var;
                                    pu7 pu7Var = new pu7(parentActivity, null);
                                    u19Var.H = pu7Var;
                                    pu7Var.setTextOffset(gl.M(10.0f));
                                    pu7Var.setItemCount(5);
                                    pu7 pu7Var2 = new pu7(parentActivity, null);
                                    u19Var.I = pu7Var2;
                                    pu7Var2.setItemCount(5);
                                    pu7Var2.setTextOffset(-gl.M(10.0f));
                                    r19 r19Var = new r19(u19Var, parentActivity);
                                    u19Var.Q = r19Var;
                                    r19Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    r19Var.addView(frameLayout2, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(ue6.M0(2131748499, null));
                                    nf4.x(textView2, etb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new q02((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    r19Var.addView(linearLayout, vxe.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    u19Var.L = textView3;
                                    s19 s19Var = new s19(parentActivity);
                                    u19Var.K = s19Var;
                                    linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
                                    pu7Var.setFormatter(new p19(u19Var, (byte) 0));
                                    pu7Var.setMinValue(0);
                                    pu7Var.setMaxValue(10);
                                    pu7Var.setWrapSelectorWheel(false);
                                    pu7Var.setTextOffset(gl.M(20.0f));
                                    p19 p19Var = new p19(u19Var, (byte) 1);
                                    pu7Var.setOnValueChangedListener(p19Var);
                                    pu7Var2.setMinValue(0);
                                    pu7Var2.setMaxValue(10);
                                    pu7Var2.setWrapSelectorWheel(false);
                                    pu7Var2.setTextOffset(-gl.M(20.0f));
                                    linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                    pu7Var2.setFormatter(new p19(u19Var, (byte) 2));
                                    pu7Var2.setOnValueChangedListener(p19Var);
                                    pu7Var.setValue(0);
                                    pu7Var2.setValue(6);
                                    r19Var.addView(frameLayout3, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                    s19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                    s19Var.setGravity(17);
                                    cub.X(s19Var, etb.Ji, null);
                                    s19Var.setTextSize(1, 14.0f);
                                    s19Var.setMaxLines(2);
                                    s19Var.setTypeface(gl.o());
                                    s19Var.setBackgroundDrawable(wsb.f(etb.Fi, 4.0f));
                                    frameLayout3.addView(s19Var, vxe.c(48.0f, -1));
                                    s19Var.setOnClickListener(new wy5(u19Var, c54Var, (byte) 29));
                                    textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    cub.X(textView3, etb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, vxe.c(48.0f, -1));
                                    q19Var.addView(r19Var, vxe.e(-1, -2, 51));
                                    ag6Var.O = u19Var;
                                    ((FrameLayout) ag6Var.fragmentView).addView(u19Var, vxe.c(-1.0f, -1));
                                    u19 u19Var2 = ag6Var.O;
                                    u19Var2.r = false;
                                    AnimatorSet animatorSet = u19Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        u19Var2.s = null;
                                    }
                                    q19 q19Var2 = u19Var2.w;
                                    Point point = gl.q;
                                    q19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (u19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!u19Var2.r) {
                                        q19Var2.setVisibility(0);
                                        if (u19Var2.x) {
                                            u19Var2.setLayerType(2, null);
                                        }
                                        q19Var2.setTranslationY(q19Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        u19Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(q19Var2, (Property<q19, Float>) View.TRANSLATION_Y, 0.0f));
                                        u19Var2.s.setDuration(400L);
                                        u19Var2.s.setStartDelay(20L);
                                        u19Var2.s.setInterpolator(u19Var2.G);
                                        u19Var2.s.addListener(new t19(u19Var2, b9));
                                        or7.e().k(99, 512);
                                        u19Var2.s.start();
                                    }
                                    u19Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                ag6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                zd4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = ag6Var.N0;
                            Activity parentActivity2 = ag6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (ag6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ag6Var.getParentActivity());
                                    int i4 = etb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, ag6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, ag6Var.getResourceProvider());
                                    SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747018, null));
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.U = T2;
                                    alertDialog$Builder.g(ue6.M0(2131747014, null), new if6(ag6Var, b7));
                                    alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                    ag6Var.showDialog(hdVar);
                                    break;
                                }
                            } else if (ag6Var.g0() || b12 == 3) {
                                if ((ag6Var.J0 != null && b12 != 3) || ag6Var.H0 != null) {
                                    if (ag6Var.z0 != null && (m35Var = ag6Var.F) != null) {
                                        m35Var.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude()), ag6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (ag6Var.z0 != null && ag6Var.F != null) {
                                    ImageView imageView = ag6Var.a;
                                    int i5 = etb.mj;
                                    cub.s(imageView, i5, ag6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    ag6Var.a.setTag(Integer.valueOf(i5));
                                    ag6Var.Q.L(null);
                                    ag6Var.K0 = false;
                                    ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        era titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            ul0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(izd.l(getResourceProvider()));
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
        F0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i3 = etb.mj;
        atb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(ue6.M0(2131754826, null));
        this.Y.addView(this.a, vxe.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: ef6
            public final /* synthetic */ ag6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m35 m35Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                ag6 ag6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        ag6Var.q0 = -1L;
                        ag6Var.K0 = true;
                        if (ag6Var.m0()) {
                            ag6Var.r0 = true;
                            ag6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (ag6Var.getParentActivity() != null && ag6Var.z0 != null && ag6Var.g0() && ag6Var.F != null) {
                            kj5 kj5Var = ag6Var.s;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            fg7.e1().edit().putInt("proximityhint", 3).commit();
                            ng6 h = ag6Var.getLocationController().h(ag6Var.m0);
                            if (ag6Var.y) {
                                ag6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                ag6Var.c.setImageResource(R.drawable.msg_location_alert);
                                jl4 jl4Var = ag6Var.L;
                                if (jl4Var != null) {
                                    jl4Var.z();
                                    ag6Var.L = null;
                                }
                                ag6Var.y = true;
                                ag6Var.r0().k(0L, 25, 0, null, new jf6(ag6Var, b8), new c96(ag6Var, h, b10));
                                break;
                            } else {
                                jl4 jl4Var2 = ag6Var.L;
                                byte b11 = 6;
                                if (jl4Var2 == null) {
                                    ag6Var.h0(500);
                                } else {
                                    zi2 zi2Var = (zi2) jl4Var2.b;
                                    zi2Var.getClass();
                                    try {
                                        ywe yweVar = (ywe) zi2Var.a;
                                        Parcel Q = yweVar.Q(yweVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        ag6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        u5d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = bh3.D(ag6Var.m0) ? ag6Var.getMessagesController().X1(Long.valueOf(ag6Var.m0)) : null;
                                Activity parentActivity = ag6Var.getParentActivity();
                                if6 if6Var = new if6(ag6Var, b11);
                                c54 c54Var = new c54(ag6Var, X1, (byte) 20);
                                jf6 jf6Var = new jf6(ag6Var, b7);
                                u19 u19Var = new u19(parentActivity);
                                u19Var.a = null;
                                u19Var.d = -1;
                                u19Var.e = false;
                                u19Var.f = false;
                                u19Var.h = null;
                                u19Var.n = new Rect();
                                u19Var.x = true;
                                u19Var.G = q53.h;
                                u19Var.setWillNotDraw(false);
                                u19Var.R = jf6Var;
                                u19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                cub.x(u19Var, mutate, etb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                u19Var.y = i32;
                                q19 q19Var = new q19(u19Var.getContext());
                                u19Var.w = q19Var;
                                q19Var.setBackgroundDrawable(mutate);
                                q19Var.setPadding(i32, (gl.M(8.0f) + rect.top) - 1, i32, 0);
                                q19Var.setVisibility(4);
                                u19Var.addView(q19Var, 0, vxe.e(-1, -2, 80));
                                ue6.l();
                                u19Var.P = ue6.g0.booleanValue();
                                u19Var.N = X1;
                                u19Var.J = if6Var;
                                pu7 pu7Var = new pu7(parentActivity, null);
                                u19Var.H = pu7Var;
                                pu7Var.setTextOffset(gl.M(10.0f));
                                pu7Var.setItemCount(5);
                                pu7 pu7Var2 = new pu7(parentActivity, null);
                                u19Var.I = pu7Var2;
                                pu7Var2.setItemCount(5);
                                pu7Var2.setTextOffset(-gl.M(10.0f));
                                r19 r19Var = new r19(u19Var, parentActivity);
                                u19Var.Q = r19Var;
                                r19Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                r19Var.addView(frameLayout2, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(ue6.M0(2131748499, null));
                                nf4.x(textView2, etb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new q02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                r19Var.addView(linearLayout, vxe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                u19Var.L = textView3;
                                s19 s19Var = new s19(parentActivity);
                                u19Var.K = s19Var;
                                linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
                                pu7Var.setFormatter(new p19(u19Var, (byte) 0));
                                pu7Var.setMinValue(0);
                                pu7Var.setMaxValue(10);
                                pu7Var.setWrapSelectorWheel(false);
                                pu7Var.setTextOffset(gl.M(20.0f));
                                p19 p19Var = new p19(u19Var, (byte) 1);
                                pu7Var.setOnValueChangedListener(p19Var);
                                pu7Var2.setMinValue(0);
                                pu7Var2.setMaxValue(10);
                                pu7Var2.setWrapSelectorWheel(false);
                                pu7Var2.setTextOffset(-gl.M(20.0f));
                                linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                pu7Var2.setFormatter(new p19(u19Var, (byte) 2));
                                pu7Var2.setOnValueChangedListener(p19Var);
                                pu7Var.setValue(0);
                                pu7Var2.setValue(6);
                                r19Var.addView(frameLayout3, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                s19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                s19Var.setGravity(17);
                                cub.X(s19Var, etb.Ji, null);
                                s19Var.setTextSize(1, 14.0f);
                                s19Var.setMaxLines(2);
                                s19Var.setTypeface(gl.o());
                                s19Var.setBackgroundDrawable(wsb.f(etb.Fi, 4.0f));
                                frameLayout3.addView(s19Var, vxe.c(48.0f, -1));
                                s19Var.setOnClickListener(new wy5(u19Var, c54Var, (byte) 29));
                                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                textView3.setGravity(17);
                                cub.X(textView3, etb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, vxe.c(48.0f, -1));
                                q19Var.addView(r19Var, vxe.e(-1, -2, 51));
                                ag6Var.O = u19Var;
                                ((FrameLayout) ag6Var.fragmentView).addView(u19Var, vxe.c(-1.0f, -1));
                                u19 u19Var2 = ag6Var.O;
                                u19Var2.r = false;
                                AnimatorSet animatorSet = u19Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    u19Var2.s = null;
                                }
                                q19 q19Var2 = u19Var2.w;
                                Point point = gl.q;
                                q19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (u19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!u19Var2.r) {
                                    q19Var2.setVisibility(0);
                                    if (u19Var2.x) {
                                        u19Var2.setLayerType(2, null);
                                    }
                                    q19Var2.setTranslationY(q19Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    u19Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(q19Var2, (Property<q19, Float>) View.TRANSLATION_Y, 0.0f));
                                    u19Var2.s.setDuration(400L);
                                    u19Var2.s.setStartDelay(20L);
                                    u19Var2.s.setInterpolator(u19Var2.G);
                                    u19Var2.s.addListener(new t19(u19Var2, b9));
                                    or7.e().k(99, 512);
                                    u19Var2.s.start();
                                }
                                u19Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            ag6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = ag6Var.N0;
                        Activity parentActivity2 = ag6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (ag6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ag6Var.getParentActivity());
                                int i4 = etb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, ag6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, ag6Var.getResourceProvider());
                                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747018, null));
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = T2;
                                alertDialog$Builder.g(ue6.M0(2131747014, null), new if6(ag6Var, b7));
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                ag6Var.showDialog(hdVar);
                                break;
                            }
                        } else if (ag6Var.g0() || b12 == 3) {
                            if ((ag6Var.J0 != null && b12 != 3) || ag6Var.H0 != null) {
                                if (ag6Var.z0 != null && (m35Var = ag6Var.F) != null) {
                                    m35Var.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude()), ag6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (ag6Var.z0 != null && ag6Var.F != null) {
                                ImageView imageView4 = ag6Var.a;
                                int i5 = etb.mj;
                                cub.s(imageView4, i5, ag6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                ag6Var.a.setTag(Integer.valueOf(i5));
                                ag6Var.Q.L(null);
                                ag6Var.K0 = false;
                                ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude())));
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
        cub.X(this.b, etb.Fi, this.resourceProvider);
        this.b.setTypeface(gl.o());
        this.b.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.b.setText(ue6.M0(2131748487, null));
        this.Y.addView(this.b, vxe.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ef6
            public final /* synthetic */ ag6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m35 m35Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                ag6 ag6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        ag6Var.q0 = -1L;
                        ag6Var.K0 = true;
                        if (ag6Var.m0()) {
                            ag6Var.r0 = true;
                            ag6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (ag6Var.getParentActivity() != null && ag6Var.z0 != null && ag6Var.g0() && ag6Var.F != null) {
                            kj5 kj5Var = ag6Var.s;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            fg7.e1().edit().putInt("proximityhint", 3).commit();
                            ng6 h = ag6Var.getLocationController().h(ag6Var.m0);
                            if (ag6Var.y) {
                                ag6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                ag6Var.c.setImageResource(R.drawable.msg_location_alert);
                                jl4 jl4Var = ag6Var.L;
                                if (jl4Var != null) {
                                    jl4Var.z();
                                    ag6Var.L = null;
                                }
                                ag6Var.y = true;
                                ag6Var.r0().k(0L, 25, 0, null, new jf6(ag6Var, b8), new c96(ag6Var, h, b10));
                                break;
                            } else {
                                jl4 jl4Var2 = ag6Var.L;
                                byte b11 = 6;
                                if (jl4Var2 == null) {
                                    ag6Var.h0(500);
                                } else {
                                    zi2 zi2Var = (zi2) jl4Var2.b;
                                    zi2Var.getClass();
                                    try {
                                        ywe yweVar = (ywe) zi2Var.a;
                                        Parcel Q = yweVar.Q(yweVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        ag6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        u5d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = bh3.D(ag6Var.m0) ? ag6Var.getMessagesController().X1(Long.valueOf(ag6Var.m0)) : null;
                                Activity parentActivity = ag6Var.getParentActivity();
                                if6 if6Var = new if6(ag6Var, b11);
                                c54 c54Var = new c54(ag6Var, X1, (byte) 20);
                                jf6 jf6Var = new jf6(ag6Var, b7);
                                u19 u19Var = new u19(parentActivity);
                                u19Var.a = null;
                                u19Var.d = -1;
                                u19Var.e = false;
                                u19Var.f = false;
                                u19Var.h = null;
                                u19Var.n = new Rect();
                                u19Var.x = true;
                                u19Var.G = q53.h;
                                u19Var.setWillNotDraw(false);
                                u19Var.R = jf6Var;
                                u19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                cub.x(u19Var, mutate, etb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                u19Var.y = i32;
                                q19 q19Var = new q19(u19Var.getContext());
                                u19Var.w = q19Var;
                                q19Var.setBackgroundDrawable(mutate);
                                q19Var.setPadding(i32, (gl.M(8.0f) + rect.top) - 1, i32, 0);
                                q19Var.setVisibility(4);
                                u19Var.addView(q19Var, 0, vxe.e(-1, -2, 80));
                                ue6.l();
                                u19Var.P = ue6.g0.booleanValue();
                                u19Var.N = X1;
                                u19Var.J = if6Var;
                                pu7 pu7Var = new pu7(parentActivity, null);
                                u19Var.H = pu7Var;
                                pu7Var.setTextOffset(gl.M(10.0f));
                                pu7Var.setItemCount(5);
                                pu7 pu7Var2 = new pu7(parentActivity, null);
                                u19Var.I = pu7Var2;
                                pu7Var2.setItemCount(5);
                                pu7Var2.setTextOffset(-gl.M(10.0f));
                                r19 r19Var = new r19(u19Var, parentActivity);
                                u19Var.Q = r19Var;
                                r19Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                r19Var.addView(frameLayout2, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ue6.M0(2131748499, null));
                                nf4.x(textView22, etb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                r19Var.addView(linearLayout, vxe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                u19Var.L = textView3;
                                s19 s19Var = new s19(parentActivity);
                                u19Var.K = s19Var;
                                linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
                                pu7Var.setFormatter(new p19(u19Var, (byte) 0));
                                pu7Var.setMinValue(0);
                                pu7Var.setMaxValue(10);
                                pu7Var.setWrapSelectorWheel(false);
                                pu7Var.setTextOffset(gl.M(20.0f));
                                p19 p19Var = new p19(u19Var, (byte) 1);
                                pu7Var.setOnValueChangedListener(p19Var);
                                pu7Var2.setMinValue(0);
                                pu7Var2.setMaxValue(10);
                                pu7Var2.setWrapSelectorWheel(false);
                                pu7Var2.setTextOffset(-gl.M(20.0f));
                                linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                pu7Var2.setFormatter(new p19(u19Var, (byte) 2));
                                pu7Var2.setOnValueChangedListener(p19Var);
                                pu7Var.setValue(0);
                                pu7Var2.setValue(6);
                                r19Var.addView(frameLayout3, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                s19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                s19Var.setGravity(17);
                                cub.X(s19Var, etb.Ji, null);
                                s19Var.setTextSize(1, 14.0f);
                                s19Var.setMaxLines(2);
                                s19Var.setTypeface(gl.o());
                                s19Var.setBackgroundDrawable(wsb.f(etb.Fi, 4.0f));
                                frameLayout3.addView(s19Var, vxe.c(48.0f, -1));
                                s19Var.setOnClickListener(new wy5(u19Var, c54Var, (byte) 29));
                                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                textView3.setGravity(17);
                                cub.X(textView3, etb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, vxe.c(48.0f, -1));
                                q19Var.addView(r19Var, vxe.e(-1, -2, 51));
                                ag6Var.O = u19Var;
                                ((FrameLayout) ag6Var.fragmentView).addView(u19Var, vxe.c(-1.0f, -1));
                                u19 u19Var2 = ag6Var.O;
                                u19Var2.r = false;
                                AnimatorSet animatorSet = u19Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    u19Var2.s = null;
                                }
                                q19 q19Var2 = u19Var2.w;
                                Point point = gl.q;
                                q19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (u19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!u19Var2.r) {
                                    q19Var2.setVisibility(0);
                                    if (u19Var2.x) {
                                        u19Var2.setLayerType(2, null);
                                    }
                                    q19Var2.setTranslationY(q19Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    u19Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(q19Var2, (Property<q19, Float>) View.TRANSLATION_Y, 0.0f));
                                    u19Var2.s.setDuration(400L);
                                    u19Var2.s.setStartDelay(20L);
                                    u19Var2.s.setInterpolator(u19Var2.G);
                                    u19Var2.s.addListener(new t19(u19Var2, b9));
                                    or7.e().k(99, 512);
                                    u19Var2.s.start();
                                }
                                u19Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            ag6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = ag6Var.N0;
                        Activity parentActivity2 = ag6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (ag6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ag6Var.getParentActivity());
                                int i4 = etb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, ag6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, ag6Var.getResourceProvider());
                                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747018, null));
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = T2;
                                alertDialog$Builder.g(ue6.M0(2131747014, null), new if6(ag6Var, b7));
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                ag6Var.showDialog(hdVar);
                                break;
                            }
                        } else if (ag6Var.g0() || b12 == 3) {
                            if ((ag6Var.J0 != null && b12 != 3) || ag6Var.H0 != null) {
                                if (ag6Var.z0 != null && (m35Var = ag6Var.F) != null) {
                                    m35Var.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude()), ag6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (ag6Var.z0 != null && ag6Var.F != null) {
                                ImageView imageView4 = ag6Var.a;
                                int i5 = etb.mj;
                                cub.s(imageView4, i5, ag6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                ag6Var.a.setTag(Integer.valueOf(i5));
                                ag6Var.Q.L(null);
                                ag6Var.K0 = false;
                                ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude())));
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
        cub.s(this.c, etb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(ue6.M0(2131754842, null));
        this.X.addView(this.c, vxe.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: ef6
            public final /* synthetic */ ag6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m35 m35Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                ag6 ag6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        ag6Var.q0 = -1L;
                        ag6Var.K0 = true;
                        if (ag6Var.m0()) {
                            ag6Var.r0 = true;
                            ag6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (ag6Var.getParentActivity() != null && ag6Var.z0 != null && ag6Var.g0() && ag6Var.F != null) {
                            kj5 kj5Var = ag6Var.s;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                            }
                            fg7.e1().edit().putInt("proximityhint", 3).commit();
                            ng6 h = ag6Var.getLocationController().h(ag6Var.m0);
                            if (ag6Var.y) {
                                ag6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                ag6Var.c.setImageResource(R.drawable.msg_location_alert);
                                jl4 jl4Var = ag6Var.L;
                                if (jl4Var != null) {
                                    jl4Var.z();
                                    ag6Var.L = null;
                                }
                                ag6Var.y = true;
                                ag6Var.r0().k(0L, 25, 0, null, new jf6(ag6Var, b8), new c96(ag6Var, h, b10));
                                break;
                            } else {
                                jl4 jl4Var2 = ag6Var.L;
                                byte b11 = 6;
                                if (jl4Var2 == null) {
                                    ag6Var.h0(500);
                                } else {
                                    zi2 zi2Var = (zi2) jl4Var2.b;
                                    zi2Var.getClass();
                                    try {
                                        ywe yweVar = (ywe) zi2Var.a;
                                        Parcel Q = yweVar.Q(yweVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        ag6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        u5d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = bh3.D(ag6Var.m0) ? ag6Var.getMessagesController().X1(Long.valueOf(ag6Var.m0)) : null;
                                Activity parentActivity = ag6Var.getParentActivity();
                                if6 if6Var = new if6(ag6Var, b11);
                                c54 c54Var = new c54(ag6Var, X1, (byte) 20);
                                jf6 jf6Var = new jf6(ag6Var, b7);
                                u19 u19Var = new u19(parentActivity);
                                u19Var.a = null;
                                u19Var.d = -1;
                                u19Var.e = false;
                                u19Var.f = false;
                                u19Var.h = null;
                                u19Var.n = new Rect();
                                u19Var.x = true;
                                u19Var.G = q53.h;
                                u19Var.setWillNotDraw(false);
                                u19Var.R = jf6Var;
                                u19Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                cub.x(u19Var, mutate, etb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                u19Var.y = i32;
                                q19 q19Var = new q19(u19Var.getContext());
                                u19Var.w = q19Var;
                                q19Var.setBackgroundDrawable(mutate);
                                q19Var.setPadding(i32, (gl.M(8.0f) + rect.top) - 1, i32, 0);
                                q19Var.setVisibility(4);
                                u19Var.addView(q19Var, 0, vxe.e(-1, -2, 80));
                                ue6.l();
                                u19Var.P = ue6.g0.booleanValue();
                                u19Var.N = X1;
                                u19Var.J = if6Var;
                                pu7 pu7Var = new pu7(parentActivity, null);
                                u19Var.H = pu7Var;
                                pu7Var.setTextOffset(gl.M(10.0f));
                                pu7Var.setItemCount(5);
                                pu7 pu7Var2 = new pu7(parentActivity, null);
                                u19Var.I = pu7Var2;
                                pu7Var2.setItemCount(5);
                                pu7Var2.setTextOffset(-gl.M(10.0f));
                                r19 r19Var = new r19(u19Var, parentActivity);
                                u19Var.Q = r19Var;
                                r19Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                r19Var.addView(frameLayout2, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ue6.M0(2131748499, null));
                                nf4.x(textView22, etb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q02((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                r19Var.addView(linearLayout, vxe.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                u19Var.L = textView3;
                                s19 s19Var = new s19(parentActivity);
                                u19Var.K = s19Var;
                                linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
                                pu7Var.setFormatter(new p19(u19Var, (byte) 0));
                                pu7Var.setMinValue(0);
                                pu7Var.setMaxValue(10);
                                pu7Var.setWrapSelectorWheel(false);
                                pu7Var.setTextOffset(gl.M(20.0f));
                                p19 p19Var = new p19(u19Var, (byte) 1);
                                pu7Var.setOnValueChangedListener(p19Var);
                                pu7Var2.setMinValue(0);
                                pu7Var2.setMaxValue(10);
                                pu7Var2.setWrapSelectorWheel(false);
                                pu7Var2.setTextOffset(-gl.M(20.0f));
                                linearLayout.addView(pu7Var2, vxe.l(0.5f, 0, or7.s4));
                                pu7Var2.setFormatter(new p19(u19Var, (byte) 2));
                                pu7Var2.setOnValueChangedListener(p19Var);
                                pu7Var.setValue(0);
                                pu7Var2.setValue(6);
                                r19Var.addView(frameLayout3, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                                s19Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                s19Var.setGravity(17);
                                cub.X(s19Var, etb.Ji, null);
                                s19Var.setTextSize(1, 14.0f);
                                s19Var.setMaxLines(2);
                                s19Var.setTypeface(gl.o());
                                s19Var.setBackgroundDrawable(wsb.f(etb.Fi, 4.0f));
                                frameLayout3.addView(s19Var, vxe.c(48.0f, -1));
                                s19Var.setOnClickListener(new wy5(u19Var, c54Var, (byte) 29));
                                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                                textView3.setGravity(17);
                                cub.X(textView3, etb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, vxe.c(48.0f, -1));
                                q19Var.addView(r19Var, vxe.e(-1, -2, 51));
                                ag6Var.O = u19Var;
                                ((FrameLayout) ag6Var.fragmentView).addView(u19Var, vxe.c(-1.0f, -1));
                                u19 u19Var2 = ag6Var.O;
                                u19Var2.r = false;
                                AnimatorSet animatorSet = u19Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    u19Var2.s = null;
                                }
                                q19 q19Var2 = u19Var2.w;
                                Point point = gl.q;
                                q19Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (u19Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!u19Var2.r) {
                                    q19Var2.setVisibility(0);
                                    if (u19Var2.x) {
                                        u19Var2.setLayerType(2, null);
                                    }
                                    q19Var2.setTranslationY(q19Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    u19Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(q19Var2, (Property<q19, Float>) View.TRANSLATION_Y, 0.0f));
                                    u19Var2.s.setDuration(400L);
                                    u19Var2.s.setStartDelay(20L);
                                    u19Var2.s.setInterpolator(u19Var2.G);
                                    u19Var2.s.addListener(new t19(u19Var2, b9));
                                    or7.e().k(99, 512);
                                    u19Var2.s.start();
                                }
                                u19Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            ag6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = ag6Var.N0;
                        Activity parentActivity2 = ag6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (ag6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ag6Var.getParentActivity());
                                int i4 = etb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, ag6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, ag6Var.getResourceProvider());
                                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747018, null));
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.U = T2;
                                alertDialog$Builder.g(ue6.M0(2131747014, null), new if6(ag6Var, b7));
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                ag6Var.showDialog(hdVar);
                                break;
                            }
                        } else if (ag6Var.g0() || b12 == 3) {
                            if ((ag6Var.J0 != null && b12 != 3) || ag6Var.H0 != null) {
                                if (ag6Var.z0 != null && (m35Var = ag6Var.F) != null) {
                                    m35Var.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude()), ag6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (ag6Var.z0 != null && ag6Var.F != null) {
                                ImageView imageView42 = ag6Var.a;
                                int i5 = etb.mj;
                                cub.s(imageView42, i5, ag6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                ag6Var.a.setTag(Integer.valueOf(i5));
                                ag6Var.Q.L(null);
                                ag6Var.K0 = false;
                                ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new an5(ag6Var.z0.getLatitude(), ag6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = bh3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        z77 z77Var4 = this.J0;
        if (z77Var4 != null && z77Var4.C3()) {
            z77 z77Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = z77Var5.k;
            if (message2.date + z77.n1(message2).period > currentTime && (!ae2.T(M0) || M0.megagroup)) {
                ng6 h = getLocationController().h(this.m0);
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
                kj5 kj5Var = new kj5(context, 1);
                this.s = kj5Var;
                kj5Var.setLayerType(i, null);
                kj5 kj5Var2 = this.s;
                kj5Var2.d = 4000L;
                kj5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, gl.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, vxe.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, gl.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                yf6Var.addView(this.e, vxe.c(-1.0f, -1));
                this.e.setOnTouchListener(new q02((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                cub.s(this.f, etb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, vxe.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = etb.X5;
                cub.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(gl.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(ue6.M0(2131747897, null));
                TextView m = zo8.m(this.e, this.h, vxe.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                cub.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
                this.e.addView(this.n, vxe.t(-2, -2, 17, 0, 6, 0, 0));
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
                atb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                qf6 qf6Var2 = new qf6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = qf6Var2;
                euVar.setAdapter(qf6Var2);
                eu euVar2 = this.R;
                a86 a86Var = new a86(1, false);
                this.V = a86Var;
                euVar2.setLayoutManager(a86Var);
                if (this.T0 != null) {
                    this.S0 = new m85(context, this.resourceProvider);
                    tf6 tf6Var = new tf6(this, context, new xna(this), this, new sf6(this), getResourceProvider());
                    this.R0 = tf6Var;
                    cub.h(i2, getResourceProvider(), tf6Var);
                    this.R0.addView(this.S0, vxe.e(-1, 32, 55));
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
                yf6Var.addView(this.R, vxe.e(-1, -1, 51));
                z77Var = this.J0;
                if (z77Var != null && (message = z77Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    qf6 qf6Var3 = this.Q;
                    qf6Var3.I = this.J0.k.media.address;
                    qf6Var3.Q();
                }
                this.R.setOnScrollListener(new nf6(this, b3));
                ((fd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new c54(this, context, (byte) 18));
                this.R.setOnItemClickListener(new ib9(this) { // from class: hf6
                    public final /* synthetic */ ag6 b;

                    {
                        this.b = this;
                    }

                    @Override // ib9
                    public final void c(int i5, View view) {
                        z77 z77Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        ag6 ag6Var = this.b;
                        switch (b7) {
                            case 0:
                                ag6Var.q0 = -1L;
                                byte b8 = ag6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (z77Var6 = ag6Var.J0) != null && (!z77Var6.C3() || b8 == 6)) {
                                            m35 m35Var = ag6Var.F;
                                            if (m35Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                                                m35Var.b(((r9f) j2).newCameraUpdateLatLngZoom(new an5(geoPoint.lat, geoPoint._long), ag6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (ag6Var.M0 != null && ag6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = gl.c0(ag6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = gl.c0(ag6Var.A0.getLongitude());
                                                ag6Var.M0.b(tL_messageMediaGeo, ag6Var.N0, true, 0, 0L);
                                                ag6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !ag6Var.getLocationController().i(ag6Var.m0) || ag6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !ag6Var.getLocationController().i(ag6Var.m0) || ag6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = ag6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof vf6) {
                                                            vf6 vf6Var = (vf6) I;
                                                            ag6Var.q0 = vf6Var.a;
                                                            if (ag6Var.r0) {
                                                                ag6Var.r0 = false;
                                                                ag6Var.R0();
                                                            }
                                                            ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(vf6Var.e.a(), ag6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        ag6Var.M0.b((TLRPC.TL_messageMediaVenue) I, ag6Var.N0, true, 0, 0L);
                                                        ag6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!ag6Var.getLocationController().i(ag6Var.m0)) {
                                                    ag6Var.C0(false);
                                                    break;
                                                } else {
                                                    ag6Var.getLocationController().k(ag6Var.m0);
                                                    ag6Var.Q.f();
                                                    ag6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                ag6Var.C0(ag6Var.getLocationController().h(ag6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            ag6Var.getLocationController().k(ag6Var.m0);
                                            ag6Var.Q.f();
                                            ag6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        m35 m35Var2 = ag6Var.F;
                                        if (m35Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = ag6Var.H0.geo_point;
                                            m35Var2.b(((r9f) j3).newCameraUpdateLatLngZoom(new an5(geoPoint2.lat, geoPoint2._long), ag6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) ag6Var.Q.I(i5)) != null) {
                                    if (ag6Var.m0 != 0) {
                                        hd[] hdVarArr = {new hd(3, null, ag6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = ag6Var.getMessagesController().h1(-ag6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        hdVarArr[0].setOnCancelListener(new st0(ag6Var, ag6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new k95(ag6Var, hdVarArr, tL_messageMediaVenue, b10)), b9));
                                        ag6Var.showDialog(hdVarArr[0]);
                                        break;
                                    } else {
                                        ag6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        ag6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                ag6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                yf6Var.addView(this.P, yf6Var.indexOfChild(this.R), vxe.e(-1, -1, 51));
                xm5 onCreateMapView = ((r9f) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((rt) ((dn2) onCreateMapView).b).setAlpha(0.0f);
                xm5 xm5Var = this.H;
                dn2 dn2Var = (dn2) xm5Var;
                dn2Var.c = new if6(this, b2);
                dn2Var.d = new if6(this, b3);
                dn2Var.e = new jf6(this, (byte) 7);
                new Thread(new kf6(this, xm5Var, b3)).start();
                z77Var2 = this.J0;
                if (z77Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, vxe.e(62, 76, 49));
                            ne0 ne0Var = new ne0(context);
                            ne0Var.setRoundRadius(gl.M(26.0f));
                            ne0Var.g(M0, new bc0(M0));
                            frameLayout2.addView(ne0Var, vxe.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = nf4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, vxe.e(28, 48, 49));
                            this.U = k;
                        }
                        ub9 ub9Var = new ub9(context, null);
                        this.S = ub9Var;
                        byte b7 = 8;
                        ub9Var.setVisibility(8);
                        this.S.setLayoutManager(new a86(1, false));
                        m52 m52Var2 = new m52(this, context, getResourceProvider(), b == 8);
                        this.T = m52Var2;
                        m52Var2.n = new if6(this, b7);
                        yf6Var.addView(this.S, vxe.e(-1, -1, 51));
                        this.S.setOnScrollListener(new nf6(this, b2));
                        this.S.setOnItemClickListener(new ib9(this) { // from class: hf6
                            public final /* synthetic */ ag6 b;

                            {
                                this.b = this;
                            }

                            @Override // ib9
                            public final void c(int i5, View view) {
                                z77 z77Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                ag6 ag6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        ag6Var.q0 = -1L;
                                        byte b8 = ag6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (z77Var6 = ag6Var.J0) != null && (!z77Var6.C3() || b8 == 6)) {
                                                    m35 m35Var = ag6Var.F;
                                                    if (m35Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                                                        m35Var.b(((r9f) j2).newCameraUpdateLatLngZoom(new an5(geoPoint.lat, geoPoint._long), ag6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (ag6Var.M0 != null && ag6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = gl.c0(ag6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = gl.c0(ag6Var.A0.getLongitude());
                                                        ag6Var.M0.b(tL_messageMediaGeo, ag6Var.N0, true, 0, 0L);
                                                        ag6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !ag6Var.getLocationController().i(ag6Var.m0) || ag6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !ag6Var.getLocationController().i(ag6Var.m0) || ag6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = ag6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof vf6) {
                                                                    vf6 vf6Var = (vf6) I;
                                                                    ag6Var.q0 = vf6Var.a;
                                                                    if (ag6Var.r0) {
                                                                        ag6Var.r0 = false;
                                                                        ag6Var.R0();
                                                                    }
                                                                    ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(vf6Var.e.a(), ag6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                ag6Var.M0.b((TLRPC.TL_messageMediaVenue) I, ag6Var.N0, true, 0, 0L);
                                                                ag6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!ag6Var.getLocationController().i(ag6Var.m0)) {
                                                            ag6Var.C0(false);
                                                            break;
                                                        } else {
                                                            ag6Var.getLocationController().k(ag6Var.m0);
                                                            ag6Var.Q.f();
                                                            ag6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        ag6Var.C0(ag6Var.getLocationController().h(ag6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    ag6Var.getLocationController().k(ag6Var.m0);
                                                    ag6Var.Q.f();
                                                    ag6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                m35 m35Var2 = ag6Var.F;
                                                if (m35Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = ag6Var.H0.geo_point;
                                                    m35Var2.b(((r9f) j3).newCameraUpdateLatLngZoom(new an5(geoPoint2.lat, geoPoint2._long), ag6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) ag6Var.Q.I(i5)) != null) {
                                            if (ag6Var.m0 != 0) {
                                                hd[] hdVarArr = {new hd(3, null, ag6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = ag6Var.getMessagesController().h1(-ag6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                hdVarArr[0].setOnCancelListener(new st0(ag6Var, ag6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new k95(ag6Var, hdVarArr, tL_messageMediaVenue, b10)), b9));
                                                ag6Var.showDialog(hdVarArr[0]);
                                                break;
                                            } else {
                                                ag6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                ag6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ag6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        z77 z77Var6 = this.J0;
                        if (z77Var6 != null && b == 6) {
                            qf6 qf6Var4 = this.Q;
                            qf6Var4.O = z77Var6;
                            qf6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(gl.M(10.0f));
                            undoViewArr[i5].setTranslationZ(gl.M(5.0f));
                            FrameLayout.LayoutParams d = vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = gl.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = etb.lj;
                            cub.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        pg0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        yf6Var.addView(this.navigationBarFadeView, vxe.e(-1, 0, 80));
                        baseSimpleGlass.k(yf6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new xr0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        ub9 ub9Var2 = this.S;
                        if (ub9Var2 != null) {
                            this.glassEngine.b(ub9Var2);
                        }
                        if (baseSimpleGlass.g != null && wja.f()) {
                            this.e0 = new pn6(new jf6(this, (byte) 2));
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
        kj5 kj5Var3 = new kj5(context, 1);
        this.s = kj5Var3;
        kj5Var3.setLayerType(i, null);
        kj5 kj5Var22 = this.s;
        kj5Var22.d = 4000L;
        kj5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, gl.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, vxe.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, gl.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        yf6Var.addView(this.e, vxe.c(-1.0f, -1));
        this.e.setOnTouchListener(new q02((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        cub.s(this.f, etb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, vxe.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = etb.X5;
        cub.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(gl.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(ue6.M0(2131747897, null));
        TextView m2 = zo8.m(this.e, this.h, vxe.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        cub.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        this.e.addView(this.n, vxe.t(-2, -2, 17, 0, 6, 0, 0));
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
        atb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        qf6 qf6Var22 = new qf6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = qf6Var22;
        euVar3.setAdapter(qf6Var22);
        eu euVar22 = this.R;
        a86 a86Var2 = new a86(1, false);
        this.V = a86Var2;
        euVar22.setLayoutManager(a86Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        yf6Var.addView(this.R, vxe.e(-1, -1, 51));
        z77Var = this.J0;
        if (z77Var != null) {
            qf6 qf6Var32 = this.Q;
            qf6Var32.I = this.J0.k.media.address;
            qf6Var32.Q();
        }
        this.R.setOnScrollListener(new nf6(this, b3));
        ((fd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new c54(this, context, (byte) 18));
        this.R.setOnItemClickListener(new ib9(this) { // from class: hf6
            public final /* synthetic */ ag6 b;

            {
                this.b = this;
            }

            @Override // ib9
            public final void c(int i52, View view2) {
                z77 z77Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                ag6 ag6Var = this.b;
                switch (b72) {
                    case 0:
                        ag6Var.q0 = -1L;
                        byte b8 = ag6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (z77Var62 = ag6Var.J0) != null && (!z77Var62.C3() || b8 == 6)) {
                                    m35 m35Var = ag6Var.F;
                                    if (m35Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                                        m35Var.b(((r9f) j22).newCameraUpdateLatLngZoom(new an5(geoPoint.lat, geoPoint._long), ag6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (ag6Var.M0 != null && ag6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = gl.c0(ag6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = gl.c0(ag6Var.A0.getLongitude());
                                        ag6Var.M0.b(tL_messageMediaGeo, ag6Var.N0, true, 0, 0L);
                                        ag6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !ag6Var.getLocationController().i(ag6Var.m0) || ag6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !ag6Var.getLocationController().i(ag6Var.m0) || ag6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = ag6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof vf6) {
                                                    vf6 vf6Var = (vf6) I;
                                                    ag6Var.q0 = vf6Var.a;
                                                    if (ag6Var.r0) {
                                                        ag6Var.r0 = false;
                                                        ag6Var.R0();
                                                    }
                                                    ag6Var.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(vf6Var.e.a(), ag6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                ag6Var.M0.b((TLRPC.TL_messageMediaVenue) I, ag6Var.N0, true, 0, 0L);
                                                ag6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!ag6Var.getLocationController().i(ag6Var.m0)) {
                                            ag6Var.C0(false);
                                            break;
                                        } else {
                                            ag6Var.getLocationController().k(ag6Var.m0);
                                            ag6Var.Q.f();
                                            ag6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        ag6Var.C0(ag6Var.getLocationController().h(ag6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    ag6Var.getLocationController().k(ag6Var.m0);
                                    ag6Var.Q.f();
                                    ag6Var.finishFragment();
                                    break;
                                }
                            } else {
                                m35 m35Var2 = ag6Var.F;
                                if (m35Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = ag6Var.H0.geo_point;
                                    m35Var2.b(((r9f) j3).newCameraUpdateLatLngZoom(new an5(geoPoint2.lat, geoPoint2._long), ag6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) ag6Var.Q.I(i52)) != null) {
                            if (ag6Var.m0 != 0) {
                                hd[] hdVarArr = {new hd(3, null, ag6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = ag6Var.getMessagesController().h1(-ag6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                hdVarArr[0].setOnCancelListener(new st0(ag6Var, ag6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new k95(ag6Var, hdVarArr, tL_messageMediaVenue, b10)), b9));
                                ag6Var.showDialog(hdVarArr[0]);
                                break;
                            } else {
                                ag6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                ag6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        ag6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        yf6Var.addView(this.P, yf6Var.indexOfChild(this.R), vxe.e(-1, -1, 51));
        xm5 onCreateMapView2 = ((r9f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((rt) ((dn2) onCreateMapView2).b).setAlpha(0.0f);
        xm5 xm5Var2 = this.H;
        dn2 dn2Var2 = (dn2) xm5Var2;
        dn2Var2.c = new if6(this, b2);
        dn2Var2.d = new if6(this, b3);
        dn2Var2.e = new jf6(this, (byte) 7);
        new Thread(new kf6(this, xm5Var2, b3)).start();
        z77Var2 = this.J0;
        if (z77Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        kt5 kt5Var = this.mSystemInsets;
        int i = kt5Var.b;
        int i2 = kt5Var.d;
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
        ub9 ub9Var = this.S;
        if (ub9Var != null) {
            ub9Var.setClipToPadding(false);
            pg0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qf6 qf6Var;
        qf6 qf6Var2;
        if (i == or7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == or7.y4) {
            this.k0 = false;
            qf6 qf6Var3 = this.Q;
            if (qf6Var3 != null) {
                qf6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == or7.z4) {
            this.k0 = true;
            qf6 qf6Var4 = this.Q;
            if (qf6Var4 != null) {
                qf6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == or7.G4) {
            qf6 qf6Var5 = this.Q;
            if (qf6Var5 != null) {
                qf6Var5.f();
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
                z77 z77Var = (z77) arrayList.get(i3);
                boolean C3 = z77Var.C3();
                TLRPC.Message message = z77Var.k;
                if (C3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && bh3.D(z77.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    jl4 jl4Var = this.L;
                    if (jl4Var != null) {
                        jl4Var.z();
                        this.L = null;
                    }
                }
            }
            if (!z || (qf6Var2 = this.Q) == null) {
                return;
            }
            qf6Var2.N(this.o0);
            return;
        }
        if (i == or7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                z77 z77Var2 = (z77) arrayList2.get(i4);
                if (z77Var2.C3()) {
                    TLRPC.Message message2 = z77Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    vf6 vf6Var = (vf6) this.p0.f(peer != null ? z77.B1(peer) : z77.B0(message2));
                    if (vf6Var != null) {
                        ng6 h = getLocationController().h(longValue);
                        if (h == null || h.b != z77Var2.e1()) {
                            TLRPC.Message message3 = z77Var2.k;
                            vf6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            an5 an5Var = new an5(geoPoint.lat, geoPoint._long);
                            vf6Var.e.b(an5Var);
                            if (this.q0 == vf6Var.a) {
                                this.F.b(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vf6Var.e.a()));
                            }
                            l35 l35Var = vf6Var.f;
                            if (l35Var != null) {
                                l35Var.a();
                                vf6Var.f.b(an5Var);
                                int i5 = z77Var2.k.media.heading;
                                if (i5 != 0) {
                                    vf6Var.f.c(i5);
                                    if (!vf6Var.g) {
                                        vf6Var.f.a.a(xyd.b(R.drawable.map_pin_cone2));
                                        vf6Var.g = true;
                                    }
                                } else if (vf6Var.g) {
                                    vf6Var.f.c(0.0f);
                                    vf6Var.f.a.a(xyd.b(R.drawable.map_pin_circle));
                                    vf6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (qf6Var = this.Q) != null) {
                qf6Var.f();
                u19 u19Var = this.O;
                if (u19Var != null) {
                    u19Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = etb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ub9 ub9Var = this.S;
        if (ub9Var != null && ub9Var.getVisibility() == 0) {
            ub9 ub9Var2 = this.S;
            fl0.a(ub9Var2, canvas, rectF, ub9Var2, viewGroup);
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
            xm5 xm5Var = this.H;
            rt rtVar = xm5Var != null ? (rt) ((dn2) xm5Var).b : null;
            if (rtVar != null && rtVar.getParent() == this.P && rtVar.getVisibility() == 0 && rtVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && eoc.c(this.d0, this.P, rectF2)) {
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
                paint.setAlpha(or7.i3);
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

    public final void f0() {
        ul0 ul0Var = this.Z;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        eu euVar = this.R;
        if (euVar != null) {
            euVar.invalidate();
        }
        if (this.F != null) {
            int i = gl.B(getThemedColor(etb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((r9f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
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
                    int i = etb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = ue6.M0(2131749293, null);
                    alertDialog$Builder.j(ue6.M0(2131751763, null), new if6(this, (byte) 5));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
            arrayList.add(new eub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.wj));
            i++;
        }
        arrayList.add(new eub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h5));
        sqa sqaVar = this.r;
        arrayList.add(new eub(sqaVar != null ? sqaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.j5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.jj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.kj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.pj));
        arrayList.add(new eub(this.R, 393216, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.ej));
        arrayList.add(new eub(this.R, 393216, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.hj));
        arrayList.add(new eub(this.R, 393248, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.dj));
        arrayList.add(new eub(this.R, 393248, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.gj));
        arrayList.add(new eub(this.R, 196608, new Class[]{pg6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dub) null, etb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        r6f yweVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<en5> asList = Arrays.asList(new dn5(), new cn5());
        tm5 onCreateCircleOptions = ((r9f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        bj2 bj2Var = (bj2) ((eo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        bj2Var.getClass();
        bj2Var.a = latLng;
        double d = i;
        bj2 bj2Var2 = (bj2) ((eo3) onCreateCircleOptions).b;
        bj2Var2.b = d;
        if (s0()) {
            bj2Var2.d = -1771658281;
            bj2Var2.e = 476488663;
        } else {
            bj2Var2.d = -1774024971;
            bj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (en5 en5Var : asList) {
            if (en5Var instanceof dn5) {
                arrayList.add(new e73(20.0f, (byte) 1));
            } else if (en5Var instanceof cn5) {
                arrayList.add(new e73(20.0f, (byte) 0));
            }
        }
        bj2Var2.r = arrayList;
        bj2Var2.c = 2.0f;
        m35 m35Var = this.F;
        zo4 zo4Var = m35Var.a;
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            crd.b(R, bj2Var2);
            Parcel Q = lgeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = i2f.b;
            if (readStrongBinder == null) {
                yweVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                yweVar = queryLocalInterface instanceof r6f ? (r6f) queryLocalInterface : new ywe(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            zi2 zi2Var = new zi2(yweVar);
            jl4 jl4Var = new jl4(m35Var, zi2Var, z, (byte) 4);
            m35Var.c.put(zi2Var, jl4Var);
            this.L = jl4Var;
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final Bitmap i0(vf6 vf6Var) {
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
                bc0 bc0Var = new bc0((atb) null);
                TLRPC.User user = vf6Var.c;
                if (user != null) {
                    bc0Var.q(user);
                } else {
                    TLRPC.Chat chat = vf6Var.d;
                    if (chat != null) {
                        bc0Var.p(chat);
                    }
                }
                canvas.translate(gl.M(6.0f), gl.M(6.0f));
                bc0Var.setBounds(0, 0, gl.M(50.0f), gl.M(50.0f));
                bc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = vf6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : vf6Var.h.n();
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
                zd4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(getThemedColor(etb.d6)) > 0.699999988079071d;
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
        return this instanceof vu1;
    }

    public final void k0(ArrayList arrayList) {
        vm5 onCreateLatLngBoundsBuilder = this.n0 ? ((r9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((sq3) onCreateLatLngBoundsBuilder).L(new an5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && z77.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new fd5((Object) this, (byte) 14)).start();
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
                    sq3 sq3Var = (sq3) onCreateLatLngBoundsBuilder;
                    an5 a = sq3Var.J().a();
                    an5 z0 = z0(a, 100.0d, 100.0d);
                    sq3Var.L(z0(a, -100.0d, -100.0d));
                    sq3Var.L(z0);
                    k35 J = sq3Var.J();
                    if (arrayList.size() > 1) {
                        try {
                            sm5 newCameraUpdateLatLngBounds = ((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(J, gl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            zd4.g(e, true);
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
                vf6 vf6Var = (vf6) arrayList2.get(i2);
                l35 l35Var = vf6Var.e;
                if (l35Var != null && (message = vf6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(l35Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new an5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    vm5 onCreateLatLngBoundsBuilder = ((r9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        an5 an5Var = (an5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((sq3) onCreateLatLngBoundsBuilder).L(an5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = an5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = an5Var.b;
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
                                zd4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            zd4.g(e, z2);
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
                        sq3 sq3Var = (sq3) onCreateLatLngBoundsBuilder;
                        sq3Var.L(new an5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        sq3Var.L(new an5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((r9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((sq3) onCreateLatLngBoundsBuilder).J(), gl.M(60.0f)));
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
                    this.O0 = rw6.y(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = rw6.y(73.0f, measuredHeight, i);
                } else {
                    this.O0 = rw6.y(66.0f, measuredHeight, i);
                }
                tf6 tf6Var = this.R0;
                if (tf6Var != null && tf6Var.W(8) > 0) {
                    this.O0 -= gl.M(200.0f);
                }
                this.c0 = gl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = gl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((rt) ((dn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    m35 m35Var = this.F;
                    if (m35Var != null) {
                        m35Var.n(gl.M(70.0f), 0, gl.M(70.0f), o0());
                    }
                    ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -gl.M(i2));
                N0(false);
                this.R.post(new vw1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return gl.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        u19 u19Var = this.O;
        if (u19Var == null) {
            xm5 xm5Var = this.H;
            if (xm5Var == null || ((GLSurfaceView) ((dn2) xm5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            u19Var.a();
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
        getNotificationCenter().b(this, or7.s);
        or7.e().b(this, or7.y4);
        or7.e().b(this, or7.z4);
        or7.e().b(this, or7.G4);
        z77 z77Var = this.J0;
        if (z77Var != null && z77Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, or7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pn6 pn6Var = this.e0;
        if (pn6Var != null) {
            pn6Var.i = true;
            pn6Var.g = false;
            pn6Var.f();
            pn6Var.d = null;
            pn6Var.e = null;
            pn6Var.f = null;
        }
        or7.e().n(this, or7.y4);
        or7.e().n(this, or7.z4);
        or7.e().n(this, or7.G4);
        getNotificationCenter().n(this, or7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, or7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((un3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            xm5 xm5Var = this.H;
            if (xm5Var != null) {
                ((dn2) xm5Var).z();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        qf6 qf6Var = this.Q;
        if (qf6Var != null) {
            qf6Var.F();
        }
        m52 m52Var = this.T;
        if (m52Var != null) {
            m52Var.F();
        }
        jf6 jf6Var = this.Q0;
        if (jf6Var != null) {
            gl.r(jf6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            vf6 vf6Var = (vf6) arrayList.get(i);
            ImageReceiver imageReceiver = vf6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                vf6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        is9 is9Var;
        super.onLowMemory();
        xm5 xm5Var = this.H;
        if (xm5Var == null || !this.x0 || (is9Var = (is9) ((v2c) ((rt) ((dn2) xm5Var).b).b).b) == null) {
            return;
        }
        try {
            t6f t6fVar = (t6f) is9Var.c;
            t6fVar.V(t6fVar.R(), 6);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xm5 xm5Var = this.H;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).A();
            } catch (Exception e) {
                zd4.g(e, true);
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
                ((un3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        gl.z2(getParentActivity(), this.classGuid);
        xm5 xm5Var = this.H;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).B();
            } catch (Throwable th) {
                zd4.g(th, true);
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
        jf6 jf6Var = this.Q0;
        if (jf6Var != null) {
            gl.r(jf6Var);
            gl.e3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            sqa sqaVar = this.r;
            if (sqaVar == null || sqaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(etb.j5));
        } catch (Exception e2) {
            zd4.g(e2, true);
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
            b6Var.addView((rt) ((dn2) this.H).b, 0, vxe.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((rt) ((dn2) this.H).b, 0, vxe.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return gl.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(z77.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (bh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ae2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = z77.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new cw2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && etb.I.o()) || gl.B(getThemedColor(etb.d6)) < 0.721f;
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
        m35 m35Var = this.F;
        if (equals) {
            e = m35Var.e();
            f = 4.0f;
        } else {
            e = m35Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        m35 m35Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        m35Var2.b(((r9f) j).newCameraUpdateLatLngZoom(new an5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        jf6 jf6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (jf6Var = this.Q0) == null) {
            return;
        }
        gl.e3(jf6Var, 5000L);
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
        ng6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = og6.f(this.currentAccount).s;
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
            inputMedia.heading = og6.e(location);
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
            z77 z77Var = h.h;
            if (z77Var != null && (message = z77Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().s1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            or7.e().k(or7.G4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = fg7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (bh3.D(this.m0)) {
            this.s.u(ue6.a0("ProximityTooltioUser", null, 2131746326, rgc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(ue6.M0(2131746327, null));
        }
        this.s.w();
    }
}
