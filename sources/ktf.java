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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ktf implements wh9, OnSuccessListener {
    public static ktf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public ktf(byte b) {
        switch (b) {
            case 3:
                zn znVar = new zn(true, true, true);
                this.d = znVar;
                Paint paint = new Paint(1);
                znVar.w(ul.M(13.0f));
                znVar.u(-1);
                znVar.x(ul.o());
                paint.setColor(qo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new qh3(ul.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new qh3(ul.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized ktf t(Context context) {
        ktf ktfVar;
        synchronized (ktf.class) {
            ktfVar = e;
            if (ktfVar == null) {
                ktfVar = new ktf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new zw7("MessengerIpcClient"))));
                e = ktfVar;
            }
        }
        return ktfVar;
    }

    @Override // wh9
    public final void a() {
        q();
    }

    public final ktf b(tfa tfaVar) {
        byte b;
        tfaVar.getClass();
        b16 b16Var = (b16) this.b;
        xbd b2 = zbf.b(b16Var, tfaVar);
        v9c v9cVar = (v9c) this.d;
        cq cqVar = (cq) v9cVar.c;
        int i = cqVar.b + 1;
        cqVar.b = i;
        Object[] objArr = (Object[]) cqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            cqVar.c = Arrays.copyOf(objArr, i2);
            cqVar.d = Arrays.copyOf((int[]) cqVar.d, i2);
        }
        ((Object[]) cqVar.c)[i] = tfaVar;
        v9cVar.h(b2.a);
        String str = (String) v9cVar.f;
        int i3 = v9cVar.b;
        while (true) {
            int r = v9cVar.r(i3);
            b = 10;
            if (r == -1) {
                v9cVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                v9cVar.b = r;
                b = jyd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new ktf(b16Var, b2, v9cVar, tfaVar) : ((xbd) this.c) == b2 ? this : new ktf(b16Var, b2, v9cVar, tfaVar);
        }
        v9c.m(v9cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(tfa tfaVar) {
        b16 b16Var = (b16) this.b;
        v9c v9cVar = (v9c) this.d;
        tfaVar.getClass();
        xbd xbdVar = (xbd) this.c;
        int ordinal = xbdVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = v9cVar.u();
            if (v9cVar.e()) {
                String g = v9cVar.g();
                v9cVar.h(':');
                tfaVar.getClass();
                g.getClass();
                rnd.a(b16Var, tfaVar);
                int d = tfaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    zu2 zu2Var = b16Var.c;
                    r43 r43Var = new r43(tfaVar, b16Var, b);
                    ConcurrentHashMap concurrentHashMap = zu2Var.a;
                    Map map = (Map) concurrentHashMap.get(tfaVar);
                    zj5 zj5Var = rnd.a;
                    Object obj = map != null ? map.get(zj5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = r43Var.invoke();
                        Object obj2 = concurrentHashMap.get(tfaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(tfaVar, obj2);
                        }
                        ((Map) obj2).put(zj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) v9cVar.f).subSequence(0, v9cVar.b).toString();
                    obj3.getClass();
                    v9cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                cze.a(v9cVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = v9cVar.u();
            if (v9cVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    v9c.m(v9cVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                cze.a(v9cVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                v9cVar.h(':');
            } else if (i3 != -1) {
                z = v9cVar.u();
            }
            if (v9cVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = v9cVar.b;
                    if (i4 == -1) {
                        if (z) {
                            v9c.m(v9cVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        v9c.m(v9cVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                cze.a(v9cVar, "object");
                throw null;
            }
        }
        if (xbdVar != xbd.e) {
            cq cqVar = (cq) v9cVar.c;
            ((int[]) cqVar.d)[cqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        v9c v9cVar = (v9c) this.d;
        long i = v9cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        v9c.m(v9cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(tfa tfaVar, int i) {
        tfaVar.getClass();
        return d();
    }

    public final long f() {
        return ((v9c) this.d).i();
    }

    public final long g(tfa tfaVar, int i) {
        tfaVar.getClass();
        return f();
    }

    @Override // wh9
    public final void h(xh9 xh9Var) {
        q();
    }

    public final boolean i() {
        boolean z;
        v9c v9cVar = (v9c) this.d;
        int r = v9cVar.r(v9cVar.t());
        String str = (String) v9cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || jyd.a(str.charAt(r + 4)) != 0) {
                    v9cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(tfa tfaVar, int i, s16 s16Var, Object obj) {
        tfaVar.getClass();
        s16Var.getClass();
        if (s16Var.d().c() || i()) {
            return l(s16Var);
        }
        return null;
    }

    public final Object k(tfa tfaVar, int i, s16 s16Var, Object obj) {
        cq cqVar = (cq) ((v9c) this.d).c;
        tfaVar.getClass();
        s16Var.getClass();
        boolean z = ((xbd) this.c) == xbd.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) cqVar.d;
            int i2 = cqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) cqVar.c)[i2] = ol7.c;
            }
        }
        Object l = l(s16Var);
        if (z) {
            int[] iArr2 = (int[]) cqVar.d;
            int i3 = cqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                cqVar.b = i4;
                Object[] objArr = (Object[]) cqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    cqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) cqVar.d, i5);
                    cqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) cqVar.c;
            int i6 = cqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(s16 s16Var) {
        s16Var.getClass();
        try {
            return s16Var.c(this);
        } catch (fl7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (vkb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new fl7(e2.a, e2.getMessage() + " at path: " + ((cq) ((v9c) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((v9c) this.d).j();
    }

    public final String n(tfa tfaVar, int i) {
        tfaVar.getClass();
        return m();
    }

    public final void o(tfa tfaVar) {
        v9c v9cVar = (v9c) this.d;
        tfaVar.getClass();
        if (v9cVar.u()) {
            cze.a(v9cVar, "");
            throw null;
        }
        v9cVar.h(((xbd) this.c).b);
        cq cqVar = (cq) v9cVar.c;
        int i = cqVar.b;
        int[] iArr = (int[]) cqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            cqVar.b = i;
        }
        if (i != -1) {
            cqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        jje jjeVar = (jje) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        gha ghaVar = jjeVar.a;
        r4f.h(ghaVar);
        drd drdVar = jjeVar.b;
        byte b = 2;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                g5f g5fVar = new g5f(sharedPreferences, jjeVar, jjeVar.c, bundle, str);
                ghaVar.a(new hje(g5fVar, b));
                if (drdVar == null) {
                    a0f a0fVar = new a0f(g5fVar, (byte) 0);
                    drd.i.b("register callback = %s", a0fVar);
                    r4f.e("Must be called from the main thread.");
                    drdVar.b.add(a0fVar);
                    return;
                }
                return;
            }
            return;
        }
        vn2 vn2Var = new vn2(jjeVar, jjeVar.c, str);
        gaf gafVar = new gaf();
        gafVar.a = vn2Var;
        ghaVar.a(gafVar);
        if (drdVar != null) {
            a0f a0fVar2 = new a0f(vn2Var, (byte) 1);
            drd.i.b("register callback = %s", a0fVar2);
            r4f.e("Must be called from the main thread.");
            drdVar.b.add(a0fVar2);
        }
        if (i != 1) {
        }
        g5f g5fVar2 = new g5f(sharedPreferences, jjeVar, jjeVar.c, bundle, str);
        ghaVar.a(new hje(g5fVar2, b));
        if (drdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                u4f.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((xh9) this.d).iterator();
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            fArr[((Integer) mb6Var.a).intValue()] = mb6Var.c();
        }
        ((nn1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            u4f.p(this.a > 0);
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
        int b = v1e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((xh9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(gof gofVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(gofVar.toString()));
        }
        if (!((okf) this.d).a(gofVar)) {
            okf okfVar = new okf(this);
            this.d = okfVar;
            okfVar.a(gofVar);
        }
        return gofVar.b.getTask();
    }

    public ktf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new okf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public ktf(nn1 nn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new xh9(this, no.a, 240L);
        this.c = nn1Var;
    }

    public ktf(b16 b16Var, xbd xbdVar, v9c v9cVar, tfa tfaVar) {
        tfaVar.getClass();
        this.b = b16Var;
        this.c = xbdVar;
        this.d = v9cVar;
        this.a = -1;
    }

    public /* synthetic */ ktf(jje jjeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = jjeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
