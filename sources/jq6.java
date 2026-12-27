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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jq6 extends ii0 implements m28, nv5, ov5 {
    public static volatile jq6[] S = new jq6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final dv6 K;
    public long L;
    public final ArrayList M;
    public final dv6 N;
    public Boolean O;
    public boolean P;
    public final rv5 Q;
    public final qv5 R;
    public final dv6 a;
    public final ArrayList b;
    public final dv6 c;
    public final dv6 d;
    public final LocationManager e;
    public final hq6 f;
    public final hq6 h;
    public final hq6 n;
    public final gk3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public jq6(int i) {
        super(i);
        this.a = new dv6();
        this.b = new ArrayList();
        this.c = new dv6();
        this.d = new dv6();
        byte b = 0;
        this.f = new hq6(this, b);
        this.h = new hq6(this, b);
        this.n = new hq6(this, b);
        this.r = new gk3((Object) this, (byte) 20);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new dv6();
        this.M = new ArrayList();
        this.N = new dv6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((s63) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        qv5 onCreateLocationRequest = ((s63) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        gc5 gc5Var = (gc5) onCreateLocationRequest;
        gc5Var.c();
        gc5Var.b();
        gc5Var.a();
        an.h3(new aq6(this, (byte) 4));
        getMessagesStorage().a.b(new aq6(this, (byte) 0));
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

    public static void d(Location location, int i, wp6 wp6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(wp6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(wp6Var);
        }
        if (location == null) {
            wp6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = oo6.D0().y;
        } catch (Exception unused) {
            locale = oo6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        iv3 iv3Var = Utilities.e;
        gq6 gq6Var = new gq6(locale2, location, i, locale3, wp6Var);
        iv3Var.c(gq6Var, 300L);
        U.put(wp6Var, gq6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static jq6 f(int i) {
        jq6 jq6Var;
        jq6 jq6Var2 = S[i];
        if (jq6Var2 != null) {
            return jq6Var2;
        }
        synchronized (jq6.class) {
            jq6Var = S[i];
            if (jq6Var == null) {
                jq6[] jq6VarArr = S;
                jq6 jq6Var3 = new jq6(i);
                jq6VarArr[i] = jq6Var3;
                jq6Var = jq6Var3;
            }
        }
        return jq6Var;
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
            if (a2h.d("android.permission.ACCESS_COARSE_LOCATION") || a2h.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            lk4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new v38(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, (Class<?>) LocationSharingService.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        float[] fArr;
        TLRPC.InputGeoPoint inputGeoPoint;
        int i;
        int i2;
        int i3;
        TLRPC.GeoPoint geoPoint;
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
                iq6 iq6Var = (iq6) arrayList.get(i5);
                TLRPC.Message message = iq6Var.h.k;
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && (geoPoint = messageMedia.geo) != null && iq6Var.g == iq6Var.f) {
                    int i6 = message.edit_date;
                    if (i6 == 0) {
                        i6 = message.date;
                    }
                    if (Math.abs(currentTime - i6) < 10) {
                        fArr = fArr2;
                        Location.distanceBetween(geoPoint.lat, geoPoint._long, this.s.getLatitude(), this.s.getLongitude(), fArr);
                        if (fArr[0] < 1.0f) {
                            i3 = i5;
                            i5 = i3 + 1;
                            fArr2 = fArr;
                        }
                        s3d s3dVar = new s3d();
                        s3dVar.peer = getMessagesController().n1(iq6Var.a);
                        s3dVar.id = iq6Var.b;
                        TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                        s3dVar.media = tL_inputMediaGeoLive;
                        tL_inputMediaGeoLive.stopped = false;
                        tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                        s3dVar.media.geo_point.lat = an.c0(this.s.getLatitude());
                        s3dVar.media.geo_point._long = an.c0(this.s.getLongitude());
                        s3dVar.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                        TLRPC.InputMedia inputMedia = s3dVar.media;
                        inputGeoPoint = inputMedia.geo_point;
                        if (inputGeoPoint.accuracy_radius != 0) {
                            inputGeoPoint.flags |= 1;
                        }
                        i = iq6Var.g;
                        i2 = iq6Var.f;
                        if (i != i2) {
                            inputMedia.proximity_notification_radius = i2;
                            inputMedia.flags |= 8;
                        }
                        inputMedia.heading = e(this.s);
                        s3dVar.media.flags |= 4;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(s3dVar, new rw0((Object) this, (Object) iq6Var, (Object) r3, (Object) s3dVar, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                s3d s3dVar2 = new s3d();
                s3dVar2.peer = getMessagesController().n1(iq6Var.a);
                s3dVar2.id = iq6Var.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive2 = new TLRPC.TL_inputMediaGeoLive();
                s3dVar2.media = tL_inputMediaGeoLive2;
                tL_inputMediaGeoLive2.stopped = false;
                tL_inputMediaGeoLive2.geo_point = new TLRPC.TL_inputGeoPoint();
                s3dVar2.media.geo_point.lat = an.c0(this.s.getLatitude());
                s3dVar2.media.geo_point._long = an.c0(this.s.getLongitude());
                s3dVar2.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                TLRPC.InputMedia inputMedia2 = s3dVar2.media;
                inputGeoPoint = inputMedia2.geo_point;
                if (inputGeoPoint.accuracy_radius != 0) {
                }
                i = iq6Var.g;
                i2 = iq6Var.f;
                if (i != i2) {
                }
                inputMedia2.heading = e(this.s);
                s3dVar2.media.flags |= 4;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(s3dVar2, new rw0((Object) this, (Object) iq6Var, (Object) iArr, (Object) s3dVar2, (byte) 7));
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = q28.O4;
        dv6 dv6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) dv6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                hh7 hh7Var = (hh7) arrayList3.get(i4);
                if (hh7Var.O3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(hh7Var.k);
                            break;
                        } else {
                            if (hh7.F1(((TLRPC.Message) arrayList2.get(i5)).from_id) == hh7Var.d1()) {
                                arrayList2.set(i5, hh7Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    TLRPC.Message message = hh7Var.k;
                    if (message.action instanceof TLRPC.TL_messageActionGeoProximityReached) {
                        long E0 = hh7.E0(message);
                        if (cm3.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                q28.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == q28.v) {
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
                iq6 iq6Var = (iq6) arrayList4.get(i6);
                hh7 hh7Var2 = iq6Var.h;
                if (longValue2 == (hh7Var2 != null ? hh7.w0(hh7Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(iq6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(iq6Var.a));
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
        if (i == q28.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) dv6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                hh7 hh7Var3 = (hh7) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (hh7.F1(((TLRPC.Message) arrayList.get(i9)).from_id) == hh7Var3.d1()) {
                        if (hh7Var3.O3()) {
                            arrayList.set(i9, hh7Var3.k);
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
                q28.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final iq6 h(long j) {
        return (iq6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [a8d] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [uxc] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? a8dVar;
        if (cm3.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        dv6 dv6Var = this.d;
        Integer num = (Integer) dv6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            dv6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (cm3.y(j)) {
                long j2 = -j;
                if (xg2.S(this.currentAccount, j2)) {
                    a8dVar = new uxc();
                    int size = arrayList.size();
                    while (i < size) {
                        i = cz6.f(((TLRPC.Message) arrayList.get(i)).id, i, 1, a8dVar.id);
                    }
                    a8dVar.channel = getMessagesController().j1(j2);
                    getConnectionsManager().sendRequest(a8dVar, new bq6(this, (byte) 2));
                }
            }
            a8dVar = new a8d();
            int size2 = arrayList.size();
            while (i < size2) {
                i = cz6.f(((TLRPC.Message) arrayList.get(i)).id, i, 1, a8dVar.id);
            }
            getConnectionsManager().sendRequest(a8dVar, new bq6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new hv((Object) this, j, (byte) 19));
    }

    public final void l(iq6 iq6Var, int i) {
        getMessagesStorage().a.b(new bk4((Object) this, i, (Object) iq6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                an.h3(new wt3((byte) 24));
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
        iq6 iq6Var = (iq6) this.N.f(j);
        if (iq6Var != null) {
            iq6Var.f = i;
        }
        getMessagesStorage().a.b(new a12((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new aq6(this, (byte) 6));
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
            ((s63) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((xbf) ((gk3) this.Q).b).c();
                return;
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            lk4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                lk4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((s63) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((s63) a.i()).removeLocationUpdates(this.r);
                ((xbf) ((gk3) this.Q).b).d();
            } catch (Throwable th) {
                lk4.g(th, false);
            }
        }
        hq6 hq6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(hq6Var);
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
                iq6 iq6Var = (iq6) arrayList.get(i);
                if (iq6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(iq6Var.a);
                    l(iq6Var, 1);
                    an.h3(new eq6(this, iq6Var, (byte) 2));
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
