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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gti implements rb9, OnSuccessListener {
    public static gti e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public gti(byte b) {
        switch (b) {
            case 5:
                wo woVar = new wo(true, true, true);
                this.d = woVar;
                Paint paint = new Paint(1);
                woVar.w(pm.M(13.0f));
                woVar.u(-1);
                woVar.x(pm.o());
                paint.setColor(im2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new dg3(pm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new dg3(pm.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized gti t(Context context) {
        gti gtiVar;
        synchronized (gti.class) {
            gtiVar = e;
            if (gtiVar == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new jt7("MessengerIpcClient")));
                gtiVar = new gti();
                gtiVar.d = new mki(gtiVar);
                gtiVar.a = 1;
                gtiVar.c = unconfigurableScheduledExecutorService;
                gtiVar.b = context.getApplicationContext();
                e = gtiVar;
            }
        }
        return gtiVar;
    }

    public final gti a(u7a u7aVar) {
        byte b;
        u7aVar.getClass();
        ay5 ay5Var = (ay5) this.b;
        kcg b2 = bgi.b(ay5Var, u7aVar);
        hm6 hm6Var = (hm6) this.d;
        yq yqVar = (yq) hm6Var.c;
        int i = yqVar.b + 1;
        yqVar.b = i;
        Object[] objArr = (Object[]) yqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            yqVar.c = Arrays.copyOf(objArr, i2);
            yqVar.d = Arrays.copyOf((int[]) yqVar.d, i2);
        }
        ((Object[]) yqVar.c)[i] = u7aVar;
        hm6Var.l(b2.a);
        String str = (String) hm6Var.f;
        int i3 = hm6Var.b;
        while (true) {
            int D = hm6Var.D(i3);
            b = 10;
            if (D == -1) {
                hm6Var.b = D;
                break;
            }
            char charAt = str.charAt(D);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                hm6Var.b = D;
                b = yyg.a(charAt);
                break;
            }
            i3 = D + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new gti(ay5Var, b2, hm6Var, u7aVar) : ((kcg) this.c) == b2 ? this : new gti(ay5Var, b2, hm6Var, u7aVar);
        }
        hm6.s(hm6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(u7a u7aVar) {
        ay5 ay5Var = (ay5) this.b;
        hm6 hm6Var = (hm6) this.d;
        u7aVar.getClass();
        kcg kcgVar = (kcg) this.c;
        int ordinal = kcgVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean I = hm6Var.I();
            if (hm6Var.d()) {
                String k = hm6Var.k();
                hm6Var.l(':');
                u7aVar.getClass();
                k.getClass();
                cog.a(ay5Var, u7aVar);
                int d = u7aVar.d(k);
                if (d != -3) {
                    i = d;
                } else {
                    yhg yhgVar = ay5Var.c;
                    u13 u13Var = new u13(u7aVar, ay5Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) yhgVar.b;
                    Map map = (Map) concurrentHashMap.get(u7aVar);
                    fh5 fh5Var = cog.a;
                    Object obj = map != null ? map.get(fh5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = u13Var.invoke();
                        Object obj2 = concurrentHashMap.get(u7aVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(u7aVar, obj2);
                        }
                        ((Map) obj2).put(fh5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(k);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) hm6Var.f).subSequence(0, hm6Var.b).toString();
                    obj3.getClass();
                    hm6Var.r(obj3.lastIndexOf(k, obj3.length() - 1), "Encountered an unknown key '" + k + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (I) {
                t1i.a(hm6Var, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean I2 = hm6Var.I();
            if (hm6Var.d()) {
                int i2 = this.a;
                if (i2 != -1 && !I2) {
                    hm6.s(hm6Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (I2) {
                t1i.a(hm6Var, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                hm6Var.l(':');
            } else if (i3 != -1) {
                z = hm6Var.I();
            }
            if (hm6Var.d()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = hm6Var.b;
                    if (i4 == -1) {
                        if (z) {
                            hm6.s(hm6Var, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        hm6.s(hm6Var, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                t1i.a(hm6Var, "object");
                throw null;
            }
        }
        if (kcgVar != kcg.e) {
            yq yqVar = (yq) hm6Var.c;
            ((int[]) yqVar.d)[yqVar.b] = i;
        }
        return i;
    }

    @Override // rb9
    public final void c() {
        q();
    }

    public final int d() {
        hm6 hm6Var = (hm6) this.d;
        long n = hm6Var.n();
        int i = (int) n;
        if (n == i) {
            return i;
        }
        hm6.s(hm6Var, "Failed to parse int for input '" + n + '\'', 0, 6);
        throw null;
    }

    public final int e(u7a u7aVar, int i) {
        u7aVar.getClass();
        return d();
    }

    public final long f() {
        return ((hm6) this.d).n();
    }

    public final long g(u7a u7aVar, int i) {
        u7aVar.getClass();
        return f();
    }

    @Override // rb9
    public final void h(sb9 sb9Var) {
        q();
    }

    public final boolean i() {
        boolean z;
        hm6 hm6Var = (hm6) this.d;
        int D = hm6Var.D(hm6Var.H());
        String str = (String) hm6Var.f;
        int length = str.length() - D;
        if (length >= 4 && D != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(D + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || yyg.a(str.charAt(D + 4)) != 0) {
                    hm6Var.b = D + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(u7a u7aVar, int i, ry5 ry5Var, Object obj) {
        u7aVar.getClass();
        ry5Var.getClass();
        if (ry5Var.d().c() || i()) {
            return l(ry5Var);
        }
        return null;
    }

    public final Object k(u7a u7aVar, int i, ry5 ry5Var, Object obj) {
        yq yqVar = (yq) ((hm6) this.d).c;
        u7aVar.getClass();
        ry5Var.getClass();
        boolean z = ((kcg) this.c) == kcg.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) yqVar.d;
            int i2 = yqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) yqVar.c)[i2] = hjh.c;
            }
        }
        Object l = l(ry5Var);
        if (z) {
            int[] iArr2 = (int[]) yqVar.d;
            int i3 = yqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                yqVar.b = i4;
                Object[] objArr = (Object[]) yqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    yqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) yqVar.d, i5);
                    yqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) yqVar.c;
            int i6 = yqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(ry5 ry5Var) {
        ry5Var.getClass();
        try {
            return ry5Var.c(this);
        } catch (hh7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (qab.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new hh7(e2.a, e2.getMessage() + " at path: " + ((yq) ((hm6) this.d).c).v(), e2);
        }
    }

    public final String m() {
        return ((hm6) this.d).o();
    }

    public final String n(u7a u7aVar, int i) {
        u7aVar.getClass();
        return m();
    }

    public final void o(u7a u7aVar) {
        hm6 hm6Var = (hm6) this.d;
        u7aVar.getClass();
        if (hm6Var.I()) {
            t1i.a(hm6Var, "");
            throw null;
        }
        hm6Var.l(((kcg) this.c).b);
        yq yqVar = (yq) hm6Var.c;
        int i = yqVar.b;
        int[] iArr = (int[]) yqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            yqVar.b = i;
        }
        if (i != -1) {
            yqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        kjh kjhVar = (kjh) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        g9a g9aVar = kjhVar.a;
        c7i.h(g9aVar);
        grg grgVar = kjhVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                g5i g5iVar = new g5i(sharedPreferences, kjhVar, kjhVar.c, bundle, str);
                g9aVar.a(new abb((Object) g5iVar, (byte) 20));
                if (grgVar == null) {
                    a0i a0iVar = new a0i(g5iVar, (byte) 0);
                    grg.i.b("register callback = %s", a0iVar);
                    c7i.e("Must be called from the main thread.");
                    grgVar.b.add(a0iVar);
                    return;
                }
                return;
            }
            return;
        }
        ll2 ll2Var = new ll2(kjhVar, kjhVar.c, str);
        g9aVar.a(new cla(ll2Var, (byte) 26));
        if (grgVar != null) {
            a0i a0iVar2 = new a0i(ll2Var, (byte) 1);
            grg.i.b("register callback = %s", a0iVar2);
            c7i.e("Must be called from the main thread.");
            grgVar.b.add(a0iVar2);
        }
        if (i != 1) {
        }
        g5i g5iVar2 = new g5i(sharedPreferences, kjhVar, kjhVar.c, bundle, str);
        g9aVar.a(new abb((Object) g5iVar2, (byte) 20));
        if (grgVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                d7i.q(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((sb9) this.d).iterator();
        while (it.hasNext()) {
            g86 g86Var = (g86) it.next();
            fArr[((Integer) g86Var.a).intValue()] = g86Var.c();
        }
        ((hm1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            d7i.q(this.a > 0);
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
        int b = h3h.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((sb9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(coi coiVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(coiVar.toString()));
        }
        if (!((mki) this.d).a(coiVar)) {
            mki mkiVar = new mki(this);
            this.d = mkiVar;
            mkiVar.a(coiVar);
        }
        return coiVar.b.getTask();
    }

    public gti(ay5 ay5Var, kcg kcgVar, hm6 hm6Var, u7a u7aVar) {
        u7aVar.getClass();
        this.b = ay5Var;
        this.c = kcgVar;
        this.d = hm6Var;
        this.a = -1;
    }

    public gti(Context context) {
        this.b = context;
        this.a = -1;
    }
}
