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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pv2 implements i87, d97, r7a, jm0, eua, y81, job, o0c, xj1, d87, bk, id9, SuccessContinuation, kaa, dh6, iz7, y59, tj4 {
    public static volatile pv2 c;
    public final Object a;
    public static final Object b = new Object();
    public static final frd d = new frd(2);

    public pv2(byte b2) {
        switch (b2) {
            case 1:
                zpe zpeVar = zpe.c;
                rle rleVar = new rle(new boe[]{suf.h, d});
                Charset charset = yie.a;
                this.a = rleVar;
                break;
            case 22:
                this.a = new gab(sic.b);
                break;
            default:
                this.a = new ConcurrentHashMap();
                break;
        }
    }

    public static void P(lp3 lp3Var, hla hlaVar) {
        String str = hlaVar.a;
        if (str != null) {
            lp3Var.z("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        lp3Var.z("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        lp3Var.z("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        lp3Var.z("Accept", "application/json");
        lp3Var.z("X-CRASHLYTICS-DEVICE-MODEL", hlaVar.b);
        String str2 = hlaVar.c;
        if (str2 != null) {
            lp3Var.z("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = hlaVar.d;
        if (str3 != null) {
            lp3Var.z("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = hlaVar.e.c().a;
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
        j7f.h(pv2Var);
        return pv2Var;
    }

    public static HashMap U(hla hlaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", hlaVar.h);
        hashMap.put("display_version", hlaVar.g);
        hashMap.put("source", Integer.toString(hlaVar.i));
        String str = hlaVar.f;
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

    @Override // iz7
    public final void A2(Object obj) {
        x96 x96Var = (x96) obj;
        pi3 pi3Var = (pi3) this.a;
        if (x96Var == null || !pi3Var.s0) {
            return;
        }
        km4.h(pi3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // eua
    public final float B() {
        uw5 uw5Var;
        uw5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return o40.d(9.66f, oh0.h(uw5Var.b), 0);
    }

    @Override // i87
    public final boolean C(k87 k87Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).Q;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((r89) h9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((au4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // eua
    public final int D() {
        uw5 uw5Var;
        uw5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return uw5Var.d;
    }

    @Override // xj1
    public final View E() {
        return (iyc) this.a;
    }

    @Override // tj4
    public final boolean G() {
        return false;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        q92 q92Var = (q92) this.a;
        q92Var.X(z, i, i2, 0L, false);
        bd7 bd7Var = q92Var.l0;
        if (bd7Var != null) {
            bd7Var.g();
            q92Var.l0 = null;
        }
    }

    @Override // d97
    public final boolean I(k87 k87Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (k87Var != k87Var.k() || !bqVar.P || (callback = bqVar.f.getCallback()) == null || bqVar.a0) {
            return true;
        }
        callback.onMenuOpened(rv7.s1, k87Var);
        return true;
    }

    @Override // d87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.a;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                qy3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // tj4
    public final boolean K() {
        return !((vu6) this.a).p.r();
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return cyb.p1(xc0Var.c0, xm0Var.a(xm0Var.e));
    }

    @Override // jm0
    public final int M() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return hp2.f(xc0Var.c0, 553648127, xm0Var.a(xm0Var.c));
    }

    @Override // o0c
    public final void N(boolean z) {
        yxb yxbVar;
        yxb yxbVar2;
        ij1 ij1Var = (ij1) this.a;
        yxbVar = ((e) ij1Var).resourceProvider;
        if (yxbVar instanceof hj1) {
            yxbVar2 = ((e) ij1Var).resourceProvider;
            ij1 ij1Var2 = ((hj1) yxbVar2).a;
            ij1Var2.K = !ij1Var2.K;
            ij1Var2.l1();
            ij1Var2.h1(false);
        }
        ij1Var.c1(a(), false);
        ij1Var.h1(false);
    }

    public final eab Q() {
        Object objectVolatile = cy.a.getObjectVolatile((gab) this.a, gab.e);
        if (objectVolatile == lrd.a) {
            objectVolatile = null;
        }
        return (eab) objectVolatile;
    }

    @Override // i87
    public final void R1(k87 k87Var) {
        iv8 iv8Var = ((ActionMenuView) this.a).L;
        if (iv8Var != null) {
            iv8Var.R1(k87Var);
        }
    }

    public final StringBuilder S() {
        y1 y1Var = (y1) this.a;
        if (!(y1Var instanceof p68)) {
            return null;
        }
        StringBuilder sb = ((p68) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final JSONObject V(yo5 yo5Var) {
        String str = (String) this.a;
        int i = yo5Var.b;
        ule uleVar = ule.b;
        uleVar.k("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = yo5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                uleVar.l("Failed to parse settings JSON from ".concat(str), e);
                uleVar.l("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (uleVar.g(6)) {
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
    public final void W(eab eabVar) {
        Object obj;
        Object obj2;
        eabVar.getClass();
        gab gabVar = (gab) this.a;
        do {
            Object objectVolatile = cy.a.getObjectVolatile(gabVar, gab.e);
            obj = lrd.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            eab eabVar2 = (eab) obj2;
            if (!(eabVar2 instanceof be9 ? true : dy5.a(eabVar2, sic.b))) {
                if (!(eabVar2 instanceof f93)) {
                    if (!(eabVar2 instanceof sl4)) {
                        throw new ks2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (eabVar2 != null) {
                    obj = eabVar2;
                }
            }
            eabVar2 = eabVar;
            if (obj2 == null) {
            }
            if (eabVar2 != null) {
            }
        } while (!gabVar.d(obj2, obj));
    }

    public final void X(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof xkf) || !concurrentHashMap.containsKey(serviceConnection)) {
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
                if ((hed.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof xkf) {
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

    @Override // o0c
    public final boolean a() {
        yxb yxbVar;
        yxb yxbVar2;
        ij1 ij1Var = (ij1) this.a;
        yxbVar = ((e) ij1Var).resourceProvider;
        if (yxbVar == null) {
            return cyb.I.o();
        }
        yxbVar2 = ((e) ij1Var).resourceProvider;
        return yxbVar2.a();
    }

    @Override // job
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
        yh3 yh3Var = new yh3(l81Var, f81Var, p81Var2, new u37(l81Var, f81Var, (byte) 10));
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

    @Override // job
    public final long d(int i) {
        k7f.f(i == 0);
        return 0L;
    }

    @Override // d97
    public final void e(k87 k87Var, boolean z) {
        aq aqVar;
        bq bqVar = (bq) this.a;
        k87 k = k87Var.k();
        int i = 0;
        boolean z2 = k != k87Var;
        if (z2) {
            k87Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        int length = aqVarArr != null ? aqVarArr.length : 0;
        while (true) {
            if (i < length) {
                aqVar = aqVarArr[i];
                if (aqVar != null && aqVar.h == k87Var) {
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

    @Override // job
    public final List g(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // z59
    public final Object get() {
        return new w74((a69) ((xw5) this.a).a);
    }

    @Override // tj4
    public final float getBlurAngle() {
        return ((vu6) this.a).t;
    }

    @Override // tj4
    public final float getBlurExcludeBlurSize() {
        return ((vu6) this.a).s;
    }

    @Override // tj4
    public final PointF getBlurExcludePoint() {
        return ((vu6) this.a).r;
    }

    @Override // tj4
    public final float getBlurExcludeSize() {
        return ((vu6) this.a).q;
    }

    @Override // tj4
    public final int getBlurType() {
        return ((vu6) this.a).n;
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        yx yxVar = (yx) this.a;
        return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - r0)) + yxVar.b));
    }

    @Override // tj4
    public final float getContrastValue() {
        return o40.B(((vu6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // tj4
    public final float getEnhanceValue() {
        return ((vu6) this.a).a / 100.0f;
    }

    @Override // tj4
    public final float getExposureValue() {
        return ((vu6) this.a).c / 100.0f;
    }

    @Override // tj4
    public final float getFadeValue() {
        return ((vu6) this.a).g / 100.0f;
    }

    @Override // tj4
    public final float getGrainValue() {
        return (((vu6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // tj4
    public final float getHighlightsValue() {
        return o40.A(((vu6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // tj4
    public final float getSaturationValue() {
        float f = ((vu6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // tj4
    public final float getShadowsValue() {
        return o40.A(((vu6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // tj4
    public final float getSharpenValue() {
        return o40.B(((vu6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // tj4
    public final float getSoftenSkinValue() {
        return ((vu6) this.a).b / 100.0f;
    }

    @Override // tj4
    public final int getTintHighlightsColor() {
        return ((vu6) this.a).i;
    }

    @Override // tj4
    public final float getTintHighlightsIntensityValue() {
        return ((vu6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // tj4
    public final int getTintShadowsColor() {
        return ((vu6) this.a).h;
    }

    @Override // tj4
    public final float getTintShadowsIntensityValue() {
        return ((vu6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // tj4
    public final float getVignetteValue() {
        return ((vu6) this.a).l / 100.0f;
    }

    @Override // tj4
    public final float getWarmthValue() {
        return ((vu6) this.a).e / 100.0f;
    }

    @Override // job
    public final int h() {
        return 1;
    }

    @Override // jm0
    public final int h1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return cyb.p1(xc0Var.c0, xm0Var.a(xm0Var.b));
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        ((d93) this.a).x((x68) gh6Var, j, j2);
    }

    @Override // tj4
    public final ByteBuffer j() {
        vu6 vu6Var = (vu6) this.a;
        vu6Var.p.c();
        return (ByteBuffer) vu6Var.p.f;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        yx yxVar = (yx) this.a;
        int round = Math.round(((yxVar.c - r6) * f) + yxVar.b);
        if (round != goa.V0) {
            goa.V0 = round;
            SharedPreferences.Editor edit = lj7.e1().edit();
            edit.putInt("iv_font_size", goa.V0);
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

    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        long j3;
        x68 x68Var = (x68) gh6Var;
        d93 d93Var = (d93) this.a;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        d93Var.n.getClass();
        d93Var.r.p(bh6Var, x68Var.c);
        u83 u83Var = (u83) x68Var.f;
        u83 u83Var2 = d93Var.J;
        int size = u83Var2 == null ? 0 : u83Var2.l.size();
        long j4 = u83Var.b(0).b;
        int i = 0;
        while (i < size && d93Var.J.b(i).b < j4) {
            i++;
        }
        if (u83Var.d) {
            if (size - i > u83Var.l.size()) {
                jqd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = d93Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || u83Var.h * 1000 > j5) {
                    d93Var.O = 0;
                } else {
                    jqd.f("DashMediaSource", "Loaded stale dynamic manifest: " + u83Var.h + ", " + d93Var.P);
                }
            }
            int i2 = d93Var.O;
            d93Var.O = i2 + 1;
            if (i2 < d93Var.n.v3(x68Var.c)) {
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
        Uri uri = x68Var.b.a;
        synchronized (d93Var.u) {
            wu5 listIterator = d93Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((pi6) listIterator.next()).a)) {
                    if (u83Var.m.isEmpty()) {
                        d93Var.B = yu5.u(new pi6(n7e.a(x68Var.d.c)));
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
                d93Var.N = nmc.W(j5Var.c) - d93Var.M;
                d93Var.z(true);
                return;
            } catch (v68 e) {
                d93Var.y(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            d93Var.A(j5Var, new c93());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            d93Var.A(j5Var, new utf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            d93Var.w();
        } else {
            d93Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // id9
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        dg2 dg2Var = (dg2) this.a;
        dg2Var.a.tb(null, dg2Var.e, dg2Var.b, view, 0.0f, 0.0f, xd9Var, false, z, z2, false);
        bm.f3(new pe2(this, (byte) 2));
    }

    @Override // id9
    public final boolean n() {
        return true;
    }

    @Override // id9
    public final boolean o() {
        return false;
    }

    @Override // o0c
    public final boolean p() {
        return false;
    }

    @Override // r7a
    public final int p0() {
        yx yxVar = (yx) this.a;
        return yxVar.c - yxVar.b;
    }

    @Override // eua
    public final void q(boolean z) {
        on0 on0Var = ((ju0) this.a).s;
        if (on0Var != null) {
            on0Var.a(z, true);
        }
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        x68 x68Var = (x68) gh6Var;
        d93 d93Var = (d93) this.a;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        if (i != 0) {
            xbb xbbVar = x68Var.d;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        d93Var.r.u(new bh6(ah6Var), x68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // xj1
    public final void s(boolean z) {
        ((iyc) this.a).setLanguagePillHidden(z);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        nka nkaVar = (nka) obj;
        vj2 vj2Var = (vj2) this.a;
        if (nkaVar == null) {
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
        rectF.set(((iyc) this.a).T);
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

    @Override // d87
    public final Paint.FontMetricsInt x() {
        return ((b32) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // id9
    public final boolean y() {
        return false;
    }

    @Override // dh6
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        pi6 pi6Var;
        x68 x68Var = (x68) gh6Var;
        d93 d93Var = (d93) this.a;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        synchronized (d93Var.u) {
            size = d93Var.B.size();
            wu5 listIterator = d93Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) d93Var.A.get(((pi6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        yg6 yg6Var = new yg6(false, size, i2, 1, 0);
        d93Var.n.getClass();
        zg6 u3 = yhf.u3(yg6Var, qdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = x68Var.b.a;
            synchronized (d93Var.u) {
                wu5 listIterator2 = d93Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        pi6Var = null;
                        break;
                    }
                    pi6Var = (pi6) listIterator2.next();
                    if (uri.equals(pi6Var.a)) {
                        break;
                    }
                }
                if (pi6Var != null) {
                    d93Var.A.put(pi6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (pi6Var != null) {
                d93Var.I.postDelayed(d93Var.w, 0L);
                d93Var.r.s(bh6Var, x68Var.c, iOException, true);
                d93Var.n.getClass();
                return v37.y;
            }
        }
        d93Var.n.getClass();
        long w3 = yhf.w3(qdVar);
        eh6 eh6Var = w3 == -9223372036854775807L ? v37.E : new eh6(0, w3);
        boolean a = eh6Var.a();
        d93Var.r.s(bh6Var, x68Var.c, iOException, !a);
        if (!a) {
            d93Var.n.getClass();
        }
        return eh6Var;
    }

    @Override // r7a
    public final void A() {
    }

    @Override // y81
    public final void dismiss() {
    }

    @Override // id9
    public final void u() {
    }

    @Override // d87
    public final void L(String str) {
    }

    public /* synthetic */ pv2(Object obj) {
        this.a = obj;
    }

    public pv2(String str, utf utfVar) {
        this.a = str;
    }

    public pv2(EditText editText) {
        this.a = new u37(editText, (byte) 23);
    }

    @Override // d87
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // d87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
