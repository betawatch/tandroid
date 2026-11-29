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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hof implements od9, OnSuccessListener {
    public static hof e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public hof(byte b) {
        switch (b) {
            case 3:
                io ioVar = new io(true, true, true);
                this.d = ioVar;
                Paint paint = new Paint(1);
                ioVar.w(hm.L(13.0f));
                ioVar.u(-1);
                ioVar.x(hm.o());
                paint.setColor(co2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new vg3(hm.L(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new vg3(hm.L(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized hof t(Context context) {
        hof hofVar;
        synchronized (hof.class) {
            hofVar = e;
            if (hofVar == null) {
                hofVar = new hof(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new qs7("MessengerIpcClient"))));
                e = hofVar;
            }
        }
        return hofVar;
    }

    public final hof a(hba hbaVar) {
        byte b;
        hbaVar.getClass();
        my5 my5Var = (my5) this.b;
        u6d b2 = o6f.b(my5Var, hbaVar);
        e5c e5cVar = (e5c) this.d;
        kq kqVar = (kq) e5cVar.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = hbaVar;
        e5cVar.h(b2.a);
        String str = (String) e5cVar.f;
        int i3 = e5cVar.b;
        while (true) {
            int r = e5cVar.r(i3);
            b = 10;
            if (r == -1) {
                e5cVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                e5cVar.b = r;
                b = zsd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new hof(my5Var, b2, e5cVar, hbaVar) : ((u6d) this.c) == b2 ? this : new hof(my5Var, b2, e5cVar, hbaVar);
        }
        e5c.m(e5cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(hba hbaVar) {
        my5 my5Var = (my5) this.b;
        e5c e5cVar = (e5c) this.d;
        hbaVar.getClass();
        u6d u6dVar = (u6d) this.c;
        int ordinal = u6dVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = e5cVar.u();
            if (e5cVar.e()) {
                String g = e5cVar.g();
                e5cVar.h(':');
                hbaVar.getClass();
                g.getClass();
                nid.a(my5Var, hbaVar);
                int d = hbaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    tp9 tp9Var = my5Var.c;
                    w33 w33Var = new w33(hbaVar, my5Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) tp9Var.b;
                    Map map = (Map) concurrentHashMap.get(hbaVar);
                    jh5 jh5Var = nid.a;
                    Object obj = map != null ? map.get(jh5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = w33Var.invoke();
                        Object obj2 = concurrentHashMap.get(hbaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(hbaVar, obj2);
                        }
                        ((Map) obj2).put(jh5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) e5cVar.f).subSequence(0, e5cVar.b).toString();
                    obj3.getClass();
                    e5cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                rte.a(e5cVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = e5cVar.u();
            if (e5cVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    e5c.m(e5cVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                rte.a(e5cVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                e5cVar.h(':');
            } else if (i3 != -1) {
                z = e5cVar.u();
            }
            if (e5cVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = e5cVar.b;
                    if (i4 == -1) {
                        if (z) {
                            e5c.m(e5cVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        e5c.m(e5cVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                rte.a(e5cVar, "object");
                throw null;
            }
        }
        if (u6dVar != u6d.e) {
            kq kqVar = (kq) e5cVar.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    @Override // od9
    public final void c() {
        q();
    }

    public final int d() {
        e5c e5cVar = (e5c) this.d;
        long i = e5cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        e5c.m(e5cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(hba hbaVar, int i) {
        hbaVar.getClass();
        return d();
    }

    @Override // od9
    public final void f(pd9 pd9Var) {
        q();
    }

    public final long g() {
        return ((e5c) this.d).i();
    }

    public final long h(hba hbaVar, int i) {
        hbaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        e5c e5cVar = (e5c) this.d;
        int r = e5cVar.r(e5cVar.t());
        String str = (String) e5cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || zsd.a(str.charAt(r + 4)) != 0) {
                    e5cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(hba hbaVar, int i, dz5 dz5Var, Object obj) {
        hbaVar.getClass();
        dz5Var.getClass();
        if (dz5Var.d().c() || i()) {
            return l(dz5Var);
        }
        return null;
    }

    public final Object k(hba hbaVar, int i, dz5 dz5Var, Object obj) {
        kq kqVar = (kq) ((e5c) this.d).c;
        hbaVar.getClass();
        dz5Var.getClass();
        boolean z = ((u6d) this.c) == u6d.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) kqVar.d;
            int i2 = kqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = vi7.c;
            }
        }
        Object l = l(dz5Var);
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

    public final Object l(dz5 dz5Var) {
        dz5Var.getClass();
        try {
            return dz5Var.c(this);
        } catch (mi7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (egb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new mi7(e2.a, e2.getMessage() + " at path: " + ((kq) ((e5c) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((e5c) this.d).j();
    }

    public final String n(hba hbaVar, int i) {
        hbaVar.getClass();
        return m();
    }

    public final void o(hba hbaVar) {
        e5c e5cVar = (e5c) this.d;
        hbaVar.getClass();
        if (e5cVar.u()) {
            rte.a(e5cVar, "");
            throw null;
        }
        e5cVar.h(((u6d) this.c).b);
        kq kqVar = (kq) e5cVar.c;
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        gee geeVar = (gee) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        uca ucaVar = geeVar.a;
        hze.h(ucaVar);
        yld yldVar = geeVar.b;
        byte b = 3;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                e0f e0fVar = new e0f(sharedPreferences, geeVar, geeVar.c, bundle, str);
                ucaVar.a(new u6e(e0fVar, b));
                if (yldVar == null) {
                    yue yueVar = new yue(e0fVar, (byte) 0);
                    yld.i.b("register callback = %s", yueVar);
                    hze.e("Must be called from the main thread.");
                    yldVar.b.add(yueVar);
                    return;
                }
                return;
            }
            return;
        }
        hn2 hn2Var = new hn2(geeVar, geeVar.c, str);
        ucaVar.a(new ptd((Object) hn2Var, (byte) 6));
        if (yldVar != null) {
            yue yueVar2 = new yue(hn2Var, (byte) 1);
            yld.i.b("register callback = %s", yueVar2);
            hze.e("Must be called from the main thread.");
            yldVar.b.add(yueVar2);
        }
        if (i != 1) {
        }
        e0f e0fVar2 = new e0f(sharedPreferences, geeVar, geeVar.c, bundle, str);
        ucaVar.a(new u6e(e0fVar2, b));
        if (yldVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                kze.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((pd9) this.d).iterator();
        while (it.hasNext()) {
            w86 w86Var = (w86) it.next();
            fArr[((Integer) w86Var.a).intValue()] = w86Var.c();
        }
        ((hn1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            kze.p(this.a > 0);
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
        int b = nwd.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((pd9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(djf djfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(djfVar.toString()));
        }
        if (!((lff) this.d).a(djfVar)) {
            lff lffVar = new lff(this);
            this.d = lffVar;
            lffVar.a(djfVar);
        }
        return djfVar.b.getTask();
    }

    public hof(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new lff(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public hof(hn1 hn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new pd9(this, vo.a, 240L);
        this.c = hn1Var;
    }

    public hof(my5 my5Var, u6d u6dVar, e5c e5cVar, hba hbaVar) {
        hbaVar.getClass();
        this.b = my5Var;
        this.c = u6dVar;
        this.d = e5cVar;
        this.a = -1;
    }

    public /* synthetic */ hof(gee geeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = geeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
