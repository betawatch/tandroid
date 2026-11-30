// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qkc implements it7, ihb, b94, ac9, vgd, v34, OnCompleteListener, rqd, ncd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public qkc(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 9:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new b08();
                this.c = new h2d();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c(Object obj, Object obj2) {
        boolean z;
        goa goaVar;
        rtd rtdVar;
        goa goaVar2;
        j94 j94Var;
        qx qxVar = (qx) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        evd evdVar = (evd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        evdVar.getClass();
        d96 j = qxVar.j();
        b96 b96Var = j.b;
        b96Var.getClass();
        lue lueVar = evdVar.B;
        j94[] j94VarArr = lueVar == null ? null : lueVar.b;
        if (j94VarArr != null) {
            int length = j94VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    j94Var = null;
                    break;
                }
                j94Var = j94VarArr[r11];
                if ("location_updates_with_callback".equals(j94Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (j94Var != null && j94Var.b() >= 1) {
                z = true;
                goaVar = evdVar.G;
                synchronized (goaVar) {
                    try {
                        try {
                            rtd rtdVar2 = (rtd) evdVar.G.get(b96Var);
                            if (rtdVar2 == null || z) {
                                rtdVar = new rtd(qxVar);
                                evdVar.G.put(b96Var, rtdVar);
                            } else {
                                rtdVar2.U(j);
                                rtdVar = rtdVar2;
                                rtdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(b96Var.a);
                            String str = b96Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                naf nafVar = (naf) evdVar.k();
                                if (rtdVar2 == null) {
                                    rtdVar2 = null;
                                }
                                prd prdVar = new prd(null, taskCompletionSource);
                                Parcel R = nafVar.R();
                                int i = fod.a;
                                R.writeInt(1);
                                int r = a1f.r(R, 20293);
                                a1f.q(R, 1, 4);
                                R.writeInt(2);
                                a1f.f(R, 2, rtdVar2);
                                a1f.f(R, 3, rtdVar);
                                a1f.l(R, 6, sb2);
                                a1f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                fod.c(R, prdVar);
                                nafVar.V(R, 88);
                                goaVar2 = goaVar;
                            } else {
                                naf nafVar2 = (naf) evdVar.k();
                                int i2 = locationRequest.a;
                                goaVar2 = goaVar;
                                long j2 = locationRequest.b;
                                long j3 = locationRequest.c;
                                long j4 = locationRequest.d;
                                long j5 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j6 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.E;
                                pud pudVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                wvd wvdVar = new wvd(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), pudVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                ksd ksdVar = new ksd(taskCompletionSource, rtdVar);
                                int i6 = rtd.c;
                                IInterface queryLocalInterface = rtdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface yefVar = queryLocalInterface instanceof oif ? (oif) queryLocalInterface : new yef(rtdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = ksdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface kpeVar = queryLocalInterface2 instanceof uze ? (uze) queryLocalInterface2 : new kpe(ksdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = nafVar2.R();
                                int i7 = fod.a;
                                R2.writeInt(1);
                                int r2 = a1f.r(R2, 20293);
                                a1f.q(R2, 1, 4);
                                R2.writeInt(1);
                                a1f.k(R2, 2, wvdVar, 0);
                                a1f.f(R2, 5, yefVar.asBinder());
                                a1f.f(R2, 6, kpeVar.asBinder());
                                a1f.l(R2, 8, sb2);
                                a1f.s(R2, r2);
                                nafVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = goaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        goaVar = evdVar.G;
        synchronized (goaVar) {
        }
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        wkc wkcVar = (wkc) this.c;
        i5d i = zjc.i(view, i5dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = wkcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            i5d b = zjc.b(wkcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // v34
    public final /* bridge */ /* synthetic */ v34 a(Class cls, us7 us7Var) {
        ((HashMap) this.b).put(cls, us7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 6:
                nad nadVar = new nad((mb4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                ead eadVar = (ead) ((bbd) obj).k();
                eo eoVar = (eo) this.c;
                Parcel c = eadVar.c();
                s9d.c(c, nadVar);
                s9d.b(c, eoVar);
                eadVar.d(c, 1);
                return;
            case 10:
                c(obj, obj2);
                return;
            default:
                omd omdVar = (omd) this.b;
                String str = (String) this.c;
                yof yofVar = (yof) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vye.j("Not connected to device", omdVar.G == 2);
                ned nedVar = (ned) yofVar.k();
                Parcel R = nedVar.R();
                R.writeString(str);
                nedVar.W(R, 5);
                synchronized (omdVar.t) {
                    if (omdVar.q != null) {
                        taskCompletionSource.setException(ptd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        omdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // ncd
    public final void b(Bitmap bitmap) {
        z9b z9bVar = (z9b) this.b;
        z9bVar.c = bitmap;
        qcf qcfVar = (qcf) this.c;
        qcfVar.l = z9bVar;
        qcfVar.b();
    }

    @Override // vgd
    public final void b0(String str, long j, int i, hgd hgdVar, long j2, long j3) {
        ((ogd) this.c).g = null;
        vgd vgdVar = (vgd) this.b;
        if (vgdVar != null) {
            vgdVar.b0(str, j, i, hgdVar, j2, j3);
        }
    }

    public final synchronized void d(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    bid.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    bid.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = newWakeLock;
                    newWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public final int e(Context context, a15 a15Var) {
        vye.h(context);
        vye.h(a15Var);
        int i = 0;
        if (!a15Var.v()) {
            return 0;
        }
        int i2 = a15Var.i();
        int f = f(i2);
        if (f != -1) {
            return f;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i3);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i3++;
            }
            if (i == -1) {
                i = ((g15) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int f(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void g(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new zn(status));
            }
        }
    }

    public final void h(toe toeVar) {
        try {
            q(toeVar, (zse) this.b);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void i(toe toeVar, int i, long j) {
        try {
            ose oseVar = (ose) ((zse) this.b).g();
            oseVar.b();
            zse.p((zse) oseVar.b, i);
            zse zseVar = (zse) oseVar.a();
            this.b = zseVar;
            if (j != 0) {
                ose oseVar2 = (ose) zseVar.g();
                oseVar2.b();
                zse.r((zse) oseVar2.b, j);
                zseVar = (zse) oseVar2.a();
            }
            q(toeVar, zseVar);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // ihb
    public final /* synthetic */ ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    public final void k(toe toeVar, long j, boolean z) {
        try {
            hoe hoeVar = (hoe) toeVar.g();
            tue tueVar = (tue) toeVar.o().g();
            tueVar.b();
            tve.n((tve) tueVar.b, z);
            hoeVar.b();
            toe.r((toe) hoeVar.b, (tve) tueVar.a());
            toe toeVar2 = (toe) hoeVar.a();
            zse zseVar = (zse) this.b;
            if (j != 0) {
                ose oseVar = (ose) zseVar.g();
                oseVar.b();
                zse.r((zse) oseVar.b, j);
                zseVar = (zse) oseVar.a();
            }
            q(toeVar2, zseVar);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(h2d.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // ihb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
        j2d j2dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        qkc qkcVar = this;
        b08 b08Var = (b08) qkcVar.b;
        b08Var.L(i + i2, bArr);
        b08Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            q2d.d(b08Var);
            while (!TextUtils.isEmpty(b08Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = b08Var.b;
                        String n = b08Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        b08Var.N(i5);
                        if (c2 == 0) {
                            cve.b(new uq9(arrayList2), hhbVar, xt2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(b08Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    kr5.i("A style block was found after the first cue.");
                                    return;
                                }
                                b08Var.n(StandardCharsets.UTF_8);
                                h2d h2dVar = (h2d) qkcVar.c;
                                b08 b08Var2 = h2dVar.a;
                                StringBuilder sb2 = h2dVar.b;
                                sb2.setLength(0);
                                int i6 = b08Var.b;
                                while (!TextUtils.isEmpty(b08Var.n(StandardCharsets.UTF_8))) {
                                }
                                b08Var2.L(b08Var.b, b08Var.a);
                                b08Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    h2d.c(b08Var2);
                                    if (b08Var2.a() >= 5 && "::cue".equals(b08Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = b08Var2.b;
                                        String b = h2d.b(b08Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                b08Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = b08Var2.b;
                                                int i9 = b08Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) b08Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = b08Var2.y((i8 - 1) - b08Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(h2d.b(b08Var2, sb2))) {
                                                i2d i2dVar = new i2d();
                                                i2dVar.a = "";
                                                i2dVar.b = "";
                                                i2dVar.c = Collections.EMPTY_SET;
                                                i2dVar.d = "";
                                                i2dVar.e = str2;
                                                i2dVar.g = z;
                                                i2dVar.i = z;
                                                i2dVar.j = i4;
                                                i2dVar.k = i4;
                                                i2dVar.l = i4;
                                                i2dVar.m = i4;
                                                i2dVar.n = i4;
                                                i2dVar.p = i4;
                                                i2dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = h2d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            i2dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = xec.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        i2dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        i2dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        i2dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        yye.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        i2dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = b08Var2.b;
                                                    str5 = h2d.b(b08Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        b08Var2.N(i11);
                                                        h2d.c(b08Var2);
                                                        String a = h2d.a(b08Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(h2d.b(b08Var2, sb2))) {
                                                            h2d.c(b08Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = b08Var2.b;
                                                                    String b2 = h2d.b(b08Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        b08Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = b08Var2.b;
                                                                String b3 = h2d.b(b08Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        b08Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    i2dVar.f = lm2.a(sb, true);
                                                                    i2dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        i2dVar.h = lm2.a(sb, true);
                                                                        i2dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                i2dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                i2dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            i2dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                i2dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            i2dVar.e = gud.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    i2dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = h2d.d.matcher(gud.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case 37:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            i2dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            i2dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            i2dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            wtb.g();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    i2dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    bid.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            i2dVar.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(i2dVar);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = o2d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = b08Var.n(charset);
                                if (n2 == null) {
                                    j2dVar = null;
                                } else {
                                    Pattern pattern2 = o2d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        j2dVar = o2d.d(null, matcher3, b08Var, arrayList);
                                    } else {
                                        j2dVar = null;
                                        String n3 = b08Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                j2dVar = o2d.d(n2.trim(), matcher4, b08Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (j2dVar != null) {
                                    arrayList2.add(j2dVar);
                                }
                            }
                            qkcVar = this;
                        }
                    }
                }
            }
        } catch (e08 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void m(toe toeVar, int i, long j, boolean z) {
        try {
            ose oseVar = (ose) ((zse) this.b).g();
            oseVar.b();
            zse.p((zse) oseVar.b, i);
            this.b = (zse) oseVar.a();
            hoe hoeVar = (hoe) toeVar.g();
            tue tueVar = (tue) toeVar.o().g();
            tueVar.b();
            tve.n((tve) tueVar.b, z);
            hoeVar.b();
            toe.r((toe) hoeVar.b, (tve) tueVar.a());
            toe toeVar2 = (toe) hoeVar.a();
            zse zseVar = (zse) this.b;
            if (j != 0) {
                ose oseVar2 = (ose) zseVar.g();
                oseVar2.b();
                zse.r((zse) oseVar2.b, j);
                zseVar = (zse) oseVar2.a();
            }
            q(toeVar2, zseVar);
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void n(jre jreVar) {
        try {
            yve t = hwe.t();
            t.c((zse) this.b);
            t.b();
            hwe.p((hwe) t.b, jreVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(nxe nxeVar) {
        try {
            o31 o31Var = (o31) this.c;
            yve t = hwe.t();
            t.c((zse) this.b);
            t.b();
            hwe.r((hwe) t.b, nxeVar);
            o31Var.p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        nd1 nd1Var;
        ekd ekdVar = (ekd) this.b;
        nd1 nd1Var2 = (nd1) this.c;
        px6 px6Var = ekdVar.b;
        mf6 mf6Var = ekd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            mf6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(mf6Var.a, mf6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
                boolean z3 = !z && nd1Var2.y;
                if (px6Var != null || (nd1Var = ekdVar.c) == null) {
                }
                boolean z4 = nd1Var.w;
                boolean z5 = nd1Var.s;
                qx6 qx6Var = new qx6();
                if (Build.VERSION.SDK_INT >= 30) {
                    qx6Var.b = z3;
                    qx6Var.d = z4;
                    qx6Var.c = z5;
                }
                px6.i(new rx6(qx6Var));
                Log.i(mf6Var.a, mf6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(ekdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    mld mldVar = ekdVar.e;
                    vye.h(mldVar);
                    ljd ljdVar = new ljd(mldVar);
                    px6.b();
                    px6.c().f = ljdVar;
                    wcf.a(y8f.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(mf6Var.a, mf6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
        if (z) {
        }
        if (px6Var != null) {
        }
    }

    public final void p(cye cyeVar) {
        if (cyeVar == null) {
            return;
        }
        try {
            yve t = hwe.t();
            t.c((zse) this.b);
            t.b();
            hwe.s((hwe) t.b, cyeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void q(toe toeVar, zse zseVar) {
        if (toeVar == null) {
            return;
        }
        try {
            yve t = hwe.t();
            t.c(zseVar);
            t.b();
            hwe.n((hwe) t.b, toeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void r(tpe tpeVar, zse zseVar) {
        try {
            yve t = hwe.t();
            t.c(zseVar);
            t.b();
            hwe.o((hwe) t.b, tpeVar);
            ((o31) this.c).p((hwe) t.a());
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // ihb
    public final int s() {
        return 1;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        s5d s5dVar = (s5d) this.c;
        s5dVar.c.a(f);
        s5dVar.d.a(f);
        s5dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // vgd
    public final void t0(String str, long j, long j2, long j3) {
        vgd vgdVar = (vgd) this.b;
        if (vgdVar != null) {
            vgdVar.t0(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        es9 es9Var = (es9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : es9Var.d(bundle).onSuccessTask(xo3.d, udd.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // b94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(float f, int i) {
        boolean z;
        s5d s5dVar = (s5d) this.c;
        boolean z2 = true;
        if ((s5dVar.c() == 0.0f && s5dVar.s == 2) || s5dVar.s == 3) {
            s5dVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = s5dVar.x;
            int i3 = s5dVar.w;
            if (i2 != i3) {
                s5dVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                s5dVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        s5dVar.a();
    }

    @Override // ihb
    public final void reset() {
    }

    public /* synthetic */ qkc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ qkc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qkc(Context context, zse zseVar) {
        this.a = (byte) 13;
        o31 o31Var = new o31((byte) 12);
        try {
            y7c.b(context);
            o31Var.c = y7c.a().c(r51.e).a("PLAY_BILLING_LIBRARY", new w34("proto"), new odd());
        } catch (Throwable unused) {
            o31Var.b = true;
        }
        this.c = o31Var;
        this.b = zseVar;
    }

    public qkc(IBinder iBinder) {
        this.a = (byte) 20;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new vud(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qkc(ewd ewdVar) {
        this.a = (byte) 18;
        this.c = new d0f();
        this.b = ewdVar;
        w9f.O3();
    }

    public qkc(g15 g15Var) {
        this.a = (byte) 5;
        this.b = new SparseIntArray();
        vye.h(g15Var);
        this.c = g15Var;
    }

    public /* synthetic */ qkc(byte b, boolean z) {
        this.a = b;
    }

    public qkc(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new AtomicLong(-1L);
                this.b = new mb4(context, mb4.o, new ymb("mlkit:vision"), d15.c);
                break;
            default:
                this.b = context;
                break;
        }
    }

    public qkc(wkc wkcVar) {
        this.a = (byte) 0;
        this.c = wkcVar;
        this.b = new Rect();
    }
}
