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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kb0 {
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
    public final void a(cc0 cc0Var, int i) {
        byte[] bArr;
        long j;
        g90 g90Var;
        String str;
        g90 g90Var2;
        int i2;
        gf1 e;
        String str2;
        Integer num;
        kb0 kb0Var;
        String str3;
        final kb0 kb0Var2 = this;
        final cc0 cc0Var2 = cc0Var;
        byte[] bArr2 = cc0Var2.b;
        d1a d1aVar = (d1a) kb0Var2.f;
        ofc a = ((om7) kb0Var2.b).a(cc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) d1aVar.f(new zqb(kb0Var2) { // from class: ykc
                public final /* synthetic */ kb0 b;

                {
                    this.b = kb0Var2;
                }

                @Override // zqb
                public final Object m() {
                    Boolean bool;
                    byte b2 = b;
                    cc0 cc0Var3 = cc0Var2;
                    kb0 kb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            d1a d1aVar2 = (d1a) kb0Var3.c;
                            SQLiteDatabase a2 = d1aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = d1a.b(a2, cc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = d1aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            d1a d1aVar3 = (d1a) kb0Var3.c;
                            d1aVar3.getClass();
                            return (Iterable) d1aVar3.c(new a1a(d1aVar3, cc0Var3, (byte) 0));
                    }
                }
            })).booleanValue()) {
                d1aVar.f(new yt0((Object) kb0Var2, (Object) cc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) d1aVar.f(new zqb(kb0Var2) { // from class: ykc
                public final /* synthetic */ kb0 b;

                {
                    this.b = kb0Var2;
                }

                @Override // zqb
                public final Object m() {
                    Boolean bool;
                    byte b22 = b2;
                    cc0 cc0Var3 = cc0Var2;
                    kb0 kb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            d1a d1aVar2 = (d1a) kb0Var3.c;
                            SQLiteDatabase a2 = d1aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = d1a.b(a2, cc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = d1aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            d1a d1aVar3 = (d1a) kb0Var3.c;
                            d1aVar3.getClass();
                            return (Iterable) d1aVar3.c(new a1a(d1aVar3, cc0Var3, (byte) 0));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                d4f.a(cc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                g90Var2 = new g90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((pb0) it.next()).c);
                }
                if (bArr2 != null) {
                    d1a d1aVar2 = (d1a) kb0Var2.i;
                    Objects.requireNonNull(d1aVar2);
                    sl2 sl2Var = (sl2) d1aVar.f(new xkc(d1aVar2, b));
                    za0 za0Var = new za0();
                    za0Var.h = new HashMap();
                    za0Var.f = Long.valueOf(((zl2) kb0Var2.g).c());
                    za0Var.g = Long.valueOf(((zl2) kb0Var2.h).c());
                    za0Var.a = "GDT_CLIENT_METRICS";
                    o64 o64Var = new o64("proto");
                    sl2Var.getClass();
                    z59 z59Var = s59.a;
                    z59Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        z59Var.b(sl2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    za0Var.e = new k64(o64Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((hf1) a).a(za0Var.b()));
                }
                hf1 hf1Var = (hf1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ab0 ab0Var = (ab0) obj;
                    String str4 = ab0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(ab0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ab0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    ab0 ab0Var2 = (ab0) ((List) entry.getValue()).get(0);
                    v79 v79Var = v79.a;
                    long c = hf1Var.f.c();
                    long c2 = hf1Var.e.c();
                    i90 i90Var = new i90(new f90(Integer.valueOf(ab0Var2.b("sdk-version")), ab0Var2.a("model"), ab0Var2.a("hardware"), ab0Var2.a("device"), ab0Var2.a("product"), ab0Var2.a("os-uild"), ab0Var2.a("manufacturer"), ab0Var2.a("fingerprint"), ab0Var2.a("locale"), ab0Var2.a("country"), ab0Var2.a("mcc_mnc"), ab0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ab0 ab0Var3 : (List) entry.getValue()) {
                        k64 k64Var = ab0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = ab0Var3.j;
                        o64 o64Var2 = k64Var.a;
                        byte[] bArr5 = k64Var.b;
                        long j3 = j2;
                        if (o64Var2.equals(new o64("proto"))) {
                            kb0Var = new kb0();
                            kb0Var.f = bArr5;
                        } else if (o64Var2.equals(new o64("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            kb0 kb0Var3 = new kb0();
                            kb0Var3.g = str5;
                            kb0Var = kb0Var3;
                        } else {
                            String c3 = d4f.c("CctTransportBackend");
                            if (Log.isLoggable(c3, 5)) {
                                Log.w(c3, "Received event of unsupported encoding " + o64Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        kb0Var.a = Long.valueOf(ab0Var3.d);
                        kb0Var.b = Long.valueOf(ab0Var3.e);
                        String str6 = (String) ab0Var3.f.get("tz-offset");
                        kb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        kb0Var.h = new ob0((wr7) wr7.a.get(ab0Var3.b("net-type")), (vr7) vr7.a.get(ab0Var3.b("mobile-subtype")));
                        Integer num2 = ab0Var3.b;
                        if (num2 != null) {
                            kb0Var.d = num2;
                        }
                        Integer num3 = ab0Var3.g;
                        if (num3 != null) {
                            eb0 eb0Var = new eb0(new db0(num3));
                            ls2 ls2Var = ls2.a;
                            kb0Var.e = new j90(eb0Var);
                        }
                        byte[] bArr6 = ab0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) kb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) kb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) kb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                vrb.b("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new lb0(((Long) kb0Var.a).longValue(), (Integer) kb0Var.d, (j90) kb0Var.e, ((Long) kb0Var.b).longValue(), (byte[]) kb0Var.f, (String) kb0Var.g, ((Long) kb0Var.c).longValue(), (ob0) kb0Var.h, (cb0) kb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        kb0Var.i = new cb0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) kb0Var.a) != null) {
                        }
                        if (((Long) kb0Var.b) == null) {
                        }
                        if (((Long) kb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new mb0(c, c2, i90Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                h90 h90Var = new h90(arrayList3);
                URL url = hf1Var.d;
                if (bArr != null) {
                    try {
                        c71 a2 = c71.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = hf1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        g90Var = new g90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    y37 y37Var = new y37(url, h90Var, str, false, (byte) 16);
                    ff1 ff1Var = new ff1((Object) hf1Var, (byte) 0);
                    int i4 = 5;
                    y37 y37Var2 = y37Var;
                    do {
                        e = ff1Var.e(y37Var2);
                        URL url2 = (URL) e.c;
                        if (url2 != null) {
                            d4f.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            y37Var2 = new y37(url2, (h90) y37Var2.c, (String) y37Var2.d, false, (byte) 16);
                        } else {
                            y37Var2 = null;
                        }
                        if (y37Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = e.a;
                    if (i5 == 200) {
                        g90Var2 = new g90(1, e.b);
                    } else {
                        g90Var = (i5 >= 500 || i5 == 404) ? new g90(2, -1L) : i5 == 400 ? new g90(4, -1L) : new g90(3, -1L);
                        g90Var2 = g90Var;
                    }
                } catch (IOException e2) {
                    d4f.b("CctTransportBackend", "Could not make request to the backend", e2);
                    i2 = 2;
                    g90Var2 = new g90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = g90Var2.a;
            if (i6 == i2) {
                d1aVar.f(new fp1((Object) this, (Object) iterable, (Object) cc0Var, j, (byte) 10));
                ((lp3) this.d).C(cc0Var, i + 1, true);
                return;
            }
            kb0Var2 = this;
            cc0Var2 = cc0Var;
            j2 = j;
            d1aVar.f(new a1a(kb0Var2, iterable, (byte) 23));
            if (i6 == 1) {
                j2 = Math.max(j2, g90Var2.b);
                if (bArr != null) {
                    d1aVar.f(new h3c(kb0Var2, (byte) 6));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((pb0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                d1aVar.f(new a1a(kb0Var2, hashMap2, (byte) 24));
            }
            bArr2 = bArr;
        }
    }
}
