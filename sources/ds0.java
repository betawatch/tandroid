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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ds0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public ds0(Context context, int i, long j) {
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

    public static ds0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ds0 ds0Var = (ds0) hashMap.get(pair);
        if (ds0Var != null) {
            return ds0Var;
        }
        ds0 ds0Var2 = new ds0(context, i, j);
        hashMap.put(pair, ds0Var2);
        return ds0Var2;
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
            xc4.g(e, true);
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
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(this.a);
        }
        return activity == null ? pm.X(a.b) : activity;
    }

    public final boolean f() {
        return a() && this.e;
    }

    public final void h(final av0 av0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            av0Var.a(bool, bool);
            return;
        }
        if (a() && (this.d || this.e)) {
            av0Var.a(Boolean.FALSE, Boolean.TRUE);
            return;
        }
        final byte b = 1;
        final boolean[] zArr = new boolean[1];
        int i = this.b;
        w8d b2 = rd7.w1(i).b2(Long.valueOf(this.c));
        final byte b3 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
        SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, 2131753003, hif.r(b2), hif.r(b2)));
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        cs0 cs0Var = new cs0(this.a, yhf.h(i).f(), b2);
        int i2 = eve.F5;
        int v0 = eve.v0(null, i2, false);
        bfVar.f0 = cs0Var;
        bfVar.g0 = v0;
        bfVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        if (a() || (e = e()) == null || (e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
            alertDialog$Builder.j(md6.M0(2131753005, null), new te(this) { // from class: zr0
                public final /* synthetic */ ds0 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i3) {
                    byte b4 = b3;
                    av0 av0Var2 = av0Var;
                    boolean[] zArr2 = zArr;
                    ds0 ds0Var = this.b;
                    ds0Var.getClass();
                    switch (b4) {
                        case 0:
                            zArr2[0] = true;
                            if (!ds0Var.a()) {
                                s6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ds0Var, av0Var2, (byte) 6));
                                break;
                            } else {
                                ds0Var.d = true;
                                ds0Var.e = true;
                                ds0Var.j();
                                Iterator it = ds0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                av0Var2.a(bool2, bool2);
                                break;
                            }
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                ds0Var.d = true;
                                ds0Var.e = false;
                                ds0Var.j();
                                Iterator it2 = ds0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                av0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            alertDialog$Builder.j(md6.M0(2131752999, null), new eg((Object) e2, (Object) zArr, (Object) av0Var, (byte) 5));
        }
        alertDialog$Builder.g(md6.M0(2131753004, null), new te(this) { // from class: zr0
            public final /* synthetic */ ds0 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i3) {
                byte b4 = b;
                av0 av0Var2 = av0Var;
                boolean[] zArr2 = zArr;
                ds0 ds0Var = this.b;
                ds0Var.getClass();
                switch (b4) {
                    case 0:
                        zArr2[0] = true;
                        if (!ds0Var.a()) {
                            s6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ds0Var, av0Var2, (byte) 6));
                            break;
                        } else {
                            ds0Var.d = true;
                            ds0Var.e = true;
                            ds0Var.j();
                            Iterator it = ds0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            av0Var2.a(bool2, bool2);
                            break;
                        }
                    default:
                        if (!zArr2[0]) {
                            zArr2[0] = true;
                            ds0Var.d = true;
                            ds0Var.e = false;
                            ds0Var.j();
                            Iterator it2 = ds0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            av0Var2.a(Boolean.TRUE, Boolean.FALSE);
                            break;
                        }
                        break;
                }
            }
        });
        alertDialog$Builder.i(new yg(this, zArr, av0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public final void i(xjf xjfVar) {
        JSONObject jSONObject = new JSONObject();
        if (!this.e || !a() || !c()) {
            try {
                jSONObject.put("available", false);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            xjfVar.a(jSONObject);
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
            xjfVar.a(g(location));
            return;
        }
        if (locationManager.isProviderEnabled("gps")) {
            try {
                bs0 bs0Var = new bs0(this, locationManager, new LocationListener[]{bs0Var}, xjfVar);
                locationManager.requestLocationUpdates("gps", 1L, 0.0f, bs0Var);
                return;
            } catch (Exception e2) {
                xc4.g(e2, true);
                xjfVar.a(g(null));
                return;
            }
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            try {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                int i = eve.F5;
                alertDialog$Builder.l(R.raw.permission_request_location, 72, eve.v0(null, i, false), null);
                alertDialog$Builder.m(i, null);
                alertDialog$Builder.a.X = md6.M0(2131749189, null);
                alertDialog$Builder.j(md6.M0(2131751083, null), new pi(context, (byte) 2));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.o();
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
        }
        xjfVar.a(g(null));
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(tm6.s(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final xo8 xo8Var) {
        final byte b = 1;
        this.d = true;
        if (!z || a()) {
            this.e = z;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (xo8Var != null) {
                xo8Var.run();
            }
        } else {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            w8d b2 = rd7.w1(i).b2(Long.valueOf(this.c));
            final byte b3 = 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, 2131753003, hif.r(b2), hif.r(b2)));
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = X2;
            cs0 cs0Var = new cs0(this.a, yhf.h(i).f(), b2);
            int i2 = eve.F5;
            int v0 = eve.v0(null, i2, false);
            bfVar.f0 = cs0Var;
            bfVar.g0 = v0;
            bfVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(md6.M0(2131753005, null), new te(this) { // from class: as0
                    public final /* synthetic */ ds0 b;

                    {
                        this.b = this;
                    }

                    @Override // te
                    public final void r(bf bfVar2, int i3) {
                        byte b4 = b3;
                        xo8 xo8Var2 = xo8Var;
                        ds0 ds0Var = this.b;
                        switch (b4) {
                            case 0:
                                if (!ds0Var.a()) {
                                    s6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ds0Var, xo8Var2, (byte) 7));
                                    break;
                                } else {
                                    ds0Var.d = true;
                                    ds0Var.e = true;
                                    ds0Var.j();
                                    Iterator it2 = ds0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    break;
                                }
                            default:
                                ds0Var.d = true;
                                ds0Var.e = false;
                                ds0Var.j();
                                Iterator it3 = ds0Var.f.iterator();
                                while (it3.hasNext()) {
                                    ((Runnable) it3.next()).run();
                                }
                                if (xo8Var2 != null) {
                                    xo8Var2.run();
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(md6.M0(2131752999, null), new kg(e, b));
            }
            alertDialog$Builder.g(md6.M0(2131753004, null), new te(this) { // from class: as0
                public final /* synthetic */ ds0 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i3) {
                    byte b4 = b;
                    xo8 xo8Var2 = xo8Var;
                    ds0 ds0Var = this.b;
                    switch (b4) {
                        case 0:
                            if (!ds0Var.a()) {
                                s6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ds0Var, xo8Var2, (byte) 7));
                                break;
                            } else {
                                ds0Var.d = true;
                                ds0Var.e = true;
                                ds0Var.j();
                                Iterator it2 = ds0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                break;
                            }
                        default:
                            ds0Var.d = true;
                            ds0Var.e = false;
                            ds0Var.j();
                            Iterator it3 = ds0Var.f.iterator();
                            while (it3.hasNext()) {
                                ((Runnable) it3.next()).run();
                            }
                            if (xo8Var2 != null) {
                                xo8Var2.run();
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
