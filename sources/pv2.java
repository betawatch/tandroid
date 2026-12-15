// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pv2 implements j87, e97, s7a, jm0, fua, y81, mob, q0c, xj1, e87, bk, jd9, SuccessContinuation, laa, eh6, jz7, z59, uj4 {
    public static volatile pv2 c;
    public final Object a;
    public static final Object b = new Object();
    public static final hrd d = new hrd(2);

    public pv2(byte b2) {
        switch (b2) {
            case 1:
                bqe bqeVar = bqe.c;
                tle tleVar = new tle(new doe[]{uuf.h, d});
                Charset charset = aje.a;
                this.a = tleVar;
                break;
            case 22:
                this.a = new hab(uic.b);
                break;
            default:
                this.a = new ConcurrentHashMap();
                break;
        }
    }

    public static void P(lp3 lp3Var, ila ilaVar) {
        String str = ilaVar.a;
        if (str != null) {
            lp3Var.z("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        lp3Var.z("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        lp3Var.z("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        lp3Var.z("Accept", "application/json");
        lp3Var.z("X-CRASHLYTICS-DEVICE-MODEL", ilaVar.b);
        String str2 = ilaVar.c;
        if (str2 != null) {
            lp3Var.z("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ilaVar.d;
        if (str3 != null) {
            lp3Var.z("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ilaVar.e.c().a;
        if (str4 != null) {
            lp3Var.z("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static pv2 R() {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new pv2((byte) 0);
                }
            }
        }
        pv2 pv2Var = c;
        l7f.h(pv2Var);
        return pv2Var;
    }

    public static HashMap U(ila ilaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ilaVar.h);
        hashMap.put("display_version", ilaVar.g);
        hashMap.put("source", Integer.toString(ilaVar.i));
        String str = ilaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override // jm0
    public final int A0() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return hp2.f(xc0Var.c0, 352321535, xm0Var.a(xm0Var.d));
    }

    @Override // jz7
    public final void A2(Object obj) {
        y96 y96Var = (y96) obj;
        pi3 pi3Var = (pi3) this.a;
        if (y96Var == null || !pi3Var.s0) {
            return;
        }
        lm4.h(pi3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // fua
    public final float B() {
        vw5 vw5Var;
        vw5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return o40.d(9.66f, oh0.h(vw5Var.b), 0);
    }

    @Override // j87
    public final boolean C(l87 l87Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).Q;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((s89) h9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((bu4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // fua
    public final int D() {
        vw5 vw5Var;
        vw5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return vw5Var.d;
    }

    @Override // xj1
    public final View E() {
        return (kyc) this.a;
    }

    @Override // uj4
    public final boolean G() {
        return false;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        q92 q92Var = (q92) this.a;
        q92Var.X(z, i, i2, 0L, false);
        cd7 cd7Var = q92Var.l0;
        if (cd7Var != null) {
            cd7Var.g();
            q92Var.l0 = null;
        }
    }

    @Override // e97
    public final boolean I(l87 l87Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (l87Var != l87Var.k() || !bqVar.P || (callback = bqVar.f.getCallback()) == null || bqVar.a0) {
            return true;
        }
        callback.onMenuOpened(sv7.s1, l87Var);
        return true;
    }

    @Override // e87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.a;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ry3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // uj4
    public final boolean K() {
        return !((wu6) this.a).p.r();
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return eyb.p1(xc0Var.c0, xm0Var.a(xm0Var.e));
    }

    @Override // jm0
    public final int M() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return hp2.f(xc0Var.c0, 553648127, xm0Var.a(xm0Var.c));
    }

    @Override // q0c
    public final void N(boolean z) {
        ayb aybVar;
        ayb aybVar2;
        ij1 ij1Var = (ij1) this.a;
        aybVar = ((e) ij1Var).resourceProvider;
        if (aybVar instanceof hj1) {
            aybVar2 = ((e) ij1Var).resourceProvider;
            ij1 ij1Var2 = ((hj1) aybVar2).a;
            ij1Var2.K = !ij1Var2.K;
            ij1Var2.l1();
            ij1Var2.h1(false);
        }
        ij1Var.c1(a(), false);
        ij1Var.h1(false);
    }

    public final fab Q() {
        Object objectVolatile = cy.a.getObjectVolatile((hab) this.a, hab.e);
        if (objectVolatile == nrd.a) {
            objectVolatile = null;
        }
        return (fab) objectVolatile;
    }

    @Override // j87
    public final void R1(l87 l87Var) {
        jv8 jv8Var = ((ActionMenuView) this.a).L;
        if (jv8Var != null) {
            jv8Var.R1(l87Var);
        }
    }

    public final StringBuilder S() {
        y1 y1Var = (y1) this.a;
        if (!(y1Var instanceof q68)) {
            return null;
        }
        StringBuilder sb = ((q68) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final JSONObject V(zo5 zo5Var) {
        String str = (String) this.a;
        int i = zo5Var.b;
        wle wleVar = wle.b;
        wleVar.k("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = zo5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                wleVar.l("Failed to parse settings JSON from ".concat(str), e);
                wleVar.l("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (wleVar.g(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(fab fabVar) {
        Object obj;
        Object obj2;
        fabVar.getClass();
        hab habVar = (hab) this.a;
        do {
            Object objectVolatile = cy.a.getObjectVolatile(habVar, hab.e);
            obj = nrd.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            fab fabVar2 = (fab) obj2;
            if (!(fabVar2 instanceof ce9 ? true : ey5.a(fabVar2, uic.b))) {
                if (!(fabVar2 instanceof f93)) {
                    if (!(fabVar2 instanceof tl4)) {
                        throw new ks2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (fabVar2 != null) {
                    obj = fabVar2;
                }
            }
            fabVar2 = fabVar;
            if (obj2 == null) {
            }
            if (fabVar2 != null) {
            }
        } while (!habVar.d(obj2, obj));
    }

    public final void X(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof zkf) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    public final boolean Y(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((jed.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof zkf) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean bindService = context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // q0c
    public final boolean a() {
        ayb aybVar;
        ayb aybVar2;
        ij1 ij1Var = (ij1) this.a;
        aybVar = ((e) ij1Var).resourceProvider;
        if (aybVar == null) {
            return eyb.I.o();
        }
        aybVar2 = ((e) ij1Var).resourceProvider;
        return aybVar2.a();
    }

    @Override // mob
    public final int b(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // y81
    public final void c(f81 f81Var, o81 o81Var, boolean z) {
        HashSet hashSet;
        int i;
        l81 l81Var = (l81) this.a;
        if (f81Var == null) {
            if (o81Var != null) {
                l81Var.e0.i(o81Var);
                l81Var.N.e();
                l81Var.y0();
                return;
            }
            return;
        }
        if (l81Var.e0.j.size() > 0 || z) {
            p81 p81Var = l81Var.e0;
            HashSet hashSet2 = p81Var.j;
            HashSet hashSet3 = p81Var.l;
            long j = f81Var.a;
            SparseArray sparseArray = f81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((g81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        o81 o81Var2 = (o81) obj;
                        if (hashSet2.remove(o81Var2)) {
                            p81Var.k -= o81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((g81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        o81 o81Var3 = (o81) obj2;
                        if (hashSet2.add(o81Var3)) {
                            p81Var.k += o81Var3.c;
                        }
                    }
                }
            }
            p81Var.c();
            l81Var.N.e();
            l81Var.y0();
            return;
        }
        if (l81Var.H <= 0 || l81Var.getParentActivity() == null) {
            return;
        }
        f81Var.getClass();
        p81 p81Var2 = new p81(true);
        SparseArray sparseArray2 = f81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = p81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((g81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((g81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = p81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((g81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = p81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((g81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = p81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((g81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = p81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((o81) arrayList3.get(i6));
            if (((o81) arrayList3.get(i6)).d == 0) {
                p81Var2.r += ((o81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                p81Var2.s += ((o81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((o81) arrayList4.get(i7));
            p81Var2.t += ((o81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((o81) arrayList5.get(i8));
            p81Var2.u += ((o81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((o81) arrayList6.get(i9));
            p81Var2.v += ((o81) arrayList6.get(i9)).c;
        }
        p81Var2.m = true;
        p81Var2.n = true;
        p81Var2.o = true;
        p81Var2.p = true;
        p81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(p81Var2.h, new wa(b2));
        yh3 yh3Var = new yh3(l81Var, f81Var, p81Var2, new v37(l81Var, f81Var, (byte) 10));
        l81Var.a0 = yh3Var;
        l81Var.showDialog(yh3Var);
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // y81
    public final void clear() {
        ((l81) this.a).j0();
    }

    @Override // mob
    public final long d(int i) {
        m7f.f(i == 0);
        return 0L;
    }

    @Override // e97
    public final void e(l87 l87Var, boolean z) {
        aq aqVar;
        bq bqVar = (bq) this.a;
        l87 k = l87Var.k();
        int i = 0;
        boolean z2 = k != l87Var;
        if (z2) {
            l87Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        int length = aqVarArr != null ? aqVarArr.length : 0;
        while (true) {
            if (i < length) {
                aqVar = aqVarArr[i];
                if (aqVar != null && aqVar.h == l87Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                aqVar = null;
                break;
            }
        }
        if (aqVar != null) {
            if (!z2) {
                bqVar.h(aqVar, z);
            } else {
                bqVar.f(aqVar.a, aqVar, k);
                bqVar.h(aqVar, true);
            }
        }
    }

    @Override // mob
    public final List g(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // a69
    public final Object get() {
        return new x74((b69) ((yw5) this.a).a);
    }

    @Override // uj4
    public final float getBlurAngle() {
        return ((wu6) this.a).t;
    }

    @Override // uj4
    public final float getBlurExcludeBlurSize() {
        return ((wu6) this.a).s;
    }

    @Override // uj4
    public final PointF getBlurExcludePoint() {
        return ((wu6) this.a).r;
    }

    @Override // uj4
    public final float getBlurExcludeSize() {
        return ((wu6) this.a).q;
    }

    @Override // uj4
    public final int getBlurType() {
        return ((wu6) this.a).n;
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        yx yxVar = (yx) this.a;
        return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - r0)) + yxVar.b));
    }

    @Override // uj4
    public final float getContrastValue() {
        return o40.B(((wu6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // uj4
    public final float getEnhanceValue() {
        return ((wu6) this.a).a / 100.0f;
    }

    @Override // uj4
    public final float getExposureValue() {
        return ((wu6) this.a).c / 100.0f;
    }

    @Override // uj4
    public final float getFadeValue() {
        return ((wu6) this.a).g / 100.0f;
    }

    @Override // uj4
    public final float getGrainValue() {
        return (((wu6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // uj4
    public final float getHighlightsValue() {
        return o40.A(((wu6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // uj4
    public final float getSaturationValue() {
        float f = ((wu6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // uj4
    public final float getShadowsValue() {
        return o40.A(((wu6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // uj4
    public final float getSharpenValue() {
        return o40.B(((wu6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // uj4
    public final float getSoftenSkinValue() {
        return ((wu6) this.a).b / 100.0f;
    }

    @Override // uj4
    public final int getTintHighlightsColor() {
        return ((wu6) this.a).i;
    }

    @Override // uj4
    public final float getTintHighlightsIntensityValue() {
        return ((wu6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // uj4
    public final int getTintShadowsColor() {
        return ((wu6) this.a).h;
    }

    @Override // uj4
    public final float getTintShadowsIntensityValue() {
        return ((wu6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // uj4
    public final float getVignetteValue() {
        return ((wu6) this.a).l / 100.0f;
    }

    @Override // uj4
    public final float getWarmthValue() {
        return ((wu6) this.a).e / 100.0f;
    }

    @Override // mob
    public final int h() {
        return 1;
    }

    @Override // jm0
    public final int h1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return eyb.p1(xc0Var.c0, xm0Var.a(xm0Var.b));
    }

    @Override // eh6
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        ((d93) this.a).x((y68) hh6Var, j, j2);
    }

    @Override // uj4
    public final ByteBuffer j() {
        wu6 wu6Var = (wu6) this.a;
        wu6Var.p.c();
        return (ByteBuffer) wu6Var.p.f;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // s7a
    public final void k(boolean z, float f) {
        yx yxVar = (yx) this.a;
        int round = Math.round(((yxVar.c - r6) * f) + yxVar.b);
        if (round != hoa.V0) {
            hoa.V0 = round;
            SharedPreferences.Editor edit = mj7.e1().edit();
            edit.putInt("iv_font_size", hoa.V0);
            edit.commit();
            yxVar.f.v0[0].getAdapter().E.clear();
            o oVar = yxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                ay ayVar = oVar.v0[i].c;
                ArrayList arrayList = ayVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(ayVar.M);
                Utilities.e.c(ayVar.M, 100L);
            }
            yxVar.invalidate();
        }
    }

    @Override // eh6
    public final void l(hh6 hh6Var, long j, long j2) {
        long j3;
        y68 y68Var = (y68) hh6Var;
        d93 d93Var = (d93) this.a;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        d93Var.n.getClass();
        d93Var.r.p(ch6Var, y68Var.c);
        u83 u83Var = (u83) y68Var.f;
        u83 u83Var2 = d93Var.J;
        int size = u83Var2 == null ? 0 : u83Var2.l.size();
        long j4 = u83Var.b(0).b;
        int i = 0;
        while (i < size && d93Var.J.b(i).b < j4) {
            i++;
        }
        if (u83Var.d) {
            if (size - i > u83Var.l.size()) {
                lqd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = d93Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || u83Var.h * 1000 > j5) {
                    d93Var.O = 0;
                } else {
                    lqd.f("DashMediaSource", "Loaded stale dynamic manifest: " + u83Var.h + ", " + d93Var.P);
                }
            }
            int i2 = d93Var.O;
            d93Var.O = i2 + 1;
            if (i2 < d93Var.n.v3(y68Var.c)) {
                d93Var.I.postDelayed(d93Var.w, Math.min((d93Var.O - 1) * 1000, 5000));
                return;
            } else {
                d93Var.H = new in2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        d93Var.J = u83Var;
        d93Var.K &= u83Var.d;
        d93Var.L = j - j2;
        d93Var.M = j;
        d93Var.Q += i;
        Uri uri = y68Var.b.a;
        synchronized (d93Var.u) {
            xu5 listIterator = d93Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((qi6) listIterator.next()).a)) {
                    if (u83Var.m.isEmpty()) {
                        d93Var.B = zu5.u(new qi6(p7e.a(y68Var.d.c)));
                    } else {
                        d93Var.B = u83Var.m;
                    }
                }
            }
        }
        u83 u83Var3 = d93Var.J;
        if (!u83Var3.d || d93Var.N != j3) {
            d93Var.z(true);
            return;
        }
        j5 j5Var = u83Var3.i;
        if (j5Var == null) {
            d93Var.w();
            return;
        }
        String str = j5Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                d93Var.N = pmc.W(j5Var.c) - d93Var.M;
                d93Var.z(true);
                return;
            } catch (w68 e) {
                d93Var.y(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            d93Var.A(j5Var, new c93());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            d93Var.A(j5Var, new wtf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            d93Var.w();
        } else {
            d93Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // jd9
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        dg2 dg2Var = (dg2) this.a;
        dg2Var.a.tb(null, dg2Var.e, dg2Var.b, view, 0.0f, 0.0f, yd9Var, false, z, z2, false);
        bm.f3(new pe2(this, (byte) 2));
    }

    @Override // jd9
    public final boolean n() {
        return true;
    }

    @Override // jd9
    public final boolean o() {
        return false;
    }

    @Override // q0c
    public final boolean p() {
        return false;
    }

    @Override // s7a
    public final int p0() {
        yx yxVar = (yx) this.a;
        return yxVar.c - yxVar.b;
    }

    @Override // fua
    public final void q(boolean z) {
        on0 on0Var = ((ju0) this.a).s;
        if (on0Var != null) {
            on0Var.a(z, true);
        }
    }

    @Override // eh6
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        y68 y68Var = (y68) hh6Var;
        d93 d93Var = (d93) this.a;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        if (i != 0) {
            ybb ybbVar = y68Var.d;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        d93Var.r.u(new ch6(bh6Var), y68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // xj1
    public final void s(boolean z) {
        ((kyc) this.a).setLanguagePillHidden(z);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        oka okaVar = (oka) obj;
        vj2 vj2Var = (vj2) this.a;
        if (okaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        o13 o13Var = (o13) vj2Var.c;
        j13 j13Var = o13.r;
        o13Var.h();
        o13Var.m.h((y23) o13Var.e.b, null);
        o13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // xj1
    public final void v(RectF rectF) {
        rectF.set(((kyc) this.a).T);
    }

    @Override // y81
    public final void w() {
        l81 l81Var = (l81) this.a;
        p81 p81Var = l81Var.e0;
        if (p81Var == null || p81Var.j.size() <= 0) {
            return;
        }
        l81Var.e0.d();
        x71 x71Var = l81Var.N;
        if (x71Var != null) {
            x71Var.f(false);
            l81Var.N.e();
        }
    }

    @Override // e87
    public final Paint.FontMetricsInt x() {
        return ((b32) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // jd9
    public final boolean y() {
        return false;
    }

    @Override // eh6
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        qi6 qi6Var;
        y68 y68Var = (y68) hh6Var;
        d93 d93Var = (d93) this.a;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        synchronized (d93Var.u) {
            size = d93Var.B.size();
            xu5 listIterator = d93Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) d93Var.A.get(((qi6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        zg6 zg6Var = new zg6(false, size, i2, 1, 0);
        d93Var.n.getClass();
        ah6 u3 = aif.u3(zg6Var, qdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = y68Var.b.a;
            synchronized (d93Var.u) {
                xu5 listIterator2 = d93Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        qi6Var = null;
                        break;
                    }
                    qi6Var = (qi6) listIterator2.next();
                    if (uri.equals(qi6Var.a)) {
                        break;
                    }
                }
                if (qi6Var != null) {
                    d93Var.A.put(qi6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (qi6Var != null) {
                d93Var.I.postDelayed(d93Var.w, 0L);
                d93Var.r.s(ch6Var, y68Var.c, iOException, true);
                d93Var.n.getClass();
                return w37.y;
            }
        }
        d93Var.n.getClass();
        long w3 = aif.w3(qdVar);
        fh6 fh6Var = w3 == -9223372036854775807L ? w37.E : new fh6(0, w3);
        boolean a = fh6Var.a();
        d93Var.r.s(ch6Var, y68Var.c, iOException, !a);
        if (!a) {
            d93Var.n.getClass();
        }
        return fh6Var;
    }

    @Override // s7a
    public final void A() {
    }

    @Override // y81
    public final void dismiss() {
    }

    @Override // jd9
    public final void u() {
    }

    @Override // e87
    public final void L(String str) {
    }

    public /* synthetic */ pv2(Object obj) {
        this.a = obj;
    }

    public pv2(String str, wtf wtfVar) {
        this.a = str;
    }

    public pv2(EditText editText) {
        this.a = new v37(editText, (byte) 23);
    }

    @Override // e87
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // e87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // jd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
