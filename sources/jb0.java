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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jb0 {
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
    public final void a(bc0 bc0Var, int i) {
        byte[] bArr;
        long j;
        f90 f90Var;
        String str;
        f90 f90Var2;
        int i2;
        cf1 c;
        String str2;
        Integer num;
        jb0 jb0Var;
        String str3;
        final jb0 jb0Var2 = this;
        final bc0 bc0Var2 = bc0Var;
        byte[] bArr2 = bc0Var2.b;
        rz9 rz9Var = (rz9) jb0Var2.f;
        kdc a = ((ll7) jb0Var2.b).a(bc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) rz9Var.f(new bpb(jb0Var2) { // from class: uic
                public final /* synthetic */ jb0 b;

                {
                    this.b = jb0Var2;
                }

                @Override // bpb
                public final Object j() {
                    Boolean bool;
                    byte b2 = b;
                    bc0 bc0Var3 = bc0Var2;
                    jb0 jb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            rz9 rz9Var2 = (rz9) jb0Var3.c;
                            SQLiteDatabase a2 = rz9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = rz9.b(a2, bc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = rz9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            rz9 rz9Var3 = (rz9) jb0Var3.c;
                            rz9Var3.getClass();
                            return (Iterable) rz9Var3.c(new ld8(rz9Var3, bc0Var3, (byte) 29));
                    }
                }
            })).booleanValue()) {
                rz9Var.f(new yt0((Object) jb0Var2, (Object) bc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) rz9Var.f(new bpb(jb0Var2) { // from class: uic
                public final /* synthetic */ jb0 b;

                {
                    this.b = jb0Var2;
                }

                @Override // bpb
                public final Object j() {
                    Boolean bool;
                    byte b22 = b2;
                    bc0 bc0Var3 = bc0Var2;
                    jb0 jb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            rz9 rz9Var2 = (rz9) jb0Var3.c;
                            SQLiteDatabase a2 = rz9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = rz9.b(a2, bc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = rz9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            rz9 rz9Var3 = (rz9) jb0Var3.c;
                            rz9Var3.getClass();
                            return (Iterable) rz9Var3.c(new ld8(rz9Var3, bc0Var3, (byte) 29));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                v1f.a(bc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                f90Var2 = new f90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ob0) it.next()).c);
                }
                if (bArr2 != null) {
                    rz9 rz9Var2 = (rz9) jb0Var2.i;
                    Objects.requireNonNull(rz9Var2);
                    gl2 gl2Var = (gl2) rz9Var.f(new tic(rz9Var2, b));
                    ya0 ya0Var = new ya0();
                    ya0Var.h = new HashMap();
                    ya0Var.f = Long.valueOf(((nl2) jb0Var2.g).d());
                    ya0Var.g = Long.valueOf(((nl2) jb0Var2.h).d());
                    ya0Var.a = "GDT_CLIENT_METRICS";
                    x54 x54Var = new x54("proto");
                    gl2Var.getClass();
                    r49 r49Var = k49.a;
                    r49Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        r49Var.b(gl2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    ya0Var.e = new t54(x54Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((df1) a).a(ya0Var.b()));
                }
                df1 df1Var = (df1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    za0 za0Var = (za0) obj;
                    String str4 = za0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(za0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(za0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    za0 za0Var2 = (za0) ((List) entry.getValue()).get(0);
                    o69 o69Var = o69.a;
                    long d = df1Var.f.d();
                    long d2 = df1Var.e.d();
                    h90 h90Var = new h90(new e90(Integer.valueOf(za0Var2.b("sdk-version")), za0Var2.a("model"), za0Var2.a("hardware"), za0Var2.a("device"), za0Var2.a("product"), za0Var2.a("os-uild"), za0Var2.a("manufacturer"), za0Var2.a("fingerprint"), za0Var2.a("locale"), za0Var2.a("country"), za0Var2.a("mcc_mnc"), za0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (za0 za0Var3 : (List) entry.getValue()) {
                        t54 t54Var = za0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = za0Var3.j;
                        x54 x54Var2 = t54Var.a;
                        byte[] bArr5 = t54Var.b;
                        long j3 = j2;
                        if (x54Var2.equals(new x54("proto"))) {
                            jb0Var = new jb0();
                            jb0Var.f = bArr5;
                        } else if (x54Var2.equals(new x54("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            jb0 jb0Var3 = new jb0();
                            jb0Var3.g = str5;
                            jb0Var = jb0Var3;
                        } else {
                            String c2 = v1f.c("CctTransportBackend");
                            if (Log.isLoggable(c2, 5)) {
                                Log.w(c2, "Received event of unsupported encoding " + x54Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        jb0Var.a = Long.valueOf(za0Var3.d);
                        jb0Var.b = Long.valueOf(za0Var3.e);
                        String str6 = (String) za0Var3.f.get("tz-offset");
                        jb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        jb0Var.h = new nb0((uq7) uq7.a.get(za0Var3.b("net-type")), (tq7) tq7.a.get(za0Var3.b("mobile-subtype")));
                        Integer num2 = za0Var3.b;
                        if (num2 != null) {
                            jb0Var.d = num2;
                        }
                        Integer num3 = za0Var3.g;
                        if (num3 != null) {
                            db0 db0Var = new db0(new cb0(num3));
                            zr2 zr2Var = zr2.a;
                            jb0Var.e = new i90(db0Var);
                        }
                        byte[] bArr6 = za0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) jb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) jb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) jb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                xpb.d("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new kb0(((Long) jb0Var.a).longValue(), (Integer) jb0Var.d, (i90) jb0Var.e, ((Long) jb0Var.b).longValue(), (byte[]) jb0Var.f, (String) jb0Var.g, ((Long) jb0Var.c).longValue(), (nb0) jb0Var.h, (bb0) jb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        jb0Var.i = new bb0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) jb0Var.a) != null) {
                        }
                        if (((Long) jb0Var.b) == null) {
                        }
                        if (((Long) jb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new lb0(d, d2, h90Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                g90 g90Var = new g90(arrayList3);
                URL url = df1Var.d;
                if (bArr != null) {
                    try {
                        z61 a2 = z61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = df1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        f90Var = new f90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    x27 x27Var = new x27(url, g90Var, str, false, (byte) 16);
                    bf1 bf1Var = new bf1((Object) df1Var, (byte) 0);
                    int i4 = 5;
                    x27 x27Var2 = x27Var;
                    do {
                        c = bf1Var.c(x27Var2);
                        URL url2 = (URL) c.c;
                        if (url2 != null) {
                            v1f.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            x27Var2 = new x27(url2, (g90) x27Var2.c, (String) x27Var2.d, false, (byte) 16);
                        } else {
                            x27Var2 = null;
                        }
                        if (x27Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = c.a;
                    if (i5 == 200) {
                        f90Var2 = new f90(1, c.b);
                    } else {
                        f90Var = (i5 >= 500 || i5 == 404) ? new f90(2, -1L) : i5 == 400 ? new f90(4, -1L) : new f90(3, -1L);
                        f90Var2 = f90Var;
                    }
                } catch (IOException e) {
                    v1f.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    f90Var2 = new f90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = f90Var2.a;
            if (i6 == i2) {
                rz9Var.f(new hp1((Object) this, (Object) iterable, (Object) bc0Var, j, (byte) 10));
                ((wo3) this.d).E(bc0Var, i + 1, true);
                return;
            }
            jb0Var2 = this;
            bc0Var2 = bc0Var;
            j2 = j;
            rz9Var.f(new n4a(jb0Var2, iterable, (byte) 21));
            if (i6 == 1) {
                j2 = Math.max(j2, f90Var2.b);
                if (bArr != null) {
                    rz9Var.f(new cyb(jb0Var2, (byte) 7));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((ob0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                rz9Var.f(new n4a(jb0Var2, hashMap2, (byte) 22));
            }
            bArr2 = bArr;
        }
    }
}
