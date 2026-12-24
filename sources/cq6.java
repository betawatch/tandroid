// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class cq6 implements l18, qr, ce6, vb1, p9a, i97, qh9, yva, xx5, fj9, bk, gf9, SuccessContinuation, hca, sh6, p08, v79, qj4 {
    public static cq6 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final s6f e = new s6f(1);

    public cq6(byte b) {
        fdf fdfVar;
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
            case 22:
                this.b = new ccb(klc.b);
                break;
            default:
                try {
                    fdfVar = (fdf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    fdfVar = e;
                }
                fdf[] fdfVarArr = {s6f.b, fdfVar};
                xbf xbfVar = new xbf();
                xbfVar.a = fdfVarArr;
                Charset charset = i7f.a;
                this.b = xbfVar;
                break;
        }
    }

    public static cq6 Q() {
        cq6 cq6Var;
        synchronized (c) {
            cq6Var = d;
            if (cq6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                cq6 cq6Var2 = new cq6(handlerThread.getLooper());
                d = cq6Var2;
                cq6Var = cq6Var2;
            }
        }
        return cq6Var;
    }

    public static Task V(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m0c.c(1, new y4e(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override // gf9
    public final boolean B() {
        return false;
    }

    @Override // ce6
    public final void D() {
        ((ud0) this.b).a.invalidate();
    }

    @Override // vb1
    public final String D0() {
        return ((vw0) this.b).j0;
    }

    @Override // i97
    public final void E(int i, int i2, CharSequence charSequence, boolean z) {
        uc1 uc1Var = ((ad1) this.b).f;
        if (uc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sy3.l(spannableStringBuilder, uc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            uc1Var.setText(spannableStringBuilder);
            uc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        l92 l92Var = (l92) this.b;
        l92Var.W(z, i, i2, 0L, false);
        fe7 fe7Var = l92Var.l0;
        if (fe7Var != null) {
            fe7Var.g();
            l92Var.l0 = null;
        }
    }

    @Override // qj4
    public final boolean G() {
        return false;
    }

    @Override // qj4
    public final boolean H() {
        return !((zv6) this.b).p.r();
    }

    @Override // vb1
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override // sh6
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        ej6 ej6Var;
        r88 r88Var = (r88) vh6Var;
        y83 y83Var = (y83) this.b;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        qd qdVar = new qd((Object) iOException, i, (byte) 7);
        synchronized (y83Var.u) {
            size = y83Var.B.size();
            jv5 listIterator = y83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) y83Var.A.get(((ej6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        nh6 nh6Var = new nh6(false, size, i2, 1, 0);
        y83Var.n.getClass();
        oh6 u3 = klf.u3(nh6Var, qdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = r88Var.b.a;
            synchronized (y83Var.u) {
                jv5 listIterator2 = y83Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        ej6Var = null;
                        break;
                    }
                    ej6Var = (ej6) listIterator2.next();
                    if (uri.equals(ej6Var.a)) {
                        break;
                    }
                }
                if (ej6Var != null) {
                    y83Var.A.put(ej6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (ej6Var != null) {
                y83Var.I.postDelayed(y83Var.w, 0L);
                y83Var.r.t(qh6Var, r88Var.c, iOException, true);
                y83Var.n.getClass();
                return b57.y;
            }
        }
        y83Var.n.getClass();
        long w3 = klf.w3(qdVar);
        th6 th6Var = w3 == -9223372036854775807L ? b57.E : new th6(0, w3);
        boolean a = th6Var.a();
        y83Var.r.t(qh6Var, r88Var.c, iOException, !a);
        if (!a) {
            y83Var.n.getClass();
        }
        return th6Var;
    }

    @Override // yva
    public final float L() {
        return o40.d(9.66f, oh0.h(((sk1) this.b).U0), 0);
    }

    public v4 M(int i) {
        return null;
    }

    @Override // yva
    public final int N() {
        sk1 sk1Var = (sk1) this.b;
        return sk1Var.V0 + sk1Var.W0;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = bhdVar.d();
        bq bqVar = (bq) this.b;
        Context context = bqVar.e;
        int d3 = bhdVar.d();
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
                rect.set(bhdVar.b(), bhdVar.d(), bhdVar.c(), bhdVar.a());
                ViewGroup viewGroup = bqVar.K;
                Method method = ywc.a;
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
                WeakHashMap weakHashMap = cvc.a;
                bhd a = vuc.a(viewGroup2);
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
        return cvc.i(view, d2 != d3 ? bhdVar.f(bhdVar.b(), d3, bhdVar.c(), bhdVar.a()) : bhdVar);
    }

    public v4 O(int i) {
        return null;
    }

    public final acb P() {
        Object objectVolatile = cy.a.getObjectVolatile((ccb) this.b, ccb.e);
        if (objectVolatile == hud.c) {
            objectVolatile = null;
        }
        return (acb) objectVolatile;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r2 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        if (r2 == 3) goto L20;
     */
    @Override // p08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                ni3 ni3Var = (ni3) obj2;
                if (((ma6) obj) != null && ni3Var.s0) {
                    nm4.g(ni3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
            default:
                Integer num = (Integer) obj;
                vl4 vl4Var = (vl4) obj2;
                Handler handler = vl4Var.B0;
                gx3 gx3Var = vl4Var.C0;
                handler.removeCallbacks(gx3Var);
                int intValue = num.intValue();
                if (vl4Var.G0 != null) {
                    int i = vl4Var.D0.w;
                    Context n = vl4Var.n();
                    Drawable drawable = null;
                    if (n == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i2 = R.drawable.fingerprint_dialog_fp_icon;
                        if (i != 0 || intValue != 1) {
                            if (i != 1 || intValue != 2) {
                                if (i == 2) {
                                }
                                if (i == 1) {
                                    break;
                                }
                            } else {
                                i2 = R.drawable.fingerprint_dialog_error;
                            }
                        }
                        drawable = n.getDrawable(i2);
                    }
                    if (drawable != null) {
                        vl4Var.G0.setImageDrawable(drawable);
                        if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                            tl4.a(drawable);
                        }
                        vl4Var.D0.w = intValue;
                    }
                }
                int intValue2 = num.intValue();
                TextView textView = vl4Var.H0;
                if (textView != null) {
                    textView.setTextColor(intValue2 == 2 ? vl4Var.E0 : vl4Var.F0);
                }
                handler.postDelayed(gx3Var, 2000L);
                break;
        }
    }

    public final StringBuilder R() {
        y1 y1Var = (y1) this.b;
        if (!(y1Var instanceof j88)) {
            return null;
        }
        StringBuilder sb = ((j88) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public boolean S(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject T() {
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
                        jSONObject = new JSONObject(sp2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        sp2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    sp2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            sp2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            sp2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // fj9
    public final void U(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof li8)) {
            li8 li8Var = (li8) view;
            li8Var.y.c(li8Var);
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
    public final void W(acb acbVar) {
        Object obj;
        Object obj2;
        acbVar.getClass();
        ccb ccbVar = (ccb) this.b;
        do {
            Object objectVolatile = cy.a.getObjectVolatile(ccbVar, ccb.e);
            obj = hud.c;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            acb acbVar2 = (acb) obj2;
            if (!(acbVar2 instanceof zf9 ? true : ry5.a(acbVar2, klc.b))) {
                if (!(acbVar2 instanceof a93)) {
                    if (!(acbVar2 instanceof pl4)) {
                        throw new is2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (acbVar2 != null) {
                    obj = acbVar2;
                }
            }
            acbVar2 = acbVar;
            if (obj2 == null) {
            }
            if (acbVar2 != null) {
            }
        } while (!ccbVar.d(obj2, obj));
    }

    @Override // gf9
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        dg2 dg2Var = (dg2) this.b;
        dg2Var.a.vb(null, dg2Var.e, dg2Var.b, view, 0.0f, 0.0f, vf9Var, false, z, z2, false);
        bm.g3(new pe2(this, (byte) 2));
    }

    @Override // gf9
    public final boolean c() {
        return true;
    }

    @Override // sh6
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        ((y83) this.b).x((r88) vh6Var, j, j2);
    }

    @Override // fj9
    public final void e(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.j1(true);
    }

    @Override // fj9
    public final boolean e0(int i) {
        xv6 N = ((ChatAttachAlertPhotoLayout) this.b).S.N(i);
        return N != null && ChatAttachAlertPhotoLayout.S1.containsKey(Integer.valueOf(N.C));
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        fc7 messageObject;
        fh1 fh1Var = (fh1) this.b;
        HashSet hashSet = fh1Var.r0;
        if ((view instanceof im1) && (messageObject = ((im1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                fh1Var.b1(true);
                fh1Var.P0();
                fh1Var.F.f();
                return;
            }
        }
        fh1Var.N0(view, f, f2);
    }

    @Override // fj9
    public final boolean g(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0;
    }

    @Override // w79
    public final Object get() {
        return new u74((x79) ((kx5) this.b).a);
    }

    @Override // qj4
    public final float getBlurAngle() {
        return ((zv6) this.b).t;
    }

    @Override // qj4
    public final float getBlurExcludeBlurSize() {
        return ((zv6) this.b).s;
    }

    @Override // qj4
    public final PointF getBlurExcludePoint() {
        return ((zv6) this.b).r;
    }

    @Override // qj4
    public final float getBlurExcludeSize() {
        return ((zv6) this.b).q;
    }

    @Override // qj4
    public final int getBlurType() {
        return ((zv6) this.b).n;
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // qj4
    public final float getContrastValue() {
        return o40.B(((zv6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // qj4
    public final float getEnhanceValue() {
        return ((zv6) this.b).a / 100.0f;
    }

    @Override // qj4
    public final float getExposureValue() {
        return ((zv6) this.b).c / 100.0f;
    }

    @Override // qj4
    public final float getFadeValue() {
        return ((zv6) this.b).g / 100.0f;
    }

    @Override // qj4
    public final float getGrainValue() {
        return (((zv6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // qj4
    public final float getHighlightsValue() {
        return o40.A(((zv6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // qj4
    public final float getSaturationValue() {
        float f = ((zv6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // qj4
    public final float getShadowsValue() {
        return o40.A(((zv6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // qj4
    public final float getSharpenValue() {
        return o40.B(((zv6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // qj4
    public final float getSoftenSkinValue() {
        return ((zv6) this.b).b / 100.0f;
    }

    @Override // qj4
    public final int getTintHighlightsColor() {
        return ((zv6) this.b).i;
    }

    @Override // qj4
    public final float getTintHighlightsIntensityValue() {
        return ((zv6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // qj4
    public final int getTintShadowsColor() {
        return ((zv6) this.b).h;
    }

    @Override // qj4
    public final float getTintShadowsIntensityValue() {
        return ((zv6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // qj4
    public final float getVignetteValue() {
        return ((zv6) this.b).l / 100.0f;
    }

    @Override // qj4
    public final float getWarmthValue() {
        return ((zv6) this.b).e / 100.0f;
    }

    @Override // ce6
    public final boolean i() {
        return false;
    }

    @Override // ce6
    public final boolean j(float f) {
        return false;
    }

    @Override // p9a
    public final void l(boolean z, float f) {
        c1c c1cVar = (c1c) ((i01) this.b);
        int i = (int) (p0c.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        p0c.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = c1cVar.f.e;
            lh9 lh9Var = (lh9) themeActivity.b.N(themeActivity.g0);
            if (lh9Var != null) {
                ((wxb) lh9Var.a).setText(wi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (p0c.q * 100.0f))));
            }
            p0c.B(true);
        }
    }

    @Override // sh6
    public final void m(vh6 vh6Var, long j, long j2) {
        long j3;
        r88 r88Var = (r88) vh6Var;
        y83 y83Var = (y83) this.b;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        y83Var.n.getClass();
        y83Var.r.q(qh6Var, r88Var.c);
        p83 p83Var = (p83) r88Var.f;
        p83 p83Var2 = y83Var.J;
        int size = p83Var2 == null ? 0 : p83Var2.l.size();
        long j4 = p83Var.b(0).b;
        int i = 0;
        while (i < size && y83Var.J.b(i).b < j4) {
            i++;
        }
        if (p83Var.d) {
            if (size - i > p83Var.l.size()) {
                rtd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = y83Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || p83Var.h * 1000 > j5) {
                    y83Var.O = 0;
                } else {
                    rtd.f("DashMediaSource", "Loaded stale dynamic manifest: " + p83Var.h + ", " + y83Var.P);
                }
            }
            int i2 = y83Var.O;
            y83Var.O = i2 + 1;
            if (i2 < y83Var.n.v3(r88Var.c)) {
                y83Var.I.postDelayed(y83Var.w, Math.min((y83Var.O - 1) * 1000, 5000));
                return;
            } else {
                y83Var.H = new gn2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        y83Var.J = p83Var;
        y83Var.K &= p83Var.d;
        y83Var.L = j - j2;
        y83Var.M = j;
        y83Var.Q += i;
        Uri uri = r88Var.b.a;
        synchronized (y83Var.u) {
            jv5 listIterator = y83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((ej6) listIterator.next()).a)) {
                    if (p83Var.m.isEmpty()) {
                        y83Var.B = lv5.u(new ej6(tae.a(r88Var.d.c)));
                    } else {
                        y83Var.B = p83Var.m;
                    }
                }
            }
        }
        p83 p83Var3 = y83Var.J;
        if (!p83Var3.d || y83Var.N != j3) {
            y83Var.z(true);
            return;
        }
        oh3 oh3Var = p83Var3.i;
        if (oh3Var == null) {
            y83Var.w();
            return;
        }
        String str = oh3Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                y83Var.N = spc.W(oh3Var.c) - y83Var.M;
                y83Var.z(true);
                return;
            } catch (p88 e2) {
                y83Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            y83Var.A(oh3Var, new x83());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            y83Var.A(oh3Var, new gxf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            y83Var.w();
        } else {
            y83Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // p9a
    public final int m0() {
        return 0;
    }

    @Override // yva
    public final void o(boolean z) {
        Runnable runnable = ((sk1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // vb1
    public final void onDismiss() {
        vw0 vw0Var = (vw0) this.b;
        vw0Var.v("scan_qr_popup_closed", null);
        vw0Var.i0 = false;
    }

    @Override // gf9
    public final boolean p() {
        return false;
    }

    @Override // qj4
    public final ByteBuffer q() {
        zv6 zv6Var = (zv6) this.b;
        zv6Var.p.c();
        return (ByteBuffer) zv6Var.p.f;
    }

    @Override // i97
    public final Paint.FontMetricsInt r() {
        return ((ad1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        nma nmaVar = (nma) obj;
        a57 a57Var = (a57) this.b;
        if (nmaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        l13 l13Var = (l13) a57Var.c;
        g13 g13Var = l13.r;
        l13Var.h();
        l13Var.m.h((w23) l13Var.e.b, null);
        l13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // sh6
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        r88 r88Var = (r88) vh6Var;
        y83 y83Var = (y83) this.b;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        if (i != 0) {
            udb udbVar = r88Var.d;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        y83Var.r.v(new qh6(ph6Var), r88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // vb1
    public final void x(String str) {
        vw0 vw0Var = (vw0) this.b;
        try {
            vw0Var.Q = System.currentTimeMillis();
            vw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            zf4.g(e2, true);
        }
    }

    @Override // p9a
    public final void A() {
    }

    @Override // ce6
    public final void a() {
    }

    @Override // ce6
    public final void n() {
    }

    @Override // gf9
    public final void y() {
    }

    @Override // qr
    public void C(int i) {
    }

    @Override // vb1
    public final void F0(wp7 wp7Var) {
    }

    @Override // i97
    public final void I(String str) {
    }

    @Override // ce6
    public final void h(boolean z) {
    }

    @Override // qr
    public void t(int i) {
    }

    @Override // i97
    public final void k(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }

    @Override // i97
    public final void z(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    public cq6(Looper looper) {
        this.a = (byte) 0;
        yj9 yj9Var = new yj9(looper);
        Looper.getMainLooper();
        this.b = yj9Var;
    }

    public /* synthetic */ cq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cq6(eh4 eh4Var) {
        this.a = (byte) 10;
        this.b = new File((File) eh4Var.c, "com.crashlytics.settings.json");
    }

    public cq6(boolean z) {
        this.a = (byte) 5;
        this.b = new AtomicBoolean(z);
    }

    public cq6(EditText editText) {
        this.a = (byte) 26;
        this.b = new vj2(editText);
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
