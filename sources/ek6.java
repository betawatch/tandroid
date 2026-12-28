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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ek6 extends ph0 implements uv7, aq5, bq5 {
    public static volatile ek6[] S = new ek6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final xo6 K;
    public long L;
    public final ArrayList M;
    public final xo6 N;
    public Boolean O;
    public boolean P;
    public final eq5 Q;
    public final dq5 R;
    public final xo6 a;
    public final ArrayList b;
    public final xo6 c;
    public final xo6 d;
    public final LocationManager e;
    public final ck6 f;
    public final ck6 h;
    public final ck6 n;
    public final yd3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public ek6(int i) {
        super(i);
        this.a = new xo6();
        this.b = new ArrayList();
        this.c = new xo6();
        this.d = new xo6();
        byte b = 0;
        this.f = new ck6(this, b);
        this.h = new ck6(this, b);
        this.n = new ck6(this, b);
        this.r = new yd3((Object) this, (byte) 24);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new xo6();
        this.M = new ArrayList();
        this.N = new xo6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((bl2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        dq5 onCreateLocationRequest = ((bl2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        f85 f85Var = (f85) onCreateLocationRequest;
        f85Var.c();
        f85Var.b();
        f85Var.a();
        nm.h3(new vj6(this, (byte) 4));
        getMessagesStorage().a.b(new vj6(this, (byte) 0));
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

    public static void d(Location location, int i, rj6 rj6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(rj6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(rj6Var);
        }
        if (location == null) {
            rj6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = ki6.D0().y;
        } catch (Exception unused) {
            locale = ki6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        is3 is3Var = Utilities.e;
        bk6 bk6Var = new bk6(locale2, location, i, locale3, rj6Var);
        is3Var.c(bk6Var, 300L);
        U.put(rj6Var, bk6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static ek6 f(int i) {
        ek6 ek6Var;
        ek6 ek6Var2 = S[i];
        if (ek6Var2 != null) {
            return ek6Var2;
        }
        synchronized (ek6.class) {
            ek6Var = S[i];
            if (ek6Var == null) {
                ek6[] ek6VarArr = S;
                ek6 ek6Var3 = new ek6(i);
                ek6VarArr[i] = ek6Var3;
                ek6Var = ek6Var3;
            }
        }
        return ek6Var;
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
            if (nuh.d("android.permission.ACCESS_COARSE_LOCATION") || nuh.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new dx7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, (Class<?>) LocationSharingService.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        float[] fArr;
        f4c f4cVar;
        int i;
        int i2;
        int i3;
        t0c t0cVar;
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
            float[] fArr2 = new float[1];
            int i5 = 0;
            while (i5 < arrayList.size()) {
                dk6 dk6Var = (dk6) arrayList.get(i5);
                TLRPC.Message message = dk6Var.h.k;
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && (t0cVar = messageMedia.geo) != null && dk6Var.g == dk6Var.f) {
                    int i6 = message.edit_date;
                    if (i6 == 0) {
                        i6 = message.date;
                    }
                    if (Math.abs(currentTime - i6) < 10) {
                        fArr = fArr2;
                        Location.distanceBetween(t0cVar.lat, t0cVar._long, this.s.getLatitude(), this.s.getLongitude(), fArr);
                        if (fArr[0] < 1.0f) {
                            i3 = i5;
                            i5 = i3 + 1;
                            fArr2 = fArr;
                        }
                        cxd cxdVar = new cxd();
                        cxdVar.peer = getMessagesController().n1(dk6Var.a);
                        cxdVar.id = dk6Var.b;
                        TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                        cxdVar.media = tL_inputMediaGeoLive;
                        tL_inputMediaGeoLive.stopped = false;
                        tL_inputMediaGeoLive.geo_point = new g4c(b);
                        cxdVar.media.geo_point.lat = nm.c0(this.s.getLatitude());
                        cxdVar.media.geo_point._long = nm.c0(this.s.getLongitude());
                        cxdVar.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                        TLRPC.InputMedia inputMedia = cxdVar.media;
                        f4cVar = inputMedia.geo_point;
                        if (f4cVar.accuracy_radius != 0) {
                            f4cVar.flags |= 1;
                        }
                        i = dk6Var.g;
                        i2 = dk6Var.f;
                        if (i != i2) {
                            inputMedia.proximity_notification_radius = i2;
                            inputMedia.flags |= 8;
                        }
                        inputMedia.heading = e(this.s);
                        cxdVar.media.flags |= 4;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(cxdVar, new rv0((Object) this, (Object) dk6Var, (Object) r3, (Object) cxdVar, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                cxd cxdVar2 = new cxd();
                cxdVar2.peer = getMessagesController().n1(dk6Var.a);
                cxdVar2.id = dk6Var.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive2 = new TLRPC.TL_inputMediaGeoLive();
                cxdVar2.media = tL_inputMediaGeoLive2;
                tL_inputMediaGeoLive2.stopped = false;
                tL_inputMediaGeoLive2.geo_point = new g4c(b);
                cxdVar2.media.geo_point.lat = nm.c0(this.s.getLatitude());
                cxdVar2.media.geo_point._long = nm.c0(this.s.getLongitude());
                cxdVar2.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                TLRPC.InputMedia inputMedia2 = cxdVar2.media;
                f4cVar = inputMedia2.geo_point;
                if (f4cVar.accuracy_radius != 0) {
                }
                i = dk6Var.g;
                i2 = dk6Var.f;
                if (i != i2) {
                }
                inputMedia2.heading = e(this.s);
                cxdVar2.media.flags |= 4;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(cxdVar2, new rv0((Object) this, (Object) dk6Var, (Object) iArr, (Object) cxdVar2, (byte) 7));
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = yv7.O4;
        xo6 xo6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) xo6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                xa7 xa7Var = (xa7) arrayList3.get(i4);
                if (xa7Var.P3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(xa7Var.k);
                            break;
                        } else {
                            if (xa7.G1(((TLRPC.Message) arrayList2.get(i5)).from_id) == xa7Var.d1()) {
                                arrayList2.set(i5, xa7Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    TLRPC.Message message = xa7Var.k;
                    if (message.action instanceof lcc) {
                        long E0 = xa7.E0(message);
                        if (fj3.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                yv7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == yv7.v) {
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
                dk6 dk6Var = (dk6) arrayList4.get(i6);
                xa7 xa7Var2 = dk6Var.h;
                if (longValue2 == (xa7Var2 != null ? xa7.w0(xa7Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(dk6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(dk6Var.a));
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
        if (i == yv7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) xo6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                xa7 xa7Var3 = (xa7) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (xa7.G1(((TLRPC.Message) arrayList.get(i9)).from_id) == xa7Var3.d1()) {
                        if (xa7Var3.P3()) {
                            arrayList.set(i9, xa7Var3.k);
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
                yv7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final dk6 h(long j) {
        return (dk6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [i1e] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [frd] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? i1eVar;
        if (fj3.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        xo6 xo6Var = this.d;
        Integer num = (Integer) xo6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            xo6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (fj3.y(j)) {
                long j2 = -j;
                if (pe2.S(this.currentAccount, j2)) {
                    i1eVar = new frd();
                    int size = arrayList.size();
                    while (i < size) {
                        i = ss6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, i1eVar.id);
                    }
                    i1eVar.channel = getMessagesController().j1(j2);
                    getConnectionsManager().sendRequest(i1eVar, new wj6(this, (byte) 2));
                }
            }
            i1eVar = new i1e();
            int size2 = arrayList.size();
            while (i < size2) {
                i = ss6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, i1eVar.id);
            }
            getConnectionsManager().sendRequest(i1eVar, new wj6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new tu((Object) this, j, (byte) 19));
    }

    public final void l(dk6 dk6Var, int i) {
        getMessagesStorage().a.b(new kg4((Object) this, i, (Object) dk6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                nm.h3(new wq3((byte) 24));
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
        dk6 dk6Var = (dk6) this.N.f(j);
        if (dk6Var != null) {
            dk6Var.f = i;
        }
        getMessagesStorage().a.b(new gz1((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new vj6(this, (byte) 6));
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
            ((bl2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((w3g) ((bf3) this.Q).b).c();
                return;
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            tg4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                tg4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((bl2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((bl2) a.i()).removeLocationUpdates(this.r);
                ((w3g) ((bf3) this.Q).b).d();
            } catch (Throwable th) {
                tg4.g(th, false);
            }
        }
        ck6 ck6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(ck6Var);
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
                dk6 dk6Var = (dk6) arrayList.get(i);
                if (dk6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(dk6Var.a);
                    l(dk6Var, 1);
                    nm.h3(new zj6(this, dk6Var, (byte) 2));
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
