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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cmi implements vk9, OnSuccessListener {
    public static cmi e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public cmi(byte b) {
        switch (b) {
            case 5:
                uo uoVar = new uo(true, true, true);
                this.d = uoVar;
                Paint paint = new Paint(1);
                uoVar.w(nm.M(13.0f));
                uoVar.u(-1);
                uoVar.x(nm.o());
                paint.setColor(so2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new wi3(nm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new wi3(nm.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized cmi t(Context context) {
        cmi cmiVar;
        synchronized (cmi.class) {
            cmiVar = e;
            if (cmiVar == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new f08("MessengerIpcClient")));
                cmiVar = new cmi();
                cmiVar.d = new fdi(cmiVar);
                cmiVar.a = 1;
                cmiVar.c = unconfigurableScheduledExecutorService;
                cmiVar.b = context.getApplicationContext();
                e = cmiVar;
            }
        }
        return cmiVar;
    }

    public final cmi a(oia oiaVar) {
        byte b;
        oiaVar.getClass();
        n36 n36Var = (n36) this.b;
        y4g b2 = m6i.b(n36Var, oiaVar);
        fs6 fs6Var = (fs6) this.d;
        wq wqVar = (wq) fs6Var.c;
        int i = wqVar.b + 1;
        wqVar.b = i;
        Object[] objArr = (Object[]) wqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            wqVar.c = Arrays.copyOf(objArr, i2);
            wqVar.d = Arrays.copyOf((int[]) wqVar.d, i2);
        }
        ((Object[]) wqVar.c)[i] = oiaVar;
        fs6Var.i(b2.a);
        String str = (String) fs6Var.f;
        int i3 = fs6Var.b;
        while (true) {
            int v = fs6Var.v(i3);
            b = 10;
            if (v == -1) {
                fs6Var.b = v;
                break;
            }
            char charAt = str.charAt(v);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                fs6Var.b = v;
                b = nrg.a(charAt);
                break;
            }
            i3 = v + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new cmi(n36Var, b2, fs6Var, oiaVar) : ((y4g) this.c) == b2 ? this : new cmi(n36Var, b2, fs6Var, oiaVar);
        }
        fs6.n(fs6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    @Override // vk9
    public final void b() {
        q();
    }

    public final int c(oia oiaVar) {
        n36 n36Var = (n36) this.b;
        fs6 fs6Var = (fs6) this.d;
        oiaVar.getClass();
        y4g y4gVar = (y4g) this.c;
        int ordinal = y4gVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean A = fs6Var.A();
            if (fs6Var.c()) {
                String h = fs6Var.h();
                fs6Var.i(':');
                oiaVar.getClass();
                h.getClass();
                sgg.a(n36Var, oiaVar);
                int d = oiaVar.d(h);
                if (d != -3) {
                    i = d;
                } else {
                    oag oagVar = n36Var.c;
                    m43 m43Var = new m43(oiaVar, n36Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oagVar.a;
                    Map map = (Map) concurrentHashMap.get(oiaVar);
                    fm5 fm5Var = sgg.a;
                    Object obj = map != null ? map.get(fm5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = m43Var.invoke();
                        Object obj2 = concurrentHashMap.get(oiaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(oiaVar, obj2);
                        }
                        ((Map) obj2).put(fm5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(h);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) fs6Var.f).subSequence(0, fs6Var.b).toString();
                    obj3.getClass();
                    fs6Var.m(obj3.lastIndexOf(h, obj3.length() - 1), "Encountered an unknown key '" + h + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (A) {
                nth.a(fs6Var, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean A2 = fs6Var.A();
            if (fs6Var.c()) {
                int i2 = this.a;
                if (i2 != -1 && !A2) {
                    fs6.n(fs6Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (A2) {
                nth.a(fs6Var, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                fs6Var.i(':');
            } else if (i3 != -1) {
                z = fs6Var.A();
            }
            if (fs6Var.c()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = fs6Var.b;
                    if (i4 == -1) {
                        if (z) {
                            fs6.n(fs6Var, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        fs6.n(fs6Var, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                nth.a(fs6Var, "object");
                throw null;
            }
        }
        if (y4gVar != y4g.e) {
            wq wqVar = (wq) fs6Var.c;
            ((int[]) wqVar.d)[wqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        fs6 fs6Var = (fs6) this.d;
        long j = fs6Var.j();
        int i = (int) j;
        if (j == i) {
            return i;
        }
        fs6.n(fs6Var, "Failed to parse int for input '" + j + '\'', 0, 6);
        throw null;
    }

    public final int e(oia oiaVar, int i) {
        oiaVar.getClass();
        return d();
    }

    public final long f() {
        return ((fs6) this.d).j();
    }

    @Override // vk9
    public final void g(wk9 wk9Var) {
        q();
    }

    public final long h(oia oiaVar, int i) {
        oiaVar.getClass();
        return f();
    }

    public final boolean i() {
        boolean z;
        fs6 fs6Var = (fs6) this.d;
        int v = fs6Var.v(fs6Var.z());
        String str = (String) fs6Var.f;
        int length = str.length() - v;
        if (length >= 4 && v != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(v + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || nrg.a(str.charAt(v + 4)) != 0) {
                    fs6Var.b = v + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(oia oiaVar, int i, e46 e46Var, Object obj) {
        oiaVar.getClass();
        e46Var.getClass();
        if (e46Var.d().c() || i()) {
            return l(e46Var);
        }
        return null;
    }

    public final Object k(oia oiaVar, int i, e46 e46Var, Object obj) {
        wq wqVar = (wq) ((fs6) this.d).c;
        oiaVar.getClass();
        e46Var.getClass();
        boolean z = ((y4g) this.c) == y4g.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) wqVar.d;
            int i2 = wqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) wqVar.c)[i2] = ach.b;
            }
        }
        Object l = l(e46Var);
        if (z) {
            int[] iArr2 = (int[]) wqVar.d;
            int i3 = wqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                wqVar.b = i4;
                Object[] objArr = (Object[]) wqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    wqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) wqVar.d, i5);
                    wqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) wqVar.c;
            int i6 = wqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(e46 e46Var) {
        e46Var.getClass();
        try {
            return e46Var.c(this);
        } catch (co7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (inb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new co7(e2.a, e2.getMessage() + " at path: " + ((wq) ((fs6) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((fs6) this.d).k();
    }

    public final String n(oia oiaVar, int i) {
        oiaVar.getClass();
        return m();
    }

    public final void o(oia oiaVar) {
        fs6 fs6Var = (fs6) this.d;
        oiaVar.getClass();
        if (fs6Var.A()) {
            nth.a(fs6Var, "");
            throw null;
        }
        fs6Var.i(((y4g) this.c).b);
        wq wqVar = (wq) fs6Var.c;
        int i = wqVar.b;
        int[] iArr = (int[]) wqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            wqVar.b = i;
        }
        if (i != -1) {
            wqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        dch dchVar = (dch) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        bka bkaVar = dchVar.a;
        ryh.h(bkaVar);
        xjg xjgVar = dchVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                zxh zxhVar = new zxh(sharedPreferences, dchVar, dchVar.c, bundle, str);
                bkaVar.a(new q8b((Object) zxhVar, (byte) 22));
                if (xjgVar == null) {
                    tsh tshVar = new tsh(zxhVar, (byte) 0);
                    xjg.i.b("register callback = %s", tshVar);
                    ryh.e("Must be called from the main thread.");
                    xjgVar.b.add(tshVar);
                    return;
                }
                return;
            }
            return;
        }
        vn2 vn2Var = new vn2(dchVar, dchVar.c, str);
        bkaVar.a(new whe(vn2Var, (byte) 19));
        if (xjgVar != null) {
            tsh tshVar2 = new tsh(vn2Var, (byte) 1);
            xjg.i.b("register callback = %s", tshVar2);
            ryh.e("Must be called from the main thread.");
            xjgVar.b.add(tshVar2);
        }
        if (i != 1) {
        }
        zxh zxhVar2 = new zxh(sharedPreferences, dchVar, dchVar.c, bundle, str);
        bkaVar.a(new q8b((Object) zxhVar2, (byte) 22));
        if (xjgVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                wyh.q(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((wk9) this.d).iterator();
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            fArr[((Integer) xd6Var.a).intValue()] = xd6Var.c();
        }
        ((hn1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            wyh.q(this.a > 0);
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
        int b = uvg.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((wk9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(ygi ygiVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(ygiVar.toString()));
        }
        if (!((fdi) this.d).a(ygiVar)) {
            fdi fdiVar = new fdi(this);
            this.d = fdiVar;
            fdiVar.a(ygiVar);
        }
        return ygiVar.b.getTask();
    }

    public cmi(n36 n36Var, y4g y4gVar, fs6 fs6Var, oia oiaVar) {
        oiaVar.getClass();
        this.b = n36Var;
        this.c = y4gVar;
        this.d = fs6Var;
        this.a = -1;
    }

    public cmi(Context context) {
        this.b = context;
        this.a = -1;
    }
}
