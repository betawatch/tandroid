// default package

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e09 {
    public final AtomicReference a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public e09(Context context, o7b o7bVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new b09(this, (byte) 0);
        this.c = o7bVar;
        this.e = rd7.w1(yhf.w0).S2;
        Utilities.e.b(new xo8(this, context, (byte) 28));
    }

    public static void e(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(k8b k8bVar) {
        this.f = k8bVar;
        if (this.a.get() == null || ((AtomicBoolean) this.b).get()) {
            return;
        }
        Utilities.e.a((b09) this.h);
        Utilities.e.c((b09) this.h, d());
    }

    public final laa b(int i) {
        laa laaVar = null;
        try {
            if (!qm8.c(2, i)) {
                JSONObject F = ((t25) this.e).F();
                if (F != null) {
                    laa C0 = ((vm7) this.d).C0(F);
                    e("Loaded cached settings: ", F);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (qm8.c(3, i) || C0.c >= currentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return C0;
                        } catch (Exception e) {
                            laaVar = C0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return laaVar;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final laa c() {
        return (laa) this.a.get();
    }

    public final long d() {
        if (((c09) this.d) == null) {
            return 750L;
        }
        int o = yda.o();
        if (o != 1) {
            return o != 2 ? 800L : 80L;
        }
        return 400L;
    }

    public final void f(boolean z) {
        if (((AtomicBoolean) this.b).getAndSet(z) != z) {
            if (!z) {
                Utilities.e.a((b09) this.h);
                Utilities.e.c((b09) this.h, d());
                return;
            }
            Utilities.e.a((b09) this.h);
            if (((c09) this.d) != null) {
                this.d = null;
                pm.h3(new b09(this, (byte) 1));
            }
        }
    }

    public e09(Context context, fba fbaVar, asi asiVar, vm7 vm7Var, t25 t25Var, qc3 qc3Var, x53 x53Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = fbaVar;
        this.d = vm7Var;
        this.e = t25Var;
        this.f = qc3Var;
        this.g = x53Var;
        atomicReference.set(qii.i(asiVar));
    }
}
