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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qqf implements qf9, OnSuccessListener {
    public static qqf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public qqf(byte b) {
        switch (b) {
            case 3:
                gn gnVar = new gn(true, true, true);
                this.d = gnVar;
                Paint paint = new Paint(1);
                gnVar.w(gl.M(13.0f));
                gnVar.u(-1);
                gnVar.x(gl.o());
                paint.setColor(yn2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new rg3(gl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new rg3(gl.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized qqf t(Context context) {
        qqf qqfVar;
        synchronized (qqf.class) {
            qqfVar = e;
            if (qqfVar == null) {
                qqfVar = new qqf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new su7("MessengerIpcClient"))));
                e = qqfVar;
            }
        }
        return qqfVar;
    }

    public final qqf a(mda mdaVar) {
        byte b;
        mdaVar.getClass();
        rz5 rz5Var = (rz5) this.b;
        e9d b2 = a9f.b(rz5Var, mdaVar);
        i7c i7cVar = (i7c) this.d;
        jp jpVar = (jp) i7cVar.c;
        int i = jpVar.b + 1;
        jpVar.b = i;
        Object[] objArr = (Object[]) jpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jpVar.c = Arrays.copyOf(objArr, i2);
            jpVar.d = Arrays.copyOf((int[]) jpVar.d, i2);
        }
        ((Object[]) jpVar.c)[i] = mdaVar;
        i7cVar.h(b2.a);
        String str = (String) i7cVar.f;
        int i3 = i7cVar.b;
        while (true) {
            int r = i7cVar.r(i3);
            b = 10;
            if (r == -1) {
                i7cVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                i7cVar.b = r;
                b = qvd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new qqf(rz5Var, b2, i7cVar, mdaVar) : ((e9d) this.c) == b2 ? this : new qqf(rz5Var, b2, i7cVar, mdaVar);
        }
        i7c.m(i7cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(mda mdaVar) {
        rz5 rz5Var = (rz5) this.b;
        i7c i7cVar = (i7c) this.d;
        mdaVar.getClass();
        e9d e9dVar = (e9d) this.c;
        int ordinal = e9dVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = i7cVar.u();
            if (i7cVar.e()) {
                String g = i7cVar.g();
                i7cVar.h(':');
                mdaVar.getClass();
                g.getClass();
                xkd.a(rz5Var, mdaVar);
                int d = mdaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    xl6 xl6Var = rz5Var.c;
                    u33 u33Var = new u33(mdaVar, rz5Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) xl6Var.b;
                    Map map = (Map) concurrentHashMap.get(mdaVar);
                    pi5 pi5Var = xkd.a;
                    Object obj = map != null ? map.get(pi5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = u33Var.invoke();
                        Object obj2 = concurrentHashMap.get(mdaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(mdaVar, obj2);
                        }
                        ((Map) obj2).put(pi5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) i7cVar.f).subSequence(0, i7cVar.b).toString();
                    obj3.getClass();
                    i7cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                kwe.a(i7cVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = i7cVar.u();
            if (i7cVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    i7c.m(i7cVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                kwe.a(i7cVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                i7cVar.h(':');
            } else if (i3 != -1) {
                z = i7cVar.u();
            }
            if (i7cVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = i7cVar.b;
                    if (i4 == -1) {
                        if (z) {
                            i7c.m(i7cVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        i7c.m(i7cVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                kwe.a(i7cVar, "object");
                throw null;
            }
        }
        if (e9dVar != e9d.e) {
            jp jpVar = (jp) i7cVar.c;
            ((int[]) jpVar.d)[jpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        i7c i7cVar = (i7c) this.d;
        long i = i7cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        i7c.m(i7cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override // qf9
    public final void d() {
        q();
    }

    @Override // qf9
    public final void e(rf9 rf9Var) {
        q();
    }

    public final int f(mda mdaVar, int i) {
        mdaVar.getClass();
        return c();
    }

    public final long g() {
        return ((i7c) this.d).i();
    }

    public final long h(mda mdaVar, int i) {
        mdaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        i7c i7cVar = (i7c) this.d;
        int r = i7cVar.r(i7cVar.t());
        String str = (String) i7cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || qvd.a(str.charAt(r + 4)) != 0) {
                    i7cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(mda mdaVar, int i, i06 i06Var, Object obj) {
        mdaVar.getClass();
        i06Var.getClass();
        if (i06Var.d().c() || i()) {
            return l(i06Var);
        }
        return null;
    }

    public final Object k(mda mdaVar, int i, i06 i06Var, Object obj) {
        jp jpVar = (jp) ((i7c) this.d).c;
        mdaVar.getClass();
        i06Var.getClass();
        boolean z = ((e9d) this.c) == e9d.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) jpVar.d;
            int i2 = jpVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) jpVar.c)[i2] = dk7.c;
            }
        }
        Object l = l(i06Var);
        if (z) {
            int[] iArr2 = (int[]) jpVar.d;
            int i3 = jpVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jpVar.b = i4;
                Object[] objArr = (Object[]) jpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jpVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) jpVar.d, i5);
                    jpVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) jpVar.c;
            int i6 = jpVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(i06 i06Var) {
        i06Var.getClass();
        try {
            return i06Var.c(this);
        } catch (uj7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (hib.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new uj7(e2.a, e2.getMessage() + " at path: " + ((jp) ((i7c) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((i7c) this.d).j();
    }

    public final String n(mda mdaVar, int i) {
        mdaVar.getClass();
        return m();
    }

    public final void o(mda mdaVar) {
        i7c i7cVar = (i7c) this.d;
        mdaVar.getClass();
        if (i7cVar.u()) {
            kwe.a(i7cVar, "");
            throw null;
        }
        i7cVar.h(((e9d) this.c).b);
        jp jpVar = (jp) i7cVar.c;
        int i = jpVar.b;
        int[] iArr = (int[]) jpVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            jpVar.b = i;
        }
        if (i != -1) {
            jpVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        qge qgeVar = (qge) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        zea zeaVar = qgeVar.a;
        x1f.h(zeaVar);
        jod jodVar = qgeVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                o2f o2fVar = new o2f(sharedPreferences, qgeVar, qgeVar.c, bundle, str);
                zeaVar.a(new osd((Object) o2fVar, (byte) 5));
                if (jodVar == null) {
                    ixe ixeVar = new ixe(o2fVar, (byte) 0);
                    jod.i.b("register callback = %s", ixeVar);
                    x1f.e("Must be called from the main thread.");
                    jodVar.b.add(ixeVar);
                    return;
                }
                return;
            }
            return;
        }
        dn2 dn2Var = new dn2(qgeVar, qgeVar.c, str);
        zeaVar.a(new zed(dn2Var, (byte) 9));
        if (jodVar != null) {
            ixe ixeVar2 = new ixe(dn2Var, (byte) 1);
            jod.i.b("register callback = %s", ixeVar2);
            x1f.e("Must be called from the main thread.");
            jodVar.b.add(ixeVar2);
        }
        if (i != 1) {
        }
        o2f o2fVar2 = new o2f(sharedPreferences, qgeVar, qgeVar.c, bundle, str);
        zeaVar.a(new osd((Object) o2fVar2, (byte) 5));
        if (jodVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                y1f.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((rf9) this.d).iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            fArr[((Integer) ca6Var.a).intValue()] = ca6Var.c();
        }
        ((vm1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            y1f.p(this.a > 0);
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
        int b = bzd.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((rf9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(mlf mlfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(mlfVar.toString()));
        }
        if (!((uhf) this.d).a(mlfVar)) {
            uhf uhfVar = new uhf(this);
            this.d = uhfVar;
            uhfVar.a(mlfVar);
        }
        return mlfVar.b.getTask();
    }

    public qqf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new uhf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public qqf(vm1 vm1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new rf9(this, tn.a, 240L);
        this.c = vm1Var;
    }

    public qqf(rz5 rz5Var, e9d e9dVar, i7c i7cVar, mda mdaVar) {
        mdaVar.getClass();
        this.b = rz5Var;
        this.c = e9dVar;
        this.d = i7cVar;
        this.a = -1;
    }

    public /* synthetic */ qqf(qge qgeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = qgeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
