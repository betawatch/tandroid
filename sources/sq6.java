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
import org.telegram.tlgen.TLMethod_channels_readMessageContents;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_readMessageContents;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sq6 extends li0 implements f38, yv5, zv5 {
    public static volatile sq6[] S = new sq6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final mv6 K;
    public long L;
    public final ArrayList M;
    public final mv6 N;
    public Boolean O;
    public boolean P;
    public final cw5 Q;
    public final bw5 R;
    public final mv6 a;
    public final ArrayList b;
    public final mv6 c;
    public final mv6 d;
    public final LocationManager e;
    public final qq6 f;
    public final qq6 h;
    public final qq6 n;
    public final oo4 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public sq6(int i) {
        super(i);
        this.a = new mv6();
        this.b = new ArrayList();
        this.c = new mv6();
        this.d = new mv6();
        byte b = 0;
        this.f = new qq6(this, b);
        this.h = new qq6(this, b);
        this.n = new qq6(this, b);
        this.r = new oo4((Object) this, (byte) 14);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new mv6();
        this.M = new ArrayList();
        this.N = new mv6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((b73) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        bw5 onCreateLocationRequest = ((b73) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        oc5 oc5Var = (oc5) onCreateLocationRequest;
        oc5Var.c();
        oc5Var.b();
        oc5Var.a();
        cn.g3(new jq6(this, (byte) 4));
        getMessagesStorage().a.b(new jq6(this, (byte) 0));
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

    public static void d(Location location, int i, fq6 fq6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(fq6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(fq6Var);
        }
        if (location == null) {
            fq6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = xo6.D0().y;
        } catch (Exception unused) {
            locale = xo6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        pv3 pv3Var = Utilities.e;
        pq6 pq6Var = new pq6(locale2, location, i, locale3, fq6Var);
        pv3Var.c(pq6Var, 300L);
        U.put(fq6Var, pq6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static sq6 f(int i) {
        sq6 sq6Var;
        sq6 sq6Var2 = S[i];
        if (sq6Var2 != null) {
            return sq6Var2;
        }
        synchronized (sq6.class) {
            sq6Var = S[i];
            if (sq6Var == null) {
                sq6[] sq6VarArr = S;
                sq6 sq6Var3 = new sq6(i);
                sq6VarArr[i] = sq6Var3;
                sq6Var = sq6Var3;
            }
        }
        return sq6Var;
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
            if (hkf.d("android.permission.ACCESS_COARSE_LOCATION") || hkf.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            tk4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new o48(a.b).b(6, "live_location_paused");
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
                rq6 rq6Var = (rq6) arrayList.get(i5);
                TLRPC.Message message = rq6Var.h.k;
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && (geoPoint = messageMedia.geo) != null && rq6Var.g == rq6Var.f) {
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
                        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                        tLMethod_messages_editMessage.peer = getMessagesController().m1(rq6Var.a);
                        tLMethod_messages_editMessage.id = rq6Var.b;
                        TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                        tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                        tL_inputMediaGeoLive.stopped = false;
                        tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                        tLMethod_messages_editMessage.media.geo_point.lat = cn.c0(this.s.getLatitude());
                        tLMethod_messages_editMessage.media.geo_point._long = cn.c0(this.s.getLongitude());
                        tLMethod_messages_editMessage.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                        TLRPC.InputMedia inputMedia = tLMethod_messages_editMessage.media;
                        inputGeoPoint = inputMedia.geo_point;
                        if (inputGeoPoint.accuracy_radius != 0) {
                            inputGeoPoint.flags |= 1;
                        }
                        i = rq6Var.g;
                        i2 = rq6Var.f;
                        if (i != i2) {
                            inputMedia.proximity_notification_radius = i2;
                            inputMedia.flags |= 8;
                        }
                        inputMedia.heading = e(this.s);
                        tLMethod_messages_editMessage.media.flags |= 4;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new ww0((Object) this, (Object) rq6Var, (Object) r3, (Object) tLMethod_messages_editMessage, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                TLMethod_messages_editMessage tLMethod_messages_editMessage2 = new TLMethod_messages_editMessage();
                tLMethod_messages_editMessage2.peer = getMessagesController().m1(rq6Var.a);
                tLMethod_messages_editMessage2.id = rq6Var.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive2 = new TLRPC.TL_inputMediaGeoLive();
                tLMethod_messages_editMessage2.media = tL_inputMediaGeoLive2;
                tL_inputMediaGeoLive2.stopped = false;
                tL_inputMediaGeoLive2.geo_point = new TLRPC.TL_inputGeoPoint();
                tLMethod_messages_editMessage2.media.geo_point.lat = cn.c0(this.s.getLatitude());
                tLMethod_messages_editMessage2.media.geo_point._long = cn.c0(this.s.getLongitude());
                tLMethod_messages_editMessage2.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                TLRPC.InputMedia inputMedia2 = tLMethod_messages_editMessage2.media;
                inputGeoPoint = inputMedia2.geo_point;
                if (inputGeoPoint.accuracy_radius != 0) {
                }
                i = rq6Var.g;
                i2 = rq6Var.f;
                if (i != i2) {
                }
                inputMedia2.heading = e(this.s);
                tLMethod_messages_editMessage2.media.flags |= 4;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(tLMethod_messages_editMessage2, new ww0((Object) this, (Object) rq6Var, (Object) iArr, (Object) tLMethod_messages_editMessage2, (byte) 7));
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = j38.O4;
        mv6 mv6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) mv6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                fi7 fi7Var = (fi7) arrayList3.get(i4);
                if (fi7Var.O3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(fi7Var.k);
                            break;
                        } else {
                            if (fi7.F1(((TLRPC.Message) arrayList2.get(i5)).from_id) == fi7Var.d1()) {
                                arrayList2.set(i5, fi7Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    TLRPC.Message message = fi7Var.k;
                    if (message.action instanceof TLRPC.TL_messageActionGeoProximityReached) {
                        long E0 = fi7.E0(message);
                        if (km3.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                j38.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == j38.v) {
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
                rq6 rq6Var = (rq6) arrayList4.get(i6);
                fi7 fi7Var2 = rq6Var.h;
                if (longValue2 == (fi7Var2 != null ? fi7.w0(fi7Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(rq6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(rq6Var.a));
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
        if (i == j38.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) mv6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                fi7 fi7Var3 = (fi7) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (fi7.F1(((TLRPC.Message) arrayList.get(i9)).from_id) == fi7Var3.d1()) {
                        if (fi7Var3.O3()) {
                            arrayList.set(i9, fi7Var3.k);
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
                j38.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final rq6 h(long j) {
        return (rq6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [org.telegram.tlgen.TLMethod_messages_readMessageContents] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [org.telegram.tlgen.TLMethod_channels_readMessageContents] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? tLMethod_messages_readMessageContents;
        if (km3.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        mv6 mv6Var = this.d;
        Integer num = (Integer) mv6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            mv6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (km3.y(j)) {
                long j2 = -j;
                if (hh2.S(this.currentAccount, j2)) {
                    tLMethod_messages_readMessageContents = new TLMethod_channels_readMessageContents();
                    int size = arrayList.size();
                    while (i < size) {
                        i = yz6.e(((TLRPC.Message) arrayList.get(i)).id, i, 1, tLMethod_messages_readMessageContents.id);
                    }
                    tLMethod_messages_readMessageContents.channel = getMessagesController().i1(j2);
                    getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new kq6(this, (byte) 2));
                }
            }
            tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
            int size2 = arrayList.size();
            while (i < size2) {
                i = yz6.e(((TLRPC.Message) arrayList.get(i)).id, i, 1, tLMethod_messages_readMessageContents.id);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new kq6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new jv((Object) this, j, (byte) 20));
    }

    public final void l(rq6 rq6Var, int i) {
        getMessagesStorage().a.b(new jk4((Object) this, i, (Object) rq6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                cn.g3(new xs3((byte) 25));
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
        rq6 rq6Var = (rq6) this.N.f(j);
        if (rq6Var != null) {
            rq6Var.f = i;
        }
        getMessagesStorage().a.b(new i12((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new jq6(this, (byte) 6));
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
            ((b73) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((nc5) this.Q).a.c();
                return;
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            tk4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                tk4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((b73) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((b73) a.i()).removeLocationUpdates(this.r);
                ((nc5) this.Q).a.d();
            } catch (Throwable th) {
                tk4.g(th, false);
            }
        }
        qq6 qq6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(qq6Var);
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
                rq6 rq6Var = (rq6) arrayList.get(i);
                if (rq6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(rq6Var.a);
                    l(rq6Var, 1);
                    cn.g3(new nq6(this, rq6Var, (byte) 2));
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
