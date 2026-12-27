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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lq6 extends ii0 implements a38, pv5, qv5 {
    public static volatile lq6[] S = new lq6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final fv6 K;
    public long L;
    public final ArrayList M;
    public final fv6 N;
    public Boolean O;
    public boolean P;
    public final tv5 Q;
    public final sv5 R;
    public final fv6 a;
    public final ArrayList b;
    public final fv6 c;
    public final fv6 d;
    public final LocationManager e;
    public final jq6 f;
    public final jq6 h;
    public final jq6 n;
    public final hk3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public lq6(int i) {
        super(i);
        this.a = new fv6();
        this.b = new ArrayList();
        this.c = new fv6();
        this.d = new fv6();
        byte b = 0;
        this.f = new jq6(this, b);
        this.h = new jq6(this, b);
        this.n = new jq6(this, b);
        this.r = new hk3((Object) this, (byte) 20);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new fv6();
        this.M = new ArrayList();
        this.N = new fv6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((t63) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        sv5 onCreateLocationRequest = ((t63) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        hc5 hc5Var = (hc5) onCreateLocationRequest;
        hc5Var.c();
        hc5Var.b();
        hc5Var.a();
        an.h3(new cq6(this, (byte) 4));
        getMessagesStorage().a.b(new cq6(this, (byte) 0));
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

    public static void d(Location location, int i, yp6 yp6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(yp6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(yp6Var);
        }
        if (location == null) {
            yp6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = qo6.D0().y;
        } catch (Exception unused) {
            locale = qo6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        jv3 jv3Var = Utilities.e;
        iq6 iq6Var = new iq6(locale2, location, i, locale3, yp6Var);
        jv3Var.c(iq6Var, 300L);
        U.put(yp6Var, iq6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static lq6 f(int i) {
        lq6 lq6Var;
        lq6 lq6Var2 = S[i];
        if (lq6Var2 != null) {
            return lq6Var2;
        }
        synchronized (lq6.class) {
            lq6Var = S[i];
            if (lq6Var == null) {
                lq6[] lq6VarArr = S;
                lq6 lq6Var3 = new lq6(i);
                lq6VarArr[i] = lq6Var3;
                lq6Var = lq6Var3;
            }
        }
        return lq6Var;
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
            if (o3h.d("android.permission.ACCESS_COARSE_LOCATION") || o3h.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            mk4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new j48(a.b).b(6, "live_location_paused");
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
                kq6 kq6Var = (kq6) arrayList.get(i5);
                TLRPC.Message message = kq6Var.h.k;
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && (geoPoint = messageMedia.geo) != null && kq6Var.g == kq6Var.f) {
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
                        a5d a5dVar = new a5d();
                        a5dVar.peer = getMessagesController().n1(kq6Var.a);
                        a5dVar.id = kq6Var.b;
                        TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                        a5dVar.media = tL_inputMediaGeoLive;
                        tL_inputMediaGeoLive.stopped = false;
                        tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                        a5dVar.media.geo_point.lat = an.c0(this.s.getLatitude());
                        a5dVar.media.geo_point._long = an.c0(this.s.getLongitude());
                        a5dVar.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                        TLRPC.InputMedia inputMedia = a5dVar.media;
                        inputGeoPoint = inputMedia.geo_point;
                        if (inputGeoPoint.accuracy_radius != 0) {
                            inputGeoPoint.flags |= 1;
                        }
                        i = kq6Var.g;
                        i2 = kq6Var.f;
                        if (i != i2) {
                            inputMedia.proximity_notification_radius = i2;
                            inputMedia.flags |= 8;
                        }
                        inputMedia.heading = e(this.s);
                        a5dVar.media.flags |= 4;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(a5dVar, new rw0((Object) this, (Object) kq6Var, (Object) r3, (Object) a5dVar, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                a5d a5dVar2 = new a5d();
                a5dVar2.peer = getMessagesController().n1(kq6Var.a);
                a5dVar2.id = kq6Var.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive2 = new TLRPC.TL_inputMediaGeoLive();
                a5dVar2.media = tL_inputMediaGeoLive2;
                tL_inputMediaGeoLive2.stopped = false;
                tL_inputMediaGeoLive2.geo_point = new TLRPC.TL_inputGeoPoint();
                a5dVar2.media.geo_point.lat = an.c0(this.s.getLatitude());
                a5dVar2.media.geo_point._long = an.c0(this.s.getLongitude());
                a5dVar2.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                TLRPC.InputMedia inputMedia2 = a5dVar2.media;
                inputGeoPoint = inputMedia2.geo_point;
                if (inputGeoPoint.accuracy_radius != 0) {
                }
                i = kq6Var.g;
                i2 = kq6Var.f;
                if (i != i2) {
                }
                inputMedia2.heading = e(this.s);
                a5dVar2.media.flags |= 4;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(a5dVar2, new rw0((Object) this, (Object) kq6Var, (Object) iArr, (Object) a5dVar2, (byte) 7));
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = e38.O4;
        fv6 fv6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) fv6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                vh7 vh7Var = (vh7) arrayList3.get(i4);
                if (vh7Var.O3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(vh7Var.k);
                            break;
                        } else {
                            if (vh7.F1(((TLRPC.Message) arrayList2.get(i5)).from_id) == vh7Var.d1()) {
                                arrayList2.set(i5, vh7Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    TLRPC.Message message = vh7Var.k;
                    if (message.action instanceof TLRPC.TL_messageActionGeoProximityReached) {
                        long E0 = vh7.E0(message);
                        if (dm3.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                e38.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == e38.v) {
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
                kq6 kq6Var = (kq6) arrayList4.get(i6);
                vh7 vh7Var2 = kq6Var.h;
                if (longValue2 == (vh7Var2 != null ? vh7.w0(vh7Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(kq6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(kq6Var.a));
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
        if (i == e38.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) fv6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                vh7 vh7Var3 = (vh7) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (vh7.F1(((TLRPC.Message) arrayList.get(i9)).from_id) == vh7Var3.d1()) {
                        if (vh7Var3.O3()) {
                            arrayList.set(i9, vh7Var3.k);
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
                e38.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final kq6 h(long j) {
        return (kq6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [k9d] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [czc] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? k9dVar;
        if (dm3.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        fv6 fv6Var = this.d;
        Integer num = (Integer) fv6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            fv6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (dm3.y(j)) {
                long j2 = -j;
                if (yg2.S(this.currentAccount, j2)) {
                    k9dVar = new czc();
                    int size = arrayList.size();
                    while (i < size) {
                        i = qz6.f(((TLRPC.Message) arrayList.get(i)).id, i, 1, k9dVar.id);
                    }
                    k9dVar.channel = getMessagesController().j1(j2);
                    getConnectionsManager().sendRequest(k9dVar, new dq6(this, (byte) 2));
                }
            }
            k9dVar = new k9d();
            int size2 = arrayList.size();
            while (i < size2) {
                i = qz6.f(((TLRPC.Message) arrayList.get(i)).id, i, 1, k9dVar.id);
            }
            getConnectionsManager().sendRequest(k9dVar, new dq6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new hv((Object) this, j, (byte) 19));
    }

    public final void l(kq6 kq6Var, int i) {
        getMessagesStorage().a.b(new ck4((Object) this, i, (Object) kq6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                an.h3(new xt3((byte) 24));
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
        kq6 kq6Var = (kq6) this.N.f(j);
        if (kq6Var != null) {
            kq6Var.f = i;
        }
        getMessagesStorage().a.b(new b12((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new cq6(this, (byte) 6));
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
            ((t63) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((mdf) ((hk3) this.Q).b).c();
                return;
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            mk4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                mk4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((t63) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((t63) a.i()).removeLocationUpdates(this.r);
                ((mdf) ((hk3) this.Q).b).d();
            } catch (Throwable th) {
                mk4.g(th, false);
            }
        }
        jq6 jq6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(jq6Var);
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
                kq6 kq6Var = (kq6) arrayList.get(i);
                if (kq6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(kq6Var.a);
                    l(kq6Var, 1);
                    an.h3(new gq6(this, kq6Var, (byte) 2));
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
