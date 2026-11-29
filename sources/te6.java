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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class te6 extends e implements kp7 {
    public Location A0;
    public int B0;
    public wq2 C0;
    public o25 D0;
    public boolean E;
    public boolean E0;
    public p25 F;
    public kl5 F0;
    public ml5 G;
    public be6 G0;
    public rl5 H;
    public TLRPC.TL_channelLocation H0;
    public ml5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public s67 J0;
    public float K;
    public boolean K0;
    public pk4 L;
    public boolean L0;
    public double M;
    public pe6 M0;
    public boolean N;
    public final byte N0;
    public qz8 O;
    public int O0;
    public b6 P;
    public ne6 P0;
    public je6 Q;
    public ce6 Q0;
    public fv R;
    public me6 R0;
    public u99 S;
    public h75 S0;
    public r52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public v66 V;
    public boolean V0;
    public moa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public jm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public moa d;
    public TextureView d0;
    public LinearLayout e;
    public jm6 e0;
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
    public final zj6 p0;
    public long q0;
    public moa r;
    public boolean r0;
    public ei5 s;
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
    public te6(int i) {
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
        this.p0 = new zj6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (hm.q.x - a.getCurrentActionBarHeight()) - hm.L(66.0f);
        this.V0 = true;
        this.N0 = i;
        hm.a0();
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

    public static ul5 z0(ul5 ul5Var, double d, double d2) {
        double d3 = ul5Var.a;
        return new ul5(d3 + Math.toDegrees(d / 6366198.0d), ul5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        rl5 rl5Var = this.H;
        if (rl5Var == null || (gLSurfaceView = (GLSurfaceView) ((hn2) rl5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new x56(this, gLSurfaceView, (byte) 10));
        return true;
    }

    public final void B0(oe6 oe6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (oe6Var == null || (message = oe6Var.b) == null) {
            s67 s67Var = this.J0;
            if (s67Var != null) {
                TLRPC.GeoPoint geoPoint = s67Var.k.media.geo;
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
        boolean z = f21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User Y1 = fh3.D(this.m0) ? getMessagesController().Y1(Long.valueOf(this.m0)) : null;
        showDialog(jk.B(getParentActivity(), z, Y1, new hh7() { // from class: ee6
            @Override // hh7
            public final void a(int i) {
                boolean z2 = z;
                te6.this.w0(i, Y1, z2);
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
            su suVar = (su) ((hn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(suVar, TextureView.class);
            this.d0 = textureView2;
            jm6 jm6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(suVar, SurfaceView.class) : null;
            if (jm6Var.d != surfaceView2) {
                jm6Var.d = surfaceView2;
                jm6Var.a();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof qe6)) {
                    this.d0.setSurfaceTextureListener(new qe6(this, surfaceTextureListener));
                }
            }
            P0();
        }
        TextureView textureView4 = this.d0;
        if (textureView4 == null) {
            this.e0.a();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof qe6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new qe6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        oe6 oe6Var = (oe6) this.p0.f(getUserConfig().e());
        gf6 h = getLocationController().h(this.m0);
        if (oe6Var != null && h != null && oe6Var.b.id == h.b) {
            ul5 ul5Var = new ul5(location.getLatitude(), location.getLongitude());
            oe6Var.e.b(ul5Var);
            o25 o25Var = oe6Var.f;
            if (o25Var != null) {
                o25Var.b(ul5Var);
            }
            if (this.q0 == oe6Var.a) {
                this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(oe6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            ul5 ul5Var2 = new ul5(location.getLatitude(), location.getLongitude());
            je6 je6Var = this.Q;
            if (je6Var != null) {
                je6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ul5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ul5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        qz8 qz8Var = this.O;
        if (qz8Var != null) {
            qz8Var.c(true);
        }
        pk4 pk4Var = this.L;
        if (pk4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            ej2 ej2Var = (ej2) pk4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            ej2Var.getClass();
            try {
                oue oueVar = (oue) ej2Var.a;
                Parcel R = oueVar.R();
                sod.b(R, latLng);
                oueVar.V(R, 3);
            } catch (RemoteException e) {
                w3d.k(e);
                return;
            }
        }
        wq2 wq2Var = this.C0;
        if (wq2Var != null) {
            wq2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        jm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(swd.l(getResourceProvider()));
        c.s(hm.L(23.0f));
        c.r(hm.L(6.0f));
        view.setBackground(c);
        s1f.a(view);
    }

    public final void G0(s67 s67Var) {
        this.J0 = s67Var;
        this.m0 = s67.B0(s67Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(oe6 oe6Var) {
        if (oe6Var.h == null) {
            TLRPC.User user = oe6Var.c;
            TLRPC.Chat chat = oe6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            rc0 rc0Var = new rc0((wqb) null);
            if (user != null) {
                rc0Var.q(user);
            } else {
                rc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new z44(this, oe6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, rc0Var, null);
            oe6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = hm.b0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = hm.b0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = hf6.e(this.z0);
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
        qz8 qz8Var = this.O;
        if (qz8Var != null) {
            qz8Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(r53.h).setDuration(420L).withEndAction(new zdc((byte) 24, this, z)).start();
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
        wq2 wq2Var = this.C0;
        if (wq2Var == null) {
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
                wq2Var = new wq2(new be6(this, (byte) 3));
                this.C0 = wq2Var;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        wq2Var.a(this.z0);
        wq2 wq2Var2 = this.C0;
        if (wq2Var2.f) {
            return;
        }
        try {
            if (wq2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                wq2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                wq2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    wq2Var2.d = wq2Var2.b.getDefaultSensor(1);
                    wq2Var2.e = wq2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = wq2Var2.c;
            if (sensor != null) {
                wq2Var2.b.registerListener(wq2Var2, sensor, 1);
            } else {
                Sensor sensor2 = wq2Var2.d;
                if (sensor2 == null || wq2Var2.e == null) {
                    return;
                }
                wq2Var2.b.registerListener(wq2Var2, sensor2, 1);
                wq2Var2.b.registerListener(wq2Var2, wq2Var2.e, 1);
            }
            wq2Var2.f = true;
            wq2Var2.I = 0L;
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            kl5 onCreateLocationRequest = ((wn3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((l25) onCreateLocationRequest).c();
            ((l25) this.F0).b();
            ((l25) this.F0).a();
            this.G0 = new be6(this, (byte) 2);
        }
        try {
            ((wn3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void M0() {
        wq2 wq2Var = this.C0;
        if (wq2Var == null || !wq2Var.f) {
            return;
        }
        wq2Var.f = false;
        wq2Var.x = false;
        try {
            wq2Var.b.unregisterListener(wq2Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        xa9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -hm.L(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            rl5 rl5Var = this.H;
            if (i2 <= 0) {
                if (((su) ((hn2) rl5Var).b).getVisibility() == 0) {
                    ((su) ((hn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((su) ((hn2) rl5Var).b).getVisibility() == 4) {
                ((su) ((hn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((su) ((hn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ow6.x(53.0f, i2 - this.h0, hm.L(46.0f) + fh0.f(this.mSystemInsets.b)) - hm.L(7.0f)) / hm.L(48.0f));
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
                int L2 = ((i2 / 2) + (i3 - hm.L(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = L2;
                view.setTranslationY(L2);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((su) ((hn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            p25 p25Var = this.F;
            if (p25Var != null) {
                p25Var.n(hm.L(70.0f), 0, hm.L(70.0f), o0());
            }
            ((su) ((hn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        u99 u99Var = this.S;
        if (!z) {
            u99Var.setEmptyView(this.e);
            return;
        }
        u99Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        rl5 rl5Var;
        b6 b6Var;
        jm6 jm6Var = this.e0;
        if (jm6Var == null || (rl5Var = this.H) == null) {
            return;
        }
        su suVar = (su) ((hn2) rl5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && suVar.getParent() != null && suVar.getVisibility() == 0;
        if (jm6Var.g != z) {
            jm6Var.g = z;
            if (z) {
                jm6Var.a();
            } else {
                jm6Var.d();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        wq2 wq2Var = this.C0;
        boolean z2 = wq2Var != null && wq2Var.H;
        try {
            o25 o25Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (o25Var == null) {
                tk3 tk3Var = (tk3) ((i7f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((dn6) tk3Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                dn6 dn6Var = (dn6) tk3Var.b;
                dn6Var.r = true;
                dn6Var.e = 0.5f;
                dn6Var.f = 0.5f;
                dn6Var.d = gwd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(tk3Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                cn6 cn6Var = o25Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                cn6Var.getClass();
                try {
                    qpf qpfVar = (qpf) cn6Var.a;
                    Parcel R = qpfVar.R();
                    sod.b(R, latLng);
                    qpfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new fr2(e);
                }
            }
            o25 o25Var2 = this.D0;
            if (o25Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    o25Var2.a.a(gwd.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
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
            TLRPC.Message message = ((oe6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.n5));
        hashSet.add(Integer.valueOf(brb.a7));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.Ji));
        hashSet.add(Integer.valueOf(brb.fj));
        hashSet.add(Integer.valueOf(brb.ij));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.xj));
    }

    public final oe6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = s67.B1(message.from_id);
        zj6 zj6Var = this.p0;
        oe6 oe6Var = (oe6) zj6Var.f(B1);
        if (oe6Var == null) {
            oe6Var = new oe6();
            oe6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                oe6Var.c = getMessagesController().Y1(Long.valueOf(oe6Var.b.from_id.user_id));
                oe6Var.a = oe6Var.b.from_id.user_id;
            } else {
                long B0 = s67.B0(message);
                if (fh3.D(B0)) {
                    oe6Var.c = getMessagesController().Y1(Long.valueOf(B0));
                } else {
                    oe6Var.d = getMessagesController().N0(Long.valueOf(-B0));
                }
                oe6Var.a = B0;
            }
            H0(oe6Var);
            try {
                tk3 tk3Var = (tk3) ((i7f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                dn6 dn6Var = (dn6) tk3Var.b;
                dn6 dn6Var2 = (dn6) tk3Var.b;
                dn6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(oe6Var);
                if (i0 != null) {
                    dn6Var2.d = gwd.a(i0);
                    dn6Var2.e = 0.5f;
                    dn6Var2.f = 0.8010882f;
                    oe6Var.e = this.F.a(tk3Var);
                    if (!nec.D(oe6Var.c)) {
                        tk3 tk3Var2 = (tk3) ((i7f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((dn6) tk3Var2.b).a = new LatLng(d, d2);
                        dn6 dn6Var3 = (dn6) tk3Var2.b;
                        dn6Var3.r = true;
                        dn6Var3.e = 0.5f;
                        dn6Var3.f = 0.5f;
                        o25 a = this.F.a(tk3Var2);
                        oe6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            oe6Var.f.a.a(gwd.b(R.drawable.map_pin_cone2));
                            oe6Var.g = true;
                        } else {
                            a.c(0.0f);
                            oe6Var.f.a.a(gwd.b(R.drawable.map_pin_circle));
                            oe6Var.g = false;
                        }
                    }
                    this.o0.add(oe6Var);
                    zj6Var.k(oe6Var.a, oe6Var);
                    gf6 h = getLocationController().h(this.m0);
                    if (oe6Var.a == getUserConfig().e() && h != null && oe6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        cn6 cn6Var = oe6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        cn6Var.getClass();
                        try {
                            qpf qpfVar = (qpf) cn6Var.a;
                            Parcel R = qpfVar.R();
                            sod.b(R, latLng);
                            qpfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new fr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        } else {
            oe6Var.b = message;
            cn6 cn6Var2 = oe6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            cn6Var2.getClass();
            try {
                qpf qpfVar2 = (qpf) cn6Var2.a;
                Parcel R2 = qpfVar2.R();
                sod.b(R2, latLng2);
                qpfVar2.V(R2, 3);
                if (this.q0 == oe6Var.a) {
                    this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(oe6Var.e.a()));
                }
            } catch (RemoteException e3) {
                w3d.k(e3);
                return null;
            }
        }
        qz8 qz8Var = this.O;
        if (qz8Var != null) {
            qz8Var.c(true);
        }
        R0();
        return oe6Var;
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
        s67 s67Var;
        s67 s67Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        je6 je6Var = this.Q;
        if (je6Var != null) {
            je6Var.F();
        }
        r52 r52Var = this.T;
        if (r52Var != null) {
            r52Var.F();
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
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new he6(this));
        loa v = this.simpleActionBar.v();
        moa a = v.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, nd6.M0(2131748412, null));
        this.d.e(3, R.drawable.msg_satellite, nd6.M0(2131745644, null));
        this.d.e(4, R.drawable.msg_hybrid, nd6.M0(2131748997, null));
        this.d.setContentDescription(nd6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(nd6.M0(2131752153, null));
        } else {
            s67 s67Var3 = this.J0;
            if (s67Var3 == null) {
                this.simpleActionBar.setTitle(nd6.M0(2131745152, null));
                if (b5 != 4) {
                    moa a2 = v.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.C0 = new q20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(nd6.M0(2131745532, null));
                    this.r.setContentDescription(nd6.M0(2131745532, null));
                }
            } else if (s67Var3.C3()) {
                this.simpleActionBar.setTitle(nd6.M0(2131753927, null));
                moa a3 = v.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, nd6.M0(2131750402, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(nd6.M0(2131752153, null));
                    } else {
                        this.simpleActionBar.setTitle(nd6.M0(2131745100, null));
                    }
                }
                if (b5 != 3) {
                    moa a4 = v.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, nd6.M0(2131747491, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, nd6.M0(2131745308, null));
                    }
                    this.W.setContentDescription(nd6.M0(2131754834, null));
                }
            }
        }
        FrameLayout re6Var = new re6(this, context);
        this.fragmentView = re6Var;
        int i2 = brb.h5;
        asb.h(i2, getResourceProvider(), re6Var);
        this.h0 = hm.L((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new ac1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, dve.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = dve.e(-1, -2, 83);
        e.bottomMargin = hm.L(1.0f) + hm.L(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            asb.X(textView, brb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(hm.o());
            textView.setGravity(17);
            textView.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
            this.simpleActionBar.addView(textView, dve.e(-2, 58, 1));
            textView.setText(nd6.M0(2131747490, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
                public final /* synthetic */ te6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    p25 p25Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    te6 te6Var = this.b;
                    byte b8 = 1;
                    switch (b6) {
                        case 0:
                            te6Var.q0 = -1L;
                            te6Var.K0 = true;
                            if (te6Var.m0()) {
                                te6Var.r0 = true;
                                te6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (te6Var.getParentActivity() != null && te6Var.z0 != null && te6Var.g0() && te6Var.F != null) {
                                ei5 ei5Var = te6Var.s;
                                if (ei5Var != null) {
                                    ei5Var.f(true);
                                }
                                ye7.f1().edit().putInt("proximityhint", 3).commit();
                                gf6 h = te6Var.getLocationController().h(te6Var.m0);
                                if (te6Var.y) {
                                    te6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    te6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    pk4 pk4Var = te6Var.L;
                                    if (pk4Var != null) {
                                        pk4Var.y();
                                        te6Var.L = null;
                                    }
                                    te6Var.y = true;
                                    te6Var.r0().k(0L, 25, 0, null, new ce6(te6Var, (byte) 3), new x56(te6Var, h, (byte) 11));
                                    break;
                                } else {
                                    pk4 pk4Var2 = te6Var.L;
                                    byte b9 = 6;
                                    if (pk4Var2 == null) {
                                        te6Var.h0(500);
                                    } else {
                                        ej2 ej2Var = (ej2) pk4Var2.b;
                                        ej2Var.getClass();
                                        try {
                                            oue oueVar = (oue) ej2Var.a;
                                            Parcel Q = oueVar.Q(oueVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            te6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            w3d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User Y1 = fh3.D(te6Var.m0) ? te6Var.getMessagesController().Y1(Long.valueOf(te6Var.m0)) : null;
                                    Activity parentActivity = te6Var.getParentActivity();
                                    be6 be6Var = new be6(te6Var, b9);
                                    z44 z44Var = new z44(te6Var, Y1, (byte) 20);
                                    ce6 ce6Var = new ce6(te6Var, (byte) 4);
                                    qz8 qz8Var = new qz8(parentActivity);
                                    qz8Var.a = null;
                                    qz8Var.d = -1;
                                    qz8Var.e = false;
                                    qz8Var.f = false;
                                    qz8Var.h = null;
                                    qz8Var.n = new Rect();
                                    qz8Var.x = true;
                                    qz8Var.G = r53.h;
                                    qz8Var.setWillNotDraw(false);
                                    qz8Var.R = ce6Var;
                                    qz8Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    asb.x(qz8Var, mutate, brb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    qz8Var.y = i3;
                                    mz8 mz8Var = new mz8(qz8Var.getContext());
                                    qz8Var.w = mz8Var;
                                    mz8Var.setBackgroundDrawable(mutate);
                                    mz8Var.setPadding(i3, (hm.L(8.0f) + rect.top) - 1, i3, 0);
                                    mz8Var.setVisibility(4);
                                    qz8Var.addView(mz8Var, 0, dve.e(-1, -2, 80));
                                    nd6.l();
                                    qz8Var.P = nd6.g0.booleanValue();
                                    qz8Var.N = Y1;
                                    qz8Var.J = be6Var;
                                    ns7 ns7Var = new ns7(parentActivity, null);
                                    qz8Var.H = ns7Var;
                                    ns7Var.setTextOffset(hm.L(10.0f));
                                    ns7Var.setItemCount(5);
                                    ns7 ns7Var2 = new ns7(parentActivity, null);
                                    qz8Var.I = ns7Var2;
                                    ns7Var2.setItemCount(5);
                                    ns7Var2.setTextOffset(-hm.L(10.0f));
                                    nz8 nz8Var = new nz8(qz8Var, parentActivity);
                                    qz8Var.Q = nz8Var;
                                    nz8Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    nz8Var.addView(frameLayout2, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(nd6.M0(2131748478, null));
                                    te4.w(textView2, brb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new a12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    nz8Var.addView(linearLayout, dve.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    qz8Var.L = textView3;
                                    oz8 oz8Var = new oz8(parentActivity);
                                    qz8Var.K = oz8Var;
                                    linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                                    ns7Var.setFormatter(new lz8(qz8Var, (byte) 0));
                                    ns7Var.setMinValue(0);
                                    ns7Var.setMaxValue(10);
                                    ns7Var.setWrapSelectorWheel(false);
                                    ns7Var.setTextOffset(hm.L(20.0f));
                                    lz8 lz8Var = new lz8(qz8Var, (byte) 1);
                                    ns7Var.setOnValueChangedListener(lz8Var);
                                    ns7Var2.setMinValue(0);
                                    ns7Var2.setMaxValue(10);
                                    ns7Var2.setWrapSelectorWheel(false);
                                    ns7Var2.setTextOffset(-hm.L(20.0f));
                                    linearLayout.addView(ns7Var2, dve.l(0.5f, 0, op7.s4));
                                    ns7Var2.setFormatter(new lz8(qz8Var, (byte) 2));
                                    ns7Var2.setOnValueChangedListener(lz8Var);
                                    ns7Var.setValue(0);
                                    ns7Var2.setValue(6);
                                    nz8Var.addView(frameLayout3, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                    oz8Var.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                    oz8Var.setGravity(17);
                                    asb.X(oz8Var, brb.Ji, null);
                                    oz8Var.setTextSize(1, 14.0f);
                                    oz8Var.setMaxLines(2);
                                    oz8Var.setTypeface(hm.o());
                                    oz8Var.setBackgroundDrawable(sqb.f(brb.Fi, 4.0f));
                                    frameLayout3.addView(oz8Var, dve.c(48.0f, -1));
                                    oz8Var.setOnClickListener(new qx5(qz8Var, z44Var, (byte) 28));
                                    textView3.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                    textView3.setGravity(17);
                                    asb.X(textView3, brb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, dve.c(48.0f, -1));
                                    mz8Var.addView(nz8Var, dve.e(-1, -2, 51));
                                    te6Var.O = qz8Var;
                                    ((FrameLayout) te6Var.fragmentView).addView(qz8Var, dve.c(-1.0f, -1));
                                    qz8 qz8Var2 = te6Var.O;
                                    qz8Var2.r = false;
                                    AnimatorSet animatorSet = qz8Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        qz8Var2.s = null;
                                    }
                                    mz8 mz8Var2 = qz8Var2.w;
                                    Point point = hm.q;
                                    mz8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qz8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!qz8Var2.r) {
                                        mz8Var2.setVisibility(0);
                                        if (qz8Var2.x) {
                                            qz8Var2.setLayerType(2, null);
                                        }
                                        mz8Var2.setTranslationY(mz8Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qz8Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mz8Var2, (Property<mz8, Float>) View.TRANSLATION_Y, 0.0f));
                                        qz8Var2.s.setDuration(400L);
                                        qz8Var2.s.setStartDelay(20L);
                                        qz8Var2.s.setInterpolator(qz8Var2.G);
                                        qz8Var2.s.addListener(new pz8(qz8Var2, b8));
                                        op7.e().k(99, 512);
                                        qz8Var2.s.start();
                                    }
                                    qz8Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                te6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                                return;
                            }
                        default:
                            byte b10 = te6Var.N0;
                            Activity parentActivity2 = te6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (te6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te6Var.getParentActivity());
                                    int i4 = brb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, te6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, te6Var.getResourceProvider());
                                    SpannableStringBuilder S2 = hm.S2(nd6.M0(2131746999, null));
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.U = S2;
                                    alertDialog$Builder.g(nd6.M0(2131746995, null), new be6(te6Var, b7));
                                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                    te6Var.showDialog(ieVar);
                                    break;
                                }
                            } else if (te6Var.g0() || b10 == 3) {
                                if ((te6Var.J0 != null && b10 != 3) || te6Var.H0 != null) {
                                    if (te6Var.z0 != null && (p25Var = te6Var.F) != null) {
                                        p25Var.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude()), te6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (te6Var.z0 != null && te6Var.F != null) {
                                    ImageView imageView = te6Var.a;
                                    int i5 = brb.mj;
                                    asb.s(imageView, i5, te6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    te6Var.a.setTag(Integer.valueOf(i5));
                                    te6Var.Q.L(null);
                                    te6Var.K0 = false;
                                    te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        yoa titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            jm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(swd.l(getResourceProvider()));
            c.s(hm.L(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (hm.L(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(hm.L(18.0f), max, hm.L(18.0f), max);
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
        int i3 = brb.mj;
        wqb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(nd6.M0(2131754826, null));
        this.Y.addView(this.a, dve.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
            public final /* synthetic */ te6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p25 p25Var;
                byte b62 = b6;
                byte b7 = 4;
                te6 te6Var = this.b;
                byte b8 = 1;
                switch (b62) {
                    case 0:
                        te6Var.q0 = -1L;
                        te6Var.K0 = true;
                        if (te6Var.m0()) {
                            te6Var.r0 = true;
                            te6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (te6Var.getParentActivity() != null && te6Var.z0 != null && te6Var.g0() && te6Var.F != null) {
                            ei5 ei5Var = te6Var.s;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ye7.f1().edit().putInt("proximityhint", 3).commit();
                            gf6 h = te6Var.getLocationController().h(te6Var.m0);
                            if (te6Var.y) {
                                te6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                te6Var.c.setImageResource(R.drawable.msg_location_alert);
                                pk4 pk4Var = te6Var.L;
                                if (pk4Var != null) {
                                    pk4Var.y();
                                    te6Var.L = null;
                                }
                                te6Var.y = true;
                                te6Var.r0().k(0L, 25, 0, null, new ce6(te6Var, (byte) 3), new x56(te6Var, h, (byte) 11));
                                break;
                            } else {
                                pk4 pk4Var2 = te6Var.L;
                                byte b9 = 6;
                                if (pk4Var2 == null) {
                                    te6Var.h0(500);
                                } else {
                                    ej2 ej2Var = (ej2) pk4Var2.b;
                                    ej2Var.getClass();
                                    try {
                                        oue oueVar = (oue) ej2Var.a;
                                        Parcel Q = oueVar.Q(oueVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        te6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        w3d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User Y1 = fh3.D(te6Var.m0) ? te6Var.getMessagesController().Y1(Long.valueOf(te6Var.m0)) : null;
                                Activity parentActivity = te6Var.getParentActivity();
                                be6 be6Var = new be6(te6Var, b9);
                                z44 z44Var = new z44(te6Var, Y1, (byte) 20);
                                ce6 ce6Var = new ce6(te6Var, (byte) 4);
                                qz8 qz8Var = new qz8(parentActivity);
                                qz8Var.a = null;
                                qz8Var.d = -1;
                                qz8Var.e = false;
                                qz8Var.f = false;
                                qz8Var.h = null;
                                qz8Var.n = new Rect();
                                qz8Var.x = true;
                                qz8Var.G = r53.h;
                                qz8Var.setWillNotDraw(false);
                                qz8Var.R = ce6Var;
                                qz8Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                asb.x(qz8Var, mutate, brb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                qz8Var.y = i32;
                                mz8 mz8Var = new mz8(qz8Var.getContext());
                                qz8Var.w = mz8Var;
                                mz8Var.setBackgroundDrawable(mutate);
                                mz8Var.setPadding(i32, (hm.L(8.0f) + rect.top) - 1, i32, 0);
                                mz8Var.setVisibility(4);
                                qz8Var.addView(mz8Var, 0, dve.e(-1, -2, 80));
                                nd6.l();
                                qz8Var.P = nd6.g0.booleanValue();
                                qz8Var.N = Y1;
                                qz8Var.J = be6Var;
                                ns7 ns7Var = new ns7(parentActivity, null);
                                qz8Var.H = ns7Var;
                                ns7Var.setTextOffset(hm.L(10.0f));
                                ns7Var.setItemCount(5);
                                ns7 ns7Var2 = new ns7(parentActivity, null);
                                qz8Var.I = ns7Var2;
                                ns7Var2.setItemCount(5);
                                ns7Var2.setTextOffset(-hm.L(10.0f));
                                nz8 nz8Var = new nz8(qz8Var, parentActivity);
                                qz8Var.Q = nz8Var;
                                nz8Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                nz8Var.addView(frameLayout2, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(nd6.M0(2131748478, null));
                                te4.w(textView2, brb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new a12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                nz8Var.addView(linearLayout, dve.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qz8Var.L = textView3;
                                oz8 oz8Var = new oz8(parentActivity);
                                qz8Var.K = oz8Var;
                                linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                                ns7Var.setFormatter(new lz8(qz8Var, (byte) 0));
                                ns7Var.setMinValue(0);
                                ns7Var.setMaxValue(10);
                                ns7Var.setWrapSelectorWheel(false);
                                ns7Var.setTextOffset(hm.L(20.0f));
                                lz8 lz8Var = new lz8(qz8Var, (byte) 1);
                                ns7Var.setOnValueChangedListener(lz8Var);
                                ns7Var2.setMinValue(0);
                                ns7Var2.setMaxValue(10);
                                ns7Var2.setWrapSelectorWheel(false);
                                ns7Var2.setTextOffset(-hm.L(20.0f));
                                linearLayout.addView(ns7Var2, dve.l(0.5f, 0, op7.s4));
                                ns7Var2.setFormatter(new lz8(qz8Var, (byte) 2));
                                ns7Var2.setOnValueChangedListener(lz8Var);
                                ns7Var.setValue(0);
                                ns7Var2.setValue(6);
                                nz8Var.addView(frameLayout3, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                oz8Var.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                oz8Var.setGravity(17);
                                asb.X(oz8Var, brb.Ji, null);
                                oz8Var.setTextSize(1, 14.0f);
                                oz8Var.setMaxLines(2);
                                oz8Var.setTypeface(hm.o());
                                oz8Var.setBackgroundDrawable(sqb.f(brb.Fi, 4.0f));
                                frameLayout3.addView(oz8Var, dve.c(48.0f, -1));
                                oz8Var.setOnClickListener(new qx5(qz8Var, z44Var, (byte) 28));
                                textView3.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                textView3.setGravity(17);
                                asb.X(textView3, brb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, dve.c(48.0f, -1));
                                mz8Var.addView(nz8Var, dve.e(-1, -2, 51));
                                te6Var.O = qz8Var;
                                ((FrameLayout) te6Var.fragmentView).addView(qz8Var, dve.c(-1.0f, -1));
                                qz8 qz8Var2 = te6Var.O;
                                qz8Var2.r = false;
                                AnimatorSet animatorSet = qz8Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qz8Var2.s = null;
                                }
                                mz8 mz8Var2 = qz8Var2.w;
                                Point point = hm.q;
                                mz8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qz8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qz8Var2.r) {
                                    mz8Var2.setVisibility(0);
                                    if (qz8Var2.x) {
                                        qz8Var2.setLayerType(2, null);
                                    }
                                    mz8Var2.setTranslationY(mz8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qz8Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(mz8Var2, (Property<mz8, Float>) View.TRANSLATION_Y, 0.0f));
                                    qz8Var2.s.setDuration(400L);
                                    qz8Var2.s.setStartDelay(20L);
                                    qz8Var2.s.setInterpolator(qz8Var2.G);
                                    qz8Var2.s.addListener(new pz8(qz8Var2, b8));
                                    op7.e().k(99, 512);
                                    qz8Var2.s.start();
                                }
                                qz8Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            te6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = te6Var.N0;
                        Activity parentActivity2 = te6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (te6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te6Var.getParentActivity());
                                int i4 = brb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, te6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, te6Var.getResourceProvider());
                                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131746999, null));
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.U = S2;
                                alertDialog$Builder.g(nd6.M0(2131746995, null), new be6(te6Var, b7));
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                te6Var.showDialog(ieVar);
                                break;
                            }
                        } else if (te6Var.g0() || b10 == 3) {
                            if ((te6Var.J0 != null && b10 != 3) || te6Var.H0 != null) {
                                if (te6Var.z0 != null && (p25Var = te6Var.F) != null) {
                                    p25Var.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude()), te6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (te6Var.z0 != null && te6Var.F != null) {
                                ImageView imageView4 = te6Var.a;
                                int i5 = brb.mj;
                                asb.s(imageView4, i5, te6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                te6Var.a.setTag(Integer.valueOf(i5));
                                te6Var.Q.L(null);
                                te6Var.K0 = false;
                                te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude())));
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
        asb.X(this.b, brb.Fi, this.resourceProvider);
        this.b.setTypeface(hm.o());
        this.b.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
        this.b.setText(nd6.M0(2131748466, null));
        this.Y.addView(this.b, dve.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
            public final /* synthetic */ te6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p25 p25Var;
                byte b62 = b2;
                byte b7 = 4;
                te6 te6Var = this.b;
                byte b8 = 1;
                switch (b62) {
                    case 0:
                        te6Var.q0 = -1L;
                        te6Var.K0 = true;
                        if (te6Var.m0()) {
                            te6Var.r0 = true;
                            te6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (te6Var.getParentActivity() != null && te6Var.z0 != null && te6Var.g0() && te6Var.F != null) {
                            ei5 ei5Var = te6Var.s;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ye7.f1().edit().putInt("proximityhint", 3).commit();
                            gf6 h = te6Var.getLocationController().h(te6Var.m0);
                            if (te6Var.y) {
                                te6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                te6Var.c.setImageResource(R.drawable.msg_location_alert);
                                pk4 pk4Var = te6Var.L;
                                if (pk4Var != null) {
                                    pk4Var.y();
                                    te6Var.L = null;
                                }
                                te6Var.y = true;
                                te6Var.r0().k(0L, 25, 0, null, new ce6(te6Var, (byte) 3), new x56(te6Var, h, (byte) 11));
                                break;
                            } else {
                                pk4 pk4Var2 = te6Var.L;
                                byte b9 = 6;
                                if (pk4Var2 == null) {
                                    te6Var.h0(500);
                                } else {
                                    ej2 ej2Var = (ej2) pk4Var2.b;
                                    ej2Var.getClass();
                                    try {
                                        oue oueVar = (oue) ej2Var.a;
                                        Parcel Q = oueVar.Q(oueVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        te6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        w3d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User Y1 = fh3.D(te6Var.m0) ? te6Var.getMessagesController().Y1(Long.valueOf(te6Var.m0)) : null;
                                Activity parentActivity = te6Var.getParentActivity();
                                be6 be6Var = new be6(te6Var, b9);
                                z44 z44Var = new z44(te6Var, Y1, (byte) 20);
                                ce6 ce6Var = new ce6(te6Var, (byte) 4);
                                qz8 qz8Var = new qz8(parentActivity);
                                qz8Var.a = null;
                                qz8Var.d = -1;
                                qz8Var.e = false;
                                qz8Var.f = false;
                                qz8Var.h = null;
                                qz8Var.n = new Rect();
                                qz8Var.x = true;
                                qz8Var.G = r53.h;
                                qz8Var.setWillNotDraw(false);
                                qz8Var.R = ce6Var;
                                qz8Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                asb.x(qz8Var, mutate, brb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                qz8Var.y = i32;
                                mz8 mz8Var = new mz8(qz8Var.getContext());
                                qz8Var.w = mz8Var;
                                mz8Var.setBackgroundDrawable(mutate);
                                mz8Var.setPadding(i32, (hm.L(8.0f) + rect.top) - 1, i32, 0);
                                mz8Var.setVisibility(4);
                                qz8Var.addView(mz8Var, 0, dve.e(-1, -2, 80));
                                nd6.l();
                                qz8Var.P = nd6.g0.booleanValue();
                                qz8Var.N = Y1;
                                qz8Var.J = be6Var;
                                ns7 ns7Var = new ns7(parentActivity, null);
                                qz8Var.H = ns7Var;
                                ns7Var.setTextOffset(hm.L(10.0f));
                                ns7Var.setItemCount(5);
                                ns7 ns7Var2 = new ns7(parentActivity, null);
                                qz8Var.I = ns7Var2;
                                ns7Var2.setItemCount(5);
                                ns7Var2.setTextOffset(-hm.L(10.0f));
                                nz8 nz8Var = new nz8(qz8Var, parentActivity);
                                qz8Var.Q = nz8Var;
                                nz8Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                nz8Var.addView(frameLayout2, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(nd6.M0(2131748478, null));
                                te4.w(textView22, brb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new a12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                nz8Var.addView(linearLayout, dve.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qz8Var.L = textView3;
                                oz8 oz8Var = new oz8(parentActivity);
                                qz8Var.K = oz8Var;
                                linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                                ns7Var.setFormatter(new lz8(qz8Var, (byte) 0));
                                ns7Var.setMinValue(0);
                                ns7Var.setMaxValue(10);
                                ns7Var.setWrapSelectorWheel(false);
                                ns7Var.setTextOffset(hm.L(20.0f));
                                lz8 lz8Var = new lz8(qz8Var, (byte) 1);
                                ns7Var.setOnValueChangedListener(lz8Var);
                                ns7Var2.setMinValue(0);
                                ns7Var2.setMaxValue(10);
                                ns7Var2.setWrapSelectorWheel(false);
                                ns7Var2.setTextOffset(-hm.L(20.0f));
                                linearLayout.addView(ns7Var2, dve.l(0.5f, 0, op7.s4));
                                ns7Var2.setFormatter(new lz8(qz8Var, (byte) 2));
                                ns7Var2.setOnValueChangedListener(lz8Var);
                                ns7Var.setValue(0);
                                ns7Var2.setValue(6);
                                nz8Var.addView(frameLayout3, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                oz8Var.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                oz8Var.setGravity(17);
                                asb.X(oz8Var, brb.Ji, null);
                                oz8Var.setTextSize(1, 14.0f);
                                oz8Var.setMaxLines(2);
                                oz8Var.setTypeface(hm.o());
                                oz8Var.setBackgroundDrawable(sqb.f(brb.Fi, 4.0f));
                                frameLayout3.addView(oz8Var, dve.c(48.0f, -1));
                                oz8Var.setOnClickListener(new qx5(qz8Var, z44Var, (byte) 28));
                                textView3.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                textView3.setGravity(17);
                                asb.X(textView3, brb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, dve.c(48.0f, -1));
                                mz8Var.addView(nz8Var, dve.e(-1, -2, 51));
                                te6Var.O = qz8Var;
                                ((FrameLayout) te6Var.fragmentView).addView(qz8Var, dve.c(-1.0f, -1));
                                qz8 qz8Var2 = te6Var.O;
                                qz8Var2.r = false;
                                AnimatorSet animatorSet = qz8Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qz8Var2.s = null;
                                }
                                mz8 mz8Var2 = qz8Var2.w;
                                Point point = hm.q;
                                mz8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qz8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qz8Var2.r) {
                                    mz8Var2.setVisibility(0);
                                    if (qz8Var2.x) {
                                        qz8Var2.setLayerType(2, null);
                                    }
                                    mz8Var2.setTranslationY(mz8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qz8Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(mz8Var2, (Property<mz8, Float>) View.TRANSLATION_Y, 0.0f));
                                    qz8Var2.s.setDuration(400L);
                                    qz8Var2.s.setStartDelay(20L);
                                    qz8Var2.s.setInterpolator(qz8Var2.G);
                                    qz8Var2.s.addListener(new pz8(qz8Var2, b8));
                                    op7.e().k(99, 512);
                                    qz8Var2.s.start();
                                }
                                qz8Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            te6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = te6Var.N0;
                        Activity parentActivity2 = te6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (te6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te6Var.getParentActivity());
                                int i4 = brb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, te6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, te6Var.getResourceProvider());
                                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131746999, null));
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.U = S2;
                                alertDialog$Builder.g(nd6.M0(2131746995, null), new be6(te6Var, b7));
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                te6Var.showDialog(ieVar);
                                break;
                            }
                        } else if (te6Var.g0() || b10 == 3) {
                            if ((te6Var.J0 != null && b10 != 3) || te6Var.H0 != null) {
                                if (te6Var.z0 != null && (p25Var = te6Var.F) != null) {
                                    p25Var.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude()), te6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (te6Var.z0 != null && te6Var.F != null) {
                                ImageView imageView4 = te6Var.a;
                                int i5 = brb.mj;
                                asb.s(imageView4, i5, te6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                te6Var.a.setTag(Integer.valueOf(i5));
                                te6Var.Q.L(null);
                                te6Var.K0 = false;
                                te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude())));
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
        asb.s(this.c, brb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(nd6.M0(2131754842, null));
        this.X.addView(this.c, dve.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: xd6
            public final /* synthetic */ te6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p25 p25Var;
                byte b62 = b3;
                byte b7 = 4;
                te6 te6Var = this.b;
                byte b8 = 1;
                switch (b62) {
                    case 0:
                        te6Var.q0 = -1L;
                        te6Var.K0 = true;
                        if (te6Var.m0()) {
                            te6Var.r0 = true;
                            te6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (te6Var.getParentActivity() != null && te6Var.z0 != null && te6Var.g0() && te6Var.F != null) {
                            ei5 ei5Var = te6Var.s;
                            if (ei5Var != null) {
                                ei5Var.f(true);
                            }
                            ye7.f1().edit().putInt("proximityhint", 3).commit();
                            gf6 h = te6Var.getLocationController().h(te6Var.m0);
                            if (te6Var.y) {
                                te6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                te6Var.c.setImageResource(R.drawable.msg_location_alert);
                                pk4 pk4Var = te6Var.L;
                                if (pk4Var != null) {
                                    pk4Var.y();
                                    te6Var.L = null;
                                }
                                te6Var.y = true;
                                te6Var.r0().k(0L, 25, 0, null, new ce6(te6Var, (byte) 3), new x56(te6Var, h, (byte) 11));
                                break;
                            } else {
                                pk4 pk4Var2 = te6Var.L;
                                byte b9 = 6;
                                if (pk4Var2 == null) {
                                    te6Var.h0(500);
                                } else {
                                    ej2 ej2Var = (ej2) pk4Var2.b;
                                    ej2Var.getClass();
                                    try {
                                        oue oueVar = (oue) ej2Var.a;
                                        Parcel Q = oueVar.Q(oueVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        te6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        w3d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User Y1 = fh3.D(te6Var.m0) ? te6Var.getMessagesController().Y1(Long.valueOf(te6Var.m0)) : null;
                                Activity parentActivity = te6Var.getParentActivity();
                                be6 be6Var = new be6(te6Var, b9);
                                z44 z44Var = new z44(te6Var, Y1, (byte) 20);
                                ce6 ce6Var = new ce6(te6Var, (byte) 4);
                                qz8 qz8Var = new qz8(parentActivity);
                                qz8Var.a = null;
                                qz8Var.d = -1;
                                qz8Var.e = false;
                                qz8Var.f = false;
                                qz8Var.h = null;
                                qz8Var.n = new Rect();
                                qz8Var.x = true;
                                qz8Var.G = r53.h;
                                qz8Var.setWillNotDraw(false);
                                qz8Var.R = ce6Var;
                                qz8Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                asb.x(qz8Var, mutate, brb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                qz8Var.y = i32;
                                mz8 mz8Var = new mz8(qz8Var.getContext());
                                qz8Var.w = mz8Var;
                                mz8Var.setBackgroundDrawable(mutate);
                                mz8Var.setPadding(i32, (hm.L(8.0f) + rect.top) - 1, i32, 0);
                                mz8Var.setVisibility(4);
                                qz8Var.addView(mz8Var, 0, dve.e(-1, -2, 80));
                                nd6.l();
                                qz8Var.P = nd6.g0.booleanValue();
                                qz8Var.N = Y1;
                                qz8Var.J = be6Var;
                                ns7 ns7Var = new ns7(parentActivity, null);
                                qz8Var.H = ns7Var;
                                ns7Var.setTextOffset(hm.L(10.0f));
                                ns7Var.setItemCount(5);
                                ns7 ns7Var2 = new ns7(parentActivity, null);
                                qz8Var.I = ns7Var2;
                                ns7Var2.setItemCount(5);
                                ns7Var2.setTextOffset(-hm.L(10.0f));
                                nz8 nz8Var = new nz8(qz8Var, parentActivity);
                                qz8Var.Q = nz8Var;
                                nz8Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                nz8Var.addView(frameLayout2, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(nd6.M0(2131748478, null));
                                te4.w(textView22, brb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new a12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                nz8Var.addView(linearLayout, dve.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qz8Var.L = textView3;
                                oz8 oz8Var = new oz8(parentActivity);
                                qz8Var.K = oz8Var;
                                linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                                ns7Var.setFormatter(new lz8(qz8Var, (byte) 0));
                                ns7Var.setMinValue(0);
                                ns7Var.setMaxValue(10);
                                ns7Var.setWrapSelectorWheel(false);
                                ns7Var.setTextOffset(hm.L(20.0f));
                                lz8 lz8Var = new lz8(qz8Var, (byte) 1);
                                ns7Var.setOnValueChangedListener(lz8Var);
                                ns7Var2.setMinValue(0);
                                ns7Var2.setMaxValue(10);
                                ns7Var2.setWrapSelectorWheel(false);
                                ns7Var2.setTextOffset(-hm.L(20.0f));
                                linearLayout.addView(ns7Var2, dve.l(0.5f, 0, op7.s4));
                                ns7Var2.setFormatter(new lz8(qz8Var, (byte) 2));
                                ns7Var2.setOnValueChangedListener(lz8Var);
                                ns7Var.setValue(0);
                                ns7Var2.setValue(6);
                                nz8Var.addView(frameLayout3, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                oz8Var.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                oz8Var.setGravity(17);
                                asb.X(oz8Var, brb.Ji, null);
                                oz8Var.setTextSize(1, 14.0f);
                                oz8Var.setMaxLines(2);
                                oz8Var.setTypeface(hm.o());
                                oz8Var.setBackgroundDrawable(sqb.f(brb.Fi, 4.0f));
                                frameLayout3.addView(oz8Var, dve.c(48.0f, -1));
                                oz8Var.setOnClickListener(new qx5(qz8Var, z44Var, (byte) 28));
                                textView3.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                textView3.setGravity(17);
                                asb.X(textView3, brb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, dve.c(48.0f, -1));
                                mz8Var.addView(nz8Var, dve.e(-1, -2, 51));
                                te6Var.O = qz8Var;
                                ((FrameLayout) te6Var.fragmentView).addView(qz8Var, dve.c(-1.0f, -1));
                                qz8 qz8Var2 = te6Var.O;
                                qz8Var2.r = false;
                                AnimatorSet animatorSet = qz8Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qz8Var2.s = null;
                                }
                                mz8 mz8Var2 = qz8Var2.w;
                                Point point = hm.q;
                                mz8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qz8Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qz8Var2.r) {
                                    mz8Var2.setVisibility(0);
                                    if (qz8Var2.x) {
                                        qz8Var2.setLayerType(2, null);
                                    }
                                    mz8Var2.setTranslationY(mz8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qz8Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(mz8Var2, (Property<mz8, Float>) View.TRANSLATION_Y, 0.0f));
                                    qz8Var2.s.setDuration(400L);
                                    qz8Var2.s.setStartDelay(20L);
                                    qz8Var2.s.setInterpolator(qz8Var2.G);
                                    qz8Var2.s.addListener(new pz8(qz8Var2, b8));
                                    op7.e().k(99, 512);
                                    qz8Var2.s.start();
                                }
                                qz8Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            te6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = te6Var.N0;
                        Activity parentActivity2 = te6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (te6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te6Var.getParentActivity());
                                int i4 = brb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, te6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, te6Var.getResourceProvider());
                                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131746999, null));
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.U = S2;
                                alertDialog$Builder.g(nd6.M0(2131746995, null), new be6(te6Var, b7));
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                te6Var.showDialog(ieVar);
                                break;
                            }
                        } else if (te6Var.g0() || b10 == 3) {
                            if ((te6Var.J0 != null && b10 != 3) || te6Var.H0 != null) {
                                if (te6Var.z0 != null && (p25Var = te6Var.F) != null) {
                                    p25Var.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude()), te6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (te6Var.z0 != null && te6Var.F != null) {
                                ImageView imageView42 = te6Var.a;
                                int i5 = brb.mj;
                                asb.s(imageView42, i5, te6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                te6Var.a.setTag(Integer.valueOf(i5));
                                te6Var.Q.L(null);
                                te6Var.K0 = false;
                                te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ul5(te6Var.z0.getLatitude(), te6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat N0 = fh3.y(this.m0) ? getMessagesController().N0(Long.valueOf(-this.m0)) : null;
        s67 s67Var4 = this.J0;
        if (s67Var4 != null && s67Var4.C3()) {
            s67 s67Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = s67Var5.k;
            if (message2.date + s67.n1(message2).period > currentTime && (!de2.T(N0) || N0.megagroup)) {
                gf6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (fh3.D(this.m0) && this.J0.Z0() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ei5 ei5Var = new ei5(context, 1);
                this.s = ei5Var;
                ei5Var.setLayerType(i, null);
                ei5 ei5Var2 = this.s;
                ei5Var2.d = 4000L;
                ei5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, hm.L(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, dve.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, hm.L(160.0f), 0, 0);
                this.e.setVisibility(8);
                re6Var.addView(this.e, dve.c(-1.0f, -1));
                this.e.setOnTouchListener(new a12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                asb.s(this.f, brb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, dve.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = brb.X5;
                asb.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(hm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(nd6.M0(2131747878, null));
                TextView m = um8.m(this.e, this.h, dve.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                asb.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
                this.e.addView(this.n, dve.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new fv((byte) 25, context, (Object) this);
                jm0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                om0 om0Var = new om0(getResourceProvider());
                om0Var.e = new w00((byte) 21);
                om0Var.f(-1, 553648127);
                om0Var.e(0, 0);
                om0Var.d(372454195, 0);
                float N = hm.N(8.0f);
                float f = -hm.N(0.6666667f);
                om0Var.n = N;
                om0Var.r = f;
                om0Var.f = hm.N(0.55f);
                om0Var.h = 0.0f;
                c2.q(om0Var);
                c2.t(hm.L(29.0f), hm.L(29.0f), 0.0f, 0.0f);
                c2.r(hm.L(12.0f));
                this.Z = c2;
                fv fvVar = this.R;
                long j = this.m0;
                wqb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                je6 je6Var2 = new je6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = je6Var2;
                fvVar.setAdapter(je6Var2);
                fv fvVar2 = this.R;
                v66 v66Var = new v66(1, false);
                this.V = v66Var;
                fvVar2.setLayoutManager(v66Var);
                if (this.T0 != null) {
                    this.S0 = new h75(context, this.resourceProvider);
                    me6 me6Var = new me6(this, context, new rla(this), this, new le6(this), getResourceProvider());
                    this.R0 = me6Var;
                    asb.h(i2, getResourceProvider(), me6Var);
                    this.R0.addView(this.S0, dve.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    hd3 hd3Var = new hd3();
                    hd3Var.m = false;
                    hd3Var.C = false;
                    hd3Var.o(r53.h);
                    hd3Var.n(350L);
                    this.R.setItemAnimator(hd3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                re6Var.addView(this.R, dve.e(-1, -1, 51));
                s67Var = this.J0;
                if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    je6 je6Var3 = this.Q;
                    je6Var3.I = this.J0.k.media.address;
                    je6Var3.Q();
                }
                this.R.setOnScrollListener(new ge6(this, b3));
                ((hd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new z44(this, context, (byte) 18));
                this.R.setOnItemClickListener(new i99(this) { // from class: ae6
                    public final /* synthetic */ te6 b;

                    {
                        this.b = this;
                    }

                    @Override // i99
                    public final void d(int i5, View view) {
                        s67 s67Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        te6 te6Var = this.b;
                        switch (b7) {
                            case 0:
                                te6Var.q0 = -1L;
                                byte b8 = te6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (s67Var6 = te6Var.J0) != null && (!s67Var6.C3() || b8 == 6)) {
                                            p25 p25Var = te6Var.F;
                                            if (p25Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                                                p25Var.b(((i7f) j2).newCameraUpdateLatLngZoom(new ul5(geoPoint.lat, geoPoint._long), te6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (te6Var.M0 != null && te6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = hm.b0(te6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = hm.b0(te6Var.A0.getLongitude());
                                                te6Var.M0.b(tL_messageMediaGeo, te6Var.N0, true, 0, 0L);
                                                te6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !te6Var.getLocationController().i(te6Var.m0) || te6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !te6Var.getLocationController().i(te6Var.m0) || te6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = te6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof oe6) {
                                                            oe6 oe6Var = (oe6) I;
                                                            te6Var.q0 = oe6Var.a;
                                                            if (te6Var.r0) {
                                                                te6Var.r0 = false;
                                                                te6Var.R0();
                                                            }
                                                            te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(oe6Var.e.a(), te6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        te6Var.M0.b((TLRPC.TL_messageMediaVenue) I, te6Var.N0, true, 0, 0L);
                                                        te6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!te6Var.getLocationController().i(te6Var.m0)) {
                                                    te6Var.C0(false);
                                                    break;
                                                } else {
                                                    te6Var.getLocationController().k(te6Var.m0);
                                                    te6Var.Q.f();
                                                    te6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                te6Var.C0(te6Var.getLocationController().h(te6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            te6Var.getLocationController().k(te6Var.m0);
                                            te6Var.Q.f();
                                            te6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        p25 p25Var2 = te6Var.F;
                                        if (p25Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = te6Var.H0.geo_point;
                                            p25Var2.b(((i7f) j3).newCameraUpdateLatLngZoom(new ul5(geoPoint2.lat, geoPoint2._long), te6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) te6Var.Q.I(i5)) != null) {
                                    if (te6Var.m0 != 0) {
                                        ie[] ieVarArr = {new ie(3, null, te6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = te6Var.getMessagesController().i1(-te6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        ieVarArr[0].setOnCancelListener(new gu0(te6Var, te6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new e85(te6Var, ieVarArr, tL_messageMediaVenue, b10)), b9));
                                        te6Var.showDialog(ieVarArr[0]);
                                        break;
                                    } else {
                                        te6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        te6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                te6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                re6Var.addView(this.P, re6Var.indexOfChild(this.R), dve.e(-1, -1, 51));
                rl5 onCreateMapView = ((i7f) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((su) ((hn2) onCreateMapView).b).setAlpha(0.0f);
                rl5 rl5Var = this.H;
                hn2 hn2Var = (hn2) rl5Var;
                hn2Var.c = new be6(this, b2);
                hn2Var.d = new be6(this, b3);
                hn2Var.e = new ce6(this, (byte) 7);
                new Thread(new de6(this, rl5Var, b3)).start();
                s67Var2 = this.J0;
                if (s67Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (N0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, dve.e(62, 76, 49));
                            df0 df0Var = new df0(context);
                            df0Var.setRoundRadius(hm.L(26.0f));
                            df0Var.g(N0, new rc0(N0));
                            frameLayout2.addView(df0Var, dve.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = te4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, dve.e(28, 48, 49));
                            this.U = k;
                        }
                        u99 u99Var = new u99(context, null);
                        this.S = u99Var;
                        byte b7 = 8;
                        u99Var.setVisibility(8);
                        this.S.setLayoutManager(new v66(1, false));
                        r52 r52Var2 = new r52(this, context, getResourceProvider(), b == 8);
                        this.T = r52Var2;
                        r52Var2.n = new be6(this, b7);
                        re6Var.addView(this.S, dve.e(-1, -1, 51));
                        this.S.setOnScrollListener(new ge6(this, b2));
                        this.S.setOnItemClickListener(new i99(this) { // from class: ae6
                            public final /* synthetic */ te6 b;

                            {
                                this.b = this;
                            }

                            @Override // i99
                            public final void d(int i5, View view) {
                                s67 s67Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                te6 te6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        te6Var.q0 = -1L;
                                        byte b8 = te6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (s67Var6 = te6Var.J0) != null && (!s67Var6.C3() || b8 == 6)) {
                                                    p25 p25Var = te6Var.F;
                                                    if (p25Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                                                        p25Var.b(((i7f) j2).newCameraUpdateLatLngZoom(new ul5(geoPoint.lat, geoPoint._long), te6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (te6Var.M0 != null && te6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = hm.b0(te6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = hm.b0(te6Var.A0.getLongitude());
                                                        te6Var.M0.b(tL_messageMediaGeo, te6Var.N0, true, 0, 0L);
                                                        te6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !te6Var.getLocationController().i(te6Var.m0) || te6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !te6Var.getLocationController().i(te6Var.m0) || te6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = te6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof oe6) {
                                                                    oe6 oe6Var = (oe6) I;
                                                                    te6Var.q0 = oe6Var.a;
                                                                    if (te6Var.r0) {
                                                                        te6Var.r0 = false;
                                                                        te6Var.R0();
                                                                    }
                                                                    te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(oe6Var.e.a(), te6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                te6Var.M0.b((TLRPC.TL_messageMediaVenue) I, te6Var.N0, true, 0, 0L);
                                                                te6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!te6Var.getLocationController().i(te6Var.m0)) {
                                                            te6Var.C0(false);
                                                            break;
                                                        } else {
                                                            te6Var.getLocationController().k(te6Var.m0);
                                                            te6Var.Q.f();
                                                            te6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        te6Var.C0(te6Var.getLocationController().h(te6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    te6Var.getLocationController().k(te6Var.m0);
                                                    te6Var.Q.f();
                                                    te6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                p25 p25Var2 = te6Var.F;
                                                if (p25Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = te6Var.H0.geo_point;
                                                    p25Var2.b(((i7f) j3).newCameraUpdateLatLngZoom(new ul5(geoPoint2.lat, geoPoint2._long), te6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) te6Var.Q.I(i5)) != null) {
                                            if (te6Var.m0 != 0) {
                                                ie[] ieVarArr = {new ie(3, null, te6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = te6Var.getMessagesController().i1(-te6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                ieVarArr[0].setOnCancelListener(new gu0(te6Var, te6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new e85(te6Var, ieVarArr, tL_messageMediaVenue, b10)), b9));
                                                te6Var.showDialog(ieVarArr[0]);
                                                break;
                                            } else {
                                                te6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                te6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        te6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        s67 s67Var6 = this.J0;
                        if (s67Var6 != null && b == 6) {
                            je6 je6Var4 = this.Q;
                            je6Var4.O = s67Var6;
                            je6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(hm.L(10.0f));
                            undoViewArr[i5].setTranslationZ(hm.L(5.0f));
                            FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = hm.L(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = brb.lj;
                            asb.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        fh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.b(view));
                        re6Var.addView(this.navigationBarFadeView, dve.e(-1, 0, 80));
                        baseSimpleGlass.i(re6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new ms0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        u99 u99Var2 = this.S;
                        if (u99Var2 != null) {
                            this.glassEngine.b(u99Var2);
                        }
                        if (baseSimpleGlass.g != null && rha.f()) {
                            this.e0 = new jm6(new ce6(this, (byte) 2));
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
        ei5 ei5Var3 = new ei5(context, 1);
        this.s = ei5Var3;
        ei5Var3.setLayerType(i, null);
        ei5 ei5Var22 = this.s;
        ei5Var22.d = 4000L;
        ei5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, hm.L(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, dve.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, hm.L(160.0f), 0, 0);
        this.e.setVisibility(8);
        re6Var.addView(this.e, dve.c(-1.0f, -1));
        this.e.setOnTouchListener(new a12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        asb.s(this.f, brb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, dve.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = brb.X5;
        asb.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(hm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(nd6.M0(2131747878, null));
        TextView m2 = um8.m(this.e, this.h, dve.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        asb.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
        this.e.addView(this.n, dve.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new fv((byte) 25, context, (Object) this);
        jm0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        om0 om0Var2 = new om0(getResourceProvider());
        om0Var2.e = new w00((byte) 21);
        om0Var2.f(-1, 553648127);
        om0Var2.e(0, 0);
        om0Var2.d(372454195, 0);
        float N2 = hm.N(8.0f);
        float f2 = -hm.N(0.6666667f);
        om0Var2.n = N2;
        om0Var2.r = f2;
        om0Var2.f = hm.N(0.55f);
        om0Var2.h = 0.0f;
        c22.q(om0Var2);
        c22.t(hm.L(29.0f), hm.L(29.0f), 0.0f, 0.0f);
        c22.r(hm.L(12.0f));
        this.Z = c22;
        fv fvVar3 = this.R;
        long j2 = this.m0;
        wqb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        je6 je6Var22 = new je6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = je6Var22;
        fvVar3.setAdapter(je6Var22);
        fv fvVar22 = this.R;
        v66 v66Var2 = new v66(1, false);
        this.V = v66Var2;
        fvVar22.setLayoutManager(v66Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        re6Var.addView(this.R, dve.e(-1, -1, 51));
        s67Var = this.J0;
        if (s67Var != null) {
            je6 je6Var32 = this.Q;
            je6Var32.I = this.J0.k.media.address;
            je6Var32.Q();
        }
        this.R.setOnScrollListener(new ge6(this, b3));
        ((hd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new z44(this, context, (byte) 18));
        this.R.setOnItemClickListener(new i99(this) { // from class: ae6
            public final /* synthetic */ te6 b;

            {
                this.b = this;
            }

            @Override // i99
            public final void d(int i52, View view2) {
                s67 s67Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                te6 te6Var = this.b;
                switch (b72) {
                    case 0:
                        te6Var.q0 = -1L;
                        byte b8 = te6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (s67Var62 = te6Var.J0) != null && (!s67Var62.C3() || b8 == 6)) {
                                    p25 p25Var = te6Var.F;
                                    if (p25Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                                        p25Var.b(((i7f) j22).newCameraUpdateLatLngZoom(new ul5(geoPoint.lat, geoPoint._long), te6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (te6Var.M0 != null && te6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = hm.b0(te6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = hm.b0(te6Var.A0.getLongitude());
                                        te6Var.M0.b(tL_messageMediaGeo, te6Var.N0, true, 0, 0L);
                                        te6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !te6Var.getLocationController().i(te6Var.m0) || te6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !te6Var.getLocationController().i(te6Var.m0) || te6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = te6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof oe6) {
                                                    oe6 oe6Var = (oe6) I;
                                                    te6Var.q0 = oe6Var.a;
                                                    if (te6Var.r0) {
                                                        te6Var.r0 = false;
                                                        te6Var.R0();
                                                    }
                                                    te6Var.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(oe6Var.e.a(), te6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                te6Var.M0.b((TLRPC.TL_messageMediaVenue) I, te6Var.N0, true, 0, 0L);
                                                te6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!te6Var.getLocationController().i(te6Var.m0)) {
                                            te6Var.C0(false);
                                            break;
                                        } else {
                                            te6Var.getLocationController().k(te6Var.m0);
                                            te6Var.Q.f();
                                            te6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        te6Var.C0(te6Var.getLocationController().h(te6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    te6Var.getLocationController().k(te6Var.m0);
                                    te6Var.Q.f();
                                    te6Var.finishFragment();
                                    break;
                                }
                            } else {
                                p25 p25Var2 = te6Var.F;
                                if (p25Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = te6Var.H0.geo_point;
                                    p25Var2.b(((i7f) j3).newCameraUpdateLatLngZoom(new ul5(geoPoint2.lat, geoPoint2._long), te6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) te6Var.Q.I(i52)) != null) {
                            if (te6Var.m0 != 0) {
                                ie[] ieVarArr = {new ie(3, null, te6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = te6Var.getMessagesController().i1(-te6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                ieVarArr[0].setOnCancelListener(new gu0(te6Var, te6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new e85(te6Var, ieVarArr, tL_messageMediaVenue, b10)), b9));
                                te6Var.showDialog(ieVarArr[0]);
                                break;
                            } else {
                                te6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                te6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        te6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        re6Var.addView(this.P, re6Var.indexOfChild(this.R), dve.e(-1, -1, 51));
        rl5 onCreateMapView2 = ((i7f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((su) ((hn2) onCreateMapView2).b).setAlpha(0.0f);
        rl5 rl5Var2 = this.H;
        hn2 hn2Var2 = (hn2) rl5Var2;
        hn2Var2.c = new be6(this, b2);
        hn2Var2.d = new be6(this, b3);
        hn2Var2.e = new ce6(this, (byte) 7);
        new Thread(new de6(this, rl5Var2, b3)).start();
        s67Var2 = this.J0;
        if (s67Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        gs5 gs5Var = this.mSystemInsets;
        int i = gs5Var.b;
        int i2 = gs5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int f = fh0.f(i) - hm.L(6.0f);
            if (layoutParams.topMargin != f) {
                layoutParams.topMargin = f;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        u99 u99Var = this.S;
        if (u99Var != null) {
            u99Var.setClipToPadding(false);
            fh0.g(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        je6 je6Var;
        je6 je6Var2;
        if (i == op7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == op7.y4) {
            this.k0 = false;
            je6 je6Var3 = this.Q;
            if (je6Var3 != null) {
                je6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == op7.z4) {
            this.k0 = true;
            je6 je6Var4 = this.Q;
            if (je6Var4 != null) {
                je6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == op7.G4) {
            je6 je6Var5 = this.Q;
            if (je6Var5 != null) {
                je6Var5.f();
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
                s67 s67Var = (s67) arrayList.get(i3);
                boolean C3 = s67Var.C3();
                TLRPC.Message message = s67Var.k;
                if (C3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && fh3.D(s67.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    pk4 pk4Var = this.L;
                    if (pk4Var != null) {
                        pk4Var.y();
                        this.L = null;
                    }
                }
            }
            if (!z || (je6Var2 = this.Q) == null) {
                return;
            }
            je6Var2.N(this.o0);
            return;
        }
        if (i == op7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                s67 s67Var2 = (s67) arrayList2.get(i4);
                if (s67Var2.C3()) {
                    TLRPC.Message message2 = s67Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    oe6 oe6Var = (oe6) this.p0.f(peer != null ? s67.B1(peer) : s67.B0(message2));
                    if (oe6Var != null) {
                        gf6 h = getLocationController().h(longValue);
                        if (h == null || h.b != s67Var2.e1()) {
                            TLRPC.Message message3 = s67Var2.k;
                            oe6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            ul5 ul5Var = new ul5(geoPoint.lat, geoPoint._long);
                            oe6Var.e.b(ul5Var);
                            if (this.q0 == oe6Var.a) {
                                this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(oe6Var.e.a()));
                            }
                            o25 o25Var = oe6Var.f;
                            if (o25Var != null) {
                                o25Var.a();
                                oe6Var.f.b(ul5Var);
                                int i5 = s67Var2.k.media.heading;
                                if (i5 != 0) {
                                    oe6Var.f.c(i5);
                                    if (!oe6Var.g) {
                                        oe6Var.f.a.a(gwd.b(R.drawable.map_pin_cone2));
                                        oe6Var.g = true;
                                    }
                                } else if (oe6Var.g) {
                                    oe6Var.f.c(0.0f);
                                    oe6Var.f.a.a(gwd.b(R.drawable.map_pin_circle));
                                    oe6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (je6Var = this.Q) != null) {
                je6Var.f();
                qz8 qz8Var = this.O;
                if (qz8Var != null) {
                    qz8Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        int i = brb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        u99 u99Var = this.S;
        if (u99Var != null && u99Var.getVisibility() == 0) {
            u99 u99Var2 = this.S;
            ul0.a(u99Var2, canvas, rectF, u99Var2, viewGroup);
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
            rl5 rl5Var = this.H;
            su suVar = rl5Var != null ? (su) ((hn2) rl5Var).b : null;
            if (suVar != null && suVar.getParent() == this.P && suVar.getVisibility() == 0 && suVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && amc.c(this.d0, this.P, rectF2)) {
                    if (suVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (suVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(suVar.getX(), suVar.getY(), suVar.getX() + suVar.getWidth(), suVar.getY() + suVar.getHeight());
                    jm6 jm6Var = this.e0;
                    float alpha = suVar.getAlpha();
                    Paint paint2 = jm6Var.c;
                    Bitmap bitmap = jm6Var.e;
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
            int L = hm.L(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = L;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < L) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(op7.i3);
                canvas.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            }
            fv fvVar = this.R;
            ul0.a(fvVar, canvas, rectF, fvVar, viewGroup);
            canvas.restore();
        }
    }

    public final void f0() {
        jm0 jm0Var = this.Z;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        fv fvVar = this.R;
        if (fvVar != null) {
            fvVar.invalidate();
        }
        if (this.F != null) {
            int i = hm.B(getThemedColor(brb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((i7f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    pk4 pk4Var = this.L;
                    if (pk4Var != null) {
                        pk4Var.B(-1);
                        this.L.z(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                pk4 pk4Var2 = this.L;
                if (pk4Var2 != null) {
                    pk4Var2.B(-16777216);
                    this.L.z(TLObject.FLAG_29);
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
                    int i = brb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = nd6.M0(2131749269, null);
                    alertDialog$Builder.j(nd6.M0(2131751739, null), new be6(this, (byte) 5));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                fd4.g(e, true);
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
            arrayList.add(new csb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.wj));
            i++;
        }
        arrayList.add(new csb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        moa moaVar = this.r;
        arrayList.add(new csb(moaVar != null ? moaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.jj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.kj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.pj));
        arrayList.add(new csb(this.R, 393216, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.ej));
        arrayList.add(new csb(this.R, 393216, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.hj));
        arrayList.add(new csb(this.R, 393248, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.dj));
        arrayList.add(new csb(this.R, 393248, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.gj));
        arrayList.add(new csb(this.R, 196608, new Class[]{if6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        i4f oueVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<yl5> asList = Arrays.asList(new xl5(), new wl5());
        nl5 onCreateCircleOptions = ((i7f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        gj2 gj2Var = (gj2) ((ci4) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        gj2Var.getClass();
        gj2Var.a = latLng;
        double d = i;
        gj2 gj2Var2 = (gj2) ((ci4) onCreateCircleOptions).b;
        gj2Var2.b = d;
        if (s0()) {
            gj2Var2.d = -1771658281;
            gj2Var2.e = 476488663;
        } else {
            gj2Var2.d = -1774024971;
            gj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (yl5 yl5Var : asList) {
            if (yl5Var instanceof xl5) {
                arrayList.add(new g73(20.0f, (byte) 1));
            } else if (yl5Var instanceof wl5) {
                arrayList.add(new g73(20.0f, (byte) 0));
            }
        }
        gj2Var2.r = arrayList;
        gj2Var2.c = 2.0f;
        p25 p25Var = this.F;
        do4 do4Var = p25Var.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel R = beeVar.R();
            sod.b(R, gj2Var2);
            Parcel Q = beeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = yze.b;
            if (readStrongBinder == null) {
                oueVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                oueVar = queryLocalInterface instanceof i4f ? (i4f) queryLocalInterface : new oue(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            ej2 ej2Var = new ej2(oueVar);
            pk4 pk4Var = new pk4(p25Var, ej2Var, z, (byte) 4);
            p25Var.c.put(ej2Var, pk4Var);
            this.L = pk4Var;
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final Bitmap i0(oe6 oe6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(hm.L(62.0f), hm.L(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, hm.L(62.0f), hm.L(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                rc0 rc0Var = new rc0((wqb) null);
                TLRPC.User user = oe6Var.c;
                if (user != null) {
                    rc0Var.q(user);
                } else {
                    TLRPC.Chat chat = oe6Var.d;
                    if (chat != null) {
                        rc0Var.p(chat);
                    }
                }
                canvas.translate(hm.L(6.0f), hm.L(6.0f));
                rc0Var.setBounds(0, 0, hm.L(50.0f), hm.L(50.0f));
                rc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = oe6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : oe6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float L = hm.L(50.0f) / n.getWidth();
                    matrix.postScale(L, L);
                    matrix.postTranslate(hm.L(6.0f), hm.L(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(hm.L(6.0f), hm.L(6.0f), hm.L(56.0f), hm.L(56.0f));
                    canvas.drawRoundRect(rectF, hm.L(25.0f), hm.L(25.0f), paint);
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
                fd4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return co2.h(getThemedColor(brb.d6)) > 0.699999988079071d;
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
        return this instanceof gv1;
    }

    public final void k0(ArrayList arrayList) {
        pl5 onCreateLatLngBoundsBuilder = this.n0 ? ((i7f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((dj4) onCreateLatLngBoundsBuilder).S(new ul5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && s67.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new zb5(this, (byte) 14)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.y0(0, hm.L(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    dj4 dj4Var = (dj4) onCreateLatLngBoundsBuilder;
                    ul5 a = dj4Var.h().a();
                    ul5 z0 = z0(a, 100.0d, 100.0d);
                    dj4Var.S(z0(a, -100.0d, -100.0d));
                    dj4Var.S(z0);
                    n25 h = dj4Var.h();
                    if (arrayList.size() > 1) {
                        try {
                            ml5 newCameraUpdateLatLngBounds = ((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(h, hm.L(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            fd4.g(e, true);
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
                oe6 oe6Var = (oe6) arrayList2.get(i2);
                o25 o25Var = oe6Var.e;
                if (o25Var != null && (message = oe6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(o25Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new ul5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    pl5 onCreateLatLngBoundsBuilder = ((i7f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        ul5 ul5Var = (ul5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((dj4) onCreateLatLngBoundsBuilder).S(ul5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = ul5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = ul5Var.b;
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
                                fd4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            fd4.g(e, z2);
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
                        dj4 dj4Var = (dj4) onCreateLatLngBoundsBuilder;
                        dj4Var.S(new ul5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        dj4Var.S(new ul5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((dj4) onCreateLatLngBoundsBuilder).h(), hm.L(60.0f)));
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
                    this.O0 = ow6.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = ow6.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = ow6.x(66.0f, measuredHeight, i);
                }
                me6 me6Var = this.R0;
                if (me6Var != null && me6Var.W(8) > 0) {
                    this.O0 -= hm.L(200.0f);
                }
                this.c0 = hm.L(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = hm.L(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((su) ((hn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    p25 p25Var = this.F;
                    if (p25Var != null) {
                        p25Var.n(hm.L(70.0f), 0, hm.L(70.0f), o0());
                    }
                    ((su) ((hn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -hm.L(i2));
                N0(false);
                this.R.post(new jx1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return hm.L(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        qz8 qz8Var = this.O;
        if (qz8Var == null) {
            rl5 rl5Var = this.H;
            if (rl5Var == null || ((GLSurfaceView) ((hn2) rl5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            qz8Var.a();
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
        getNotificationCenter().b(this, op7.s);
        op7.e().b(this, op7.y4);
        op7.e().b(this, op7.z4);
        op7.e().b(this, op7.G4);
        s67 s67Var = this.J0;
        if (s67Var != null && s67Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, op7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jm6 jm6Var = this.e0;
        if (jm6Var != null) {
            jm6Var.i = true;
            jm6Var.g = false;
            jm6Var.d();
            jm6Var.d = null;
            jm6Var.e = null;
            jm6Var.f = null;
        }
        op7.e().n(this, op7.y4);
        op7.e().n(this, op7.z4);
        op7.e().n(this, op7.G4);
        getNotificationCenter().n(this, op7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, op7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((wn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            rl5 rl5Var = this.H;
            if (rl5Var != null) {
                ((hn2) rl5Var).y();
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        je6 je6Var = this.Q;
        if (je6Var != null) {
            je6Var.F();
        }
        r52 r52Var = this.T;
        if (r52Var != null) {
            r52Var.F();
        }
        ce6 ce6Var = this.Q0;
        if (ce6Var != null) {
            hm.r(ce6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            oe6 oe6Var = (oe6) arrayList.get(i);
            ImageReceiver imageReceiver = oe6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                oe6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        gq9 gq9Var;
        super.onLowMemory();
        rl5 rl5Var = this.H;
        if (rl5Var == null || !this.x0 || (gq9Var = (gq9) ((ds2) ((su) ((hn2) rl5Var).b).b).a) == null) {
            return;
        }
        try {
            k4f k4fVar = (k4f) gq9Var.c;
            k4fVar.V(k4fVar.R(), 6);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rl5 rl5Var = this.H;
        if (rl5Var != null && this.x0) {
            try {
                ((hn2) rl5Var).z();
            } catch (Exception e) {
                fd4.g(e, true);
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
                ((wn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        hm.V2(getParentActivity(), this.classGuid);
        hm.y2(getParentActivity(), this.classGuid);
        rl5 rl5Var = this.H;
        if (rl5Var != null && this.x0) {
            try {
                ((hn2) rl5Var).A();
            } catch (Throwable th) {
                fd4.g(th, true);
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
        ce6 ce6Var = this.Q0;
        if (ce6Var != null) {
            hm.r(ce6Var);
            hm.d3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            moa moaVar = this.r;
            if (moaVar == null || moaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(brb.j5));
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((su) ((hn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((su) ((hn2) this.H).b).getParent()).removeView((su) ((hn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((su) ((hn2) this.H).b, 0, dve.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((su) ((hn2) this.H).b, 0, dve.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return hm.L(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(s67.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (fh3.y(this.m0)) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.m0));
            if (de2.T(N0) && !N0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = s67.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().k1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ew2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && brb.I.o()) || hm.B(getThemedColor(brb.d6)) < 0.721f;
    }

    public final /* synthetic */ void t0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.p(true);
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
        p25Var2.b(((i7f) j).newCameraUpdateLatLngZoom(new ul5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        ce6 ce6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (ce6Var = this.Q0) == null) {
            return;
        }
        hm.d3(ce6Var, 5000L);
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
        gf6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().k1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = hf6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = hm.b0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = hm.b0(location.getLongitude());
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
            inputMedia.heading = hf6.e(location);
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
            s67 s67Var = h.h;
            if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().s1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            op7.e().k(op7.G4, new Object[0]);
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
        SharedPreferences f1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (f1 = ye7.f1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        f1.edit().putInt("proximityhint", i + 1).commit();
        if (fh3.D(this.m0)) {
            this.s.u(nd6.a0("ProximityTooltioUser", null, 2131746307, nec.k(getMessagesController().Y1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(nd6.M0(2131746308, null));
        }
        this.s.w();
    }
}
