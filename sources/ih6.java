// default package

import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ih6 extends jh0 implements ss7, wm5, xm5 {
    public static volatile ih6[] S = new ih6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final bm6 K;
    public long L;
    public final ArrayList M;
    public final bm6 N;
    public Boolean O;
    public boolean P;
    public final an5 Q;
    public final zm5 R;
    public final bm6 a;
    public final ArrayList b;
    public final bm6 c;
    public final bm6 d;
    public final LocationManager e;
    public final gh6 f;
    public final gh6 h;
    public final gh6 n;
    public final lh3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public ih6(int i) {
        super(i);
        this.a = new bm6();
        this.b = new ArrayList();
        this.c = new bm6();
        this.d = new bm6();
        byte b = 0;
        this.f = new gh6(this, b);
        this.h = new gh6(this, b);
        this.n = new gh6(this, b);
        this.r = new lh3((Object) this, (byte) 19);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new bm6();
        this.M = new ArrayList();
        this.N = new bm6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((oh2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        zm5 onCreateLocationRequest = ((oh2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        l55 l55Var = (l55) onCreateLocationRequest;
        l55Var.c();
        l55Var.b();
        l55Var.a();
        pm.h3(new ah6(this, (byte) 4));
        getMessagesStorage().a.b(new ah6(this, (byte) 0));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int codePointCount = upperCase.codePointCount(0, upperCase.length());
        if (codePointCount > 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < codePointCount; i++) {
            sb.append(Character.toChars(Character.codePointAt(upperCase, i) - (-127397)));
        }
        return sb.toString();
    }

    public static String c(double d, double d2) {
        if (d2 > 65.0d) {
            return "Arctic Ocean";
        }
        if (d > -88.0d && d < 40.0d && d2 > 0.0d) {
            return "Atlantic Ocean";
        }
        if (d > -60.0d && d < 20.0d && d2 <= 0.0d) {
            return "Atlantic Ocean";
        }
        if (d2 <= 30.0d && d >= 20.0d && d < 150.0d) {
            return "Indian Ocean";
        }
        if ((d > 106.0d || d < -60.0d) && d2 > 0.0d) {
            return "Pacific Ocean";
        }
        if ((d > 150.0d || d < -60.0d) && d2 <= 0.0d) {
            return "Pacific Ocean";
        }
        return null;
    }

    public static void d(Location location, int i, wg6 wg6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(wg6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(wg6Var);
        }
        if (location == null) {
            wg6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = rf6.D0().y;
        } catch (Exception unused) {
            locale = rf6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        tq3 tq3Var = Utilities.e;
        fh6 fh6Var = new fh6(locale2, location, i, locale3, wg6Var);
        tq3Var.c(fh6Var, 300L);
        U.put(wg6Var, fh6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static ih6 f(int i) {
        ih6 ih6Var;
        ih6 ih6Var2 = S[i];
        if (ih6Var2 != null) {
            return ih6Var2;
        }
        synchronized (ih6.class) {
            ih6Var = S[i];
            if (ih6Var == null) {
                ih6[] ih6VarArr = S;
                ih6 ih6Var3 = new ih6(i);
                ih6VarArr[i] = ih6Var3;
                ih6Var = ih6Var3;
            }
        }
        return ih6Var;
    }

    public static int g() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += f(i2).M.size();
        }
        return i;
    }

    public static void q() {
        try {
            if (l6i.d("android.permission.ACCESS_COARSE_LOCATION") || l6i.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            qe4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new bu7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, (Class<?>) LocationSharingService.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        float[] fArr;
        a2c a2cVar;
        int i;
        int i2;
        int i3;
        lyb lybVar;
        if (this.s == null) {
            return;
        }
        SparseIntArray sparseIntArray = this.J;
        byte b = 0;
        if (sparseIntArray.size() != 0) {
            if (z) {
                for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                    getConnectionsManager().cancelRequest(sparseIntArray.keyAt(i4), false);
                }
            }
            sparseIntArray.clear();
        }
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int currentTime = getConnectionsManager().getCurrentTime();
            byte b2 = 1;
            float[] fArr2 = new float[1];
            int i5 = 0;
            while (i5 < arrayList.size()) {
                hh6 hh6Var = (hh6) arrayList.get(i5);
                fac facVar = hh6Var.h.k;
                mfc mfcVar = facVar.media;
                if (mfcVar != null && (lybVar = mfcVar.geo) != null && hh6Var.g == hh6Var.f) {
                    int i6 = facVar.edit_date;
                    if (i6 == 0) {
                        i6 = facVar.date;
                    }
                    if (Math.abs(currentTime - i6) < 10) {
                        fArr = fArr2;
                        Location.distanceBetween(lybVar.lat, lybVar._long, this.s.getLatitude(), this.s.getLongitude(), fArr);
                        if (fArr[0] < 1.0f) {
                            i3 = i5;
                            i5 = i3 + 1;
                            fArr2 = fArr;
                        }
                        y8e y8eVar = new y8e();
                        y8eVar.peer = getMessagesController().n1(hh6Var.a);
                        y8eVar.id = hh6Var.b;
                        w2c w2cVar = new w2c(b2);
                        y8eVar.media = w2cVar;
                        w2cVar.stopped = false;
                        w2cVar.geo_point = new b2c(b);
                        y8eVar.media.geo_point.lat = pm.c0(this.s.getLatitude());
                        y8eVar.media.geo_point._long = pm.c0(this.s.getLongitude());
                        y8eVar.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                        v2c v2cVar = y8eVar.media;
                        a2cVar = v2cVar.geo_point;
                        if (a2cVar.accuracy_radius != 0) {
                            a2cVar.flags |= 1;
                        }
                        i = hh6Var.g;
                        i2 = hh6Var.f;
                        if (i != i2) {
                            v2cVar.proximity_notification_radius = i2;
                            v2cVar.flags |= 8;
                        }
                        v2cVar.heading = e(this.s);
                        y8eVar.media.flags |= 4;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(y8eVar, new gv0((Object) this, (Object) hh6Var, (Object) r3, (Object) y8eVar, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                y8e y8eVar2 = new y8e();
                y8eVar2.peer = getMessagesController().n1(hh6Var.a);
                y8eVar2.id = hh6Var.b;
                w2c w2cVar2 = new w2c(b2);
                y8eVar2.media = w2cVar2;
                w2cVar2.stopped = false;
                w2cVar2.geo_point = new b2c(b);
                y8eVar2.media.geo_point.lat = pm.c0(this.s.getLatitude());
                y8eVar2.media.geo_point._long = pm.c0(this.s.getLongitude());
                y8eVar2.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                v2c v2cVar2 = y8eVar2.media;
                a2cVar = v2cVar2.geo_point;
                if (a2cVar.accuracy_radius != 0) {
                }
                i = hh6Var.g;
                i2 = hh6Var.f;
                if (i != i2) {
                }
                v2cVar2.heading = e(this.s);
                y8eVar2.media.flags |= 4;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(y8eVar2, new gv0((Object) this, (Object) hh6Var, (Object) iArr, (Object) y8eVar2, (byte) 7));
                int[] iArr2 = {sendRequest2};
                sparseIntArray.put(sendRequest2, 0);
                i5 = i3 + 1;
                fArr2 = fArr;
            }
        }
        getConnectionsManager().resumeNetworkMaybe();
        if (SystemClock.elapsedRealtime() > this.L) {
            r(false);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = ws7.O4;
        bm6 bm6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) bm6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                z77 z77Var = (z77) arrayList3.get(i4);
                if (z77Var.Q3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(z77Var.k);
                            break;
                        } else {
                            if (z77.G1(((fac) arrayList2.get(i5)).from_id) == z77Var.d1()) {
                                arrayList2.set(i5, z77Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    fac facVar = z77Var.k;
                    if (facVar.action instanceof lbc) {
                        long E0 = z77.E0(facVar);
                        if (nth.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                ws7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == ws7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            ArrayList arrayList4 = this.M;
            if (arrayList4.isEmpty()) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[0];
            long longValue2 = ((Long) objArr[1]).longValue();
            ArrayList arrayList6 = null;
            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                hh6 hh6Var = (hh6) arrayList4.get(i6);
                z77 z77Var2 = hh6Var.h;
                if (longValue2 == (z77Var2 != null ? z77.w0(z77Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(hh6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(hh6Var.a));
                }
            }
            if (arrayList6 != null) {
                for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                    k(((Long) arrayList6.get(i7)).longValue());
                }
                return;
            }
            return;
        }
        if (i == ws7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) bm6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                z77 z77Var3 = (z77) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (z77.G1(((fac) arrayList.get(i9)).from_id) == z77Var3.d1()) {
                        if (z77Var3.Q3()) {
                            arrayList.set(i9, z77Var3.k);
                        } else {
                            arrayList.remove(i9);
                        }
                        z2 = true;
                    } else {
                        i9++;
                    }
                }
            }
            if (z2) {
                ws7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final hh6 h(long j) {
        return (hh6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [gde] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [c3e] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? gdeVar;
        if (nth.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        bm6 bm6Var = this.d;
        Integer num = (Integer) bm6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            bm6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (nth.y(j)) {
                long j2 = -j;
                if (gd2.S(this.currentAccount, j2)) {
                    gdeVar = new c3e();
                    int size = arrayList.size();
                    while (i < size) {
                        i = zo6.h(((fac) arrayList.get(i)).id, i, 1, gdeVar.id);
                    }
                    gdeVar.channel = getMessagesController().j1(j2);
                    getConnectionsManager().sendRequest(gdeVar, new bh6(this, (byte) 2));
                }
            }
            gdeVar = new gde();
            int size2 = arrayList.size();
            while (i < size2) {
                i = zo6.h(((fac) arrayList.get(i)).id, i, 1, gdeVar.id);
            }
            getConnectionsManager().sendRequest(gdeVar, new bh6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new uu((Object) this, j, (byte) 19));
    }

    public final void l(hh6 hh6Var, int i) {
        getMessagesStorage().a.b(new he4((Object) this, i, (Object) hh6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                pm.h3(new hp3((byte) 28));
            }
        }
    }

    public final void n(Location location, boolean z) {
        Location location2;
        if (location == null) {
            return;
        }
        this.I = true;
        if (z || ((location2 = this.s) != null && location2.distanceTo(location) >= 20.0f)) {
            this.w = SystemClock.elapsedRealtime() - 30000;
            this.x = false;
        } else if (this.x) {
            this.w = SystemClock.elapsedRealtime() - 10000;
            this.x = false;
        }
        m(location);
    }

    public final void o(int i, long j, boolean z) {
        hh6 hh6Var = (hh6) this.N.f(j);
        if (hh6Var != null) {
            hh6Var.f = i;
        }
        getMessagesStorage().a.b(new gy1((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new ah6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (this.H) {
            return;
        }
        this.y = SystemClock.elapsedRealtime();
        this.H = true;
        Boolean bool = this.O;
        if (bool == null) {
            ((oh2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((gfg) ((lh3) this.Q).b).c();
                return;
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                qe4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((oh2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((oh2) a.i()).removeLocationUpdates(this.r);
                ((gfg) ((lh3) this.Q).b).d();
            } catch (Throwable th) {
                qe4.g(th, false);
            }
        }
        gh6 gh6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(gh6Var);
        if (z) {
            locationManager.removeUpdates(this.h);
            locationManager.removeUpdates(this.n);
        }
    }

    public final void t() {
        Location location;
        getUserConfig();
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int i = 0;
            boolean z = false;
            while (i < arrayList.size()) {
                hh6 hh6Var = (hh6) arrayList.get(i);
                if (hh6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(hh6Var.a);
                    l(hh6Var, 1);
                    pm.h3(new dh6(this, hh6Var, (byte) 2));
                    i--;
                    z = true;
                }
                i++;
            }
            if (z && arrayList.isEmpty()) {
                r(true);
            }
        }
        if (!this.H) {
            if (arrayList.isEmpty() || Math.abs(this.w - SystemClock.elapsedRealtime()) <= 30000) {
                return;
            }
            this.y = SystemClock.elapsedRealtime();
            p();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.I || Math.abs(this.y - elapsedRealtime) > 10000 || (SystemClock.elapsedRealtime() > this.L && Math.abs(this.w - SystemClock.elapsedRealtime()) >= 2000 && (location = this.s) != null && location.getElapsedRealtimeNanos() / 1000000 >= this.y)) {
            this.I = false;
            this.x = true;
            boolean z2 = SystemClock.elapsedRealtime() - this.w > 2000;
            this.y = elapsedRealtime;
            this.w = SystemClock.elapsedRealtime();
            a(z2);
        }
    }
}
