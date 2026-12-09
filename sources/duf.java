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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class duf implements zi9, OnSuccessListener {
    public static duf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public duf(byte b) {
        switch (b) {
            case 3:
                ho hoVar = new ho(true, true, true);
                this.d = hoVar;
                Paint paint = new Paint(1);
                hoVar.w(bm.M(13.0f));
                hoVar.u(-1);
                hoVar.x(bm.o());
                paint.setColor(vo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new wh3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new wh3(bm.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized duf t(Context context) {
        duf dufVar;
        synchronized (duf.class) {
            dufVar = e;
            if (dufVar == null) {
                dufVar = new duf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ey7("MessengerIpcClient"))));
                e = dufVar;
            }
        }
        return dufVar;
    }

    @Override // zi9
    public final void a() {
        q();
    }

    public final duf b(oga ogaVar) {
        byte b;
        ogaVar.getClass();
        g26 g26Var = (g26) this.b;
        qcd b2 = ucf.b(g26Var, ogaVar);
        pac pacVar = (pac) this.d;
        jq jqVar = (jq) pacVar.c;
        int i = jqVar.b + 1;
        jqVar.b = i;
        Object[] objArr = (Object[]) jqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jqVar.c = Arrays.copyOf(objArr, i2);
            jqVar.d = Arrays.copyOf((int[]) jqVar.d, i2);
        }
        ((Object[]) jqVar.c)[i] = ogaVar;
        pacVar.h(b2.a);
        String str = (String) pacVar.f;
        int i3 = pacVar.b;
        while (true) {
            int r = pacVar.r(i3);
            b = 10;
            if (r == -1) {
                pacVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                pacVar.b = r;
                b = czd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new duf(g26Var, b2, pacVar, ogaVar) : ((qcd) this.c) == b2 ? this : new duf(g26Var, b2, pacVar, ogaVar);
        }
        pac.m(pacVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(oga ogaVar) {
        g26 g26Var = (g26) this.b;
        pac pacVar = (pac) this.d;
        ogaVar.getClass();
        qcd qcdVar = (qcd) this.c;
        int ordinal = qcdVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = pacVar.u();
            if (pacVar.e()) {
                String g = pacVar.g();
                pacVar.h(':');
                ogaVar.getClass();
                g.getClass();
                kod.a(g26Var, ogaVar);
                int d = ogaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    ev2 ev2Var = g26Var.c;
                    x43 x43Var = new x43(ogaVar, g26Var, b);
                    ConcurrentHashMap concurrentHashMap = ev2Var.a;
                    Map map = (Map) concurrentHashMap.get(ogaVar);
                    dl5 dl5Var = kod.a;
                    Object obj = map != null ? map.get(dl5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = x43Var.invoke();
                        Object obj2 = concurrentHashMap.get(ogaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ogaVar, obj2);
                        }
                        ((Map) obj2).put(dl5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) pacVar.f).subSequence(0, pacVar.b).toString();
                    obj3.getClass();
                    pacVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                yze.a(pacVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = pacVar.u();
            if (pacVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    pac.m(pacVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                yze.a(pacVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                pacVar.h(':');
            } else if (i3 != -1) {
                z = pacVar.u();
            }
            if (pacVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = pacVar.b;
                    if (i4 == -1) {
                        if (z) {
                            pac.m(pacVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        pac.m(pacVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                yze.a(pacVar, "object");
                throw null;
            }
        }
        if (qcdVar != qcd.e) {
            jq jqVar = (jq) pacVar.c;
            ((int[]) jqVar.d)[jqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        pac pacVar = (pac) this.d;
        long i = pacVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        pac.m(pacVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(oga ogaVar, int i) {
        ogaVar.getClass();
        return d();
    }

    public final long f() {
        return ((pac) this.d).i();
    }

    public final long g(oga ogaVar, int i) {
        ogaVar.getClass();
        return f();
    }

    @Override // zi9
    public final void h(aj9 aj9Var) {
        q();
    }

    public final boolean i() {
        boolean z;
        pac pacVar = (pac) this.d;
        int r = pacVar.r(pacVar.t());
        String str = (String) pacVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || czd.a(str.charAt(r + 4)) != 0) {
                    pacVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(oga ogaVar, int i, x26 x26Var, Object obj) {
        ogaVar.getClass();
        x26Var.getClass();
        if (x26Var.d().c() || i()) {
            return l(x26Var);
        }
        return null;
    }

    public final Object k(oga ogaVar, int i, x26 x26Var, Object obj) {
        jq jqVar = (jq) ((pac) this.d).c;
        ogaVar.getClass();
        x26Var.getClass();
        boolean z = ((qcd) this.c) == qcd.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) jqVar.d;
            int i2 = jqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) jqVar.c)[i2] = um7.c;
            }
        }
        Object l = l(x26Var);
        if (z) {
            int[] iArr2 = (int[]) jqVar.d;
            int i3 = jqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jqVar.b = i4;
                Object[] objArr = (Object[]) jqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) jqVar.d, i5);
                    jqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) jqVar.c;
            int i6 = jqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(x26 x26Var) {
        x26Var.getClass();
        try {
            return x26Var.c(this);
        } catch (lm7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (rlb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new lm7(e2.a, e2.getMessage() + " at path: " + ((jq) ((pac) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((pac) this.d).j();
    }

    public final String n(oga ogaVar, int i) {
        ogaVar.getClass();
        return m();
    }

    public final void o(oga ogaVar) {
        pac pacVar = (pac) this.d;
        ogaVar.getClass();
        if (pacVar.u()) {
            yze.a(pacVar, "");
            throw null;
        }
        pacVar.h(((qcd) this.c).b);
        jq jqVar = (jq) pacVar.c;
        int i = jqVar.b;
        int[] iArr = (int[]) jqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            jqVar.b = i;
        }
        if (i != -1) {
            jqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        bke bkeVar = (bke) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        bia biaVar = bkeVar.a;
        o5f.h(biaVar);
        vrd vrdVar = bkeVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                a6f a6fVar = new a6f(sharedPreferences, bkeVar, bkeVar.c, bundle, str);
                biaVar.a(new awd((Object) a6fVar, (byte) 5));
                if (vrdVar == null) {
                    u0f u0fVar = new u0f(a6fVar, (byte) 0);
                    vrd.i.b("register callback = %s", u0fVar);
                    o5f.e("Must be called from the main thread.");
                    vrdVar.b.add(u0fVar);
                    return;
                }
                return;
            }
            return;
        }
        ao2 ao2Var = new ao2(bkeVar, bkeVar.c, str);
        zxe zxeVar = new zxe();
        zxeVar.a = ao2Var;
        biaVar.a(zxeVar);
        if (vrdVar != null) {
            u0f u0fVar2 = new u0f(ao2Var, (byte) 1);
            vrd.i.b("register callback = %s", u0fVar2);
            o5f.e("Must be called from the main thread.");
            vrdVar.b.add(u0fVar2);
        }
        if (i != 1) {
        }
        a6f a6fVar2 = new a6f(sharedPreferences, bkeVar, bkeVar.c, bundle, str);
        biaVar.a(new awd((Object) a6fVar2, (byte) 5));
        if (vrdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                p5f.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((aj9) this.d).iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            fArr[((Integer) rc6Var.a).intValue()] = rc6Var.c();
        }
        ((sn1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            p5f.p(this.a > 0);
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
        int b = o2e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((aj9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(zof zofVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(zofVar.toString()));
        }
        if (!((hlf) this.d).a(zofVar)) {
            hlf hlfVar = new hlf(this);
            this.d = hlfVar;
            hlfVar.a(zofVar);
        }
        return zofVar.b.getTask();
    }

    public duf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new hlf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public duf(sn1 sn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new aj9(this, uo.a, 240L);
        this.c = sn1Var;
    }

    public duf(g26 g26Var, qcd qcdVar, pac pacVar, oga ogaVar) {
        ogaVar.getClass();
        this.b = g26Var;
        this.c = qcdVar;
        this.d = pacVar;
        this.a = -1;
    }

    public /* synthetic */ duf(bke bkeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = bkeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
