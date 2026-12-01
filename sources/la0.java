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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class la0 {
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
    public final void a(db0 db0Var, int i) {
        byte[] bArr;
        long j;
        h80 h80Var;
        String str;
        h80 h80Var2;
        int i2;
        ge1 b;
        String str2;
        Integer num;
        la0 la0Var;
        String str3;
        final la0 la0Var2 = this;
        final db0 db0Var2 = db0Var;
        byte[] bArr2 = db0Var2.b;
        xw9 xw9Var = (xw9) la0Var2.f;
        jac a = ((hj7) la0Var2.b).a(db0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b2 = 0;
            if (!((Boolean) xw9Var.f(new vlb(la0Var2) { // from class: ufc
                public final /* synthetic */ la0 b;

                {
                    this.b = la0Var2;
                }

                @Override // vlb
                public final Object j() {
                    Boolean bool;
                    byte b3 = b2;
                    db0 db0Var3 = db0Var2;
                    la0 la0Var3 = this.b;
                    switch (b3) {
                        case 0:
                            xw9 xw9Var2 = (xw9) la0Var3.c;
                            SQLiteDatabase a2 = xw9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b4 = xw9.b(a2, db0Var3);
                                if (b4 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = xw9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b4.toString()});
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
                            xw9 xw9Var3 = (xw9) la0Var3.c;
                            xw9Var3.getClass();
                            return (Iterable) xw9Var3.c(new wc8(xw9Var3, db0Var3, (byte) 29));
                    }
                }
            })).booleanValue()) {
                xw9Var.f(new bt0((Object) la0Var2, (Object) db0Var2, j2, (byte) 11));
                return;
            }
            final byte b3 = 1;
            Iterable iterable = (Iterable) xw9Var.f(new vlb(la0Var2) { // from class: ufc
                public final /* synthetic */ la0 b;

                {
                    this.b = la0Var2;
                }

                @Override // vlb
                public final Object j() {
                    Boolean bool;
                    byte b32 = b3;
                    db0 db0Var3 = db0Var2;
                    la0 la0Var3 = this.b;
                    switch (b32) {
                        case 0:
                            xw9 xw9Var2 = (xw9) la0Var3.c;
                            SQLiteDatabase a2 = xw9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b4 = xw9.b(a2, db0Var3);
                                if (b4 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = xw9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b4.toString()});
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
                            xw9 xw9Var3 = (xw9) la0Var3.c;
                            xw9Var3.getClass();
                            return (Iterable) xw9Var3.c(new wc8(xw9Var3, db0Var3, (byte) 29));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                nye.a(db0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                h80Var2 = new h80(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((qa0) it.next()).c);
                }
                if (bArr2 != null) {
                    xw9 xw9Var2 = (xw9) la0Var2.i;
                    Objects.requireNonNull(xw9Var2);
                    kk2 kk2Var = (kk2) xw9Var.f(new tfc(xw9Var2, b2));
                    aa0 aa0Var = new aa0();
                    aa0Var.h = new HashMap();
                    aa0Var.f = Long.valueOf(((rk2) la0Var2.g).e());
                    aa0Var.g = Long.valueOf(((rk2) la0Var2.h).e());
                    aa0Var.a = "GDT_CLIENT_METRICS";
                    v44 v44Var = new v44("proto");
                    kk2Var.getClass();
                    k19 k19Var = d19.a;
                    k19Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        k19Var.b(kk2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    aa0Var.e = new r44(v44Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((he1) a).a(aa0Var.b()));
                }
                he1 he1Var = (he1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ba0 ba0Var = (ba0) obj;
                    String str4 = ba0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(ba0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ba0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    ba0 ba0Var2 = (ba0) ((List) entry.getValue()).get(0);
                    h39 h39Var = h39.a;
                    long e = he1Var.f.e();
                    long e2 = he1Var.e.e();
                    j80 j80Var = new j80(new g80(Integer.valueOf(ba0Var2.b("sdk-version")), ba0Var2.a("model"), ba0Var2.a("hardware"), ba0Var2.a("device"), ba0Var2.a("product"), ba0Var2.a("os-uild"), ba0Var2.a("manufacturer"), ba0Var2.a("fingerprint"), ba0Var2.a("locale"), ba0Var2.a("country"), ba0Var2.a("mcc_mnc"), ba0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ba0 ba0Var3 : (List) entry.getValue()) {
                        r44 r44Var = ba0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = ba0Var3.j;
                        v44 v44Var2 = r44Var.a;
                        byte[] bArr5 = r44Var.b;
                        long j3 = j2;
                        if (v44Var2.equals(new v44("proto"))) {
                            la0Var = new la0();
                            la0Var.f = bArr5;
                        } else if (v44Var2.equals(new v44("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            la0 la0Var3 = new la0();
                            la0Var3.g = str5;
                            la0Var = la0Var3;
                        } else {
                            String c = nye.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + v44Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        la0Var.a = Long.valueOf(ba0Var3.d);
                        la0Var.b = Long.valueOf(ba0Var3.e);
                        String str6 = (String) ba0Var3.f.get("tz-offset");
                        la0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        la0Var.h = new pa0((so7) so7.a.get(ba0Var3.b("net-type")), (ro7) ro7.a.get(ba0Var3.b("mobile-subtype")));
                        Integer num2 = ba0Var3.b;
                        if (num2 != null) {
                            la0Var.d = num2;
                        }
                        Integer num3 = ba0Var3.g;
                        if (num3 != null) {
                            fa0 fa0Var = new fa0(new ea0(num3));
                            dr2 dr2Var = dr2.a;
                            la0Var.e = new k80(fa0Var);
                        }
                        byte[] bArr6 = ba0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) la0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) la0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) la0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                rmb.g("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new ma0(((Long) la0Var.a).longValue(), (Integer) la0Var.d, (k80) la0Var.e, ((Long) la0Var.b).longValue(), (byte[]) la0Var.f, (String) la0Var.g, ((Long) la0Var.c).longValue(), (pa0) la0Var.h, (da0) la0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        la0Var.i = new da0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) la0Var.a) != null) {
                        }
                        if (((Long) la0Var.b) == null) {
                        }
                        if (((Long) la0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new na0(e, e2, j80Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                i80 i80Var = new i80(arrayList3);
                URL url = he1Var.d;
                if (bArr != null) {
                    try {
                        c61 a2 = c61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = he1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        h80Var = new h80(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    u07 u07Var = new u07(url, i80Var, str, false, (byte) 16);
                    fe1 fe1Var = new fe1((Object) he1Var, (byte) 0);
                    u07 u07Var2 = u07Var;
                    int i4 = 5;
                    do {
                        b = fe1Var.b(u07Var2);
                        URL url2 = (URL) b.c;
                        if (url2 != null) {
                            nye.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            u07Var2 = new u07(url2, (i80) u07Var2.c, (String) u07Var2.d, false, (byte) 16);
                        } else {
                            u07Var2 = null;
                        }
                        if (u07Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = b.a;
                    if (i5 == 200) {
                        h80Var2 = new h80(1, b.b);
                    } else {
                        h80Var = (i5 >= 500 || i5 == 404) ? new h80(2, -1L) : i5 == 400 ? new h80(4, -1L) : new h80(3, -1L);
                        h80Var2 = h80Var;
                    }
                } catch (IOException e3) {
                    nye.b("CctTransportBackend", "Could not make request to the backend", e3);
                    i2 = 2;
                    h80Var2 = new h80(2, -1L);
                }
            }
            i2 = 2;
            int i6 = h80Var2.a;
            if (i6 == i2) {
                xw9Var.f(new xn1((Object) this, (Object) iterable, (Object) db0Var, j, (byte) 10));
                ((un3) this.d).F(db0Var, i + 1, true);
                return;
            }
            la0Var2 = this;
            db0Var2 = db0Var;
            j2 = j;
            xw9Var.f(new u1a(la0Var2, iterable, (byte) 20));
            if (i6 == 1) {
                j2 = Math.max(j2, h80Var2.b);
                if (bArr != null) {
                    xw9Var.f(new lyb(la0Var2, (byte) 5));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((qa0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                xw9Var.f(new u1a(la0Var2, hashMap2, (byte) 21));
            }
            bArr2 = bArr;
        }
    }
}
