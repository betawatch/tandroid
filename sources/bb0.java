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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bb0 {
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
    public final void a(tb0 tb0Var, int i) {
        byte[] bArr;
        long j;
        x80 x80Var;
        String str;
        x80 x80Var2;
        int i2;
        se1 e;
        String str2;
        Integer num;
        bb0 bb0Var;
        String str3;
        final bb0 bb0Var2 = this;
        final tb0 tb0Var2 = tb0Var;
        byte[] bArr2 = tb0Var2.b;
        wu9 wu9Var = (wu9) bb0Var2.f;
        e8c a = ((zh7) bb0Var2.b).a(tb0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) wu9Var.f(new sjb(bb0Var2) { // from class: rdc
                public final /* synthetic */ bb0 b;

                {
                    this.b = bb0Var2;
                }

                @Override // sjb
                public final Object k() {
                    Boolean bool;
                    byte b2 = b;
                    tb0 tb0Var3 = tb0Var2;
                    bb0 bb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            wu9 wu9Var2 = (wu9) bb0Var3.c;
                            SQLiteDatabase a2 = wu9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = wu9.b(a2, tb0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = wu9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            wu9 wu9Var3 = (wu9) bb0Var3.c;
                            wu9Var3.getClass();
                            return (Iterable) wu9Var3.c(new va8(wu9Var3, tb0Var3, (byte) 29));
                    }
                }
            })).booleanValue()) {
                wu9Var.f(new qt0((Object) bb0Var2, (Object) tb0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) wu9Var.f(new sjb(bb0Var2) { // from class: rdc
                public final /* synthetic */ bb0 b;

                {
                    this.b = bb0Var2;
                }

                @Override // sjb
                public final Object k() {
                    Boolean bool;
                    byte b22 = b2;
                    tb0 tb0Var3 = tb0Var2;
                    bb0 bb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            wu9 wu9Var2 = (wu9) bb0Var3.c;
                            SQLiteDatabase a2 = wu9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = wu9.b(a2, tb0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = wu9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            wu9 wu9Var3 = (wu9) bb0Var3.c;
                            wu9Var3.getClass();
                            return (Iterable) wu9Var3.c(new va8(wu9Var3, tb0Var3, (byte) 29));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                zve.a(tb0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                x80Var2 = new x80(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((gb0) it.next()).c);
                }
                if (bArr2 != null) {
                    wu9 wu9Var2 = (wu9) bb0Var2.i;
                    Objects.requireNonNull(wu9Var2);
                    pk2 pk2Var = (pk2) wu9Var.f(new qdc(wu9Var2, b));
                    qa0 qa0Var = new qa0();
                    qa0Var.h = new HashMap();
                    qa0Var.f = Long.valueOf(((wk2) bb0Var2.g).e());
                    qa0Var.g = Long.valueOf(((wk2) bb0Var2.h).e());
                    qa0Var.a = "GDT_CLIENT_METRICS";
                    s44 s44Var = new s44("proto");
                    pk2Var.getClass();
                    gz8 gz8Var = zy8.a;
                    gz8Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        gz8Var.b(pk2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    qa0Var.e = new o44(s44Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((te1) a).a(qa0Var.b()));
                }
                te1 te1Var = (te1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ra0 ra0Var = (ra0) obj;
                    String str4 = ra0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(ra0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ra0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    ra0 ra0Var2 = (ra0) ((List) entry.getValue()).get(0);
                    e19 e19Var = e19.a;
                    long e2 = te1Var.f.e();
                    long e3 = te1Var.e.e();
                    z80 z80Var = new z80(new w80(Integer.valueOf(ra0Var2.b("sdk-version")), ra0Var2.a("model"), ra0Var2.a("hardware"), ra0Var2.a("device"), ra0Var2.a("product"), ra0Var2.a("os-uild"), ra0Var2.a("manufacturer"), ra0Var2.a("fingerprint"), ra0Var2.a("locale"), ra0Var2.a("country"), ra0Var2.a("mcc_mnc"), ra0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ra0 ra0Var3 : (List) entry.getValue()) {
                        o44 o44Var = ra0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = ra0Var3.j;
                        s44 s44Var2 = o44Var.a;
                        byte[] bArr5 = o44Var.b;
                        long j3 = j2;
                        if (s44Var2.equals(new s44("proto"))) {
                            bb0Var = new bb0();
                            bb0Var.f = bArr5;
                        } else if (s44Var2.equals(new s44("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            bb0 bb0Var3 = new bb0();
                            bb0Var3.g = str5;
                            bb0Var = bb0Var3;
                        } else {
                            String c = zve.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + s44Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        bb0Var.a = Long.valueOf(ra0Var3.d);
                        bb0Var.b = Long.valueOf(ra0Var3.e);
                        String str6 = (String) ra0Var3.f.get("tz-offset");
                        bb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        bb0Var.h = new fb0((ln7) ln7.a.get(ra0Var3.b("net-type")), (kn7) kn7.a.get(ra0Var3.b("mobile-subtype")));
                        Integer num2 = ra0Var3.b;
                        if (num2 != null) {
                            bb0Var.d = num2;
                        }
                        Integer num3 = ra0Var3.g;
                        if (num3 != null) {
                            va0 va0Var = new va0(new ua0(num3));
                            gr2 gr2Var = gr2.a;
                            bb0Var.e = new a90(va0Var);
                        }
                        byte[] bArr6 = ra0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) bb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) bb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) bb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                okb.g("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new cb0(((Long) bb0Var.a).longValue(), (Integer) bb0Var.d, (a90) bb0Var.e, ((Long) bb0Var.b).longValue(), (byte[]) bb0Var.f, (String) bb0Var.g, ((Long) bb0Var.c).longValue(), (fb0) bb0Var.h, (ta0) bb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        bb0Var.i = new ta0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) bb0Var.a) != null) {
                        }
                        if (((Long) bb0Var.b) == null) {
                        }
                        if (((Long) bb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new db0(e2, e3, z80Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                y80 y80Var = new y80(arrayList3);
                URL url = te1Var.d;
                if (bArr != null) {
                    try {
                        q61 a2 = q61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = te1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        x80Var = new x80(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    oz6 oz6Var = new oz6(url, y80Var, str, false, (byte) 16);
                    yc1 yc1Var = new yc1((Object) te1Var, (byte) 2);
                    int i4 = 5;
                    oz6 oz6Var2 = oz6Var;
                    do {
                        e = yc1Var.e(oz6Var2);
                        URL url2 = (URL) e.c;
                        if (url2 != null) {
                            zve.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            oz6Var2 = new oz6(url2, (y80) oz6Var2.c, (String) oz6Var2.d, false, (byte) 16);
                        } else {
                            oz6Var2 = null;
                        }
                        if (oz6Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = e.a;
                    if (i5 == 200) {
                        x80Var2 = new x80(1, e.b);
                    } else {
                        x80Var = (i5 >= 500 || i5 == 404) ? new x80(2, -1L) : i5 == 400 ? new x80(4, -1L) : new x80(3, -1L);
                        x80Var2 = x80Var;
                    }
                } catch (IOException e4) {
                    zve.b("CctTransportBackend", "Could not make request to the backend", e4);
                    i2 = 2;
                    x80Var2 = new x80(2, -1L);
                }
            }
            i2 = 2;
            int i6 = x80Var2.a;
            if (i6 == i2) {
                wu9Var.f(new jo1((Object) this, (Object) iterable, (Object) tb0Var, j, (byte) 9));
                ((wn3) this.d).E(tb0Var, i + 1, true);
                return;
            }
            bb0Var2 = this;
            tb0Var2 = tb0Var;
            j2 = j;
            wu9Var.f(new sz9(bb0Var2, iterable, (byte) 20));
            if (i6 == 1) {
                j2 = Math.max(j2, x80Var2.b);
                if (bArr != null) {
                    wu9Var.f(new lrb(bb0Var2, (byte) 8));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((gb0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                wu9Var.f(new sz9(bb0Var2, hashMap2, (byte) 21));
            }
            bArr2 = bArr;
        }
    }
}
