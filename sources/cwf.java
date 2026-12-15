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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cwf implements yj9, OnSuccessListener {
    public static cwf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public cwf(byte b) {
        switch (b) {
            case 3:
                io ioVar = new io(true, true, true);
                this.d = ioVar;
                Paint paint = new Paint(1);
                ioVar.w(bm.M(13.0f));
                ioVar.u(-1);
                ioVar.x(bm.o());
                paint.setColor(hp2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new ii3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new ii3(bm.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized cwf t(Context context) {
        cwf cwfVar;
        synchronized (cwf.class) {
            cwfVar = e;
            if (cwfVar == null) {
                cwfVar = new cwf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new uy7("MessengerIpcClient"))));
                e = cwfVar;
            }
        }
        return cwfVar;
    }

    public final cwf a(rha rhaVar) {
        byte b;
        rhaVar.getClass();
        f36 f36Var = (f36) this.b;
        oed b2 = tef.b(f36Var, rhaVar);
        ncc nccVar = (ncc) this.d;
        kq kqVar = (kq) nccVar.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = rhaVar;
        nccVar.h(b2.a);
        String str = (String) nccVar.f;
        int i3 = nccVar.b;
        while (true) {
            int r = nccVar.r(i3);
            b = 10;
            if (r == -1) {
                nccVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                nccVar.b = r;
                b = b1e.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new cwf(f36Var, b2, nccVar, rhaVar) : ((oed) this.c) == b2 ? this : new cwf(f36Var, b2, nccVar, rhaVar);
        }
        ncc.m(nccVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(rha rhaVar) {
        f36 f36Var = (f36) this.b;
        ncc nccVar = (ncc) this.d;
        rhaVar.getClass();
        oed oedVar = (oed) this.c;
        int ordinal = oedVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = nccVar.u();
            if (nccVar.e()) {
                String g = nccVar.g();
                nccVar.h(':');
                rhaVar.getClass();
                g.getClass();
                jqd.a(f36Var, rhaVar);
                int d = rhaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    ekd ekdVar = f36Var.c;
                    j53 j53Var = new j53(rhaVar, f36Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ekdVar.a;
                    Map map = (Map) concurrentHashMap.get(rhaVar);
                    cm5 cm5Var = jqd.a;
                    Object obj = map != null ? map.get(cm5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = j53Var.invoke();
                        Object obj2 = concurrentHashMap.get(rhaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(rhaVar, obj2);
                        }
                        ((Map) obj2).put(cm5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) nccVar.f).subSequence(0, nccVar.b).toString();
                    obj3.getClass();
                    nccVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                a2f.a(nccVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = nccVar.u();
            if (nccVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    ncc.m(nccVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                a2f.a(nccVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                nccVar.h(':');
            } else if (i3 != -1) {
                z = nccVar.u();
            }
            if (nccVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = nccVar.b;
                    if (i4 == -1) {
                        if (z) {
                            ncc.m(nccVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        ncc.m(nccVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                a2f.a(nccVar, "object");
                throw null;
            }
        }
        if (oedVar != oed.e) {
            kq kqVar = (kq) nccVar.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    public final int c() {
        ncc nccVar = (ncc) this.d;
        long i = nccVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        ncc.m(nccVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override // yj9
    public final void d(zj9 zj9Var) {
        q();
    }

    @Override // yj9
    public final void e() {
        q();
    }

    public final int f(rha rhaVar, int i) {
        rhaVar.getClass();
        return c();
    }

    public final long g() {
        return ((ncc) this.d).i();
    }

    public final long h(rha rhaVar, int i) {
        rhaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        ncc nccVar = (ncc) this.d;
        int r = nccVar.r(nccVar.t());
        String str = (String) nccVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || b1e.a(str.charAt(r + 4)) != 0) {
                    nccVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(rha rhaVar, int i, w36 w36Var, Object obj) {
        rhaVar.getClass();
        w36Var.getClass();
        if (w36Var.d().c() || i()) {
            return l(w36Var);
        }
        return null;
    }

    public final Object k(rha rhaVar, int i, w36 w36Var, Object obj) {
        kq kqVar = (kq) ((ncc) this.d).c;
        rhaVar.getClass();
        w36Var.getClass();
        boolean z = ((oed) this.c) == oed.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) kqVar.d;
            int i2 = kqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = kn7.c;
            }
        }
        Object l = l(w36Var);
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

    public final Object l(w36 w36Var) {
        w36Var.getClass();
        try {
            return w36Var.c(this);
        } catch (bn7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (knb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new bn7(e2.a, e2.getMessage() + " at path: " + ((kq) ((ncc) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((ncc) this.d).j();
    }

    public final String n(rha rhaVar, int i) {
        rhaVar.getClass();
        return m();
    }

    public final void o(rha rhaVar) {
        ncc nccVar = (ncc) this.d;
        rhaVar.getClass();
        if (nccVar.u()) {
            a2f.a(nccVar, "");
            throw null;
        }
        nccVar.h(((oed) this.c).b);
        kq kqVar = (kq) nccVar.c;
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
        bme bmeVar = (bme) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        jja jjaVar = bmeVar.a;
        n7f.h(jjaVar);
        utd utdVar = bmeVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                y7f y7fVar = new y7f(sharedPreferences, bmeVar, bmeVar.c, bundle, str);
                jjaVar.a(new ejd((Object) y7fVar, (byte) 9));
                if (utdVar == null) {
                    s2f s2fVar = new s2f(y7fVar, (byte) 0);
                    utd.i.b("register callback = %s", s2fVar);
                    n7f.e("Must be called from the main thread.");
                    utdVar.b.add(s2fVar);
                    return;
                }
                return;
            }
            return;
        }
        mo2 mo2Var = new mo2(bmeVar, bmeVar.c, str);
        jjaVar.a(new zid(mo2Var, (byte) 11));
        if (utdVar != null) {
            s2f s2fVar2 = new s2f(mo2Var, (byte) 1);
            utd.i.b("register callback = %s", s2fVar2);
            n7f.e("Must be called from the main thread.");
            utdVar.b.add(s2fVar2);
        }
        if (i != 1) {
        }
        y7f y7fVar2 = new y7f(sharedPreferences, bmeVar, bmeVar.c, bundle, str);
        jjaVar.a(new ejd((Object) y7fVar2, (byte) 9));
        if (utdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                o7f.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((zj9) this.d).iterator();
        while (it.hasNext()) {
            rd6 rd6Var = (rd6) it.next();
            fArr[((Integer) rd6Var.a).intValue()] = rd6Var.c();
        }
        ((on1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            o7f.p(this.a > 0);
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
        int b = n4e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((zj9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(yqf yqfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(yqfVar.toString()));
        }
        if (!((fnf) this.d).a(yqfVar)) {
            fnf fnfVar = new fnf(this);
            this.d = fnfVar;
            fnfVar.a(yqfVar);
        }
        return yqfVar.b.getTask();
    }

    public cwf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new fnf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public cwf(on1 on1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new zj9(this, vo.a, 240L);
        this.c = on1Var;
    }

    public cwf(f36 f36Var, oed oedVar, ncc nccVar, rha rhaVar) {
        rhaVar.getClass();
        this.b = f36Var;
        this.c = oedVar;
        this.d = nccVar;
        this.a = -1;
    }

    public /* synthetic */ cwf(bme bmeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = bmeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
