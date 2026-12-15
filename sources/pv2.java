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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pv2 implements f87, a97, o7a, jm0, bua, y81, cob, h0c, xj1, a87, bk, fd9, SuccessContinuation, haa, bh6, fz7, v59, rj4 {
    public static volatile pv2 c;
    public final Object a;
    public static final Object b = new Object();
    public static final vqd d = new vqd(2);

    public pv2(byte b2) {
        switch (b2) {
            case 1:
                ppe ppeVar = ppe.c;
                hle hleVar = new hle(new rne[]{iuf.h, d});
                Charset charset = oie.a;
                this.a = hleVar;
                break;
            case 22:
                this.a = new dab(lic.b);
                break;
            default:
                this.a = new ConcurrentHashMap();
                break;
        }
    }

    public static void P(jp3 jp3Var, ela elaVar) {
        String str = elaVar.a;
        if (str != null) {
            jp3Var.z("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        jp3Var.z("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        jp3Var.z("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        jp3Var.z("Accept", "application/json");
        jp3Var.z("X-CRASHLYTICS-DEVICE-MODEL", elaVar.b);
        String str2 = elaVar.c;
        if (str2 != null) {
            jp3Var.z("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = elaVar.d;
        if (str3 != null) {
            jp3Var.z("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = elaVar.e.c().a;
        if (str4 != null) {
            jp3Var.z("X-CRASHLYTICS-INSTALLATION-ID", str4);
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
        z6f.h(pv2Var);
        return pv2Var;
    }

    public static HashMap U(ela elaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", elaVar.h);
        hashMap.put("display_version", elaVar.g);
        hashMap.put("source", Integer.toString(elaVar.i));
        String str = elaVar.f;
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

    @Override // fz7
    public final void A2(Object obj) {
        v96 v96Var = (v96) obj;
        oi3 oi3Var = (oi3) this.a;
        if (v96Var == null || !oi3Var.s0) {
            return;
        }
        im4.h(oi3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // bua
    public final float B() {
        sw5 sw5Var;
        sw5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return o40.d(9.66f, oh0.h(sw5Var.b), 0);
    }

    @Override // f87
    public final boolean C(h87 h87Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).Q;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((o89) h9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((yt4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // bua
    public final int D() {
        sw5 sw5Var;
        sw5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return sw5Var.d;
    }

    @Override // xj1
    public final View F() {
        return (zxc) this.a;
    }

    @Override // rj4
    public final boolean G() {
        return false;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        q92 q92Var = (q92) this.a;
        q92Var.X(z, i, i2, 0L, false);
        yc7 yc7Var = q92Var.l0;
        if (yc7Var != null) {
            yc7Var.g();
            q92Var.l0 = null;
        }
    }

    @Override // a97
    public final boolean I(h87 h87Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (h87Var != h87Var.k() || !bqVar.P || (callback = bqVar.f.getCallback()) == null || bqVar.a0) {
            return true;
        }
        callback.onMenuOpened(ov7.s1, h87Var);
        return true;
    }

    @Override // a87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.a;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                oy3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // rj4
    public final boolean K() {
        return !((su6) this.a).p.r();
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return vxb.p1(xc0Var.c0, xm0Var.a(xm0Var.e));
    }

    @Override // jm0
    public final int M() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return hp2.f(xc0Var.c0, 553648127, xm0Var.a(xm0Var.c));
    }

    @Override // h0c
    public final void N(boolean z) {
        rxb rxbVar;
        rxb rxbVar2;
        ij1 ij1Var = (ij1) this.a;
        rxbVar = ((e) ij1Var).resourceProvider;
        if (rxbVar instanceof hj1) {
            rxbVar2 = ((e) ij1Var).resourceProvider;
            ij1 ij1Var2 = ((hj1) rxbVar2).a;
            ij1Var2.K = !ij1Var2.K;
            ij1Var2.l1();
            ij1Var2.h1(false);
        }
        ij1Var.c1(a(), false);
        ij1Var.h1(false);
    }

    public final bab Q() {
        Object objectVolatile = cy.a.getObjectVolatile((dab) this.a, dab.e);
        if (objectVolatile == brd.a) {
            objectVolatile = null;
        }
        return (bab) objectVolatile;
    }

    @Override // f87
    public final void R1(h87 h87Var) {
        fv8 fv8Var = ((ActionMenuView) this.a).L;
        if (fv8Var != null) {
            fv8Var.R1(h87Var);
        }
    }

    public final StringBuilder S() {
        y1 y1Var = (y1) this.a;
        if (!(y1Var instanceof m68)) {
            return null;
        }
        StringBuilder sb = ((m68) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final JSONObject V(wo5 wo5Var) {
        String str = (String) this.a;
        int i = wo5Var.b;
        kle kleVar = kle.b;
        kleVar.k("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = wo5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                kleVar.l("Failed to parse settings JSON from ".concat(str), e);
                kleVar.l("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (kleVar.g(6)) {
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
    public final void W(bab babVar) {
        Object obj;
        Object obj2;
        babVar.getClass();
        dab dabVar = (dab) this.a;
        do {
            Object objectVolatile = cy.a.getObjectVolatile(dabVar, dab.e);
            obj = brd.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            bab babVar2 = (bab) obj2;
            if (!(babVar2 instanceof yd9 ? true : by5.a(babVar2, lic.b))) {
                if (!(babVar2 instanceof f93)) {
                    if (!(babVar2 instanceof ql4)) {
                        throw new ks2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (babVar2 != null) {
                    obj = babVar2;
                }
            }
            babVar2 = babVar;
            if (obj2 == null) {
            }
            if (babVar2 != null) {
            }
        } while (!dabVar.d(obj2, obj));
    }

    public final void X(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof nkf) || !concurrentHashMap.containsKey(serviceConnection)) {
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
                if ((ydd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof nkf) {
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

    @Override // h0c
    public final boolean a() {
        rxb rxbVar;
        rxb rxbVar2;
        ij1 ij1Var = (ij1) this.a;
        rxbVar = ((e) ij1Var).resourceProvider;
        if (rxbVar == null) {
            return vxb.I.o();
        }
        rxbVar2 = ((e) ij1Var).resourceProvider;
        return rxbVar2.a();
    }

    @Override // cob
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
        yh3 yh3Var = new yh3(l81Var, f81Var, p81Var2, new r37(l81Var, f81Var, (byte) 10));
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

    @Override // cob
    public final long d(int i) {
        a7f.f(i == 0);
        return 0L;
    }

    @Override // a97
    public final void e(h87 h87Var, boolean z) {
        aq aqVar;
        bq bqVar = (bq) this.a;
        h87 k = h87Var.k();
        int i = 0;
        boolean z2 = k != h87Var;
        if (z2) {
            h87Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        int length = aqVarArr != null ? aqVarArr.length : 0;
        while (true) {
            if (i < length) {
                aqVar = aqVarArr[i];
                if (aqVar != null && aqVar.h == h87Var) {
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

    @Override // cob
    public final List g(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // w59
    public final Object get() {
        return new u74((x59) ((vw5) this.a).a);
    }

    @Override // rj4
    public final float getBlurAngle() {
        return ((su6) this.a).t;
    }

    @Override // rj4
    public final float getBlurExcludeBlurSize() {
        return ((su6) this.a).s;
    }

    @Override // rj4
    public final PointF getBlurExcludePoint() {
        return ((su6) this.a).r;
    }

    @Override // rj4
    public final float getBlurExcludeSize() {
        return ((su6) this.a).q;
    }

    @Override // rj4
    public final int getBlurType() {
        return ((su6) this.a).n;
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        yx yxVar = (yx) this.a;
        return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - r0)) + yxVar.b));
    }

    @Override // rj4
    public final float getContrastValue() {
        return o40.B(((su6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // rj4
    public final float getEnhanceValue() {
        return ((su6) this.a).a / 100.0f;
    }

    @Override // rj4
    public final float getExposureValue() {
        return ((su6) this.a).c / 100.0f;
    }

    @Override // rj4
    public final float getFadeValue() {
        return ((su6) this.a).g / 100.0f;
    }

    @Override // rj4
    public final float getGrainValue() {
        return (((su6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // rj4
    public final float getHighlightsValue() {
        return o40.A(((su6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // rj4
    public final float getSaturationValue() {
        float f = ((su6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // rj4
    public final float getShadowsValue() {
        return o40.A(((su6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // rj4
    public final float getSharpenValue() {
        return o40.B(((su6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // rj4
    public final float getSoftenSkinValue() {
        return ((su6) this.a).b / 100.0f;
    }

    @Override // rj4
    public final int getTintHighlightsColor() {
        return ((su6) this.a).i;
    }

    @Override // rj4
    public final float getTintHighlightsIntensityValue() {
        return ((su6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // rj4
    public final int getTintShadowsColor() {
        return ((su6) this.a).h;
    }

    @Override // rj4
    public final float getTintShadowsIntensityValue() {
        return ((su6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // rj4
    public final float getVignetteValue() {
        return ((su6) this.a).l / 100.0f;
    }

    @Override // rj4
    public final float getWarmthValue() {
        return ((su6) this.a).e / 100.0f;
    }

    @Override // cob
    public final int h() {
        return 1;
    }

    @Override // jm0
    public final int h1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return vxb.p1(xc0Var.c0, xm0Var.a(xm0Var.b));
    }

    @Override // bh6
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        ((d93) this.a).x((u68) eh6Var, j, j2);
    }

    @Override // rj4
    public final ByteBuffer j() {
        su6 su6Var = (su6) this.a;
        su6Var.p.c();
        return (ByteBuffer) su6Var.p.f;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // o7a
    public final void k(boolean z, float f) {
        yx yxVar = (yx) this.a;
        int round = Math.round(((yxVar.c - r6) * f) + yxVar.b);
        if (round != doa.V0) {
            doa.V0 = round;
            SharedPreferences.Editor edit = ij7.e1().edit();
            edit.putInt("iv_font_size", doa.V0);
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

    @Override // bh6
    public final void l(eh6 eh6Var, long j, long j2) {
        long j3;
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = (d93) this.a;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        d93Var.n.getClass();
        d93Var.r.p(zg6Var, u68Var.c);
        u83 u83Var = (u83) u68Var.f;
        u83 u83Var2 = d93Var.J;
        int size = u83Var2 == null ? 0 : u83Var2.l.size();
        long j4 = u83Var.b(0).b;
        int i = 0;
        while (i < size && d93Var.J.b(i).b < j4) {
            i++;
        }
        if (u83Var.d) {
            if (size - i > u83Var.l.size()) {
                zpd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = d93Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || u83Var.h * 1000 > j5) {
                    d93Var.O = 0;
                } else {
                    zpd.f("DashMediaSource", "Loaded stale dynamic manifest: " + u83Var.h + ", " + d93Var.P);
                }
            }
            int i2 = d93Var.O;
            d93Var.O = i2 + 1;
            if (i2 < d93Var.n.v3(u68Var.c)) {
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
        Uri uri = u68Var.b.a;
        synchronized (d93Var.u) {
            uu5 listIterator = d93Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((ni6) listIterator.next()).a)) {
                    if (u83Var.m.isEmpty()) {
                        d93Var.B = wu5.u(new ni6(d7e.a(u68Var.d.c)));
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
                d93Var.N = gmc.W(j5Var.c) - d93Var.M;
                d93Var.z(true);
                return;
            } catch (s68 e) {
                d93Var.y(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            d93Var.A(j5Var, new c93());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            d93Var.A(j5Var, new ktf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            d93Var.w();
        } else {
            d93Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        dg2 dg2Var = (dg2) this.a;
        dg2Var.a.tb(null, dg2Var.e, dg2Var.b, view, 0.0f, 0.0f, ud9Var, false, z, z2, false);
        bm.f3(new pe2(this, (byte) 2));
    }

    @Override // fd9
    public final boolean n() {
        return true;
    }

    @Override // fd9
    public final boolean o() {
        return false;
    }

    @Override // h0c
    public final boolean p() {
        return false;
    }

    @Override // o7a
    public final int p0() {
        yx yxVar = (yx) this.a;
        return yxVar.c - yxVar.b;
    }

    @Override // bua
    public final void q(boolean z) {
        on0 on0Var = ((ju0) this.a).s;
        if (on0Var != null) {
            on0Var.a(z, true);
        }
    }

    @Override // bh6
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = (d93) this.a;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        if (i != 0) {
            ubb ubbVar = u68Var.d;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        d93Var.r.u(new zg6(yg6Var), u68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // xj1
    public final void s(boolean z) {
        ((zxc) this.a).setLanguagePillHidden(z);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        kka kkaVar = (kka) obj;
        vj2 vj2Var = (vj2) this.a;
        if (kkaVar == null) {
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

    @Override // a87
    public final Paint.FontMetricsInt u() {
        return ((b32) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // xj1
    public final void w(RectF rectF) {
        rectF.set(((zxc) this.a).T);
    }

    @Override // fd9
    public final boolean x() {
        return false;
    }

    @Override // y81
    public final void y() {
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

    @Override // bh6
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        ni6 ni6Var;
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = (d93) this.a;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        synchronized (d93Var.u) {
            size = d93Var.B.size();
            uu5 listIterator = d93Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) d93Var.A.get(((ni6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        wg6 wg6Var = new wg6(false, size, i2, 1, 0);
        d93Var.n.getClass();
        xg6 u3 = ohf.u3(wg6Var, qdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = u68Var.b.a;
            synchronized (d93Var.u) {
                uu5 listIterator2 = d93Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        ni6Var = null;
                        break;
                    }
                    ni6Var = (ni6) listIterator2.next();
                    if (uri.equals(ni6Var.a)) {
                        break;
                    }
                }
                if (ni6Var != null) {
                    d93Var.A.put(ni6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (ni6Var != null) {
                d93Var.I.postDelayed(d93Var.w, 0L);
                d93Var.r.s(zg6Var, u68Var.c, iOException, true);
                d93Var.n.getClass();
                return s37.y;
            }
        }
        d93Var.n.getClass();
        long w3 = ohf.w3(qdVar);
        ch6 ch6Var = w3 == -9223372036854775807L ? s37.E : new ch6(0, w3);
        boolean a = ch6Var.a();
        d93Var.r.s(zg6Var, u68Var.c, iOException, !a);
        if (!a) {
            d93Var.n.getClass();
        }
        return ch6Var;
    }

    @Override // o7a
    public final void A() {
    }

    @Override // y81
    public final void dismiss() {
    }

    @Override // fd9
    public final void v() {
    }

    @Override // a87
    public final void L(String str) {
    }

    public /* synthetic */ pv2(Object obj) {
        this.a = obj;
    }

    public pv2(String str, ktf ktfVar) {
        this.a = str;
    }

    public pv2(EditText editText) {
        this.a = new r37(editText, (byte) 23);
    }

    @Override // a87
    public final void E(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // a87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
