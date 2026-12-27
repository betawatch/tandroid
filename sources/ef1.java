// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.Log;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ef1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ef1(Context context, wsb wsbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new af9(this, (byte) 0);
        this.d = wsbVar;
        this.a = wp7.w1(aee.w0).S2;
        Utilities.e.b(new s39(this, context, (byte) 23));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(stb stbVar) {
        this.f = stbVar;
        if (((AtomicReference) this.b).get() == null || ((AtomicBoolean) this.c).get()) {
            return;
        }
        Utilities.e.a((af9) this.h);
        Utilities.e.c((af9) this.h, d());
    }

    public final xsa b(int i) {
        xsa xsaVar = null;
        try {
            if (!g09.c(2, i)) {
                JSONObject J = ((vv6) this.e).J();
                if (J != null) {
                    xsa r2 = ((d79) this.d).r2(J);
                    f("Loaded cached settings: ", J);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (g09.c(3, i) || r2.c >= currentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return r2;
                        } catch (Exception e) {
                            xsaVar = r2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return xsaVar;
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

    public final xsa c() {
        return (xsa) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((bf9) this.e) == null) {
            return 750L;
        }
        int o = pwa.o();
        if (o != 1) {
            return o != 2 ? 800L : 80L;
        }
        return 400L;
    }

    public final void e() {
        this.g = null;
        p51 p51Var = (p51) this.h;
        if (p51Var != null) {
            p51Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (!z) {
                Utilities.e.a((af9) this.h);
                Utilities.e.c((af9) this.h, d());
                return;
            }
            Utilities.e.a((af9) this.h);
            if (((bf9) this.e) != null) {
                this.e = null;
                an.h3(new af9(this, (byte) 1));
            }
        }
    }

    public final void h(long j, long j2, boolean z) {
        bqd bqdVar = (bqd) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        boolean z2 = ((j51) this.g) == null;
        if (z2) {
            j51 j51Var = new j51(context, bqdVar);
            this.g = j51Var;
            j51Var.a.setAutoRepeat(true);
            ((j51) this.g).a.f(R.raw.download_progress, 32, 32, null);
            ((j51) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((j51) this.g).b.setText(oo6.a0(null, null, 2131744161, (String) this.a));
            j51 j51Var2 = (j51) this.g;
            n51 n51Var = new n51(bqdVar, context, true);
            n51Var.b = new lu0(this, (byte) 25);
            j51Var2.setButton(n51Var);
            e eVar = (e) this.d;
            this.h = eVar != null ? p51.g(eVar, (j51) this.g, -1) : p51.f((FrameLayout) this.c, (j51) this.g, -1);
        }
        if (j2 > 0) {
            ((j51) this.g).c.c(oo6.a0(null, null, 2131744160, an.j0(Math.min(j, j2), false, false), an.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((p51) this.h).k(true);
        }
    }

    public ef1(e eVar, String str, xab xabVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = xabVar;
    }

    public ef1(Context context, FrameLayout frameLayout, bqd bqdVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = bqdVar;
        this.a = str;
        this.f = runnable;
    }

    public ef1(Context context, rta rtaVar, jgg jggVar, d79 d79Var, vv6 vv6Var, ei3 ei3Var, lb3 lb3Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = rtaVar;
        this.d = d79Var;
        this.e = vv6Var;
        this.a = ei3Var;
        this.f = lb3Var;
        atomicReference.set(m9h.D1(jggVar));
    }
}
