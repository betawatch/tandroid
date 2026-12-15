// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.Log;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ud1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public ud1() {
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new PointF(Float.NaN, Float.NaN);
        this.g = new Matrix();
        this.h = new float[2];
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(clb clbVar) {
        this.f = clbVar;
        if (((AtomicReference) this.a).get() == null || ((AtomicBoolean) this.b).get()) {
            return;
        }
        Utilities.e.a((q79) this.h);
        Utilities.e.c((q79) this.h, d());
    }

    public final oka b(int i) {
        oka okaVar = null;
        try {
            if (!dt8.c(2, i)) {
                JSONObject R = ((yi9) this.d).R();
                if (R != null) {
                    oka N2 = ((jv8) this.c).N2(R);
                    f("Loaded cached settings: ", R);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (dt8.c(3, i) || N2.c >= currentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return N2;
                        } catch (Exception e) {
                            okaVar = N2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return okaVar;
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

    public final oka c() {
        return (oka) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((r79) this.d) == null) {
            return 750L;
        }
        int o = hoa.o();
        if (o != 1) {
            return o != 2 ? 800L : 80L;
        }
        return 400L;
    }

    public final void e() {
        this.g = null;
        e41 e41Var = (e41) this.h;
        if (e41Var != null) {
            e41Var.b();
            this.h = null;
        }
    }

    public final void g(Canvas canvas) {
        float[] fArr = (float[]) this.h;
        Matrix matrix = (Matrix) this.g;
        PointF pointF = (PointF) this.f;
        if (Float.isNaN(pointF.x)) {
            canvas.getMatrix(matrix);
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            matrix.mapPoints(fArr);
            pointF.set(fArr[0], fArr[1]);
        }
    }

    public final void h(boolean z) {
        if (((AtomicBoolean) this.b).getAndSet(z) != z) {
            if (!z) {
                Utilities.e.a((q79) this.h);
                Utilities.e.c((q79) this.h, d());
                return;
            }
            Utilities.e.a((q79) this.h);
            if (((r79) this.d) != null) {
                this.d = null;
                bm.f3(new q79(this, (byte) 1));
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        ayb aybVar = (ayb) this.d;
        Context context = (Context) this.a;
        if (!z) {
            e();
            return;
        }
        boolean z2 = ((y31) this.g) == null;
        if (z2) {
            y31 y31Var = new y31(context, aybVar);
            this.g = y31Var;
            y31Var.a.setAutoRepeat(true);
            ((y31) this.g).a.f(R.raw.download_progress, 32, 32, null);
            ((y31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((y31) this.g).b.setText(ii6.a0(null, null, 2131744268, (String) this.e));
            y31 y31Var2 = (y31) this.g;
            c41 c41Var = new c41(aybVar, context, true);
            c41Var.b = new ct0(this, (byte) 24);
            y31Var2.setButton(c41Var);
            e eVar = (e) this.c;
            this.h = eVar != null ? e41.g(eVar, (y31) this.g, -1) : e41.f((FrameLayout) this.b, (y31) this.g, -1);
        }
        if (j2 > 0) {
            ((y31) this.g).c.c(ii6.a0(null, null, 2131744267, bm.j0(Math.min(j, j2), false, false), bm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((e41) this.h).k(true);
        }
    }

    public ud1(e eVar, String str, hxa hxaVar) {
        this.a = eVar.getContext();
        this.b = null;
        this.c = eVar;
        this.d = eVar.getResourceProvider();
        this.e = str;
        this.f = hxaVar;
    }

    public ud1(Context context, hkb hkbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new q79(this, (byte) 0);
        this.c = hkbVar;
        this.e = mj7.s1(glc.t0).P2;
        Utilities.e.b(new xz8((Object) this, (Object) context, (byte) 9));
    }

    public ud1(Context context, ila ilaVar, aff affVar, jv8 jv8Var, yi9 yi9Var, pv2 pv2Var, k93 k93Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.a = context;
        this.b = ilaVar;
        this.c = jv8Var;
        this.d = yi9Var;
        this.e = pv2Var;
        this.f = k93Var;
        atomicReference.set(glf.i0(affVar));
    }

    public ud1(Context context, FrameLayout frameLayout, ayb aybVar, String str, Runnable runnable) {
        this.a = context;
        this.b = frameLayout;
        this.c = null;
        this.d = aybVar;
        this.e = str;
        this.f = runnable;
    }
}
