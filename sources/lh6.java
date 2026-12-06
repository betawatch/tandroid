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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class lh6 extends e implements ut7 {
    public Location A0;
    public int B0;
    public lr2 C0;
    public v45 D0;
    public boolean E;
    public boolean E0;
    public w45 F;
    public zn5 F0;
    public bo5 G;
    public tg6 G0;
    public go5 H;
    public TLRPC.TL_channelLocation H0;
    public bo5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public k97 J0;
    public float K;
    public boolean K0;
    public xp4 L;
    public boolean L0;
    public double M;
    public hh6 M0;
    public boolean N;
    public final byte N0;
    public c49 O;
    public int O0;
    public b6 P;
    public fh6 P0;
    public bh6 Q;
    public ug6 Q0;
    public xu R;
    public eh6 R0;
    public ce9 S;
    public w95 S0;
    public e62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public l96 V;
    public boolean V0;
    public hta W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public lm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public hta d;
    public TextureView d0;
    public LinearLayout e;
    public ap6 e0;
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
    public final qm6 p0;
    public long q0;
    public hta r;
    public boolean r0;
    public uk5 s;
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
    public lh6(int i) {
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
        this.p0 = new qm6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (ul.q.x - a.getCurrentActionBarHeight()) - ul.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        ul.b0();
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

    public static jo5 z0(jo5 jo5Var, double d, double d2) {
        double d3 = jo5Var.a;
        return new jo5(d3 + Math.toDegrees(d / 6366198.0d), jo5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        go5 go5Var = this.H;
        if (go5Var == null || (gLSurfaceView = (GLSurfaceView) ((vn2) go5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new j86(this, gLSurfaceView, (byte) 11));
        return true;
    }

    public final void B0(gh6 gh6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (gh6Var == null || (message = gh6Var.b) == null) {
            k97 k97Var = this.J0;
            if (k97Var != null) {
                TLRPC.GeoPoint geoPoint = k97Var.k.media.geo;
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
        boolean z = j21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User X1 = ai3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(xj.B(getParentActivity(), z, X1, new zj7() { // from class: wg6
            @Override // zj7
            public final void a(int i) {
                boolean z2 = z;
                lh6.this.w0(i, X1, z2);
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
            ku kuVar = (ku) ((vn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(kuVar, TextureView.class);
            this.d0 = textureView2;
            ap6 ap6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(kuVar, SurfaceView.class) : null;
            if (ap6Var.d != surfaceView2) {
                ap6Var.d = surfaceView2;
                ap6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof ih6)) {
                    this.d0.setSurfaceTextureListener(new ih6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof ih6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new ih6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        gh6 gh6Var = (gh6) this.p0.f(getUserConfig().e());
        yh6 h = getLocationController().h(this.m0);
        if (gh6Var != null && h != null && gh6Var.b.id == h.b) {
            jo5 jo5Var = new jo5(location.getLatitude(), location.getLongitude());
            gh6Var.e.b(jo5Var);
            v45 v45Var = gh6Var.f;
            if (v45Var != null) {
                v45Var.b(jo5Var);
            }
            if (this.q0 == gh6Var.a) {
                this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gh6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            jo5 jo5Var2 = new jo5(location.getLatitude(), location.getLongitude());
            bh6 bh6Var = this.Q;
            if (bh6Var != null) {
                bh6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jo5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jo5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        c49 c49Var = this.O;
        if (c49Var != null) {
            c49Var.c(true);
        }
        xp4 xp4Var = this.L;
        if (xp4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            rj2 rj2Var = (rj2) xp4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            rj2Var.getClass();
            try {
                qze qzeVar = (qze) rj2Var.a;
                Parcel R = qzeVar.R();
                wtd.b(R, latLng);
                qzeVar.V(R, 3);
            } catch (RemoteException e) {
                i8d.j(e);
                return;
            }
        }
        lr2 lr2Var = this.C0;
        if (lr2Var != null) {
            lr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        lm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(c2e.l(getResourceProvider()));
        c.s(ul.M(23.0f));
        c.r(ul.M(6.0f));
        view.setBackground(c);
        b7f.a(view);
    }

    public final void G0(k97 k97Var) {
        this.J0 = k97Var;
        this.m0 = k97.B0(k97Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(gh6 gh6Var) {
        if (gh6Var.h == null) {
            TLRPC.User user = gh6Var.c;
            TLRPC.Chat chat = gh6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            uc0 uc0Var = new uc0((nvb) null);
            if (user != null) {
                uc0Var.q(user);
            } else {
                uc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new c64(this, gh6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, uc0Var, null);
            gh6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = ul.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = ul.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = zh6.e(this.z0);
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
        c49 c49Var = this.O;
        if (c49Var != null) {
            c49Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(n63.h).setDuration(420L).withEndAction(new tic((byte) 24, this, z)).start();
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
        lr2 lr2Var = this.C0;
        if (lr2Var == null) {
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
                lr2Var = new lr2(new tg6(this, (byte) 3));
                this.C0 = lr2Var;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        lr2Var.a(this.z0);
        lr2 lr2Var2 = this.C0;
        if (lr2Var2.f) {
            return;
        }
        try {
            if (lr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                lr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                lr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    lr2Var2.d = lr2Var2.b.getDefaultSensor(1);
                    lr2Var2.e = lr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = lr2Var2.c;
            if (sensor != null) {
                lr2Var2.b.registerListener(lr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = lr2Var2.d;
                if (sensor2 == null || lr2Var2.e == null) {
                    return;
                }
                lr2Var2.b.registerListener(lr2Var2, sensor2, 1);
                lr2Var2.b.registerListener(lr2Var2, lr2Var2.e, 1);
            }
            lr2Var2.f = true;
            lr2Var2.I = 0L;
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            zn5 onCreateLocationRequest = ((uo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((s45) onCreateLocationRequest).c();
            ((s45) this.F0).b();
            ((s45) this.F0).a();
            this.G0 = new tg6(this, (byte) 2);
        }
        try {
            ((uo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void M0() {
        lr2 lr2Var = this.C0;
        if (lr2Var == null || !lr2Var.f) {
            return;
        }
        lr2Var.f = false;
        lr2Var.x = false;
        try {
            lr2Var.b.unregisterListener(lr2Var);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        ef9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -ul.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            go5 go5Var = this.H;
            if (i2 <= 0) {
                if (((ku) ((vn2) go5Var).b).getVisibility() == 0) {
                    ((ku) ((vn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((ku) ((vn2) go5Var).b).getVisibility() == 4) {
                ((ku) ((vn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((ku) ((vn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ez6.x(53.0f, i2 - this.h0, ul.M(46.0f) + hh0.h(this.mSystemInsets.b)) - ul.M(7.0f)) / ul.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - ul.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((ku) ((vn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            w45 w45Var = this.F;
            if (w45Var != null) {
                w45Var.n(ul.M(70.0f), 0, ul.M(70.0f), o0());
            }
            ((ku) ((vn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        ce9 ce9Var = this.S;
        if (!z) {
            ce9Var.setEmptyView(this.e);
            return;
        }
        ce9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        go5 go5Var;
        b6 b6Var;
        ap6 ap6Var = this.e0;
        if (ap6Var == null || (go5Var = this.H) == null) {
            return;
        }
        ku kuVar = (ku) ((vn2) go5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && kuVar.getParent() != null && kuVar.getVisibility() == 0;
        if (ap6Var.g != z) {
            ap6Var.g = z;
            if (z) {
                ap6Var.c();
            } else {
                ap6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        lr2 lr2Var = this.C0;
        boolean z2 = lr2Var != null && lr2Var.H;
        try {
            v45 v45Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (v45Var == null) {
                xu4 xu4Var = (xu4) ((lcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((up6) xu4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                up6 up6Var = (up6) xu4Var.b;
                up6Var.r = true;
                up6Var.e = 0.5f;
                up6Var.f = 0.5f;
                up6Var.d = r1e.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(xu4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                tp6 tp6Var = v45Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                tp6Var.getClass();
                try {
                    uuf uufVar = (uuf) tp6Var.a;
                    Parcel R = uufVar.R();
                    wtd.b(R, latLng);
                    uufVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new ur2(e);
                }
            }
            v45 v45Var2 = this.D0;
            if (v45Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    v45Var2.a.a(r1e.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            if4.g(e2, true);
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
            TLRPC.Message message = ((gh6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.n5));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.Hi));
        hashSet.add(Integer.valueOf(svb.dj));
        hashSet.add(Integer.valueOf(svb.gj));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.vj));
    }

    public final gh6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = k97.C1(message.from_id);
        qm6 qm6Var = this.p0;
        gh6 gh6Var = (gh6) qm6Var.f(C1);
        if (gh6Var == null) {
            gh6Var = new gh6();
            gh6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                gh6Var.c = getMessagesController().X1(Long.valueOf(gh6Var.b.from_id.user_id));
                gh6Var.a = gh6Var.b.from_id.user_id;
            } else {
                long B0 = k97.B0(message);
                if (ai3.D(B0)) {
                    gh6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    gh6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                gh6Var.a = B0;
            }
            H0(gh6Var);
            try {
                xu4 xu4Var = (xu4) ((lcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                up6 up6Var = (up6) xu4Var.b;
                up6 up6Var2 = (up6) xu4Var.b;
                up6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(gh6Var);
                if (i0 != null) {
                    up6Var2.d = r1e.a(i0);
                    up6Var2.e = 0.5f;
                    up6Var2.f = 0.8010882f;
                    gh6Var.e = this.F.a(xu4Var);
                    if (!ijc.D(gh6Var.c)) {
                        xu4 xu4Var2 = (xu4) ((lcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((up6) xu4Var2.b).a = new LatLng(d, d2);
                        up6 up6Var3 = (up6) xu4Var2.b;
                        up6Var3.r = true;
                        up6Var3.e = 0.5f;
                        up6Var3.f = 0.5f;
                        v45 a = this.F.a(xu4Var2);
                        gh6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            gh6Var.f.a.a(r1e.b(R.drawable.map_pin_cone2));
                            gh6Var.g = true;
                        } else {
                            a.c(0.0f);
                            gh6Var.f.a.a(r1e.b(R.drawable.map_pin_circle));
                            gh6Var.g = false;
                        }
                    }
                    this.o0.add(gh6Var);
                    qm6Var.k(gh6Var.a, gh6Var);
                    yh6 h = getLocationController().h(this.m0);
                    if (gh6Var.a == getUserConfig().e() && h != null && gh6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        tp6 tp6Var = gh6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        tp6Var.getClass();
                        try {
                            uuf uufVar = (uuf) tp6Var.a;
                            Parcel R = uufVar.R();
                            wtd.b(R, latLng);
                            uufVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new ur2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        } else {
            gh6Var.b = message;
            tp6 tp6Var2 = gh6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            tp6Var2.getClass();
            try {
                uuf uufVar2 = (uuf) tp6Var2.a;
                Parcel R2 = uufVar2.R();
                wtd.b(R2, latLng2);
                uufVar2.V(R2, 3);
                if (this.q0 == gh6Var.a) {
                    this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gh6Var.e.a()));
                }
            } catch (RemoteException e3) {
                i8d.j(e3);
                return null;
            }
        }
        c49 c49Var = this.O;
        if (c49Var != null) {
            c49Var.c(true);
        }
        R0();
        return gh6Var;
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
        k97 k97Var;
        k97 k97Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        bh6 bh6Var = this.Q;
        if (bh6Var != null) {
            bh6Var.F();
        }
        e62 e62Var = this.T;
        if (e62Var != null) {
            e62Var.F();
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
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zg6(this));
        gta D = this.simpleActionBar.D();
        hta a = D.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, fg6.M0(2131748434, null));
        this.d.e(3, R.drawable.msg_satellite, fg6.M0(2131745621, null));
        this.d.e(4, R.drawable.msg_hybrid, fg6.M0(2131749022, null));
        this.d.setContentDescription(fg6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(fg6.M0(2131752178, null));
        } else {
            k97 k97Var3 = this.J0;
            if (k97Var3 == null) {
                this.simpleActionBar.setTitle(fg6.M0(2131745129, null));
                if (b5 != 4) {
                    hta a2 = D.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new u20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(fg6.M0(2131745509, null));
                    this.r.setContentDescription(fg6.M0(2131745509, null));
                }
            } else if (k97Var3.D3()) {
                this.simpleActionBar.setTitle(fg6.M0(2131753951, null));
                hta a3 = D.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, fg6.M0(2131750427, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(fg6.M0(2131752178, null));
                    } else {
                        this.simpleActionBar.setTitle(fg6.M0(2131745077, null));
                    }
                }
                if (b5 != 3) {
                    hta a4 = D.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, fg6.M0(2131747471, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, fg6.M0(2131745285, null));
                    }
                    this.W.setContentDescription(fg6.M0(2131754834, null));
                }
            }
        }
        FrameLayout jh6Var = new jh6(this, context);
        this.fragmentView = jh6Var;
        int i2 = svb.h5;
        qwb.h(i2, getResourceProvider(), jh6Var);
        this.h0 = ul.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new ec1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, n0f.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = n0f.e(-1, -2, 83);
        e.bottomMargin = ul.M(1.0f) + ul.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            qwb.X(textView, svb.kj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(ul.o());
            textView.setGravity(17);
            textView.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
            this.simpleActionBar.addView(textView, n0f.e(-2, 58, 1));
            textView.setText(fg6.M0(2131747470, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: pg6
                public final /* synthetic */ lh6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    w45 w45Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    lh6 lh6Var = this.b;
                    byte b9 = 1;
                    byte b10 = 0;
                    switch (b6) {
                        case 0:
                            lh6Var.q0 = -1L;
                            lh6Var.K0 = true;
                            if (lh6Var.m0()) {
                                lh6Var.r0 = true;
                                lh6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (lh6Var.getParentActivity() != null && lh6Var.z0 != null && lh6Var.g0() && lh6Var.F != null) {
                                uk5 uk5Var = lh6Var.s;
                                if (uk5Var != null) {
                                    uk5Var.f(true);
                                }
                                qh7.e1().edit().putInt("proximityhint", 3).commit();
                                yh6 h = lh6Var.getLocationController().h(lh6Var.m0);
                                if (lh6Var.y) {
                                    lh6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    lh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    xp4 xp4Var = lh6Var.L;
                                    if (xp4Var != null) {
                                        xp4Var.C();
                                        lh6Var.L = null;
                                    }
                                    lh6Var.y = true;
                                    lh6Var.r0().k(0L, 25, 0, null, new ug6(lh6Var, b8), new j86(lh6Var, h, (byte) 12));
                                    break;
                                } else {
                                    xp4 xp4Var2 = lh6Var.L;
                                    byte b11 = 6;
                                    if (xp4Var2 == null) {
                                        lh6Var.h0(500);
                                    } else {
                                        rj2 rj2Var = (rj2) xp4Var2.b;
                                        rj2Var.getClass();
                                        try {
                                            qze qzeVar = (qze) rj2Var.a;
                                            Parcel Q = qzeVar.Q(qzeVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            lh6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            i8d.j(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = ai3.D(lh6Var.m0) ? lh6Var.getMessagesController().X1(Long.valueOf(lh6Var.m0)) : null;
                                    Activity parentActivity = lh6Var.getParentActivity();
                                    tg6 tg6Var = new tg6(lh6Var, b11);
                                    c64 c64Var = new c64(lh6Var, X1, (byte) 20);
                                    ug6 ug6Var = new ug6(lh6Var, b7);
                                    c49 c49Var = new c49(parentActivity);
                                    c49Var.a = null;
                                    c49Var.d = -1;
                                    c49Var.e = false;
                                    c49Var.f = false;
                                    c49Var.h = null;
                                    c49Var.n = new Rect();
                                    c49Var.x = true;
                                    c49Var.G = n63.h;
                                    c49Var.setWillNotDraw(false);
                                    c49Var.R = ug6Var;
                                    c49Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    qwb.x(c49Var, mutate, svb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    c49Var.y = i3;
                                    y39 y39Var = new y39(c49Var.getContext());
                                    c49Var.w = y39Var;
                                    y39Var.setBackgroundDrawable(mutate);
                                    y39Var.setPadding(i3, (ul.M(8.0f) + rect.top) - 1, i3, 0);
                                    y39Var.setVisibility(4);
                                    c49Var.addView(y39Var, 0, n0f.e(-1, -2, 80));
                                    fg6.l();
                                    c49Var.P = fg6.g0.booleanValue();
                                    c49Var.N = X1;
                                    c49Var.J = tg6Var;
                                    ww7 ww7Var = new ww7(parentActivity, null);
                                    c49Var.H = ww7Var;
                                    ww7Var.setTextOffset(ul.M(10.0f));
                                    ww7Var.setItemCount(5);
                                    ww7 ww7Var2 = new ww7(parentActivity, null);
                                    c49Var.I = ww7Var2;
                                    ww7Var2.setItemCount(5);
                                    ww7Var2.setTextOffset(-ul.M(10.0f));
                                    z39 z39Var = new z39(c49Var, parentActivity);
                                    c49Var.Q = z39Var;
                                    z39Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    z39Var.addView(frameLayout2, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(fg6.M0(2131748500, null));
                                    xg4.w(textView2, svb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new i12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    z39Var.addView(linearLayout, n0f.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    c49Var.L = textView3;
                                    a49 a49Var = new a49(parentActivity);
                                    c49Var.K = a49Var;
                                    linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                                    ww7Var.setFormatter(new w39(c49Var, (byte) 0));
                                    ww7Var.setMinValue(0);
                                    ww7Var.setMaxValue(10);
                                    ww7Var.setWrapSelectorWheel(false);
                                    ww7Var.setTextOffset(ul.M(20.0f));
                                    w39 w39Var = new w39(c49Var, (byte) 1);
                                    ww7Var.setOnValueChangedListener(w39Var);
                                    ww7Var2.setMinValue(0);
                                    ww7Var2.setMaxValue(10);
                                    ww7Var2.setWrapSelectorWheel(false);
                                    ww7Var2.setTextOffset(-ul.M(20.0f));
                                    linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                    ww7Var2.setFormatter(new w39(c49Var, (byte) 2));
                                    ww7Var2.setOnValueChangedListener(w39Var);
                                    ww7Var.setValue(0);
                                    ww7Var2.setValue(6);
                                    z39Var.addView(frameLayout3, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                    a49Var.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                    a49Var.setGravity(17);
                                    qwb.X(a49Var, svb.Hi, null);
                                    a49Var.setTextSize(1, 14.0f);
                                    a49Var.setMaxLines(2);
                                    a49Var.setTypeface(ul.o());
                                    a49Var.setBackgroundDrawable(jvb.f(svb.Di, 4.0f));
                                    frameLayout3.addView(a49Var, n0f.c(48.0f, -1));
                                    a49Var.setOnClickListener(new x39(c49Var, c64Var, b10));
                                    textView3.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    qwb.X(textView3, svb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, n0f.c(48.0f, -1));
                                    y39Var.addView(z39Var, n0f.e(-1, -2, 51));
                                    lh6Var.O = c49Var;
                                    ((FrameLayout) lh6Var.fragmentView).addView(c49Var, n0f.c(-1.0f, -1));
                                    c49 c49Var2 = lh6Var.O;
                                    c49Var2.r = false;
                                    AnimatorSet animatorSet = c49Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        c49Var2.s = null;
                                    }
                                    y39 y39Var2 = c49Var2.w;
                                    Point point = ul.q;
                                    y39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c49Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!c49Var2.r) {
                                        y39Var2.setVisibility(0);
                                        if (c49Var2.x) {
                                            c49Var2.setLayerType(2, null);
                                        }
                                        y39Var2.setTranslationY(y39Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        c49Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(y39Var2, (Property<y39, Float>) View.TRANSLATION_Y, 0.0f));
                                        c49Var2.s.setDuration(400L);
                                        c49Var2.s.setStartDelay(20L);
                                        c49Var2.s.setInterpolator(c49Var2.G);
                                        c49Var2.s.addListener(new b49(c49Var2, b9));
                                        yt7.e().k(101, 512);
                                        c49Var2.s.start();
                                    }
                                    c49Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                lh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                if4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = lh6Var.N0;
                            Activity parentActivity2 = lh6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (lh6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh6Var.getParentActivity());
                                    int i4 = svb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, lh6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, lh6Var.getResourceProvider());
                                    SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746979, null));
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.U = U2;
                                    alertDialog$Builder.g(fg6.M0(2131746975, null), new tg6(lh6Var, b7));
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    lh6Var.showDialog(wdVar);
                                    break;
                                }
                            } else if (lh6Var.g0() || b12 == 3) {
                                if ((lh6Var.J0 != null && b12 != 3) || lh6Var.H0 != null) {
                                    if (lh6Var.z0 != null && (w45Var = lh6Var.F) != null) {
                                        w45Var.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude()), lh6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (lh6Var.z0 != null && lh6Var.F != null) {
                                    ImageView imageView = lh6Var.a;
                                    int i5 = svb.kj;
                                    qwb.s(imageView, i5, lh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    lh6Var.a.setTag(Integer.valueOf(i5));
                                    lh6Var.Q.L(null);
                                    lh6Var.K0 = false;
                                    lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        tta titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            lm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(c2e.l(getResourceProvider()));
            c.s(ul.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (ul.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(ul.M(18.0f), max, ul.M(18.0f), max);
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
        int i3 = svb.kj;
        nvb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(fg6.M0(2131754826, null));
        this.Y.addView(this.a, n0f.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: pg6
            public final /* synthetic */ lh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w45 w45Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                lh6 lh6Var = this.b;
                byte b9 = 1;
                byte b10 = 0;
                switch (b62) {
                    case 0:
                        lh6Var.q0 = -1L;
                        lh6Var.K0 = true;
                        if (lh6Var.m0()) {
                            lh6Var.r0 = true;
                            lh6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lh6Var.getParentActivity() != null && lh6Var.z0 != null && lh6Var.g0() && lh6Var.F != null) {
                            uk5 uk5Var = lh6Var.s;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            qh7.e1().edit().putInt("proximityhint", 3).commit();
                            yh6 h = lh6Var.getLocationController().h(lh6Var.m0);
                            if (lh6Var.y) {
                                lh6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                xp4 xp4Var = lh6Var.L;
                                if (xp4Var != null) {
                                    xp4Var.C();
                                    lh6Var.L = null;
                                }
                                lh6Var.y = true;
                                lh6Var.r0().k(0L, 25, 0, null, new ug6(lh6Var, b8), new j86(lh6Var, h, (byte) 12));
                                break;
                            } else {
                                xp4 xp4Var2 = lh6Var.L;
                                byte b11 = 6;
                                if (xp4Var2 == null) {
                                    lh6Var.h0(500);
                                } else {
                                    rj2 rj2Var = (rj2) xp4Var2.b;
                                    rj2Var.getClass();
                                    try {
                                        qze qzeVar = (qze) rj2Var.a;
                                        Parcel Q = qzeVar.Q(qzeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lh6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        i8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ai3.D(lh6Var.m0) ? lh6Var.getMessagesController().X1(Long.valueOf(lh6Var.m0)) : null;
                                Activity parentActivity = lh6Var.getParentActivity();
                                tg6 tg6Var = new tg6(lh6Var, b11);
                                c64 c64Var = new c64(lh6Var, X1, (byte) 20);
                                ug6 ug6Var = new ug6(lh6Var, b7);
                                c49 c49Var = new c49(parentActivity);
                                c49Var.a = null;
                                c49Var.d = -1;
                                c49Var.e = false;
                                c49Var.f = false;
                                c49Var.h = null;
                                c49Var.n = new Rect();
                                c49Var.x = true;
                                c49Var.G = n63.h;
                                c49Var.setWillNotDraw(false);
                                c49Var.R = ug6Var;
                                c49Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                qwb.x(c49Var, mutate, svb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                c49Var.y = i32;
                                y39 y39Var = new y39(c49Var.getContext());
                                c49Var.w = y39Var;
                                y39Var.setBackgroundDrawable(mutate);
                                y39Var.setPadding(i32, (ul.M(8.0f) + rect.top) - 1, i32, 0);
                                y39Var.setVisibility(4);
                                c49Var.addView(y39Var, 0, n0f.e(-1, -2, 80));
                                fg6.l();
                                c49Var.P = fg6.g0.booleanValue();
                                c49Var.N = X1;
                                c49Var.J = tg6Var;
                                ww7 ww7Var = new ww7(parentActivity, null);
                                c49Var.H = ww7Var;
                                ww7Var.setTextOffset(ul.M(10.0f));
                                ww7Var.setItemCount(5);
                                ww7 ww7Var2 = new ww7(parentActivity, null);
                                c49Var.I = ww7Var2;
                                ww7Var2.setItemCount(5);
                                ww7Var2.setTextOffset(-ul.M(10.0f));
                                z39 z39Var = new z39(c49Var, parentActivity);
                                c49Var.Q = z39Var;
                                z39Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                z39Var.addView(frameLayout2, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(fg6.M0(2131748500, null));
                                xg4.w(textView2, svb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new i12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                z39Var.addView(linearLayout, n0f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                c49Var.L = textView3;
                                a49 a49Var = new a49(parentActivity);
                                c49Var.K = a49Var;
                                linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var.setFormatter(new w39(c49Var, (byte) 0));
                                ww7Var.setMinValue(0);
                                ww7Var.setMaxValue(10);
                                ww7Var.setWrapSelectorWheel(false);
                                ww7Var.setTextOffset(ul.M(20.0f));
                                w39 w39Var = new w39(c49Var, (byte) 1);
                                ww7Var.setOnValueChangedListener(w39Var);
                                ww7Var2.setMinValue(0);
                                ww7Var2.setMaxValue(10);
                                ww7Var2.setWrapSelectorWheel(false);
                                ww7Var2.setTextOffset(-ul.M(20.0f));
                                linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var2.setFormatter(new w39(c49Var, (byte) 2));
                                ww7Var2.setOnValueChangedListener(w39Var);
                                ww7Var.setValue(0);
                                ww7Var2.setValue(6);
                                z39Var.addView(frameLayout3, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                a49Var.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                a49Var.setGravity(17);
                                qwb.X(a49Var, svb.Hi, null);
                                a49Var.setTextSize(1, 14.0f);
                                a49Var.setMaxLines(2);
                                a49Var.setTypeface(ul.o());
                                a49Var.setBackgroundDrawable(jvb.f(svb.Di, 4.0f));
                                frameLayout3.addView(a49Var, n0f.c(48.0f, -1));
                                a49Var.setOnClickListener(new x39(c49Var, c64Var, b10));
                                textView3.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                textView3.setGravity(17);
                                qwb.X(textView3, svb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, n0f.c(48.0f, -1));
                                y39Var.addView(z39Var, n0f.e(-1, -2, 51));
                                lh6Var.O = c49Var;
                                ((FrameLayout) lh6Var.fragmentView).addView(c49Var, n0f.c(-1.0f, -1));
                                c49 c49Var2 = lh6Var.O;
                                c49Var2.r = false;
                                AnimatorSet animatorSet = c49Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c49Var2.s = null;
                                }
                                y39 y39Var2 = c49Var2.w;
                                Point point = ul.q;
                                y39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c49Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!c49Var2.r) {
                                    y39Var2.setVisibility(0);
                                    if (c49Var2.x) {
                                        c49Var2.setLayerType(2, null);
                                    }
                                    y39Var2.setTranslationY(y39Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c49Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(y39Var2, (Property<y39, Float>) View.TRANSLATION_Y, 0.0f));
                                    c49Var2.s.setDuration(400L);
                                    c49Var2.s.setStartDelay(20L);
                                    c49Var2.s.setInterpolator(c49Var2.G);
                                    c49Var2.s.addListener(new b49(c49Var2, b9));
                                    yt7.e().k(101, 512);
                                    c49Var2.s.start();
                                }
                                c49Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            lh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            if4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = lh6Var.N0;
                        Activity parentActivity2 = lh6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lh6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh6Var.getParentActivity());
                                int i4 = svb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lh6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, lh6Var.getResourceProvider());
                                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746979, null));
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.U = U2;
                                alertDialog$Builder.g(fg6.M0(2131746975, null), new tg6(lh6Var, b7));
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                lh6Var.showDialog(wdVar);
                                break;
                            }
                        } else if (lh6Var.g0() || b12 == 3) {
                            if ((lh6Var.J0 != null && b12 != 3) || lh6Var.H0 != null) {
                                if (lh6Var.z0 != null && (w45Var = lh6Var.F) != null) {
                                    w45Var.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude()), lh6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (lh6Var.z0 != null && lh6Var.F != null) {
                                ImageView imageView4 = lh6Var.a;
                                int i5 = svb.kj;
                                qwb.s(imageView4, i5, lh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lh6Var.a.setTag(Integer.valueOf(i5));
                                lh6Var.Q.L(null);
                                lh6Var.K0 = false;
                                lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude())));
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
        qwb.X(this.b, svb.Di, this.resourceProvider);
        this.b.setTypeface(ul.o());
        this.b.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
        this.b.setText(fg6.M0(2131748488, null));
        this.Y.addView(this.b, n0f.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: pg6
            public final /* synthetic */ lh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w45 w45Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                lh6 lh6Var = this.b;
                byte b9 = 1;
                byte b10 = 0;
                switch (b62) {
                    case 0:
                        lh6Var.q0 = -1L;
                        lh6Var.K0 = true;
                        if (lh6Var.m0()) {
                            lh6Var.r0 = true;
                            lh6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lh6Var.getParentActivity() != null && lh6Var.z0 != null && lh6Var.g0() && lh6Var.F != null) {
                            uk5 uk5Var = lh6Var.s;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            qh7.e1().edit().putInt("proximityhint", 3).commit();
                            yh6 h = lh6Var.getLocationController().h(lh6Var.m0);
                            if (lh6Var.y) {
                                lh6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                xp4 xp4Var = lh6Var.L;
                                if (xp4Var != null) {
                                    xp4Var.C();
                                    lh6Var.L = null;
                                }
                                lh6Var.y = true;
                                lh6Var.r0().k(0L, 25, 0, null, new ug6(lh6Var, b8), new j86(lh6Var, h, (byte) 12));
                                break;
                            } else {
                                xp4 xp4Var2 = lh6Var.L;
                                byte b11 = 6;
                                if (xp4Var2 == null) {
                                    lh6Var.h0(500);
                                } else {
                                    rj2 rj2Var = (rj2) xp4Var2.b;
                                    rj2Var.getClass();
                                    try {
                                        qze qzeVar = (qze) rj2Var.a;
                                        Parcel Q = qzeVar.Q(qzeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lh6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        i8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ai3.D(lh6Var.m0) ? lh6Var.getMessagesController().X1(Long.valueOf(lh6Var.m0)) : null;
                                Activity parentActivity = lh6Var.getParentActivity();
                                tg6 tg6Var = new tg6(lh6Var, b11);
                                c64 c64Var = new c64(lh6Var, X1, (byte) 20);
                                ug6 ug6Var = new ug6(lh6Var, b7);
                                c49 c49Var = new c49(parentActivity);
                                c49Var.a = null;
                                c49Var.d = -1;
                                c49Var.e = false;
                                c49Var.f = false;
                                c49Var.h = null;
                                c49Var.n = new Rect();
                                c49Var.x = true;
                                c49Var.G = n63.h;
                                c49Var.setWillNotDraw(false);
                                c49Var.R = ug6Var;
                                c49Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                qwb.x(c49Var, mutate, svb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                c49Var.y = i32;
                                y39 y39Var = new y39(c49Var.getContext());
                                c49Var.w = y39Var;
                                y39Var.setBackgroundDrawable(mutate);
                                y39Var.setPadding(i32, (ul.M(8.0f) + rect.top) - 1, i32, 0);
                                y39Var.setVisibility(4);
                                c49Var.addView(y39Var, 0, n0f.e(-1, -2, 80));
                                fg6.l();
                                c49Var.P = fg6.g0.booleanValue();
                                c49Var.N = X1;
                                c49Var.J = tg6Var;
                                ww7 ww7Var = new ww7(parentActivity, null);
                                c49Var.H = ww7Var;
                                ww7Var.setTextOffset(ul.M(10.0f));
                                ww7Var.setItemCount(5);
                                ww7 ww7Var2 = new ww7(parentActivity, null);
                                c49Var.I = ww7Var2;
                                ww7Var2.setItemCount(5);
                                ww7Var2.setTextOffset(-ul.M(10.0f));
                                z39 z39Var = new z39(c49Var, parentActivity);
                                c49Var.Q = z39Var;
                                z39Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                z39Var.addView(frameLayout2, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(fg6.M0(2131748500, null));
                                xg4.w(textView22, svb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new i12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                z39Var.addView(linearLayout, n0f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                c49Var.L = textView3;
                                a49 a49Var = new a49(parentActivity);
                                c49Var.K = a49Var;
                                linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var.setFormatter(new w39(c49Var, (byte) 0));
                                ww7Var.setMinValue(0);
                                ww7Var.setMaxValue(10);
                                ww7Var.setWrapSelectorWheel(false);
                                ww7Var.setTextOffset(ul.M(20.0f));
                                w39 w39Var = new w39(c49Var, (byte) 1);
                                ww7Var.setOnValueChangedListener(w39Var);
                                ww7Var2.setMinValue(0);
                                ww7Var2.setMaxValue(10);
                                ww7Var2.setWrapSelectorWheel(false);
                                ww7Var2.setTextOffset(-ul.M(20.0f));
                                linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var2.setFormatter(new w39(c49Var, (byte) 2));
                                ww7Var2.setOnValueChangedListener(w39Var);
                                ww7Var.setValue(0);
                                ww7Var2.setValue(6);
                                z39Var.addView(frameLayout3, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                a49Var.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                a49Var.setGravity(17);
                                qwb.X(a49Var, svb.Hi, null);
                                a49Var.setTextSize(1, 14.0f);
                                a49Var.setMaxLines(2);
                                a49Var.setTypeface(ul.o());
                                a49Var.setBackgroundDrawable(jvb.f(svb.Di, 4.0f));
                                frameLayout3.addView(a49Var, n0f.c(48.0f, -1));
                                a49Var.setOnClickListener(new x39(c49Var, c64Var, b10));
                                textView3.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                textView3.setGravity(17);
                                qwb.X(textView3, svb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, n0f.c(48.0f, -1));
                                y39Var.addView(z39Var, n0f.e(-1, -2, 51));
                                lh6Var.O = c49Var;
                                ((FrameLayout) lh6Var.fragmentView).addView(c49Var, n0f.c(-1.0f, -1));
                                c49 c49Var2 = lh6Var.O;
                                c49Var2.r = false;
                                AnimatorSet animatorSet = c49Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c49Var2.s = null;
                                }
                                y39 y39Var2 = c49Var2.w;
                                Point point = ul.q;
                                y39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c49Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!c49Var2.r) {
                                    y39Var2.setVisibility(0);
                                    if (c49Var2.x) {
                                        c49Var2.setLayerType(2, null);
                                    }
                                    y39Var2.setTranslationY(y39Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c49Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(y39Var2, (Property<y39, Float>) View.TRANSLATION_Y, 0.0f));
                                    c49Var2.s.setDuration(400L);
                                    c49Var2.s.setStartDelay(20L);
                                    c49Var2.s.setInterpolator(c49Var2.G);
                                    c49Var2.s.addListener(new b49(c49Var2, b9));
                                    yt7.e().k(101, 512);
                                    c49Var2.s.start();
                                }
                                c49Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            lh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            if4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = lh6Var.N0;
                        Activity parentActivity2 = lh6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lh6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh6Var.getParentActivity());
                                int i4 = svb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lh6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, lh6Var.getResourceProvider());
                                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746979, null));
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.U = U2;
                                alertDialog$Builder.g(fg6.M0(2131746975, null), new tg6(lh6Var, b7));
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                lh6Var.showDialog(wdVar);
                                break;
                            }
                        } else if (lh6Var.g0() || b12 == 3) {
                            if ((lh6Var.J0 != null && b12 != 3) || lh6Var.H0 != null) {
                                if (lh6Var.z0 != null && (w45Var = lh6Var.F) != null) {
                                    w45Var.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude()), lh6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (lh6Var.z0 != null && lh6Var.F != null) {
                                ImageView imageView4 = lh6Var.a;
                                int i5 = svb.kj;
                                qwb.s(imageView4, i5, lh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lh6Var.a.setTag(Integer.valueOf(i5));
                                lh6Var.Q.L(null);
                                lh6Var.K0 = false;
                                lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude())));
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
        qwb.s(this.c, svb.jj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(fg6.M0(2131754842, null));
        this.X.addView(this.c, n0f.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: pg6
            public final /* synthetic */ lh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w45 w45Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                lh6 lh6Var = this.b;
                byte b9 = 1;
                byte b10 = 0;
                switch (b62) {
                    case 0:
                        lh6Var.q0 = -1L;
                        lh6Var.K0 = true;
                        if (lh6Var.m0()) {
                            lh6Var.r0 = true;
                            lh6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (lh6Var.getParentActivity() != null && lh6Var.z0 != null && lh6Var.g0() && lh6Var.F != null) {
                            uk5 uk5Var = lh6Var.s;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                            }
                            qh7.e1().edit().putInt("proximityhint", 3).commit();
                            yh6 h = lh6Var.getLocationController().h(lh6Var.m0);
                            if (lh6Var.y) {
                                lh6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                lh6Var.c.setImageResource(R.drawable.msg_location_alert);
                                xp4 xp4Var = lh6Var.L;
                                if (xp4Var != null) {
                                    xp4Var.C();
                                    lh6Var.L = null;
                                }
                                lh6Var.y = true;
                                lh6Var.r0().k(0L, 25, 0, null, new ug6(lh6Var, b8), new j86(lh6Var, h, (byte) 12));
                                break;
                            } else {
                                xp4 xp4Var2 = lh6Var.L;
                                byte b11 = 6;
                                if (xp4Var2 == null) {
                                    lh6Var.h0(500);
                                } else {
                                    rj2 rj2Var = (rj2) xp4Var2.b;
                                    rj2Var.getClass();
                                    try {
                                        qze qzeVar = (qze) rj2Var.a;
                                        Parcel Q = qzeVar.Q(qzeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        lh6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        i8d.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = ai3.D(lh6Var.m0) ? lh6Var.getMessagesController().X1(Long.valueOf(lh6Var.m0)) : null;
                                Activity parentActivity = lh6Var.getParentActivity();
                                tg6 tg6Var = new tg6(lh6Var, b11);
                                c64 c64Var = new c64(lh6Var, X1, (byte) 20);
                                ug6 ug6Var = new ug6(lh6Var, b7);
                                c49 c49Var = new c49(parentActivity);
                                c49Var.a = null;
                                c49Var.d = -1;
                                c49Var.e = false;
                                c49Var.f = false;
                                c49Var.h = null;
                                c49Var.n = new Rect();
                                c49Var.x = true;
                                c49Var.G = n63.h;
                                c49Var.setWillNotDraw(false);
                                c49Var.R = ug6Var;
                                c49Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                qwb.x(c49Var, mutate, svb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                c49Var.y = i32;
                                y39 y39Var = new y39(c49Var.getContext());
                                c49Var.w = y39Var;
                                y39Var.setBackgroundDrawable(mutate);
                                y39Var.setPadding(i32, (ul.M(8.0f) + rect.top) - 1, i32, 0);
                                y39Var.setVisibility(4);
                                c49Var.addView(y39Var, 0, n0f.e(-1, -2, 80));
                                fg6.l();
                                c49Var.P = fg6.g0.booleanValue();
                                c49Var.N = X1;
                                c49Var.J = tg6Var;
                                ww7 ww7Var = new ww7(parentActivity, null);
                                c49Var.H = ww7Var;
                                ww7Var.setTextOffset(ul.M(10.0f));
                                ww7Var.setItemCount(5);
                                ww7 ww7Var2 = new ww7(parentActivity, null);
                                c49Var.I = ww7Var2;
                                ww7Var2.setItemCount(5);
                                ww7Var2.setTextOffset(-ul.M(10.0f));
                                z39 z39Var = new z39(c49Var, parentActivity);
                                c49Var.Q = z39Var;
                                z39Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                z39Var.addView(frameLayout2, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(fg6.M0(2131748500, null));
                                xg4.w(textView22, svb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new i12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                z39Var.addView(linearLayout, n0f.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                c49Var.L = textView3;
                                a49 a49Var = new a49(parentActivity);
                                c49Var.K = a49Var;
                                linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var.setFormatter(new w39(c49Var, (byte) 0));
                                ww7Var.setMinValue(0);
                                ww7Var.setMaxValue(10);
                                ww7Var.setWrapSelectorWheel(false);
                                ww7Var.setTextOffset(ul.M(20.0f));
                                w39 w39Var = new w39(c49Var, (byte) 1);
                                ww7Var.setOnValueChangedListener(w39Var);
                                ww7Var2.setMinValue(0);
                                ww7Var2.setMaxValue(10);
                                ww7Var2.setWrapSelectorWheel(false);
                                ww7Var2.setTextOffset(-ul.M(20.0f));
                                linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var2.setFormatter(new w39(c49Var, (byte) 2));
                                ww7Var2.setOnValueChangedListener(w39Var);
                                ww7Var.setValue(0);
                                ww7Var2.setValue(6);
                                z39Var.addView(frameLayout3, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                a49Var.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                a49Var.setGravity(17);
                                qwb.X(a49Var, svb.Hi, null);
                                a49Var.setTextSize(1, 14.0f);
                                a49Var.setMaxLines(2);
                                a49Var.setTypeface(ul.o());
                                a49Var.setBackgroundDrawable(jvb.f(svb.Di, 4.0f));
                                frameLayout3.addView(a49Var, n0f.c(48.0f, -1));
                                a49Var.setOnClickListener(new x39(c49Var, c64Var, b10));
                                textView3.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                textView3.setGravity(17);
                                qwb.X(textView3, svb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, n0f.c(48.0f, -1));
                                y39Var.addView(z39Var, n0f.e(-1, -2, 51));
                                lh6Var.O = c49Var;
                                ((FrameLayout) lh6Var.fragmentView).addView(c49Var, n0f.c(-1.0f, -1));
                                c49 c49Var2 = lh6Var.O;
                                c49Var2.r = false;
                                AnimatorSet animatorSet = c49Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c49Var2.s = null;
                                }
                                y39 y39Var2 = c49Var2.w;
                                Point point = ul.q;
                                y39Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (c49Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!c49Var2.r) {
                                    y39Var2.setVisibility(0);
                                    if (c49Var2.x) {
                                        c49Var2.setLayerType(2, null);
                                    }
                                    y39Var2.setTranslationY(y39Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c49Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(y39Var2, (Property<y39, Float>) View.TRANSLATION_Y, 0.0f));
                                    c49Var2.s.setDuration(400L);
                                    c49Var2.s.setStartDelay(20L);
                                    c49Var2.s.setInterpolator(c49Var2.G);
                                    c49Var2.s.addListener(new b49(c49Var2, b9));
                                    yt7.e().k(101, 512);
                                    c49Var2.s.start();
                                }
                                c49Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            lh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            if4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = lh6Var.N0;
                        Activity parentActivity2 = lh6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (lh6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh6Var.getParentActivity());
                                int i4 = svb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, lh6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, lh6Var.getResourceProvider());
                                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746979, null));
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.U = U2;
                                alertDialog$Builder.g(fg6.M0(2131746975, null), new tg6(lh6Var, b7));
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                lh6Var.showDialog(wdVar);
                                break;
                            }
                        } else if (lh6Var.g0() || b12 == 3) {
                            if ((lh6Var.J0 != null && b12 != 3) || lh6Var.H0 != null) {
                                if (lh6Var.z0 != null && (w45Var = lh6Var.F) != null) {
                                    w45Var.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude()), lh6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (lh6Var.z0 != null && lh6Var.F != null) {
                                ImageView imageView42 = lh6Var.a;
                                int i5 = svb.kj;
                                qwb.s(imageView42, i5, lh6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                lh6Var.a.setTag(Integer.valueOf(i5));
                                lh6Var.Q.L(null);
                                lh6Var.K0 = false;
                                lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jo5(lh6Var.z0.getLatitude(), lh6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = ai3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        k97 k97Var4 = this.J0;
        if (k97Var4 != null && k97Var4.D3()) {
            k97 k97Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = k97Var5.k;
            if (message2.date + k97.o1(message2).period > currentTime && (!se2.T(M0) || M0.megagroup)) {
                yh6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (ai3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                uk5 uk5Var = new uk5(context, 1);
                this.s = uk5Var;
                uk5Var.setLayerType(i, null);
                uk5 uk5Var2 = this.s;
                uk5Var2.d = 4000L;
                uk5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, ul.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, n0f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, ul.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                jh6Var.addView(this.e, n0f.c(-1.0f, -1));
                this.e.setOnTouchListener(new i12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                qwb.s(this.f, svb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, n0f.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = svb.X5;
                qwb.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(ul.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(fg6.M0(2131747858, null));
                TextView m = er8.m(this.e, this.h, n0f.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                qwb.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
                this.e.addView(this.n, n0f.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new xu((byte) 25, context, (Object) this);
                lm0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                rm0 rm0Var = new rm0(getResourceProvider());
                rm0Var.e = new b10((byte) 21);
                rm0Var.d(-1, 553648127);
                rm0Var.c(0, 0);
                rm0Var.b(372454195, 0);
                float O = ul.O(8.0f);
                float f = -ul.O(0.6666667f);
                rm0Var.n = O;
                rm0Var.r = f;
                rm0Var.f = ul.O(0.55f);
                rm0Var.h = 0.0f;
                c2.q(rm0Var);
                c2.t(ul.M(29.0f), ul.M(29.0f), 0.0f, 0.0f);
                c2.r(ul.M(12.0f));
                this.Z = c2;
                xu xuVar = this.R;
                long j = this.m0;
                nvb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                bh6 bh6Var2 = new bh6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = bh6Var2;
                xuVar.setAdapter(bh6Var2);
                xu xuVar2 = this.R;
                l96 l96Var = new l96(1, false);
                this.V = l96Var;
                xuVar2.setLayoutManager(l96Var);
                if (this.T0 != null) {
                    this.S0 = new w95(context, this.resourceProvider);
                    eh6 eh6Var = new eh6(this, context, new gqa(this), this, new dh6(this), getResourceProvider());
                    this.R0 = eh6Var;
                    qwb.h(i2, getResourceProvider(), eh6Var);
                    this.R0.addView(this.S0, n0f.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    ee3 ee3Var = new ee3();
                    ee3Var.m = false;
                    ee3Var.C = false;
                    ee3Var.o(n63.h);
                    ee3Var.n(350L);
                    this.R.setItemAnimator(ee3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                jh6Var.addView(this.R, n0f.e(-1, -1, 51));
                k97Var = this.J0;
                if (k97Var != null && (message = k97Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    bh6 bh6Var3 = this.Q;
                    bh6Var3.I = this.J0.k.media.address;
                    bh6Var3.Q();
                }
                this.R.setOnScrollListener(new yg6(this, b3));
                ((ee3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new c64(this, context, (byte) 18));
                this.R.setOnItemClickListener(new qd9(this) { // from class: sg6
                    public final /* synthetic */ lh6 b;

                    {
                        this.b = this;
                    }

                    @Override // qd9
                    public final void d(int i5, View view) {
                        k97 k97Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        lh6 lh6Var = this.b;
                        switch (b7) {
                            case 0:
                                lh6Var.q0 = -1L;
                                byte b8 = lh6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (k97Var6 = lh6Var.J0) != null && (!k97Var6.D3() || b8 == 6)) {
                                            w45 w45Var = lh6Var.F;
                                            if (w45Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                                                w45Var.b(((lcf) j2).newCameraUpdateLatLngZoom(new jo5(geoPoint.lat, geoPoint._long), lh6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (lh6Var.M0 != null && lh6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = ul.c0(lh6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = ul.c0(lh6Var.A0.getLongitude());
                                                lh6Var.M0.b(tL_messageMediaGeo, lh6Var.N0, true, 0, 0L);
                                                lh6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !lh6Var.getLocationController().i(lh6Var.m0) || lh6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !lh6Var.getLocationController().i(lh6Var.m0) || lh6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = lh6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof gh6) {
                                                            gh6 gh6Var = (gh6) I;
                                                            lh6Var.q0 = gh6Var.a;
                                                            if (lh6Var.r0) {
                                                                lh6Var.r0 = false;
                                                                lh6Var.R0();
                                                            }
                                                            lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gh6Var.e.a(), lh6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        lh6Var.M0.b((TLRPC.TL_messageMediaVenue) I, lh6Var.N0, true, 0, 0L);
                                                        lh6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!lh6Var.getLocationController().i(lh6Var.m0)) {
                                                    lh6Var.C0(false);
                                                    break;
                                                } else {
                                                    lh6Var.getLocationController().k(lh6Var.m0);
                                                    lh6Var.Q.f();
                                                    lh6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                lh6Var.C0(lh6Var.getLocationController().h(lh6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            lh6Var.getLocationController().k(lh6Var.m0);
                                            lh6Var.Q.f();
                                            lh6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        w45 w45Var2 = lh6Var.F;
                                        if (w45Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = lh6Var.H0.geo_point;
                                            w45Var2.b(((lcf) j3).newCameraUpdateLatLngZoom(new jo5(geoPoint2.lat, geoPoint2._long), lh6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lh6Var.Q.I(i5)) != null) {
                                    if (lh6Var.m0 != 0) {
                                        wd[] wdVarArr = {new wd(3, null, lh6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = lh6Var.getMessagesController().h1(-lh6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        wdVarArr[0].setOnCancelListener(new ku0(lh6Var, lh6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ua5(lh6Var, wdVarArr, tL_messageMediaVenue, b10)), b9));
                                        lh6Var.showDialog(wdVarArr[0]);
                                        break;
                                    } else {
                                        lh6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        lh6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                lh6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                jh6Var.addView(this.P, jh6Var.indexOfChild(this.R), n0f.e(-1, -1, 51));
                go5 onCreateMapView = ((lcf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((ku) ((vn2) onCreateMapView).b).setAlpha(0.0f);
                go5 go5Var = this.H;
                vn2 vn2Var = (vn2) go5Var;
                vn2Var.c = new tg6(this, b2);
                vn2Var.d = new tg6(this, b3);
                vn2Var.e = new ug6(this, (byte) 7);
                new Thread(new vg6(this, go5Var, b3)).start();
                k97Var2 = this.J0;
                if (k97Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, n0f.e(62, 76, 49));
                            gf0 gf0Var = new gf0(context);
                            gf0Var.setRoundRadius(ul.M(26.0f));
                            gf0Var.g(M0, new uc0(M0));
                            frameLayout2.addView(gf0Var, n0f.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = xg4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, n0f.e(28, 48, 49));
                            this.U = k;
                        }
                        ce9 ce9Var = new ce9(context, null);
                        this.S = ce9Var;
                        byte b7 = 8;
                        ce9Var.setVisibility(8);
                        this.S.setLayoutManager(new l96(1, false));
                        e62 e62Var2 = new e62(this, context, getResourceProvider(), b == 8);
                        this.T = e62Var2;
                        e62Var2.n = new tg6(this, b7);
                        jh6Var.addView(this.S, n0f.e(-1, -1, 51));
                        this.S.setOnScrollListener(new yg6(this, b2));
                        this.S.setOnItemClickListener(new qd9(this) { // from class: sg6
                            public final /* synthetic */ lh6 b;

                            {
                                this.b = this;
                            }

                            @Override // qd9
                            public final void d(int i5, View view) {
                                k97 k97Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                lh6 lh6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        lh6Var.q0 = -1L;
                                        byte b8 = lh6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (k97Var6 = lh6Var.J0) != null && (!k97Var6.D3() || b8 == 6)) {
                                                    w45 w45Var = lh6Var.F;
                                                    if (w45Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                                                        w45Var.b(((lcf) j2).newCameraUpdateLatLngZoom(new jo5(geoPoint.lat, geoPoint._long), lh6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (lh6Var.M0 != null && lh6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = ul.c0(lh6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = ul.c0(lh6Var.A0.getLongitude());
                                                        lh6Var.M0.b(tL_messageMediaGeo, lh6Var.N0, true, 0, 0L);
                                                        lh6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !lh6Var.getLocationController().i(lh6Var.m0) || lh6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !lh6Var.getLocationController().i(lh6Var.m0) || lh6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = lh6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof gh6) {
                                                                    gh6 gh6Var = (gh6) I;
                                                                    lh6Var.q0 = gh6Var.a;
                                                                    if (lh6Var.r0) {
                                                                        lh6Var.r0 = false;
                                                                        lh6Var.R0();
                                                                    }
                                                                    lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gh6Var.e.a(), lh6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                lh6Var.M0.b((TLRPC.TL_messageMediaVenue) I, lh6Var.N0, true, 0, 0L);
                                                                lh6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!lh6Var.getLocationController().i(lh6Var.m0)) {
                                                            lh6Var.C0(false);
                                                            break;
                                                        } else {
                                                            lh6Var.getLocationController().k(lh6Var.m0);
                                                            lh6Var.Q.f();
                                                            lh6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        lh6Var.C0(lh6Var.getLocationController().h(lh6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    lh6Var.getLocationController().k(lh6Var.m0);
                                                    lh6Var.Q.f();
                                                    lh6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                w45 w45Var2 = lh6Var.F;
                                                if (w45Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = lh6Var.H0.geo_point;
                                                    w45Var2.b(((lcf) j3).newCameraUpdateLatLngZoom(new jo5(geoPoint2.lat, geoPoint2._long), lh6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lh6Var.Q.I(i5)) != null) {
                                            if (lh6Var.m0 != 0) {
                                                wd[] wdVarArr = {new wd(3, null, lh6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = lh6Var.getMessagesController().h1(-lh6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                wdVarArr[0].setOnCancelListener(new ku0(lh6Var, lh6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ua5(lh6Var, wdVarArr, tL_messageMediaVenue, b10)), b9));
                                                lh6Var.showDialog(wdVarArr[0]);
                                                break;
                                            } else {
                                                lh6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                lh6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        lh6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        k97 k97Var6 = this.J0;
                        if (k97Var6 != null && b == 6) {
                            bh6 bh6Var4 = this.Q;
                            bh6Var4.O = k97Var6;
                            bh6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(ul.M(10.0f));
                            undoViewArr[i5].setTranslationZ(ul.M(5.0f));
                            FrameLayout.LayoutParams d = n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = ul.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = svb.jj;
                            qwb.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        hh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        jh6Var.addView(this.navigationBarFadeView, n0f.e(-1, 0, 80));
                        baseSimpleGlass.k(jh6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new ps0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        ce9 ce9Var2 = this.S;
                        if (ce9Var2 != null) {
                            this.glassEngine.b(ce9Var2);
                        }
                        if (baseSimpleGlass.g != null && fma.f()) {
                            this.e0 = new ap6(new ug6(this, (byte) 2));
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
        uk5 uk5Var3 = new uk5(context, 1);
        this.s = uk5Var3;
        uk5Var3.setLayerType(i, null);
        uk5 uk5Var22 = this.s;
        uk5Var22.d = 4000L;
        uk5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, ul.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, n0f.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, ul.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        jh6Var.addView(this.e, n0f.c(-1.0f, -1));
        this.e.setOnTouchListener(new i12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        qwb.s(this.f, svb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, n0f.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = svb.X5;
        qwb.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(ul.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(fg6.M0(2131747858, null));
        TextView m2 = er8.m(this.e, this.h, n0f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        qwb.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
        this.e.addView(this.n, n0f.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new xu((byte) 25, context, (Object) this);
        lm0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        rm0 rm0Var2 = new rm0(getResourceProvider());
        rm0Var2.e = new b10((byte) 21);
        rm0Var2.d(-1, 553648127);
        rm0Var2.c(0, 0);
        rm0Var2.b(372454195, 0);
        float O2 = ul.O(8.0f);
        float f2 = -ul.O(0.6666667f);
        rm0Var2.n = O2;
        rm0Var2.r = f2;
        rm0Var2.f = ul.O(0.55f);
        rm0Var2.h = 0.0f;
        c22.q(rm0Var2);
        c22.t(ul.M(29.0f), ul.M(29.0f), 0.0f, 0.0f);
        c22.r(ul.M(12.0f));
        this.Z = c22;
        xu xuVar3 = this.R;
        long j2 = this.m0;
        nvb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        bh6 bh6Var22 = new bh6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = bh6Var22;
        xuVar3.setAdapter(bh6Var22);
        xu xuVar22 = this.R;
        l96 l96Var2 = new l96(1, false);
        this.V = l96Var2;
        xuVar22.setLayoutManager(l96Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        jh6Var.addView(this.R, n0f.e(-1, -1, 51));
        k97Var = this.J0;
        if (k97Var != null) {
            bh6 bh6Var32 = this.Q;
            bh6Var32.I = this.J0.k.media.address;
            bh6Var32.Q();
        }
        this.R.setOnScrollListener(new yg6(this, b3));
        ((ee3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new c64(this, context, (byte) 18));
        this.R.setOnItemClickListener(new qd9(this) { // from class: sg6
            public final /* synthetic */ lh6 b;

            {
                this.b = this;
            }

            @Override // qd9
            public final void d(int i52, View view2) {
                k97 k97Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                lh6 lh6Var = this.b;
                switch (b72) {
                    case 0:
                        lh6Var.q0 = -1L;
                        byte b8 = lh6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (k97Var62 = lh6Var.J0) != null && (!k97Var62.D3() || b8 == 6)) {
                                    w45 w45Var = lh6Var.F;
                                    if (w45Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = lh6Var.J0.k.media.geo;
                                        w45Var.b(((lcf) j22).newCameraUpdateLatLngZoom(new jo5(geoPoint.lat, geoPoint._long), lh6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (lh6Var.M0 != null && lh6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = ul.c0(lh6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = ul.c0(lh6Var.A0.getLongitude());
                                        lh6Var.M0.b(tL_messageMediaGeo, lh6Var.N0, true, 0, 0L);
                                        lh6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !lh6Var.getLocationController().i(lh6Var.m0) || lh6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !lh6Var.getLocationController().i(lh6Var.m0) || lh6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = lh6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof gh6) {
                                                    gh6 gh6Var = (gh6) I;
                                                    lh6Var.q0 = gh6Var.a;
                                                    if (lh6Var.r0) {
                                                        lh6Var.r0 = false;
                                                        lh6Var.R0();
                                                    }
                                                    lh6Var.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(gh6Var.e.a(), lh6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                lh6Var.M0.b((TLRPC.TL_messageMediaVenue) I, lh6Var.N0, true, 0, 0L);
                                                lh6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!lh6Var.getLocationController().i(lh6Var.m0)) {
                                            lh6Var.C0(false);
                                            break;
                                        } else {
                                            lh6Var.getLocationController().k(lh6Var.m0);
                                            lh6Var.Q.f();
                                            lh6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        lh6Var.C0(lh6Var.getLocationController().h(lh6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    lh6Var.getLocationController().k(lh6Var.m0);
                                    lh6Var.Q.f();
                                    lh6Var.finishFragment();
                                    break;
                                }
                            } else {
                                w45 w45Var2 = lh6Var.F;
                                if (w45Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = lh6Var.H0.geo_point;
                                    w45Var2.b(((lcf) j3).newCameraUpdateLatLngZoom(new jo5(geoPoint2.lat, geoPoint2._long), lh6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) lh6Var.Q.I(i52)) != null) {
                            if (lh6Var.m0 != 0) {
                                wd[] wdVarArr = {new wd(3, null, lh6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = lh6Var.getMessagesController().h1(-lh6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                wdVarArr[0].setOnCancelListener(new ku0(lh6Var, lh6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ua5(lh6Var, wdVarArr, tL_messageMediaVenue, b10)), b9));
                                lh6Var.showDialog(wdVarArr[0]);
                                break;
                            } else {
                                lh6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                lh6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        lh6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        jh6Var.addView(this.P, jh6Var.indexOfChild(this.R), n0f.e(-1, -1, 51));
        go5 onCreateMapView2 = ((lcf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((ku) ((vn2) onCreateMapView2).b).setAlpha(0.0f);
        go5 go5Var2 = this.H;
        vn2 vn2Var2 = (vn2) go5Var2;
        vn2Var2.c = new tg6(this, b2);
        vn2Var2.d = new tg6(this, b3);
        vn2Var2.e = new ug6(this, (byte) 7);
        new Thread(new vg6(this, go5Var2, b3)).start();
        k97Var2 = this.J0;
        if (k97Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        uu5 uu5Var = this.mSystemInsets;
        int i = uu5Var.b;
        int i2 = uu5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = hh0.h(i) - ul.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        ce9 ce9Var = this.S;
        if (ce9Var != null) {
            ce9Var.setClipToPadding(false);
            hh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bh6 bh6Var;
        bh6 bh6Var2;
        if (i == yt7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == yt7.A4) {
            this.k0 = false;
            bh6 bh6Var3 = this.Q;
            if (bh6Var3 != null) {
                bh6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == yt7.B4) {
            this.k0 = true;
            bh6 bh6Var4 = this.Q;
            if (bh6Var4 != null) {
                bh6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == yt7.I4) {
            bh6 bh6Var5 = this.Q;
            if (bh6Var5 != null) {
                bh6Var5.f();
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
                k97 k97Var = (k97) arrayList.get(i3);
                boolean D3 = k97Var.D3();
                TLRPC.Message message = k97Var.k;
                if (D3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && ai3.D(k97.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    xp4 xp4Var = this.L;
                    if (xp4Var != null) {
                        xp4Var.C();
                        this.L = null;
                    }
                }
            }
            if (!z || (bh6Var2 = this.Q) == null) {
                return;
            }
            bh6Var2.N(this.o0);
            return;
        }
        if (i == yt7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                k97 k97Var2 = (k97) arrayList2.get(i4);
                if (k97Var2.D3()) {
                    TLRPC.Message message2 = k97Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    gh6 gh6Var = (gh6) this.p0.f(peer != null ? k97.C1(peer) : k97.B0(message2));
                    if (gh6Var != null) {
                        yh6 h = getLocationController().h(longValue);
                        if (h == null || h.b != k97Var2.f1()) {
                            TLRPC.Message message3 = k97Var2.k;
                            gh6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            jo5 jo5Var = new jo5(geoPoint.lat, geoPoint._long);
                            gh6Var.e.b(jo5Var);
                            if (this.q0 == gh6Var.a) {
                                this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gh6Var.e.a()));
                            }
                            v45 v45Var = gh6Var.f;
                            if (v45Var != null) {
                                v45Var.a();
                                gh6Var.f.b(jo5Var);
                                int i5 = k97Var2.k.media.heading;
                                if (i5 != 0) {
                                    gh6Var.f.c(i5);
                                    if (!gh6Var.g) {
                                        gh6Var.f.a.a(r1e.b(R.drawable.map_pin_cone2));
                                        gh6Var.g = true;
                                    }
                                } else if (gh6Var.g) {
                                    gh6Var.f.c(0.0f);
                                    gh6Var.f.a.a(r1e.b(R.drawable.map_pin_circle));
                                    gh6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (bh6Var = this.Q) != null) {
                bh6Var.f();
                c49 c49Var = this.O;
                if (c49Var != null) {
                    c49Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = svb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ce9 ce9Var = this.S;
        if (ce9Var != null && ce9Var.getVisibility() == 0) {
            ce9 ce9Var2 = this.S;
            yl0.a(ce9Var2, canvas, rectF, ce9Var2, viewGroup);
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
            go5 go5Var = this.H;
            ku kuVar = go5Var != null ? (ku) ((vn2) go5Var).b : null;
            if (kuVar != null && kuVar.getParent() == this.P && kuVar.getVisibility() == 0 && kuVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && wqc.c(this.d0, this.P, rectF2)) {
                    if (kuVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (kuVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(kuVar.getX(), kuVar.getY(), kuVar.getX() + kuVar.getWidth(), kuVar.getY() + kuVar.getHeight());
                    this.e0.a(canvas, rectF2, kuVar.getAlpha());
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
            int M = ul.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(yt7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            xu xuVar = this.R;
            yl0.a(xuVar, canvas2, rectF, xuVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        lm0 lm0Var = this.Z;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        xu xuVar = this.R;
        if (xuVar != null) {
            xuVar.invalidate();
        }
        if (this.F != null) {
            int i = ul.B(getThemedColor(svb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((lcf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    xp4 xp4Var = this.L;
                    if (xp4Var != null) {
                        xp4Var.K(-1);
                        this.L.G(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                xp4 xp4Var2 = this.L;
                if (xp4Var2 != null) {
                    xp4Var2.K(-16777216);
                    this.L.G(TLObject.FLAG_29);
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
                    int i = svb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = fg6.M0(2131749294, null);
                    alertDialog$Builder.j(fg6.M0(2131751764, null), new tg6(this, (byte) 5));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                if4.g(e, true);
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
            arrayList.add(new swb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.uj));
            i++;
        }
        arrayList.add(new swb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        hta htaVar = this.r;
        arrayList.add(new swb(htaVar != null ? htaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.j5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.hj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ij));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.nj));
        arrayList.add(new swb(this.R, 393216, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.cj));
        arrayList.add(new swb(this.R, 393216, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.fj));
        arrayList.add(new swb(this.R, 393248, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.bj));
        arrayList.add(new swb(this.R, 393248, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.ej));
        arrayList.add(new swb(this.R, 196608, new Class[]{ai6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.Fi));
        return arrayList;
    }

    public final void h0(int i) {
        k9f qzeVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<no5> asList = Arrays.asList(new mo5(), new lo5());
        co5 onCreateCircleOptions = ((lcf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        tj2 tj2Var = (tj2) ((pm4) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        tj2Var.getClass();
        tj2Var.a = latLng;
        double d = i;
        tj2 tj2Var2 = (tj2) ((pm4) onCreateCircleOptions).a;
        tj2Var2.b = d;
        if (s0()) {
            tj2Var2.d = -1771658281;
            tj2Var2.e = 476488663;
        } else {
            tj2Var2.d = -1774024971;
            tj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (no5 no5Var : asList) {
            if (no5Var instanceof mo5) {
                arrayList.add(new c83(20.0f, (byte) 1));
            } else if (no5Var instanceof lo5) {
                arrayList.add(new c83(20.0f, (byte) 0));
            }
        }
        tj2Var2.r = arrayList;
        tj2Var2.c = 2.0f;
        w45 w45Var = this.F;
        et4 et4Var = w45Var.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel R = djeVar.R();
            wtd.b(R, tj2Var2);
            Parcel Q = djeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = a5f.b;
            if (readStrongBinder == null) {
                qzeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                qzeVar = queryLocalInterface instanceof k9f ? (k9f) queryLocalInterface : new qze(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            rj2 rj2Var = new rj2(qzeVar);
            xp4 xp4Var = new xp4(w45Var, rj2Var, z, (byte) 3);
            w45Var.c.put(rj2Var, xp4Var);
            this.L = xp4Var;
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final Bitmap i0(gh6 gh6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ul.M(62.0f), ul.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, ul.M(62.0f), ul.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                uc0 uc0Var = new uc0((nvb) null);
                TLRPC.User user = gh6Var.c;
                if (user != null) {
                    uc0Var.q(user);
                } else {
                    TLRPC.Chat chat = gh6Var.d;
                    if (chat != null) {
                        uc0Var.p(chat);
                    }
                }
                canvas.translate(ul.M(6.0f), ul.M(6.0f));
                uc0Var.setBounds(0, 0, ul.M(50.0f), ul.M(50.0f));
                uc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = gh6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : gh6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = ul.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(ul.M(6.0f), ul.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(ul.M(6.0f), ul.M(6.0f), ul.M(56.0f), ul.M(56.0f));
                    canvas.drawRoundRect(rectF, ul.M(25.0f), ul.M(25.0f), paint);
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
                if4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return qo2.h(getThemedColor(svb.d6)) > 0.699999988079071d;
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
        return this instanceof nv1;
    }

    public final void k0(ArrayList arrayList) {
        eo5 onCreateLatLngBoundsBuilder = this.n0 ? ((lcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((ad3) onCreateLatLngBoundsBuilder).N(new jo5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && k97.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new xw4((Object) this, (byte) 18)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, ul.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    ad3 ad3Var = (ad3) onCreateLatLngBoundsBuilder;
                    jo5 a = ad3Var.L().a();
                    jo5 z0 = z0(a, 100.0d, 100.0d);
                    ad3Var.N(z0(a, -100.0d, -100.0d));
                    ad3Var.N(z0);
                    u45 L = ad3Var.L();
                    if (arrayList.size() > 1) {
                        try {
                            bo5 newCameraUpdateLatLngBounds = ((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(L, ul.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            if4.g(e, true);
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
                gh6 gh6Var = (gh6) arrayList2.get(i2);
                v45 v45Var = gh6Var.e;
                if (v45Var != null && (message = gh6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(v45Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new jo5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    eo5 onCreateLatLngBoundsBuilder = ((lcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        jo5 jo5Var = (jo5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((ad3) onCreateLatLngBoundsBuilder).N(jo5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = jo5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = jo5Var.b;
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
                                if4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            if4.g(e, z2);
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
                        ad3 ad3Var = (ad3) onCreateLatLngBoundsBuilder;
                        ad3Var.N(new jo5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        ad3Var.N(new jo5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((ad3) onCreateLatLngBoundsBuilder).L(), ul.M(60.0f)));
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
                    this.O0 = ez6.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = ez6.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = ez6.x(66.0f, measuredHeight, i);
                }
                eh6 eh6Var = this.R0;
                if (eh6Var != null && eh6Var.Y(8) > 0) {
                    this.O0 -= ul.M(200.0f);
                }
                this.c0 = ul.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = ul.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ku) ((vn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    w45 w45Var = this.F;
                    if (w45Var != null) {
                        w45Var.n(ul.M(70.0f), 0, ul.M(70.0f), o0());
                    }
                    ((ku) ((vn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -ul.M(i2));
                N0(false);
                this.R.post(new nx1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return ul.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        c49 c49Var = this.O;
        if (c49Var == null) {
            go5 go5Var = this.H;
            if (go5Var == null || ((GLSurfaceView) ((vn2) go5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            c49Var.a();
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
        getNotificationCenter().b(this, yt7.s);
        yt7.e().b(this, yt7.A4);
        yt7.e().b(this, yt7.B4);
        yt7.e().b(this, yt7.I4);
        k97 k97Var = this.J0;
        if (k97Var != null && k97Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, yt7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ap6 ap6Var = this.e0;
        if (ap6Var != null) {
            ap6Var.i = true;
            ap6Var.g = false;
            ap6Var.f();
            ap6Var.d = null;
            ap6Var.e = null;
            ap6Var.f = null;
        }
        yt7.e().n(this, yt7.A4);
        yt7.e().n(this, yt7.B4);
        yt7.e().n(this, yt7.I4);
        getNotificationCenter().n(this, yt7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yt7.o0);
        M0();
        if (this.G0 != null) {
            try {
                ((uo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            go5 go5Var = this.H;
            if (go5Var != null) {
                ((vn2) go5Var).z();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        bh6 bh6Var = this.Q;
        if (bh6Var != null) {
            bh6Var.F();
        }
        e62 e62Var = this.T;
        if (e62Var != null) {
            e62Var.F();
        }
        ug6 ug6Var = this.Q0;
        if (ug6Var != null) {
            ul.r(ug6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gh6 gh6Var = (gh6) arrayList.get(i);
            ImageReceiver imageReceiver = gh6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                gh6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        ou9 ou9Var;
        super.onLowMemory();
        go5 go5Var = this.H;
        if (go5Var == null || !this.x0 || (ou9Var = (ou9) ((j5c) ((ku) ((vn2) go5Var).b).b).b) == null) {
            return;
        }
        try {
            m9f m9fVar = (m9f) ou9Var.c;
            m9fVar.V(m9fVar.R(), 6);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        go5 go5Var = this.H;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).A();
            } catch (Exception e) {
                if4.g(e, true);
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
                ((uo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        ul.X2(getParentActivity(), this.classGuid);
        ul.A2(getParentActivity(), this.classGuid);
        go5 go5Var = this.H;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).B();
            } catch (Throwable th) {
                if4.g(th, true);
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
        ug6 ug6Var = this.Q0;
        if (ug6Var != null) {
            ul.r(ug6Var);
            ul.f3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            hta htaVar = this.r;
            if (htaVar == null || htaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(svb.j5));
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((ku) ((vn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((ku) ((vn2) this.H).b).getParent()).removeView((ku) ((vn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((ku) ((vn2) this.H).b, 0, n0f.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((ku) ((vn2) this.H).b, 0, n0f.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return ul.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(k97.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (ai3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (se2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = k97.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ax2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && svb.I.o()) || ul.B(getThemedColor(svb.d6)) < 0.721f;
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
        w45 w45Var = this.F;
        if (equals) {
            e = w45Var.e();
            f = 4.0f;
        } else {
            e = w45Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        w45 w45Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        w45Var2.b(((lcf) j).newCameraUpdateLatLngZoom(new jo5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        ug6 ug6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (ug6Var = this.Q0) == null) {
            return;
        }
        ul.f3(ug6Var, 5000L);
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
        yh6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = zh6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = ul.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = ul.c0(location.getLongitude());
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
            inputMedia.heading = zh6.e(location);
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
            k97 k97Var = h.h;
            if (k97Var != null && (message = k97Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().t1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            yt7.e().k(yt7.I4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = qh7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (ai3.D(this.m0)) {
            this.s.u(fg6.a0("ProximityTooltioUser", null, 2131746287, ijc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(fg6.M0(2131746288, null));
        }
        this.s.w();
    }
}
