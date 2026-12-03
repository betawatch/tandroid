// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qr0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public qr0(Context context, int i, long j) {
        HashSet hashSet = new HashSet();
        this.f = hashSet;
        this.a = context;
        this.b = i;
        this.c = j;
        SharedPreferences sharedPreferences = context.getSharedPreferences("botlocation_" + i, 0);
        this.d = sharedPreferences.getBoolean(j + "_requested", false);
        boolean z = sharedPreferences.getBoolean(j + "_granted", false);
        this.e = z;
        if (!z || a()) {
            return;
        }
        this.e = false;
        this.d = false;
        j();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public static void b() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("botlocation_" + i, 0).edit().clear().apply();
        }
        g.clear();
    }

    public static qr0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        qr0 qr0Var = (qr0) hashMap.get(pair);
        if (qr0Var != null) {
            return qr0Var;
        }
        qr0 qr0Var2 = new qr0(context, i, j);
        hashMap.put(pair, qr0Var2);
        return qr0Var2;
    }

    public static JSONObject g(Location location) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("available", location != null);
            if (location == null) {
                return jSONObject;
            }
            jSONObject.put("latitude", location.getLatitude());
            jSONObject.put("longitude", location.getLongitude());
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                jSONObject.put("horizontal_accuracy", location.getAccuracy());
            } else {
                jSONObject.put("horizontal_accuracy", (Object) null);
            }
            jSONObject.put("altitude", location.getAltitude());
            if (i >= 26) {
                jSONObject.put("vertical_accuracy", location.getVerticalAccuracyMeters());
            } else {
                jSONObject.put("vertical_accuracy", (Object) null);
            }
            jSONObject.put("course", location.getBearing());
            if (i >= 26) {
                jSONObject.put("course_accuracy", location.getBearingAccuracyDegrees());
            } else {
                jSONObject.put("course_accuracy", (Object) null);
            }
            jSONObject.put("speed", location.getSpeed());
            if (i >= 26) {
                jSONObject.put("speed_accuracy", location.getSpeedAccuracyMetersPerSecond());
                return jSONObject;
            }
            jSONObject.put("speed_accuracy", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            ve4.g(e, true);
            return jSONObject;
        }
    }

    public final boolean a() {
        Activity e = e();
        if (e != null) {
            return e.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 || e.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
        }
        return false;
    }

    public final boolean c() {
        return e() != null && e().getPackageManager().hasSystemFeature("android.hardware.location.gps");
    }

    public final Activity e() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ol.X(this.a);
        }
        return activity == null ? ol.X(a.b) : activity;
    }

    public final boolean f() {
        return a() && this.e;
    }

    public final void h(final wu0 wu0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            wu0Var.a(bool, bool);
            return;
        }
        if (a() && (this.d || this.e)) {
            wu0Var.a(Boolean.FALSE, Boolean.TRUE);
            return;
        }
        final byte b = 1;
        final boolean[] zArr = new boolean[1];
        int i = this.b;
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(this.c));
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
        SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, 2131753033, mhc.r(X1), mhc.r(X1)));
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = T2;
        pr0 pr0Var = new pr0(this.a, ygc.h(i).f(), X1);
        int i2 = xtb.L5;
        int w0 = xtb.w0(null, i2, false);
        pdVar.c0 = pr0Var;
        pdVar.d0 = w0;
        pdVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        if (a() || (e = e()) == null || (e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
            alertDialog$Builder.j(pf6.M0(2131753035, null), new md(this) { // from class: mr0
                public final /* synthetic */ qr0 b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i3) {
                    byte b3 = b2;
                    wu0 wu0Var2 = wu0Var;
                    boolean[] zArr2 = zArr;
                    qr0 qr0Var = this.b;
                    qr0Var.getClass();
                    switch (b3) {
                        case 0:
                            zArr2[0] = true;
                            if (!qr0Var.a()) {
                                i2f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(qr0Var, wu0Var2, (byte) 4));
                                break;
                            } else {
                                qr0Var.d = true;
                                qr0Var.e = true;
                                qr0Var.j();
                                Iterator it = qr0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                wu0Var2.a(bool2, bool2);
                                break;
                            }
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                qr0Var.d = true;
                                qr0Var.e = false;
                                qr0Var.j();
                                Iterator it2 = qr0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                wu0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            alertDialog$Builder.j(pf6.M0(2131753029, null), new pe((Object) e2, (Object) zArr, (Object) wu0Var, (byte) 5));
        }
        alertDialog$Builder.g(pf6.M0(2131753034, null), new md(this) { // from class: mr0
            public final /* synthetic */ qr0 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i3) {
                byte b3 = b;
                wu0 wu0Var2 = wu0Var;
                boolean[] zArr2 = zArr;
                qr0 qr0Var = this.b;
                qr0Var.getClass();
                switch (b3) {
                    case 0:
                        zArr2[0] = true;
                        if (!qr0Var.a()) {
                            i2f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(qr0Var, wu0Var2, (byte) 4));
                            break;
                        } else {
                            qr0Var.d = true;
                            qr0Var.e = true;
                            qr0Var.j();
                            Iterator it = qr0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            wu0Var2.a(bool2, bool2);
                            break;
                        }
                    default:
                        if (!zArr2[0]) {
                            zArr2[0] = true;
                            qr0Var.d = true;
                            qr0Var.e = false;
                            qr0Var.j();
                            Iterator it2 = qr0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            wu0Var2.a(Boolean.TRUE, Boolean.FALSE);
                            break;
                        }
                        break;
                }
            }
        });
        alertDialog$Builder.i(new kf(this, zArr, wu0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public final void i(qic qicVar) {
        JSONObject jSONObject = new JSONObject();
        if (!this.e || !a() || !c()) {
            try {
                jSONObject.put("available", false);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            qicVar.a(jSONObject);
            return;
        }
        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
        List<String> providers = locationManager.getProviders(true);
        Location location = null;
        for (int size = providers.size() - 1; size >= 0; size--) {
            location = locationManager.getLastKnownLocation(providers.get(size));
            if (location != null) {
                break;
            }
        }
        if (location != null) {
            qicVar.a(g(location));
            return;
        }
        if (locationManager.isProviderEnabled("gps")) {
            try {
                or0 or0Var = new or0(this, locationManager, new LocationListener[]{or0Var}, qicVar);
                locationManager.requestLocationUpdates("gps", 1L, 0.0f, or0Var);
                return;
            } catch (Exception e2) {
                ve4.g(e2, true);
                qicVar.a(g(null));
                return;
            }
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            try {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                int i = xtb.L5;
                alertDialog$Builder.l(R.raw.permission_request_location, 72, xtb.w0(null, i, false), null);
                alertDialog$Builder.m(i, null);
                alertDialog$Builder.a.U = pf6.M0(2131749293, null);
                alertDialog$Builder.j(pf6.M0(2131751117, null), new xg(context, (byte) 2));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
            } catch (Exception e3) {
                ve4.g(e3, true);
            }
        }
        qicVar.a(g(null));
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(ny6.p(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final ns8 ns8Var) {
        final byte b = 1;
        this.d = true;
        if (!z || a()) {
            this.e = z;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (ns8Var != null) {
                ns8Var.run();
            }
        } else {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(this.c));
            final byte b2 = 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, 2131753033, mhc.r(X1), mhc.r(X1)));
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = T2;
            pr0 pr0Var = new pr0(this.a, ygc.h(i).f(), X1);
            int i2 = xtb.L5;
            int w0 = xtb.w0(null, i2, false);
            pdVar.c0 = pr0Var;
            pdVar.d0 = w0;
            pdVar.e0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(pf6.M0(2131753035, null), new md(this) { // from class: nr0
                    public final /* synthetic */ qr0 b;

                    {
                        this.b = this;
                    }

                    @Override // md
                    public final void n(pd pdVar2, int i3) {
                        byte b3 = b2;
                        ns8 ns8Var2 = ns8Var;
                        qr0 qr0Var = this.b;
                        switch (b3) {
                            case 0:
                                if (!qr0Var.a()) {
                                    i2f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(qr0Var, ns8Var2, (byte) 5));
                                    break;
                                } else {
                                    qr0Var.d = true;
                                    qr0Var.e = true;
                                    qr0Var.j();
                                    Iterator it2 = qr0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    break;
                                }
                            default:
                                qr0Var.d = true;
                                qr0Var.e = false;
                                qr0Var.j();
                                Iterator it3 = qr0Var.f.iterator();
                                while (it3.hasNext()) {
                                    ((Runnable) it3.next()).run();
                                }
                                if (ns8Var2 != null) {
                                    ns8Var2.run();
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(pf6.M0(2131753029, null), new ve(e, b));
            }
            alertDialog$Builder.g(pf6.M0(2131753034, null), new md(this) { // from class: nr0
                public final /* synthetic */ qr0 b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i3) {
                    byte b3 = b;
                    ns8 ns8Var2 = ns8Var;
                    qr0 qr0Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!qr0Var.a()) {
                                i2f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(qr0Var, ns8Var2, (byte) 5));
                                break;
                            } else {
                                qr0Var.d = true;
                                qr0Var.e = true;
                                qr0Var.j();
                                Iterator it2 = qr0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                break;
                            }
                        default:
                            qr0Var.d = true;
                            qr0Var.e = false;
                            qr0Var.j();
                            Iterator it3 = qr0Var.f.iterator();
                            while (it3.hasNext()) {
                                ((Runnable) it3.next()).run();
                            }
                            if (ns8Var2 != null) {
                                ns8Var2.run();
                                break;
                            }
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        j();
    }
}
