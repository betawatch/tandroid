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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class gh6 extends e implements nt7 {
    public Location A0;
    public int B0;
    public hr2 C0;
    public p45 D0;
    public boolean E;
    public boolean E0;
    public q45 F;
    public tn5 F0;
    public vn5 G;
    public og6 G0;
    public ao5 H;
    public TLRPC.TL_channelLocation H0;
    public vn5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public e97 J0;
    public float K;
    public boolean K0;
    public nm4 L;
    public boolean L0;
    public double M;
    public ch6 M0;
    public boolean N;
    public final byte N0;
    public t39 O;
    public int O0;
    public b6 P;
    public ah6 P0;
    public wg6 Q;
    public pg6 Q0;
    public su R;
    public zg6 R0;
    public td9 S;
    public q95 S0;
    public z52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public g96 V;
    public boolean V0;
    public usa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public hm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public usa d;
    public TextureView d0;
    public LinearLayout e;
    public uo6 e0;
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
    public final lm6 p0;
    public long q0;
    public usa r;
    public boolean r0;
    public ok5 s;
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
    public gh6(int i) {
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
        this.p0 = new lm6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (pl.q.x - a.getCurrentActionBarHeight()) - pl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        pl.b0();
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

    public static do5 z0(do5 do5Var, double d, double d2) {
        double d3 = do5Var.a;
        return new do5(d3 + Math.toDegrees(d / 6366198.0d), do5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        ao5 ao5Var = this.H;
        if (ao5Var == null || (gLSurfaceView = (GLSurfaceView) ((rn2) ao5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new e86(this, gLSurfaceView, (byte) 11));
        return true;
    }

    public final void B0(bh6 bh6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (bh6Var == null || (message = bh6Var.b) == null) {
            e97 e97Var = this.J0;
            if (e97Var != null) {
                TLRPC.GeoPoint geoPoint = e97Var.k.media.geo;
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
        boolean z = e21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User X1 = uh3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(rj.B(getParentActivity(), z, X1, new tj7() { // from class: rg6
            @Override // tj7
            public final void a(int i) {
                boolean z2 = z;
                gh6.this.w0(i, X1, z2);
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
            fu fuVar = (fu) ((rn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(fuVar, TextureView.class);
            this.d0 = textureView2;
            uo6 uo6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(fuVar, SurfaceView.class) : null;
            if (uo6Var.d != surfaceView2) {
                uo6Var.d = surfaceView2;
                uo6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof dh6)) {
                    this.d0.setSurfaceTextureListener(new dh6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof dh6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new dh6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        bh6 bh6Var = (bh6) this.p0.f(getUserConfig().e());
        th6 h = getLocationController().h(this.m0);
        if (bh6Var != null && h != null && bh6Var.b.id == h.b) {
            do5 do5Var = new do5(location.getLatitude(), location.getLongitude());
            bh6Var.e.b(do5Var);
            p45 p45Var = bh6Var.f;
            if (p45Var != null) {
                p45Var.b(do5Var);
            }
            if (this.q0 == bh6Var.a) {
                this.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(bh6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            do5 do5Var2 = new do5(location.getLatitude(), location.getLongitude());
            wg6 wg6Var = this.Q;
            if (wg6Var != null) {
                wg6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(do5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(do5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        t39 t39Var = this.O;
        if (t39Var != null) {
            t39Var.c(true);
        }
        nm4 nm4Var = this.L;
        if (nm4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            mj2 mj2Var = (mj2) nm4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            mj2Var.getClass();
            try {
                mze mzeVar = (mze) mj2Var.a;
                Parcel R = mzeVar.R();
                rtd.b(R, latLng);
                mzeVar.V(R, 3);
            } catch (RemoteException e) {
                b8d.j(e);
                return;
            }
        }
        hr2 hr2Var = this.C0;
        if (hr2Var != null) {
            hr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        hm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(x1e.l(getResourceProvider()));
        c.s(pl.M(23.0f));
        c.r(pl.M(6.0f));
        view.setBackground(c);
        x6f.a(view);
    }

    public final void G0(e97 e97Var) {
        this.J0 = e97Var;
        this.m0 = e97.B0(e97Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(bh6 bh6Var) {
        if (bh6Var.h == null) {
            TLRPC.User user = bh6Var.c;
            TLRPC.Chat chat = bh6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            pc0 pc0Var = new pc0((hvb) null);
            if (user != null) {
                pc0Var.q(user);
            } else {
                pc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new y54(this, bh6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, pc0Var, null);
            bh6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = pl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = pl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = uh6.e(this.z0);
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
        t39 t39Var = this.O;
        if (t39Var != null) {
            t39Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(j63.h).setDuration(420L).withEndAction(new mic((byte) 24, this, z)).start();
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
        hr2 hr2Var = this.C0;
        if (hr2Var == null) {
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
                hr2Var = new hr2(new og6(this, (byte) 3));
                this.C0 = hr2Var;
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        hr2Var.a(this.z0);
        hr2 hr2Var2 = this.C0;
        if (hr2Var2.f) {
            return;
        }
        try {
            if (hr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                hr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                hr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    hr2Var2.d = hr2Var2.b.getDefaultSensor(1);
                    hr2Var2.e = hr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = hr2Var2.c;
            if (sensor != null) {
                hr2Var2.b.registerListener(hr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = hr2Var2.d;
                if (sensor2 == null || hr2Var2.e == null) {
                    return;
                }
                hr2Var2.b.registerListener(hr2Var2, sensor2, 1);
                hr2Var2.b.registerListener(hr2Var2, hr2Var2.e, 1);
            }
            hr2Var2.f = true;
            hr2Var2.I = 0L;
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            tn5 onCreateLocationRequest = ((oo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((m45) onCreateLocationRequest).c();
            ((m45) this.F0).b();
            ((m45) this.F0).a();
            this.G0 = new og6(this, (byte) 2);
        }
        try {
            ((oo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void M0() {
        hr2 hr2Var = this.C0;
        if (hr2Var == null || !hr2Var.f) {
            return;
        }
        hr2Var.f = false;
        hr2Var.x = false;
        try {
            hr2Var.b.unregisterListener(hr2Var);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        ue9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -pl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            ao5 ao5Var = this.H;
            if (i2 <= 0) {
                if (((fu) ((rn2) ao5Var).b).getVisibility() == 0) {
                    ((fu) ((rn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((fu) ((rn2) ao5Var).b).getVisibility() == 4) {
                ((fu) ((rn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((fu) ((rn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((wx6.y(53.0f, i2 - this.h0, pl.M(46.0f) + dh0.h(this.mSystemInsets.b)) - pl.M(7.0f)) / pl.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - pl.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((fu) ((rn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            q45 q45Var = this.F;
            if (q45Var != null) {
                q45Var.n(pl.M(70.0f), 0, pl.M(70.0f), o0());
            }
            ((fu) ((rn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        td9 td9Var = this.S;
        if (!z) {
            td9Var.setEmptyView(this.e);
            return;
        }
        td9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        ao5 ao5Var;
        b6 b6Var;
        uo6 uo6Var = this.e0;
        if (uo6Var == null || (ao5Var = this.H) == null) {
            return;
        }
        fu fuVar = (fu) ((rn2) ao5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && fuVar.getParent() != null && fuVar.getVisibility() == 0;
        if (uo6Var.g != z) {
            uo6Var.g = z;
            if (z) {
                uo6Var.c();
            } else {
                uo6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        hr2 hr2Var = this.C0;
        boolean z2 = hr2Var != null && hr2Var.H;
        try {
            p45 p45Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (p45Var == null) {
                qj4 qj4Var = (qj4) ((fcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((op6) qj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                op6 op6Var = (op6) qj4Var.b;
                op6Var.r = true;
                op6Var.e = 0.5f;
                op6Var.f = 0.5f;
                op6Var.d = m1e.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(qj4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                np6 np6Var = p45Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                np6Var.getClass();
                try {
                    ouf oufVar = (ouf) np6Var.a;
                    Parcel R = oufVar.R();
                    rtd.b(R, latLng);
                    oufVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new qr2(e);
                }
            }
            p45 p45Var2 = this.D0;
            if (p45Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    p45Var2.a.a(m1e.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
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
            TLRPC.Message message = ((bh6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.n5));
        hashSet.add(Integer.valueOf(lvb.a7));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.Ji));
        hashSet.add(Integer.valueOf(lvb.fj));
        hashSet.add(Integer.valueOf(lvb.ij));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.xj));
    }

    public final bh6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = e97.C1(message.from_id);
        lm6 lm6Var = this.p0;
        bh6 bh6Var = (bh6) lm6Var.f(C1);
        if (bh6Var == null) {
            bh6Var = new bh6();
            bh6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                bh6Var.c = getMessagesController().X1(Long.valueOf(bh6Var.b.from_id.user_id));
                bh6Var.a = bh6Var.b.from_id.user_id;
            } else {
                long B0 = e97.B0(message);
                if (uh3.D(B0)) {
                    bh6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    bh6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                bh6Var.a = B0;
            }
            H0(bh6Var);
            try {
                qj4 qj4Var = (qj4) ((fcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                op6 op6Var = (op6) qj4Var.b;
                op6 op6Var2 = (op6) qj4Var.b;
                op6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(bh6Var);
                if (i0 != null) {
                    op6Var2.d = m1e.a(i0);
                    op6Var2.e = 0.5f;
                    op6Var2.f = 0.8010882f;
                    bh6Var.e = this.F.a(qj4Var);
                    if (!bjc.D(bh6Var.c)) {
                        qj4 qj4Var2 = (qj4) ((fcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((op6) qj4Var2.b).a = new LatLng(d, d2);
                        op6 op6Var3 = (op6) qj4Var2.b;
                        op6Var3.r = true;
                        op6Var3.e = 0.5f;
                        op6Var3.f = 0.5f;
                        p45 a = this.F.a(qj4Var2);
                        bh6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            bh6Var.f.a.a(m1e.b(R.drawable.map_pin_cone2));
                            bh6Var.g = true;
                        } else {
                            a.c(0.0f);
                            bh6Var.f.a.a(m1e.b(R.drawable.map_pin_circle));
                            bh6Var.g = false;
                        }
                    }
                    this.o0.add(bh6Var);
                    lm6Var.k(bh6Var.a, bh6Var);
                    th6 h = getLocationController().h(this.m0);
                    if (bh6Var.a == getUserConfig().e() && h != null && bh6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        np6 np6Var = bh6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        np6Var.getClass();
                        try {
                            ouf oufVar = (ouf) np6Var.a;
                            Parcel R = oufVar.R();
                            rtd.b(R, latLng);
                            oufVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new qr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        } else {
            bh6Var.b = message;
            np6 np6Var2 = bh6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            np6Var2.getClass();
            try {
                ouf oufVar2 = (ouf) np6Var2.a;
                Parcel R2 = oufVar2.R();
                rtd.b(R2, latLng2);
                oufVar2.V(R2, 3);
                if (this.q0 == bh6Var.a) {
                    this.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(bh6Var.e.a()));
                }
            } catch (RemoteException e3) {
                b8d.j(e3);
                return null;
            }
        }
        t39 t39Var = this.O;
        if (t39Var != null) {
            t39Var.c(true);
        }
        R0();
        return bh6Var;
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
        e97 e97Var;
        e97 e97Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        wg6 wg6Var = this.Q;
        if (wg6Var != null) {
            wg6Var.F();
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
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug6(this));
        tsa D = this.simpleActionBar.D();
        usa a = D.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, ag6.M0(2131748433, null));
        this.d.e(3, R.drawable.msg_satellite, ag6.M0(2131745620, null));
        this.d.e(4, R.drawable.msg_hybrid, ag6.M0(2131749021, null));
        this.d.setContentDescription(ag6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(ag6.M0(2131752177, null));
        } else {
            e97 e97Var3 = this.J0;
            if (e97Var3 == null) {
                this.simpleActionBar.setTitle(ag6.M0(2131745128, null));
                if (b5 != 4) {
                    usa a2 = D.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new p20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(ag6.M0(2131745508, null));
                    this.r.setContentDescription(ag6.M0(2131745508, null));
                }
            } else if (e97Var3.D3()) {
                this.simpleActionBar.setTitle(ag6.M0(2131753951, null));
                usa a3 = D.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, ag6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(ag6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(ag6.M0(2131745076, null));
                    }
                }
                if (b5 != 3) {
                    usa a4 = D.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, ag6.M0(2131747470, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, ag6.M0(2131745284, null));
                    }
                    this.W.setContentDescription(ag6.M0(2131754834, null));
                }
            }
        }
        FrameLayout eh6Var = new eh6(this, context);
        this.fragmentView = eh6Var;
        int i2 = lvb.h5;
        jwb.h(i2, getResourceProvider(), eh6Var);
        this.h0 = pl.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new zb1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, j0f.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = j0f.e(-1, -2, 83);
        e.bottomMargin = pl.M(1.0f) + pl.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            jwb.X(textView, lvb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pl.o());
            textView.setGravity(17);
            textView.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
            this.simpleActionBar.addView(textView, j0f.e(-2, 58, 1));
            textView.setText(ag6.M0(2131747469, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: kg6
                public final /* synthetic */ gh6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q45 q45Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    gh6 gh6Var = this.b;
                    byte b9 = 1;
                    byte b10 = 0;
                    switch (b6) {
                        case 0:
                            gh6Var.q0 = -1L;
                            gh6Var.K0 = true;
                            if (gh6Var.m0()) {
                                gh6Var.r0 = true;
                                gh6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (gh6Var.getParentActivity() != null && gh6Var.z0 != null && gh6Var.g0() && gh6Var.F != null) {
                                ok5 ok5Var = gh6Var.s;
                                if (ok5Var != null) {
                                    ok5Var.f(true);
                                }
                                kh7.e1().edit().putInt("proximityhint", 3).commit();
                                th6 h = gh6Var.getLocationController().h(gh6Var.m0);
                                if (gh6Var.y) {
                                    gh6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    gh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    nm4 nm4Var = gh6Var.L;
                                    if (nm4Var != null) {
                                        nm4Var.A();
                                        gh6Var.L = null;
                                    }
                                    gh6Var.y = true;
                                    gh6Var.r0().k(0L, 25, 0, null, new pg6(gh6Var, b8), new e86(gh6Var, h, (byte) 12));
                                    break;
                                } else {
                                    nm4 nm4Var2 = gh6Var.L;
                                    byte b11 = 6;
                                    if (nm4Var2 == null) {
                                        gh6Var.h0(500);
                                    } else {
                                        mj2 mj2Var = (mj2) nm4Var2.b;
                                        mj2Var.getClass();
                                        try {
                                            mze mzeVar = (mze) mj2Var.a;
                                            Parcel Q = mzeVar.Q(mzeVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            gh6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            b8d.j(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = uh3.D(gh6Var.m0) ? gh6Var.getMessagesController().X1(Long.valueOf(gh6Var.m0)) : null;
                                    Activity parentActivity = gh6Var.getParentActivity();
                                    og6 og6Var = new og6(gh6Var, b11);
                                    y54 y54Var = new y54(gh6Var, X1, (byte) 20);
                                    pg6 pg6Var = new pg6(gh6Var, b7);
                                    t39 t39Var = new t39(parentActivity);
                                    t39Var.a = null;
                                    t39Var.d = -1;
                                    t39Var.e = false;
                                    t39Var.f = false;
                                    t39Var.h = null;
                                    t39Var.n = new Rect();
                                    t39Var.x = true;
                                    t39Var.G = j63.h;
                                    t39Var.setWillNotDraw(false);
                                    t39Var.R = pg6Var;
                                    t39Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    jwb.x(t39Var, mutate, lvb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    t39Var.y = i3;
                                    p39 p39Var = new p39(t39Var.getContext());
                                    t39Var.w = p39Var;
                                    p39Var.setBackgroundDrawable(mutate);
                                    p39Var.setPadding(i3, (pl.M(8.0f) + rect.top) - 1, i3, 0);
                                    p39Var.setVisibility(4);
                                    t39Var.addView(p39Var, 0, j0f.e(-1, -2, 80));
                                    ag6.l();
                                    t39Var.P = ag6.g0.booleanValue();
                                    t39Var.N = X1;
                                    t39Var.J = og6Var;
                                    pw7 pw7Var = new pw7(parentActivity, null);
                                    t39Var.H = pw7Var;
                                    pw7Var.setTextOffset(pl.M(10.0f));
                                    pw7Var.setItemCount(5);
                                    pw7 pw7Var2 = new pw7(parentActivity, null);
                                    t39Var.I = pw7Var2;
                                    pw7Var2.setItemCount(5);
                                    pw7Var2.setTextOffset(-pl.M(10.0f));
                                    q39 q39Var = new q39(t39Var, parentActivity);
                                    t39Var.Q = q39Var;
                                    q39Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    q39Var.addView(frameLayout2, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(ag6.M0(2131748499, null));
                                    tg4.x(textView2, lvb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new d12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    q39Var.addView(linearLayout, j0f.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    t39Var.L = textView3;
                                    r39 r39Var = new r39(parentActivity);
                                    t39Var.K = r39Var;
                                    linearLayout.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
                                    pw7Var.setFormatter(new n39(t39Var, (byte) 0));
                                    pw7Var.setMinValue(0);
                                    pw7Var.setMaxValue(10);
                                    pw7Var.setWrapSelectorWheel(false);
                                    pw7Var.setTextOffset(pl.M(20.0f));
                                    n39 n39Var = new n39(t39Var, (byte) 1);
                                    pw7Var.setOnValueChangedListener(n39Var);
                                    pw7Var2.setMinValue(0);
                                    pw7Var2.setMaxValue(10);
                                    pw7Var2.setWrapSelectorWheel(false);
                                    pw7Var2.setTextOffset(-pl.M(20.0f));
                                    linearLayout.addView(pw7Var2, j0f.l(0.5f, 0, rt7.s4));
                                    pw7Var2.setFormatter(new n39(t39Var, (byte) 2));
                                    pw7Var2.setOnValueChangedListener(n39Var);
                                    pw7Var.setValue(0);
                                    pw7Var2.setValue(6);
                                    q39Var.addView(frameLayout3, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                                    r39Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                    r39Var.setGravity(17);
                                    jwb.X(r39Var, lvb.Ji, null);
                                    r39Var.setTextSize(1, 14.0f);
                                    r39Var.setMaxLines(2);
                                    r39Var.setTypeface(pl.o());
                                    r39Var.setBackgroundDrawable(dvb.f(lvb.Fi, 4.0f));
                                    frameLayout3.addView(r39Var, j0f.c(48.0f, -1));
                                    r39Var.setOnClickListener(new o39(t39Var, y54Var, b10));
                                    textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    jwb.X(textView3, lvb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, j0f.c(48.0f, -1));
                                    p39Var.addView(q39Var, j0f.e(-1, -2, 51));
                                    gh6Var.O = t39Var;
                                    ((FrameLayout) gh6Var.fragmentView).addView(t39Var, j0f.c(-1.0f, -1));
                                    t39 t39Var2 = gh6Var.O;
                                    t39Var2.r = false;
                                    AnimatorSet animatorSet = t39Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        t39Var2.s = null;
                                    }
                                    p39 p39Var2 = t39Var2.w;
                                    Point point = pl.q;
                                    p39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t39Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!t39Var2.r) {
                                        p39Var2.setVisibility(0);
                                        if (t39Var2.x) {
                                            t39Var2.setLayerType(2, null);
                                        }
                                        p39Var2.setTranslationY(p39Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        t39Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(p39Var2, (Property<p39, Float>) View.TRANSLATION_Y, 0.0f));
                                        t39Var2.s.setDuration(400L);
                                        t39Var2.s.setStartDelay(20L);
                                        t39Var2.s.setInterpolator(t39Var2.G);
                                        t39Var2.s.addListener(new s39(t39Var2, b9));
                                        rt7.e().k(101, 512);
                                        t39Var2.s.start();
                                    }
                                    t39Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                gh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ef4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = gh6Var.N0;
                            Activity parentActivity2 = gh6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (gh6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gh6Var.getParentActivity());
                                    int i4 = lvb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, gh6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, gh6Var.getResourceProvider());
                                    SpannableStringBuilder U2 = pl.U2(ag6.M0(2131746978, null));
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.U = U2;
                                    alertDialog$Builder.g(ag6.M0(2131746974, null), new og6(gh6Var, b7));
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    gh6Var.showDialog(qdVar);
                                    break;
                                }
                            } else if (gh6Var.g0() || b12 == 3) {
                                if ((gh6Var.J0 != null && b12 != 3) || gh6Var.H0 != null) {
                                    if (gh6Var.z0 != null && (q45Var = gh6Var.F) != null) {
                                        q45Var.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude()), gh6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (gh6Var.z0 != null && gh6Var.F != null) {
                                    ImageView imageView = gh6Var.a;
                                    int i5 = lvb.mj;
                                    jwb.s(imageView, i5, gh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    gh6Var.a.setTag(Integer.valueOf(i5));
                                    gh6Var.Q.L(null);
                                    gh6Var.K0 = false;
                                    gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        gta titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            hm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(x1e.l(getResourceProvider()));
            c.s(pl.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (pl.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(pl.M(18.0f), max, pl.M(18.0f), max);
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
        int i3 = lvb.mj;
        hvb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(ag6.M0(2131754826, null));
        this.Y.addView(this.a, j0f.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: kg6
            public final /* synthetic */ gh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q45 q45Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                gh6 gh6Var = this.b;
                byte b9 = 1;
                byte b10 = 0;
                switch (b62) {
                    case 0:
                        gh6Var.q0 = -1L;
                        gh6Var.K0 = true;
                        if (gh6Var.m0()) {
                            gh6Var.r0 = true;
                            gh6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (gh6Var.getParentActivity() != null && gh6Var.z0 != null && gh6Var.g0() && gh6Var.F != null) {
                            ok5 ok5Var = gh6Var.s;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            kh7.e1().edit().putInt("proximityhint", 3).commit();
                            th6 h = gh6Var.getLocationController().h(gh6Var.m0);
                            if (gh6Var.y) {
                                gh6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                gh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                nm4 nm4Var = gh6Var.L;
                                if (nm4Var != null) {
                                    nm4Var.A();
                                    gh6Var.L = null;
                                }
                                gh6Var.y = true;
                                gh6Var.r0().k(0L, 25, 0, null, new pg6(gh6Var, b8), new e86(gh6Var, h, (byte) 12));
                                break;
                            } else {
                                nm4 nm4Var2 = gh6Var.L;
                                byte b11 = 6;
                                if (nm4Var2 == null) {
                                    gh6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) nm4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        mze mzeVar = (mze) mj2Var.a;
                                        Parcel Q = mzeVar.Q(mzeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        gh6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        b8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(gh6Var.m0) ? gh6Var.getMessagesController().X1(Long.valueOf(gh6Var.m0)) : null;
                                Activity parentActivity = gh6Var.getParentActivity();
                                og6 og6Var = new og6(gh6Var, b11);
                                y54 y54Var = new y54(gh6Var, X1, (byte) 20);
                                pg6 pg6Var = new pg6(gh6Var, b7);
                                t39 t39Var = new t39(parentActivity);
                                t39Var.a = null;
                                t39Var.d = -1;
                                t39Var.e = false;
                                t39Var.f = false;
                                t39Var.h = null;
                                t39Var.n = new Rect();
                                t39Var.x = true;
                                t39Var.G = j63.h;
                                t39Var.setWillNotDraw(false);
                                t39Var.R = pg6Var;
                                t39Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                jwb.x(t39Var, mutate, lvb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                t39Var.y = i32;
                                p39 p39Var = new p39(t39Var.getContext());
                                t39Var.w = p39Var;
                                p39Var.setBackgroundDrawable(mutate);
                                p39Var.setPadding(i32, (pl.M(8.0f) + rect.top) - 1, i32, 0);
                                p39Var.setVisibility(4);
                                t39Var.addView(p39Var, 0, j0f.e(-1, -2, 80));
                                ag6.l();
                                t39Var.P = ag6.g0.booleanValue();
                                t39Var.N = X1;
                                t39Var.J = og6Var;
                                pw7 pw7Var = new pw7(parentActivity, null);
                                t39Var.H = pw7Var;
                                pw7Var.setTextOffset(pl.M(10.0f));
                                pw7Var.setItemCount(5);
                                pw7 pw7Var2 = new pw7(parentActivity, null);
                                t39Var.I = pw7Var2;
                                pw7Var2.setItemCount(5);
                                pw7Var2.setTextOffset(-pl.M(10.0f));
                                q39 q39Var = new q39(t39Var, parentActivity);
                                t39Var.Q = q39Var;
                                q39Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                q39Var.addView(frameLayout2, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(ag6.M0(2131748499, null));
                                tg4.x(textView2, lvb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                q39Var.addView(linearLayout, j0f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                t39Var.L = textView3;
                                r39 r39Var = new r39(parentActivity);
                                t39Var.K = r39Var;
                                linearLayout.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
                                pw7Var.setFormatter(new n39(t39Var, (byte) 0));
                                pw7Var.setMinValue(0);
                                pw7Var.setMaxValue(10);
                                pw7Var.setWrapSelectorWheel(false);
                                pw7Var.setTextOffset(pl.M(20.0f));
                                n39 n39Var = new n39(t39Var, (byte) 1);
                                pw7Var.setOnValueChangedListener(n39Var);
                                pw7Var2.setMinValue(0);
                                pw7Var2.setMaxValue(10);
                                pw7Var2.setWrapSelectorWheel(false);
                                pw7Var2.setTextOffset(-pl.M(20.0f));
                                linearLayout.addView(pw7Var2, j0f.l(0.5f, 0, rt7.s4));
                                pw7Var2.setFormatter(new n39(t39Var, (byte) 2));
                                pw7Var2.setOnValueChangedListener(n39Var);
                                pw7Var.setValue(0);
                                pw7Var2.setValue(6);
                                q39Var.addView(frameLayout3, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                                r39Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                r39Var.setGravity(17);
                                jwb.X(r39Var, lvb.Ji, null);
                                r39Var.setTextSize(1, 14.0f);
                                r39Var.setMaxLines(2);
                                r39Var.setTypeface(pl.o());
                                r39Var.setBackgroundDrawable(dvb.f(lvb.Fi, 4.0f));
                                frameLayout3.addView(r39Var, j0f.c(48.0f, -1));
                                r39Var.setOnClickListener(new o39(t39Var, y54Var, b10));
                                textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                textView3.setGravity(17);
                                jwb.X(textView3, lvb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, j0f.c(48.0f, -1));
                                p39Var.addView(q39Var, j0f.e(-1, -2, 51));
                                gh6Var.O = t39Var;
                                ((FrameLayout) gh6Var.fragmentView).addView(t39Var, j0f.c(-1.0f, -1));
                                t39 t39Var2 = gh6Var.O;
                                t39Var2.r = false;
                                AnimatorSet animatorSet = t39Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    t39Var2.s = null;
                                }
                                p39 p39Var2 = t39Var2.w;
                                Point point = pl.q;
                                p39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t39Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!t39Var2.r) {
                                    p39Var2.setVisibility(0);
                                    if (t39Var2.x) {
                                        t39Var2.setLayerType(2, null);
                                    }
                                    p39Var2.setTranslationY(p39Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    t39Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p39Var2, (Property<p39, Float>) View.TRANSLATION_Y, 0.0f));
                                    t39Var2.s.setDuration(400L);
                                    t39Var2.s.setStartDelay(20L);
                                    t39Var2.s.setInterpolator(t39Var2.G);
                                    t39Var2.s.addListener(new s39(t39Var2, b9));
                                    rt7.e().k(101, 512);
                                    t39Var2.s.start();
                                }
                                t39Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            gh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = gh6Var.N0;
                        Activity parentActivity2 = gh6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (gh6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gh6Var.getParentActivity());
                                int i4 = lvb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, gh6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, gh6Var.getResourceProvider());
                                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131746978, null));
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = U2;
                                alertDialog$Builder.g(ag6.M0(2131746974, null), new og6(gh6Var, b7));
                                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                gh6Var.showDialog(qdVar);
                                break;
                            }
                        } else if (gh6Var.g0() || b12 == 3) {
                            if ((gh6Var.J0 != null && b12 != 3) || gh6Var.H0 != null) {
                                if (gh6Var.z0 != null && (q45Var = gh6Var.F) != null) {
                                    q45Var.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude()), gh6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (gh6Var.z0 != null && gh6Var.F != null) {
                                ImageView imageView4 = gh6Var.a;
                                int i5 = lvb.mj;
                                jwb.s(imageView4, i5, gh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                gh6Var.a.setTag(Integer.valueOf(i5));
                                gh6Var.Q.L(null);
                                gh6Var.K0 = false;
                                gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude())));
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
        jwb.X(this.b, lvb.Fi, this.resourceProvider);
        this.b.setTypeface(pl.o());
        this.b.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.b.setText(ag6.M0(2131748487, null));
        this.Y.addView(this.b, j0f.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: kg6
            public final /* synthetic */ gh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q45 q45Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                gh6 gh6Var = this.b;
                byte b9 = 1;
                byte b10 = 0;
                switch (b62) {
                    case 0:
                        gh6Var.q0 = -1L;
                        gh6Var.K0 = true;
                        if (gh6Var.m0()) {
                            gh6Var.r0 = true;
                            gh6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (gh6Var.getParentActivity() != null && gh6Var.z0 != null && gh6Var.g0() && gh6Var.F != null) {
                            ok5 ok5Var = gh6Var.s;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            kh7.e1().edit().putInt("proximityhint", 3).commit();
                            th6 h = gh6Var.getLocationController().h(gh6Var.m0);
                            if (gh6Var.y) {
                                gh6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                gh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                nm4 nm4Var = gh6Var.L;
                                if (nm4Var != null) {
                                    nm4Var.A();
                                    gh6Var.L = null;
                                }
                                gh6Var.y = true;
                                gh6Var.r0().k(0L, 25, 0, null, new pg6(gh6Var, b8), new e86(gh6Var, h, (byte) 12));
                                break;
                            } else {
                                nm4 nm4Var2 = gh6Var.L;
                                byte b11 = 6;
                                if (nm4Var2 == null) {
                                    gh6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) nm4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        mze mzeVar = (mze) mj2Var.a;
                                        Parcel Q = mzeVar.Q(mzeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        gh6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        b8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(gh6Var.m0) ? gh6Var.getMessagesController().X1(Long.valueOf(gh6Var.m0)) : null;
                                Activity parentActivity = gh6Var.getParentActivity();
                                og6 og6Var = new og6(gh6Var, b11);
                                y54 y54Var = new y54(gh6Var, X1, (byte) 20);
                                pg6 pg6Var = new pg6(gh6Var, b7);
                                t39 t39Var = new t39(parentActivity);
                                t39Var.a = null;
                                t39Var.d = -1;
                                t39Var.e = false;
                                t39Var.f = false;
                                t39Var.h = null;
                                t39Var.n = new Rect();
                                t39Var.x = true;
                                t39Var.G = j63.h;
                                t39Var.setWillNotDraw(false);
                                t39Var.R = pg6Var;
                                t39Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                jwb.x(t39Var, mutate, lvb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                t39Var.y = i32;
                                p39 p39Var = new p39(t39Var.getContext());
                                t39Var.w = p39Var;
                                p39Var.setBackgroundDrawable(mutate);
                                p39Var.setPadding(i32, (pl.M(8.0f) + rect.top) - 1, i32, 0);
                                p39Var.setVisibility(4);
                                t39Var.addView(p39Var, 0, j0f.e(-1, -2, 80));
                                ag6.l();
                                t39Var.P = ag6.g0.booleanValue();
                                t39Var.N = X1;
                                t39Var.J = og6Var;
                                pw7 pw7Var = new pw7(parentActivity, null);
                                t39Var.H = pw7Var;
                                pw7Var.setTextOffset(pl.M(10.0f));
                                pw7Var.setItemCount(5);
                                pw7 pw7Var2 = new pw7(parentActivity, null);
                                t39Var.I = pw7Var2;
                                pw7Var2.setItemCount(5);
                                pw7Var2.setTextOffset(-pl.M(10.0f));
                                q39 q39Var = new q39(t39Var, parentActivity);
                                t39Var.Q = q39Var;
                                q39Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                q39Var.addView(frameLayout2, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ag6.M0(2131748499, null));
                                tg4.x(textView22, lvb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                q39Var.addView(linearLayout, j0f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                t39Var.L = textView3;
                                r39 r39Var = new r39(parentActivity);
                                t39Var.K = r39Var;
                                linearLayout.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
                                pw7Var.setFormatter(new n39(t39Var, (byte) 0));
                                pw7Var.setMinValue(0);
                                pw7Var.setMaxValue(10);
                                pw7Var.setWrapSelectorWheel(false);
                                pw7Var.setTextOffset(pl.M(20.0f));
                                n39 n39Var = new n39(t39Var, (byte) 1);
                                pw7Var.setOnValueChangedListener(n39Var);
                                pw7Var2.setMinValue(0);
                                pw7Var2.setMaxValue(10);
                                pw7Var2.setWrapSelectorWheel(false);
                                pw7Var2.setTextOffset(-pl.M(20.0f));
                                linearLayout.addView(pw7Var2, j0f.l(0.5f, 0, rt7.s4));
                                pw7Var2.setFormatter(new n39(t39Var, (byte) 2));
                                pw7Var2.setOnValueChangedListener(n39Var);
                                pw7Var.setValue(0);
                                pw7Var2.setValue(6);
                                q39Var.addView(frameLayout3, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                                r39Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                r39Var.setGravity(17);
                                jwb.X(r39Var, lvb.Ji, null);
                                r39Var.setTextSize(1, 14.0f);
                                r39Var.setMaxLines(2);
                                r39Var.setTypeface(pl.o());
                                r39Var.setBackgroundDrawable(dvb.f(lvb.Fi, 4.0f));
                                frameLayout3.addView(r39Var, j0f.c(48.0f, -1));
                                r39Var.setOnClickListener(new o39(t39Var, y54Var, b10));
                                textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                textView3.setGravity(17);
                                jwb.X(textView3, lvb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, j0f.c(48.0f, -1));
                                p39Var.addView(q39Var, j0f.e(-1, -2, 51));
                                gh6Var.O = t39Var;
                                ((FrameLayout) gh6Var.fragmentView).addView(t39Var, j0f.c(-1.0f, -1));
                                t39 t39Var2 = gh6Var.O;
                                t39Var2.r = false;
                                AnimatorSet animatorSet = t39Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    t39Var2.s = null;
                                }
                                p39 p39Var2 = t39Var2.w;
                                Point point = pl.q;
                                p39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t39Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!t39Var2.r) {
                                    p39Var2.setVisibility(0);
                                    if (t39Var2.x) {
                                        t39Var2.setLayerType(2, null);
                                    }
                                    p39Var2.setTranslationY(p39Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    t39Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p39Var2, (Property<p39, Float>) View.TRANSLATION_Y, 0.0f));
                                    t39Var2.s.setDuration(400L);
                                    t39Var2.s.setStartDelay(20L);
                                    t39Var2.s.setInterpolator(t39Var2.G);
                                    t39Var2.s.addListener(new s39(t39Var2, b9));
                                    rt7.e().k(101, 512);
                                    t39Var2.s.start();
                                }
                                t39Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            gh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = gh6Var.N0;
                        Activity parentActivity2 = gh6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (gh6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gh6Var.getParentActivity());
                                int i4 = lvb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, gh6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, gh6Var.getResourceProvider());
                                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131746978, null));
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = U2;
                                alertDialog$Builder.g(ag6.M0(2131746974, null), new og6(gh6Var, b7));
                                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                gh6Var.showDialog(qdVar);
                                break;
                            }
                        } else if (gh6Var.g0() || b12 == 3) {
                            if ((gh6Var.J0 != null && b12 != 3) || gh6Var.H0 != null) {
                                if (gh6Var.z0 != null && (q45Var = gh6Var.F) != null) {
                                    q45Var.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude()), gh6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (gh6Var.z0 != null && gh6Var.F != null) {
                                ImageView imageView4 = gh6Var.a;
                                int i5 = lvb.mj;
                                jwb.s(imageView4, i5, gh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                gh6Var.a.setTag(Integer.valueOf(i5));
                                gh6Var.Q.L(null);
                                gh6Var.K0 = false;
                                gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude())));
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
        jwb.s(this.c, lvb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(ag6.M0(2131754842, null));
        this.X.addView(this.c, j0f.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: kg6
            public final /* synthetic */ gh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q45 q45Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                gh6 gh6Var = this.b;
                byte b9 = 1;
                byte b10 = 0;
                switch (b62) {
                    case 0:
                        gh6Var.q0 = -1L;
                        gh6Var.K0 = true;
                        if (gh6Var.m0()) {
                            gh6Var.r0 = true;
                            gh6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (gh6Var.getParentActivity() != null && gh6Var.z0 != null && gh6Var.g0() && gh6Var.F != null) {
                            ok5 ok5Var = gh6Var.s;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                            }
                            kh7.e1().edit().putInt("proximityhint", 3).commit();
                            th6 h = gh6Var.getLocationController().h(gh6Var.m0);
                            if (gh6Var.y) {
                                gh6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                gh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                nm4 nm4Var = gh6Var.L;
                                if (nm4Var != null) {
                                    nm4Var.A();
                                    gh6Var.L = null;
                                }
                                gh6Var.y = true;
                                gh6Var.r0().k(0L, 25, 0, null, new pg6(gh6Var, b8), new e86(gh6Var, h, (byte) 12));
                                break;
                            } else {
                                nm4 nm4Var2 = gh6Var.L;
                                byte b11 = 6;
                                if (nm4Var2 == null) {
                                    gh6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) nm4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        mze mzeVar = (mze) mj2Var.a;
                                        Parcel Q = mzeVar.Q(mzeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        gh6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        b8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(gh6Var.m0) ? gh6Var.getMessagesController().X1(Long.valueOf(gh6Var.m0)) : null;
                                Activity parentActivity = gh6Var.getParentActivity();
                                og6 og6Var = new og6(gh6Var, b11);
                                y54 y54Var = new y54(gh6Var, X1, (byte) 20);
                                pg6 pg6Var = new pg6(gh6Var, b7);
                                t39 t39Var = new t39(parentActivity);
                                t39Var.a = null;
                                t39Var.d = -1;
                                t39Var.e = false;
                                t39Var.f = false;
                                t39Var.h = null;
                                t39Var.n = new Rect();
                                t39Var.x = true;
                                t39Var.G = j63.h;
                                t39Var.setWillNotDraw(false);
                                t39Var.R = pg6Var;
                                t39Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                jwb.x(t39Var, mutate, lvb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                t39Var.y = i32;
                                p39 p39Var = new p39(t39Var.getContext());
                                t39Var.w = p39Var;
                                p39Var.setBackgroundDrawable(mutate);
                                p39Var.setPadding(i32, (pl.M(8.0f) + rect.top) - 1, i32, 0);
                                p39Var.setVisibility(4);
                                t39Var.addView(p39Var, 0, j0f.e(-1, -2, 80));
                                ag6.l();
                                t39Var.P = ag6.g0.booleanValue();
                                t39Var.N = X1;
                                t39Var.J = og6Var;
                                pw7 pw7Var = new pw7(parentActivity, null);
                                t39Var.H = pw7Var;
                                pw7Var.setTextOffset(pl.M(10.0f));
                                pw7Var.setItemCount(5);
                                pw7 pw7Var2 = new pw7(parentActivity, null);
                                t39Var.I = pw7Var2;
                                pw7Var2.setItemCount(5);
                                pw7Var2.setTextOffset(-pl.M(10.0f));
                                q39 q39Var = new q39(t39Var, parentActivity);
                                t39Var.Q = q39Var;
                                q39Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                q39Var.addView(frameLayout2, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(ag6.M0(2131748499, null));
                                tg4.x(textView22, lvb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                q39Var.addView(linearLayout, j0f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                t39Var.L = textView3;
                                r39 r39Var = new r39(parentActivity);
                                t39Var.K = r39Var;
                                linearLayout.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
                                pw7Var.setFormatter(new n39(t39Var, (byte) 0));
                                pw7Var.setMinValue(0);
                                pw7Var.setMaxValue(10);
                                pw7Var.setWrapSelectorWheel(false);
                                pw7Var.setTextOffset(pl.M(20.0f));
                                n39 n39Var = new n39(t39Var, (byte) 1);
                                pw7Var.setOnValueChangedListener(n39Var);
                                pw7Var2.setMinValue(0);
                                pw7Var2.setMaxValue(10);
                                pw7Var2.setWrapSelectorWheel(false);
                                pw7Var2.setTextOffset(-pl.M(20.0f));
                                linearLayout.addView(pw7Var2, j0f.l(0.5f, 0, rt7.s4));
                                pw7Var2.setFormatter(new n39(t39Var, (byte) 2));
                                pw7Var2.setOnValueChangedListener(n39Var);
                                pw7Var.setValue(0);
                                pw7Var2.setValue(6);
                                q39Var.addView(frameLayout3, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                                r39Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                r39Var.setGravity(17);
                                jwb.X(r39Var, lvb.Ji, null);
                                r39Var.setTextSize(1, 14.0f);
                                r39Var.setMaxLines(2);
                                r39Var.setTypeface(pl.o());
                                r39Var.setBackgroundDrawable(dvb.f(lvb.Fi, 4.0f));
                                frameLayout3.addView(r39Var, j0f.c(48.0f, -1));
                                r39Var.setOnClickListener(new o39(t39Var, y54Var, b10));
                                textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                textView3.setGravity(17);
                                jwb.X(textView3, lvb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, j0f.c(48.0f, -1));
                                p39Var.addView(q39Var, j0f.e(-1, -2, 51));
                                gh6Var.O = t39Var;
                                ((FrameLayout) gh6Var.fragmentView).addView(t39Var, j0f.c(-1.0f, -1));
                                t39 t39Var2 = gh6Var.O;
                                t39Var2.r = false;
                                AnimatorSet animatorSet = t39Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    t39Var2.s = null;
                                }
                                p39 p39Var2 = t39Var2.w;
                                Point point = pl.q;
                                p39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (t39Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!t39Var2.r) {
                                    p39Var2.setVisibility(0);
                                    if (t39Var2.x) {
                                        t39Var2.setLayerType(2, null);
                                    }
                                    p39Var2.setTranslationY(p39Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    t39Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p39Var2, (Property<p39, Float>) View.TRANSLATION_Y, 0.0f));
                                    t39Var2.s.setDuration(400L);
                                    t39Var2.s.setStartDelay(20L);
                                    t39Var2.s.setInterpolator(t39Var2.G);
                                    t39Var2.s.addListener(new s39(t39Var2, b9));
                                    rt7.e().k(101, 512);
                                    t39Var2.s.start();
                                }
                                t39Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            gh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = gh6Var.N0;
                        Activity parentActivity2 = gh6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (gh6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gh6Var.getParentActivity());
                                int i4 = lvb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, gh6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, gh6Var.getResourceProvider());
                                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131746978, null));
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = U2;
                                alertDialog$Builder.g(ag6.M0(2131746974, null), new og6(gh6Var, b7));
                                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                gh6Var.showDialog(qdVar);
                                break;
                            }
                        } else if (gh6Var.g0() || b12 == 3) {
                            if ((gh6Var.J0 != null && b12 != 3) || gh6Var.H0 != null) {
                                if (gh6Var.z0 != null && (q45Var = gh6Var.F) != null) {
                                    q45Var.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude()), gh6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (gh6Var.z0 != null && gh6Var.F != null) {
                                ImageView imageView42 = gh6Var.a;
                                int i5 = lvb.mj;
                                jwb.s(imageView42, i5, gh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                gh6Var.a.setTag(Integer.valueOf(i5));
                                gh6Var.Q.L(null);
                                gh6Var.K0 = false;
                                gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new do5(gh6Var.z0.getLatitude(), gh6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = uh3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        e97 e97Var4 = this.J0;
        if (e97Var4 != null && e97Var4.D3()) {
            e97 e97Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = e97Var5.k;
            if (message2.date + e97.o1(message2).period > currentTime && (!ne2.T(M0) || M0.megagroup)) {
                th6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (uh3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ok5 ok5Var = new ok5(context, 1);
                this.s = ok5Var;
                ok5Var.setLayerType(i, null);
                ok5 ok5Var2 = this.s;
                ok5Var2.d = 4000L;
                ok5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, pl.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, j0f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, pl.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                eh6Var.addView(this.e, j0f.c(-1.0f, -1));
                this.e.setOnTouchListener(new d12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                jwb.s(this.f, lvb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, j0f.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = lvb.X5;
                jwb.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(pl.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(ag6.M0(2131747857, null));
                TextView m = xq8.m(this.e, this.h, j0f.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                jwb.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
                this.e.addView(this.n, j0f.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new su((byte) 25, context, (Object) this);
                hm0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                mm0 mm0Var = new mm0(getResourceProvider());
                mm0Var.e = new w00((byte) 21);
                mm0Var.f(-1, 553648127);
                mm0Var.e(0, 0);
                mm0Var.d(372454195, 0);
                float O = pl.O(8.0f);
                float f = -pl.O(0.6666667f);
                mm0Var.n = O;
                mm0Var.r = f;
                mm0Var.f = pl.O(0.55f);
                mm0Var.h = 0.0f;
                c2.q(mm0Var);
                c2.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
                c2.r(pl.M(12.0f));
                this.Z = c2;
                su suVar = this.R;
                long j = this.m0;
                hvb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                wg6 wg6Var2 = new wg6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = wg6Var2;
                suVar.setAdapter(wg6Var2);
                su suVar2 = this.R;
                g96 g96Var = new g96(1, false);
                this.V = g96Var;
                suVar2.setLayoutManager(g96Var);
                if (this.T0 != null) {
                    this.S0 = new q95(context, this.resourceProvider);
                    zg6 zg6Var = new zg6(this, context, new tpa(this), this, new yg6(this), getResourceProvider());
                    this.R0 = zg6Var;
                    jwb.h(i2, getResourceProvider(), zg6Var);
                    this.R0.addView(this.S0, j0f.e(-1, 32, 55));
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
                eh6Var.addView(this.R, j0f.e(-1, -1, 51));
                e97Var = this.J0;
                if (e97Var != null && (message = e97Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    wg6 wg6Var3 = this.Q;
                    wg6Var3.I = this.J0.k.media.address;
                    wg6Var3.Q();
                }
                this.R.setOnScrollListener(new tg6(this, b3));
                ((yd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new y54(this, context, (byte) 18));
                this.R.setOnItemClickListener(new hd9(this) { // from class: ng6
                    public final /* synthetic */ gh6 b;

                    {
                        this.b = this;
                    }

                    @Override // hd9
                    public final void c(int i5, View view) {
                        e97 e97Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        gh6 gh6Var = this.b;
                        switch (b7) {
                            case 0:
                                gh6Var.q0 = -1L;
                                byte b8 = gh6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (e97Var6 = gh6Var.J0) != null && (!e97Var6.D3() || b8 == 6)) {
                                            q45 q45Var = gh6Var.F;
                                            if (q45Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                                                q45Var.b(((fcf) j2).newCameraUpdateLatLngZoom(new do5(geoPoint.lat, geoPoint._long), gh6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (gh6Var.M0 != null && gh6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = pl.c0(gh6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = pl.c0(gh6Var.A0.getLongitude());
                                                gh6Var.M0.b(tL_messageMediaGeo, gh6Var.N0, true, 0, 0L);
                                                gh6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !gh6Var.getLocationController().i(gh6Var.m0) || gh6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !gh6Var.getLocationController().i(gh6Var.m0) || gh6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = gh6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof bh6) {
                                                            bh6 bh6Var = (bh6) I;
                                                            gh6Var.q0 = bh6Var.a;
                                                            if (gh6Var.r0) {
                                                                gh6Var.r0 = false;
                                                                gh6Var.R0();
                                                            }
                                                            gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(bh6Var.e.a(), gh6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        gh6Var.M0.b((TLRPC.TL_messageMediaVenue) I, gh6Var.N0, true, 0, 0L);
                                                        gh6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!gh6Var.getLocationController().i(gh6Var.m0)) {
                                                    gh6Var.C0(false);
                                                    break;
                                                } else {
                                                    gh6Var.getLocationController().k(gh6Var.m0);
                                                    gh6Var.Q.f();
                                                    gh6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                gh6Var.C0(gh6Var.getLocationController().h(gh6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            gh6Var.getLocationController().k(gh6Var.m0);
                                            gh6Var.Q.f();
                                            gh6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        q45 q45Var2 = gh6Var.F;
                                        if (q45Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = gh6Var.H0.geo_point;
                                            q45Var2.b(((fcf) j3).newCameraUpdateLatLngZoom(new do5(geoPoint2.lat, geoPoint2._long), gh6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) gh6Var.Q.I(i5)) != null) {
                                    if (gh6Var.m0 != 0) {
                                        qd[] qdVarArr = {new qd(3, null, gh6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = gh6Var.getMessagesController().h1(-gh6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        qdVarArr[0].setOnCancelListener(new fu0(gh6Var, gh6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new oa5(gh6Var, qdVarArr, tL_messageMediaVenue, b10)), b9));
                                        gh6Var.showDialog(qdVarArr[0]);
                                        break;
                                    } else {
                                        gh6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        gh6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                gh6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                eh6Var.addView(this.P, eh6Var.indexOfChild(this.R), j0f.e(-1, -1, 51));
                ao5 onCreateMapView = ((fcf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((fu) ((rn2) onCreateMapView).b).setAlpha(0.0f);
                ao5 ao5Var = this.H;
                rn2 rn2Var = (rn2) ao5Var;
                rn2Var.c = new og6(this, b2);
                rn2Var.d = new og6(this, b3);
                rn2Var.e = new pg6(this, (byte) 7);
                new Thread(new qg6(this, ao5Var, b3)).start();
                e97Var2 = this.J0;
                if (e97Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, j0f.e(62, 76, 49));
                            bf0 bf0Var = new bf0(context);
                            bf0Var.setRoundRadius(pl.M(26.0f));
                            bf0Var.g(M0, new pc0(M0));
                            frameLayout2.addView(bf0Var, j0f.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = tg4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, j0f.e(28, 48, 49));
                            this.U = k;
                        }
                        td9 td9Var = new td9(context, null);
                        this.S = td9Var;
                        byte b7 = 8;
                        td9Var.setVisibility(8);
                        this.S.setLayoutManager(new g96(1, false));
                        z52 z52Var2 = new z52(this, context, getResourceProvider(), b == 8);
                        this.T = z52Var2;
                        z52Var2.n = new og6(this, b7);
                        eh6Var.addView(this.S, j0f.e(-1, -1, 51));
                        this.S.setOnScrollListener(new tg6(this, b2));
                        this.S.setOnItemClickListener(new hd9(this) { // from class: ng6
                            public final /* synthetic */ gh6 b;

                            {
                                this.b = this;
                            }

                            @Override // hd9
                            public final void c(int i5, View view) {
                                e97 e97Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                gh6 gh6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        gh6Var.q0 = -1L;
                                        byte b8 = gh6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (e97Var6 = gh6Var.J0) != null && (!e97Var6.D3() || b8 == 6)) {
                                                    q45 q45Var = gh6Var.F;
                                                    if (q45Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                                                        q45Var.b(((fcf) j2).newCameraUpdateLatLngZoom(new do5(geoPoint.lat, geoPoint._long), gh6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (gh6Var.M0 != null && gh6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = pl.c0(gh6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = pl.c0(gh6Var.A0.getLongitude());
                                                        gh6Var.M0.b(tL_messageMediaGeo, gh6Var.N0, true, 0, 0L);
                                                        gh6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !gh6Var.getLocationController().i(gh6Var.m0) || gh6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !gh6Var.getLocationController().i(gh6Var.m0) || gh6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = gh6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof bh6) {
                                                                    bh6 bh6Var = (bh6) I;
                                                                    gh6Var.q0 = bh6Var.a;
                                                                    if (gh6Var.r0) {
                                                                        gh6Var.r0 = false;
                                                                        gh6Var.R0();
                                                                    }
                                                                    gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(bh6Var.e.a(), gh6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                gh6Var.M0.b((TLRPC.TL_messageMediaVenue) I, gh6Var.N0, true, 0, 0L);
                                                                gh6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!gh6Var.getLocationController().i(gh6Var.m0)) {
                                                            gh6Var.C0(false);
                                                            break;
                                                        } else {
                                                            gh6Var.getLocationController().k(gh6Var.m0);
                                                            gh6Var.Q.f();
                                                            gh6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        gh6Var.C0(gh6Var.getLocationController().h(gh6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    gh6Var.getLocationController().k(gh6Var.m0);
                                                    gh6Var.Q.f();
                                                    gh6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                q45 q45Var2 = gh6Var.F;
                                                if (q45Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = gh6Var.H0.geo_point;
                                                    q45Var2.b(((fcf) j3).newCameraUpdateLatLngZoom(new do5(geoPoint2.lat, geoPoint2._long), gh6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) gh6Var.Q.I(i5)) != null) {
                                            if (gh6Var.m0 != 0) {
                                                qd[] qdVarArr = {new qd(3, null, gh6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = gh6Var.getMessagesController().h1(-gh6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                qdVarArr[0].setOnCancelListener(new fu0(gh6Var, gh6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new oa5(gh6Var, qdVarArr, tL_messageMediaVenue, b10)), b9));
                                                gh6Var.showDialog(qdVarArr[0]);
                                                break;
                                            } else {
                                                gh6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                gh6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        gh6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        e97 e97Var6 = this.J0;
                        if (e97Var6 != null && b == 6) {
                            wg6 wg6Var4 = this.Q;
                            wg6Var4.O = e97Var6;
                            wg6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(pl.M(10.0f));
                            undoViewArr[i5].setTranslationZ(pl.M(5.0f));
                            FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = pl.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = lvb.lj;
                            jwb.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        dh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        eh6Var.addView(this.navigationBarFadeView, j0f.e(-1, 0, 80));
                        baseSimpleGlass.k(eh6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new ks0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        td9 td9Var2 = this.S;
                        if (td9Var2 != null) {
                            this.glassEngine.b(td9Var2);
                        }
                        if (baseSimpleGlass.g != null && tla.f()) {
                            this.e0 = new uo6(new pg6(this, (byte) 2));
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
        ok5 ok5Var3 = new ok5(context, 1);
        this.s = ok5Var3;
        ok5Var3.setLayerType(i, null);
        ok5 ok5Var22 = this.s;
        ok5Var22.d = 4000L;
        ok5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, pl.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, j0f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, pl.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        eh6Var.addView(this.e, j0f.c(-1.0f, -1));
        this.e.setOnTouchListener(new d12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        jwb.s(this.f, lvb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, j0f.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = lvb.X5;
        jwb.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(pl.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(ag6.M0(2131747857, null));
        TextView m2 = xq8.m(this.e, this.h, j0f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        jwb.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        this.e.addView(this.n, j0f.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new su((byte) 25, context, (Object) this);
        hm0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        mm0 mm0Var2 = new mm0(getResourceProvider());
        mm0Var2.e = new w00((byte) 21);
        mm0Var2.f(-1, 553648127);
        mm0Var2.e(0, 0);
        mm0Var2.d(372454195, 0);
        float O2 = pl.O(8.0f);
        float f2 = -pl.O(0.6666667f);
        mm0Var2.n = O2;
        mm0Var2.r = f2;
        mm0Var2.f = pl.O(0.55f);
        mm0Var2.h = 0.0f;
        c22.q(mm0Var2);
        c22.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        c22.r(pl.M(12.0f));
        this.Z = c22;
        su suVar3 = this.R;
        long j2 = this.m0;
        hvb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        wg6 wg6Var22 = new wg6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = wg6Var22;
        suVar3.setAdapter(wg6Var22);
        su suVar22 = this.R;
        g96 g96Var2 = new g96(1, false);
        this.V = g96Var2;
        suVar22.setLayoutManager(g96Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        eh6Var.addView(this.R, j0f.e(-1, -1, 51));
        e97Var = this.J0;
        if (e97Var != null) {
            wg6 wg6Var32 = this.Q;
            wg6Var32.I = this.J0.k.media.address;
            wg6Var32.Q();
        }
        this.R.setOnScrollListener(new tg6(this, b3));
        ((yd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new y54(this, context, (byte) 18));
        this.R.setOnItemClickListener(new hd9(this) { // from class: ng6
            public final /* synthetic */ gh6 b;

            {
                this.b = this;
            }

            @Override // hd9
            public final void c(int i52, View view2) {
                e97 e97Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                gh6 gh6Var = this.b;
                switch (b72) {
                    case 0:
                        gh6Var.q0 = -1L;
                        byte b8 = gh6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (e97Var62 = gh6Var.J0) != null && (!e97Var62.D3() || b8 == 6)) {
                                    q45 q45Var = gh6Var.F;
                                    if (q45Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                                        q45Var.b(((fcf) j22).newCameraUpdateLatLngZoom(new do5(geoPoint.lat, geoPoint._long), gh6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (gh6Var.M0 != null && gh6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = pl.c0(gh6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = pl.c0(gh6Var.A0.getLongitude());
                                        gh6Var.M0.b(tL_messageMediaGeo, gh6Var.N0, true, 0, 0L);
                                        gh6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !gh6Var.getLocationController().i(gh6Var.m0) || gh6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !gh6Var.getLocationController().i(gh6Var.m0) || gh6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = gh6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof bh6) {
                                                    bh6 bh6Var = (bh6) I;
                                                    gh6Var.q0 = bh6Var.a;
                                                    if (gh6Var.r0) {
                                                        gh6Var.r0 = false;
                                                        gh6Var.R0();
                                                    }
                                                    gh6Var.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(bh6Var.e.a(), gh6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                gh6Var.M0.b((TLRPC.TL_messageMediaVenue) I, gh6Var.N0, true, 0, 0L);
                                                gh6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!gh6Var.getLocationController().i(gh6Var.m0)) {
                                            gh6Var.C0(false);
                                            break;
                                        } else {
                                            gh6Var.getLocationController().k(gh6Var.m0);
                                            gh6Var.Q.f();
                                            gh6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        gh6Var.C0(gh6Var.getLocationController().h(gh6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    gh6Var.getLocationController().k(gh6Var.m0);
                                    gh6Var.Q.f();
                                    gh6Var.finishFragment();
                                    break;
                                }
                            } else {
                                q45 q45Var2 = gh6Var.F;
                                if (q45Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = gh6Var.H0.geo_point;
                                    q45Var2.b(((fcf) j3).newCameraUpdateLatLngZoom(new do5(geoPoint2.lat, geoPoint2._long), gh6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) gh6Var.Q.I(i52)) != null) {
                            if (gh6Var.m0 != 0) {
                                qd[] qdVarArr = {new qd(3, null, gh6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = gh6Var.getMessagesController().h1(-gh6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                qdVarArr[0].setOnCancelListener(new fu0(gh6Var, gh6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new oa5(gh6Var, qdVarArr, tL_messageMediaVenue, b10)), b9));
                                gh6Var.showDialog(qdVarArr[0]);
                                break;
                            } else {
                                gh6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                gh6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        gh6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        eh6Var.addView(this.P, eh6Var.indexOfChild(this.R), j0f.e(-1, -1, 51));
        ao5 onCreateMapView2 = ((fcf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((fu) ((rn2) onCreateMapView2).b).setAlpha(0.0f);
        ao5 ao5Var2 = this.H;
        rn2 rn2Var2 = (rn2) ao5Var2;
        rn2Var2.c = new og6(this, b2);
        rn2Var2.d = new og6(this, b3);
        rn2Var2.e = new pg6(this, (byte) 7);
        new Thread(new qg6(this, ao5Var2, b3)).start();
        e97Var2 = this.J0;
        if (e97Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        nu5 nu5Var = this.mSystemInsets;
        int i = nu5Var.b;
        int i2 = nu5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = dh0.h(i) - pl.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        td9 td9Var = this.S;
        if (td9Var != null) {
            td9Var.setClipToPadding(false);
            dh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wg6 wg6Var;
        wg6 wg6Var2;
        if (i == rt7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == rt7.A4) {
            this.k0 = false;
            wg6 wg6Var3 = this.Q;
            if (wg6Var3 != null) {
                wg6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == rt7.B4) {
            this.k0 = true;
            wg6 wg6Var4 = this.Q;
            if (wg6Var4 != null) {
                wg6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == rt7.I4) {
            wg6 wg6Var5 = this.Q;
            if (wg6Var5 != null) {
                wg6Var5.f();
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
                e97 e97Var = (e97) arrayList.get(i3);
                boolean D3 = e97Var.D3();
                TLRPC.Message message = e97Var.k;
                if (D3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && uh3.D(e97.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    nm4 nm4Var = this.L;
                    if (nm4Var != null) {
                        nm4Var.A();
                        this.L = null;
                    }
                }
            }
            if (!z || (wg6Var2 = this.Q) == null) {
                return;
            }
            wg6Var2.N(this.o0);
            return;
        }
        if (i == rt7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                e97 e97Var2 = (e97) arrayList2.get(i4);
                if (e97Var2.D3()) {
                    TLRPC.Message message2 = e97Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    bh6 bh6Var = (bh6) this.p0.f(peer != null ? e97.C1(peer) : e97.B0(message2));
                    if (bh6Var != null) {
                        th6 h = getLocationController().h(longValue);
                        if (h == null || h.b != e97Var2.f1()) {
                            TLRPC.Message message3 = e97Var2.k;
                            bh6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            do5 do5Var = new do5(geoPoint.lat, geoPoint._long);
                            bh6Var.e.b(do5Var);
                            if (this.q0 == bh6Var.a) {
                                this.F.b(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(bh6Var.e.a()));
                            }
                            p45 p45Var = bh6Var.f;
                            if (p45Var != null) {
                                p45Var.a();
                                bh6Var.f.b(do5Var);
                                int i5 = e97Var2.k.media.heading;
                                if (i5 != 0) {
                                    bh6Var.f.c(i5);
                                    if (!bh6Var.g) {
                                        bh6Var.f.a.a(m1e.b(R.drawable.map_pin_cone2));
                                        bh6Var.g = true;
                                    }
                                } else if (bh6Var.g) {
                                    bh6Var.f.c(0.0f);
                                    bh6Var.f.a.a(m1e.b(R.drawable.map_pin_circle));
                                    bh6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (wg6Var = this.Q) != null) {
                wg6Var.f();
                t39 t39Var = this.O;
                if (t39Var != null) {
                    t39Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = lvb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        td9 td9Var = this.S;
        if (td9Var != null && td9Var.getVisibility() == 0) {
            td9 td9Var2 = this.S;
            sl0.a(td9Var2, canvas, rectF, td9Var2, viewGroup);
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
            ao5 ao5Var = this.H;
            fu fuVar = ao5Var != null ? (fu) ((rn2) ao5Var).b : null;
            if (fuVar != null && fuVar.getParent() == this.P && fuVar.getVisibility() == 0 && fuVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && pqc.c(this.d0, this.P, rectF2)) {
                    if (fuVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (fuVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(fuVar.getX(), fuVar.getY(), fuVar.getX() + fuVar.getWidth(), fuVar.getY() + fuVar.getHeight());
                    this.e0.a(canvas, rectF2, fuVar.getAlpha());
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
            int M = pl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(rt7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            su suVar = this.R;
            sl0.a(suVar, canvas2, rectF, suVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        hm0 hm0Var = this.Z;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        su suVar = this.R;
        if (suVar != null) {
            suVar.invalidate();
        }
        if (this.F != null) {
            int i = pl.B(getThemedColor(lvb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((fcf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    nm4 nm4Var = this.L;
                    if (nm4Var != null) {
                        nm4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                nm4 nm4Var2 = this.L;
                if (nm4Var2 != null) {
                    nm4Var2.E(-16777216);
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
                    int i = lvb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = ag6.M0(2131749293, null);
                    alertDialog$Builder.j(ag6.M0(2131751763, null), new og6(this, (byte) 5));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ef4.g(e, true);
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
            arrayList.add(new lwb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.wj));
            i++;
        }
        arrayList.add(new lwb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        usa usaVar = this.r;
        arrayList.add(new lwb(usaVar != null ? usaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.j5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.jj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.kj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.pj));
        arrayList.add(new lwb(this.R, 393216, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.ej));
        arrayList.add(new lwb(this.R, 393216, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.hj));
        arrayList.add(new lwb(this.R, 393248, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.dj));
        arrayList.add(new lwb(this.R, 393248, new Class[]{uba.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.gj));
        arrayList.add(new lwb(this.R, 196608, new Class[]{vh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (kwb) null, lvb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        f9f mzeVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<ho5> asList = Arrays.asList(new go5(), new fo5());
        wn5 onCreateCircleOptions = ((fcf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        oj2 oj2Var = (oj2) ((ap3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        oj2Var.getClass();
        oj2Var.a = latLng;
        double d = i;
        oj2 oj2Var2 = (oj2) ((ap3) onCreateCircleOptions).a;
        oj2Var2.b = d;
        if (s0()) {
            oj2Var2.d = -1771658281;
            oj2Var2.e = 476488663;
        } else {
            oj2Var2.d = -1774024971;
            oj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (ho5 ho5Var : asList) {
            if (ho5Var instanceof go5) {
                arrayList.add(new x73(20.0f, (byte) 1));
            } else if (ho5Var instanceof fo5) {
                arrayList.add(new x73(20.0f, (byte) 0));
            }
        }
        oj2Var2.r = arrayList;
        oj2Var2.c = 2.0f;
        q45 q45Var = this.F;
        cq4 cq4Var = q45Var.a;
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            rtd.b(R, oj2Var2);
            Parcel Q = yieVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = w4f.b;
            if (readStrongBinder == null) {
                mzeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                mzeVar = queryLocalInterface instanceof f9f ? (f9f) queryLocalInterface : new mze(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            mj2 mj2Var = new mj2(mzeVar);
            nm4 nm4Var = new nm4(q45Var, mj2Var, z, (byte) 4);
            q45Var.c.put(mj2Var, nm4Var);
            this.L = nm4Var;
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final Bitmap i0(bh6 bh6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pl.M(62.0f), pl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, pl.M(62.0f), pl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                pc0 pc0Var = new pc0((hvb) null);
                TLRPC.User user = bh6Var.c;
                if (user != null) {
                    pc0Var.q(user);
                } else {
                    TLRPC.Chat chat = bh6Var.d;
                    if (chat != null) {
                        pc0Var.p(chat);
                    }
                }
                canvas.translate(pl.M(6.0f), pl.M(6.0f));
                pc0Var.setBounds(0, 0, pl.M(50.0f), pl.M(50.0f));
                pc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = bh6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : bh6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = pl.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(pl.M(6.0f), pl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(pl.M(6.0f), pl.M(6.0f), pl.M(56.0f), pl.M(56.0f));
                    canvas.drawRoundRect(rectF, pl.M(25.0f), pl.M(25.0f), paint);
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
                ef4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mo2.h(getThemedColor(lvb.d6)) > 0.699999988079071d;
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
        yn5 onCreateLatLngBoundsBuilder = this.n0 ? ((fcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((or3) onCreateLatLngBoundsBuilder).S(new do5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && e97.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new sw4((Object) this, (byte) 18)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, pl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    or3 or3Var = (or3) onCreateLatLngBoundsBuilder;
                    do5 a = or3Var.P().a();
                    do5 z0 = z0(a, 100.0d, 100.0d);
                    or3Var.S(z0(a, -100.0d, -100.0d));
                    or3Var.S(z0);
                    o45 P = or3Var.P();
                    if (arrayList.size() > 1) {
                        try {
                            vn5 newCameraUpdateLatLngBounds = ((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(P, pl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ef4.g(e, true);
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
                bh6 bh6Var = (bh6) arrayList2.get(i2);
                p45 p45Var = bh6Var.e;
                if (p45Var != null && (message = bh6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(p45Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new do5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    yn5 onCreateLatLngBoundsBuilder = ((fcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        do5 do5Var = (do5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((or3) onCreateLatLngBoundsBuilder).S(do5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = do5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = do5Var.b;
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
                                ef4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ef4.g(e, z2);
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
                        or3 or3Var = (or3) onCreateLatLngBoundsBuilder;
                        or3Var.S(new do5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        or3Var.S(new do5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((fcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((or3) onCreateLatLngBoundsBuilder).P(), pl.M(60.0f)));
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
                    this.O0 = wx6.y(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = wx6.y(73.0f, measuredHeight, i);
                } else {
                    this.O0 = wx6.y(66.0f, measuredHeight, i);
                }
                zg6 zg6Var = this.R0;
                if (zg6Var != null && zg6Var.Y(8) > 0) {
                    this.O0 -= pl.M(200.0f);
                }
                this.c0 = pl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = pl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((fu) ((rn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    q45 q45Var = this.F;
                    if (q45Var != null) {
                        q45Var.n(pl.M(70.0f), 0, pl.M(70.0f), o0());
                    }
                    ((fu) ((rn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -pl.M(i2));
                N0(false);
                this.R.post(new ix1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return pl.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        t39 t39Var = this.O;
        if (t39Var == null) {
            ao5 ao5Var = this.H;
            if (ao5Var == null || ((GLSurfaceView) ((rn2) ao5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            t39Var.a();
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
        getNotificationCenter().b(this, rt7.s);
        rt7.e().b(this, rt7.A4);
        rt7.e().b(this, rt7.B4);
        rt7.e().b(this, rt7.I4);
        e97 e97Var = this.J0;
        if (e97Var != null && e97Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, rt7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uo6 uo6Var = this.e0;
        if (uo6Var != null) {
            uo6Var.i = true;
            uo6Var.g = false;
            uo6Var.f();
            uo6Var.d = null;
            uo6Var.e = null;
            uo6Var.f = null;
        }
        rt7.e().n(this, rt7.A4);
        rt7.e().n(this, rt7.B4);
        rt7.e().n(this, rt7.I4);
        getNotificationCenter().n(this, rt7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rt7.o0);
        M0();
        if (this.G0 != null) {
            try {
                ((oo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            ao5 ao5Var = this.H;
            if (ao5Var != null) {
                ((rn2) ao5Var).w();
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        wg6 wg6Var = this.Q;
        if (wg6Var != null) {
            wg6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
        }
        pg6 pg6Var = this.Q0;
        if (pg6Var != null) {
            pl.r(pg6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bh6 bh6Var = (bh6) arrayList.get(i);
            ImageReceiver imageReceiver = bh6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                bh6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        du9 du9Var;
        super.onLowMemory();
        ao5 ao5Var = this.H;
        if (ao5Var == null || !this.x0 || (du9Var = (du9) ((c5c) ((fu) ((rn2) ao5Var).b).b).b) == null) {
            return;
        }
        try {
            h9f h9fVar = (h9f) du9Var.c;
            h9fVar.V(h9fVar.R(), 6);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ao5 ao5Var = this.H;
        if (ao5Var != null && this.x0) {
            try {
                ((rn2) ao5Var).z();
            } catch (Exception e) {
                ef4.g(e, true);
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
                ((oo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        pl.X2(getParentActivity(), this.classGuid);
        pl.A2(getParentActivity(), this.classGuid);
        ao5 ao5Var = this.H;
        if (ao5Var != null && this.x0) {
            try {
                ((rn2) ao5Var).B();
            } catch (Throwable th) {
                ef4.g(th, true);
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
        pg6 pg6Var = this.Q0;
        if (pg6Var != null) {
            pl.r(pg6Var);
            pl.f3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            usa usaVar = this.r;
            if (usaVar == null || usaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(lvb.j5));
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((fu) ((rn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((fu) ((rn2) this.H).b).getParent()).removeView((fu) ((rn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((fu) ((rn2) this.H).b, 0, j0f.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((fu) ((rn2) this.H).b, 0, j0f.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return pl.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(e97.B0(this.J0.k));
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
        long B0 = e97.B0(this.J0.k);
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
        return (getResourceProvider() == null && lvb.I.o()) || pl.B(getThemedColor(lvb.d6)) < 0.721f;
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
        q45 q45Var = this.F;
        if (equals) {
            e = q45Var.e();
            f = 4.0f;
        } else {
            e = q45Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        q45 q45Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        q45Var2.b(((fcf) j).newCameraUpdateLatLngZoom(new do5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        pg6 pg6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (pg6Var = this.Q0) == null) {
            return;
        }
        pl.f3(pg6Var, 5000L);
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
        th6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = uh6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = pl.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = pl.c0(location.getLongitude());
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
            inputMedia.heading = uh6.e(location);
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
            e97 e97Var = h.h;
            if (e97Var != null && (message = e97Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().t1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            rt7.e().k(rt7.I4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = kh7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (uh3.D(this.m0)) {
            this.s.u(ag6.a0("ProximityTooltioUser", null, 2131746286, bjc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(ag6.M0(2131746287, null));
        }
        this.s.w();
    }
}
