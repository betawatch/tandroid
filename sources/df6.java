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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class df6 extends ih0 implements fq7, yk5, zk5 {
    public static volatile df6[] S = new df6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final xj6 K;
    public long L;
    public final ArrayList M;
    public final xj6 N;
    public Boolean O;
    public boolean P;
    public final cl5 Q;
    public final bl5 R;
    public final xj6 a;
    public final ArrayList b;
    public final xj6 c;
    public final xj6 d;
    public final LocationManager e;
    public final bf6 f;
    public final bf6 h;
    public final bf6 n;
    public final o53 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public df6(int i) {
        super(i);
        this.a = new xj6();
        this.b = new ArrayList();
        this.c = new xj6();
        this.d = new xj6();
        byte b = 0;
        this.f = new bf6(this, b);
        this.h = new bf6(this, b);
        this.n = new bf6(this, b);
        this.r = new o53((Object) this, (byte) 26);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new xj6();
        this.M = new ArrayList();
        this.N = new xj6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((qg2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        bl5 onCreateLocationRequest = ((qg2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        p35 p35Var = (p35) onCreateLocationRequest;
        p35Var.c();
        p35Var.b();
        p35Var.a();
        pm.h3(new ve6(this, (byte) 4));
        getMessagesStorage().a.b(new ve6(this, (byte) 0));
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

    public static void d(Location location, int i, re6 re6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(re6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(re6Var);
        }
        if (location == null) {
            re6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = md6.D0().y;
        } catch (Exception unused) {
            locale = md6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        kp3 kp3Var = Utilities.e;
        af6 af6Var = new af6(locale2, location, i, locale3, re6Var);
        kp3Var.c(af6Var, 300L);
        U.put(re6Var, af6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static df6 f(int i) {
        df6 df6Var;
        df6 df6Var2 = S[i];
        if (df6Var2 != null) {
            return df6Var2;
        }
        synchronized (df6.class) {
            df6Var = S[i];
            if (df6Var == null) {
                df6[] df6VarArr = S;
                df6 df6Var3 = new df6(i);
                df6VarArr[i] = df6Var3;
                df6Var = df6Var3;
            }
        }
        return df6Var;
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
            if (s6i.d("android.permission.ACCESS_COARSE_LOCATION") || s6i.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            xc4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new or7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, (Class<?>) LocationSharingService.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        float[] fArr;
        int accuracy;
        int i;
        int i2;
        int i3;
        dwb dwbVar;
        if (this.s == null) {
            return;
        }
        SparseIntArray sparseIntArray = this.J;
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
            float[] fArr2 = new float[1];
            int i5 = 0;
            while (i5 < arrayList.size()) {
                cf6 cf6Var = (cf6) arrayList.get(i5);
                a9c a9cVar = cf6Var.h.k;
                fec fecVar = a9cVar.media;
                if (fecVar != null && (dwbVar = fecVar.geo) != null && cf6Var.g == cf6Var.f) {
                    int i6 = a9cVar.edit_date;
                    if (i6 == 0) {
                        i6 = a9cVar.date;
                    }
                    if (Math.abs(currentTime - i6) < 10) {
                        fArr = fArr2;
                        Location.distanceBetween(dwbVar.lat, dwbVar._long, this.s.getLatitude(), this.s.getLongitude(), fArr);
                        if (fArr[0] < 1.0f) {
                            i3 = i5;
                            i5 = i3 + 1;
                            fArr2 = fArr;
                        }
                        d9e d9eVar = new d9e();
                        d9eVar.peer = getMessagesController().n1(cf6Var.a);
                        d9eVar.id = cf6Var.b;
                        j1c j1cVar = new j1c();
                        j1cVar.stopped = false;
                        h0c h0cVar = new h0c();
                        h0cVar.lat = pm.c0(this.s.getLatitude());
                        h0cVar._long = pm.c0(this.s.getLongitude());
                        accuracy = (int) this.s.getAccuracy();
                        h0cVar.accuracy_radius = accuracy;
                        if (accuracy != 0) {
                            h0cVar.flags |= 1;
                        }
                        j1cVar.geo_point = h0cVar;
                        i = cf6Var.g;
                        i2 = cf6Var.f;
                        if (i != i2) {
                            j1cVar.proximity_notification_radius = i2;
                            j1cVar.flags |= 8;
                        }
                        j1cVar.heading = e(this.s);
                        j1cVar.flags |= 4;
                        d9eVar.media = j1cVar;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(d9eVar, new wo0((Object) this, (Object) cf6Var, (Object) r3, (Object) d9eVar, (Object) j1cVar, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                d9e d9eVar2 = new d9e();
                d9eVar2.peer = getMessagesController().n1(cf6Var.a);
                d9eVar2.id = cf6Var.b;
                j1c j1cVar2 = new j1c();
                j1cVar2.stopped = false;
                h0c h0cVar2 = new h0c();
                h0cVar2.lat = pm.c0(this.s.getLatitude());
                h0cVar2._long = pm.c0(this.s.getLongitude());
                accuracy = (int) this.s.getAccuracy();
                h0cVar2.accuracy_radius = accuracy;
                if (accuracy != 0) {
                }
                j1cVar2.geo_point = h0cVar2;
                i = cf6Var.g;
                i2 = cf6Var.f;
                if (i != i2) {
                }
                j1cVar2.heading = e(this.s);
                j1cVar2.flags |= 4;
                d9eVar2.media = j1cVar2;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(d9eVar2, new wo0((Object) this, (Object) cf6Var, (Object) iArr, (Object) d9eVar2, (Object) j1cVar2, (byte) 7));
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = jq7.O4;
        xj6 xj6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) xj6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                n57 n57Var = (n57) arrayList3.get(i4);
                if (n57Var.Q3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(n57Var.k);
                            break;
                        } else {
                            if (n57.G1(((a9c) arrayList2.get(i5)).from_id) == n57Var.d1()) {
                                arrayList2.set(i5, n57Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    a9c a9cVar = n57Var.k;
                    if (a9cVar.action instanceof gac) {
                        long E0 = n57.E0(a9cVar);
                        if (pth.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                jq7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == jq7.v) {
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
                cf6 cf6Var = (cf6) arrayList4.get(i6);
                n57 n57Var2 = cf6Var.h;
                if (longValue2 == (n57Var2 != null ? n57.w0(n57Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(cf6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(cf6Var.a));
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
        if (i == jq7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) xj6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                n57 n57Var3 = (n57) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (n57.G1(((a9c) arrayList.get(i9)).from_id) == n57Var3.d1()) {
                        if (n57Var3.Q3()) {
                            arrayList.set(i9, n57Var3.k);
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
                jq7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final cf6 h(long j) {
        return (cf6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [mde] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [h3e] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? mdeVar;
        if (pth.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        xj6 xj6Var = this.d;
        Integer num = (Integer) xj6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            xj6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (pth.y(j)) {
                long j2 = -j;
                if (lc2.S(this.currentAccount, j2)) {
                    mdeVar = new h3e();
                    int size = arrayList.size();
                    while (i < size) {
                        i = tm6.i(((a9c) arrayList.get(i)).id, i, 1, mdeVar.id);
                    }
                    mdeVar.channel = getMessagesController().j1(j2);
                    getConnectionsManager().sendRequest(mdeVar, new we6(this, (byte) 2));
                }
            }
            mdeVar = new mde();
            int size2 = arrayList.size();
            while (i < size2) {
                i = tm6.i(((a9c) arrayList.get(i)).id, i, 1, mdeVar.id);
            }
            getConnectionsManager().sendRequest(mdeVar, new we6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new uu((Object) this, j, (byte) 19));
    }

    public final void l(cf6 cf6Var, int i) {
        getMessagesStorage().a.b(new oc4((Object) this, i, (Object) cf6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                pm.h3(new yn3((byte) 28));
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
        cf6 cf6Var = (cf6) this.N.f(j);
        if (cf6Var != null) {
            cf6Var.f = i;
        }
        getMessagesStorage().a.b(new tx1((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new ve6(this, (byte) 6));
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
            ((qg2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((cfg) ((ya3) this.Q).b).c();
                return;
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                xc4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((qg2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((qg2) a.i()).removeLocationUpdates(this.r);
                ((cfg) ((ya3) this.Q).b).d();
            } catch (Throwable th) {
                xc4.g(th, false);
            }
        }
        bf6 bf6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(bf6Var);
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
                cf6 cf6Var = (cf6) arrayList.get(i);
                if (cf6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(cf6Var.a);
                    l(cf6Var, 1);
                    pm.h3(new ye6(this, cf6Var, (byte) 2));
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
