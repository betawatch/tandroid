// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class rk6 implements st7, qr, ht7, m1a, mb1, w37, j99, ona, vs5, hk, w69, SuccessContinuation, e4a, kc6, iz8, xg4 {
    public static rk6 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final qve e = new qve(1);

    public rk6(byte b) {
        d2f d2fVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new w4(this);
                    break;
                } else {
                    this.b = new x4(this);
                    break;
                }
            case 23:
                this.b = new e3b(qbc.b);
                break;
            default:
                try {
                    d2fVar = (d2f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    d2fVar = e;
                }
                d2f[] d2fVarArr = {qve.b, d2fVar};
                v0f v0fVar = new v0f();
                v0fVar.a = d2fVarArr;
                Charset charset = gwe.a;
                this.b = v0fVar;
                break;
        }
    }

    public static rk6 A(int i) {
        Point point = hm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new rk6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new rk6(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new rk6(i2, i3, new int[0]) : new rk6(i3, i2, new int[0]);
    }

    public static Task F(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        yqb.c(1, new ttd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    public static rk6 q() {
        rk6 rk6Var;
        synchronized (c) {
            rk6Var = d;
            if (rk6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                rk6 rk6Var2 = new rk6(handlerThread.getLooper());
                d = rk6Var2;
                rk6Var = rk6Var2;
            }
        }
        return rk6Var;
    }

    @Override // mb1
    public final boolean C(String str, fb1 fb1Var) {
        return false;
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject E() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(po2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        po2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    po2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            po2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            po2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(c3b c3bVar) {
        Object obj;
        Object obj2;
        c3bVar.getClass();
        e3b e3bVar = (e3b) this.b;
        do {
            Object objectVolatile = fy.a.getObjectVolatile(e3bVar, e3b.e);
            obj = djd.c;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            c3b c3bVar2 = (c3b) obj2;
            if (!(c3bVar2 instanceof p79 ? true : pt5.a(c3bVar2, qbc.b))) {
                if (!(c3bVar2 instanceof s73)) {
                    if (!(c3bVar2 instanceof yi4)) {
                        throw new fr2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (c3bVar2 != null) {
                    obj = c3bVar2;
                }
            }
            c3bVar2 = c3bVar;
            if (obj2 == null) {
            }
            if (c3bVar2 != null) {
            }
        } while (!e3bVar.d(obj2, obj));
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = t5dVar.d();
        bq bqVar = (bq) this.b;
        Context context = bqVar.e;
        int d3 = t5dVar.d();
        ActionBarContextView actionBarContextView = bqVar.E;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bqVar.E.getLayoutParams();
            if (bqVar.E.isShown()) {
                if (bqVar.m0 == null) {
                    bqVar.m0 = new Rect();
                    bqVar.n0 = new Rect();
                }
                Rect rect = bqVar.m0;
                Rect rect2 = bqVar.n0;
                rect.set(t5dVar.b(), t5dVar.d(), t5dVar.c(), t5dVar.a());
                ViewGroup viewGroup = bqVar.K;
                Method method = hmc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = bqVar.K;
                WeakHashMap weakHashMap = lkc.a;
                t5d a = ekc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || bqVar.M != null) {
                    View view2 = bqVar.M;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            bqVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    bqVar.M = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    bqVar.K.addView(bqVar.M, -1, layoutParams);
                }
                View view4 = bqVar.M;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = bqVar.M;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!bqVar.R && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                bqVar.E.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = bqVar.M;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return lkc.i(view, d2 != d3 ? t5dVar.f(t5dVar.b(), d3, t5dVar.c(), t5dVar.a()) : t5dVar);
    }

    @Override // kc6
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        s08 s08Var = (s08) nc6Var;
        q73 q73Var = (q73) this.b;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        if (i != 0) {
            v4b v4bVar = s08Var.d;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        q73Var.r.v(new ic6(hc6Var), s08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // w37
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        lc1 lc1Var = ((rc1) this.b).f;
        if (lc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                uw3.l(spannableStringBuilder, lc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            lc1Var.setText(spannableStringBuilder);
            lc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // w69
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        cf2 cf2Var = (cf2) this.b;
        cf2Var.a.wb(null, cf2Var.e, cf2Var.b, view, 0.0f, 0.0f, l79Var, false, z, z2, false);
        hm.c3(new rd2(this, (byte) 2));
    }

    @Override // w69
    public final boolean b() {
        return true;
    }

    @Override // w69
    public final boolean c() {
        return false;
    }

    @Override // ona
    public final float c0() {
        return b10.d(9.66f, fh0.f(((jk1) this.b).U0), 0);
    }

    @Override // kc6
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        vd6 vd6Var;
        s08 s08Var = (s08) nc6Var;
        q73 q73Var = (q73) this.b;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        ee eeVar = new ee((Object) iOException, i, (byte) 8);
        synchronized (q73Var.u) {
            size = q73Var.B.size();
            iq5 listIterator = q73Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) q73Var.A.get(((vd6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        fc6 fc6Var = new fc6(false, size, i2, 1, 0);
        q73Var.n.getClass();
        gc6 u3 = iaf.u3(fc6Var, eeVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = s08Var.b.a;
            synchronized (q73Var.u) {
                iq5 listIterator2 = q73Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        vd6Var = null;
                        break;
                    }
                    vd6Var = (vd6) listIterator2.next();
                    if (uri.equals(vd6Var.a)) {
                        break;
                    }
                }
                if (vd6Var != null) {
                    q73Var.A.put(vd6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (vd6Var != null) {
                q73Var.I.postDelayed(q73Var.w, 0L);
                q73Var.r.s(ic6Var, s08Var.c, iOException, true);
                q73Var.n.getClass();
                return oz6.y;
            }
        }
        q73Var.n.getClass();
        long w3 = iaf.w3(eeVar);
        lc6 lc6Var = w3 == -9223372036854775807L ? oz6.E : new lc6(0, w3);
        boolean a = lc6Var.a();
        q73Var.r.s(ic6Var, s08Var.c, iOException, !a);
        if (!a) {
            q73Var.n.getClass();
        }
        return lc6Var;
    }

    @Override // xg4
    public final ByteBuffer d() {
        nq6 nq6Var = (nq6) this.b;
        nq6Var.p.c();
        return (ByteBuffer) nq6Var.p.f;
    }

    @Override // ht7
    public final void d1(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                CharSequence charSequence = (CharSequence) obj;
                bk0 bk0Var = (bk0) obj2;
                if (charSequence != null) {
                    if (bk0Var.S()) {
                        bk0Var.X(charSequence);
                    }
                    mk0 mk0Var = bk0Var.m0;
                    vl7 vl7Var = mk0Var.q;
                    if (vl7Var == null) {
                        vl7Var = new vl7();
                        mk0Var.q = vl7Var;
                    }
                    mk0.f(vl7Var, null);
                    break;
                }
                break;
            default:
                ch3 ch3Var = (ch3) obj2;
                if (((f56) obj) != null && ch3Var.s0) {
                    qj4.h(ch3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
        }
    }

    @Override // mb1
    public final String e0() {
        return ((qw0) this.b).j0;
    }

    @Override // kc6
    public final void f0(nc6 nc6Var, long j, long j2) {
        long j3;
        s08 s08Var = (s08) nc6Var;
        q73 q73Var = (q73) this.b;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        q73Var.n.getClass();
        q73Var.r.p(ic6Var, s08Var.c);
        h73 h73Var = (h73) s08Var.f;
        h73 h73Var2 = q73Var.J;
        int size = h73Var2 == null ? 0 : h73Var2.l.size();
        long j4 = h73Var.b(0).b;
        int i = 0;
        while (i < size && q73Var.J.b(i).b < j4) {
            i++;
        }
        if (h73Var.d) {
            if (size - i > h73Var.l.size()) {
                rid.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = q73Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || h73Var.h * 1000 > j5) {
                    q73Var.O = 0;
                } else {
                    rid.f("DashMediaSource", "Loaded stale dynamic manifest: " + h73Var.h + ", " + q73Var.P);
                }
            }
            int i2 = q73Var.O;
            q73Var.O = i2 + 1;
            if (i2 < q73Var.n.v3(s08Var.c)) {
                q73Var.I.postDelayed(q73Var.w, Math.min((q73Var.O - 1) * 1000, 5000));
                return;
            } else {
                q73Var.H = new dm2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        q73Var.J = h73Var;
        q73Var.K &= h73Var.d;
        q73Var.L = j - j2;
        q73Var.M = j;
        q73Var.Q += i;
        Uri uri = s08Var.b.a;
        synchronized (q73Var.u) {
            iq5 listIterator = q73Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((vd6) listIterator.next()).a)) {
                    if (h73Var.m.isEmpty()) {
                        q73Var.B = kq5.u(new vd6(kzd.a(s08Var.d.c)));
                    } else {
                        q73Var.B = h73Var.m;
                    }
                }
            }
        }
        h73 h73Var3 = q73Var.J;
        if (!h73Var3.d || q73Var.N != j3) {
            q73Var.z(true);
            return;
        }
        f23 f23Var = h73Var3.i;
        if (f23Var == null) {
            q73Var.w();
            return;
        }
        String str = f23Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                q73Var.N = ifc.W(f23Var.c) - q73Var.M;
                q73Var.z(true);
                return;
            } catch (q08 e2) {
                q73Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            q73Var.A(f23Var, new p73());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            q73Var.A(f23Var, new dmf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            q73Var.w();
        } else {
            q73Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // xg4
    public final boolean g() {
        return false;
    }

    @Override // jz8
    public final Object get() {
        return new c64((kz8) ((a54) this.b).b);
    }

    @Override // xg4
    public final float getBlurAngle() {
        return ((nq6) this.b).t;
    }

    @Override // xg4
    public final float getBlurExcludeBlurSize() {
        return ((nq6) this.b).s;
    }

    @Override // xg4
    public final PointF getBlurExcludePoint() {
        return ((nq6) this.b).r;
    }

    @Override // xg4
    public final float getBlurExcludeSize() {
        return ((nq6) this.b).q;
    }

    @Override // xg4
    public final int getBlurType() {
        return ((nq6) this.b).n;
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 9:
                return null;
            default:
                return " ";
        }
    }

    @Override // xg4
    public final float getContrastValue() {
        return b10.B(((nq6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // xg4
    public final float getEnhanceValue() {
        return ((nq6) this.b).a / 100.0f;
    }

    @Override // xg4
    public final float getExposureValue() {
        return ((nq6) this.b).c / 100.0f;
    }

    @Override // xg4
    public final float getFadeValue() {
        return ((nq6) this.b).g / 100.0f;
    }

    @Override // xg4
    public final float getGrainValue() {
        return (((nq6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // xg4
    public final float getHighlightsValue() {
        return b10.z(((nq6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // xg4
    public final float getSaturationValue() {
        float f = ((nq6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // xg4
    public final float getShadowsValue() {
        return b10.z(((nq6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // xg4
    public final float getSharpenValue() {
        return b10.B(((nq6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // xg4
    public final float getSoftenSkinValue() {
        return ((nq6) this.b).b / 100.0f;
    }

    @Override // xg4
    public final int getTintHighlightsColor() {
        return ((nq6) this.b).i;
    }

    @Override // xg4
    public final float getTintHighlightsIntensityValue() {
        return ((nq6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // xg4
    public final int getTintShadowsColor() {
        return ((nq6) this.b).h;
    }

    @Override // xg4
    public final float getTintShadowsIntensityValue() {
        return ((nq6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // xg4
    public final float getVignetteValue() {
        return ((nq6) this.b).l / 100.0f;
    }

    @Override // xg4
    public final float getWarmthValue() {
        return ((nq6) this.b).e / 100.0f;
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        s67 messageObject;
        wg1 wg1Var = (wg1) this.b;
        HashSet hashSet = wg1Var.r0;
        if ((view instanceof dm1) && (messageObject = ((dm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                wg1Var.a1(true);
                wg1Var.O0();
                wg1Var.F.f();
                return;
            }
        }
        wg1Var.M0(view, f, f2);
    }

    @Override // ona
    public final int h0() {
        jk1 jk1Var = (jk1) this.b;
        return jk1Var.V0 + jk1Var.W0;
    }

    @Override // xg4
    public final boolean i() {
        return !((nq6) this.b).p.r();
    }

    @Override // m1a
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    public v4 k(int i) {
        return null;
    }

    public v4 l(int i) {
        return null;
    }

    @Override // w69
    public final boolean n() {
        return false;
    }

    @Override // m1a
    public final void o(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                yl0.n1 = f;
                rpa rpaVar = ((yl0) obj).l1;
                rpaVar.K();
                rpaVar.M();
                break;
            default:
                prb prbVar = (prb) ((c01) obj);
                int i = (int) (brb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                brb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = prbVar.f.e;
                    e99 e99Var = (e99) themeActivity.b.L(themeActivity.g0);
                    if (e99Var != null) {
                        ((job) e99Var.a).setText(nd6.a0("AutoNightBrightnessInfo", null, 2131753755, Integer.valueOf((int) (brb.q * 100.0f))));
                    }
                    brb.E(true);
                    break;
                }
                break;
        }
    }

    @Override // mb1
    public final void onDismiss() {
        qw0 qw0Var = (qw0) this.b;
        qw0Var.v("scan_qr_popup_closed", null);
        qw0Var.i0 = false;
    }

    public final c3b p() {
        Object objectVolatile = fy.a.getObjectVolatile((e3b) this.b, e3b.e);
        if (objectVolatile == djd.c) {
            objectVolatile = null;
        }
        return (c3b) objectVolatile;
    }

    @Override // w37
    public final Paint.FontMetricsInt p0() {
        return ((rc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // mb1
    public final void s(String str) {
        qw0 qw0Var = (qw0) this.b;
        try {
            qw0Var.Q = System.currentTimeMillis();
            qw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            fd4.g(e2, true);
        }
    }

    @Override // ona
    public final void t(boolean z) {
        Runnable runnable = ((jk1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        aea aeaVar = (aea) obj;
        si2 si2Var = (si2) this.b;
        if (aeaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        d03 d03Var = (d03) si2Var.c;
        yz2 yz2Var = d03.r;
        d03Var.h();
        d03Var.m.h((n13) d03Var.e.b, null);
        d03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // kc6
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        ((q73) this.b).x((s08) nc6Var, j, j2);
    }

    @Override // m1a
    public final void x() {
        switch (this.a) {
            case 9:
                ((yl0) this.b).l1.M();
                break;
        }
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        y82 y82Var = (y82) this.b;
        y82Var.K(z, i, i2, 0L, false);
        r87 r87Var = y82Var.P;
        if (r87Var != null) {
            r87Var.g();
            y82Var.P = null;
        }
    }

    public final StringBuilder z() {
        y1 y1Var = (y1) this.b;
        if (!(y1Var instanceof k08)) {
            return null;
        }
        StringBuilder sb = ((k08) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    private final void B() {
    }

    @Override // w69
    public final void m() {
    }

    @Override // mb1
    public final void L0(jk7 jk7Var) {
    }

    @Override // qr
    public void e(int i) {
    }

    @Override // w37
    public final void e1(String str) {
    }

    @Override // qr
    public void f(int i) {
    }

    @Override // w37
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }

    @Override // w37
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public rk6(Looper looper) {
        this.a = (byte) 0;
        tb9 tb9Var = new tb9(looper);
        Looper.getMainLooper();
        this.b = tb9Var;
    }

    public /* synthetic */ rk6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public rk6(je4 je4Var) {
        this.a = (byte) 12;
        this.b = new File((File) je4Var.c, "com.crashlytics.settings.json");
    }

    public rk6(boolean z) {
        this.a = (byte) 5;
        this.b = new AtomicBoolean(z);
    }

    public rk6(int i, int i2, int[] iArr) {
        this.a = (byte) 7;
        gt5[] gt5VarArr = new gt5[(iArr.length / 2) + 1];
        this.b = gt5VarArr;
        gt5 gt5Var = new gt5(i, i2);
        int i3 = 0;
        gt5VarArr[0] = gt5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((gt5[]) this.b)[i4] = new gt5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public rk6(EditText editText) {
        this.a = (byte) 27;
        this.b = new nz6(editText);
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
