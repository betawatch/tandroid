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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gs0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public gs0(Context context, int i, long j) {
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

    public static gs0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        gs0 gs0Var = (gs0) hashMap.get(pair);
        if (gs0Var != null) {
            return gs0Var;
        }
        gs0 gs0Var2 = new gs0(context, i, j);
        hashMap.put(pair, gs0Var2);
        return gs0Var2;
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
            qe4.g(e, true);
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

    public final void h(final ev0 ev0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            ev0Var.a(bool, bool);
            return;
        }
        if (a() && (this.d || this.e)) {
            ev0Var.a(Boolean.FALSE, Boolean.TRUE);
            return;
        }
        final byte b = 1;
        final boolean[] zArr = new boolean[1];
        int i = this.b;
        s8d b2 = gg7.w1(i).b2(Long.valueOf(this.c));
        final byte b3 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
        SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, 2131753003, iif.r(b2), iif.r(b2)));
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        fs0 fs0Var = new fs0(this.a, zhf.h(i).f(), b2);
        int i2 = ave.F5;
        int v0 = ave.v0(null, i2, false);
        bfVar.f0 = fs0Var;
        bfVar.g0 = v0;
        bfVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        if (a() || (e = e()) == null || (e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
            alertDialog$Builder.j(rf6.M0(2131753005, null), new te(this) { // from class: cs0
                public final /* synthetic */ gs0 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i3) {
                    byte b4 = b3;
                    ev0 ev0Var2 = ev0Var;
                    boolean[] zArr2 = zArr;
                    gs0 gs0Var = this.b;
                    gs0Var.getClass();
                    switch (b4) {
                        case 0:
                            zArr2[0] = true;
                            if (!gs0Var.a()) {
                                l6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(gs0Var, ev0Var2, (byte) 6));
                                break;
                            } else {
                                gs0Var.d = true;
                                gs0Var.e = true;
                                gs0Var.j();
                                Iterator it = gs0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                ev0Var2.a(bool2, bool2);
                                break;
                            }
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                gs0Var.d = true;
                                gs0Var.e = false;
                                gs0Var.j();
                                Iterator it2 = gs0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                ev0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            alertDialog$Builder.j(rf6.M0(2131752999, null), new cg((Object) e2, (Object) zArr, (Object) ev0Var, (byte) 5));
        }
        alertDialog$Builder.g(rf6.M0(2131753004, null), new te(this) { // from class: cs0
            public final /* synthetic */ gs0 b;

            {
                this.b = this;
            }

            @Override // te
            public final void q(bf bfVar2, int i3) {
                byte b4 = b;
                ev0 ev0Var2 = ev0Var;
                boolean[] zArr2 = zArr;
                gs0 gs0Var = this.b;
                gs0Var.getClass();
                switch (b4) {
                    case 0:
                        zArr2[0] = true;
                        if (!gs0Var.a()) {
                            l6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(gs0Var, ev0Var2, (byte) 6));
                            break;
                        } else {
                            gs0Var.d = true;
                            gs0Var.e = true;
                            gs0Var.j();
                            Iterator it = gs0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            ev0Var2.a(bool2, bool2);
                            break;
                        }
                    default:
                        if (!zArr2[0]) {
                            zArr2[0] = true;
                            gs0Var.d = true;
                            gs0Var.e = false;
                            gs0Var.j();
                            Iterator it2 = gs0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            ev0Var2.a(Boolean.TRUE, Boolean.FALSE);
                            break;
                        }
                        break;
                }
            }
        });
        alertDialog$Builder.i(new vg(this, zArr, ev0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public final void i(yjf yjfVar) {
        JSONObject jSONObject = new JSONObject();
        if (!this.e || !a() || !c()) {
            try {
                jSONObject.put("available", false);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            yjfVar.a(jSONObject);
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
            yjfVar.a(g(location));
            return;
        }
        if (locationManager.isProviderEnabled("gps")) {
            try {
                es0 es0Var = new es0(this, locationManager, new LocationListener[]{es0Var}, yjfVar);
                locationManager.requestLocationUpdates("gps", 1L, 0.0f, es0Var);
                return;
            } catch (Exception e2) {
                qe4.g(e2, true);
                yjfVar.a(g(null));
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
                int i = ave.F5;
                alertDialog$Builder.l(R.raw.permission_request_location, 72, ave.v0(null, i, false), null);
                alertDialog$Builder.m(i, null);
                alertDialog$Builder.a.X = rf6.M0(2131749189, null);
                alertDialog$Builder.j(rf6.M0(2131751083, null), new oi(context, (byte) 2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.o();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
        yjfVar.a(g(null));
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(zo6.r(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final as8 as8Var) {
        final byte b = 1;
        this.d = true;
        if (!z || a()) {
            this.e = z;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (as8Var != null) {
                as8Var.run();
            }
        } else {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(this.c));
            final byte b3 = 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, 2131753003, iif.r(b2), iif.r(b2)));
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = X2;
            fs0 fs0Var = new fs0(this.a, zhf.h(i).f(), b2);
            int i2 = ave.F5;
            int v0 = ave.v0(null, i2, false);
            bfVar.f0 = fs0Var;
            bfVar.g0 = v0;
            bfVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(rf6.M0(2131753005, null), new te(this) { // from class: ds0
                    public final /* synthetic */ gs0 b;

                    {
                        this.b = this;
                    }

                    @Override // te
                    public final void q(bf bfVar2, int i3) {
                        byte b4 = b3;
                        as8 as8Var2 = as8Var;
                        gs0 gs0Var = this.b;
                        switch (b4) {
                            case 0:
                                if (!gs0Var.a()) {
                                    l6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(gs0Var, as8Var2, (byte) 7));
                                    break;
                                } else {
                                    gs0Var.d = true;
                                    gs0Var.e = true;
                                    gs0Var.j();
                                    Iterator it2 = gs0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    break;
                                }
                            default:
                                gs0Var.d = true;
                                gs0Var.e = false;
                                gs0Var.j();
                                Iterator it3 = gs0Var.f.iterator();
                                while (it3.hasNext()) {
                                    ((Runnable) it3.next()).run();
                                }
                                if (as8Var2 != null) {
                                    as8Var2.run();
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(rf6.M0(2131752999, null), new ig(e, b));
            }
            alertDialog$Builder.g(rf6.M0(2131753004, null), new te(this) { // from class: ds0
                public final /* synthetic */ gs0 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i3) {
                    byte b4 = b;
                    as8 as8Var2 = as8Var;
                    gs0 gs0Var = this.b;
                    switch (b4) {
                        case 0:
                            if (!gs0Var.a()) {
                                l6i.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(gs0Var, as8Var2, (byte) 7));
                                break;
                            } else {
                                gs0Var.d = true;
                                gs0Var.e = true;
                                gs0Var.j();
                                Iterator it2 = gs0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                break;
                            }
                        default:
                            gs0Var.d = true;
                            gs0Var.e = false;
                            gs0Var.j();
                            Iterator it3 = gs0Var.f.iterator();
                            while (it3.hasNext()) {
                                ((Runnable) it3.next()).run();
                            }
                            if (as8Var2 != null) {
                                as8Var2.run();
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
