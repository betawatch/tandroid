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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        df1 c;
        String str2;
        Integer num;
        jb0 jb0Var;
        String str3;
        final jb0 jb0Var2 = this;
        final bc0 bc0Var2 = bc0Var;
        byte[] bArr2 = bc0Var2.b;
        a0a a0aVar = (a0a) jb0Var2.f;
        qdc a = ((yl7) jb0Var2.b).a(bc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) a0aVar.f(new fpb(jb0Var2) { // from class: ejc
                public final /* synthetic */ jb0 b;

                {
                    this.b = jb0Var2;
                }

                @Override // fpb
                public final Object l() {
                    Boolean bool;
                    byte b2 = b;
                    bc0 bc0Var3 = bc0Var2;
                    jb0 jb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            a0a a0aVar2 = (a0a) jb0Var3.c;
                            SQLiteDatabase a2 = a0aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = a0a.b(a2, bc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = a0aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            a0a a0aVar3 = (a0a) jb0Var3.c;
                            a0aVar3.getClass();
                            return (Iterable) a0aVar3.c(new gg8(a0aVar3, bc0Var3, (byte) 28));
                    }
                }
            })).booleanValue()) {
                a0aVar.f(new yt0((Object) jb0Var2, (Object) bc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) a0aVar.f(new fpb(jb0Var2) { // from class: ejc
                public final /* synthetic */ jb0 b;

                {
                    this.b = jb0Var2;
                }

                @Override // fpb
                public final Object l() {
                    Boolean bool;
                    byte b22 = b2;
                    bc0 bc0Var3 = bc0Var2;
                    jb0 jb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            a0a a0aVar2 = (a0a) jb0Var3.c;
                            SQLiteDatabase a2 = a0aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = a0a.b(a2, bc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = a0aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            a0a a0aVar3 = (a0a) jb0Var3.c;
                            a0aVar3.getClass();
                            return (Iterable) a0aVar3.c(new gg8(a0aVar3, bc0Var3, (byte) 28));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                e2f.a(bc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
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
                    a0a a0aVar2 = (a0a) jb0Var2.i;
                    Objects.requireNonNull(a0aVar2);
                    gl2 gl2Var = (gl2) a0aVar.f(new djc(a0aVar2, b));
                    ya0 ya0Var = new ya0();
                    ya0Var.h = new HashMap();
                    ya0Var.f = Long.valueOf(((nl2) jb0Var2.g).d());
                    ya0Var.g = Long.valueOf(((nl2) jb0Var2.h).d());
                    ya0Var.a = "GDT_CLIENT_METRICS";
                    z54 z54Var = new z54("proto");
                    gl2Var.getClass();
                    c59 c59Var = v49.a;
                    c59Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c59Var.b(gl2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    ya0Var.e = new v54(z54Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((ef1) a).a(ya0Var.b()));
                }
                ef1 ef1Var = (ef1) a;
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
                    y69 y69Var = y69.a;
                    long d = ef1Var.f.d();
                    long d2 = ef1Var.e.d();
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
                        v54 v54Var = za0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = za0Var3.j;
                        z54 z54Var2 = v54Var.a;
                        byte[] bArr5 = v54Var.b;
                        long j3 = j2;
                        if (z54Var2.equals(new z54("proto"))) {
                            jb0Var = new jb0();
                            jb0Var.f = bArr5;
                        } else if (z54Var2.equals(new z54("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            jb0 jb0Var3 = new jb0();
                            jb0Var3.g = str5;
                            jb0Var = jb0Var3;
                        } else {
                            String c2 = e2f.c("CctTransportBackend");
                            if (Log.isLoggable(c2, 5)) {
                                Log.w(c2, "Received event of unsupported encoding " + z54Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        jb0Var.a = Long.valueOf(za0Var3.d);
                        jb0Var.b = Long.valueOf(za0Var3.e);
                        String str6 = (String) za0Var3.f.get("tz-offset");
                        jb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        jb0Var.h = new nb0((hr7) hr7.a.get(za0Var3.b("net-type")), (gr7) gr7.a.get(za0Var3.b("mobile-subtype")));
                        Integer num2 = za0Var3.b;
                        if (num2 != null) {
                            jb0Var.d = num2;
                        }
                        Integer num3 = za0Var3.g;
                        if (num3 != null) {
                            db0 db0Var = new db0(new cb0(num3));
                            as2 as2Var = as2.a;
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
                                bqb.d("Missing required properties:".concat(str3));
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
                URL url = ef1Var.d;
                if (bArr != null) {
                    try {
                        z61 a2 = z61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = ef1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        f90Var = new f90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    j37 j37Var = new j37(url, g90Var, str, false, (byte) 16);
                    cf1 cf1Var = new cf1((Object) ef1Var, (byte) 0);
                    int i4 = 5;
                    j37 j37Var2 = j37Var;
                    do {
                        c = cf1Var.c(j37Var2);
                        URL url2 = (URL) c.c;
                        if (url2 != null) {
                            e2f.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            j37Var2 = new j37(url2, (g90) j37Var2.c, (String) j37Var2.d, false, (byte) 16);
                        } else {
                            j37Var2 = null;
                        }
                        if (j37Var2 == null) {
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
                    e2f.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    f90Var2 = new f90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = f90Var2.a;
            if (i6 == i2) {
                a0aVar.f(new kp1((Object) this, (Object) iterable, (Object) bc0Var, j, (byte) 10));
                ((xo3) this.d).E(bc0Var, i + 1, true);
                return;
            }
            jb0Var2 = this;
            bc0Var2 = bc0Var;
            j2 = j;
            a0aVar.f(new v7a(jb0Var2, iterable, (byte) 20));
            if (i6 == 1) {
                j2 = Math.max(j2, f90Var2.b);
                if (bArr != null) {
                    a0aVar.f(new j1c(jb0Var2, (byte) 6));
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
                a0aVar.f(new v7a(jb0Var2, hashMap2, (byte) 21));
            }
            bArr2 = bArr;
        }
    }
}
