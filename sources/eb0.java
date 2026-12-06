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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eb0 {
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
    public final void a(wb0 wb0Var, int i) {
        byte[] bArr;
        long j;
        a90 a90Var;
        String str;
        a90 a90Var2;
        int i2;
        xe1 p;
        String str2;
        Integer num;
        eb0 eb0Var;
        String str3;
        final eb0 eb0Var2 = this;
        final wb0 wb0Var2 = wb0Var;
        byte[] bArr2 = wb0Var2.b;
        fz9 fz9Var = (fz9) eb0Var2.f;
        wcc a = ((sk7) eb0Var2.b).a(wb0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) fz9Var.f(new job(eb0Var2) { // from class: lic
                public final /* synthetic */ eb0 b;

                {
                    this.b = eb0Var2;
                }

                @Override // job
                public final Object f() {
                    Boolean bool;
                    byte b2 = b;
                    wb0 wb0Var3 = wb0Var2;
                    eb0 eb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            fz9 fz9Var2 = (fz9) eb0Var3.c;
                            SQLiteDatabase a2 = fz9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = fz9.b(a2, wb0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = fz9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            fz9 fz9Var3 = (fz9) eb0Var3.c;
                            fz9Var3.getClass();
                            return (Iterable) fz9Var3.c(new bf8(fz9Var3, wb0Var3, (byte) 28));
                    }
                }
            })).booleanValue()) {
                fz9Var.f(new tt0((Object) eb0Var2, (Object) wb0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) fz9Var.f(new job(eb0Var2) { // from class: lic
                public final /* synthetic */ eb0 b;

                {
                    this.b = eb0Var2;
                }

                @Override // job
                public final Object f() {
                    Boolean bool;
                    byte b22 = b2;
                    wb0 wb0Var3 = wb0Var2;
                    eb0 eb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            fz9 fz9Var2 = (fz9) eb0Var3.c;
                            SQLiteDatabase a2 = fz9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = fz9.b(a2, wb0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = fz9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            fz9 fz9Var3 = (fz9) eb0Var3.c;
                            fz9Var3.getClass();
                            return (Iterable) fz9Var3.c(new bf8(fz9Var3, wb0Var3, (byte) 28));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                f1f.a(wb0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                a90Var2 = new a90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((jb0) it.next()).c);
                }
                if (bArr2 != null) {
                    fz9 fz9Var2 = (fz9) eb0Var2.i;
                    Objects.requireNonNull(fz9Var2);
                    cl2 cl2Var = (cl2) fz9Var.f(new kic(fz9Var2, b));
                    ta0 ta0Var = new ta0();
                    ta0Var.h = new HashMap();
                    ta0Var.f = Long.valueOf(((jl2) eb0Var2.g).d());
                    ta0Var.g = Long.valueOf(((jl2) eb0Var2.h).d());
                    ta0Var.a = "GDT_CLIENT_METRICS";
                    v54 v54Var = new v54("proto");
                    cl2Var.getClass();
                    r39 r39Var = k39.a;
                    r39Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        r39Var.b(cl2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    ta0Var.e = new r54(v54Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((ye1) a).a(ta0Var.b()));
                }
                ye1 ye1Var = (ye1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ua0 ua0Var = (ua0) obj;
                    String str4 = ua0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(ua0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ua0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    ua0 ua0Var2 = (ua0) ((List) entry.getValue()).get(0);
                    r59 r59Var = r59.a;
                    long d = ye1Var.f.d();
                    long d2 = ye1Var.e.d();
                    c90 c90Var = new c90(new z80(Integer.valueOf(ua0Var2.b("sdk-version")), ua0Var2.a("model"), ua0Var2.a("hardware"), ua0Var2.a("device"), ua0Var2.a("product"), ua0Var2.a("os-uild"), ua0Var2.a("manufacturer"), ua0Var2.a("fingerprint"), ua0Var2.a("locale"), ua0Var2.a("country"), ua0Var2.a("mcc_mnc"), ua0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ua0 ua0Var3 : (List) entry.getValue()) {
                        r54 r54Var = ua0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = ua0Var3.j;
                        v54 v54Var2 = r54Var.a;
                        byte[] bArr5 = r54Var.b;
                        long j3 = j2;
                        if (v54Var2.equals(new v54("proto"))) {
                            eb0Var = new eb0();
                            eb0Var.f = bArr5;
                        } else if (v54Var2.equals(new v54("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            eb0 eb0Var3 = new eb0();
                            eb0Var3.g = str5;
                            eb0Var = eb0Var3;
                        } else {
                            String c = f1f.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + v54Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        eb0Var.a = Long.valueOf(ua0Var3.d);
                        eb0Var.b = Long.valueOf(ua0Var3.e);
                        String str6 = (String) ua0Var3.f.get("tz-offset");
                        eb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        eb0Var.h = new ib0((zp7) zp7.a.get(ua0Var3.b("net-type")), (yp7) yp7.a.get(ua0Var3.b("mobile-subtype")));
                        Integer num2 = ua0Var3.b;
                        if (num2 != null) {
                            eb0Var.d = num2;
                        }
                        Integer num3 = ua0Var3.g;
                        if (num3 != null) {
                            ya0 ya0Var = new ya0(new xa0(num3));
                            vr2 vr2Var = vr2.a;
                            eb0Var.e = new d90(ya0Var);
                        }
                        byte[] bArr6 = ua0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) eb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) eb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) eb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                fpb.c("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new fb0(((Long) eb0Var.a).longValue(), (Integer) eb0Var.d, (d90) eb0Var.e, ((Long) eb0Var.b).longValue(), (byte[]) eb0Var.f, (String) eb0Var.g, ((Long) eb0Var.c).longValue(), (ib0) eb0Var.h, (wa0) eb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        eb0Var.i = new wa0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) eb0Var.a) != null) {
                        }
                        if (((Long) eb0Var.b) == null) {
                        }
                        if (((Long) eb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new gb0(d, d2, c90Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                b90 b90Var = new b90(arrayList3);
                URL url = ye1Var.d;
                if (bArr != null) {
                    try {
                        u61 a2 = u61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = ye1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        a90Var = new a90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    f27 f27Var = new f27(url, b90Var, str, false, (byte) 16);
                    wh0 wh0Var = new wh0(ye1Var, (byte) 29);
                    f27 f27Var2 = f27Var;
                    int i4 = 5;
                    do {
                        p = wh0Var.p(f27Var2);
                        URL url2 = (URL) p.c;
                        if (url2 != null) {
                            f1f.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            f27Var2 = new f27(url2, (b90) f27Var2.c, (String) f27Var2.d, false, (byte) 16);
                        } else {
                            f27Var2 = null;
                        }
                        if (f27Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = p.a;
                    if (i5 == 200) {
                        a90Var2 = new a90(1, p.b);
                    } else {
                        a90Var = (i5 >= 500 || i5 == 404) ? new a90(2, -1L) : i5 == 400 ? new a90(4, -1L) : new a90(3, -1L);
                        a90Var2 = a90Var;
                    }
                } catch (IOException e) {
                    f1f.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    a90Var2 = new a90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = a90Var2.a;
            if (i6 == i2) {
                fz9Var.f(new fp1((Object) this, (Object) iterable, (Object) wb0Var, j, (byte) 10));
                ((uo3) this.d).E(wb0Var, i + 1, true);
                return;
            }
            eb0Var2 = this;
            wb0Var2 = wb0Var;
            j2 = j;
            fz9Var.f(new b7a(eb0Var2, iterable, (byte) 20));
            if (i6 == 1) {
                j2 = Math.max(j2, a90Var2.b);
                if (bArr != null) {
                    fz9Var.f(new a1c(eb0Var2, (byte) 5));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((jb0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                fz9Var.f(new b7a(eb0Var2, hashMap2, (byte) 21));
            }
            bArr2 = bArr;
        }
    }
}
