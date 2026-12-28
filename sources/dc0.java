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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dc0 {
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
    public final void a(vc0 vc0Var, int i) {
        byte[] bArr;
        long j;
        z90 z90Var;
        String str;
        z90 z90Var2;
        int i2;
        hf1 e;
        String str2;
        Integer num;
        dc0 dc0Var;
        String str3;
        final dc0 dc0Var2 = this;
        final vc0 vc0Var2 = vc0Var;
        byte[] bArr2 = vc0Var2.b;
        h0a h0aVar = (h0a) dc0Var2.f;
        l0f a = ((km7) dc0Var2.b).a(vc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) h0aVar.i(new xob(dc0Var2) { // from class: t5f
                public final /* synthetic */ dc0 b;

                {
                    this.b = dc0Var2;
                }

                @Override // xob
                public final Object h() {
                    Boolean bool;
                    byte b2 = b;
                    vc0 vc0Var3 = vc0Var2;
                    dc0 dc0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            h0a h0aVar2 = (h0a) dc0Var3.c;
                            SQLiteDatabase a2 = h0aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = h0a.b(a2, vc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = h0aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            h0a h0aVar3 = (h0a) dc0Var3.c;
                            h0aVar3.getClass();
                            return (Iterable) h0aVar3.d(new dx9(h0aVar3, vc0Var3, (byte) 3));
                    }
                }
            })).booleanValue()) {
                h0aVar.i(new hu0((Object) dc0Var2, (Object) vc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) h0aVar.i(new xob(dc0Var2) { // from class: t5f
                public final /* synthetic */ dc0 b;

                {
                    this.b = dc0Var2;
                }

                @Override // xob
                public final Object h() {
                    Boolean bool;
                    byte b22 = b2;
                    vc0 vc0Var3 = vc0Var2;
                    dc0 dc0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            h0a h0aVar2 = (h0a) dc0Var3.c;
                            SQLiteDatabase a2 = h0aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = h0a.b(a2, vc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = h0aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            h0a h0aVar3 = (h0a) dc0Var3.c;
                            h0aVar3.getClass();
                            return (Iterable) h0aVar3.d(new dx9(h0aVar3, vc0Var3, (byte) 3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                drh.a(vc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                z90Var2 = new z90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ic0) it.next()).c);
                }
                if (bArr2 != null) {
                    h0a h0aVar2 = (h0a) dc0Var2.i;
                    Objects.requireNonNull(h0aVar2);
                    al2 al2Var = (al2) h0aVar.i(new s5f(h0aVar2, b));
                    sb0 sb0Var = new sb0();
                    sb0Var.h = new HashMap();
                    sb0Var.f = Long.valueOf(((il2) dc0Var2.g).f());
                    sb0Var.g = Long.valueOf(((il2) dc0Var2.h).f());
                    sb0Var.a = "GDT_CLIENT_METRICS";
                    v64 v64Var = new v64("proto");
                    al2Var.getClass();
                    j59 j59Var = b59.a;
                    j59Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        j59Var.b(al2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    sb0Var.e = new o64(v64Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((if1) a).a(sb0Var.b()));
                }
                if1 if1Var = (if1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    tb0 tb0Var = (tb0) obj;
                    String str4 = tb0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(tb0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(tb0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    tb0 tb0Var2 = (tb0) ((List) entry.getValue()).get(0);
                    d79 d79Var = d79.a;
                    long f = if1Var.f.f();
                    long f2 = if1Var.e.f();
                    ba0 ba0Var = new ba0(new y90(Integer.valueOf(tb0Var2.b("sdk-version")), tb0Var2.a("model"), tb0Var2.a("hardware"), tb0Var2.a("device"), tb0Var2.a("product"), tb0Var2.a("os-uild"), tb0Var2.a("manufacturer"), tb0Var2.a("fingerprint"), tb0Var2.a("locale"), tb0Var2.a("country"), tb0Var2.a("mcc_mnc"), tb0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (tb0 tb0Var3 : (List) entry.getValue()) {
                        o64 o64Var = tb0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = tb0Var3.j;
                        v64 v64Var2 = o64Var.a;
                        byte[] bArr5 = o64Var.b;
                        long j3 = j2;
                        if (v64Var2.equals(new v64("proto"))) {
                            dc0Var = new dc0();
                            dc0Var.f = bArr5;
                        } else if (v64Var2.equals(new v64("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            dc0 dc0Var3 = new dc0();
                            dc0Var3.g = str5;
                            dc0Var = dc0Var3;
                        } else {
                            String c = drh.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + v64Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        dc0Var.a = Long.valueOf(tb0Var3.d);
                        dc0Var.b = Long.valueOf(tb0Var3.e);
                        String str6 = (String) tb0Var3.f.get("tz-offset");
                        dc0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        dc0Var.h = new hc0((bs7) bs7.a.get(tb0Var3.b("net-type")), (as7) as7.a.get(tb0Var3.b("mobile-subtype")));
                        Integer num2 = tb0Var3.b;
                        if (num2 != null) {
                            dc0Var.d = num2;
                        }
                        Integer num3 = tb0Var3.g;
                        if (num3 != null) {
                            xb0 xb0Var = new xb0(new wb0(num3));
                            wr2 wr2Var = wr2.a;
                            dc0Var.e = new ca0(xb0Var);
                        }
                        byte[] bArr6 = tb0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) dc0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) dc0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) dc0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                vce.b("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new ec0(((Long) dc0Var.a).longValue(), (Integer) dc0Var.d, (ca0) dc0Var.e, ((Long) dc0Var.b).longValue(), (byte[]) dc0Var.f, (String) dc0Var.g, ((Long) dc0Var.c).longValue(), (hc0) dc0Var.h, (vb0) dc0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        dc0Var.i = new vb0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) dc0Var.a) != null) {
                        }
                        if (((Long) dc0Var.b) == null) {
                        }
                        if (((Long) dc0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new fc0(f, f2, ba0Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                aa0 aa0Var = new aa0(arrayList3);
                URL url = if1Var.d;
                if (bArr != null) {
                    try {
                        j71 a2 = j71.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = if1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        z90Var = new z90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    w37 w37Var = new w37(url, aa0Var, str, false, (byte) 19);
                    ld1 ld1Var = new ld1((Object) if1Var, (byte) 2);
                    int i4 = 5;
                    w37 w37Var2 = w37Var;
                    do {
                        e = ld1Var.e(w37Var2);
                        URL url2 = (URL) e.c;
                        if (url2 != null) {
                            drh.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            w37Var2 = new w37(url2, (aa0) w37Var2.c, (String) w37Var2.d, false, (byte) 19);
                        } else {
                            w37Var2 = null;
                        }
                        if (w37Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = e.a;
                    if (i5 == 200) {
                        z90Var2 = new z90(1, e.b);
                    } else {
                        z90Var = (i5 >= 500 || i5 == 404) ? new z90(2, -1L) : i5 == 400 ? new z90(4, -1L) : new z90(3, -1L);
                        z90Var2 = z90Var;
                    }
                } catch (IOException e2) {
                    drh.b("CctTransportBackend", "Could not make request to the backend", e2);
                    i2 = 2;
                    z90Var2 = new z90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = z90Var2.a;
            if (i6 == i2) {
                h0aVar.i(new ip1((Object) this, (Object) iterable, (Object) vc0Var, j, (byte) 10));
                ((bl2) this.d).I(vc0Var, i + 1, true);
                return;
            }
            dc0Var2 = this;
            vc0Var2 = vc0Var;
            j2 = j;
            h0aVar.i(new dx9((Object) dc0Var2, (Object) iterable, (byte) 26));
            if (i6 == 1) {
                j2 = Math.max(j2, z90Var2.b);
                if (bArr != null) {
                    h0aVar.i(new uce((Object) dc0Var2, (byte) 16));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((ic0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                h0aVar.i(new dx9((Object) dc0Var2, (Object) hashMap2, (byte) 27));
            }
            bArr2 = bArr;
        }
    }
}
