// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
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
import android.text.style.CharacterStyle;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nmb implements vc2, st7, shb, v94, kc9, hhd, r44, OnCompleteListener, drd, zcd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public nmb(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 11:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new n08();
                this.c = new r2d();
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
        poa poaVar;
        dud dudVar;
        poa poaVar2;
        da4 da4Var;
        ry ryVar = (ry) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        rvd rvdVar = (rvd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        rvdVar.getClass();
        y96 j = ryVar.j();
        w96 w96Var = j.b;
        w96Var.getClass();
        xue xueVar = rvdVar.B;
        da4[] da4VarArr = xueVar == null ? null : xueVar.b;
        if (da4VarArr != null) {
            int length = da4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    da4Var = null;
                    break;
                }
                da4Var = da4VarArr[r11];
                if ("location_updates_with_callback".equals(da4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (da4Var != null && da4Var.b() >= 1) {
                z = true;
                poaVar = rvdVar.G;
                synchronized (poaVar) {
                    try {
                        try {
                            dud dudVar2 = (dud) rvdVar.G.get(w96Var);
                            if (dudVar2 == null || z) {
                                dudVar = new dud(ryVar);
                                rvdVar.G.put(w96Var, dudVar);
                            } else {
                                dudVar2.U(j);
                                dudVar = dudVar2;
                                dudVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(w96Var.a);
                            String str = w96Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                zaf zafVar = (zaf) rvdVar.k();
                                if (dudVar2 == null) {
                                    dudVar2 = null;
                                }
                                bsd bsdVar = new bsd(null, taskCompletionSource);
                                Parcel R = zafVar.R();
                                int i = rod.a;
                                R.writeInt(1);
                                int r = m1f.r(R, 20293);
                                m1f.q(R, 1, 4);
                                R.writeInt(2);
                                m1f.f(R, 2, dudVar2);
                                m1f.f(R, 3, dudVar);
                                m1f.l(R, 6, sb2);
                                m1f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                rod.c(R, bsdVar);
                                zafVar.V(R, 88);
                                poaVar2 = poaVar;
                            } else {
                                zaf zafVar2 = (zaf) rvdVar.k();
                                int i2 = locationRequest.a;
                                poaVar2 = poaVar;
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
                                bvd bvdVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                kwd kwdVar = new kwd(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), bvdVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                wsd wsdVar = new wsd(taskCompletionSource, dudVar);
                                int i6 = dud.c;
                                IInterface queryLocalInterface = dudVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface kffVar = queryLocalInterface instanceof ajf ? (ajf) queryLocalInterface : new kff(dudVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = wsdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface wpeVar = queryLocalInterface2 instanceof g0f ? (g0f) queryLocalInterface2 : new wpe(wsdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = zafVar2.R();
                                int i7 = rod.a;
                                R2.writeInt(1);
                                int r2 = m1f.r(R2, 20293);
                                m1f.q(R2, 1, 4);
                                R2.writeInt(1);
                                m1f.k(R2, 2, kwdVar, 0);
                                m1f.f(R2, 5, kffVar.asBinder());
                                m1f.f(R2, 6, wpeVar.asBinder());
                                m1f.l(R2, 8, sb2);
                                m1f.s(R2, r2);
                                zafVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = poaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        poaVar = rvdVar.G;
        synchronized (poaVar) {
        }
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        d6d d6dVar = (d6d) this.c;
        d6dVar.c.a(f);
        d6dVar.d.a(f);
        d6dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void C(oye oyeVar) {
        if (oyeVar == null) {
            return;
        }
        try {
            kwe t = twe.t();
            t.c((lte) this.b);
            t.b();
            twe.s((twe) t.b, oyeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(fpe fpeVar, lte lteVar) {
        if (fpeVar == null) {
            return;
        }
        try {
            kwe t = twe.t();
            t.c(lteVar);
            t.b();
            twe.n((twe) t.b, fpeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public final void I(fqe fqeVar, lte lteVar) {
        try {
            kwe t = twe.t();
            t.c(lteVar);
            t.b();
            twe.o((twe) t.b, fqeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(r2d.b(r11, r6)) == false) goto L58;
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
    @Override // shb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(byte[] bArr, int i, int i2, rhb rhbVar, tu2 tu2Var) {
        t2d t2dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        nmb nmbVar = this;
        n08 n08Var = (n08) nmbVar.b;
        n08Var.L(i + i2, bArr);
        n08Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            a3d.d(n08Var);
            while (!TextUtils.isEmpty(n08Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = n08Var.b;
                        String n = n08Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        n08Var.N(i5);
                        if (c2 == 0) {
                            rve.b(new gq9(arrayList2), rhbVar, tu2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(n08Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    no5.i("A style block was found after the first cue.");
                                    return;
                                }
                                n08Var.n(StandardCharsets.UTF_8);
                                r2d r2dVar = (r2d) nmbVar.c;
                                n08 n08Var2 = r2dVar.a;
                                StringBuilder sb2 = r2dVar.b;
                                sb2.setLength(0);
                                int i6 = n08Var.b;
                                while (!TextUtils.isEmpty(n08Var.n(StandardCharsets.UTF_8))) {
                                }
                                n08Var2.L(n08Var.b, n08Var.a);
                                n08Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    r2d.c(n08Var2);
                                    if (n08Var2.a() >= 5 && "::cue".equals(n08Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = n08Var2.b;
                                        String b = r2d.b(n08Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                n08Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = n08Var2.b;
                                                int i9 = n08Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) n08Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = n08Var2.y((i8 - 1) - n08Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(r2d.b(n08Var2, sb2))) {
                                                s2d s2dVar = new s2d();
                                                s2dVar.a = "";
                                                s2dVar.b = "";
                                                s2dVar.c = Collections.EMPTY_SET;
                                                s2dVar.d = "";
                                                s2dVar.e = str2;
                                                s2dVar.g = z;
                                                s2dVar.i = z;
                                                s2dVar.j = i4;
                                                s2dVar.k = i4;
                                                s2dVar.l = i4;
                                                s2dVar.m = i4;
                                                s2dVar.n = i4;
                                                s2dVar.p = i4;
                                                s2dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = r2d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            s2dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = ifc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        s2dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        s2dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        s2dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        kze.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        s2dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = n08Var2.b;
                                                    str5 = r2d.b(n08Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        n08Var2.N(i11);
                                                        r2d.c(n08Var2);
                                                        String a = r2d.a(n08Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(r2d.b(n08Var2, sb2))) {
                                                            r2d.c(n08Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = n08Var2.b;
                                                                    String b2 = r2d.b(n08Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        n08Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = n08Var2.b;
                                                                String b3 = r2d.b(n08Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        n08Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    s2dVar.f = jn2.a(sb, true);
                                                                    s2dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        s2dVar.h = jn2.a(sb, true);
                                                                        s2dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                s2dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                s2dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            s2dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                s2dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            s2dVar.e = wud.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    s2dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = r2d.d.matcher(wud.c(sb));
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
                                                                                            s2dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            s2dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            s2dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            okb.c();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    s2dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    rid.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            s2dVar.l = 1;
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
                                                    arrayList3.add(s2dVar);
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
                                Pattern pattern = y2d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = n08Var.n(charset);
                                if (n2 == null) {
                                    t2dVar = null;
                                } else {
                                    Pattern pattern2 = y2d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        t2dVar = y2d.d(null, matcher3, n08Var, arrayList);
                                    } else {
                                        t2dVar = null;
                                        String n3 = n08Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                t2dVar = y2d.d(n2.trim(), matcher4, n08Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (t2dVar != null) {
                                    arrayList2.add(t2dVar);
                                }
                            }
                            nmbVar = this;
                        }
                    }
                }
            }
        } catch (q08 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // vc2
    public final boolean L1(long j) {
        return ((tmb) this.c).s;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        hlc hlcVar = (hlc) this.c;
        t5d i = lkc.i(view, t5dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = hlcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            t5d b = lkc.b(hlcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // shb
    public final int V() {
        return 1;
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // v94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(float f, int i) {
        boolean z;
        d6d d6dVar = (d6d) this.c;
        boolean z2 = true;
        if ((d6dVar.c() == 0.0f && d6dVar.s == 2) || d6dVar.s == 3) {
            d6dVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = d6dVar.x;
            int i3 = d6dVar.w;
            if (i2 != i3) {
                d6dVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                d6dVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        d6dVar.a();
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // r44
    public final /* bridge */ /* synthetic */ r44 a(Class cls, et7 et7Var) {
        ((HashMap) this.b).put(cls, et7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 8:
                zad zadVar = new zad((tb4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                qad qadVar = (qad) ((nbd) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = qadVar.c();
                ead.c(c, zadVar);
                ead.b(c, fpVar);
                qadVar.d(c, 1);
                return;
            case 12:
                c(obj, obj2);
                return;
            default:
                and andVar = (and) this.b;
                String str = (String) this.c;
                kpf kpfVar = (kpf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                hze.j("Not connected to device", andVar.G == 2);
                zed zedVar = (zed) kpfVar.k();
                Parcel R = zedVar.R();
                R.writeString(str);
                zedVar.W(R, 5);
                synchronized (andVar.t) {
                    if (andVar.q != null) {
                        taskCompletionSource.setException(gud.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        andVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // vc2
    public final boolean b() {
        return false;
    }

    @Override // hhd
    public final void b0(String str, long j, int i, tgd tgdVar, long j2, long j3) {
        ((ahd) this.c).g = null;
        hhd hhdVar = (hhd) this.b;
        if (hhdVar != null) {
            hhdVar.b0(str, j, i, tgdVar, j2, j3);
        }
    }

    @Override // vc2
    public final boolean c0() {
        return false;
    }

    public final View e(int i, int i2, int i3, int i4) {
        vjc vjcVar = (vjc) this.c;
        wjc wjcVar = (wjc) this.b;
        int A = wjcVar.A();
        int I = wjcVar.I();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View Q = wjcVar.Q(i);
            int r = wjcVar.r(Q);
            int U = wjcVar.U(Q);
            vjcVar.b = A;
            vjcVar.c = I;
            vjcVar.d = r;
            vjcVar.e = U;
            if (i3 != 0) {
                vjcVar.a = i3;
                if (vjcVar.a()) {
                    return Q;
                }
            }
            if (i4 != 0) {
                vjcVar.a = i4;
                if (vjcVar.a()) {
                    view = Q;
                }
            }
            i += i5;
        }
        return view;
    }

    public final boolean f(View view) {
        vjc vjcVar = (vjc) this.c;
        wjc wjcVar = (wjc) this.b;
        int A = wjcVar.A();
        int I = wjcVar.I();
        int r = wjcVar.r(view);
        int U = wjcVar.U(view);
        vjcVar.b = A;
        vjcVar.c = I;
        vjcVar.d = r;
        vjcVar.e = U;
        vjcVar.a = 24579;
        return vjcVar.a();
    }

    @Override // zcd
    public final void g(Bitmap bitmap) {
        ufb ufbVar = (ufb) this.b;
        ufbVar.c = bitmap;
        cdf cdfVar = (cdf) this.c;
        cdfVar.l = ufbVar;
        cdfVar.b();
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    public final synchronized void j(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    rid.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    rid.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override // shb
    public final /* synthetic */ ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    public final int n(Context context, w15 w15Var) {
        hze.h(context);
        hze.h(w15Var);
        int i = 0;
        if (!w15Var.v()) {
            return 0;
        }
        int i2 = w15Var.i();
        int o = o(i2);
        if (o != -1) {
            return o;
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
                i = ((b25) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int o(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        me1 me1Var;
        qkd qkdVar = (qkd) this.b;
        me1 me1Var2 = (me1) this.c;
        iy6 iy6Var = qkdVar.b;
        hg6 hg6Var = qkd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            hg6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(hg6Var.a, hg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
                boolean z3 = !z && me1Var2.y;
                if (iy6Var != null || (me1Var = qkdVar.c) == null) {
                }
                boolean z4 = me1Var.w;
                boolean z5 = me1Var.s;
                jy6 jy6Var = new jy6();
                if (Build.VERSION.SDK_INT >= 30) {
                    jy6Var.b = z3;
                    jy6Var.d = z4;
                    jy6Var.c = z5;
                }
                iy6.i(new ky6(jy6Var));
                Log.i(hg6Var.a, hg6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(qkdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    yld yldVar = qkdVar.e;
                    hze.h(yldVar);
                    xjd xjdVar = new xjd(yldVar);
                    iy6.b();
                    iy6.c().f = xjdVar;
                    idf.a(k9f.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(hg6Var.a, hg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
        if (z) {
        }
        if (iy6Var != null) {
        }
    }

    public final void p(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void r(fpe fpeVar) {
        try {
            D(fpeVar, (lte) this.b);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void s(fpe fpeVar, int i, long j) {
        try {
            ate ateVar = (ate) ((lte) this.b).g();
            ateVar.b();
            lte.p((lte) ateVar.b, i);
            lte lteVar = (lte) ateVar.a();
            this.b = lteVar;
            if (j != 0) {
                ate ateVar2 = (ate) lteVar.g();
                ateVar2.b();
                lte.r((lte) ateVar2.b, j);
                lteVar = (lte) ateVar2.a();
            }
            D(fpeVar, lteVar);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((tmb) this.c).s || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // hhd
    public final void t0(String str, long j, long j2, long j3) {
        hhd hhdVar = (hhd) this.b;
        if (hhdVar != null) {
            hhdVar.t0(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ms9 ms9Var = (ms9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : ms9Var.d(bundle).onSuccessTask(up3.d, ged.a);
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    public final void v(fpe fpeVar, long j, boolean z) {
        try {
            toe toeVar = (toe) fpeVar.g();
            fve fveVar = (fve) fpeVar.o().g();
            fveVar.b();
            fwe.n((fwe) fveVar.b, z);
            toeVar.b();
            fpe.r((fpe) toeVar.b, (fwe) fveVar.a());
            fpe fpeVar2 = (fpe) toeVar.a();
            lte lteVar = (lte) this.b;
            if (j != 0) {
                ate ateVar = (ate) lteVar.g();
                ateVar.b();
                lte.r((lte) ateVar.b, j);
                lteVar = (lte) ateVar.a();
            }
            D(fpeVar2, lteVar);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void w(fpe fpeVar, int i, long j, boolean z) {
        try {
            ate ateVar = (ate) ((lte) this.b).g();
            ateVar.b();
            lte.p((lte) ateVar.b, i);
            this.b = (lte) ateVar.a();
            toe toeVar = (toe) fpeVar.g();
            fve fveVar = (fve) fpeVar.o().g();
            fveVar.b();
            fwe.n((fwe) fveVar.b, z);
            toeVar.b();
            fpe.r((fpe) toeVar.b, (fwe) fveVar.a());
            fpe fpeVar2 = (fpe) toeVar.a();
            lte lteVar = (lte) this.b;
            if (j != 0) {
                ate ateVar2 = (ate) lteVar.g();
                ateVar2.b();
                lte.r((lte) ateVar2.b, j);
                lteVar = (lte) ateVar2.a();
            }
            D(fpeVar2, lteVar);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    public final void x(vre vreVar) {
        try {
            kwe t = twe.t();
            t.c((lte) this.b);
            t.b();
            twe.p((twe) t.b, vreVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void y(zxe zxeVar) {
        try {
            n41 n41Var = (n41) this.c;
            kwe t = twe.t();
            t.c((lte) this.b);
            t.b();
            twe.r((twe) t.b, zxeVar);
            n41Var.p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // vc2
    public final boolean y0(long j) {
        return ((tmb) this.c).w;
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // shb
    public final void reset() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    public /* synthetic */ nmb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ nmb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public nmb(Context context, lte lteVar) {
        this.a = (byte) 15;
        n41 n41Var = new n41((byte) 12);
        try {
            i8c.b(context);
            n41Var.c = i8c.a().c(q61.e).a("PLAY_BILLING_LIBRARY", new s44("proto"), new aed());
        } catch (Throwable unused) {
            n41Var.b = true;
        }
        this.c = n41Var;
        this.b = lteVar;
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f, float f2) {
    }

    public nmb(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new ivd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public nmb(dvd dvdVar) {
        this.a = (byte) 20;
        this.c = new p0f();
        this.b = dvdVar;
        iaf.O3();
    }

    public nmb(b25 b25Var) {
        this.a = (byte) 7;
        this.b = new SparseIntArray();
        hze.h(b25Var);
        this.c = b25Var;
    }

    public /* synthetic */ nmb(byte b, boolean z) {
        this.a = b;
    }

    public nmb(wjc wjcVar) {
        this.a = (byte) 1;
        this.b = wjcVar;
        vjc vjcVar = new vjc();
        vjcVar.a = 0;
        this.c = vjcVar;
    }

    public nmb(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new AtomicLong(-1L);
                this.b = new tb4(context, tb4.o, new knb("mlkit:vision"), y15.c);
                break;
            default:
                this.b = context;
                break;
        }
    }

    public nmb(hlc hlcVar) {
        this.a = (byte) 2;
        this.c = hlcVar;
        this.b = new Rect();
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
