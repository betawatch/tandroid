// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kzf implements tl9, OnSuccessListener {
    public static kzf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public kzf(byte b) {
        switch (b) {
            case 3:
                io ioVar = new io(true, true, true);
                this.d = ioVar;
                Paint paint = new Paint(1);
                ioVar.w(bm.M(13.0f));
                ioVar.u(-1);
                ioVar.x(bm.o());
                paint.setColor(fp2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new gi3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new gi3(bm.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized kzf t(Context context) {
        kzf kzfVar;
        synchronized (kzf.class) {
            kzfVar = e;
            if (kzfVar == null) {
                kzfVar = new kzf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new xz7("MessengerIpcClient"))));
                e = kzfVar;
            }
        }
        return kzfVar;
    }

    @Override // tl9
    public final void a() {
        q();
    }

    public final kzf b(nja njaVar) {
        byte b;
        njaVar.getClass();
        q36 q36Var = (q36) this.b;
        yhd b2 = yhf.b(q36Var, njaVar);
        bs6 bs6Var = (bs6) this.d;
        kq kqVar = (kq) bs6Var.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = njaVar;
        bs6Var.h(b2.a);
        String str = (String) bs6Var.f;
        int i3 = bs6Var.b;
        while (true) {
            int u = bs6Var.u(i3);
            b = 10;
            if (u == -1) {
                bs6Var.b = u;
                break;
            }
            char charAt = str.charAt(u);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                bs6Var.b = u;
                b = f4e.a(charAt);
                break;
            }
            i3 = u + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new kzf(q36Var, b2, bs6Var, njaVar) : ((yhd) this.c) == b2 ? this : new kzf(q36Var, b2, bs6Var, njaVar);
        }
        bs6.m(bs6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(nja njaVar) {
        q36 q36Var = (q36) this.b;
        bs6 bs6Var = (bs6) this.d;
        njaVar.getClass();
        yhd yhdVar = (yhd) this.c;
        int ordinal = yhdVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean x = bs6Var.x();
            if (bs6Var.e()) {
                String g = bs6Var.g();
                bs6Var.h(':');
                njaVar.getClass();
                g.getClass();
                qtd.a(q36Var, njaVar);
                int d = njaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    zd3 zd3Var = q36Var.c;
                    f53 f53Var = new f53(njaVar, q36Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) zd3Var.a;
                    Map map = (Map) concurrentHashMap.get(njaVar);
                    nm5 nm5Var = qtd.a;
                    Object obj = map != null ? map.get(nm5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = f53Var.invoke();
                        Object obj2 = concurrentHashMap.get(njaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(njaVar, obj2);
                        }
                        ((Map) obj2).put(nm5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) bs6Var.f).subSequence(0, bs6Var.b).toString();
                    obj3.getClass();
                    bs6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (x) {
                c5f.a(bs6Var, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean x2 = bs6Var.x();
            if (bs6Var.e()) {
                int i2 = this.a;
                if (i2 != -1 && !x2) {
                    bs6.m(bs6Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (x2) {
                c5f.a(bs6Var, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                bs6Var.h(':');
            } else if (i3 != -1) {
                z = bs6Var.x();
            }
            if (bs6Var.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = bs6Var.b;
                    if (i4 == -1) {
                        if (z) {
                            bs6.m(bs6Var, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        bs6.m(bs6Var, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                c5f.a(bs6Var, "object");
                throw null;
            }
        }
        if (yhdVar != yhd.e) {
            kq kqVar = (kq) bs6Var.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    @Override // tl9
    public final void d(ul9 ul9Var) {
        q();
    }

    public final int e() {
        bs6 bs6Var = (bs6) this.d;
        long i = bs6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        bs6.m(bs6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int f(nja njaVar, int i) {
        njaVar.getClass();
        return e();
    }

    public final long g() {
        return ((bs6) this.d).i();
    }

    public final long h(nja njaVar, int i) {
        njaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        bs6 bs6Var = (bs6) this.d;
        int u = bs6Var.u(bs6Var.w());
        String str = (String) bs6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || f4e.a(str.charAt(u + 4)) != 0) {
                    bs6Var.b = u + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(nja njaVar, int i, h46 h46Var, Object obj) {
        njaVar.getClass();
        h46Var.getClass();
        if (h46Var.d().c() || i()) {
            return l(h46Var);
        }
        return null;
    }

    public final Object k(nja njaVar, int i, h46 h46Var, Object obj) {
        kq kqVar = (kq) ((bs6) this.d).c;
        njaVar.getClass();
        h46Var.getClass();
        boolean z = ((yhd) this.c) == yhd.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) kqVar.d;
            int i2 = kqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = mo7.c;
            }
        }
        Object l = l(h46Var);
        if (z) {
            int[] iArr2 = (int[]) kqVar.d;
            int i3 = kqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                kqVar.b = i4;
                Object[] objArr = (Object[]) kqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    kqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) kqVar.d, i5);
                    kqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) kqVar.c;
            int i6 = kqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(h46 h46Var) {
        h46Var.getClass();
        try {
            return h46Var.c(this);
        } catch (do7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (jpb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new do7(e2.a, e2.getMessage() + " at path: " + ((kq) ((bs6) this.d).c).n(), e2);
        }
    }

    public final String m() {
        return ((bs6) this.d).j();
    }

    public final String n(nja njaVar, int i) {
        njaVar.getClass();
        return m();
    }

    public final void o(nja njaVar) {
        bs6 bs6Var = (bs6) this.d;
        njaVar.getClass();
        if (bs6Var.x()) {
            c5f.a(bs6Var, "");
            throw null;
        }
        bs6Var.h(((yhd) this.c).b);
        kq kqVar = (kq) bs6Var.c;
        int i = kqVar.b;
        int[] iArr = (int[]) kqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            kqVar.b = i;
        }
        if (i != -1) {
            kqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        jpe jpeVar = (jpe) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        fla flaVar = jpeVar.a;
        raf.h(flaVar);
        dxd dxdVar = jpeVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                gbf gbfVar = new gbf(sharedPreferences, jpeVar, jpeVar.c, bundle, str);
                flaVar.a(new rdd((Object) gbfVar, (byte) 12));
                if (dxdVar == null) {
                    a6f a6fVar = new a6f(gbfVar, (byte) 0);
                    dxd.i.b("register callback = %s", a6fVar);
                    raf.e("Must be called from the main thread.");
                    dxdVar.b.add(a6fVar);
                    return;
                }
                return;
            }
            return;
        }
        ko2 ko2Var = new ko2(jpeVar, jpeVar.c, str);
        flaVar.a(new dgd(ko2Var, (byte) 13));
        if (dxdVar != null) {
            a6f a6fVar2 = new a6f(ko2Var, (byte) 1);
            dxd.i.b("register callback = %s", a6fVar2);
            raf.e("Must be called from the main thread.");
            dxdVar.b.add(a6fVar2);
        }
        if (i != 1) {
        }
        gbf gbfVar2 = new gbf(sharedPreferences, jpeVar, jpeVar.c, bundle, str);
        flaVar.a(new rdd((Object) gbfVar2, (byte) 12));
        if (dxdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                uaf.p(this.a == 0 && ((HandlerThread) this.d) == null);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.d = handlerThread;
                handlerThread.start();
                looper = ((HandlerThread) this.d).getLooper();
                this.c = looper;
            }
            this.a++;
        }
        return looper;
    }

    public final void q() {
        float[] fArr = (float[]) this.b;
        Arrays.fill(fArr, 0.0f);
        Iterator it = ((ul9) this.d).iterator();
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            fArr[((Integer) de6Var.a).intValue()] = de6Var.c();
        }
        ((an1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            uaf.p(this.a > 0);
            int i = this.a - 1;
            this.a = i;
            if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                handlerThread.quit();
                this.d = null;
                this.c = null;
            }
        }
    }

    public final void s(int i, boolean z, boolean z2) {
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(this.a);
        int b = q7e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((ul9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(guf gufVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(gufVar.toString()));
        }
        if (!((nqf) this.d).a(gufVar)) {
            nqf nqfVar = new nqf(this);
            this.d = nqfVar;
            nqfVar.a(gufVar);
        }
        return gufVar.b.getTask();
    }

    public kzf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new nqf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public kzf(an1 an1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new ul9(this, vo.a, 240L);
        this.c = an1Var;
    }

    public kzf(q36 q36Var, yhd yhdVar, bs6 bs6Var, nja njaVar) {
        njaVar.getClass();
        this.b = q36Var;
        this.c = yhdVar;
        this.d = bs6Var;
        this.a = -1;
    }

    public /* synthetic */ kzf(jpe jpeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = jpeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
