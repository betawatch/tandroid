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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ps0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public ps0(Context context, int i, long j) {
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

    public static ps0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ps0 ps0Var = (ps0) hashMap.get(pair);
        if (ps0Var != null) {
            return ps0Var;
        }
        ps0 ps0Var2 = new ps0(context, i, j);
        hashMap.put(pair, ps0Var2);
        return ps0Var2;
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
            ug4.g(e, true);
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
            activity = nm.X(this.a);
        }
        return activity == null ? nm.X(a.b) : activity;
    }

    public final boolean f() {
        return a() && this.e;
    }

    public final void h(final pv0 pv0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            pv0Var.a(bool, bool);
            return;
        }
        if (a() && (this.d || this.e)) {
            pv0Var.a(Boolean.FALSE, Boolean.TRUE);
            return;
        }
        final byte b = 1;
        final boolean[] zArr = new boolean[1];
        int i = this.b;
        k2d b2 = mk7.w1(i).b2(Long.valueOf(this.c));
        final byte b3 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
        SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, 2131753003, faf.r(b2), faf.r(b2)));
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        os0 os0Var = new os0(this.a, t9f.h(i).f(), b2);
        int i2 = yle.F5;
        int v0 = yle.v0(null, i2, false);
        zeVar.f0 = os0Var;
        zeVar.g0 = v0;
        zeVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        if (a() || (e = e()) == null || (e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
            alertDialog$Builder.j(fj6.M0(2131753005, null), new re(this) { // from class: ls0
                public final /* synthetic */ ps0 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i3) {
                    byte b4 = b3;
                    pv0 pv0Var2 = pv0Var;
                    boolean[] zArr2 = zArr;
                    ps0 ps0Var = this.b;
                    ps0Var.getClass();
                    switch (b4) {
                        case 0:
                            zArr2[0] = true;
                            if (!ps0Var.a()) {
                                gyh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, pv0Var2, (byte) 6));
                                break;
                            } else {
                                ps0Var.d = true;
                                ps0Var.e = true;
                                ps0Var.j();
                                Iterator it = ps0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                pv0Var2.a(bool2, bool2);
                                break;
                            }
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                ps0Var.d = true;
                                ps0Var.e = false;
                                ps0Var.j();
                                Iterator it2 = ps0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                pv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            alertDialog$Builder.j(fj6.M0(2131752999, null), new ag((Object) e2, (Object) zArr, (Object) pv0Var, (byte) 5));
        }
        alertDialog$Builder.g(fj6.M0(2131753004, null), new re(this) { // from class: ls0
            public final /* synthetic */ ps0 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i3) {
                byte b4 = b;
                pv0 pv0Var2 = pv0Var;
                boolean[] zArr2 = zArr;
                ps0 ps0Var = this.b;
                ps0Var.getClass();
                switch (b4) {
                    case 0:
                        zArr2[0] = true;
                        if (!ps0Var.a()) {
                            gyh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, pv0Var2, (byte) 6));
                            break;
                        } else {
                            ps0Var.d = true;
                            ps0Var.e = true;
                            ps0Var.j();
                            Iterator it = ps0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            pv0Var2.a(bool2, bool2);
                            break;
                        }
                    default:
                        if (!zArr2[0]) {
                            zArr2[0] = true;
                            ps0Var.d = true;
                            ps0Var.e = false;
                            ps0Var.j();
                            Iterator it2 = ps0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            pv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                            break;
                        }
                        break;
                }
            }
        });
        alertDialog$Builder.i(new ug(this, zArr, pv0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public final void i(ubf ubfVar) {
        JSONObject jSONObject = new JSONObject();
        if (!this.e || !a() || !c()) {
            try {
                jSONObject.put("available", false);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            ubfVar.a(jSONObject);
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
            ubfVar.a(g(location));
            return;
        }
        if (locationManager.isProviderEnabled("gps")) {
            try {
                ns0 ns0Var = new ns0(this, locationManager, new LocationListener[]{ns0Var}, ubfVar);
                locationManager.requestLocationUpdates("gps", 1L, 0.0f, ns0Var);
                return;
            } catch (Exception e2) {
                ug4.g(e2, true);
                ubfVar.a(g(null));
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
                int i = yle.F5;
                alertDialog$Builder.l(R.raw.permission_request_location, 72, yle.v0(null, i, false), null);
                alertDialog$Builder.m(i, null);
                alertDialog$Builder.a.X = fj6.M0(2131749189, null);
                alertDialog$Builder.j(fj6.M0(2131751083, null), new mi(context, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.o();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
        ubfVar.a(g(null));
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(zt6.r(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final zw8 zw8Var) {
        final byte b = 1;
        this.d = true;
        if (!z || a()) {
            this.e = z;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (zw8Var != null) {
                zw8Var.run();
            }
        } else {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            k2d b2 = mk7.w1(i).b2(Long.valueOf(this.c));
            final byte b3 = 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, 2131753003, faf.r(b2), faf.r(b2)));
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = X2;
            os0 os0Var = new os0(this.a, t9f.h(i).f(), b2);
            int i2 = yle.F5;
            int v0 = yle.v0(null, i2, false);
            zeVar.f0 = os0Var;
            zeVar.g0 = v0;
            zeVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(fj6.M0(2131753005, null), new re(this) { // from class: ms0
                    public final /* synthetic */ ps0 b;

                    {
                        this.b = this;
                    }

                    @Override // re
                    public final void u(ze zeVar2, int i3) {
                        byte b4 = b3;
                        zw8 zw8Var2 = zw8Var;
                        ps0 ps0Var = this.b;
                        switch (b4) {
                            case 0:
                                if (!ps0Var.a()) {
                                    gyh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, zw8Var2, (byte) 7));
                                    break;
                                } else {
                                    ps0Var.d = true;
                                    ps0Var.e = true;
                                    ps0Var.j();
                                    Iterator it2 = ps0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    break;
                                }
                            default:
                                ps0Var.d = true;
                                ps0Var.e = false;
                                ps0Var.j();
                                Iterator it3 = ps0Var.f.iterator();
                                while (it3.hasNext()) {
                                    ((Runnable) it3.next()).run();
                                }
                                if (zw8Var2 != null) {
                                    zw8Var2.run();
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(fj6.M0(2131752999, null), new hg(e, b));
            }
            alertDialog$Builder.g(fj6.M0(2131753004, null), new re(this) { // from class: ms0
                public final /* synthetic */ ps0 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i3) {
                    byte b4 = b;
                    zw8 zw8Var2 = zw8Var;
                    ps0 ps0Var = this.b;
                    switch (b4) {
                        case 0:
                            if (!ps0Var.a()) {
                                gyh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, zw8Var2, (byte) 7));
                                break;
                            } else {
                                ps0Var.d = true;
                                ps0Var.e = true;
                                ps0Var.j();
                                Iterator it2 = ps0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                break;
                            }
                        default:
                            ps0Var.d = true;
                            ps0Var.e = false;
                            ps0Var.j();
                            Iterator it3 = ps0Var.f.iterator();
                            while (it3.hasNext()) {
                                ((Runnable) it3.next()).run();
                            }
                            if (zw8Var2 != null) {
                                zw8Var2.run();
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
