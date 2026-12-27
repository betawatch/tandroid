// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tc0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    /* JADX WARN: Removed duplicated region for block: B:101:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x031d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ld0 ld0Var, int i) {
        byte[] bArr;
        long j;
        pa0 pa0Var;
        String str;
        pa0 pa0Var2;
        int i2;
        qg1 d;
        String str2;
        Integer num;
        tc0 tc0Var;
        String str3;
        final tc0 tc0Var2 = this;
        final ld0 ld0Var2 = ld0Var;
        byte[] bArr2 = ld0Var2.b;
        w9a w9aVar = (w9a) tc0Var2.f;
        o9e a = ((nt7) tc0Var2.b).a(ld0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) w9aVar.i(new v0c(tc0Var2) { // from class: dfe
                public final /* synthetic */ tc0 b;

                {
                    this.b = tc0Var2;
                }

                @Override // v0c
                public final Object f() {
                    Boolean bool;
                    byte b2 = b;
                    ld0 ld0Var3 = ld0Var2;
                    tc0 tc0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            w9a w9aVar2 = (w9a) tc0Var3.c;
                            SQLiteDatabase a2 = w9aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = w9a.b(a2, ld0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = w9aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a2.endTransaction();
                            }
                        default:
                            w9a w9aVar3 = (w9a) tc0Var3.c;
                            w9aVar3.getClass();
                            return (Iterable) w9aVar3.d(new m6a(w9aVar3, ld0Var3, (byte) 3));
                    }
                }
            })).booleanValue()) {
                w9aVar.i(new hv0((Object) tc0Var2, (Object) ld0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) w9aVar.i(new v0c(tc0Var2) { // from class: dfe
                public final /* synthetic */ tc0 b;

                {
                    this.b = tc0Var2;
                }

                @Override // v0c
                public final Object f() {
                    Boolean bool;
                    byte b22 = b2;
                    ld0 ld0Var3 = ld0Var2;
                    tc0 tc0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            w9a w9aVar2 = (w9a) tc0Var3.c;
                            SQLiteDatabase a2 = w9aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = w9a.b(a2, ld0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = w9aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a2.endTransaction();
                            }
                        default:
                            w9a w9aVar3 = (w9a) tc0Var3.c;
                            w9aVar3.getClass();
                            return (Iterable) w9aVar3.d(new m6a(w9aVar3, ld0Var3, (byte) 3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                l0h.a(ld0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                pa0Var2 = new pa0(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((yc0) it.next()).c);
                }
                if (bArr2 != null) {
                    w9a w9aVar2 = (w9a) tc0Var2.i;
                    Objects.requireNonNull(w9aVar2);
                    qn2 qn2Var = (qn2) w9aVar.i(new cfe(w9aVar2, b));
                    ic0 ic0Var = new ic0();
                    ic0Var.h = new HashMap();
                    ic0Var.f = Long.valueOf(((xn2) tc0Var2.g).t());
                    ic0Var.g = Long.valueOf(((xn2) tc0Var2.h).t());
                    ic0Var.a = "GDT_CLIENT_METRICS";
                    la4 la4Var = new la4("proto");
                    qn2Var.getClass();
                    ge9 ge9Var = yd9.a;
                    ge9Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ge9Var.a(qn2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    ic0Var.e = new ea4(la4Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((rg1) a).a(ic0Var.b()));
                }
                rg1 rg1Var = (rg1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    jc0 jc0Var = (jc0) obj;
                    String str4 = jc0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(jc0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(jc0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    jc0 jc0Var2 = (jc0) ((List) entry.getValue()).get(0);
                    dg9 dg9Var = dg9.a;
                    long t = rg1Var.f.t();
                    long t2 = rg1Var.e.t();
                    ra0 ra0Var = new ra0(new oa0(Integer.valueOf(jc0Var2.b("sdk-version")), jc0Var2.a("model"), jc0Var2.a("hardware"), jc0Var2.a("device"), jc0Var2.a("product"), jc0Var2.a("os-uild"), jc0Var2.a("manufacturer"), jc0Var2.a("fingerprint"), jc0Var2.a("locale"), jc0Var2.a("country"), jc0Var2.a("mcc_mnc"), jc0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (jc0 jc0Var3 : (List) entry.getValue()) {
                        ea4 ea4Var = jc0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = jc0Var3.j;
                        la4 la4Var2 = ea4Var.a;
                        byte[] bArr5 = ea4Var.b;
                        long j3 = j2;
                        if (la4Var2.equals(new la4("proto"))) {
                            tc0Var = new tc0();
                            tc0Var.f = bArr5;
                        } else if (la4Var2.equals(new la4("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            tc0 tc0Var3 = new tc0();
                            tc0Var3.g = str5;
                            tc0Var = tc0Var3;
                        } else {
                            String c = l0h.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + la4Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        tc0Var.a = Long.valueOf(jc0Var3.d);
                        tc0Var.b = Long.valueOf(jc0Var3.e);
                        String str6 = (String) jc0Var3.f.get("tz-offset");
                        tc0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        tc0Var.h = new xc0((hz7) hz7.a.get(jc0Var3.b("net-type")), (gz7) gz7.a.get(jc0Var3.b("mobile-subtype")));
                        Integer num2 = jc0Var3.b;
                        if (num2 != null) {
                            tc0Var.d = num2;
                        }
                        Integer num3 = jc0Var3.g;
                        if (num3 != null) {
                            nc0 nc0Var = new nc0(new mc0(num3));
                            lu2 lu2Var = lu2.a;
                            tc0Var.e = new sa0(nc0Var);
                        }
                        byte[] bArr6 = jc0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) tc0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) tc0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) tc0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                dld.b("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new uc0(((Long) tc0Var.a).longValue(), (Integer) tc0Var.d, (sa0) tc0Var.e, ((Long) tc0Var.b).longValue(), (byte[]) tc0Var.f, (String) tc0Var.g, ((Long) tc0Var.c).longValue(), (xc0) tc0Var.h, (lc0) tc0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        tc0Var.i = new lc0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) tc0Var.a) != null) {
                        }
                        if (((Long) tc0Var.b) == null) {
                        }
                        if (((Long) tc0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new vc0(t, t2, ra0Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                qa0 qa0Var = new qa0(arrayList3);
                URL url = rg1Var.d;
                if (bArr != null) {
                    try {
                        n81 a2 = n81.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = rg1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        pa0Var = new pa0(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    ta7 ta7Var = new ta7(url, qa0Var, str, false, (byte) 18);
                    ue1 ue1Var = new ue1((Object) rg1Var, (byte) 2);
                    int i4 = 5;
                    ta7 ta7Var2 = ta7Var;
                    do {
                        d = ue1Var.d(ta7Var2);
                        URL url2 = (URL) d.c;
                        if (url2 != null) {
                            l0h.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            ta7Var2 = new ta7(url2, (qa0) ta7Var2.c, (String) ta7Var2.d, false, (byte) 18);
                        } else {
                            ta7Var2 = null;
                        }
                        if (ta7Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = d.a;
                    if (i5 == 200) {
                        pa0Var2 = new pa0(1, d.b);
                    } else {
                        pa0Var = (i5 >= 500 || i5 == 404) ? new pa0(2, -1L) : i5 == 400 ? new pa0(4, -1L) : new pa0(3, -1L);
                        pa0Var2 = pa0Var;
                    }
                } catch (IOException e) {
                    l0h.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    pa0Var2 = new pa0(2, -1L);
                }
            }
            i2 = 2;
            int i6 = pa0Var2.a;
            if (i6 == i2) {
                w9aVar.i(new pq1((Object) this, (Object) iterable, (Object) ld0Var, j, (byte) 10));
                ((t63) this.d).A(ld0Var, i + 1, true);
                return;
            }
            tc0Var2 = this;
            ld0Var2 = ld0Var;
            j2 = j;
            w9aVar.i(new m6a((Object) tc0Var2, (Object) iterable, (byte) 26));
            if (i6 == 1) {
                j2 = Math.max(j2, pa0Var2.b);
                if (bArr != null) {
                    w9aVar.i(new ryb((Object) tc0Var2, (byte) 18));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((yc0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                w9aVar.i(new m6a((Object) tc0Var2, (Object) hashMap2, (byte) 27));
            }
            bArr2 = bArr;
        }
    }
}
